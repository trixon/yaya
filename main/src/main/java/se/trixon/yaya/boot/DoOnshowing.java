/*
 * Copyright 2026 Patrik Karlström <patrik@trixon.se>.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package se.trixon.yaya.boot;

import javax.swing.JFrame;
import org.openide.windows.OnShowing;
import org.openide.windows.WindowManager;
import se.trixon.almond.nbp.Almond;
import se.trixon.yaya.Yaya;
import static se.trixon.yaya.boot.DoOnStart.BACKGROUND_COLOR;

/**
 *
 * @author Patrik Karlström <patrik@trixon.se>
 */
@OnShowing
public class DoOnshowing implements Runnable {

    @Override
    public void run() {
        var windowManager = WindowManager.getDefault();
        Almond.setFrame((JFrame) windowManager.getMainWindow());

        var frame = (JFrame) windowManager.getMainWindow();
        var contentPane = frame.getRootPane().getContentPane();
        contentPane.removeAll();
        contentPane.setBackground(BACKGROUND_COLOR);
        frame.setBackground(BACKGROUND_COLOR);
        contentPane.add(Yaya.getInstance().getPanel());
    }

}
