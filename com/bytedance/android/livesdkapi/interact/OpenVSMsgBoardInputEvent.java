package com.bytedance.android.livesdkapi.interact;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OpenVSMsgBoardInputEvent {
    public final Callback LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public interface Callback {
        void LIZLLL(String str, String str2, String str3, String str4, String str5, String str6);

        void onCancel();
    }

    public final Callback getCallback() {
        return this.LIZ;
    }

    public final int getGradientType() {
        return this.LIZLLL;
    }

    public final String getShowType() {
        return this.LIZJ;
    }

    public final String getSource() {
        return this.LIZIZ;
    }

    public final String getTabName() {
        return this.LJ;
    }

    public OpenVSMsgBoardInputEvent(Callback callback, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
    }
}
