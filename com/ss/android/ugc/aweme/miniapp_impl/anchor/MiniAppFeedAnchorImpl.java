package com.ss.android.ugc.aweme.miniapp_impl.anchor;

import X.C0M32;
import X.C1025120cfr;
import X.C1033390ctC;
import X.C12EV;
import X.C1328480kZ9;
import X.C1678640tfv;
import X.C16B6;
import X.C19868312hi;
import X.C788130Up6;
import X.C946520ad5;
import X.InterfaceC1678570tfo;
import X.InterfaceC1682730tmW;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.service.AdFeedAnchorEventServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.experiment.MiniAppAnchorPreloadConfigAB;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppAnchorSubtitle;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_api.settings.DisableOptimizeGestureSettingsConfig;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniAppFeedAnchorImpl implements IFeedAnchorFrameworkService, InterfaceC21639419fh {
    public static volatile MiniAppFeedAnchorImpl c;
    public long a;
    public long b;

    public static MiniAppFeedAnchorImpl LJIILL() {
        if (c == null) {
            synchronized (MiniAppFeedAnchorImpl.class) {
                if (c == null) {
                    c = new MiniAppFeedAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 4;
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return this;
    }

    public final String LJIJJLI(VideoItemParams videoItemParams) {
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNull(eventType);
        if (eventType.length() <= 0) {
            return "video_page";
        }
        return eventType;
    }

    public final boolean LJJI(VideoItemParams videoItemParams) {
        InterfaceC21562519Ka interfaceC21562519Ka;
        C1033390ctC c1033390ctCLLLIIII;
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr == null || (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class)) == null || (c1033390ctCLLLIIII = interfaceC21562519Ka.LLLIIII()) == null) {
            return false;
        }
        return c1033390ctCLLLIIII.LIZ;
    }

    public final MiniAppAnchorSubtitle LJJIFFI(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String strOptString;
        String str = commonAnchorBasicInfoStruct.extra;
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("sub_title", "")) != null && strOptString.length() != 0) {
                    return (MiniAppAnchorSubtitle) GsonUtil.fromJson(strOptString, MiniAppAnchorSubtitle.class);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.an.min67", "pasub2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final HashMap LJIIIIZZ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        if (videoItemParams.getAweme() == null) {
            return new HashMap();
        }
        String strLJIJJLI = LJIJJLI(videoItemParams);
        LJJIFFI(commonAnchorBasicInfoStruct);
        HashMap map = new HashMap();
        String str = commonAnchorBasicInfoStruct.id;
        if (str == null) {
            str = "";
        }
        map.put("mp_id", str);
        map.put("entrance_form", UGCMonitor.TYPE_VIDEO);
        map.put("enter_from_merge", strLJIJJLI);
        map.put("enter_position", "in_video_tag");
        return map;
    }

    public final void LJIIIZ(Aweme aweme, HashMap map) {
        String starAtlasLogExtra;
        String strValueOf = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme));
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null) {
            starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra();
        } else {
            starAtlasLogExtra = null;
        }
        map.put("is_from_ad", strValueOf);
        String aid = aweme.getAid();
        if (aid != null) {
            map.put("aweme_id", aid);
        }
        if (starAtlasLogExtra != null) {
            map.put("star_atlas_log_extra", starAtlasLogExtra);
        }
    }

    public final String LJJ(Aweme aweme, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String name;
        MicroAppInfo microAppInfo = aweme.getMicroAppInfo();
        if (microAppInfo != null) {
            name = microAppInfo.getName();
        } else {
            name = null;
        }
        String str = commonAnchorBasicInfoStruct.extra;
        if (str != null) {
            JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
            if (jSONObjectOrNull == null) {
                jSONObjectOrNull = new JSONObject();
            }
            String strOptString = jSONObjectOrNull.optString("original_name");
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
        }
        return name;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap<String, String> mapLJIIIIZZ = LJIIIIZZ(videoItemParams, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LJ(4, mapLJIIIIZZ, videoItemParams.getAweme(), anchorInfo);
        }
        Aweme aweme2 = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
        LJIIIZ(aweme2, mapLJIIIIZZ);
        return mapLJIIIIZZ;
    }

    public final String LJIL(Aweme aweme, VideoItemParams videoItemParams, String str) {
        Fragment fragment;
        Integer numValueOf;
        if (Intrinsics.areEqual(str, "homepage_square") && (fragment = videoItemParams.fragment) != null && fragment.isAdded()) {
            C788130Up6.LIZ.getClass();
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1678570tfo.class, fragment);
            if (interfaceC1682730tmW != null && (numValueOf = Integer.valueOf(interfaceC1682730tmW.q11(aweme))) != null && numValueOf.intValue() == 0) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    public final void LJJII(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        String strLJIJJLI = LJIJJLI(videoItemParams);
        LJJIFFI(commonAnchorBasicInfoStruct);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_video_second_info_show", (Map<String, String>) LJIJ(videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct, strLJIJJLI), "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppFeedAnchorImpl", "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppFeedAnchorImpl", "reportDoubleLineShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)V", "0");
        if (aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZIZ(4, this.b, videoItemParams, commonAnchorBasicInfoStruct);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJFF(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.b = SystemClock.elapsedRealtime() - this.a;
        LJJII(videoItemParams, anchorInfo, mUiModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZLLL(4, this.a, videoItemParams, anchorInfo);
        }
        this.a = 0L;
        this.b = 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap<String, String> mapLJIIIIZZ = LJIIIIZZ(videoItemParams, anchorInfo);
        boolean zLJJI = LJJI(videoItemParams);
        if (zLJJI) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLJIIIIZZ.put("is_double_line", str);
        int id = clickView.getId();
        if (id == R.id.msu) {
            mapLJIIIIZZ.put("click_position", "icon");
        } else if (id == R.id._10a_res_0x7f0ab5e5) {
            mapLJIIIIZZ.put("click_position", MiPushMessage.KEY_TITLE);
        } else if (id == R.id.pfr) {
            mapLJIIIIZZ.put("click_position", "second_text");
        }
        if (zLJJI) {
            mapLJIIIIZZ.put("double_line_time", String.valueOf(this.b));
        }
        mapLJIIIIZZ.put("click_time", String.valueOf(SystemClock.elapsedRealtime() - this.a));
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LJ(4, mapLJIIIIZZ, videoItemParams.getAweme(), anchorInfo);
        }
        Aweme aweme2 = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
        LJIIIZ(aweme2, mapLJIIIIZZ);
        return mapLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String schema;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.a = SystemClock.elapsedRealtime();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        String strLJIJJLI = LJIJJLI(videoItemParams);
        LJJIFFI(anchorInfo);
        boolean zLJJI = LJJI(videoItemParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", (Map<String, String>) LJIJ(videoItemParams, mUiModuleBusinessScene, anchorInfo, strLJIJJLI), "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppFeedAnchorImpl", "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppFeedAnchorImpl", "reportMpShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Ljava/lang/String;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)V", "0");
        if (zLJJI) {
            this.b = SystemClock.elapsedRealtime() - this.a;
            LJJII(videoItemParams, anchorInfo, mUiModuleBusinessScene);
        }
        if (aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZ(4, videoItemParams, anchorInfo, "feed_anchor_mp");
        }
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null && (str = anchorAction.schema) != null) {
            boolean zLIZJ = AdDataBaseUtilsImpl.LIZ().LIZJ(aweme);
            if (!zLIZJ) {
                str2 = strLJIJJLI;
            } else {
                str2 = "ad";
            }
            if (!MiniAppAnchorPreloadConfigAB.INSTANCE.getFeedAnchorPreloadDisable(str2)) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
                if (zLIZJ) {
                    str3 = "ad_special";
                } else {
                    str3 = UGCMonitor.TYPE_VIDEO;
                }
                builder.bdpLogField("entrance_form", str3);
                if (zLIZJ) {
                    strLJIJJLI = "ad_special";
                }
                builder.bdpLogField("enter_from_merge", strLJIJJLI);
                String str7 = "in_video_tag";
                if (!zLIZJ) {
                    str4 = "in_video_tag";
                } else {
                    str4 = "ad_40001_dou+";
                }
                builder.bdpLogField("enter_position", str4);
                if (!zLIZJ) {
                    str5 = MicroConstants.Scene.FEED_DETAIL;
                } else {
                    str5 = MicroConstants.Scene.AD;
                }
                Intrinsics.checkNotNull(str5);
                builder.bdpLogField(Scene.SCENE_SERVICE, str5);
                builder.bdpLogField("launch_from", str2);
                if (zLIZJ) {
                    str7 = "ad_40001_dou+";
                }
                builder.bdpLogField("location", str7);
                if (!zLIZJ) {
                    str6 = MicroConstants.Scene.FEED_DETAIL;
                } else {
                    str6 = MicroConstants.Scene.AD;
                }
                Intrinsics.checkNotNull(str6);
                builder.scene(str6);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    str = schema;
                }
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                if (service != null) {
                    service.preloadMiniApp(str);
                }
            }
        }
    }

    public final Map LJIJ(VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        String name;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String string;
        String string2;
        String str7;
        String type;
        String showNumberType;
        Long creativeId;
        Long adId;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return new LinkedHashMap();
        }
        boolean zLIZJ = AdDataBaseUtilsImpl.LIZ().LIZJ(aweme);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        MiniAppAnchorSubtitle miniAppAnchorSubtitleLJJIFFI = LJJIFFI(commonAnchorBasicInfoStruct);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("mp_id", commonAnchorBasicInfoStruct.id);
        MicroAppInfo microAppInfo = aweme.getMicroAppInfo();
        if (microAppInfo != null) {
            name = microAppInfo.getName();
        } else {
            name = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_name", name);
        eventMapBuilderNewBuilder.appendParam("origin_mp_name", LJJ(aweme, commonAnchorBasicInfoStruct));
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.title;
        if (anchorTextInfo != null) {
            str2 = anchorTextInfo.content;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("transform_mp_name", str2);
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        if (zLIZJ) {
            str3 = MicroConstants.Scene.AD;
        } else {
            str3 = MicroConstants.Scene.FEED_DETAIL;
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str3);
        String str8 = "ad";
        if (zLIZJ) {
            str4 = "ad";
        } else {
            str4 = str;
        }
        eventMapBuilderNewBuilder.appendParam("launch_from", str4);
        String str9 = "ad_40001_dou+";
        if (zLIZJ) {
            str5 = "ad_40001_dou+";
        } else {
            str5 = "in_video_tag";
        }
        eventMapBuilderNewBuilder.appendParam("location", str5);
        if (!zLIZJ) {
            str8 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str8);
        if (!zLIZJ) {
            str9 = "in_video_tag";
        }
        eventMapBuilderNewBuilder.appendParam("position", str9);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        if (((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class))).isSandboxMpInDevelopMode(commonAnchorBasicInfoStruct.id)) {
            str6 = "sandbox";
        } else {
            str6 = "micro_app";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str6);
        eventMapBuilderNewBuilder.appendParam("is_daily", aweme.isStory() ? 1 : 0);
        if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
            string = adId.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            string2 = creativeId.toString();
        } else {
            string2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("cid", string2);
        eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_position", "in_video_tag");
        int iLJIIJ = AdDataBaseUtilsImpl.LIZ().LJIIJ(aweme);
        if (iLJIIJ != 1) {
            if (iLJIIJ != 2) {
                str7 = "natural";
            } else {
                str7 = "effective_ad";
            }
        } else {
            str7 = "dou_plus";
        }
        eventMapBuilderNewBuilder.appendParam("is_ad_channel", str7);
        AnchorsServiceImpl.LIZ().appendAnchorParams(new C16B6(qUIModuleBusinessScene, null), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 67));
        C12EV.LIZ(eventMapBuilderNewBuilder, aweme);
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, eventMapBuilderNewBuilder);
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, eventMapBuilderNewBuilder);
        C1678640tfv.LIZ(eventMapBuilderNewBuilder, aweme);
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("miniapp_anchor_type", String.valueOf(AnchorBusinessType.MICRO_APP.getTYPE()));
        eventMapBuilderNewBuilder.appendParam("is_outer", LJIL(aweme, videoItemParams, str));
        String str10 = "";
        if (miniAppAnchorSubtitleLJJIFFI == null || (type = miniAppAnchorSubtitleLJJIFFI.getType()) == null) {
            type = "";
        }
        eventMapBuilderNewBuilder.appendParam("info_type", type);
        if (miniAppAnchorSubtitleLJJIFFI != null && (showNumberType = miniAppAnchorSubtitleLJJIFFI.getShowNumberType()) != null) {
            str10 = showNumberType;
        }
        eventMapBuilderNewBuilder.appendParam("show_number_type", str10);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo, String str) throws JSONException {
        ExtraParams extraParamsBuild;
        String str2;
        Long adId;
        String strValueOf;
        String strValueOf2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String imConversationId;
        String imFromUserId;
        String imChatType;
        String schema;
        String str8;
        String strValueOf3;
        String creativeIdStr;
        String schema2;
        SchemaInfo schemaInfoBuild;
        Message messageLJIIL;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return false;
        }
        String strLJIJJLI = LJIJJLI(videoItemParams);
        boolean zLIZJ = AdDataBaseUtilsImpl.LIZ().LIZJ(aweme);
        LJJIFFI(anchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", (Map<String, String>) LJIJ(videoItemParams, mUiModuleBusinessScene, anchorInfo, strLJIJJLI), "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppFeedAnchorImpl", "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppFeedAnchorImpl", "reportMpClick", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Ljava/lang/String;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)V", "0");
        if (zLIZJ) {
            FeedRawAdLogServiceImpl.LJLLI().LIZIZ(anchorView.getContext(), aweme, "draw_ad");
        }
        if (aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZJ(videoItemParams, anchorView, anchorInfo, LJJI(videoItemParams), this.b, SystemClock.elapsedRealtime() - this.a);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String str9 = "ad";
        String str10 = "in_video_tag";
        String str11 = "ad_40001_dou+";
        if (!zLIZJ) {
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom(strLJIJJLI);
            builder.position("in_video_tag");
            builder.groupId(aweme.getAid());
            builder.scene(MicroConstants.Scene.FEED_DETAIL);
            extraParamsBuild = builder.build();
        } else {
            ExtraParams.Builder builder2 = new ExtraParams.Builder();
            builder2.enterFrom("ad");
            builder2.position("ad_40001_dou+");
            builder2.groupId(aweme.getAid());
            builder2.scene(MicroConstants.Scene.AD);
            extraParamsBuild = builder2.build();
        }
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null && (str2 = anchorAction.schema) != null) {
            SchemaInfo.Builder builder3 = new SchemaInfo.Builder(C1678640tfv.LIZIZ(aweme, C12EV.LIZIZ(aweme, str2)));
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            if (adId == null) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(awemeRawAdLIZIZ.getAdId());
            }
            builder3.bdpLogField("ad_id", strValueOf);
            if (awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getCreativeId() == null) {
                strValueOf2 = "";
            } else {
                strValueOf2 = String.valueOf(awemeRawAdLIZIZ.getCreativeId());
            }
            builder3.bdpLogField("cid", strValueOf2);
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            builder3.bdpLogField("author_id", authorUid);
            String str12 = UGCMonitor.TYPE_VIDEO;
            if (zLIZJ) {
                str3 = "ad_special";
            } else {
                str3 = UGCMonitor.TYPE_VIDEO;
            }
            builder3.bdpLogField("entrance_form", str3);
            if (zLIZJ) {
                str4 = "ad_special";
            } else {
                str4 = strLJIJJLI;
            }
            builder3.bdpLogField("enter_from_merge", str4);
            if (!zLIZJ) {
                str5 = "in_video_tag";
            } else {
                str5 = "ad_40001_dou+";
            }
            builder3.bdpLogField("enter_position", str5);
            int iLJIIJ = AdDataBaseUtilsImpl.LIZ().LJIIJ(aweme);
            if (iLJIIJ != 1) {
                if (iLJIIJ != 2) {
                    str6 = "natural";
                } else {
                    str6 = "effective_ad";
                }
            } else {
                str6 = "dou_plus";
            }
            builder3.bdpLogField("is_ad_channel", str6);
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            builder3.bdpLogField("impr_id", requestId);
            String strLJJ = LJJ(aweme, anchorInfo);
            if (strLJJ == null) {
                strLJJ = "";
            }
            builder3.bdpLogField("mp_name", strLJJ);
            AnchorTextInfo anchorTextInfo = anchorInfo.title;
            if (anchorTextInfo == null || (str7 = anchorTextInfo.content) == null) {
                str7 = "";
            }
            builder3.bdpLogField("transform_mp_name", str7);
            builder3.bdpLogField("is_outer", LJIL(aweme, videoItemParams, strLJIJJLI));
            IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
            if (iIMAwemeIdProvider != null && (messageLJIIL = iIMAwemeIdProvider.LJIIL(aweme)) != null) {
                builder3.bdpLogField("message_id", String.valueOf(messageLJIIL.getMsgId()));
            }
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            if (feedParamLJJ != null) {
                imConversationId = feedParamLJJ.getImConversationId();
            } else {
                imConversationId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(imConversationId)) {
                if (imConversationId == null) {
                    imConversationId = "";
                }
                builder3.bdpLogField("conversation_id", imConversationId);
            }
            FeedParam feedParamLJJ2 = videoItemParams.LJJ();
            if (feedParamLJJ2 != null) {
                imFromUserId = feedParamLJJ2.getImFromUserId();
            } else {
                imFromUserId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(imFromUserId)) {
                if (imFromUserId == null) {
                    imFromUserId = "";
                }
                builder3.bdpLogField("from_uid", imFromUserId);
            }
            FeedParam feedParamLJJ3 = videoItemParams.LJJ();
            if (feedParamLJJ3 != null) {
                imChatType = feedParamLJJ3.getImChatType();
            } else {
                imChatType = null;
            }
            if (StringExtKt.isNotNullOrEmpty(imChatType)) {
                if (imChatType == null) {
                    imChatType = "";
                }
                builder3.bdpLogField("chat_type", imChatType);
            }
            if (mUiModuleBusinessScene == QUIModuleBusinessScene.FEED && !DisableOptimizeGestureSettingsConfig.INSTANCE.isDisable() && (schemaInfoBuild = builder3.build()) != null) {
                JSONObject jsonObjectCustomField = schemaInfoBuild.getJsonObjectCustomField("launch_config");
                if (jsonObjectCustomField == null) {
                    jsonObjectCustomField = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("xscreen_config");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                if (!jSONObjectOptJSONObject.has("optimize_gesture")) {
                    jSONObjectOptJSONObject.put("optimize_gesture", (Object) 1);
                }
                jsonObjectCustomField.put("xscreen_config", jSONObjectOptJSONObject);
                builder3.customField("launch_config", jsonObjectCustomField);
            }
            SchemaInfo schemaInfoBuild2 = builder3.build();
            if (schemaInfoBuild2 == null || (schema = schemaInfoBuild2.toSchema()) == null) {
                schema = "";
            }
            try {
                Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_cooperation_partner_center_ad_id_config", Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
                if (((Boolean) liveSettingValue).booleanValue()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
                    if (schemaInfo != null && Intrinsics.areEqual(schemaInfo.getAppId(), "ttacffda4233d51d45")) {
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ2 == null || awemeRawAdLIZIZ2.getAdId() == null) {
                            strValueOf3 = "";
                        } else {
                            strValueOf3 = String.valueOf(awemeRawAdLIZIZ2.getAdId());
                        }
                        linkedHashMap.put("ad_plan_id", strValueOf3);
                        linkedHashMap.put("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
                        if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                            creativeIdStr = "";
                        }
                        linkedHashMap.put("ad_value", creativeIdStr);
                        Map<String, String> startPageQuery = schemaInfo.getStartPageQuery();
                        if (startPageQuery != null) {
                            linkedHashMap.putAll(startPageQuery);
                        }
                        SchemaInfo.Builder builder4 = new SchemaInfo.Builder(schema);
                        String startPagePath = schemaInfo.getStartPagePath();
                        if (startPagePath != null) {
                            builder4.startPageAndQuery(startPagePath, linkedHashMap);
                        }
                        SchemaInfo schemaInfoBuild3 = builder4.build();
                        if (schemaInfoBuild3 != null && (schema2 = schemaInfoBuild3.toSchema()) != null) {
                            schema = schema2;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.an.min67", "gapro6adidsw", "java/lang/Exception", ProfileManager.VERSION);
            }
            IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
            if (!zLIZJ) {
                str9 = strLJIJJLI;
                str8 = MicroConstants.Scene.FEED_DETAIL;
            } else {
                str8 = MicroConstants.Scene.AD;
            }
            Intrinsics.checkNotNull(str8);
            if (!zLIZJ) {
                str11 = "in_video_tag";
            } else {
                str10 = "ad_40001_dou+";
                str12 = "ad_special";
                strLJIJJLI = "ad_special";
            }
            com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi(str8, str10, str9, str12, strLJIJJLI, str11, DistributeType.NATIVE));
            aVarLIZIZ.LIZ = schema;
            aVarLIZIZ.LIZIZ = extraParamsBuild;
            aVarLIZIZ.LIZ(anchorView.getContext(), new a(this, aweme, str));
            return true;
        }
        return true;
    }
}
