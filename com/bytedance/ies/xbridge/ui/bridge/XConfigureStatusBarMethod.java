package com.bytedance.ies.xbridge.ui.bridge;

import X.AbstractC1499140p0P;
import X.C1499170p0S;

/* loaded from: classes26.dex */
public final class XConfigureStatusBarMethod extends AbstractC1499140p0P {

    public enum StatusBarStyle {
        DARK("dark"),
        LIGHT("light"),
        UNKNOWN(null);

        public static final C1499170p0S Companion = new Object() { // from class: X.0p0S
        };
        public final String style;

        public final String getStyle() {
            return this.style;
        }

        StatusBarStyle(String str) {
            this.style = str;
        }
    }
}
