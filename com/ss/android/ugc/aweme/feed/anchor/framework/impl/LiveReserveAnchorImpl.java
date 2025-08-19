package com.ss.android.ugc.aweme.feed.anchor.framework.impl;

import X.AnonymousClass0129;
import X.C1025120cfr;
import X.C1281390jLC;
import X.C1328480kZ9;
import X.C20841816aL;
import X.C2125008Eb;
import X.C946500ad3;
import X.C946510ad4;
import X.C946520ad5;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.base.LiveReverseExtra;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.api.LiveNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.AnchorTextStyle;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.ALambdaS15S0410000_22;
import kotlin.jvm.internal.ALambdaS25S0310000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveReserveAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile LiveReserveAnchorImpl h;
    public Disposable a;
    public Disposable b;
    public LiveReverseExtra c;
    public int d;
    public final int e = AnonymousClass0129.LIZ;
    public final LiveNotice f;
    public final LiveNotice g;

    public static LiveReserveAnchorImpl LJIIIIZZ() {
        if (h == null) {
            synchronized (LiveReserveAnchorImpl.class) {
                if (h == null) {
                    h = new LiveReserveAnchorImpl();
                }
            }
        }
        return h;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13046;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public LiveReserveAnchorImpl() {
        QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.UNINITIALIZE;
        LiveNotice.LIZ.getClass();
        this.f = C946510ad4.LIZ();
        this.g = C946510ad4.LIZIZ();
    }

    public final HashMap<String, String> LJIIIZ(VideoItemParams videoItemParams) {
        String str;
        String string;
        String str2;
        String str3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        String str4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorTextInfo anchorTextInfo2;
        User author;
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from_merge", videoItemParams.getEventType());
        if (C2125008Eb.LIZ(videoItemParams.getAweme())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        LiveReverseExtra liveReverseExtra = this.c;
        String uid = null;
        if (liveReverseExtra != null) {
            string = Long.valueOf(liveReverseExtra.getAppointmentId()).toString();
        } else {
            string = null;
        }
        map.put("appointment_id", String.valueOf(string));
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        map.put("live_anchor_id", String.valueOf(uid));
        if (this.d == 0) {
            str2 = "not_booking";
        } else {
            str2 = "booking";
        }
        map.put("booking_status", str2);
        map.put("announce_type", "single");
        CommonAnchorStruct commonAnchorStruct = videoItemParams.getAweme().commonAnchor;
        String str5 = "";
        if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct2.title) == null || (str3 = anchorTextInfo2.content) == null) {
            str3 = "";
        }
        map.put("anchor_title", str3);
        CommonAnchorStruct commonAnchorStruct2 = videoItemParams.getAweme().commonAnchor;
        if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null && (str4 = anchorTextInfo.content) != null) {
            str5 = str4;
        }
        map.put("anchor_title_tag", str5);
        return map;
    }

    public final void LJIILL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        long appointmentId;
        Aweme aweme = videoItemParams.getAweme();
        if (AnonymousClass0129.LIZ == 4) {
            LJIL(0, videoItemParams, commonAnchorBasicInfoStruct);
            LJIJ(videoItemParams, "livesdk_live_announce_anchor_click");
        } else if (this.b == null && this.d == 0) {
            LiveNotice liveNotice = this.g;
            LiveReverseExtra liveReverseExtra = this.c;
            if (liveReverseExtra != null) {
                appointmentId = liveReverseExtra.getAppointmentId();
            } else {
                appointmentId = 0;
            }
            this.b = liveNotice.subscribeOpt(appointmentId, "others_homepage", "appointment_anchor_point").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS15S0410000_22(videoItemParams, this, commonAnchorBasicInfoStruct, true, aweme, 3), 136), new AConsumerS109S0100000_22((Function1) new ALambdaS25S0310000_22(true, this, videoItemParams, commonAnchorBasicInfoStruct, 5), 136));
        }
    }

    public final void LJIJ(VideoItemParams videoItemParams, String str) {
        String uid;
        String uid2;
        String aid;
        String string;
        String str2;
        User author;
        User author2;
        Aweme aweme = videoItemParams.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid2 = author.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid2);
        eventMapBuilderNewBuilder.appendParam("is_anchor", C2125008Eb.LIZ(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", "appoint_anchor_point");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        eventMapBuilderNewBuilder.appendParam("announce_type", "single");
        LiveReverseExtra liveReverseExtra = this.c;
        if (liveReverseExtra != null) {
            string = Long.valueOf(liveReverseExtra.getAppointmentId()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("appointment_id", string);
        String str3 = "booking";
        if (this.d == 0) {
            str2 = "booking";
        } else {
            str2 = "not_booking";
        }
        eventMapBuilderNewBuilder.appendParam("booking_status", str2);
        if (this.d == 0) {
            str3 = "not_booking";
        }
        eventMapBuilderNewBuilder.appendParam("click_type", str3);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) null);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(!mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl", "com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl", "mobLiveAnchorClick", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Ljava/lang/String;)V", "0");
    }

    public final void LJIJJLI(VideoItemParams videoItemParams, String str) {
        String uid;
        String uid2;
        String aid;
        String string;
        String str2;
        Integer numValueOf;
        Room roomLIZ;
        User author;
        User author2;
        Aweme aweme = videoItemParams.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid2 = author.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid2);
        eventMapBuilderNewBuilder.appendParam("is_anchor", C2125008Eb.LIZ(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", "appoint_anchor_point");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        eventMapBuilderNewBuilder.appendParam("announce_type", "single");
        LiveReverseExtra liveReverseExtra = this.c;
        if (liveReverseExtra != null) {
            string = Long.valueOf(liveReverseExtra.getAppointmentId()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("appointment_id", string);
        if (this.d == 0) {
            str2 = "not_booking";
        } else {
            str2 = "booking";
        }
        eventMapBuilderNewBuilder.appendParam("booking_status", str2);
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            numValueOf = Integer.valueOf(roomLIZ.visibilityRange);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("visibility_range", numValueOf);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) null);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(!mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl", "com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl", "mobLiveAnchorEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LIZLLL(videoItemParams, anchorInfo, mUiModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        LJIJJLI(videoItemParams, "livesdk_live_announce_card_show");
        LiveReverseExtra liveReverseExtra = this.c;
        if (liveReverseExtra != null && liveReverseExtra.getStatus() == 2) {
            LJIJJLI(videoItemParams, "livesdk_live_show");
        }
        return LJIIIZ(videoItemParams);
    }

    public final Boolean LIZJ(Context context, User user, VideoItemParams videoItemParams) {
        String nickname;
        String uid;
        if (user == null || (nickname = user.getNickname()) == null) {
            nickname = "用户";
        }
        Long lValueOf = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        LiveReverseExtra liveReverseExtra = this.c;
        if (liveReverseExtra == null) {
            return null;
        }
        long liveStartTime = liveReverseExtra.getLiveStartTime();
        C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
        String strValueOf = String.valueOf(uid);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from_merge", videoItemParams.getEventType());
        pairArr[1] = TuplesKt.to("enter_method", "appoint_anchor_point");
        LiveReverseExtra liveReverseExtra2 = this.c;
        if (liveReverseExtra2 != null) {
            lValueOf = Long.valueOf(liveReverseExtra2.getAppointmentId());
        }
        pairArr[2] = TuplesKt.to("appointment_id", String.valueOf(lValueOf));
        return Boolean.valueOf(c20841816aLLLD.LIZ(context, liveStartTime, strValueOf, nickname, MapsKt__MapsKt.mutableMapOf(pairArr)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r7, com.ss.android.ugc.aweme.feed.model.VideoItemParams r8, boolean r9) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.anchor.base.LiveReverseExtra r0 = r6.c
            r1 = 0
            r5 = 1
            if (r0 == 0) goto Lf
            boolean r0 = r0.getSubscribe()
            if (r7 != r0) goto Lf
            if (r9 != 0) goto Lf
            return
        Lf:
            r6.d = r7
            com.ss.android.ugc.aweme.feed.anchor.base.LiveReverseExtra r0 = r6.c
            if (r0 == 0) goto L1b
            if (r7 != r5) goto L18
            r1 = 1
        L18:
            r0.setSubscribe(r1)
        L1b:
            X.0cfr r0 = r8.feedItemFragment
            r4 = 0
            if (r0 != 0) goto L68
            r0 = r4
        L21:
            r3 = r4
        L22:
            java.lang.String r2 = "#BFFFFFFF"
            if (r7 != r5) goto L38
            if (r3 == 0) goto L32
            com.ss.ugc.aweme.AnchorTextStyle r1 = r3.textStyle
            if (r1 == 0) goto L2e
            r1.fontColor = r2
        L2e:
            java.lang.String r1 = "已预约"
            r3.content = r1
        L32:
            if (r0 == 0) goto L37
            r0.LLLLZLLLI(r3)
        L37:
            return
        L38:
            if (r0 == 0) goto L46
            com.ss.ugc.aweme.AnchorTextInfo r4 = r0.getSuffix()
            if (r4 == 0) goto L46
            com.ss.ugc.aweme.AnchorTextStyle r1 = r4.textStyle
            if (r1 == 0) goto L46
            r1.fontColor = r2
        L46:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r8.getAweme()
            java.lang.String r1 = "getAweme(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            boolean r1 = X.C946500ad3.LIZ(r2)
            if (r1 == 0) goto L61
            if (r4 == 0) goto L5b
            java.lang.String r1 = "点击预约"
            r4.content = r1
        L5b:
            if (r0 == 0) goto L37
            r0.LLLLZLLLI(r4)
            return
        L61:
            if (r4 == 0) goto L5b
            java.lang.String r1 = "去预约"
            r4.content = r1
            goto L5b
        L68:
            X.0tQi r1 = X.C1328480kZ9.LIZ(r0)
            java.lang.Class<X.19Ka> r0 = X.InterfaceC21562519Ka.class
            X.03Hy r0 = r1.getAbility(r0)
            X.19Ka r0 = (X.InterfaceC21562519Ka) r0
            if (r0 == 0) goto L21
            com.ss.ugc.aweme.AnchorTextInfo r3 = r0.getSuffix()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl.LIZLLL(int, com.ss.android.ugc.aweme.feed.model.VideoItemParams, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJ(long r8, X.C1281390jLC r10, com.ss.android.ugc.aweme.feed.model.VideoItemParams r11) {
        /*
            r0 = 0
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r0)
            java.lang.String r0 = "m.l.live.plugin"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.reportPluginsTrigger(r0, r10)
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r11.getAweme()
            r5 = 0
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            r4 = 0
            if (r0 == 0) goto La2
            if (r7 == 0) goto L9a
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            if (r0 == 0) goto L9a
            long r1 = r0.roomId
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 != 0) goto L9a
        L27:
            com.ss.android.ugc.aweme.profile.model.User r3 = r7.getAuthor()
            if (r3 == 0) goto L3b
        L2d:
            long r1 = r3.roomId
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L3b
            java.lang.String r2 = "author room id empty"
            r1 = 3
            java.lang.String r0 = "LiveReserveAnchorImpl"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
        L3b:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            if (r7 == 0) goto L98
            java.lang.String r1 = r7.getAid()
        L46:
            java.lang.String r0 = "live.intent.extra.ENTER_AWEME_ID"
            r5.putString(r0, r1)
            if (r7 == 0) goto L96
            java.lang.String r1 = r7.getRequestId()
        L51:
            java.lang.String r0 = "live.intent.extra.REQUEST_ID"
            r5.putString(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "appoint_anchor_point"
            r5.putString(r1, r0)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            if (r7 == 0) goto L77
            java.lang.String r0 = r7.getLiveReaSon()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L77
            java.lang.String r1 = "live_reason"
            java.lang.String r0 = r7.getLiveReaSon()
            r2.putString(r1, r0)
        L77:
            java.lang.String r0 = "live.intent.extra.ENTER_LIVE_EXTRA"
            r5.putBundle(r0, r2)
            androidx.fragment.app.Fragment r0 = r11.fragment
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = r11.getEventType()
            X.C928740aAP.LJII(r1, r4, r3, r0, r5)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            r0.LLIILZL()
            X.1G0p r0 = X.C2329561G0p.LIZ
            r0.LIZLLL(r10)
            return
        L96:
            r1 = r4
            goto L51
        L98:
            r1 = r4
            goto L46
        L9a:
            com.ss.android.ugc.aweme.profile.model.User r3 = new com.ss.android.ugc.aweme.profile.model.User
            r3.<init>()
            r3.roomId = r8
            goto L2d
        La2:
            if (r7 != 0) goto L27
            r3 = r4
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl.LJJ(long, X.0jLC, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    public final void LJIL(int i, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String str;
        String str2;
        String str3;
        String uid;
        String nickname;
        String string;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        User author;
        UrlModel avatarMedium;
        List<String> urlList;
        AnchorAction anchorAction = commonAnchorBasicInfoStruct.action;
        String string2 = null;
        if (anchorAction != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        Uri uri = Uri.parse(str);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null && (avatarMedium = author.getAvatarMedium()) != null && (urlList = avatarMedium.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str2 = null;
        }
        try {
            CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
            if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) != null) {
                str3 = commonAnchorBasicInfoStruct2.extra;
            } else {
                str3 = null;
            }
            LiveReverseExtra liveReverseExtra = (LiveReverseExtra) GsonUtil.fromJson(str3, LiveReverseExtra.class);
            Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("url")).buildUpon();
            String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("enter_from_merge", eventType).appendQueryParameter("enter_method", "appoint_anchor_point").appendQueryParameter("item_id", aweme.getAid());
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                uid = author2.getUid();
            } else {
                uid = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", uid).appendQueryParameter("anchor_avatar", str2);
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                nickname = author3.getNickname();
            } else {
                nickname = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("anchor_nickname", nickname).appendQueryParameter("open_toast", String.valueOf(i)).appendQueryParameter("is_ordered", String.valueOf(this.d));
            if (liveReverseExtra != null) {
                string = Long.valueOf(liveReverseExtra.getAppointmentId()).toString();
            } else {
                string = null;
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("appointment_id", string);
            if (liveReverseExtra != null) {
                string2 = Long.valueOf(liveReverseExtra.getLiveStartTime()).toString();
            }
            Uri uriBuild = builderAppendQueryParameter4.appendQueryParameter("live_start_time", string2).build();
            Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
            Intrinsics.checkNotNull(uri);
            Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
            if (queryParameterNamesSafely != null) {
                for (String str4 : queryParameterNamesSafely) {
                    if (Intrinsics.areEqual(str4, "url")) {
                        builderClearQuery.appendQueryParameter("url", uriBuild.toString());
                    } else {
                        builderClearQuery.appendQueryParameter(str4, uri.getQueryParameter(str4));
                    }
                }
            }
            SmartRouter.buildRoute(videoItemParams.fragment.getContext(), builderClearQuery.build().toString()).open();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.liv380", "opsc", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("LiveReserveAnchorImpl", "GsonUtil.fromJson(extra, LiveReverseExtra::class.java) exception");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LJIIIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIJJI(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.b = null;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, final VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, final CommonAnchorBasicInfoStruct anchorInfo) {
        boolean z;
        Disposable disposableSubscribe;
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber;
        Observable<LiveSubscriberJsEvent> observableObserveOn;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Aweme aweme = videoItemParams.getAweme();
        LiveReverseExtra liveReverseExtra = this.c;
        if (liveReverseExtra != null && liveReverseExtra.getStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            LiveReverseExtra liveReverseExtra2 = this.c;
            long roomId = 0;
            if (liveReverseExtra2 != null && liveReverseExtra2.getRoomId() == 0) {
                return true;
            }
            LiveOuterService.LLLLLLIL().isLiveAvailable();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                LiveReverseExtra liveReverseExtra3 = this.c;
                if (liveReverseExtra3 != null) {
                    roomId = liveReverseExtra3.getRoomId();
                }
                LJJ(roomId, new C1281390jLC(videoItemParams.getEventType(), "appoint_anchor_point", ""), videoItemParams);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return true;
        }
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (observableRegisterJsEventSubscriber = iLiveOuterServiceLLLLLLIL.registerJsEventSubscriber("ANCHOR_JS_SUBSCRIBE_EVENT")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS100S0400000_22(this, videoItemParams, anchorInfo, aweme, 13), 136), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(151), 136));
        } else {
            disposableSubscribe = null;
        }
        this.a = disposableSubscribe;
        Intrinsics.checkNotNull(aweme);
        if ((C946500ad3.LIZ(aweme) || AnonymousClass0129.LIZ == 4) && this.d == 0) {
            if (!AccountProxyService.userService().isLogin()) {
                Context context = videoItemParams.fragment.getContext();
                String eventType = videoItemParams.getEventType();
                if (eventType != null) {
                    str = eventType;
                }
                AccountProxyService.showLogin(context, str, "appoint_anchor_point", null, new AccountProxyService.OnLoginCallback() { // from class: X.0ad2
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LJIILL(videoItemParams, anchorInfo);
                    }
                });
                return true;
            }
            LJIILL(videoItemParams, anchorInfo);
            return true;
        }
        LJIL(0, videoItemParams, anchorInfo);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean] */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        InterfaceC21562519Ka interfaceC21562519Ka;
        ?? subscribe;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        int subscribe2 = 0;
        int subscribe3 = 0;
        try {
            LiveReverseExtra liveReverseExtra = (LiveReverseExtra) GsonUtil.fromJson(anchorInfo.extra, LiveReverseExtra.class);
            this.c = liveReverseExtra;
            if (liveReverseExtra == null) {
                subscribe = 0;
            } else {
                subscribe = liveReverseExtra.getSubscribe();
            }
            this.d = subscribe;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.liv380", "oancbi", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("LiveReserveAnchorImpl", "anchorExtra parse fail");
        }
        LiveReverseExtra liveReverseExtra2 = this.c;
        if (liveReverseExtra2 != null && liveReverseExtra2.getStatus() == 2) {
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null && (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class)) != null) {
                AnchorTextInfo suffix = interfaceC21562519Ka.getSuffix();
                if (suffix != null) {
                    AnchorTextStyle anchorTextStyle = suffix.textStyle;
                    if (anchorTextStyle != null) {
                        anchorTextStyle.fontColor = "#BFFFFFFF";
                    }
                    suffix.content = "直播中";
                }
                if (interfaceC21562519Ka != null) {
                    interfaceC21562519Ka.LLLLZLLLI(suffix);
                    return;
                }
                return;
            }
            return;
        }
        int i = this.e;
        int i2 = AnonymousClass0129.LIZ;
        if (i != 1) {
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            if (!C946500ad3.LIZ(aweme)) {
                if (AnonymousClass0129.LIZ == 4) {
                    LiveReverseExtra liveReverseExtra3 = this.c;
                    if (liveReverseExtra3 != null) {
                        subscribe3 = liveReverseExtra3.getSubscribe();
                    }
                    LIZLLL(subscribe3, videoItemParams, true);
                    return;
                }
                return;
            }
        }
        LiveReverseExtra liveReverseExtra4 = this.c;
        if (liveReverseExtra4 != null) {
            subscribe2 = liveReverseExtra4.getSubscribe();
        }
        LIZLLL(subscribe2, videoItemParams, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
