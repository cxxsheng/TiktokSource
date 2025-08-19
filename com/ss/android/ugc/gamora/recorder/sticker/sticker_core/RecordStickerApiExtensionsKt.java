package com.ss.android.ugc.gamora.recorder.sticker.sticker_core;

import X.C0ROY;
import X.C699590RPm;
import X.InterfaceC700170RRs;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordStickerApiExtensionsKt {
    public static final C0ROY LIZ(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = iStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(559));
        if (!(interfaceC700170RRsFindStickerHandler instanceof C699590RPm)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        C699590RPm c699590RPm = (C699590RPm) interfaceC700170RRsFindStickerHandler;
        if (c699590RPm == null) {
            return null;
        }
        return c699590RPm.e;
    }

    public static final C0ROY LIZIZ(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = iStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(557));
        if (!(interfaceC700170RRsFindStickerHandler instanceof DiyPropUploadPicHandler)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        DiyPropUploadPicHandler diyPropUploadPicHandler = (DiyPropUploadPicHandler) interfaceC700170RRsFindStickerHandler;
        if (diyPropUploadPicHandler == null) {
            return null;
        }
        return diyPropUploadPicHandler.P0;
    }

    public static final C0ROY LIZJ(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = iStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(558));
        if (!(interfaceC700170RRsFindStickerHandler instanceof DiyPropUploadVideoHandler)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        DiyPropUploadVideoHandler diyPropUploadVideoHandler = (DiyPropUploadVideoHandler) interfaceC700170RRsFindStickerHandler;
        if (diyPropUploadVideoHandler == null) {
            return null;
        }
        return diyPropUploadVideoHandler.F;
    }
}
