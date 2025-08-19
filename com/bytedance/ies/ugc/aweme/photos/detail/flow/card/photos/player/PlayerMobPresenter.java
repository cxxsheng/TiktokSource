package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.AbstractC1071590dso;
import X.C03BC;
import X.C0YR2;
import X.C1068800doJ;
import X.C1071620dsr;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C1075030dyM;
import X.C1079180e53;
import X.C1667260tNZ;
import X.C1671410tUG;
import X.C2401111IsM;
import X.C8398039t;
import X.InterfaceC1068150dnG;
import X.InterfaceC1079190e54;
import X.InterfaceC1665920tLP;
import X.InterfaceC1667280tNb;
import X.InterfaceC1992507kW;
import X.RunnableC1666380tM9;
import android.os.SystemClock;
import androidx.lifecycle.Observer;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoPlayFinishMobOpt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PlayerMobPresenter;
import com.bytedance.ies.ugc.aweme.photos.mob.PhotosPlayMobAssistant;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.StepType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.JsonUtils;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PlayerMobPresenter extends AbstractC1071590dso {
    public InterfaceC1665920tLP o;
    public int q;
    public InterfaceC1667280tNb r;
    public InterfaceC1079190e54 s;
    public RunnableC1666380tM9 u;
    public boolean v;
    public final Lazy i = CommonUtilsKt.LJJIIZ(AFLambdaS305S0000000_9.get$arr$(36));
    public final Lazy j = CommonUtilsKt.LJJIIZ(AFLambdaS331S0000000_33.get$arr$(45));
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS864S0100000_33(this, 84), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(PhotosFlowMonitor.class), new ALambdaS864S0100000_33(this, 81), null);

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7757m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS864S0100000_33(this, 85), null);
    public final OwnerViewModelLazy n = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 86), null);
    public String p = "";

    /* renamed from: t, reason: collision with root package name */
    public long f7758t = -1;
    public final Lazy w = CommonUtilsKt.LJJIIZ(new ALambdaS864S0100000_33(this, 82));

    public final C1075030dyM LJJJJ() {
        return (C1075030dyM) this.n.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        PhotosFlowMonitor photosFlowMonitor = (PhotosFlowMonitor) this.l.getValue();
        photosFlowMonitor.a.put(LJJIZ().LIZIZ, null);
        LJJJJIZL();
        TimonTransmit.android_view_View_removeCallbacks(LJJIFFI(), this.u);
        LJJJJ().f.removeObserver((Observer) this.w.getValue());
    }

    public final void LJJJJJL() {
        if (this.v) {
            return;
        }
        this.v = true;
        if (!LJJIJL().getNeedMobVideoPlayFinish() && LJJJIL()) {
            LJJIJL().setNeedMobVideoPlayFinish(true);
        } else {
            LJJJJI();
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        InterfaceC1665920tLP interfaceC1665920tLPLIZIZ = C1071620dsr.LIZIZ(this);
        this.o = interfaceC1665920tLPLIZIZ;
        this.s = interfaceC1665920tLPLIZIZ.LJIIIZ();
        PhotosPlayMobAssistant.Companion.LIZ(new PlayFinishObserveParam(getContext(), LJJJ(), new ALambdaS917S0100000_33(this, 75), new ALambdaS864S0100000_33(this, 83), null, false));
        if (Intrinsics.areEqual("homepage_hot", LJJIJL().getEventType())) {
            ((C1071660dsv) this.k.getValue()).g.LIZLLL(getOwner(), new C1079180e53(new ALambdaS908S0100000_24(this, 42)));
        }
    }

    public final void LJJJJI() {
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        Aweme awemeLJJJI = LJJJI();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", slidesDetailParamsLJJIJL.getEventType());
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLJJJI.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", awemeLJJJI.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_method", slidesDetailParamsLJJIJL.getEnterMethod());
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLJJJI.getAwemeType());
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(awemeLJJJI, slidesDetailParamsLJJIJL.getEventType(), "video_play_finish", new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 8));
        String strLJFF = C1671410tUG.LJFF(awemeLJJJI);
        if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF)) {
            eventMapBuilderNewBuilder.appendParam("search_query_all", strLJFF);
        }
        String strLJI = C1671410tUG.LJI(awemeLJJJI);
        if (strLJI != null && StringExtKt.isNotNullOrEmpty(strLJI)) {
            eventMapBuilderNewBuilder.appendParam("sim_score", strLJI);
        }
        String strLIZ = C1671410tUG.LIZ(awemeLJJJI);
        if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
            eventMapBuilderNewBuilder.appendParam("content_understand_info", strLIZ);
        }
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.LJFF("video_play_finish", eventMapBuilderNewBuilder.builder(), C03BC.LIZIZ(LJJIL()), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PlayerMobPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PlayerMobPresenter", "mobVideoPlayFinish", "()V");
    }

    public final void LJJJJIZL() {
        if (this.f7758t <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f7758t;
        this.f7758t = -1L;
        if (jElapsedRealtime <= 0) {
            return;
        }
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        Aweme awemeLJJJI = LJJJI();
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(C0YR2.LIZLLL(awemeLJJJI, "play_time", slidesDetailParamsLJJIJL.getEventType()));
        String searchParams = slidesDetailParamsLJJIJL.getSearchParams();
        if (searchParams != null) {
            mutableMap.put("search_params", searchParams);
        }
        VideoPlayTimeEvent videoPlayTimeEvent = new VideoPlayTimeEvent();
        String eventType = slidesDetailParamsLJJIJL.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        videoPlayTimeEvent.LIZJ = eventType;
        videoPlayTimeEvent.LJJJJL(awemeLJJJI);
        videoPlayTimeEvent.LJJJLIIL = jElapsedRealtime;
        videoPlayTimeEvent.LJJLIIJ = slidesDetailParamsLJJIJL.getPreviousPage();
        String str = this.p;
        videoPlayTimeEvent.LLIIL = str;
        videoPlayTimeEvent.LJJLIIIJ = str;
        videoPlayTimeEvent.LJJLIIIJILLIZJL = slidesDetailParamsLJJIJL.getEnterMethod();
        videoPlayTimeEvent.LIZLLL = slidesDetailParamsLJJIJL.getEnterMethod();
        String strValueOf = String.valueOf(slidesDetailParamsLJJIJL.getPageType());
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayTimeEvent.LJ("page_type", strValueOf, c8398039t);
        videoPlayTimeEvent.LJ("from_page", "graphic_minidetail", c8398039t);
        videoPlayTimeEvent.LJ("is_fullscreen", "0", c8398039t);
        videoPlayTimeEvent.LJFF("search_params", slidesDetailParamsLJJIJL.getSearchParams());
        videoPlayTimeEvent.appendExtraParams(mutableMap);
        videoPlayTimeEvent.LJIJJ(LJJIL(), new String[0]);
        String strLJFF = C1671410tUG.LJFF(awemeLJJJI);
        if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF)) {
            videoPlayTimeEvent.LIZLLL("search_query_all", strLJFF);
        }
        String strLJI = C1671410tUG.LJI(awemeLJJJI);
        if (strLJI != null && StringExtKt.isNotNullOrEmpty(strLJI)) {
            videoPlayTimeEvent.LIZLLL("sim_score", strLJI);
        }
        String strLIZ = C1671410tUG.LIZ(awemeLJJJI);
        if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
            videoPlayTimeEvent.LIZLLL("content_understand_info", strLIZ);
        }
        videoPlayTimeEvent.post();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        InterfaceC1667280tNb c1667260tNZ;
        final SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        String strLIZIZ = ((IRequestIdService) this.i.getValue()).LIZIZ(slidesDetailParamsLJJIJL.getPageType(), LJJJI());
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        this.p = strLIZIZ;
        this.q = LJJIZ().LIZLLL;
        final PhotosFlowMonitor photosFlowMonitor = (PhotosFlowMonitor) this.l.getValue();
        int i = LJJIZ().LIZIZ;
        photosFlowMonitor.getClass();
        if (photosFlowMonitor.a.indexOfKey(i) >= 0) {
            c1667260tNZ = photosFlowMonitor.a.get(i);
        } else {
            if (i == 0) {
                c1667260tNZ = new C1667260tNZ(slidesDetailParamsLJJIJL, photosFlowMonitor) { // from class: X.0tNc
                    public final PhotosFlowMonitor LJI;
                    public boolean LJII;

                    @Override // X.C1667260tNZ
                    public final void LIZLLL() throws JSONException {
                        super.LIZLLL();
                        if (this.LJII) {
                            return;
                        }
                        this.LJII = true;
                        PhotosFlowMonitor photosFlowMonitor2 = this.LJI;
                        StepType stepType = StepType.FIRST_PHOTO_LOAD;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Map<String, Object> mapJsonToMap = JsonUtils.jsonToMap(this.LIZLLL);
                        Intrinsics.checkNotNullExpressionValue(mapJsonToMap, "jsonToMap(...)");
                        linkedHashMap.putAll(mapJsonToMap);
                        Map<String, Object> mapJsonToMap2 = JsonUtils.jsonToMap(this.LIZJ);
                        Intrinsics.checkNotNullExpressionValue(mapJsonToMap2, "jsonToMap(...)");
                        linkedHashMap.putAll(mapJsonToMap2);
                        photosFlowMonitor2.bl1(stepType, linkedHashMap);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0, slidesDetailParamsLJJIJL);
                        Intrinsics.checkNotNullParameter(slidesDetailParamsLJJIJL, "params");
                        Intrinsics.checkNotNullParameter(photosFlowMonitor, "monitor");
                        this.LJI = photosFlowMonitor;
                    }
                };
            } else {
                c1667260tNZ = new C1667260tNZ(i, slidesDetailParamsLJJIJL);
            }
            photosFlowMonitor.a.put(i, c1667260tNZ);
        }
        this.r = c1667260tNZ;
        InterfaceC1079190e54 interfaceC1079190e54 = this.s;
        if (interfaceC1079190e54 != null) {
            interfaceC1079190e54.LJII(LJJIL());
        }
        InterfaceC1665920tLP interfaceC1665920tLP = this.o;
        if (interfaceC1665920tLP == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            interfaceC1665920tLP = null;
        }
        interfaceC1665920tLP.addImageLoadListener(new HorizonImageLoadListener() { // from class: X.0tNa
            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onStarted(int i2) {
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onBlurHashCompleted(C1664360tIt params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onCompleted(HorizonImageLoadParams params) {
                InterfaceC1667280tNb interfaceC1667280tNb;
                Intrinsics.checkNotNullParameter(params, "params");
                int i2 = params.LJ;
                PlayerMobPresenter playerMobPresenter = this.a;
                if (i2 == playerMobPresenter.q && (interfaceC1667280tNb = playerMobPresenter.r) != null) {
                    interfaceC1667280tNb.LIZ(params);
                }
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onFailed(HorizonImageLoadParams params) {
                InterfaceC1667280tNb interfaceC1667280tNb;
                Intrinsics.checkNotNullParameter(params, "params");
                int i2 = params.LJ;
                PlayerMobPresenter playerMobPresenter = this.a;
                if (i2 == playerMobPresenter.q && (interfaceC1667280tNb = playerMobPresenter.r) != null) {
                    interfaceC1667280tNb.LIZIZ(params);
                }
            }
        });
        LJJJJ().b.LIZLLL(getOwner(), new C1079180e53(new ALambdaS917S0100000_33(this, 71)));
        if (!((Boolean) PhotoPlayFinishMobOpt.LIZ.getValue()).booleanValue()) {
            LJJJJ().j.LJFF(getOwner(), new C1079180e53(new ALambdaS917S0100000_33(this, 76)));
        }
        LJJJJ().d.LIZLLL(getOwner(), new C1079180e53(new ALambdaS917S0100000_33(this, 72)));
        LJJJJ().e.LIZLLL(getOwner(), new C1079180e53(new ALambdaS917S0100000_33(this, 73)));
        LJJJJ().f.LJ((com.ss.android.ugc.aweme.compat.nullable.Observer) this.w.getValue());
        LJJJJ().g.LIZLLL(getOwner(), new C1079180e53(new ALambdaS917S0100000_33(this, 74)));
    }
}
