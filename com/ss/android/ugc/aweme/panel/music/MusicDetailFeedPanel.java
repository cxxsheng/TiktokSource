package com.ss.android.ugc.aweme.panel.music;

import X.AbstractC1335940klB;
import X.C0G0D;
import X.C0G0E;
import X.C0G2W;
import X.C1024360ced;
import X.C1281390jLC;
import X.C1335890kl6;
import X.C1335900kl7;
import X.C1337380knV;
import X.C2125108Ec;
import X.C21621719cq;
import X.C2252381Cz3;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicAbilityService;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFeedParam;
import com.ss.android.ugc.aweme.panel.DetailPanelNetworkManager;
import com.ss.android.ugc.aweme.panel.api.InflowType;
import com.ss.android.ugc.aweme.panel.creative.CollectApi;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicDetailFeedPanel extends AbstractC1335940klB {
    public Music r4;
    public final DetailPanelNetworkManager s4;
    public int t4;
    public long u4;

    @Override // X.AbstractC1335940klB, com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final int B() {
        return this.t4;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
        T();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        this.s4.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void I() {
        Activity activity = getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        S(activity, fragment, this.r4, getCurrentAweme(), this.P2, this.T2, this.mCurrentPosition, getCurrentAwemeId());
    }

    public final void T() {
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        Aweme currentAweme = getCurrentAweme();
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.MUSIC_DETAIL_FEED;
        boolean zLIZLLL = iSocialCameraFollowShootServiceLJ.LIZLLL(currentAweme, null, null, null, page);
        J(zLIZLLL);
        if (zLIZLLL) {
            c2252381Cz3.LJ().LJFF(this.P3, page);
        }
    }

    @Override // X.AbstractC1335940klB, com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void A() {
        super.A();
        this.u4 = System.currentTimeMillis();
        Music music = this.r4;
        if (music != null) {
            music.setCollectStatus(1);
            CollectApi.LIZ.getClass();
            C0G0E.LIZ(C0G0E.LIZIZ(C0G2W.LIZIZ.musicCollectV1(music.getMid(), 1, getCurrentAwemeId(), 26))).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(music, this, 60), 76), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 301), 76));
        }
        P(true);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void G() {
        Boolean boolValueOf;
        MusicDetailFeedParam musicDetailFeedParam;
        FeedParam feedParam = this.P2;
        Serializable serializable = null;
        Music music = null;
        if ((feedParam instanceof MusicDetailFeedParam) && (musicDetailFeedParam = (MusicDetailFeedParam) feedParam) != null) {
            boolValueOf = Boolean.valueOf(musicDetailFeedParam.isMultiDetail());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                music = currentAweme.getMusic();
            }
        } else {
            Bundle bundle = this.T2;
            if (bundle != null) {
                serializable = bundle.getSerializable("feed_data_music");
            }
            music = (Music) serializable;
        }
        this.r4 = music;
        if (music != null && music.isCollected()) {
            L();
        } else {
            M();
        }
    }

    @Override // X.AbstractC1335940klB, com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void K() {
        super.K();
        Music music = this.r4;
        if (music != null) {
            music.setCollectStatus(0);
            CollectApi.LIZ.getClass();
            C0G0E.LIZ(C0G0E.LIZIZ(C0G2W.LIZIZ.musicCollectV1(music.getMid(), 0, getCurrentAwemeId(), 26))).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(music, this, 61), 76), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 302), 76));
        }
        P(false);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV
    public final void x(View view) {
        G();
        C2252381Cz3.LIZIZ.LJ().LJFF(this.P3, ISocialCameraFollowShootService.Page.MUSIC_DETAIL_FEED);
        T();
    }

    public final void P(boolean z) {
        String mid;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Long lValueOf;
        Long lValueOf2;
        String str;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct3;
        Aweme currentAweme = getCurrentAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "music_feed");
        Music music = this.r4;
        Long lValueOf3 = null;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "music_detail");
        if (currentAweme != null) {
            try {
                JSONObject videoTagsV2Json = currentAweme.getVideoTagsV2Json();
                if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level3")) != null && (strOptString = jSONObjectOptJSONObject.optString("tag_id")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    eventMapBuilderNewBuilder.appendParam("music_tag_id", strOptString);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.mu.mus75", "mcol1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (currentAweme != null && (unifiedMusicGroupStruct3 = currentAweme.unifiedMusicGroup) != null) {
            lValueOf = Long.valueOf(unifiedMusicGroupStruct3.ugId);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("ugid", lValueOf);
        if (currentAweme != null && (unifiedMusicGroupStruct2 = currentAweme.unifiedMusicGroup) != null) {
            lValueOf2 = Long.valueOf(unifiedMusicGroupStruct2.majorUgId);
        } else {
            lValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("major_ug_id", lValueOf2);
        if (currentAweme != null && (unifiedMusicGroupStruct = currentAweme.unifiedMusicGroup) != null) {
            lValueOf3 = Long.valueOf(unifiedMusicGroupStruct.minorUgId);
        }
        eventMapBuilderNewBuilder.appendParam("minor_ug_id", lValueOf3);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.P2.logExtra);
        if (z) {
            str = "favourite_song";
        } else {
            str = "cancel_favourite_song";
        }
        TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), F(currentAweme), "com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel", "com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel", "mobCollect", "(Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailFeedPanel(FeedParam feedParam, Bundle bundle) {
        super(feedParam, bundle);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.s4 = new DetailPanelNetworkManager();
        this.t4 = R.string.__res_0x7f1123cf;
    }

    public final HashMap<String, String> O(Aweme aweme, FeedParam feedParam) {
        String str;
        HashMap<String, String> map = new HashMap<>();
        CommonUtilsKt.LIZ(map, C21621719cq.LJII(aweme, feedParam));
        if (feedParam instanceof MusicDetailFeedParam) {
            String musicUnavailableReason = ((MusicDetailFeedParam) feedParam).getMusicUnavailableReason();
            if (musicUnavailableReason == null) {
                musicUnavailableReason = "";
            }
            map.put("not_available_reason", musicUnavailableReason);
        }
        if (aweme != null && (str = aweme.musicDetailMoreItemRecallSource) != null) {
            map.put("recall_source", str);
        }
        map.putAll(C());
        return map;
    }

    @Override // X.AbstractC1338620kpV
    public final void v(Aweme aweme, FeedParam feedParam) {
        String eventType;
        InflowType inflowType;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "single_song_loadmore_feed")) {
            inflowType = InflowType.MUSIC_RELATED_FEED;
        } else {
            inflowType = InflowType.MUSIC;
        }
        this.s4.LIZLLL(aweme, feedParam, inflowType, O(aweme, feedParam), new ALambdaS965S0100000_28(this, 27));
    }

    public final void Q(int i, int i2, long j) {
        String mid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Music music = this.r4;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("to_collect", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("material_type", "music");
        eventMapBuilderNewBuilder.appendParam("from_detail_page", "music_feed_page");
        eventMapBuilderNewBuilder.appendParam("status", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_detail_page_collect", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel", "com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel", "mobCollectPerformance", "(IJI)V", "0");
    }

    public static void N(Activity activity, String str, C2125108Ec c2125108Ec, C1337380knV c1337380knV) {
        Integer numLIZLLL;
        String strLIZJ;
        if (c2125108Ec != null && (numLIZLLL = c2125108Ec.LIZLLL()) != null && numLIZLLL.intValue() == 0 && (strLIZJ = c2125108Ec.LIZJ()) != null && strLIZJ.length() != 0) {
            C1281390jLC c1281390jLC = new C1281390jLC("music_feed", "startRecord", "音乐详情页内流页");
            String strLIZJ2 = c2125108Ec.LIZJ();
            strLIZJ2.toString();
            C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
            if (c2252381Cz3.LJ().LIZ(str, strLIZJ2, ISocialCameraFollowShootService.EnterFrom.MUSIC_DETAIL_FEED)) {
                c2252381Cz3.LIZLLL().LJI(activity, strLIZJ2, new SocialCameraConfig(SocialCameraCreationType.FOLLOW_SHOOT, SocialCameraFeatureType.FOLLOW_SHOOT, SocialCameraFlowType.FOLLOW_SHOOT));
                return;
            }
            C1335900kl7 c1335900kl7 = C1335900kl7.LIZ;
            String strLIZJ3 = c2125108Ec.LIZJ();
            strLIZJ3.toString();
            c1335900kl7.getClass();
            C1335900kl7.LIZ(activity, c1281390jLC, strLIZJ3);
            return;
        }
        c1337380knV.LIZ(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(final Activity activity, Fragment fragment, Music music, Aweme aweme, FeedParam feedParam, Bundle bundle, int i, final String str) {
        String aid;
        String eventType;
        InflowType inflowType;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "default";
        final C1337380knV c1337380knV = new C1337380knV(activity, fragment, music, getAweme(), feedParam, "music_feed", bundle, i);
        if (music != null) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IMusicAbilityService iMusicAbilityService = (IMusicAbilityService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicAbilityService.class));
            if (iMusicAbilityService != null) {
                MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
                if (musicModelConvertToMusicModel == null) {
                    musicModelConvertToMusicModel = new MusicModel();
                }
                if (!iMusicAbilityService.LIZ(musicModelConvertToMusicModel, activity, true)) {
                    return;
                }
            } else {
                return;
            }
        }
        DetailPanelNetworkManager detailPanelNetworkManager = this.s4;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C2125108Ec c2125108EcLIZIZ = detailPanelNetworkManager.LIZIZ(String.valueOf(aid));
        if (c2125108EcLIZIZ != null) {
            objectRef.element = "preload_schema";
            N(activity, str, c2125108EcLIZIZ, c1337380knV);
        } else {
            this.s4.LIZ();
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = null;
            }
            if (Intrinsics.areEqual(eventType, "single_song_loadmore_feed")) {
                inflowType = InflowType.MUSIC_RELATED_FEED;
            } else {
                inflowType = InflowType.MUSIC;
            }
            this.s4.LIZLLL(aweme, feedParam, inflowType, O(aweme, feedParam), new Function2<C2125108Ec, C1335890kl6, Unit>() { // from class: com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel$startRecordWithParams$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C2125108Ec c2125108Ec, C1335890kl6 c1335890kl6) {
                    C2125108Ec res = c2125108Ec;
                    C1335890kl6 req = c1335890kl6;
                    Intrinsics.checkNotNullParameter(res, "res");
                    Intrinsics.checkNotNullParameter(req, "req");
                    this.this$0.s4.getClass();
                    DetailPanelNetworkManager.LIZJ("music_inflow", req, res);
                    objectRef.element = "timely_schema";
                    MusicDetailFeedPanel musicDetailFeedPanel = this.this$0;
                    Activity activity2 = activity;
                    String str2 = str;
                    C1337380knV c1337380knV2 = c1337380knV;
                    musicDetailFeedPanel.getClass();
                    MusicDetailFeedPanel.N(activity2, str2, res, c1337380knV2);
                    return Unit.INSTANCE;
                }
            });
        }
        C1335900kl7 c1335900kl7 = C1335900kl7.LIZ;
        String str2 = (String) objectRef.element;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid2 = currentAweme.getAid();
        }
        String strValueOf = String.valueOf(aid2);
        c1335900kl7.getClass();
        C1335900kl7.LIZJ("music_detail", str2, strValueOf);
    }
}
