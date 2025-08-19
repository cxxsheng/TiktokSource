package com.bytedance.locallife.host.share.pdp;

import X.C1015280cPz;
import X.C1020240cXz;
import X.C20655115lK;
import X.C20662215mT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsShareCommandParams extends ShareCommandParams {
    public static final GoodsShareCommandParams INSTANCE = new GoodsShareCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        ArrayList<String> objectNames;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ != null && (objectNames = commandShareParamsLIZ.getObjectNames()) != null) {
            return objectNames;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        String strRelease;
        String objectId;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ == null || (strRelease = commandShareParamsLIZ.getShareUrl()) == null || strRelease.length() <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://webview/?url=");
            sb.append(URLEncoder.encode(sharePackage.getUrl(), "UTF-8"));
            strRelease = StringBuilderCache.release(sb);
        }
        CommandShareParams commandShareParamsLIZ2 = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ2 == null || (objectId = commandShareParamsLIZ2.getObjectId()) == null) {
            objectId = "0";
        }
        return new CommandMessageV1(objectId, new HashMap(), strRelease);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        GoodsSharePackage goodsSharePackage = (GoodsSharePackage) sharePackage;
        Map<String, String> map = goodsSharePackage.b;
        String str9 = "";
        String string = sharePackage.getExtras().getString("click_button", "");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("platform", string);
        eventMapBuilder.appendParam("share_mode", "token");
        String str10 = null;
        if (map != null) {
            str = map.get("product_id");
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("product_id", str);
        if (map != null) {
            str2 = map.get("poi_id");
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("poi_id", str2);
        if (map != null) {
            str3 = map.get("poi_backend_type");
        } else {
            str3 = null;
        }
        eventMapBuilder.appendParam("poi_backend_type", str3);
        if (map != null) {
            str10 = map.get("poi_device_samecity");
        }
        eventMapBuilder.appendParam("poi_device_samecity", str10);
        if (map == null || (str4 = map.get("product_type")) == null) {
            str4 = "";
        }
        eventMapBuilder.appendParam("product_type", str4);
        if (map == null || (str5 = map.get("product_bizline")) == null) {
            str5 = "";
        }
        eventMapBuilder.appendParam("product_bizline", str5);
        if (map == null || (str6 = map.get("poi_enter_page")) == null) {
            str6 = "";
        }
        eventMapBuilder.appendParam("poi_enter_page", str6);
        if (map == null || (str7 = map.get("poi_enter_id")) == null) {
            str7 = "";
        }
        eventMapBuilder.appendParam("poi_enter_id", str7);
        if (map != null && (str8 = map.get("detail_enter_page")) != null) {
            str9 = str8;
        }
        eventMapBuilder.appendParam("detail_enter_page", str9);
        C1020240cXz.LIZJ(C1020240cXz.LIZLLL(sharePackage), eventMapBuilder);
        String str11 = goodsSharePackage.d;
        if (str11 != null) {
            eventMapBuilder.appendParam("life_share_ext", str11);
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1015280cPz.LIZJ("share_poi_goods", mapBuilder);
    }
}
