package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1031790cqc;
import X.C12EV;
import X.C19810812Wh;
import X.C19810912Wi;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedSimpleArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GameFeedsAnchorInfo extends BaseFeedsAnchor {
    public final Activity x;
    public final String y;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String id;
        String strLJJII;
        String title;
        String authorUid;
        String string;
        AwemeRawAd awemeRawAdLIZIZ;
        Long adId;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.l;
        String aid = null;
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null) {
            id = anchorInfo3.getId();
        } else {
            id = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", id);
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo2 = aweme2.getAnchorInfo()) != null) {
            strLJJII = LJJII(anchorInfo2);
        } else {
            strLJJII = null;
        }
        eventMapBuilderNewBuilder.appendParam("game_name", strLJJII);
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, title);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            authorUid = aweme4.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("position", "in_video_tag");
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "game_station");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
        eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        C12EV.LIZ(eventMapBuilderNewBuilder, this.l);
        Aweme aweme6 = this.l;
        if (aweme6 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6)) == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        LJJIFFI(eventMapBuilderNewBuilder, this.l);
        LJJI(eventMapBuilderNewBuilder, this.l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.GameFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.GameFeedsAnchorInfo", "mobAnchorShowRealImpl", "()V", "0");
    }

    public static String LJJII(AnchorInfo anchorInfo) {
        try {
            String logExtra = anchorInfo.getLogExtra();
            new RenamedArrayMap();
            RenamedSimpleArrayMap renamedSimpleArrayMap = (RenamedSimpleArrayMap) GsonUtil.fromJson(logExtra, RenamedArrayMap.class);
            if (renamedSimpleArrayMap != null) {
                String str = (String) renamedSimpleArrayMap.get("game_name");
                if (str != null) {
                    return str;
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.gam35", "gganaflex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        AnchorInfo anchorInfo;
        String extra;
        AnchorInfo anchorInfo2;
        super.onClick(view);
        ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 51);
        try {
            Aweme aweme = this.l;
            if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (extra = anchorInfo2.getExtra()) == null) {
                extra = "{}";
            }
            JSONObject jSONObject = new JSONObject(extra);
            String string = JSONObjectProtectorUtils.getString(jSONObject, Constants.PACKAGE_NAME);
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "extra_url");
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "version_code");
            if (string != null && string.length() != 0 && string2 != null && string2.length() != 0 && ThirdApkUtils.isAppInstall(UGFileUtilsKt.getContext(), string)) {
                try {
                    if (i > GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(UGFileUtilsKt.getContext().getPackageManager(), string, 0).versionCode) {
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.gam35", "isu", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                aLambdaS928S0100000_44.invoke(string2);
                return;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.an.gam35", "gsc", "org/json/JSONException", ProfileManager.VERSION);
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
            openUrl = anchorInfo.getOpenUrl();
        } else {
            openUrl = null;
        }
        aLambdaS928S0100000_44.invoke(openUrl);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String aid;
        String authorUid;
        String id;
        String strLJJII;
        String str;
        String title;
        Long creativeId;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Long adId;
        String string;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo3 = aweme3.getAnchorInfo()) != null) {
            id = anchorInfo3.getId();
        } else {
            id = null;
        }
        Aweme aweme4 = this.l;
        if (aweme4 != null && (anchorInfo2 = aweme4.getAnchorInfo()) != null) {
            strLJJII = LJJII(anchorInfo2);
        } else {
            strLJJII = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (id == null) {
            str = "";
        } else {
            str = id;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", str);
        eventMapBuilderNewBuilder.appendParam("game_name", strLJJII);
        Aweme aweme5 = this.l;
        if (aweme5 != null && (anchorInfo = aweme5.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, title);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("position", "in_video_tag");
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "game_station");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
        eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        C12EV.LIZ(eventMapBuilderNewBuilder, this.l);
        Aweme aweme6 = this.l;
        if (aweme6 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && (adId = awemeRawAdLIZIZ3.getAdId()) != null && (string = adId.toString()) != null) {
            str2 = string;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", str2);
        LJJIFFI(eventMapBuilderNewBuilder, this.l);
        LJJI(eventMapBuilderNewBuilder, this.l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.GameFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.GameFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
        if (CommonAdDataBaseUtils.LJJJJL(this.l)) {
            HashMap map = new HashMap();
            map.put("group_id", aid);
            map.put("author_id", authorUid);
            map.put("game_id", id);
            map.put("game_name", strLJJII);
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZ = "draw_ad";
            c19810812WhLIZ.LIZIZ = "click";
            Aweme aweme7 = this.l;
            if (aweme7 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            } else {
                creativeId = null;
            }
            c19810812WhLIZ.LIZJ(creativeId);
            Aweme aweme8 = this.l;
            if (aweme8 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme8)) != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            } else {
                logExtra = null;
            }
            c19810812WhLIZ.LJIIIIZZ(logExtra);
            c19810812WhLIZ.LJIIIZ("game_station");
            c19810812WhLIZ.LIZ(map);
            c19810812WhLIZ.LJIIJ(null);
        }
    }

    public static void LJJIFFI(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String queryParameter;
        AnchorInfo anchorInfo;
        String openUrl;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (openUrl = anchorInfo.getOpenUrl()) == null || (queryParameter = Uri.parse(openUrl).getQueryParameter("ad_type")) == null) {
            queryParameter = "";
        }
        eventMapBuilder.appendParam("ad_type", queryParameter);
    }

    public static void LJJI(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String str;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                eventMapBuilder.appendParam("ad_source_type", awemeRawAdLIZIZ.getAdSourceType());
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                if (awemeRawAdLIZIZ2.isDoubleStock()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilder.appendParam("is_double_stock", str);
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                eventMapBuilder.appendParam("original_system_origin", awemeRawAdLIZIZ3.getOriginalSystemOrigin());
            }
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null) {
                eventMapBuilder.appendParam("douplus_type", awemeRawAdLIZIZ4.getDouPlusType());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameFeedsAnchorInfo(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
    }
}
