package com.bytedance.android.livesdk.livecommerce.playback.main;

import X.C0OF1;
import X.C0OFF;
import X.C0OFO;
import X.C0OFR;
import X.C0OFS;
import X.C0OG0;
import X.C1121920fBz;
import X.C1121930fC0;
import X.C2330211G3c;
import X.C548130LUy;
import X.C620210OEe;
import X.C620430OFa;
import X.C620460OFd;
import X.C620470OFe;
import X.C620480OFf;
import X.C620510OFi;
import X.C620530OFk;
import X.C620550OFm;
import X.C620570OFo;
import X.C620580OFp;
import X.C620600OFr;
import X.InterfaceC620350OEs;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.constant.ECSceneIdsKt;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.playback.LogExtraDataKt;
import com.bytedance.android.ec.model.playback.PlaybackEventExtraData;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.playback.applog.ExplainPlayBackPDPEntryLogExtra;
import com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ExplainPlaybackViewModel extends QStateViewModel<C0OF1> {
    public final InterfaceC620350OEs d;
    public final Bundle e;
    public volatile boolean f;
    public final boolean g;
    public C620530OFk h;
    public ExplainPlaybackFinalParams i;
    public String j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6831m;
    public final Lazy n;
    public int o;
    public final Lazy p;
    public C0OFS q;

    public final boolean dl1() {
        LogExtraData logExtraData;
        C620530OFk c620530OFk = this.h;
        if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
            return LogExtraDataKt.isFromProductDetail(logExtraData);
        }
        return false;
    }

    public static boolean al1() {
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getECOM_ENABLE_REPLAY_SUBTITLE() && !eCLiveABUtils.getECOM_ENABLE_REPLAY_INTERACTION()) {
            return true;
        }
        return false;
    }

    public final boolean cl1() {
        PlaybackEventExtraData playbackEventExtraData;
        String fromLive;
        C620530OFk c620530OFk = this.h;
        if (c620530OFk == null || (playbackEventExtraData = c620530OFk.LJ) == null || (fromLive = playbackEventExtraData.getFromLive()) == null || !fromLive.equals(ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public final void gl1() {
        LogExtraData logExtraData;
        ExplainPlaybackFinalParams explainPlaybackFinalParams;
        ExplainPlaybackVideoInfo videoInfo;
        String playUrl;
        ((Set) this.f6831m.getValue()).clear();
        ExplainPlaybackFinalParams explainPlaybackFinalParams2 = this.i;
        boolean z = false;
        if (explainPlaybackFinalParams2 != null && (videoInfo = explainPlaybackFinalParams2.getVideoInfo()) != null && (playUrl = videoInfo.getPlayUrl()) != null && playUrl.length() == 0) {
            z = true;
        }
        String enterScene = null;
        if (z && ((explainPlaybackFinalParams = this.i) == null || explainPlaybackFinalParams.getVideoInfoV2() == null)) {
            C620210OEe.LIZIZ("ExplainPlaybackViewModel", "reloadVideo failed, videoInfo is null");
            return;
        }
        C2330211G3c.LIZLLL(this, new C0OFR() { // from class: X.0OFj
        });
        if (!ExplainPlaybackUtils.LIZLLL()) {
            C620530OFk c620530OFk = this.h;
            if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
                enterScene = logExtraData.getEnterScene();
            }
            if (!ExplainPlaybackUtils.LJ(enterScene)) {
                setState(new ALambdaS898S0100000_14(this, 104));
                return;
            }
        }
        setState(new ALambdaS898S0100000_14(this, 103));
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$1, reason: invalid class name */
    /* loaded from: classes19.dex */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C620470OFe, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ExplainPlaybackViewModel.class, "tryMute", "tryMute(Lcom/bytedance/android/livesdk/livecommerce/playback/main/ExplainPlaybackEvent$TryMuteEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C620470OFe c620470OFe) {
            invoke2(c620470OFe);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C620470OFe p0) {
            AudioManager audioManager;
            Object systemService;
            AudioManager audioManager2;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            try {
                if (p0.LIZ) {
                    Context contextLIZIZ = ExplainPlaybackUtils.LIZIZ();
                    if (contextLIZIZ == null) {
                        systemService = null;
                    } else {
                        try {
                            systemService = contextLIZIZ.getSystemService("audio");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.co.au.aud30", "reaufoc", "java/lang/Exception", ProfileManager.VERSION);
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            ECExceptionMonitor.ensureNotReachHere(message);
                            return;
                        }
                    }
                    if (systemService instanceof AudioManager) {
                        audioManager2 = (AudioManager) systemService;
                    } else {
                        audioManager2 = null;
                    }
                    C1121920fBz.LIZ = audioManager2;
                    if (Build.VERSION.SDK_INT >= 26) {
                        AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
                        C1121930fC0 c1121930fC0 = C1121920fBz.LIZLLL;
                        if (c1121930fC0 != null) {
                            CallbackContextCarrier.captureAndSet(c1121930fC0);
                        }
                        AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(c1121930fC0).build();
                        C1121920fBz.LIZIZ = audioFocusRequestBuild;
                        AudioManager audioManager3 = C1121920fBz.LIZ;
                        if (audioManager3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager3, audioFocusRequestBuild);
                            return;
                        }
                        return;
                    }
                    AudioManager audioManager4 = C1121920fBz.LIZ;
                    if (audioManager4 != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager4, C1121920fBz.LIZLLL, 3, 1))) != null) {
                        numValueOf.intValue();
                        return;
                    }
                    return;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        AudioFocusRequest audioFocusRequest = C1121920fBz.LIZIZ;
                        if (audioFocusRequest != null && (audioManager = C1121920fBz.LIZ) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager, audioFocusRequest);
                        }
                        C1121920fBz.LIZIZ = null;
                    } else {
                        C1121930fC0 c1121930fC02 = C1121920fBz.LIZLLL;
                        AudioManager audioManager5 = C1121920fBz.LIZ;
                        if (audioManager5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager5, c1121930fC02);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.co.au.aud30", "abaaufoc", "java/lang/Exception", ProfileManager.VERSION);
                }
            } finally {
                C1121920fBz.LIZ = null;
                ((ArrayList) C1121920fBz.LIZJ).clear();
            }
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C620460OFd, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ExplainPlaybackViewModel.class, "showLoading", "showLoading(Lcom/bytedance/android/livesdk/livecommerce/playback/main/ExplainPlaybackEvent$ToShowLoading;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C620460OFd c620460OFd) {
            invoke2(c620460OFd);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C620460OFd p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            QStateViewModel qStateViewModel = (QStateViewModel) this.receiver;
            qStateViewModel.getClass();
            qStateViewModel.setState(new ALambdaS898S0100000_14(p0, 105));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$3, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C620480OFf, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, ExplainPlaybackViewModel.class, "hideBackgroundEvent", "hideBackgroundEvent(Lcom/bytedance/android/livesdk/livecommerce/playback/main/ExplainPlaybackEvent$HideBackgroundEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C620480OFf c620480OFf) {
            invoke2(c620480OFf);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C620480OFf p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            QStateViewModel qStateViewModel = (QStateViewModel) this.receiver;
            qStateViewModel.getClass();
            qStateViewModel.setState(AFLambdaS368S0000000_14.get$arr$(67));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$4, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<C620510OFi, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, ExplainPlaybackViewModel.class, "hasShowedAnchorEvent", "hasShowedAnchorEvent(Lcom/bytedance/android/livesdk/livecommerce/playback/main/ExplainPlaybackEvent$HasShowedAnchorEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C620510OFi c620510OFi) {
            invoke2(c620510OFi);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C620510OFi p0) {
            LogExtraData logExtraData;
            Intrinsics.checkNotNullParameter(p0, "p0");
            ExplainPlaybackViewModel explainPlaybackViewModel = (ExplainPlaybackViewModel) this.receiver;
            C620530OFk c620530OFk = explainPlaybackViewModel.h;
            if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
                logExtraData.setNeedShowAnchorPage(Boolean.FALSE);
            }
            explainPlaybackViewModel.setState(AFLambdaS368S0000000_14.get$arr$(66));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$5, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<C620430OFa, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, ExplainPlaybackViewModel.class, "onPlaySuccess", "onPlaySuccess(Lcom/bytedance/android/livesdk/livecommerce/playback/main/ExplainPlaybackEvent$PlaySuccessEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C620430OFa c620430OFa) {
            invoke2(c620430OFa);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C620430OFa p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ExplainPlaybackViewModel explainPlaybackViewModel = (ExplainPlaybackViewModel) this.receiver;
            C0OFS c0ofs = explainPlaybackViewModel.q;
            if (c0ofs != null) {
                QmiHandler.removeCallbacks2((Handler) explainPlaybackViewModel.p.getValue(), c0ofs);
            }
            explainPlaybackViewModel.q = null;
        }
    }

    public final boolean el1(ExplainPlaybackVideoInfo explainPlaybackVideoInfo) {
        if (explainPlaybackVideoInfo == null || explainPlaybackVideoInfo.getVideoId().length() <= 0) {
            return false;
        }
        return ((Set) this.f6831m.getValue()).contains(explainPlaybackVideoInfo.getVideoId());
    }

    public final void Zk1(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("ecom_scene_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        List<String> listEcomSceneIdsToList = ECSceneIdsKt.ecomSceneIdsToList(strOptString);
        if (!EComABUtils.isUseOriginEcomSceneId() || listEcomSceneIdsToList == null || listEcomSceneIdsToList.isEmpty()) {
            listEcomSceneIdsToList.add("1076");
        }
        this.l = ECSceneIdsKt.listToEcomSceneIds(listEcomSceneIdsToList);
        jSONObject.put("ecom_scene_id", ECSceneIdsKt.listToEcomSceneIds(listEcomSceneIdsToList));
    }

    public final void fl1(int i, ECUIPromotion eCUIPromotion) {
        this.o = i;
        if (!ECLiveABUtils.INSTANCE.getECOM_ENABLE_REPLAY_INTERACTION()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(C548130LUy.LIZ(this), null, null, new ExplainPlaybackViewModel$onProductCardShow$1(this, i, eCUIPromotion, null), 3, null);
    }

    public final void bl1(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo) {
        LogExtraData logExtraData;
        PlaybackEventExtraData playbackEventExtraData;
        String promotionId;
        String productId;
        Map<String, String> eventParams;
        ExplainPlayBackPDPEntryLogExtra explainPlayBackPDPEntryLogExtra;
        String fragmentId;
        C620530OFk c620530OFk = this.h;
        String fragmentId2 = null;
        if (c620530OFk != null) {
            logExtraData = c620530OFk.LIZLLL;
            playbackEventExtraData = c620530OFk.LJ;
        } else {
            logExtraData = null;
            playbackEventExtraData = null;
        }
        if (eCUIPromotion != null) {
            promotionId = eCUIPromotion.getPromotionId();
            productId = eCUIPromotion.getProductId();
            eventParams = eCUIPromotion.getEventParams();
        } else {
            promotionId = null;
            productId = null;
            eventParams = null;
        }
        C620600OFr c620600OFr = new C620600OFr(promotionId, productId, eventParams);
        C620530OFk c620530OFk2 = this.h;
        if (c620530OFk2 != null) {
            explainPlayBackPDPEntryLogExtra = c620530OFk2.LJFF;
        } else {
            explainPlayBackPDPEntryLogExtra = null;
        }
        C620580OFp c620580OFp = new C620580OFp(c620600OFr, logExtraData, playbackEventExtraData, explainPlayBackPDPEntryLogExtra);
        if (explainPlaybackVideoInfo != null) {
            fragmentId = explainPlaybackVideoInfo.getFragmentId();
        } else {
            fragmentId = null;
        }
        if (!TextUtils.isEmpty(fragmentId) && logExtraData != null) {
            if (explainPlaybackVideoInfo != null) {
                fragmentId2 = explainPlaybackVideoInfo.getFragmentId();
            }
            logExtraData.setFragmentId(fragmentId2);
        }
        C0OG0 c0og0 = C0OG0.LIZ;
        C620570OFo replayTracker = C620550OFm.LIZ(c620580OFp);
        Intrinsics.checkNotNullParameter(replayTracker, "replayTracker");
        C0OG0.LIZIZ = replayTracker;
    }

    public static void hl1(JSONObject jSONObject, ExplainPlaybackRequest explainPlaybackRequest) throws JSONException {
        String roomId;
        String promotionId;
        String authorId;
        String promotionId2;
        String roomId2;
        C620210OEe.LIZIZ("ExplainPlaybackViewModel", "replacePromotionIdAndRoomId");
        String strOptString = jSONObject.optString("room_id");
        String authorId2 = null;
        if (explainPlaybackRequest != null) {
            roomId = explainPlaybackRequest.getRoomId();
        } else {
            roomId = null;
        }
        if (!Intrinsics.areEqual(strOptString, roomId) && explainPlaybackRequest != null && (roomId2 = explainPlaybackRequest.getRoomId()) != null && roomId2.length() > 0) {
            jSONObject.put("room_id", explainPlaybackRequest.getRoomId());
        }
        String strOptString2 = jSONObject.optString("promotion_id");
        if (explainPlaybackRequest != null) {
            promotionId = explainPlaybackRequest.getPromotionId();
        } else {
            promotionId = null;
        }
        if (!Intrinsics.areEqual(strOptString2, promotionId) && explainPlaybackRequest != null && (promotionId2 = explainPlaybackRequest.getPromotionId()) != null && promotionId2.length() > 0) {
            jSONObject.put("promotion_id", explainPlaybackRequest.getPromotionId());
        }
        String strOptString3 = jSONObject.optString("anchor_id");
        if (explainPlaybackRequest != null) {
            authorId2 = explainPlaybackRequest.getAuthorId();
        }
        if (!Intrinsics.areEqual(strOptString3, authorId2) && explainPlaybackRequest != null && (authorId = explainPlaybackRequest.getAuthorId()) != null && authorId.length() > 0) {
            jSONObject.put("anchor_id", explainPlaybackRequest.getAuthorId());
        }
    }

    public final void jl1(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
        String enterScene;
        LogExtraData logExtraData;
        if (!ExplainPlaybackUtils.LIZLLL()) {
            C620530OFk c620530OFk = this.h;
            if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
                enterScene = logExtraData.getEnterScene();
            } else {
                enterScene = null;
            }
            if (!ExplainPlaybackUtils.LJ(enterScene)) {
                setState(new ALambdaS237S0300000_14(explainPlaybackVideoInfo, (ExplainPlaybackVideoInfo) eCReplayVideo, (ECReplayVideo) list, (List<ExplainReplaySubTitle>) 18));
                return;
            }
        }
        setState(new ALambdaS237S0300000_14(explainPlaybackVideoInfo, (ExplainPlaybackVideoInfo) eCReplayVideo, (ECReplayVideo) list, (List<ExplainReplaySubTitle>) 17));
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0OFS] */
    public final void il1(final ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
        boolean z;
        String playUrl;
        if (explainPlaybackVideoInfo.getVideoId().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (playUrl = explainPlaybackVideoInfo.getPlayUrl()) != null && playUrl.length() != 0) {
            String videoId = explainPlaybackVideoInfo.getVideoId();
            Intrinsics.checkNotNullParameter(videoId, "videoId");
            Set<String> set = C0OFO.LIZIZ;
            if (set != null && set.contains(videoId)) {
                C620210OEe.LIZIZ("ExplainPlaybackViewModel", "has preload failed records");
                return;
            }
            jl1(explainPlaybackVideoInfo, eCReplayVideo, list);
            if (EComABUtils.replayPreloadVideoCover()) {
                setState(new ALambdaS898S0100000_14(explainPlaybackVideoInfo, 106));
            }
            if (explainPlaybackVideoInfo.getVideoId().length() > 0) {
                ((Set) this.f6831m.getValue()).add(explainPlaybackVideoInfo.getVideoId());
            }
            long jReplayPreloadTimeout = EComABUtils.replayPreloadTimeout();
            if (jReplayPreloadTimeout > 0) {
                if (this.q == null) {
                    this.q = new Runnable() { // from class: X.0OFS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a.el1(explainPlaybackVideoInfo)) {
                                C0OFO.LIZ(explainPlaybackVideoInfo.getVideoId());
                                this.a.gl1();
                                C0OFF.LIZIZ(null, "timeout", null);
                            }
                        }
                    };
                }
                C0OFS c0ofs = this.q;
                if (c0ofs != null) {
                    QmiHandler.removeCallbacks2((Handler) this.p.getValue(), c0ofs);
                    ((Handler) this.p.getValue()).postDelayed(c0ofs, jReplayPreloadTimeout);
                }
            }
            C0OFF.LIZ(explainPlaybackVideoInfo.getVideoId(), "preload_video_id");
            String playUrl2 = explainPlaybackVideoInfo.getPlayUrl();
            if (playUrl2 == null) {
                playUrl2 = "";
            }
            C0OFF.LIZ(playUrl2, "preload_video_url");
            C0OFF.LJFF("4");
            return;
        }
        C620210OEe.LIZIZ("ExplainPlaybackViewModel", "videoInfo error");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExplainPlaybackViewModel(X.C0OGZ r62, android.os.Bundle r63, X.C0OF1 r64) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel.<init>(X.0OGZ, android.os.Bundle, X.0OF1):void");
    }
}
