package com.ss.android.ugc.aweme.lvideo.theater.recommend;

import X.C092G;
import X.C09DR;
import X.C09EK;
import X.C09ER;
import X.C09GZ;
import X.C09HE;
import X.C09HI;
import X.C09KL;
import X.C09L0;
import X.C1683170tnE;
import X.C1689490txQ;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C1700180uEf;
import X.C1B93;
import X.C829960WaN;
import X.InterfaceC1684230tow;
import Y.ACListenerS18S0200000_4;
import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.transition.Scene;
import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.collect.LVTCollectViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PreviewConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S0220000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class RecommendVideoVH extends C09L0 implements C1B93, OIDisplayListener, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int y = 0;
    public final Fragment e;
    public final C1683170tnE<RecommendVideoVH, RecommendVideoPresenter> f;
    public final Function1<String, Unit> g;
    public final C09GZ h;
    public final Lazy i;
    public final Lazy j;
    public Aweme k;
    public C09KL l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11164m;
    public boolean n;
    public Job o;
    public Job p;
    public final Scene q;
    public final Scene r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Job f11165t;
    public Disposable u;
    public boolean v;
    public boolean w;
    public boolean x;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final C09HI j2() {
        return (C09HI) this.i.getValue();
    }

    @Override // X.C09L0
    public final void onViewRecycled() throws JSONException {
        this.f.LIZJ();
        Job job = this.f11165t;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String aid;
        Aweme aweme = this.k;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return aid;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String aid;
        Aweme aweme = this.k;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return String.valueOf(hashCode());
        }
        return aid;
    }

    public final void l2() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        Aweme aweme = this.k;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null) {
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
            boolean z = !this.f11164m;
            recommendVideoPresenter.getClass();
            ((LVTCollectViewModel) recommendVideoPresenter.l.getValue()).Yk1(str, z);
        }
        if (this.n) {
            q2("card_detail", "collect");
        } else {
            q2("card_play", "collect");
        }
    }

    public void p2() {
        View view = this.itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.luj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 257));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.smu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 258));
    }

    public final long i2() {
        String aid;
        long jLongValue;
        PreviewConfig previewConfigLIZIZ;
        RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
        Aweme aweme = this.k;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        recommendVideoPresenter.getClass();
        LVTPlayerViewModel lVTPlayerViewModelI0 = recommendVideoPresenter.i0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend:");
        sb.append(aid);
        Long lZk1 = lVTPlayerViewModelI0.Zk1(StringBuilderCache.release(sb));
        long j = 0;
        if (lZk1 != null) {
            jLongValue = lZk1.longValue();
        } else {
            jLongValue = 0;
        }
        Aweme aweme2 = this.k;
        if (aweme2 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme2)) != null) {
            j = previewConfigLIZIZ.endTime;
        }
        return j - jLongValue;
    }

    public void k2() {
        String aid;
        long currentPosition;
        String aid2;
        C09DR player;
        C1689490txQ playInfo;
        if (this.w) {
            this.v = true;
        }
        Aweme aweme = this.k;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        String strLJIIZILJ = C1695730u7U.LJIIZILJ(this.k);
        LongVideoRelatedParams longVideoRelatedParams = new LongVideoRelatedParams(null, null, C1695730u7U.LJIJJLI(this.k), null, null, null, null, null);
        String str = j2().g;
        if (str == null) {
            str = "lvideo_page";
        }
        RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = new RelatedVideoEnterPlayerParams();
        RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo = new RelatedVideoPlaySharedInfo();
        InterfaceC1684230tow interfaceC1684230tow = this.f.LIZ.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            currentPosition = playInfo.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        relatedVideoPlaySharedInfo.setPosition(Long.valueOf(currentPosition));
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        relatedVideoPlaySharedInfo.setAid(aid2);
        relatedVideoEnterPlayerParams.setPlayInfo(relatedVideoPlaySharedInfo);
        C09HI c09hiJ2 = j2();
        c09hiJ2.getClass();
        Map<String, String> mapLIZ = new C09HE(c09hiJ2).LIZ();
        mapLIZ.put("module", TrackUtils.Module.Recommend.getValue());
        String str2 = j2().i;
        if (str2 != null && str2.length() > 0) {
            mapLIZ.put("sub_tab_type", str2);
        }
        RelatedVideoEnterParams relatedVideoEnterParams = new RelatedVideoEnterParams(aid, strLJIIZILJ, "long_video", str, "", "", "", "related", relatedVideoEnterPlayerParams, "0", "", 65, mapLIZ, -1, null, null, longVideoRelatedParams, new RelatedVideoExtraParams(), null, null);
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1700180uEf.LIZ(context, relatedVideoEnterParams);
    }

    @Override // X.C1B93
    public void LJJZZI(CardContextState contextState) {
        boolean z;
        long currentPosition;
        C09DR player;
        C1689490txQ playInfo;
        String aid;
        Job job;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        C09DR player2;
        String aid2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.w = false;
        Job job2 = this.o;
        if (job2 != null && job2.isActive()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
            Aweme aweme = this.k;
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            recommendVideoPresenter.p0(str);
        } else {
            RecommendVideoPresenter recommendVideoPresenter2 = (RecommendVideoPresenter) this.f.LIZ;
            Aweme aweme2 = this.k;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str = aid;
            }
            recommendVideoPresenter2.getClass();
            LVTPlayerViewModel lVTPlayerViewModelI0 = recommendVideoPresenter2.i0();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1684230tow interfaceC1684230tow = recommendVideoPresenter2.a;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
                currentPosition = playInfo.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            lVTPlayerViewModelI0.bl1(currentPosition, strRelease);
        }
        RecommendVideoPresenter recommendVideoPresenter3 = (RecommendVideoPresenter) this.f.LIZ;
        InterfaceC1684230tow interfaceC1684230tow2 = recommendVideoPresenter3.a;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            player2.pause();
        }
        recommendVideoPresenter3.f11162m = null;
        recommendVideoPresenter3.n = null;
        Aweme aweme3 = this.k;
        if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            Intrinsics.checkNotNull(aweme3);
            C09ER.LIZ(this, albumInfoStruct, aweme3);
            if (!this.v) {
                Aweme aweme4 = this.k;
                Intrinsics.checkNotNull(aweme4);
                InfoPanelModuleKt.LIZLLL(this, false, albumInfoStruct, aweme4, false);
            }
        }
        if (!this.v && (job = this.o) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.v = false;
    }

    @Subscribe
    public final void onVideoPayStatusEvent(C09EK event) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3 && Intrinsics.areEqual(event.LIZIZ, C1695730u7U.LJIIZILJ(this.k))) {
            String strLJIIZILJ = C1695730u7U.LJIIZILJ(this.k);
            String strLJIJJLI = C1695730u7U.LJIJJLI(this.k);
            if (!this.x && (activity = this.e.getActivity()) != null && !activity.isFinishing()) {
                this.x = true;
                Disposable disposable = this.u;
                if (disposable != null) {
                    disposable.dispose();
                }
                LongVideoApi longVideoApi = LongVideoApi.LIZ;
                this.u = LongVideoApi.LIZ().queryLVideo(strLJIIZILJ, strLJIJJLI, 0, 1, 0, "", "", "", false, "", "", "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 563), 25), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 564), 25));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public void m2(boolean z, boolean z2) {
        Aweme aweme = this.k;
        if (aweme != null) {
            ((RecommendVideoPresenter) this.f.LIZ).q0(aweme, this.l, z, z2);
            C092G.LIZ(this, new ALambdaS11S0220000_4(this, z, z2, aweme, 0));
            C09ER.LIZIZ(this, i2());
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 562);
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
            recommendVideoPresenter.getClass();
            recommendVideoPresenter.o = aLambdaS888S0100000_4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @Override // X.C1B93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLZZLLIL(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState r7, X.C1B9A r8) {
        /*
            r6 = this;
            java.lang.String r0 = "contextState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "actionCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5 = 1
            r6.w = r5
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r6.k
            if (r4 != 0) goto L12
            return
        L12:
            androidx.fragment.app.Fragment r0 = r6.e
            boolean r0 = r0.isAdded()
            r3 = 0
            if (r0 == 0) goto L44
            X.09HI r2 = r6.j2()
            java.lang.String r1 = r4.getAid()
            if (r1 != 0) goto L2d
            int r0 = r4.hashCode()
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L2d:
            java.lang.String r0 = "finish"
            boolean r0 = r2.dl1(r1, r0)
            if (r0 == 0) goto L44
        L35:
            r6.m2(r5, r3)
            java.lang.String r1 = r4.getAid()
            if (r1 == 0) goto L43
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r6.g
            r0.invoke(r1)
        L43:
            return
        L44:
            r5 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH.LLZZLLIL(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState, X.1B9A):void");
    }

    public void h2(PreviewLVideo data, String log) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(log, "log");
        this.itemView.setKeepScreenOn(true);
        this.s = log;
        this.f11164m = data.isCollect();
        this.k = data.getPreviewInfo().LIZ();
        this.l = data.getPreviewInfo().LIZIZ();
        Aweme awemeLIZ = data.getPreviewInfo().LIZ();
        if (awemeLIZ != null && (lVideoBriefStruct = awemeLIZ.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            Job job = this.p;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            UrlModel urlModel = albumInfoStruct.cover;
            if (urlModel != null) {
                this.p = InfoPanelModuleKt.LIZJ(this, LifecycleOwnerKt.getLifecycleScope(this.e), (TheaterPageVM) this.j.getValue(), urlModel);
            }
            Aweme aweme = this.k;
            Intrinsics.checkNotNull(aweme);
            C09ER.LIZ(this, albumInfoStruct, aweme);
            IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS529S0200000_4(this, albumInfoStruct, 84), new ALambdaS529S0200000_4(this, albumInfoStruct, 85));
            p2();
        }
        this.f.LIZ(data);
        InfoPanelModuleKt.LIZIZ(this, data.isCollect());
    }

    public final void o2(boolean z, boolean z2) {
        Aweme aweme;
        String str;
        if (!this.e.isAdded() || (aweme = this.k) == null) {
            return;
        }
        C09HI c09hiJ2 = j2();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = String.valueOf(aweme.hashCode());
        }
        c09hiJ2.onItemEvent(aid, "finish");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("log_pb", this.s);
        eventMapBuilderNewBuilder.appendParam("enter_from", j2().g);
        eventMapBuilderNewBuilder.appendParam("module", TrackUtils.Module.Recommend.getValue());
        eventMapBuilderNewBuilder.appendParam("previous_page", j2().h);
        eventMapBuilderNewBuilder.appendParam("entrance", j2().a);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        if (z2) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str = "auto";
        }
        eventMapBuilderNewBuilder.appendParam("play_mode", str);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", "0");
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("is_replay", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam("payment_type", Integer.valueOf(C1695730u7U.LJIIJJI(aweme)));
        eventMapBuilderNewBuilder.appendParam("lv_payment_status", C1695730u7U.LJIIJ(aweme));
        eventMapBuilderNewBuilder.appendParam("free_type", TrackUtils.LIZ(aweme.entertainmentProductInfo));
        eventMapBuilderNewBuilder.appendParam("episode_type", Long.valueOf(C1695730u7U.LJJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", j2().i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH", "com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH", "reportPlayFinish", "(ZZ)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9 A[PHI: r4
      0x00a9: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String), (r4v5 java.lang.String) binds: [B:49:0x00a6, B:30:0x0066, B:32:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad A[PHI: r1 r4
      0x00ad: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String), (r1v3 java.lang.String) binds: [B:52:0x00aa, B:35:0x0070, B:37:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:52:0x00aa, B:35:0x0070, B:37:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2(java.lang.String r29, java.lang.String r30) {
        /*
            r28 = this;
            java.lang.String r0 = "clickMethod"
            r11 = r29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r5 = r28
            androidx.fragment.app.Fragment r0 = r5.e
            boolean r0 = r0.isAdded()
            if (r0 != 0) goto L12
            return
        L12:
            X.09HI r0 = r5.j2()
            com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils$Module r7 = com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils.Module.Recommend
            r0.el1(r7)
            java.lang.String r3 = r5.s
            X.09HI r0 = r5.j2()
            java.lang.String r9 = r0.g
            X.09HI r0 = r5.j2()
            java.lang.String r10 = r0.h
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.k
            r2 = 0
            if (r0 == 0) goto Lb6
            java.lang.String r16 = r0.getAid()
        L32:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.k
            if (r0 == 0) goto Lb3
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto Lb3
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto Lb3
            int r0 = r0.groupSource
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
        L44:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.k
            if (r0 == 0) goto Lb0
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto Lb0
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto Lb0
            long r0 = r0.episodeType
            java.lang.Long r18 = java.lang.Long.valueOf(r0)
        L56:
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r5.k
            if (r6 == 0) goto La5
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r6.lvideoBrief
            if (r0 == 0) goto La5
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto La5
            java.lang.String r4 = r0.episodeId
        L64:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r6.lvideoBrief
            if (r0 == 0) goto La9
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto La9
            java.lang.String r1 = r0.albumId
        L6e:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r6.lvideoBrief
            if (r0 == 0) goto Lad
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto Lad
            int r0 = r0.label
            java.lang.Integer r21 = java.lang.Integer.valueOf(r0)
        L7c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.k
            if (r0 == 0) goto L8a
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L8a
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L8a
            com.ss.ugc.aweme.PayInfo r2 = r0.payInfo
        L8a:
            r8 = 0
            r15 = 1
            r27 = 721090(0xb00c2, float:1.010462E-39)
            r12 = r30
            r13 = r8
            r14 = r8
            r22 = r3
            r23 = r8
            r24 = r8
            r25 = r2
            r26 = r8
            r19 = r1
            r20 = r4
            com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils.LJIIIZ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return
        La5:
            r4 = r2
            if (r6 == 0) goto La9
            goto L64
        La9:
            r1 = r2
            if (r6 == 0) goto Lad
            goto L6e
        Lad:
            r21 = r2
            goto L7c
        Lb0:
            r18 = r2
            goto L56
        Lb3:
            r17 = r2
            goto L44
        Lb6:
            r16 = r2
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH.q2(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014c A[PHI: r9
      0x014c: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v6 java.lang.String), (r9v6 java.lang.String) binds: [B:68:0x0148, B:37:0x0099, B:39:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151 A[PHI: r8 r9
      0x0151: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String), (r8v4 java.lang.String) binds: [B:71:0x014d, B:42:0x00a3, B:44:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String), (r9v5 java.lang.String) binds: [B:71:0x014d, B:42:0x00a3, B:44:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCardDisplay(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState r36, X.C09HB r37) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH.onCardDisplay(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState, X.09HB):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendVideoVH(Fragment fragment, C1683170tnE<RecommendVideoVH, RecommendVideoPresenter> playerContext, Function1<? super String, Unit> onFocused, C09GZ c09gz) {
        Lifecycle lifecycle;
        super(playerContext.LIZIZ.rootView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        this.e = fragment;
        this.f = playerContext;
        this.g = onFocused;
        this.h = c09gz;
        playerContext.LIZJ = this;
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        this.i = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 567), (Function0<Unit>) 964), null);
        this.j = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterPageVM.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 568), (Function0<Unit>) 965), null);
        Scene sceneForLayout = Scene.getSceneForLayout((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.luj), R.layout.__res_0x7f0d2399, this.itemView.getContext());
        Intrinsics.checkNotNullExpressionValue(sceneForLayout, "getSceneForLayout(...)");
        this.q = sceneForLayout;
        Scene sceneForLayout2 = Scene.getSceneForLayout((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.luj), R.layout.__res_0x7f0d2398, this.itemView.getContext());
        Intrinsics.checkNotNullExpressionValue(sceneForLayout2, "getSceneForLayout(...)");
        this.r = sceneForLayout2;
    }
}
