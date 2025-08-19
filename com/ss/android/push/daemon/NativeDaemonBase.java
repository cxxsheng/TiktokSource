package com.ss.android.push.daemon;

import X.C0HZA;
import X.C2397581Imf;
import X.C2397591Img;
import android.content.Context;
import android.os.Build;
import com.ss.android.message.util.ToolUtils;

/* loaded from: classes50.dex */
public class NativeDaemonBase {
    public Context mContext;

    public void onDaemonDead() {
        if (C0HZA.LIZ) {
            C0HZA.LIZIZ("DaemonManager", "onWatchDaemonDaed");
        }
        C2397591Img c2397591Img = C2397581Imf.LIZ;
        if (c2397591Img == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                C2397581Imf.LIZ = new C2397591Img();
            } else {
                C2397581Imf.LIZ = new C2397591Img() { // from class: X.1Imh
                    public final C2397611Imi LIZ = new C2397611Imi();

                    @Override // X.C2397591Img, X.InterfaceC2397571Ime
                    public final void LIZ() {
                        C2397611Imi c2397611Imi = this.LIZ;
                        c2397611Imi.getClass();
                        long jLJFF = ToolUtils.LJFF();
                        if (jLJFF - c2397611Imi.LIZ >= 200) {
                            synchronized (c2397611Imi) {
                                if (jLJFF - c2397611Imi.LIZ >= 200) {
                                    c2397611Imi.LIZ = jLJFF;
                                }
                            }
                        }
                    }
                };
            }
            c2397591Img = C2397581Imf.LIZ;
        }
        c2397591Img.LIZ();
    }

    public NativeDaemonBase(Context context) {
        this.mContext = context;
    }
}
