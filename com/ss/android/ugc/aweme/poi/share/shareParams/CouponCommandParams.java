package com.ss.android.ugc.aweme.poi.share.shareParams;

import X.C20662215mT;
import X.C207613165w;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.share.CouponSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CouponCommandParams extends ShareCommandParams {
    public static final CouponCommandParams INSTANCE = new CouponCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = ((CouponSharePackage) sharePackage).a.poiName;
        if (str == null) {
            str = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(str);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.share.CouponSharePackage");
        PoiStruct poiStruct = ((CouponSharePackage) sharePackage).a;
        Object obj = sharePackage.getExtras().get("activity_id");
        String str = "";
        if (obj == null) {
            obj = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://poi/detail?id=");
        sb.append(poiStruct.poiId);
        sb.append("&attached_activity_id=");
        sb.append(obj);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.share.CouponSharePackage");
        String str2 = ((CouponSharePackage) sharePackage).a.poiId;
        if (str2 != null) {
            str = str2;
        }
        return new CommandMessageV1(str, new HashMap(), strRelease);
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CouponSharePackage couponSharePackage = (CouponSharePackage) sharePackage;
        PoiStruct poiStruct = couponSharePackage.a;
        PoiBundle poiBundle = couponSharePackage.c;
        String str = couponSharePackage.b;
        String string = sharePackage.getExtras().getString("click_button", "");
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("share_poi_page");
        mobClickObtain.setLabelName(string);
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("poi_id", poiStruct.poiId);
        mobClickObtain.setJsonObject(eventJsonBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        Intrinsics.checkNotNull(poiBundle);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
        eventMapBuilderNewBuilder.appendParam("coupon_id", str);
        eventMapBuilderNewBuilder.appendParam("platform", string);
        C207613165w.LIZLLL(poiBundle, "click_go_to_attach", eventMapBuilderNewBuilder);
    }
}
