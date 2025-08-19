package com.ss.android.ugc.aweme.poi.share.shareParams;

import X.C1002310c54;
import X.C160M;
import X.C16KL;
import X.C20662215mT;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.share.PoiSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCommandParams extends ShareCommandParams {
    public static final PoiCommandParams INSTANCE = new PoiCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = ((PoiSharePackage) sharePackage).a.poiName;
        if (str == null) {
            str = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(str);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        boolean z;
        String lifeShareExt;
        String strRelease;
        String shareBusinessExt;
        String lifeShareExt2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.share.PoiSharePackage");
        PoiSharePackage poiSharePackage = (PoiSharePackage) sharePackage;
        PoiStruct poiStruct = poiSharePackage.a;
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        boolean z2 = true;
        if (poiSettingLIZ != null && poiSettingLIZ.LJJIJIIJI()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://poi/detail?id=");
            sb.append(poiStruct.poiId);
            sb.append("&life_share_ext=");
            ShareInfo shareInfo = poiStruct.shareInfo;
            if (shareInfo == null || (lifeShareExt2 = shareInfo.getLifeShareExt()) == null) {
                lifeShareExt2 = "";
            }
            sb.append(URLEncoder.encode(lifeShareExt2, "utf-8"));
            sb.append('&');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sslocal://poi/detail?id=");
            sb2.append(poiStruct.poiId);
            sb2.append("&life_share_ext=");
            ShareInfo shareInfo2 = poiStruct.shareInfo;
            if (shareInfo2 == null || (lifeShareExt = shareInfo2.getLifeShareExt()) == null) {
                lifeShareExt = "";
            }
            sb2.append(lifeShareExt);
            sb2.append('&');
            strRelease = StringBuilderCache.release(sb2);
        }
        ShareInfo shareInfo3 = poiStruct.shareInfo;
        if (shareInfo3 != null && (shareBusinessExt = shareInfo3.getShareBusinessExt()) != null) {
            PoiSetting poiSettingLIZ2 = C16KL.LIZ();
            if (poiSettingLIZ2 == null || !poiSettingLIZ2.LJJIJIIJIL()) {
                z2 = false;
            }
            if (z2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("request_params=");
                sb3.append(URLEncoder.encode(shareBusinessExt, "utf-8"));
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append("request_params=");
                sb4.append(shareBusinessExt);
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.share.PoiSharePackage");
        String str2 = poiSharePackage.a.poiId;
        if (str2 != null) {
            str = str2;
        }
        return new CommandMessageV1(str, new HashMap(), strRelease);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        String productType;
        String str;
        String productBizline;
        String str2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        PoiSharePackage poiSharePackage = (PoiSharePackage) sharePackage;
        PoiStruct poiStruct = poiSharePackage.a;
        PoiBundle poiBundle = poiSharePackage.b;
        String str3 = "";
        String string = sharePackage.getExtras().getString("click_button", "");
        Map mapLJIJI = PoiMobUtils.LJIJI(AppMonitor.INSTANCE.getCurrentActivity(), poiBundle, "share_poi");
        HashMap map = new HashMap();
        String str4 = "poi_page";
        map.put("enter_from", "poi_page");
        if (poiBundle != null && (str2 = poiBundle.from) != null) {
            str4 = str2;
        }
        map.put("previous_page", str4);
        String str5 = poiStruct.poiId;
        if (str5 == null) {
            str5 = "";
        }
        map.put("poi_id", str5);
        map.put("platform", string);
        map.put("share_mode", "token");
        map.put("enter_method", "token");
        PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
        if (poiExtJsonStruct == null || (productType = poiExtJsonStruct.getProductType()) == null) {
            productType = "";
        }
        map.put("product_type", productType);
        PoiExtJsonStruct poiExtJsonStruct2 = poiStruct.poiJsonStruct;
        if (poiExtJsonStruct2 != null && (productBizline = poiExtJsonStruct2.getProductBizline()) != null) {
            str3 = productBizline;
        }
        map.put("product_bizline", str3);
        map.put("poi_backend_type", poiStruct.getBackendTypeCode());
        if (C160M.LIZIZ(poiStruct)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("poi_device_samecity", str);
        if (mapLJIJI != null) {
            map.putAll(mapLJIJI);
        }
        String string2 = sharePackage.getExtras().getString("life_share_ext");
        if (string2 == null) {
            ShareInfo shareInfo = poiStruct.shareInfo;
            if (shareInfo != null) {
                string2 = shareInfo.getLifeShareExt();
            } else {
                string2 = null;
            }
        }
        map.putAll(PoiMobUtils.LJIIZILJ(string2));
        map.putAll(PoiMobUtils.LJIIJJI(sharePackage));
        C1002310c54.LIZJ("share_poi", map);
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        PoiStruct poiStruct = ((PoiSharePackage) sharePackage).a;
        String string = sharePackage.getExtras().getString("click_button", "");
        if (!TextUtils.equals(string, "weixin") && !TextUtils.equals(string, "weixin_moments")) {
            if (!TextUtils.equals(string, "qq") && !TextUtils.equals(string, "qzone")) {
                str = "attach";
            } else {
                str = "attach_by_qq";
            }
        } else {
            str = "attach_by_weixin";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("token_type", "poi");
        eventMapBuilder.appendParam("poi_id", poiStruct.poiId);
        eventMapBuilder.appendParam("schema_type", i);
        eventMapBuilder.appendParam("platform", poiStruct.poiName);
        eventMapBuilder.appendParam("click_position", str);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("token_click", mapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        PoiStruct poiStruct = ((PoiSharePackage) sharePackage).a;
        String string = sharePackage.getExtras().getString("click_button", "");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("token_type", "poi");
        eventMapBuilder.appendParam("poi_id", poiStruct.poiId);
        eventMapBuilder.appendParam("platform", string);
        eventMapBuilder.appendParam("schema_type", i);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("token_show", mapBuilder);
    }
}
