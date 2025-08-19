package com.ss.android.ugc.aweme.tools.infini.livephoto.utils;

import X.C0A26;
import X.C429440Glv;
import X.C691240QxD;
import Y.AObjectS348S0200000_4;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEditLiveUtilsKt {
    public static final boolean LIZIZ(InfiniPackData pack) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniPackLivePhotoData livePhotoData = pack.getLivePhotoData();
        if (livePhotoData != null && livePhotoData.getMode() == LivePhotoMode.STATIC.getModeValue()) {
            z = true;
        } else {
            z = false;
        }
        if (pack.getMode() != InfiniPackMode.SINGLE_IMAGE) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(InfiniPackData pack) {
        String coverUrl;
        CoverClipParams pickFrameInfo;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (!InfiniPackDataReviewerExtKt.LJJJLZIJ(pack) || (coverUrl = pack.getCoverUrl()) == null || coverUrl.length() == 0 || (pickFrameInfo = pack.getCoverModel().getPickFrameInfo()) == null || Long.valueOf(pickFrameInfo.getPreviewCoverStartTimeInMilliseconds()) == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r11) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniEditLiveUtilsKt.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData):java.lang.String");
    }

    public static void LJ(LogicComponent logicComponent, InfiniWindowsPreviewApi previewApi) {
        Intrinsics.checkNotNullParameter(logicComponent, "<this>");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        previewApi.PP0().observe(logicComponent, new AObjectS348S0200000_4(null, null, 2));
    }

    public static final void LIZLLL(Function0 function0, Function1 function1) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
        C691240QxD.LIZ();
        C429440Glv.LIZ(livePhotoModel, new ALambdaS893S0100000_9(function1, 966), new ALambdaS840S0100000_9(function0, (Function0<? extends ArrayList<C0A26>>) 488));
    }
}
