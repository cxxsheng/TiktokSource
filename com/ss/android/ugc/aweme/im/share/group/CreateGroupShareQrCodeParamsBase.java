package com.ss.android.ugc.aweme.im.share.group;

import X.C1090390eN8;
import X.C1838840xqJ;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class CreateGroupShareQrCodeParamsBase extends ShareQrCodeParams {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(186));

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public abstract int LJJI();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String identifier = sharePackage.getIdentifier();
        Pair[] pairArr = new Pair[2];
        String strStringify = SerializeUtilKt.stringify(C1838840xqJ.LIZIZ.create());
        String str2 = "";
        if (strStringify == null) {
            strStringify = "";
        }
        pairArr[0] = TuplesKt.to("token_type", strStringify);
        pairArr[1] = TuplesKt.to("group_share_scene", "share_after_create");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        ArrayList<String> stringArrayList = sharePackage.getExtras().getStringArrayList("group_members");
        if (stringArrayList != null) {
            try {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(stringArrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                Result.m1866constructorimpl(strJoinToString$default);
                str = strJoinToString$default;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sha.gr.CreateGroupShareQrCodeParamsBase", "gqrme", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str) && str != null) {
                str2 = str;
            }
            mapHashMapOf.put("group_members", str2);
        }
        return new QrCodeMessageV2(42, identifier, 0, mapHashMapOf, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrShowInfo qrShowInfoLJIIL = super.LJIIL(context, sharePackage);
        Bundle bundle = qrShowInfoLJIIL.i;
        if (bundle != null) {
            bundle.putInt("qrcode_container_margin_top", LJJI());
        }
        return qrShowInfoLJIIL;
    }
}
