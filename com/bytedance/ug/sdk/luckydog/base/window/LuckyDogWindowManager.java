package com.bytedance.ug.sdk.luckydog.base.window;

import X.AnonymousClass1515;
import com.bytedance.ug.sdk.luckydog.api.window.WindowData;

/* loaded from: classes37.dex */
public class LuckyDogWindowManager {
    public static void onShowData(WindowData windowData) {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.onShowData(windowData);
        }
    }
}
