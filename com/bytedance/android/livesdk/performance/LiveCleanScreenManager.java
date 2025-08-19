package com.bytedance.android.livesdk.performance;

import X.C06KR;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.service.ICleanScreenManager;

/* loaded from: classes25.dex */
public class LiveCleanScreenManager implements ICleanScreenManager {
    @Override // com.bytedance.android.livesdkapi.service.ICleanScreenManager
    public void exitCleanScreen(int i) {
        switch (i) {
            case 0:
                RxBus.LIZJ().LIZ(new C06KR(false, 0));
                break;
            case 1:
                RxBus.LIZJ().LIZ(new C06KR(false, 1));
                break;
            case 2:
                RxBus.LIZJ().LIZ(new C06KR(false, 2));
                break;
            case 3:
                RxBus.LIZJ().LIZ(new C06KR(false, 4));
                break;
            case 4:
                RxBus.LIZJ().LIZ(new C06KR(false, 8));
                break;
            case 5:
                RxBus.LIZJ().LIZ(new C06KR(false, 16));
                break;
            case 6:
                RxBus.LIZJ().LIZ(new C06KR(false, 32));
                break;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ICleanScreenManager
    public void enterCleanScreen(int i) {
        if (i != 10) {
            switch (i) {
                case 0:
                    RxBus.LIZJ().LIZ(new C06KR(true, 0));
                    break;
                case 1:
                    RxBus.LIZJ().LIZ(new C06KR(true, 1));
                    break;
                case 2:
                    RxBus.LIZJ().LIZ(new C06KR(true, 2));
                    break;
                case 3:
                    RxBus.LIZJ().LIZ(new C06KR(true, 4));
                    break;
                case 4:
                    RxBus.LIZJ().LIZ(new C06KR(true, 8));
                    break;
                case 5:
                    RxBus.LIZJ().LIZ(new C06KR(true, 16));
                    break;
                case 6:
                    RxBus.LIZJ().LIZ(new C06KR(true, 32));
                    break;
            }
            return;
        }
        RxBus.LIZJ().LIZ(new C06KR(true, 1024));
    }
}
