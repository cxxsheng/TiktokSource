package com.ss.android.ugc.aweme.feed.skylight.biz.live;

import X.AbstractC202426142j;
import X.AnonymousClass1102;
import X.AnonymousClass1421;
import X.AnonymousClass1422;
import X.AnonymousClass1429;
import X.AnonymousClass1438;
import X.C0AGR;
import X.C1125370fHY;
import X.C1281390jLC;
import X.C140P;
import X.C141A;
import X.C141B;
import X.C141D;
import X.C141G;
import X.C141J;
import X.C141T;
import X.C141Y;
import X.C142A;
import X.C142L;
import X.C142P;
import X.C142S;
import X.C142W;
import X.C142X;
import X.C142Y;
import X.C142Z;
import X.C143G;
import X.C1440650nU4;
import X.C194748111b;
import X.C1BN0;
import X.C202396141f;
import X.C202405141o;
import X.C202409141s;
import X.C202414141x;
import X.C202417142a;
import X.C202418142b;
import X.C202419142c;
import X.C202421142e;
import X.C202424142h;
import X.C202429142m;
import X.C202430142n;
import X.C202431142o;
import X.C2329561G0p;
import X.C3145013s;
import X.C776410UQy;
import X.C788130Up6;
import X.C902900ZNl;
import X.C921650Zyy;
import X.C927870a90;
import X.C938450aQ4;
import X.C938710aQU;
import X.C938720aQV;
import X.C939740aS9;
import X.InterfaceC202422142f;
import X.InterfaceC202425142i;
import X.InterfaceC2270331Dmu;
import X.InterfaceC902890ZNk;
import X.InterfaceC912590ZkM;
import X.InterfaceC938700aQT;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.alog.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.FollowTopAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.experiment.PreciseCheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLiteLiveExp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedApi;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.PublisherInfo;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class FollowSkyLightLiveBiz extends AnonymousClass1429<C939740aS9> {
    public List<? extends C141Y> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends C141Y> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public Set<Long> LIZLLL = SetsKt__SetsKt.emptySet();
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final PublishSubject<AnonymousClass1421> LJFF;
    public final Map<String, AnonymousClass1421> LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public List<? extends C141Y> LJIIJ;
    public List<? extends C141Y> LJIIJJI;
    public final Lazy LJIIL;
    public final C938720aQV LJIILIIL;
    public final C938710aQU LJIILJJIL;
    public final C202418142b LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final CompositeDisposable LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public TenantPublishers LJIL;
    public final Lazy LJJ;
    public Disposable LJJI;
    public long LJJIFFI;

    @Override // X.AnonymousClass1429, X.C141R
    public final boolean LJIJ() {
        return true;
    }

    @Override // X.C141R
    public final SkyLightReq LJIILL() {
        return SkyLightReq.LiveFeedApi;
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final boolean LJIILLIIL() {
        return AnonymousClass1438.LIZLLL;
    }

    @Override // X.C141R
    public final List<C141Y> currentData() {
        return this.LIZIZ;
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final boolean LIZIZ() {
        return LJJ().LIZIZ();
    }

    @Override // X.C141R
    public final boolean LJIIIZ() {
        return !this.LIZIZ.isEmpty();
    }

    public final ICheckLiveStateService LJIL() {
        return (ICheckLiveStateService) this.LJIIL.getValue();
    }

    public final InterfaceC202422142f LJJ() {
        return (InterfaceC202422142f) this.LJII.getValue();
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final boolean hasMore() {
        return LJJ().hasMore();
    }

    @Override // X.C141R
    public final List<SecType> LJIIJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new SecType[]{C202405141o.LJFF, new SecType() { // from class: X.142g
            {
                SetsKt__SetsJVMKt.setOf(-1);
                C202433142q c202433142q = C202427142k.LJFF;
            }
        }});
    }

    public final void LJJII() {
        InterfaceC202425142i interfaceC202425142iLJJJIL;
        TenantPublishers tenantPublishers = this.LJIL;
        if (tenantPublishers != null) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (interfaceC202425142iLJJJIL = iLiveOuterServiceLLLLLLIL.LJJJIL()) != null) {
                interfaceC202425142iLJJJIL.LIZLLL("follow_top", tenantPublishers, null);
                interfaceC202425142iLJJJIL.LJII("WebcastFollowTopRefreshMessage", (C202419142c) this.LJIIZILJ.getValue());
            }
            this.LJIJJ = true;
        }
    }

    public final void LJJIIJZLJL() {
        Room roomLIZJ;
        Long lValueOf;
        List<? extends C141Y> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C939740aS9 c939740aS9 = ((C141Y) it.next()).LIZIZ;
            if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null && (lValueOf = Long.valueOf(roomLIZJ.getId())) != null) {
                arrayList.add(lValueOf);
            }
        }
        this.LIZLLL = CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AnonymousClass1429, X.C141R
    public final void LIZLLL() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        InterfaceC202425142i interfaceC202425142iLJJJIL;
        LifecycleOwner lifecycleOwner = null;
        this.LIZ = null;
        this.LJ.dispose();
        this.LJIJI.dispose();
        this.LJIJJLI = false;
        EventBusWrapper.unregister(this);
        LJJ().LIZLLL();
        this.LJJIFFI = 0L;
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        Object value = this.LJIILLIIL.getValue();
        if (value == null) {
            liveHostWsMessageBridgeLIZ.getClass();
        } else {
            liveHostWsMessageBridgeLIZ.LJI.remove(value);
        }
        LJIL().unRegisterCallback("sky_light");
        LJIL().LJJII("sky_light");
        C202396141f c202396141f = this.LIZ;
        if (c202396141f != null) {
            lifecycleOwner = c202396141f.LIZIZ;
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(lifecycleOwner);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0((C202421142e) this.LJIJ.getValue());
        }
        if (this.LJIJJ && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (interfaceC202425142iLJJJIL = iLiveOuterServiceLLLLLLIL.LJJJIL()) != null) {
            interfaceC202425142iLJJJIL.LIZJ((C202419142c) this.LJIIZILJ.getValue());
            interfaceC202425142iLJJJIL.LJFF("follow_top");
        }
        this.LJIJJ = false;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0aQV] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0aQU] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.142b] */
    public FollowSkyLightLiveBiz() {
        PublishSubject<AnonymousClass1421> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 138));
        this.LJIIIZ = "";
        this.LJIIJ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIJJI = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(829));
        this.LJIILIIL = new ICheckLiveCallBack() { // from class: X.0aQV
            @Override // com.bytedance.android.livehostapi.business.ICheckLiveCallBack
            public final void LIZ(int i, LiveStatusPushEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.b == ICheckLiveStateService.LiveState.FINISH.getValue() && this.LIZ.LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(event.LIZ()))) {
                    final FollowSkyLightLiveBiz followSkyLightLiveBiz = this.LIZ;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.141z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1422 anonymousClass1422;
                            FollowSkyLightLiveBiz followSkyLightLiveBiz2 = followSkyLightLiveBiz;
                            C202396141f c202396141f = followSkyLightLiveBiz2.LIZ;
                            if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                                anonymousClass1422.LIZLLL(followSkyLightLiveBiz2, null);
                            }
                        }
                    });
                }
            }
        };
        this.LJIILJJIL = new InterfaceC938700aQT() { // from class: X.0aQU
            @Override // X.InterfaceC938700aQT
            public final void LIZ(C0AG6 message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Integer num = message.c;
                int value = ICheckLiveStateService.DistributionStatus.LIVING_OFF.getValue();
                if (num != null && num.intValue() == value && this.LIZ.LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(message.a)))) {
                    final FollowSkyLightLiveBiz followSkyLightLiveBiz = this.LIZ;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.1420
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1422 anonymousClass1422;
                            FollowSkyLightLiveBiz followSkyLightLiveBiz2 = followSkyLightLiveBiz;
                            C202396141f c202396141f = followSkyLightLiveBiz2.LIZ;
                            if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                                anonymousClass1422.LIZLLL(followSkyLightLiveBiz2, null);
                            }
                        }
                    });
                }
            }
        };
        this.LJIILL = new C141D() { // from class: X.142b
            @Override // X.C141D
            public final void LIZIZ() {
                FollowSkyLightLiveBiz followSkyLightLiveBiz = this.LIZ;
                followSkyLightLiveBiz.getClass();
                Lazy lazy = CheckLiveStateEntranceOpt.LIZIZ;
                if (!((C194748111b) lazy.getValue()).LIZIZ() && !PreciseCheckLiveStateEntranceOpt.INSTANCE.enableSkylight()) {
                    return;
                }
                int iMin = Math.min(followSkyLightLiveBiz.LJIIJJI.size(), 6);
                if ((!Intrinsics.areEqual(followSkyLightLiveBiz.LJIIIZ, "load_more") && !Intrinsics.areEqual(followSkyLightLiveBiz.LJIIIZ, "scroll_stop")) || iMin <= 0) {
                    return;
                }
                followSkyLightLiveBiz.LJIIJ = followSkyLightLiveBiz.LJIIJJI.subList(0, iMin);
                if (((C194748111b) lazy.getValue()).LIZJ()) {
                    FollowSkyLightLiveBiz.LJJIII(followSkyLightLiveBiz, null, FollowSkyLightLiveBiz.LJIJJLI(followSkyLightLiveBiz.LJIIIZ, followSkyLightLiveBiz.LJIIJ), 1);
                } else {
                    FollowSkyLightLiveBiz.LJJIII(followSkyLightLiveBiz, FollowSkyLightLiveBiz.LJIJJ(followSkyLightLiveBiz.LJIIJ), null, 2);
                }
            }

            @Override // X.C141D
            public final void LIZ(String type, List<? extends C141Y> list, C141Y c141y) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.LJJIIJ(type, list, c141y);
            }
        };
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 136));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 137));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 139));
        this.LJIJI = new CompositeDisposable();
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(450));
    }

    @Override // X.C141R
    public final void LJIIL(List<? extends C141Y> currentShowingData) {
        Intrinsics.checkNotNullParameter(currentShowingData, "currentShowingData");
        this.LIZJ = currentShowingData;
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final Observable<C141T> LIZ(C141A params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return LJJ().LIZ(params);
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final int LJIJI(C141Y c141y) {
        C939740aS9 c939740aS9;
        Room roomLIZJ;
        RoomFeedData roomFeedData;
        FollowTopAppearance followTopAppearance;
        if (c141y != null && (c939740aS9 = c141y.LIZIZ) != null && (roomLIZJ = c939740aS9.LIZJ()) != null && (roomFeedData = roomLIZJ.roomFeedData) != null && (followTopAppearance = roomFeedData.getFollowTopAppearance()) != null) {
            return followTopAppearance.getStyle();
        }
        return 0;
    }

    public static SubscribeRequest LJIJJ(List list) {
        Room roomLIZJ;
        SubscribeRequest subscribeRequest = new SubscribeRequest();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C939740aS9 c939740aS9 = ((C141Y) it.next()).LIZIZ;
            if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null) {
                C0AGR c0agr = new C0AGR();
                String ownerUserIdString = roomLIZJ.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                c0agr.LIZ(ownerUserIdString);
                c0agr.b = 4L;
                c0agr.c = 1L;
                c0agr.d = roomLIZJ.getCreateTime();
                c0agr.e = System.currentTimeMillis();
                c0agr.f = roomLIZJ.getRoomId();
                arrayList.add(c0agr);
            }
        }
        subscribeRequest.a = arrayList;
        return subscribeRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C141R
    public final void LJI(C202396141f skyLightContext) {
        AnonymousClass1422 anonymousClass1422;
        Intrinsics.checkNotNullParameter(skyLightContext, "skyLightContext");
        this.LIZ = skyLightContext;
        EventBusWrapper.register(this);
        Observable<AnonymousClass1421> observableThrottleLatest = this.LJFF.throttleLatest(60, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableThrottleLatest, "throttleLatest(...)");
        Disposable disposableSubscribe = RxExtKt.LIZ(observableThrottleLatest).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 115), 45), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(342), 45));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        RxExtKt.lifecycle(disposableSubscribe, skyLightContext.LIZIZ);
        C202430142n.LIZ.getClass();
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && aBManager.getBooleanValue(true, "enable_refresh_high_value_relation", 31744, false)) {
            C3145013s.LIZ.getClass();
            if (!C3145013s.LIZ()) {
                LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
                Object value = this.LJIILLIIL.getValue();
                if (value == null) {
                    liveHostWsMessageBridgeLIZ.getClass();
                } else {
                    liveHostWsMessageBridgeLIZ.LJI.add(value);
                }
            }
        }
        C3145013s.LIZ.getClass();
        if (C3145013s.LIZ()) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                LifecycleOwner lifecycleOwner = skyLightContext.LIZIZ;
                c788130Up6.getClass();
                C788130Up6.LIZ(C1BN0.class, mPFTabChangeAbility, lifecycleOwner);
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(skyLightContext.LIZIZ);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.kf1((C202421142e) this.LJIJ.getValue());
            }
        }
        Lazy lazy = CheckLiveStateEntranceOpt.LIZIZ;
        if (((C194748111b) lazy.getValue()).LIZIZ() || PreciseCheckLiveStateEntranceOpt.INSTANCE.enableSkylight()) {
            if (((C194748111b) lazy.getValue()).LIZJ()) {
                LJIL().l0("sky_light", this.LJIILJJIL);
            } else {
                LJIL().registerCallback("sky_light", this.LJIILIIL);
            }
        }
        C202396141f c202396141f = this.LIZ;
        if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
            anonymousClass1422.LJI(this.LJIILL);
        }
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final boolean LJIIIIZZ(List<String> uids) {
        String idString;
        User userLIZLLL;
        Room roomLIZJ;
        User owner;
        Intrinsics.checkNotNullParameter(uids, "uids");
        List<? extends C141Y> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : list) {
            C141Y c141y = (C141Y) obj;
            for (String str : uids) {
                if (c141y.LIZ == 1) {
                    C939740aS9 c939740aS9 = c141y.LIZIZ;
                    String userId = null;
                    if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null && (owner = roomLIZJ.getOwner()) != null) {
                        idString = owner.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!TextUtils.equals(str, idString)) {
                        C939740aS9 c939740aS92 = c141y.LIZIZ;
                        if (c939740aS92 != null && (userLIZLLL = c939740aS92.LIZLLL()) != null) {
                            userId = userLIZLLL.getUserId();
                        }
                        if (TextUtils.equals(str, userId)) {
                        }
                    }
                    z = true;
                    break;
                }
            }
            arrayList.add(obj);
        }
        List<? extends C141Y> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (z) {
            int size = this.LIZIZ.size() - mutableList.size();
            if (size > 0) {
                this.LJJIFFI = Math.max(this.LJJIFFI - size, 0L);
            }
            this.LIZIZ = mutableList;
            LJJIIJZLJL();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLivePushEvent(X.AnonymousClass1421 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = X.C153100bW.LIZ
            if (r0 == 0) goto L14
            X.141J r0 = X.C141J.LIZ
            r0.getClass()
            boolean r0 = X.C141J.LIZ()
            if (r0 != 0) goto L2b
        L14:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.CheckLiveStateEntranceOpt.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.111b r0 = (X.C194748111b) r0
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L2b
            com.ss.android.ugc.aweme.experiment.PreciseCheckLiveStateEntranceOpt r0 = com.ss.android.ugc.aweme.experiment.PreciseCheckLiveStateEntranceOpt.INSTANCE
            boolean r0 = r0.enableSkylight()
            if (r0 != 0) goto L2b
            return
        L2b:
            r6.getClass()
            com.ss.android.ugc.aweme.activity.LiveStatusType r0 = com.ss.android.ugc.aweme.activity.LiveStatusType.FINISH
            long r1 = r0.getValue()
            r3 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L5e
            java.util.Map<java.lang.String, X.1421> r1 = r5.LJI
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r1.remove(r0)
            java.lang.String r0 = java.lang.String.valueOf(r3)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r0 = r5.LJIIIIZZ(r0)
            if (r0 == 0) goto L5d
            X.141f r0 = r5.LIZ
            if (r0 == 0) goto L5d
            X.1422 r1 = r0.LIZJ
            if (r1 == 0) goto L5d
            r0 = 0
            r1.LIZLLL(r5, r0)
        L5d:
            return
        L5e:
            com.ss.android.ugc.aweme.activity.LiveStatusType r0 = com.ss.android.ugc.aweme.activity.LiveStatusType.START
            long r1 = r0.getValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L5d
            java.util.Set<java.lang.Long> r1 = r5.LIZLLL
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L5d
            java.util.Map<java.lang.String, X.1421> r1 = r5.LJI
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r1.put(r0, r6)
            io.reactivex.subjects.PublishSubject<X.1421> r0 = r5.LJFF
            r0.onNext(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz.onLivePushEvent(X.1421):void");
    }

    @Subscribe
    public final void onLiveStatusEvent(RoomStatusEvent event) {
        C202396141f c202396141f;
        AnonymousClass1422 anonymousClass1422;
        Room roomLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Long> list = event.f;
        boolean zNotEmpty = Lists.notEmpty(list);
        List<Long> list2 = list;
        if (!zNotEmpty) {
            if (event.a > 0 && event.d) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(event.a));
                list2 = arrayList;
            } else {
                return;
            }
        }
        Intrinsics.checkNotNull(list2);
        int size = this.LIZIZ.size();
        List<? extends C141Y> list3 = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list3) {
            C939740aS9 c939740aS9 = ((C141Y) obj).LIZIZ;
            if (c939740aS9 == null || (roomLIZJ = c939740aS9.LIZJ()) == null || (!list2.contains(Long.valueOf(roomLIZJ.getId())))) {
                arrayList2.add(obj);
            }
        }
        this.LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        LJJIIJZLJL();
        int size2 = this.LIZIZ.size();
        int i = size - size2;
        if (i > 0) {
            this.LJJIFFI = Math.max(this.LJJIFFI - i, 0L);
        }
        if (size2 != size && (c202396141f = this.LIZ) != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
            anonymousClass1422.LIZLLL(this, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // X.C141R
    public final Observable<C141T> LJIIJJI(C141A requestModel) {
        boolean z;
        String strLJ;
        Observable<C142W> observableFetchLiveFeed;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        C141J.LIZ.getClass();
        if (C141J.LIZIZ != 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        ?? r11 = 0;
        obj = null;
        obj = null;
        if (z) {
            strLJ = C202417142a.LIZ(requestModel.LIZIZ, Integer.valueOf(requestModel.LIZ.LIZ()), requestModel.LJFF, 0L, requestModel.LJI, requestModel.LJII);
        } else {
            C202429142m c202429142m = AbstractC202426142j.LIZ;
            List<Long> insertRoomIds = requestModel.LIZIZ;
            List<Long> list = requestModel.LJ;
            Integer numValueOf = Integer.valueOf(requestModel.LIZ.LIZ());
            boolean z2 = requestModel.LJFF;
            c202429142m.getClass();
            Intrinsics.checkNotNullParameter(insertRoomIds, "insertRoomIds");
            String str = "https://webcast.amemv.com/webcast/feed/?content_type=1&channel_id=37";
            try {
                C202431142o.LIZ.getClass();
                String stringValue = SettingsManager.getInstance().getStringValue("follow_feed_sky_live_url", "");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                if (!TextUtils.isEmpty(stringValue)) {
                    str = stringValue;
                }
                C1440650nU4 c1440650nU4 = new C1440650nU4(str);
                c1440650nU4.LIZIZ("max_time", 0);
                c1440650nU4.LIZLLL("req_from", "follow_live_skylight");
                if (!insertRoomIds.isEmpty()) {
                    c1440650nU4.LIZLLL("insert_room_id_str", CollectionsKt___CollectionsKt.joinToString$default(insertRoomIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    c1440650nU4.LIZIZ("insert_room_reason", 1);
                }
                if (list != null && (!list.isEmpty())) {
                    obj = null;
                    c1440650nU4.LIZLLL("toplist_impr_gids", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                c1440650nU4.LIZLLL("need_pinned_info", "true");
                if (numValueOf != null && (numValueOf.intValue() == 2 || (numValueOf.intValue() == 4 && !z2))) {
                    c1440650nU4.LIZIZ("refresh_mode", 7);
                }
                strLJ = c1440650nU4.LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
                r11 = obj;
            } catch (Exception e) {
                strLJ = str;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.abs91", "greur", "java/lang/Exception", ProfileManager.VERSION);
                Log.e("AbsSkylightFetcher", e.getMessage());
                r11 = obj;
            }
        }
        C142Y.LIZ.getClass();
        if (C142Y.LIZIZ != 0) {
            C142Z.LIZ.getClass();
            if (C142Z.LIZIZ != 0) {
                ILiveService liveService = TTLiveService.getLiveService();
                String realtimeSequenceJson$default = r11;
                if (liveService != null) {
                    InterfaceC902890ZNk featureOuterService = liveService.getFeatureOuterService();
                    realtimeSequenceJson$default = r11;
                    if (featureOuterService != null) {
                        IFeatureService iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ();
                        realtimeSequenceJson$default = r11;
                        if (iFeatureServiceLIZ != null) {
                            realtimeSequenceJson$default = IFeatureService.DefaultImpls.getRealtimeSequenceJson$default(iFeatureServiceLIZ, 3, r11, 2, r11);
                        }
                    }
                }
                LiveFeedApi.LIZ.getClass();
                observableFetchLiveFeed = C1125370fHY.LIZ().fetchLiveFeedPost(strLJ, realtimeSequenceJson$default);
            } else {
                LiveFeedApi.LIZ.getClass();
                observableFetchLiveFeed = C1125370fHY.LIZ().fetchLiveFeedPost(strLJ, r11);
            }
        } else {
            LiveFeedApi.LIZ.getClass();
            observableFetchLiveFeed = C1125370fHY.LIZ().fetchLiveFeed(strLJ);
        }
        return observableFetchLiveFeed.subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(58), 11)).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(59), 11));
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final void LIZJ(Object response, C141A params) {
        C141Y lastVisibleItem;
        AnonymousClass1422 anonymousClass1422;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(params, "params");
        LJJ().LIZJ(response, params);
        C202396141f c202396141f = this.LIZ;
        if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
            lastVisibleItem = anonymousClass1422.getLastVisibleItem();
        } else {
            lastVisibleItem = null;
        }
        LJJIIJ("load_more", this.LIZIZ, lastVisibleItem);
        C141G.LIZ("handle more data success");
    }

    public static TenantPublishers LJIJJLI(String str, List list) {
        User userLIZLLL;
        long jLongValue;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C939740aS9 c939740aS9 = ((C141Y) it.next()).LIZIZ;
            if (c939740aS9 != null && (userLIZLLL = c939740aS9.LIZLLL()) != null) {
                String userId = userLIZLLL.getUserId();
                Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                arrayList.add(new PublisherInfo(userId, Long.valueOf(jLongValue), 4, Long.valueOf(userLIZLLL.getCreateTime()), Long.valueOf(userLIZLLL.getLiveRoomId()), new HashMap()));
            }
        }
        return new TenantPublishers(arrayList, str, "inner_feed", "inner_feed", Long.valueOf(System.currentTimeMillis()));
    }

    public static void LJJIFFI(FollowSkyLightLiveBiz followSkyLightLiveBiz, C141A c141a) {
        C202414141x c202414141x = (C202414141x) followSkyLightLiveBiz.LJJ.getValue();
        Disposable disposable = followSkyLightLiveBiz.LJJI;
        Disposable disposableSubscribe = null;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Observable<C141T> observableLJIIJJI = followSkyLightLiveBiz.LJIIJJI(c141a);
        if (observableLJIIJJI != null) {
            disposableSubscribe = observableLJIIJJI.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS263S0300000_40(followSkyLightLiveBiz, c141a, c202414141x, 11), 45), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(c202414141x, 116), 45));
        }
        followSkyLightLiveBiz.LJJI = disposableSubscribe;
        if (disposableSubscribe != null) {
            followSkyLightLiveBiz.LJ.add(disposableSubscribe);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    @Override // X.C141R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C142A LJ(X.C142A r3, X.C141Y r4) {
        /*
            r2 = this;
            java.lang.String r0 = "statBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger$ModuleName r0 = com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger.ModuleName.LIVE
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3.LJ = r1
            if (r4 == 0) goto L55
            X.0aS9 r0 = r4.LIZIZ
            if (r0 == 0) goto L55
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LIZJ()
            if (r0 == 0) goto L55
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getIdString()
        L28:
            r3.LIZJ = r0
            if (r4 == 0) goto L52
            X.0aS9 r0 = r4.LIZIZ
            if (r0 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LIZJ()
            if (r0 == 0) goto L52
            long r0 = r0.getId()
        L3a:
            r3.LIZLLL = r0
            if (r4 == 0) goto L50
            X.0aS9 r0 = r4.LIZIZ
            if (r0 == 0) goto L50
            boolean r1 = r0.LJIIIZ()
            r0 = 1
            if (r1 != r0) goto L50
        L49:
            r3.LJI = r0
            java.lang.String r0 = "live"
            r3.LJIIIZ = r0
            return r3
        L50:
            r0 = 0
            goto L49
        L52:
            r0 = 0
            goto L3a
        L55:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz.LJ(X.142A, X.141Y):X.142A");
    }

    @Override // X.C141R
    public final void LJIIZILJ(C141Y wrapper, C202424142h viewHolderAttr) {
        final Context context;
        String value;
        Room roomLIZJ;
        LifecycleOwner lifecycleOwner;
        Long lAu0;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(viewHolderAttr, "viewHolderAttr");
        C202409141s.LIZ.storeLong("key_skylight_live_click_time", DateUtils.LIZJ().LIZ);
        boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
        View view = viewHolderAttr.LIZ;
        if (view != null && (context = view.getContext()) != null) {
            if (Intrinsics.areEqual(C142S.LIZ, "live") && !C142S.LJFF) {
                C202396141f c202396141f = this.LIZ;
                if (c202396141f != null && (lifecycleOwner = c202396141f.LIZIZ) != null) {
                    C788130Up6.LIZ.getClass();
                    C140P c140p = (C140P) C788130Up6.LJFF(C140P.class, lifecycleOwner);
                    if (c140p != null && (lAu0 = c140p.Au0()) != null) {
                        long jLongValue = lAu0.longValue();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("last_dot_time", System.currentTimeMillis() - jLongValue);
                        eventMapBuilderNewBuilder.appendParam("notice_type", C142S.LIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("consume_follow_yellow_dot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz", "com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz", "mobClickFromYellowDot", "()V", "0");
                    }
                }
                C142S.LJFF = true;
            }
            final C142A c142a = new C142A();
            if (viewHolderAttr.LJ) {
                value = SkyLightLogger.PageType.EXTEND_SCREEN.getValue();
            } else {
                value = SkyLightLogger.PageType.NORMAL.getValue();
            }
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c142a.LJII = value;
            String value2 = SkyLightLogger.ModuleName.LIVE.getValue();
            Intrinsics.checkNotNullParameter(value2, "<set-?>");
            c142a.LJ = value2;
            if (!zIsLiveAvailable && !LivePluginInstallOpt.LIZ()) {
                if (JxLiteLiveExp.LIZ()) {
                    C927870a90.LIZIZ(context, wrapper.LIZIZ, c142a, viewHolderAttr.LIZIZ, viewHolderAttr.LIZJ, viewHolderAttr.LJFF, new C1281390jLC("homepage_follow", "live_cover", ""), true);
                    return;
                }
                final C939740aS9 c939740aS9 = wrapper.LIZIZ;
                final Rect viewPosRect = viewHolderAttr.LIZIZ;
                final int i = viewHolderAttr.LIZJ;
                final long j = viewHolderAttr.LJFF;
                final C1281390jLC c1281390jLC = new C1281390jLC("homepage_follow", "live_cover", "");
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
                Intrinsics.checkNotNullParameter(viewPosRect, "viewPosRect");
                if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null) {
                    final LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, roomLIZJ);
                    liveLogParamFromRoom.LIZ = "homepage_follow";
                    liveLogParamFromRoom.LIZIZ = "live_cover";
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParamFromRoom);
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a91
                        @Override // X.InterfaceC2270331Dmu
                        public final void onSuccess() {
                            LiveOuterService.LLLLLLIL().LLIIIJ();
                            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParamFromRoom);
                            C927870a90.LIZIZ(context, c939740aS9, c142a, viewPosRect, i, j, c1281390jLC, false);
                        }

                        @Override // X.InterfaceC2270331Dmu
                        public final void onFail(int i2) {
                            liveLogParamFromRoom.LIZ(Integer.valueOf(i2), "error_code");
                            LiveOuterService.LLLLLLIL().LLIIIJ();
                            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParamFromRoom);
                            LiveOuterService.LLLLLLIL().LLIILZL();
                            C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                        }
                    }, c1281390jLC);
                    return;
                }
                return;
            }
            C927870a90.LIZIZ(context, wrapper.LIZIZ, c142a, viewHolderAttr.LIZIZ, viewHolderAttr.LIZJ, viewHolderAttr.LJFF, new C1281390jLC("homepage_follow", "live_cover", ""), false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x0362, code lost:
    
        r0 = r0.getUrls();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cb, code lost:
    
        r0 = r0.getUrls();
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0386  */
    /* JADX WARN: Type inference failed for: r0v135, types: [T, kotlin.Unit] */
    @Override // X.C141R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C142F LJFF(X.C141Y r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz.LJFF(X.141Y, boolean):X.142F");
    }

    public final List<C141Y> LJJI(C142W c142w, C141A c141a) {
        LogPbBean logPbBeanLIZIZ;
        Room roomLIZJ;
        List<C939740aS9> listLIZIZ;
        Long lValueOf;
        C142X c142xLIZ;
        List<Long> listLIZJ;
        List<Long> listLIZJ2;
        boolean z;
        int size;
        C142X c142xLIZ2;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        InterfaceC912590ZkM featureManager;
        if (c142w.LIZ == null && (c142xLIZ2 = c142w.LIZ()) != null) {
            if (LIZIZ()) {
                LJJ().LJ(new C776410UQy(c142xLIZ2.LIZ(), c142xLIZ2.LIZLLL()));
                this.LJJIFFI = c142xLIZ2.LJ();
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (featureOuterService = liveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null) {
                featureManager.LJIILL("followings_online_count", Long.valueOf(c142xLIZ2.LJ()), FeatureType.DYNAMIC);
            }
        }
        Gson gson = GsonHelper.get();
        C142X c142xLIZ3 = c142w.LIZ();
        if (c142xLIZ3 != null) {
            logPbBeanLIZIZ = c142xLIZ3.LIZIZ();
        } else {
            logPbBeanLIZIZ = null;
        }
        String json = GsonProtectorUtils.toJson(gson, logPbBeanLIZIZ);
        List<C939740aS9> listLIZIZ2 = c142w.LIZIZ();
        Integer num = C142P.LJIJI;
        if (num != null && num.intValue() == 38) {
            C142P.LJIJI = null;
            if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            boolean z2 = !z;
            if (listLIZIZ2 != null) {
                size = listLIZIZ2.size();
            } else {
                size = 0;
            }
            AnonymousClass1102.LIZ(size, "live", z2);
        }
        if ((!c141a.LIZIZ.isEmpty()) && c142w.LIZIZ() != null) {
            List<C939740aS9> listLIZIZ3 = c142w.LIZIZ();
            Intrinsics.checkNotNull(listLIZIZ3);
            if (listLIZIZ3.size() <= 1) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        ArrayList arrayList = new ArrayList();
        List<C939740aS9> listLIZIZ4 = c142w.LIZIZ();
        if (listLIZIZ4 != null && (!listLIZIZ4.isEmpty())) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLIZIZ4) {
                if (((C939740aS9) obj).LJIIIIZZ()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C939740aS9 room = (C939740aS9) it.next();
                C141Y.LJ.getClass();
                Intrinsics.checkNotNullParameter(room, "room");
                C141Y c141y = new C141Y();
                c141y.LIZIZ = room;
                arrayList3.add(c141y);
            }
            arrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
        }
        if (LIZIZ() && hasMore()) {
            arrayList.add(LJJ().LJFF());
        }
        if (arrayList.isEmpty()) {
            CrashlyticsWrapper.log(6, "FollowLiveSkylight", "SkylightRoomEmpty");
        } else {
            if ((!c141a.LIZIZ.isEmpty()) && (listLIZIZ = c142w.LIZIZ()) != null) {
                for (C939740aS9 c939740aS9 : listLIZIZ) {
                    List<Long> list = c141a.LIZIZ;
                    Room roomLIZJ2 = c939740aS9.LIZJ();
                    if (roomLIZJ2 != null) {
                        lValueOf = Long.valueOf(roomLIZJ2.getId());
                    } else {
                        lValueOf = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(list, lValueOf)) {
                        c939740aS9.LJIIJJI = 1;
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C939740aS9 c939740aS92 = ((C141Y) it2.next()).LIZIZ;
                if (c939740aS92 != null && (roomLIZJ = c939740aS92.LIZJ()) != null) {
                    roomLIZJ.setLog_pb(json);
                }
            }
        }
        C3145013s.LIZ.getClass();
        if (C3145013s.LIZ() && (c142xLIZ = c142w.LIZ()) != null && (listLIZJ = c142xLIZ.LIZJ()) != null && !listLIZJ.isEmpty() && !this.LJIJJLI) {
            this.LJIJJLI = true;
            ArrayList arrayList4 = new ArrayList();
            C142X c142xLIZ4 = c142w.LIZ();
            if (c142xLIZ4 != null && (listLIZJ2 = c142xLIZ4.LIZJ()) != null) {
                Iterator<T> it3 = listLIZJ2.iterator();
                while (it3.hasNext()) {
                    long jLongValue = ((Number) it3.next()).longValue();
                    PublisherInfo.Builder builder = new PublisherInfo.Builder();
                    builder.publisher_id(String.valueOf(jLongValue));
                    builder.user_id(Long.valueOf(jLongValue));
                    PublisherInfo publisherInfoBuild = builder.build();
                    Intrinsics.checkNotNull(publisherInfoBuild);
                    arrayList4.add(publisherInfoBuild);
                }
            }
            TenantPublishers.Builder builder2 = new TenantPublishers.Builder();
            builder2.publisher_info_list(arrayList4);
            builder2.trigger_reason("open_follow_top");
            builder2.from_page("homepage_follow");
            builder2.to_page("homepage_follow");
            builder2.update_time_ms(Long.valueOf(System.currentTimeMillis()));
            this.LJIL = builder2.build();
            LJJII();
        }
        return arrayList;
    }

    @Override // X.C141R
    public final RecyclerView.ViewHolder LJII(ViewGroup parent, int i, C143G c143g) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = 16;
        if (i != 16) {
            i2 = 1;
        }
        return C142L.LIZ(parent, i2, c143g, C202405141o.LJFF, this);
    }

    @Override // X.C141R
    public final C141B LJIILIIL(SkyLightReq reqApi, Object resp, C141A param) {
        String imprId;
        LogPbBean logPbBeanLIZIZ;
        Intrinsics.checkNotNullParameter(reqApi, "reqApi");
        Intrinsics.checkNotNullParameter(resp, "resp");
        Intrinsics.checkNotNullParameter(param, "param");
        if (resp instanceof C142W) {
            C142W c142w = (C142W) resp;
            List<C141Y> listLJJI = LJJI(c142w, param);
            if (c142w.LIZ == null) {
                this.LIZIZ = listLJJI;
                LJJIIJZLJL();
            }
            C141B c141b = new C141B();
            Intrinsics.checkNotNullParameter(listLJJI, "<set-?>");
            c141b.LIZJ = listLJJI;
            C142X c142xLIZ = c142w.LIZ();
            if (c142xLIZ == null || (logPbBeanLIZIZ = c142xLIZ.LIZIZ()) == null || (imprId = logPbBeanLIZIZ.getImprId()) == null) {
                imprId = "";
            }
            c141b.LIZLLL = imprId;
            c141b.LJ = c142w.LIZ;
            c141b.LIZ = SkyLightReq.LiveFeedApi;
            String str = C202405141o.LJFF.LIZJ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c141b.LIZIZ = str;
            return c141b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(java.lang.String r9, java.util.List<? extends X.C141Y> r10, X.C141Y r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz.LJJIIJ(java.lang.String, java.util.List, X.141Y):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02cf  */
    @Override // X.AnonymousClass1429, X.C141R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C141Y r20, X.C202424142h r21, X.C142A r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz.LJIILJJIL(X.141Y, X.142h, X.142A):void");
    }

    public static void LJJIII(FollowSkyLightLiveBiz followSkyLightLiveBiz, SubscribeRequest subscribeRequest, TenantPublishers tenantPublishers, int i) {
        if ((i & 1) != 0) {
            subscribeRequest = null;
        }
        if ((i & 2) != 0) {
            tenantPublishers = null;
        }
        followSkyLightLiveBiz.getClass();
        EventBusWrapper.post(new C938450aQ4(subscribeRequest, tenantPublishers));
    }
}
