package com.bytedance.creativex.recorder.sticker.core;

import X.C0RBL;
import X.C0RLK;
import X.InterfaceC700170RRs;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerCoreApiExtensionsKt {
    public static final List<AVChallenge> LIZ(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = iStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(10));
        if (!(interfaceC700170RRsFindStickerHandler instanceof C0RBL)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        C0RBL c0rbl = (C0RBL) interfaceC700170RRsFindStickerHandler;
        if (c0rbl == null) {
            return null;
        }
        return c0rbl.d;
    }

    public static final void LIZIZ(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = iStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(8));
        if (!(interfaceC700170RRsFindStickerHandler instanceof C0RLK)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        C0RLK c0rlk = (C0RLK) interfaceC700170RRsFindStickerHandler;
        if (c0rlk != null) {
            c0rlk.a.hide();
        }
    }
}
