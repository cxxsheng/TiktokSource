package com.ss.android.ugc.aweme.feed.widget;

import X.C0UY3;
import X.C0ZO6;
import X.C0ZU8;
import X.C0ZVG;
import X.C1259950imc;
import X.C142S;
import X.C1EWD;
import X.C207520162h;
import X.C215293197g;
import X.C296860BdZ;
import X.C904290ZSu;
import X.C908190ZdG;
import X.C909390ZfC;
import X.C916310ZqM;
import X.C916330ZqO;
import X.C917550ZsM;
import X.C920120ZwV;
import X.C920130ZwW;
import X.C920690ZxQ;
import X.C920700ZxR;
import X.C920710ZxS;
import X.C922050Zzc;
import X.C923490a1w;
import X.C944430aZi;
import X.C997103oM;
import X.InterfaceC1616790s4A;
import X.InterfaceC912590ZkM;
import X.InterfaceC925600a5L;
import Y.ACallableS117S0200000_22;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.ContentTag;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.IFeedFirstItemLoadingReportDelegate;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.feed.normalvideo.FeedFirstItemLoadingReportDelegate;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewStuckOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PlayerLogger;
import com.ss.android.ugc.aweme.feed.model.live.LiveModelUtil;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastKevaUtils;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.GroupLivePlayModeReportSettings;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewCommonMobWidget extends VHWidget {
    public static final List<String> V0 = CollectionsKt__CollectionsJVMKt.listOf("homepage_tablive");
    public C944430aZi A;
    public long C;
    public long D;
    public String E;
    public final List<String> F;
    public final List<String> G;
    public int H;
    public Disposable H0;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10152J;
    public boolean K;
    public boolean L;
    public final Lazy L0;
    public long M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10153O;
    public boolean P;
    public final Lazy P0;
    public String Q;
    public C909390ZfC R;
    public C908190ZdG S;
    public C0ZVG T;
    public C916330ZqO U;
    public C920120ZwV V;
    public final IAdSupportService W;

    /* renamed from: X, reason: collision with root package name */
    public final IFeedFirstItemLoadingReportDelegate f10154X;

    /* renamed from: Y, reason: collision with root package name */
    public C916310ZqM f10155Y;
    public C296860BdZ Z;
    public Disposable o;
    public long p;
    public Room q;
    public Aweme r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f10156t;
    public boolean u;
    public boolean v;
    public boolean w;
    public PlayerLogger x;
    public boolean z;
    public boolean y = true;
    public int B = -1;

    public static long wi(long j, long j2) {
        if (j2 <= 0) {
            return j;
        }
        if (j2 > j) {
            return 0L;
        }
        return j - j2;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewCommonMobWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026e A[LOOP:0: B:131:0x0268->B:133:0x026e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a1 A[LOOP:1: B:271:0x059b->B:273:0x05a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0a2c  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0a6e A[LOOP:3: B:542:0x0a68->B:544:0x0a6e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0a8b  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0a94  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0b50 A[LOOP:5: B:601:0x0b4a->B:603:0x0b50, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0bf9  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0d15  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Di() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget.Di():void");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        this.y = true;
        this.z = true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            Disposable disposable2 = c944430aZi.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            c944430aZi.LJII = null;
        }
        this.A = null;
    }

    public final boolean vi() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            return ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_session_log", Boolean.TRUE)).booleanValue();
        }
        return true;
    }

    public final String Ai() {
        String strZk1;
        C916330ZqO c916330ZqO = this.U;
        if (c916330ZqO != null) {
            strZk1 = C916330ZqO.Zk1(c916330ZqO.d);
        } else {
            strZk1 = null;
        }
        if (TextUtils.equals(strZk1, "scroll")) {
            return "slide";
        }
        if (Eh().l) {
            return "enter";
        }
        return "other";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        Long lValueOf;
        String aid;
        super.Zh();
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            c944430aZi.LIZ();
        }
        Aweme aweme = this.r;
        Long lValueOf2 = null;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            lValueOf = Long.valueOf(Long.parseLong(aid));
        } else {
            lValueOf = null;
        }
        Room room = this.q;
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        }
        C0UY3.LIZ(lValueOf, lValueOf2, false);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.r = null;
        this.q = null;
        this.s = false;
        this.f10156t = 0L;
        C920120ZwV c920120ZwV = this.V;
        if (c920120ZwV != null) {
            c920120ZwV.U = 0L;
            c920120ZwV.V = 0L;
        }
        this.u = false;
        this.w = false;
        this.f10152J = false;
        this.K = false;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f10155Y = null;
        this.Z = null;
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            Disposable disposable2 = c944430aZi.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            c944430aZi.LJII = null;
        }
        this.A = null;
        this.f10154X.onUnBind();
    }

    public LivePreviewCommonMobWidget() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        this.C = c1259950imc.LJIIL;
        this.D = -1L;
        this.E = "";
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = -1;
        this.I = c1259950imc.LJIIL;
        this.L = true;
        this.Q = "";
        this.W = LiveAdSupportService.LJIJ();
        this.f10154X = FeedFirstItemLoadingReportDelegate.LJIIJ();
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 703));
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(846));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[PHI: r2
      0x005a: PHI (r2v3 boolean) = (r2v2 boolean), (r2v5 boolean) binds: [B:21:0x0057, B:14:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean ui() {
        /*
            r7 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r6 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r6 = (X.InterfaceC925600a5L) r6
            java.lang.String r2 = "ad_link"
            java.lang.String r1 = "homepage_hot"
            java.lang.String r0 = "ad_feedslive"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0, r2}
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r0)
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r7.Eh()
            java.lang.String r1 = r0.j
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.r
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L5c
            boolean r0 = r0.isLive()
            if (r0 != r5) goto L5c
            r3 = 1
        L2b:
            if (r6 == 0) goto L56
            java.lang.String r0 = "live_show_time_gap_report_enter_from_list"
            java.lang.Object r0 = r6.getLiveSettingValue(r0, r2)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L56
            boolean r0 = r0.contains(r1)
            if (r0 != r5) goto L56
            r2 = 1
        L3e:
            java.lang.String r1 = "live_show_time_gap_report_enable"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r6.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r5) goto L5a
            r0 = 1
        L4f:
            if (r3 == 0) goto L5e
            if (r2 == 0) goto L5e
            if (r0 == 0) goto L5e
            return r5
        L56:
            r2 = 0
            if (r6 == 0) goto L5a
            goto L3e
        L5a:
            r0 = 0
            goto L4f
        L5c:
            r3 = 0
            goto L2b
        L5e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget.ui():boolean");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        MutableLiveData<C0ZU8> mutableLiveData;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        super.Wh();
        Nh(C904290ZSu.class);
        this.R = (C909390ZfC) Nh(C909390ZfC.class);
        this.S = (C908190ZdG) Nh(C908190ZdG.class);
        this.T = (C0ZVG) Nh(C0ZVG.class);
        this.U = (C916330ZqO) Nh(C916330ZqO.class);
        this.V = (C920120ZwV) Nh(C920120ZwV.class);
        Disposable disposableSubscribe3 = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 409), 155), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(175), 155));
        if (disposableSubscribe3 != null) {
            autoDispose(disposableSubscribe3);
        }
        C0ZVG c0zvg = this.T;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 410), 155), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 411), 155))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C916330ZqO c916330ZqO = this.U;
        if (c916330ZqO != null && (mutableLiveData = c916330ZqO.b) != null) {
            mutableLiveData.observe(this, new AObjectS160S0100000_22(this, 230));
        }
        C908190ZdG c908190ZdG = (C908190ZdG) Nh(C908190ZdG.class);
        if (c908190ZdG != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c908190ZdG.d.LIZ(c908190ZdG, C908190ZdG.l[2])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 412), 155))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() throws JSONException {
        boolean z;
        boolean z2;
        Long lValueOf;
        Long lValueOf2;
        String aid;
        ILivePlayerClient iLivePlayerClient;
        super.Yh();
        PlayerShareConfig playerShareConfig = (PlayerShareConfig) LivePlayer.playerService().getConfig(PlayerShareConfig.class);
        if (playerShareConfig != null && playerShareConfig.getSmoothLeaveRoom()) {
            z = true;
        } else {
            z = false;
        }
        C0ZVG c0zvg = this.T;
        if (c0zvg != null && (iLivePlayerClient = c0zvg.c) != null && !iLivePlayerClient.isPlaying()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || !z) {
            this.f10156t = 0L;
        }
        Aweme aweme = this.r;
        String aid2 = null;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            lValueOf = Long.valueOf(Long.parseLong(aid));
        } else {
            lValueOf = null;
        }
        Room room = this.q;
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        } else {
            lValueOf2 = null;
        }
        C0UY3.LIZ(lValueOf, lValueOf2, true);
        this.y = true;
        this.z = true;
        C920120ZwV c920120ZwV = this.V;
        if (c920120ZwV != null) {
            c920120ZwV.U = this.f10156t;
            c920120ZwV.V = 0L;
        }
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            c944430aZi.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePreviewCommonMobWidget");
        sb.append("Duration");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AwemeID  ");
        Aweme aweme2 = this.r;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb2.append(aid2);
        sb2.append("    服务端时间 : ");
        sb2.append(NetworkUtils.getServerTime());
        sb2.append("    设置mStartPlayTime + resumeFeedPlay    ");
        sb2.append(this.f10156t);
        C1EWD.LIZJ(4, strRelease, StringBuilderCache.release(sb2));
        if (this.u || this.f10152J) {
            Gi(this.r);
            this.s = true;
            this.u = false;
            this.f10152J = false;
        }
        C916310ZqM c916310ZqM = this.f10155Y;
        if (c916310ZqM != null) {
            c916310ZqM.LIZJ(false, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zi() {
        /*
            r10 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.q
            r2 = 0
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.isEcomCart()
        L9:
            java.lang.String r1 = "1"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            r5 = 1
            if (r0 != 0) goto L20
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.q
            if (r0 == 0) goto L72
            com.bytedance.android.livesdkapi.depend.model.live.RoomCart r0 = r0.roomCart
            if (r0 == 0) goto L72
            int r0 = r0.getShowCartExt()
            if (r0 != r5) goto L72
        L20:
            r9 = 0
        L21:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.q
            if (r0 == 0) goto L29
            java.lang.String r2 = r0.isLifeCart()
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            r7 = 1
            if (r0 != 0) goto L3f
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.q
            if (r0 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r0.sceneTypeInfo
            if (r0 == 0) goto L52
            boolean r0 = r0.isLife()
            if (r0 != r5) goto L52
        L3f:
            r9 = 1
        L40:
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = r10.q
            if (r3 == 0) goto L51
            long r1 = r3.hasGamePromote
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto L50
            int r0 = r3.isGameRoom()
            if (r0 != r5) goto L51
        L50:
            r9 = 2
        L51:
            return r9
        L52:
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r10.q
            if (r6 == 0) goto L40
            int r0 = r6.businessLive
            if (r0 != r5) goto L40
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r6.mRoomAuthStatus
            if (r0 == 0) goto L67
            long r3 = r0.commerceCard
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L67
            goto L3f
        L67:
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r6.mRoomAuthStatus
            if (r0 == 0) goto L40
            long r1 = r0.commerceCard
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L40
            goto L3f
        L72:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.q
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.itemExplicitInfo
        L78:
            java.lang.String r0 = X.C407440FrX.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L20
            r9 = -1
            goto L21
        L84:
            r0 = r2
            goto L78
        L86:
            r0 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget.zi():int");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() throws JSONException {
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        IRoom liveRoom;
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        long jLongValue;
        String aid;
        Disposable disposableSubscribe;
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber;
        Observable<LiveSubscriberJsEvent> observableObserveOn;
        super.gi();
        Room room = null;
        if (C920130ZwW.LIZ) {
            Disposable disposable = this.H0;
            if (disposable != null) {
                disposable.dispose();
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (observableRegisterJsEventSubscriber = iLiveOuterServiceLLLLLLIL.registerJsEventSubscriber("LIVESDK_PREVIEW_LOG_ACTION_METHOD")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 414), 155), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(176), 155));
            } else {
                disposableSubscribe = null;
            }
            this.H0 = disposableSubscribe;
        }
        Aweme aweme = this.r;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            lValueOf = Long.valueOf(Long.parseLong(aid));
        } else {
            lValueOf = null;
        }
        Room room2 = this.q;
        if (room2 != null) {
            lValueOf2 = Long.valueOf(room2.getId());
        } else {
            lValueOf2 = null;
        }
        C0UY3.LIZ(lValueOf, lValueOf2, true);
        Aweme aweme2 = this.r;
        if (aweme2 != null) {
            Long l = aweme2.previewSelectTimes;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            aweme2.previewSelectTimes = Long.valueOf(jLongValue + 1);
        }
        this.w = true;
        this.s = true;
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            c944430aZi.LIZJ();
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        Intrinsics.checkNotNull(unRecyclableData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.datacontext.PreviewUnRecyclableData");
        C920710ZxS c920710ZxS2 = ((C920700ZxR) unRecyclableData).LJJIFFI;
        if (c920710ZxS2 != null && !c920710ZxS2.LIZJ) {
            Lazy lazy = PreviewBroadcastKevaUtils.LIZ;
            Task.callInBackground(new Callable() { // from class: X.0Zxe
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    long j = PreviewBroadcastKevaUtils.LIZ().getLong("PREVIEW_BROAD_CAST_GUIDE_GAP_TIMES", PreviewBroadcastKevaUtils.LIZIZ.LJI()) + 1;
                    PreviewBroadcastKevaUtils.LIZ().storeLong("PREVIEW_BROAD_CAST_GUIDE_GAP_TIMES", j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recordShow   记录一次间隔  当前间隔数 ");
                    sb.append(j);
                    StringBuilderCache.release(sb);
                    return 0;
                }
            });
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData2) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
                c920710ZxS.LIZJ = true;
            }
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.injectMessage();
        }
        Ig(1002, (OnMessageListener) this.L0.getValue());
        Fragment fragment = Eh().z;
        if (fragment != null && fragment.isResumed()) {
            Gi(this.r);
        } else {
            this.f10152J = true;
        }
        this.u = false;
        this.N = System.currentTimeMillis();
        if (TTLiveService.getLiveService() == null) {
            this.P = true;
        } else {
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null) {
                iLiveOuterServiceLLLLLLIL2.LLLLIIL(this.N);
            }
        }
        this.L = true;
        C916310ZqM c916310ZqM = this.f10155Y;
        if (c916310ZqM != null) {
            c916310ZqM.LIZJ(false, true);
        }
        this.f10154X.LIZIZ();
        if (this.K) {
            Ii();
        }
        Lazy lazy2 = ServiceCache.LIZ;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null) {
            InterfaceC912590ZkM featureManager = iFeatureService.getFeatureManager();
            Integer numValueOf2 = Eh().n;
            if (numValueOf2 == null) {
                Aweme aweme3 = this.r;
                if (aweme3 != null) {
                    numValueOf2 = Integer.valueOf(aweme3.awemePosition);
                } else {
                    numValueOf2 = null;
                }
            }
            featureManager.LJIILL("current_aweme_position", numValueOf2, FeatureType.DYNAMIC);
            Aweme aweme4 = this.r;
            if (aweme4 != null) {
                numValueOf = Integer.valueOf(aweme4.getFeedFetchCount());
            } else {
                numValueOf = null;
            }
            featureManager.LJIILL("current_feed_fetch_count", numValueOf, FeatureType.DYNAMIC);
            Aweme aweme5 = this.r;
            if (aweme5 != null && (liveRoom = aweme5.getLiveRoom()) != null) {
                room = AwemeUtilsKt.toRoom(liveRoom);
            }
            iFeatureService.onPreviewVHShow(room);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() throws JSONException {
        Long lValueOf;
        Date date;
        InterfaceC912590ZkM featureManager;
        String aid;
        super.hi();
        Di();
        Long lValueOf2 = null;
        if (C920130ZwW.LIZ) {
            Disposable disposable = this.H0;
            if (disposable != null) {
                disposable.dispose();
            }
            this.H0 = null;
        }
        Aweme aweme = this.r;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            lValueOf = Long.valueOf(Long.parseLong(aid));
        } else {
            lValueOf = null;
        }
        Room room = this.q;
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        }
        C0UY3.LIZ(lValueOf, lValueOf2, false);
        Eh();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Aweme aweme2 = this.r;
        if (aweme2 != null) {
            aweme2.liveUnSelectTime = Long.valueOf(jCurrentTimeMillis);
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("滑走时间戳    ");
        sb.append(jCurrentTimeMillis);
        sb.append("   ");
        if (jCurrentTimeMillis < 2147483647L) {
            date = new Date(jCurrentTimeMillis * 1000);
        } else {
            date = new Date(jCurrentTimeMillis);
        }
        sb.append(C207520162h.LJIIJ.format(date));
        log.d("LiveRedistributeOpt__", StringBuilderCache.release(sb));
        if (ui()) {
            this.C = System.currentTimeMillis();
            Lazy lazy = ServiceCache.LIZ;
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("max_visited_live_end_show_time_");
                sb2.append(Eh().j);
                featureManager.LJIILL(StringBuilderCache.release(sb2), Long.valueOf(this.C), FeatureType.DYNAMIC);
                if (!this.W.LIZ(this.r)) {
                    this.I = this.C;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("max_visited_common_live_end_show_time_");
                    sb3.append(Eh().j);
                    featureManager.LJIILL(StringBuilderCache.release(sb3), Long.valueOf(this.C), FeatureType.DYNAMIC);
                }
            }
        }
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            c944430aZi.LIZ();
        }
        this.f10152J = false;
        this.K = false;
        this.u = false;
        this.w = false;
        this.y = false;
        this.z = false;
        oi(1002, (OnMessageListener) this.L0.getValue());
        this.f10154X.LJ();
        Lazy lazy2 = ServiceCache.LIZ;
        IFeatureService iFeatureService2 = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService2 != null) {
            iFeatureService2.onPreviewVHNotShow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ii() {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget.Ii():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        if (this.K) {
            Ii();
            this.K = false;
        }
    }

    public static HashMap xi(Room room) {
        HashMap map = new HashMap();
        if (room != null && room.isWithLinkMic() && (room.isLiveTypeAudio() || room.getLinkMicLayout() == 16)) {
            map.put("interact_function", "chat_room");
        }
        return map;
    }

    public final void Gi(Aweme aweme) throws JSONException {
        if (((C917550ZsM) LivePreviewStuckOpt.LIZIZ.getValue()).LIZIZ()) {
            Task.callInBackground(new ACallableS117S0200000_22(this, aweme, 7));
            return;
        }
        Hi(aweme);
        Ci(aweme);
        Ki(aweme);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) throws JSONException {
        C296860BdZ c296860BdZ;
        super.Sh(i);
        Di();
        C944430aZi c944430aZi = this.A;
        if (c944430aZi != null) {
            c944430aZi.LIZ();
        }
        this.u = true;
        if (((Boolean) GroupLivePlayModeReportSettings.LIZ.getValue()).booleanValue() && (c296860BdZ = this.Z) != null) {
            c296860BdZ.LIZ = 0L;
            ((LinkedHashMap) c296860BdZ.LIZIZ).clear();
        }
    }

    public static void Ki(Aweme aweme) {
        IRoom liveRoom;
        Room room;
        ImageModel imageModel;
        String idString;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && (imageModel = room.operationLabel) != null && imageModel.getImageType() == 42) {
            Pair[] pairArr = new Pair[3];
            User owner = room.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            pairArr[0] = TuplesKt.to("anchor_id", idString);
            pairArr[1] = TuplesKt.to("room_id", String.valueOf(room.getId()));
            pairArr[2] = TuplesKt.to("user_id", AccountProxyService.userService().getCurUserId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_update_reward_live_label_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget", "logRewardLabelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    public final void Ci(Aweme aweme) throws JSONException {
        IRoom liveRoom;
        Room room;
        String string;
        String string2;
        String idStr;
        Integer numValueOf;
        List<ContentTag> list;
        List<ContentTag> list2;
        String challengeName;
        JSONObject jSONObject = new JSONObject();
        String str = null;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            try {
                LiveModelUtil liveModelUtil = LiveModelUtil.INSTANCE;
                String str2 = room.liveHashTagJson;
                liveModelUtil.getClass();
                Challenge challengeLIZ = LiveModelUtil.LIZ(str2);
                if (C923490a1w.LIZ() && challengeLIZ != null && (challengeName = challengeLIZ.getChallengeName()) != null && challengeName.length() != 0) {
                    jSONObject.put("challenge_info", challengeLIZ);
                } else {
                    jSONObject.put("content_tag", room.contentTag);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.liv467", "llivcovi", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            LabelInfo labelInfo = room.dynamicLabel;
            if (labelInfo != null) {
                string = Long.valueOf(labelInfo.getLabelType()).toString();
            } else {
                string = null;
            }
            LabelInfo labelInfo2 = room.assistLabel;
            if (labelInfo2 != null) {
                string2 = Long.valueOf(labelInfo2.getLabelType()).toString();
            } else {
                string2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("scene_id", "1007");
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            User owner = room.getOwner();
            if (owner == null || (idStr = owner.getIdStr()) == null) {
                idStr = "0";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", idStr);
            eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
            Intrinsics.checkNotNull(aweme);
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("order", Integer.valueOf(aweme.getAwemePosition()));
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("notice_type", C142S.LIZ);
            eventMapBuilderNewBuilder.appendParam("show_cnt", String.valueOf(C142S.LIZJ));
            eventMapBuilderNewBuilder.appendParam("yellow_dot_logid", C142S.LJ);
            eventMapBuilderNewBuilder.appendParam("is_first_label", string);
            eventMapBuilderNewBuilder.appendParam("is_second_label", string2);
            eventMapBuilderNewBuilder.appendParam("basic_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            ImageModel imageModel = room.operationLabel;
            if (imageModel != null) {
                eventMapBuilderNewBuilder.appendParam("sub_info", Integer.valueOf(imageModel.getImageType()));
            } else {
                ImageModel imageModel2 = room.contentLabel;
                if (imageModel2 != null) {
                    numValueOf = Integer.valueOf(imageModel2.getImageType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("main_info", numValueOf);
            }
            RoomAppearance roomAppearance = room.appearance;
            if (roomAppearance != null && (list = roomAppearance.contentTags) != null && (!list.isEmpty())) {
                RoomAppearance roomAppearance2 = room.appearance;
                if (roomAppearance2 != null && (list2 = roomAppearance2.contentTags) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ContentTag) it.next()).getText());
                    }
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        while (it2.hasNext()) {
                            next = ((String) next) + ',' + ((String) it2.next());
                        }
                        str = (String) next;
                    } else {
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                }
                eventMapBuilderNewBuilder.appendParam("tag_name", str);
            }
            if (room.getLiveRoomMode() != 5) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_cover_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget", "logLiveCoverInfo", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        String idStr;
        long id;
        Integer numValueOf;
        User owner;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.r = aweme;
        this.q = room;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 413), 155));
        Room room2 = this.q;
        if (room2 != null) {
            this.A = new C944430aZi(room2, Eh());
        }
        String strLJJIII = "";
        if (TextUtils.equals(Eh().j, "homepage_hot") || TextUtils.equals(Eh().j, "ad_feedslive")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
            eventMapBuilderNewBuilder.appendParam("action_type", "slide");
            Room room3 = this.q;
            if (room3 == null || (owner = room3.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
                idStr = "0";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", idStr);
            Room room4 = this.q;
            if (room4 != null) {
                id = room4.getId();
            } else {
                id = 0;
            }
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(id));
            Aweme aweme2 = this.r;
            Intrinsics.checkNotNull(aweme2);
            eventMapBuilderNewBuilder.appendParam("request_id", aweme2.getRequestId());
            Aweme aweme3 = this.r;
            if (aweme3 != null) {
                numValueOf = Integer.valueOf(aweme3.getAwemePosition());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("order", String.valueOf(numValueOf));
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            String curUserId = AccountProxyService.get().userService().getCurUserId();
            if (curUserId == null) {
                curUserId = "";
            }
            eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
            eventMapBuilderNewBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
            C215293197g.LIZIZ.LJJIL().LJFF(eventMapBuilderNewBuilder.builder());
        }
        this.f10155Y = new C916310ZqM();
        if (((Boolean) GroupLivePlayModeReportSettings.LIZ.getValue()).booleanValue()) {
            Aweme aweme4 = this.r;
            if (aweme4 != null) {
                strLJJIII = CommonAdDataBaseUtils.LJJIII(aweme4, Eh().j);
            }
            this.Z = new C296860BdZ(this.q, strLJJIII);
        }
        this.f10154X.LJFF(this.r, null, Eh().j);
    }

    public final Pair<String, String> yi(int i) {
        InterfaceC912590ZkM featureManager;
        C920690ZxQ c920690ZxQ;
        int iIntValue;
        boolean z;
        int awemePosition;
        int iIntValue2;
        long roomId;
        long jLongValue;
        long jLongValue2;
        Object feature;
        long jLongValue3;
        long id;
        int i2;
        long jCurrentTimeMillis;
        Pair pair;
        InterfaceC912590ZkM featureManager2 = null;
        if (!ui()) {
            return null;
        }
        Lazy lazy = ServiceCache.LIZ;
        int iIntValue3 = 0;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
        } else {
            featureManager = null;
        }
        String str = Eh().j;
        if (i == 1) {
            int i3 = this.H;
            long j = this.I;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("max_visited_common_live_position_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("max_visited_common_live_end_show_time_");
            sb2.append(str);
            c920690ZxQ = new C920690ZxQ(i3, j, strRelease, StringBuilderCache.release(sb2), 2, 3, "last_enter_inner_common_room_id_for_show_gap", this.G, "total_common_shrink_count", new ALambdaS906S0100000_22(this, 405), new ALambdaS906S0100000_22(this, 406));
        } else {
            int i4 = this.B;
            long j2 = this.C;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("max_visited_live_position_");
            sb3.append(str);
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("max_visited_live_end_show_time_");
            sb4.append(str);
            c920690ZxQ = new C920690ZxQ(i4, j2, strRelease2, StringBuilderCache.release(sb4), 1, 2, "last_enter_inner_room_id_for_show_gap", this.F, "total_shrink_count", new ALambdaS906S0100000_22(this, 407), new ALambdaS906S0100000_22(this, 408));
        }
        if (featureManager != null) {
            iIntValue = ((Number) featureManager.getFeature(c920690ZxQ.LIZJ, -1)).intValue();
        } else {
            iIntValue = -1;
        }
        int iMax = Math.max(iIntValue, c920690ZxQ.LIZ);
        long jLongValue4 = -1;
        if (featureManager != null) {
            jLongValue4 = ((Number) featureManager.getFeature(c920690ZxQ.LIZLLL, -1L)).longValue();
        }
        long jMax = Math.max(jLongValue4, c920690ZxQ.LIZIZ);
        IFeatureService iFeatureService2 = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService2 != null) {
            featureManager2 = iFeatureService2.getFeatureManager();
        }
        if (featureManager2 != null && ((Number) featureManager2.getFeature("refresh_aweme_list", 0)).intValue() == c920690ZxQ.LJ) {
            z = true;
            featureManager2.LJIILL("refresh_aweme_list", Integer.valueOf(c920690ZxQ.LJFF), FeatureType.DYNAMIC);
            c920690ZxQ.LJII.clear();
        } else {
            z = false;
        }
        Integer num = Eh().n;
        if (num != null) {
            awemePosition = num.intValue();
        } else {
            Aweme aweme = this.r;
            Intrinsics.checkNotNull(aweme);
            awemePosition = aweme.getAwemePosition();
        }
        if (featureManager2 != null) {
            iIntValue3 = ((Number) featureManager2.getFeature(c920690ZxQ.LJIIIIZZ, 0)).intValue();
        }
        int i5 = awemePosition + iIntValue3;
        if (featureManager2 != null) {
            iIntValue2 = ((Number) featureManager2.getFeature("max_visited_aweme_item_index", -1)).intValue();
        } else {
            iIntValue2 = -1;
        }
        int i6 = iIntValue2 + iIntValue3;
        Room room = this.q;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(roomId);
        sb5.append('_');
        sb5.append(i5);
        String strRelease3 = StringBuilderCache.release(sb5);
        if (z) {
            if (featureManager2 != null) {
                featureManager2.LJIILL(c920690ZxQ.LIZJ, Integer.valueOf(awemePosition), FeatureType.DYNAMIC);
                featureManager2.removeFeature(c920690ZxQ.LJIIIIZZ);
            }
            pair = TuplesKt.to(-5, Long.valueOf(System.currentTimeMillis() - jMax));
            iMax = awemePosition;
        } else {
            if (featureManager2 != null) {
                jLongValue = ((Number) featureManager2.getFeature("enter_other_homepage_tab_time", 0L)).longValue();
                jLongValue2 = ((Number) featureManager2.getFeature("video_play_time", 0L)).longValue();
            } else {
                jLongValue = 0;
                jLongValue2 = 0;
            }
            long lastTimeEnterBackground = AppMonitor.INSTANCE.getLastTimeEnterBackground();
            String str2 = "";
            if (this.D < jLongValue2) {
                if (featureManager2 != null) {
                    feature = featureManager2.getFeature("video_play_enter_from", "");
                } else {
                    feature = null;
                }
            } else {
                feature = this.E;
            }
            if (Math.max(lastTimeEnterBackground, jLongValue) < Math.max(this.D, jLongValue2)) {
                CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "ad_feedslive", "ad_link"}), feature);
            }
            if (iMax == -1) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - C997103oM.LIZ.LJIIL;
                if (featureManager2 != null) {
                    featureManager2.LJIILL(c920690ZxQ.LIZJ, Integer.valueOf(awemePosition), FeatureType.DYNAMIC);
                }
                pair = TuplesKt.to(-1, Long.valueOf(jCurrentTimeMillis2));
            } else {
                boolean zContains = c920690ZxQ.LJII.contains(strRelease3);
                if (featureManager2 != null) {
                    String str3 = (String) featureManager2.getFeature(c920690ZxQ.LJI, "");
                    if (str3 != null) {
                        str2 = str3;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(Eh().j);
                    sb6.append("_livesdk_live_window_duration_time");
                    jLongValue3 = ((Number) featureManager2.getFeature(StringBuilderCache.release(sb6), Long.valueOf(jMax))).longValue();
                } else {
                    jLongValue3 = jMax;
                }
                Room room2 = this.q;
                if (room2 != null) {
                    id = room2.getId();
                } else {
                    id = 0;
                }
                String strValueOf = String.valueOf(id);
                if (zContains) {
                    if (TextUtils.equals(str2, strValueOf)) {
                        if (featureManager2 != null) {
                            featureManager2.removeFeature(c920690ZxQ.LJI);
                        }
                        pair = TuplesKt.to(-4, Long.valueOf(System.currentTimeMillis() - jLongValue3));
                    } else if (i5 == i6) {
                        pair = TuplesKt.to(-3, Long.valueOf(System.currentTimeMillis() - jLongValue3));
                    } else {
                        pair = TuplesKt.to(-2, Long.valueOf(System.currentTimeMillis() - jLongValue3));
                    }
                } else {
                    int i7 = (i5 - iMax) - 1;
                    if (i7 < 0) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("gap: ");
                        sb7.append(i7);
                        sb7.append(", position: ");
                        sb7.append(awemePosition);
                        sb7.append(", currentMaxLivePosition: ");
                        sb7.append(iMax);
                        sb7.append(", maxVisitedAwemeItemIndex: ");
                        sb7.append(i6);
                        sb7.append(", shrinkIndex: ");
                        sb7.append(iIntValue3);
                        C1EWD.LIZJ(5, "LFM-LiveShowGap", StringBuilderCache.release(sb7));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        i2 = -6;
                        iMax = i5;
                    } else {
                        i2 = i7;
                        jCurrentTimeMillis = jMax;
                    }
                    if (featureManager2 != null) {
                        featureManager2.LJIILL(c920690ZxQ.LIZJ, Integer.valueOf(i5), FeatureType.DYNAMIC);
                    }
                    if (i7 == 0) {
                        pair = TuplesKt.to(Integer.valueOf(i2), 0L);
                    } else {
                        pair = TuplesKt.to(Integer.valueOf(i2), Long.valueOf(System.currentTimeMillis() - jMax));
                    }
                    jMax = jCurrentTimeMillis;
                }
            }
        }
        c920690ZxQ.LJIIIZ.invoke(Integer.valueOf(iMax));
        c920690ZxQ.LJIIJ.invoke(Long.valueOf(jMax));
        c920690ZxQ.LJII.add(strRelease3);
        return TuplesKt.to(String.valueOf(((Number) pair.getFirst()).intValue()), String.valueOf(((Number) pair.getSecond()).longValue()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x012e, code lost:
    
        if (r0.uiLayout == 29) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:223:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Hi(com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            Method dump skipped, instructions count: 1385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget.Hi(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
