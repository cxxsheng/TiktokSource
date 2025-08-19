package com.ss.android.ugc.aweme.feed.share;

import X.C1440650nU4;
import X.C20662215mT;
import X.C817760Vvn;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LiveShareLinkParams extends ShareLinkParams {
    public static final LiveShareLinkParams INSTANCE = new LiveShareLinkParams();

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            HashMap<String, String> activityInfo = liveSharePackage.a.getActivityInfo();
            if (activityInfo == null) {
                return new HashMap<>();
            }
            return activityInfo;
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final HashMap<String, String> LJIIL(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
            if (extraParams == null) {
                return new HashMap<>();
            }
            return extraParams;
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final String LJIIJJI(SharePackage sharePackage) {
        String string;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle extras = sharePackage.getExtras();
        if (extras != null && (string = extras.getString("room_title", "")) != null && !TextUtils.isEmpty(string) && sharePackage.getExtras().getBoolean("is_multi_camera", false)) {
            StringBuilder sb = StringBuilderCache.get();
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118113);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            String str = String.format(strLJFF, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append(" %s");
            return StringBuilderCache.release(sb);
        }
        return sharePackage.getDescription();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final String LJIILIIL(SharePackage sharePackage) throws JSONException {
        boolean z;
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        String userIdStr;
        String str;
        UrlModel urlModel;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String strLJIILIIL = super.LJIILIIL(sharePackage);
        if (strLJIILIIL.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        String string = sharePackage.getExtras().getString("from_request_id");
        if (string == null) {
            string = "";
        }
        jSONObject.put("from_request_id", string);
        String string2 = sharePackage.getExtras().getString("im_channel_invite_id");
        if (string2 == null) {
            string2 = "";
        }
        jSONObject.put("im_channel_invite_id", string2);
        Boolean boolValueOf = Boolean.valueOf(sharePackage.getExtras().getBoolean("is_multi_camera", false));
        if (boolValueOf.booleanValue()) {
            jSONObject.put("is_multi_camera", boolValueOf.booleanValue());
            jSONObject.put("room_title", sharePackage.getExtras().getString("room_title", ""));
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            if (!(serializable instanceof UrlModel) || (urlModel = (UrlModel) serializable) == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            str.length();
            jSONObject.put("cover_url", str);
        }
        String string3 = sharePackage.getExtras().getString("camera_id");
        if (string3 == null) {
            string3 = "";
        }
        jSONObject.put("camera_id", string3);
        String string4 = sharePackage.getExtras().getString("match_id");
        if (string4 == null) {
            string4 = "";
        }
        jSONObject.put("match_id", string4);
        String string5 = sharePackage.getExtras().getString("camera_type");
        if (string5 == null) {
            string5 = "";
        }
        jSONObject.put("camera_type", string5);
        String string6 = sharePackage.getExtras().getString("life_extra_info");
        if (string6 == null) {
            string6 = "";
        }
        jSONObject.put("life_extra_info", string6);
        String string7 = sharePackage.getExtras().getString("live_common_share_params");
        if (string7 != null) {
            str2 = string7;
        }
        jSONObject.put("live_common_share_params", str2);
        Object obj = sharePackage.getExtras().get("life_reflux_info");
        if ((obj instanceof String) && obj != null) {
            jSONObject.put("life_reflux_info", obj);
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4(strLJIILIIL);
        c1440650nU4.LIZLLL("extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        c1440650nU4.LIZLLL("share_platform", "copy");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null && (shareParams = liveSharePackage.a) != null && (userIdStr = shareParams.getUserIdStr()) != null) {
            c1440650nU4.LIZLLL("share_user_id", userIdStr);
        }
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        return strLJ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams, X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.LJ(sharePackage, c20662215mT);
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
            eventMapBuilderNewBuilder.appendParam("platform", ChannelKey.copyLink.getValue());
            String userIdStr = liveSharePackage.a.getUserIdStr();
            if (userIdStr == null) {
                userIdStr = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", userIdStr);
            eventMapBuilderNewBuilder.appendParam("share_type", "link");
            eventMapBuilderNewBuilder.appendParam("panel_type", "one_level");
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.LiveShareLinkParams", "com.ss.android.ugc.aweme.feed.share.LiveShareLinkParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }
}
