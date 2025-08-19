package com.ss.android.ugc.aweme.commerce.sdk.share.channel;

import X.C1027220cjF;
import X.C1094460eTh;
import X.C1440650nU4;
import X.C20652915ky;
import X.C20662215mT;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodWindowCommandParams extends ShareCommandParams {
    public static final GoodWindowCommandParams INSTANCE = new GoodWindowCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsJVMKt.listOf(sharePackage.getExtras().getString("name", ""));
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("user_id", "");
        String string2 = sharePackage.getExtras().getString("sec_user_id", "");
        sharePackage.getExtras().getString("name", "");
        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://goods/shop/");
        c1440650nU4.LIZLLL("uid", string);
        c1440650nU4.LIZLLL("sec_uid", string2);
        c1440650nU4.LIZLLL("entrance_location", "token");
        c1440650nU4.LIZLLL("enter_from", "token");
        if (C1027220cjF.LIZIZ().getShareService().LJ()) {
            c1440650nU4.LIZLLL("bcm", sharePackage.getExtras().getString("bcm"));
        }
        GoodWindowCommandParams goodWindowCommandParams = INSTANCE;
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
        goodWindowCommandParams.getClass();
        C1094460eTh.LIZ(c1440650nU4, mapLIZ);
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        String string3 = sharePackage.getExtras().getString("user_id", "");
        Intrinsics.checkNotNull(string3);
        return new CommandMessageV1(string3, new HashMap(), strLJ);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("user_id", "");
        C20652915ky c20652915ky = new C20652915ky();
        c20652915ky.LJ = string;
        c20652915ky.LJI = "token";
        c20652915ky.LJII = "store_page";
        c20652915ky.LJIIIIZZ = "normal_share";
        c20652915ky.LJIIIZ = "window";
        c20652915ky.LJI();
    }
}
