package com.ss.android.ugc.aweme.friends.viewmodel;

import X.AnonymousClass1137;
import X.C03WC;
import X.C0G0B;
import X.C100S;
import X.C112H;
import X.C112T;
import X.C112U;
import X.C112Y;
import X.C1360870lPO;
import X.C192188100p;
import X.C19302110Wq;
import X.C19362310iI;
import X.C19425310sS;
import X.C19425410sT;
import X.C19425510sU;
import X.C19425610sV;
import X.C19425710sW;
import X.C19425810sX;
import X.C194773112a;
import X.C194774112b;
import X.C194776112d;
import X.C194790112r;
import X.C194921117s;
import X.C382960Et9;
import X.C383260Etd;
import X.C407660Frt;
import X.C420280GTf;
import X.C781120Udn;
import X.C818920Vxf;
import X.InterfaceC194781112i;
import X.InterfaceC194792112t;
import X.InterfaceC398340Fcr;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AOSubscribeS761S0100000_8;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.api.FriendInfoApi;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.friends.friendlist.OldFriendListMode;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListPayload;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListViewModel;
import com.ss.android.ugc.aweme.friends.friendlist.RelationType;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.friends.model.FriendInfo;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.friends.ws.RelationChange;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS1023S0100000_38;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS51S0001000_38;
import kotlin.jvm.internal.ALambdaS5S0501000_38;
import kotlin.jvm.internal.ALambdaS62S0100100_38;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RawFamiliarFriendsViewModel extends C112H<Object> implements InterfaceC398340Fcr {
    public static final /* synthetic */ int M = 0;
    public final RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1 A;
    public HashSet<String> B;
    public final NextLiveData<Boolean> C;
    public boolean D;
    public final Lazy E;
    public Disposable F;
    public final CompositeDisposable G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public OldFriendListMode f10269J;
    public boolean K;
    public long L;
    public int c;
    public Disposable d;
    public Disposable e;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<C112U> f10270m;
    public boolean n;
    public int o;
    public String p;
    public InterfaceC194781112i q;
    public final Lazy r;
    public ShownDataType s;

    /* renamed from: t, reason: collision with root package name */
    public List<C382960Et9> f10271t;
    public final MutableLiveData<List<C382960Et9>> u;
    public boolean v;
    public long w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(341));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(245));
    public final List<User> g = new ArrayList();
    public final NextLiveData<C112T> h = new NextLiveData<>();
    public final NextLiveData<Boolean> i = new NextLiveData<>();
    public final NextLiveData<Boolean> j = new NextLiveData<>();
    public final NextLiveData<C194773112a> k = new NextLiveData<>();
    public C194774112b l = new C194774112b(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1023);

    static {
        new Object() { // from class: X.112v
        };
    }

    @Override // X.InterfaceC398340Fcr
    public final void yy() {
        sl1(AFLambdaS396S0000000_38.get$arr$(234));
    }

    public static boolean fl1() {
        if (!MateListUtils.LIZJ() && C194921117s.LIZIZ.isExperimentOn()) {
            return true;
        }
        return false;
    }

    public final C112T el1() {
        C112T value = this.h.getValue();
        if (value == null) {
            return new C112T(0);
        }
        return value;
    }

    public static File bl1() {
        String path = null;
        if (FriendListFileCache.LIZIZ() == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        File fileLIZIZ = FriendListFileCache.LIZIZ();
        if (fileLIZIZ != null) {
            path = fileLIZIZ.getPath();
        }
        sb.append(path);
        sb.append(File.separator);
        sb.append("friend_recent_visit");
        return new File(StringBuilderCache.release(sb));
    }

    public final void al1() {
        Observable.create(new AOSubscribeS761S0100000_8(this, 0)).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04Z5
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(354), 98));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.G.dispose();
        ((InterfaceC194792112t) this.E.getValue()).onDestroy();
        if (FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1 listener = this.A;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) RelationChange.b).remove(listener);
        }
        EventBusWrapper.unregister(this);
    }

    public final void rl1() {
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        boolean z = false;
        if (MateEnableExperiment.LIZ() && SettingsManager.getInstance().getBooleanValue("mate_guide_for_familiar_friends_close_delete_cell_exp", false)) {
            List<Object> list = Yk1().LIZ;
            if (list != null && !list.isEmpty()) {
                List<Object> list2 = Yk1().LIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (obj instanceof C19425710sW) {
                        jl1("delete mate guide");
                        z = true;
                    } else {
                        arrayList.add(obj);
                    }
                }
                if (!z) {
                    return;
                }
                Zk1(new ALambdaS922S0100000_38(arrayList, (List<? extends SearchUser>) 543));
                return;
            }
            return;
        }
        jl1("未命中实验,不移除 cell");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kl1() {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.111r<T>> r0 = r10.a
            java.lang.Object r0 = r0.getValue()
            X.111r r0 = (X.C194764111r) r0
            r9 = 0
            if (r0 == 0) goto L98
            java.util.List<T> r4 = r0.LIZ
        Ld:
            java.util.HashSet<java.lang.String> r0 = r10.B
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6e
            if (r4 == 0) goto L6e
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L6e
            java.util.Iterator r3 = r4.iterator()
        L21:
            boolean r0 = r3.hasNext()
            r2 = -1
            if (r0 == 0) goto L9b
            java.lang.Object r1 = r3.next()
            boolean r0 = r1 instanceof X.C19425310sS
            if (r0 == 0) goto L21
            int r0 = r4.indexOf(r1)
            if (r0 == r2) goto L9b
            int r1 = r0 + 1
            r8 = 0
            java.util.List r5 = r4.subList(r8, r1)
            int r0 = r4.size()
            java.util.List r7 = r4.subList(r1, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r6 = r7.size()
        L53:
            if (r8 >= r6) goto L64
            r1 = 100
            if (r8 != r1) goto L6f
            int r0 = r7.size()
            java.util.List r0 = r7.subList(r1, r0)
            r3.addAll(r0)
        L64:
            kotlin.jvm.internal.ALambdaS261S0300000_38 r1 = new kotlin.jvm.internal.ALambdaS261S0300000_38
            r0 = 18
            r1.<init>(r5, r4, r3, r0)
            r10.Zk1(r1)
        L6e:
            return
        L6f:
            java.lang.Object r2 = r7.get(r8)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.friends.adapter.FriendList
            if (r0 == 0) goto L94
            java.util.HashSet<java.lang.String> r1 = r10.B
            r0 = r2
            com.ss.android.ugc.aweme.friends.adapter.FriendList r0 = (com.ss.android.ugc.aweme.friends.adapter.FriendList) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.getSecUid()
        L86:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L94
            r4.add(r2)
        L8f:
            int r8 = r8 + 1
            goto L53
        L92:
            r0 = r9
            goto L86
        L94:
            r3.add(r2)
            goto L8f
        L98:
            r4 = r9
            goto Ld
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel.kl1():void");
    }

    @Override // X.InterfaceC398340Fcr
    public final void oE() {
        Object value = this.b.getValue();
        RelationService.INSTANCE.recUserLegacyService().LIZ();
        AnonymousClass1137 anonymousClass1137 = new AnonymousClass1137(0, 0, 24, C818920Vxf.LIZ.LIZJ(), 0, 0, 0, true, true, null, 1536, 0);
        value.getClass();
        FriendListRepository.LJJ(anonymousClass1137).doOnNext(new AConsumerS125S0100000_38((Function1) new Function1<FamiliarUserList, Unit>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendsCountRequest$observable$1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel] */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FamiliarUserList familiarUserList) {
                ?? EmptyList;
                Set<String> setSubtract;
                Long longOrNull;
                FamiliarUserList familiarUserList2 = familiarUserList;
                List<IMUser> listLJIILIIL = IMProxy.get().getContactService().LJIILIIL("RawFamiliarFriendsViewModel-friendsCountRequest");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILIIL, 10));
                Iterator it = listLJIILIIL.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IMUser) it.next()).getUid());
                }
                List<String> listLJJLIIIJLLLLLLLZ = familiarUserList2.LJJLIIIJLLLLLLLZ();
                if (listLJJLIIIJLLLLLLLZ != null && (setSubtract = CollectionsKt___CollectionsKt.subtract(listLJJLIIIJLLLLLLLZ, arrayList)) != null) {
                    EmptyList = new ArrayList();
                    for (String str : setSubtract) {
                        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                            EmptyList.add(longOrNull);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Observable<FriendInfo> observableCl1 = this.this$0.cl1(EmptyList);
                final RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.this$0;
                observableCl1.subscribe(new AConsumerS125S0100000_38((Function1) new Function1<FriendInfo, Unit>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendsCountRequest$observable$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FriendInfo friendInfo) {
                        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2 = rawFamiliarFriendsViewModel;
                        List<User> users = friendInfo.getUsers();
                        rawFamiliarFriendsViewModel2.getClass();
                        RawFamiliarFriendsViewModel.xl1(users);
                        return Unit.INSTANCE;
                    }
                }, 98));
                return Unit.INSTANCE;
            }
        }, 98)).map(new AFunctionS470S0100000_38((RawFamiliarFriendsViewModel$friendsCountRequest$observable$2) new Function1<FamiliarUserList, String>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendsCountRequest$observable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(FamiliarUserList familiarUserList) {
                FamiliarUserList it = familiarUserList;
                Intrinsics.checkNotNullParameter(it, "it");
                return String.valueOf(it.LJJZ());
            }
        }, 22)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 527), 98), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 528), 98));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1, java.lang.Object] */
    public RawFamiliarFriendsViewModel() {
        new NextLiveData();
        NextLiveData<C112U> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(new C112U(0 == true ? 1 : 0));
        this.f10270m = nextLiveData;
        this.n = true;
        this.p = "";
        this.q = C194790112r.LIZ;
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<FriendInfoApi>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendInfoApi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FriendInfoApi invoke() {
                return (FriendInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FriendInfoApi.class);
            }
        });
        this.s = ShownDataType.SHOWN_DATA_TYPE_UNKNOWN;
        this.u = new MutableLiveData<>();
        ?? r5 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                bool.booleanValue();
                this.this$0.y = true;
                return Unit.INSTANCE;
            }
        };
        this.A = r5;
        this.B = new HashSet<>();
        this.C = new NextLiveData<>();
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 387));
        this.G = new CompositeDisposable();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(157));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 136));
        this.f10269J = OldFriendListMode.FriendsPageFriendsData;
        if (FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            C420280GTf c420280GTf = new WsDataReceiveListener() { // from class: X.0GTf
                public static final List<InterfaceC420270GTe> b = CollectionsKt__CollectionsJVMKt.listOf(RelationChange.a);

                @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                public final void onReceiveMsg(WsDataHolder data) {
                    Object next;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Iterator<T> it = b.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((InterfaceC420270GTe) next).getService() == data.getWsChannelMsg().getService()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    WsDataReceiveListener wsDataReceiveListener = (WsDataReceiveListener) next;
                    if (wsDataReceiveListener != null) {
                        wsDataReceiveListener.onReceiveMsg(data);
                    }
                }
            };
            RelationChange service = RelationChange.a;
            Intrinsics.checkNotNullParameter(service, "service");
            Iterator<T> it = service.LIZ().iterator();
            while (it.hasNext()) {
                WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(20165, ((Number) it.next()).intValue()), new WsDataReceiveListener() { // from class: X.0GTf
                    public static final List<InterfaceC420270GTe> b = CollectionsKt__CollectionsJVMKt.listOf(RelationChange.a);

                    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                    public final void onReceiveMsg(WsDataHolder data) {
                        Object next;
                        Intrinsics.checkNotNullParameter(data, "data");
                        Iterator<T> it2 = b.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((InterfaceC420270GTe) next).getService() == data.getWsChannelMsg().getService()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        WsDataReceiveListener wsDataReceiveListener = (WsDataReceiveListener) next;
                        if (wsDataReceiveListener != null) {
                            wsDataReceiveListener.onReceiveMsg(data);
                        }
                    }
                });
            }
            ArrayList arrayList = (ArrayList) RelationChange.b;
            if (!arrayList.contains(r5)) {
                arrayList.add(r5);
            }
        }
        EventBusWrapper.register(this);
        if (fl1()) {
            C03WC.LIZ(CloseFriendsDataService.INSTANCE.LIZJ(null, new ALambdaS922S0100000_38(this, 530)), this.G);
        }
    }

    @Override // X.InterfaceC398340Fcr
    public final void jL0(User user) {
        if (user == null) {
            return;
        }
        CloseFriendsDataCompactService.INSTANCE.LIZLLL(user);
    }

    @Subscribe
    public final void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        jl1("朋友状态变化");
        this.z = true;
    }

    public static void xl1(List list) {
        if (!IMProxy.get().getContactService().LJI() && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMProxy.get().getContactService().LJJIJ(IMUser.Companion.fromUser((User) it.next()));
            }
        }
    }

    public final void jl1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", ");
        sb.append(str);
        RelationLog.i("FamiliarFriendsVM", StringBuilderCache.release(sb));
    }

    public final void tl1(Function1<? super C112T, C112T> block) {
        ShownDataType shownDataType;
        Intrinsics.checkNotNullParameter(block, "block");
        C112T value = this.h.getValue();
        if (value == null || (shownDataType = value.LIZ) == null) {
            shownDataType = ShownDataType.SHOWN_DATA_TYPE_UNKNOWN;
        }
        this.s = shownDataType;
        C112T value2 = this.h.getValue();
        if (value2 == null) {
            value2 = new C112T(0);
        }
        this.h.postValue(block.invoke(value2));
    }

    public final void yl1(ShownDataType mode) {
        ShownDataType shownDataType;
        Intrinsics.checkNotNullParameter(mode, "mode");
        C112T value = this.h.getValue();
        if (value == null || (shownDataType = value.LIZ) == null) {
            shownDataType = ShownDataType.SHOWN_DATA_TYPE_UNKNOWN;
        }
        this.s = shownDataType;
        C194776112d.LJ(this.h, new ALambdaS922S0100000_38(mode, 547));
    }

    public final void ol1(C781120Udn recordUser) {
        Intrinsics.checkNotNullParameter(recordUser, "recordUser");
        if (!fl1()) {
            if (!recordUser.LIZLLL) {
                if (recordUser.LIZIZ != null) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) this.g, (Function1) new ALambdaS903S0100000_19(recordUser, 476));
                    ((ArrayList) this.g).add(0, recordUser.LIZIZ.getSecond());
                    while (((ArrayList) this.g).size() > 3) {
                        ((ArrayList) this.g).remove(r1.size() - 1);
                    }
                } else {
                    return;
                }
            } else {
                final Pair<Integer, User> pair = recordUser.LIZJ;
                if (pair != null) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) this.g, (Function1) new Function1<User, Boolean>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$refreshRecordUser$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(User user) {
                            User it = user;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(Intrinsics.areEqual(pair.getSecond().getUid(), it.getUid()));
                        }
                    });
                }
            }
            vl1(this.g);
        }
    }

    public final void sl1(Function1<? super C112U, C112U> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C112U value = this.f10270m.getValue();
        int i = 0;
        if (value == null) {
            value = new C112U(i);
        }
        C112U c112uInvoke = block.invoke(value);
        String strLIZIZ = c112uInvoke.LIZ.LIZIZ();
        if (strLIZIZ.length() > 0) {
            FamiliarTabService.INSTANCE.updateFriendCount(strLIZIZ);
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.f10270m.setValue(c112uInvoke);
        } else {
            this.f10270m.postValue(c112uInvoke);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updateCloseFriendsStatus(C407660Frt event) {
        String uid;
        List listLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!fl1()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsUpdateEvent: move, ");
        User user = event.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", ");
        sb.append(event.LIZIZ);
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        User user2 = event.LIZ;
        int i = event.LIZIZ;
        Intrinsics.checkNotNullParameter(user2, "user");
        if (i == 1) {
            listLIZ = C19425410sT.LIZLLL(user2, Yk1().LIZ);
        } else {
            List<Object> list = Yk1().LIZ;
            String uid2 = user2.getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            listLIZ = C19425410sT.LIZ(uid2, list);
        }
        Zk1(new ALambdaS922S0100000_38(listLIZ, (List<? extends SearchUser>) 545));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    public final Observable<FriendInfo> cl1(List<Long> list) {
        ?? arrayList;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            arrayList = new ArrayList();
            int i = 0;
            while (i < list.size()) {
                int i2 = i + LivePhotoEditExperiments.DEFAULT;
                arrayList.add(list.subList(i, Math.min(i2, list.size())));
                i = i2;
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((FriendInfoApi) this.r.getValue()).friendInfo(CollectionsKt___CollectionsKt.joinToString$default((List) it.next(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), 1, ((Number) this.f.getValue()).intValue()));
        }
        Observable<FriendInfo> observableZip = Observable.zip(CollectionsKt___CollectionsKt.toList(arrayList2), new AFunctionS470S0100000_38((RawFamiliarFriendsViewModel$friendInfo$1) new Function1<Object[], FriendInfo>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ FriendInfo invoke(Object[] objArr) {
                Object[] array = objArr;
                Intrinsics.checkNotNullParameter(array, "array");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : array) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.model.FriendInfo");
                    List<User> users = ((FriendInfo) obj).getUsers();
                    if (users == null) {
                        users = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList3.addAll(users);
                }
                new FriendInfo(null);
                return new FriendInfo(arrayList3);
            }
        }, 22));
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        return observableZip;
    }

    public final Observable<Pair<List<FriendList>, C194774112b>> dl1(int i) {
        int size = Yk1().LIZ.size();
        Iterator<Object> it = Yk1().LIZ.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next() instanceof C19425310sS) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        int iCoerceAtLeast = size - RangesKt___RangesKt.coerceAtLeast(i2, 0);
        Object value = this.b.getValue();
        Integer numValueOf = Integer.valueOf(this.q.LJ());
        String str = this.p;
        C194774112b c194774112b = this.l;
        AnonymousClass1137 anonymousClass1137 = new AnonymousClass1137(i, iCoerceAtLeast, numValueOf, str, c194774112b.LIZ, c194774112b.LIZIZ, 1, false, true, 0, 128, 0);
        value.getClass();
        Observable observableObserveOn = FriendListRepository.LJJ(anonymousClass1137).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Observable<Pair<List<FriendList>, C194774112b>> observableDoOnNext = FriendsListMonitor.LJ(observableObserveOn).map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(235), 22)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 526), 98));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    public final Observable<Pair<List<FriendList>, C194774112b>> il1(Integer num) {
        int size;
        Object value = this.b.getValue();
        if (num != null) {
            size = num.intValue();
        } else {
            size = Yk1().LIZ.size();
        }
        Integer numValueOf = Integer.valueOf(this.q.LJ());
        String str = this.p;
        C194774112b c194774112b = this.l;
        int i = c194774112b.LIZ;
        int i2 = c194774112b.LIZIZ;
        value.getClass();
        Observable observableObserveOn = ((AbstractFetcher) FriendListRepository.b.getValue()).request(new AnonymousClass1137(CameraPositionSearchWaitTime.DEFAULT, size, numValueOf, str, i, i2, 1, false, false, 0, 384, 0)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Observable observableDoOnNext = observableObserveOn.map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(237), 22)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 529), 98));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return C0G0B.LIZ(observableDoOnNext);
    }

    public final void ul1(List<? extends FriendList> list) {
        Integer numValueOf;
        boolean z;
        List<C382960Et9> list2;
        Set<String> setLIZIZ;
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncRelation to userList, user count=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", relationList empty=");
        List<C382960Et9> list3 = this.f10271t;
        if (list3 != null && !list3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        if (list == null || list.isEmpty() || (list2 = this.f10271t) == null) {
            return;
        }
        for (C382960Et9 c382960Et9 : list2) {
            if (c382960Et9 != null && (setLIZIZ = c382960Et9.LIZIZ()) != null && !setLIZIZ.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    User user = ((FriendList) obj).getUser();
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(setLIZIZ, uid)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C19302110Wq.LIZIZ(((FriendList) it.next()).getUser(), c382960Et9.LIZ());
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Iterable, java.util.List<T>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.List] */
    public final void vl1(List<? extends User> list) {
        this.q.LIZ();
        if ((!MateListUtils.LIZJ()) && !fl1()) {
            C112T c112tEl1 = el1();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r1 = Yk1().LIZ;
            objectRef.element = r1;
            if (!(r1 instanceof Collection) || !((Collection) r1).isEmpty()) {
                Iterator it = r1.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            int i = c112tEl1.LIZIZ;
            int i2 = this.c;
            if (i2 > 0) {
                List oldList = (List) objectRef.element;
                int i3 = i2 + 1;
                Intrinsics.checkNotNullParameter(oldList, "oldList");
                if (i3 > 0 && i >= 0) {
                    oldList.size();
                }
                ?? mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) oldList);
                if (1 <= i3) {
                    int i4 = 1;
                    while (i < mutableList.size()) {
                        mutableList.remove(i);
                        if (i4 == i3) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                objectRef.element = mutableList;
            }
            if (!list.isEmpty()) {
                List oldList2 = (List) objectRef.element;
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C19425810sX());
                List<FriendList> listLIZ = C100S.LIZ(list);
                Iterator it2 = ((ArrayList) listLIZ).iterator();
                while (it2.hasNext()) {
                    ((FriendList) it2.next()).usedForRecent = true;
                }
                List data = CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) listLIZ);
                Intrinsics.checkNotNullParameter(oldList2, "oldList");
                Intrinsics.checkNotNullParameter(data, "data");
                if (i >= 0) {
                    oldList2.size();
                }
                ?? mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) oldList2);
                mutableList2.addAll(i, data);
                objectRef.element = mutableList2;
            }
            Zk1(new ALambdaS922S0100000_38(objectRef, (Ref.ObjectRef<String>) 546));
            this.c = ((ArrayList) list).size();
        }
    }

    @Override // X.InterfaceC398340Fcr
    public final void d80(User user) {
        Integer numLIZ;
        Set<String> setLIZIZ;
        Set<String> setLIZIZ2;
        Set<String> setLIZIZ3;
        Set<String> setLIZIZ4;
        Set<String> setLIZIZ5;
        if (user != null && user.isFamiliar()) {
            user.newFriendType = 1;
        }
        if (user != null) {
            if (user.getFollowStatus() == 2) {
                user.setFollowerStatus(1);
            } else {
                user.setFollowerStatus(0);
            }
        }
        List<C382960Et9> list = this.f10271t;
        if (list != null) {
            for (C382960Et9 c382960Et9 : list) {
                String uid = null;
                if (c382960Et9 != null) {
                    numLIZ = c382960Et9.LIZ();
                } else {
                    numLIZ = null;
                }
                int value = RelationType.USER_NOT_SHOW.getValue();
                if (numLIZ != null && numLIZ.intValue() == value) {
                    if (c382960Et9 != null && (setLIZIZ5 = c382960Et9.LIZIZ()) != null) {
                        if (user != null) {
                            uid = user.getUid();
                        }
                        if (CollectionsKt___CollectionsKt.contains(setLIZIZ5, uid)) {
                            if (user != null) {
                                user.userNotShow = 2;
                            }
                        }
                    }
                    if (user != null) {
                        user.userNotShow = 1;
                    }
                } else {
                    int value2 = RelationType.USER_NOT_SEE.getValue();
                    if (numLIZ != null && numLIZ.intValue() == value2) {
                        if (c382960Et9 != null && (setLIZIZ4 = c382960Et9.LIZIZ()) != null) {
                            if (user != null) {
                                uid = user.getUid();
                            }
                            if (CollectionsKt___CollectionsKt.contains(setLIZIZ4, uid)) {
                                if (user != null) {
                                    user.userNotSee = 1;
                                }
                            }
                        }
                        if (user != null) {
                            user.userNotSee = 0;
                        }
                    } else {
                        int value3 = RelationType.NON_FRIEND_LIST.getValue();
                        if (numLIZ != null && numLIZ.intValue() == value3) {
                            if (c382960Et9 != null && (setLIZIZ3 = c382960Et9.LIZIZ()) != null) {
                                if (user != null) {
                                    uid = user.getUid();
                                }
                                if (CollectionsKt___CollectionsKt.contains(setLIZIZ3, uid) && user != null) {
                                    user.newFriendType = 2;
                                }
                            }
                        } else {
                            int value4 = RelationType.NOT_SHOW_DAILY.getValue();
                            if (numLIZ != null && numLIZ.intValue() == value4) {
                                if (c382960Et9 != null && (setLIZIZ2 = c382960Et9.LIZIZ()) != null) {
                                    if (user != null) {
                                        uid = user.getUid();
                                    }
                                    if (CollectionsKt___CollectionsKt.contains(setLIZIZ2, uid) && user != null) {
                                        C192188100p.LIZIZ(user, 1, 1);
                                    }
                                }
                            } else {
                                int value5 = RelationType.NOT_SEE_DAILY.getValue();
                                if (numLIZ != null && numLIZ.intValue() == value5 && c382960Et9 != null && (setLIZIZ = c382960Et9.LIZIZ()) != null) {
                                    if (user != null) {
                                        uid = user.getUid();
                                    }
                                    if (CollectionsKt___CollectionsKt.contains(setLIZIZ, uid) && user != null) {
                                        C192188100p.LIZIZ(user, 2, 1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void ll1(C112Y searchIMUserManager) {
        String str;
        Observable observableJust;
        Observable observableJust2;
        Intrinsics.checkNotNullParameter(searchIMUserManager, "searchIMUserManager");
        jl1("刷新");
        this.w = System.currentTimeMillis();
        this.x = false;
        this.y = false;
        this.z = false;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Object value = this.b.getValue();
        if (C19362310iI.LIZIZ.LJJII()) {
            str = "1,2,4,5,6";
        } else {
            str = "1,2,4";
        }
        value.getClass();
        this.e = C0G0B.LIZ(FriendListRepository.LJJI(str)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 535), 98), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(335), 98));
        this.q.LIZ();
        if ((!MateListUtils.LIZJ()) && !fl1()) {
            if (((ArrayList) this.g).size() > 0) {
                List<FriendList> listLIZ = C100S.LIZ(this.g);
                Iterator it = ((ArrayList) listLIZ).iterator();
                while (it.hasNext()) {
                    ((FriendList) it.next()).usedForRecent = true;
                }
                observableJust = Observable.just(listLIZ);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            } else {
                observableJust = Observable.create(new ObservableOnSubscribe() { // from class: X.024E
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<User>> it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this.LIZ.getClass();
                        File fileBl1 = RawFamiliarFriendsViewModel.bl1();
                        if (fileBl1 == null) {
                            it2.onNext(CollectionsKt__CollectionsKt.emptyList());
                            return;
                        }
                        String strLJ = FileUtils.LJ(fileBl1, "UTF-8");
                        if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                            try {
                                it2.onNext(GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), strLJ, new TypeToken<List<? extends User>>() { // from class: X.01nK
                                }.getType()));
                                return;
                            } catch (JsonParseException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.vie1.RawFamiliarFriendsViewModel$recent$2", "sub1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e);
                                it2.onNext(CollectionsKt__CollectionsKt.emptyList());
                                return;
                            } catch (UnsupportedOperationException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fri.vie1.RawFamiliarFriendsViewModel$recent$2", "sub1", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e2);
                                it2.onNext(CollectionsKt__CollectionsKt.emptyList());
                                return;
                            }
                        }
                        it2.onNext(CollectionsKt__CollectionsKt.emptyList());
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnEach(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 534), 98)).map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(239), 22));
                Intrinsics.checkNotNullExpressionValue(observableJust, "map(...)");
            }
        } else {
            observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        if (this.q.LJFF()) {
            el1();
            observableJust2 = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
        } else {
            observableJust2 = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendsV3$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Pair<List<FriendList>, C194774112b>> em) {
                Intrinsics.checkNotNullParameter(em, "em");
                Disposable disposable3 = this.LIZ.F;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.LIZ;
                Disposable disposableSubscribe = ((InterfaceC194792112t) rawFamiliarFriendsViewModel.E.getValue()).LIZIZ().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this.LIZ, (RawFamiliarFriendsViewModel) em, (ObservableEmitter<Pair<List<FriendList>, C194774112b>>) 77), 98), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(355), 98));
                this.LIZ.G.add(disposableSubscribe);
                rawFamiliarFriendsViewModel.F = disposableSubscribe;
                ((InterfaceC194792112t) this.LIZ.E.getValue()).LIZ();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.L = SystemClock.elapsedRealtime();
        Observable observableDoOnNext = observableCreate.doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS62S0100100_38(this, jElapsedRealtime, 6), 98));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        final ALambdaS1023S0100000_38 aLambdaS1023S0100000_38 = new ALambdaS1023S0100000_38(this, 6);
        Observable observableCombineLatest = Observable.combineLatest(observableJust2, observableJust, observableDoOnNext, new Function3(aLambdaS1023S0100000_38) { // from class: X.112q
            public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS1023S0100000_38, "function");
                this.LIZ = aLambdaS1023S0100000_38;
            }

            @Override // io.reactivex.functions.Function3
            public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                return this.LIZ.invoke(obj, obj2, obj3);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCombineLatest, "combineLatest(...)");
        this.d = C0G0B.LIZ(observableCombineLatest).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 536), 98), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 537), 98), new Action() { // from class: X.112z
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 538), 98));
    }

    public final void wl1(User user) {
        Integer numLIZ;
        Set<String> setLIZIZ;
        String uid;
        Set<String> setLIZIZ2;
        String uid2;
        Set<String> setLIZIZ3;
        Set<String> setLIZIZ4;
        String uid3;
        Set<String> setLIZIZ5;
        String uid4;
        Set<String> setLIZIZ6;
        Set<String> setLIZIZ7;
        String uid5;
        Set<String> setLIZIZ8;
        String uid6;
        Set<String> setLIZIZ9;
        Set<String> setLIZIZ10;
        String uid7;
        Set<String> setLIZIZ11;
        String uid8;
        Set<String> setLIZIZ12;
        Set<String> setLIZIZ13;
        String uid9;
        Set<String> setLIZIZ14;
        String uid10;
        Set<String> setLIZIZ15;
        List<C382960Et9> list = this.f10271t;
        if (list != null) {
            for (C382960Et9 c382960Et9 : list) {
                String uid11 = null;
                if (c382960Et9 != null) {
                    numLIZ = c382960Et9.LIZ();
                } else {
                    numLIZ = null;
                }
                int value = RelationType.USER_NOT_SHOW.getValue();
                String str = "";
                if (numLIZ != null && numLIZ.intValue() == value) {
                    if (c382960Et9 != null && (setLIZIZ14 = c382960Et9.LIZIZ()) != null) {
                        if (user != null) {
                            uid10 = user.getUid();
                        } else {
                            uid10 = null;
                        }
                        if (CollectionsKt___CollectionsKt.contains(setLIZIZ14, uid10)) {
                            if (user != null && user.userNotShow == 1 && c382960Et9 != null && (setLIZIZ15 = c382960Et9.LIZIZ()) != null) {
                                if (user != null) {
                                    uid11 = user.getUid();
                                }
                                TypeIntrinsics.asMutableCollection(setLIZIZ15).remove(uid11);
                            }
                        }
                    }
                    if (user != null && user.userNotShow == 2 && c382960Et9 != null && (setLIZIZ13 = c382960Et9.LIZIZ()) != null) {
                        if (user != null && (uid9 = user.getUid()) != null) {
                            str = uid9;
                        }
                        setLIZIZ13.add(str);
                    }
                } else {
                    int value2 = RelationType.USER_NOT_SEE.getValue();
                    if (numLIZ != null && numLIZ.intValue() == value2) {
                        if (c382960Et9 != null && (setLIZIZ11 = c382960Et9.LIZIZ()) != null) {
                            if (user != null) {
                                uid8 = user.getUid();
                            } else {
                                uid8 = null;
                            }
                            if (CollectionsKt___CollectionsKt.contains(setLIZIZ11, uid8)) {
                                if (user != null && user.userNotSee == 0 && c382960Et9 != null && (setLIZIZ12 = c382960Et9.LIZIZ()) != null) {
                                    if (user != null) {
                                        uid11 = user.getUid();
                                    }
                                    TypeIntrinsics.asMutableCollection(setLIZIZ12).remove(uid11);
                                }
                            }
                        }
                        if (user != null && user.userNotSee == 1 && c382960Et9 != null && (setLIZIZ10 = c382960Et9.LIZIZ()) != null) {
                            if (user != null && (uid7 = user.getUid()) != null) {
                                str = uid7;
                            }
                            setLIZIZ10.add(str);
                        }
                    } else {
                        int value3 = RelationType.NON_FRIEND_LIST.getValue();
                        if (numLIZ != null && numLIZ.intValue() == value3) {
                            if (c382960Et9 != null && (setLIZIZ8 = c382960Et9.LIZIZ()) != null) {
                                if (user != null) {
                                    uid6 = user.getUid();
                                } else {
                                    uid6 = null;
                                }
                                if (CollectionsKt___CollectionsKt.contains(setLIZIZ8, uid6)) {
                                    if (user != null && user.newFriendType == 1 && c382960Et9 != null && (setLIZIZ9 = c382960Et9.LIZIZ()) != null) {
                                        if (user != null) {
                                            uid11 = user.getUid();
                                        }
                                        TypeIntrinsics.asMutableCollection(setLIZIZ9).remove(uid11);
                                    }
                                }
                            }
                            if (user != null && user.newFriendType == 2 && c382960Et9 != null && (setLIZIZ7 = c382960Et9.LIZIZ()) != null) {
                                if (user != null && (uid5 = user.getUid()) != null) {
                                    str = uid5;
                                }
                                setLIZIZ7.add(str);
                            }
                        } else {
                            int value4 = RelationType.NOT_SHOW_DAILY.getValue();
                            if (numLIZ != null && numLIZ.intValue() == value4) {
                                if (c382960Et9 != null && (setLIZIZ5 = c382960Et9.LIZIZ()) != null) {
                                    if (user != null) {
                                        uid4 = user.getUid();
                                    } else {
                                        uid4 = null;
                                    }
                                    if (CollectionsKt___CollectionsKt.contains(setLIZIZ5, uid4)) {
                                        if (user != null && C192188100p.LIZ(1, user) == 0 && c382960Et9 != null && (setLIZIZ6 = c382960Et9.LIZIZ()) != null) {
                                            if (user != null) {
                                                uid11 = user.getUid();
                                            }
                                            TypeIntrinsics.asMutableCollection(setLIZIZ6).remove(uid11);
                                        }
                                    }
                                }
                                if (user != null && C192188100p.LIZ(1, user) == 1 && c382960Et9 != null && (setLIZIZ4 = c382960Et9.LIZIZ()) != null) {
                                    if (user != null && (uid3 = user.getUid()) != null) {
                                        str = uid3;
                                    }
                                    setLIZIZ4.add(str);
                                }
                            } else {
                                int value5 = RelationType.NOT_SEE_DAILY.getValue();
                                if (numLIZ != null && numLIZ.intValue() == value5) {
                                    if (c382960Et9 != null && (setLIZIZ2 = c382960Et9.LIZIZ()) != null) {
                                        if (user != null) {
                                            uid2 = user.getUid();
                                        } else {
                                            uid2 = null;
                                        }
                                        if (CollectionsKt___CollectionsKt.contains(setLIZIZ2, uid2)) {
                                            if (user != null && C192188100p.LIZ(2, user) == 0 && c382960Et9 != null && (setLIZIZ3 = c382960Et9.LIZIZ()) != null) {
                                                if (user != null) {
                                                    uid11 = user.getUid();
                                                }
                                                TypeIntrinsics.asMutableCollection(setLIZIZ3).remove(uid11);
                                            }
                                        }
                                    }
                                    if (user != null && C192188100p.LIZ(2, user) == 1 && c382960Et9 != null && (setLIZIZ = c382960Et9.LIZIZ()) != null) {
                                        if (user != null && (uid = user.getUid()) != null) {
                                            str = uid;
                                        }
                                        setLIZIZ.add(str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC398340Fcr
    public final void wt0(LifecycleOwner lifecycleOwner, Function1<? super FriendSearchHint, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.f10270m.observe(lifecycleOwner, new C383260Etd(new ALambdaS922S0100000_38(subscriber, (Function1<? super FriendSearchHint, Unit>) 531)));
    }

    public final void nl1(RawFriendListPayload listPayload, RawFriendListViewModel fvm) {
        User user;
        User user2;
        String uid;
        Intrinsics.checkNotNullParameter(listPayload, "listPayload");
        Intrinsics.checkNotNullParameter(fvm, "fvm");
        User followerStatusChangedUser = listPayload.getFollowerStatusChangedUser();
        if (followerStatusChangedUser != null && followerStatusChangedUser.getUid() != null) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) Yk1().LIZ);
            Iterable iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(mutableList);
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableWithIndex) {
                IndexedValue indexedValue = (IndexedValue) obj;
                if (indexedValue.getValue() instanceof FriendList) {
                    Object value = indexedValue.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
                    User user3 = ((FriendList) value).getUser();
                    String uid2 = null;
                    if (user3 != null) {
                        uid = user3.getUid();
                    } else {
                        uid = null;
                    }
                    User followerStatusChangedUser2 = listPayload.getFollowerStatusChangedUser();
                    if (followerStatusChangedUser2 != null) {
                        uid2 = followerStatusChangedUser2.getUid();
                    }
                    if (TextUtils.equals(uid, uid2)) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IndexedValue indexedValue2 = (IndexedValue) it.next();
                int index = indexedValue2.getIndex();
                Object value2 = indexedValue2.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
                FriendList friendList = (FriendList) value2;
                User followerStatusChangedUser3 = listPayload.getFollowerStatusChangedUser();
                if (followerStatusChangedUser3 != null && followerStatusChangedUser3.getFollowerStatus() == 0 && (user = friendList.getUser()) != null && user.getFollowStatus() == 2 && (user2 = friendList.getUser()) != null) {
                    user2.setFollowStatus(1);
                }
                mutableList.set(index, friendList);
            }
            Zk1(new ALambdaS922S0100000_38(mutableList, (List<? extends SearchUser>) 540));
            fvm.Zk1(new User());
            sl1(new ALambdaS137S0101000_38(this, 0, 10));
        }
    }

    public final void pl1(RawFriendListPayload listPayload, RawFriendListViewModel fvm) {
        String uid;
        Intrinsics.checkNotNullParameter(listPayload, "listPayload");
        Intrinsics.checkNotNullParameter(fvm, "fvm");
        User remarkNameUser = listPayload.getRemarkNameUser();
        if (remarkNameUser != null && remarkNameUser.getUid() != null) {
            this.x = true;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) Yk1().LIZ);
            Iterable iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(mutableList);
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableWithIndex) {
                IndexedValue indexedValue = (IndexedValue) obj;
                if (indexedValue.getValue() instanceof FriendList) {
                    Object value = indexedValue.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
                    User user = ((FriendList) value).getUser();
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid, listPayload.getRemarkNameUser().getUid())) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IndexedValue indexedValue2 = (IndexedValue) it.next();
                int index = indexedValue2.getIndex();
                Object value2 = indexedValue2.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
                FriendList friendList = (FriendList) value2;
                User user2 = friendList.getUser();
                if (user2 != null) {
                    user2.setRemarkName(listPayload.getRemarkNameUser().getRemarkName());
                }
                mutableList.set(index, friendList);
            }
            Zk1(new ALambdaS922S0100000_38(mutableList, (List<? extends SearchUser>) 541));
            fvm.cl1(new User());
            sl1(new ALambdaS137S0101000_38(this, 0, 10));
        }
    }

    public final void ml1(RawFriendListPayload listPayload, RawFriendListViewModel fvm) {
        boolean z;
        String uid;
        String uid2;
        String uid3;
        Intrinsics.checkNotNullParameter(listPayload, "listPayload");
        Intrinsics.checkNotNullParameter(fvm, "fvm");
        User followStatusChangedUser = listPayload.getFollowStatusChangedUser();
        if (followStatusChangedUser != null && followStatusChangedUser.getUid() != null) {
            User followStatusChangedUser2 = listPayload.getFollowStatusChangedUser();
            if (followStatusChangedUser2 != null && followStatusChangedUser2.getFollowStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) Yk1().LIZ);
                Iterable iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(mutableList);
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableWithIndex) {
                    IndexedValue indexedValue = (IndexedValue) obj;
                    if (indexedValue.getValue() instanceof FriendList) {
                        Object value = indexedValue.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
                        User user = ((FriendList) value).getUser();
                        if (user != null) {
                            uid2 = user.getUid();
                        } else {
                            uid2 = null;
                        }
                        User followStatusChangedUser3 = listPayload.getFollowStatusChangedUser();
                        if (followStatusChangedUser3 != null) {
                            uid3 = followStatusChangedUser3.getUid();
                        } else {
                            uid3 = null;
                        }
                        if (TextUtils.equals(uid2, uid3)) {
                            arrayList.add(obj);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IndexedValue indexedValue2 = (IndexedValue) it.next();
                    int index = indexedValue2.getIndex();
                    Object value2 = indexedValue2.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
                    FriendList friendList = (FriendList) value2;
                    User user2 = friendList.getUser();
                    if (user2 != null) {
                        user2.setFollowStatus(listPayload.getFollowStatusChangedUser().getFollowStatus());
                    }
                    mutableList.set(index, friendList);
                }
                Zk1(new ALambdaS922S0100000_38(mutableList, (List<? extends SearchUser>) 539));
                sl1(new ALambdaS137S0101000_38(this, 0, 10));
            }
            Iterator it2 = ((ArrayList) this.g).iterator();
            while (it2.hasNext()) {
                User user3 = (User) it2.next();
                String uid4 = user3.getUid();
                User followStatusChangedUser4 = listPayload.getFollowStatusChangedUser();
                if (followStatusChangedUser4 != null) {
                    uid = followStatusChangedUser4.getUid();
                } else {
                    uid = null;
                }
                if (TextUtils.equals(uid4, uid)) {
                    user3.setFollowStatus(listPayload.getFollowStatusChangedUser().getFollowStatus());
                }
            }
            fvm.Yk1(new User());
            vl1(this.g);
        }
    }

    public final void ql1(RawFriendListPayload rawFriendListPayload, RawFriendListViewModel fvm) {
        String removeFriendUid;
        List<Object> list;
        int iIntValue;
        String strValueOf;
        FriendSearchHint friendSearchHint;
        String strLIZIZ;
        Integer intOrNull;
        String uid;
        Intrinsics.checkNotNullParameter(fvm, "fvm");
        if (rawFriendListPayload == null || (removeFriendUid = rawFriendListPayload.getRemoveFriendUid()) == null) {
            removeFriendUid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshRemoveFriendUid: ");
        sb.append(removeFriendUid);
        jl1(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(removeFriendUid) && (list = Yk1().LIZ) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(Yk1().LIZ.size());
            int size = Yk1().LIZ.size();
            boolean z = false;
            int size2 = -1;
            for (Object obj : Yk1().LIZ) {
                if (obj instanceof FriendList) {
                    FriendList friendList = (FriendList) obj;
                    if (!friendList.usedForRecent) {
                        User user = friendList.getUser();
                        if (user != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        if (Intrinsics.areEqual(uid, removeFriendUid)) {
                            z = true;
                        }
                    }
                    arrayList.add(obj);
                } else if (obj instanceof C19425310sS) {
                    if ((!arrayList.isEmpty()) && (arrayList.get(arrayList.size() - 1) instanceof C19425510sU)) {
                        arrayList.set(arrayList.size() - 1, obj);
                    } else {
                        arrayList.add(obj);
                    }
                    size2 = arrayList.size() - 1;
                } else {
                    arrayList.add(obj);
                }
            }
            if (!z) {
                return;
            }
            if ((!arrayList.isEmpty()) && (arrayList.get(arrayList.size() - 1) instanceof C19425310sS)) {
                arrayList.remove(arrayList.size() - 1);
                size2 = -1;
            }
            if ((!arrayList.isEmpty()) && (arrayList.get(arrayList.size() - 1) instanceof C19425610sV)) {
                arrayList.remove(arrayList.size() - 1);
            }
            if ((!arrayList.isEmpty()) && (arrayList.get(arrayList.size() - 1) instanceof C19425510sU)) {
                arrayList.remove(arrayList.size() - 1);
            }
            if ((!arrayList.isEmpty()) && (arrayList.get(arrayList.size() - 1) instanceof C19425710sW)) {
                jl1("delete mate guide");
                arrayList.remove(arrayList.size() - 1);
            }
            C112U value = this.f10270m.getValue();
            if (value != null && (friendSearchHint = value.LIZ) != null && (strLIZIZ = friendSearchHint.LIZIZ()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZIZ)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, iIntValue - 1);
            if (size2 != -1) {
                Object obj2 = arrayList.get(size2);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendTitle");
                C19425310sS c19425310sS = (C19425310sS) obj2;
                if (fl1()) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(iCoerceAtLeast);
                }
                c19425310sS.getClass();
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c19425310sS.LIZ = strValueOf;
            }
            Zk1(new ALambdaS922S0100000_38(arrayList, (ArrayList<Object>) 542));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshRemoveFriendUid: ");
            sb2.append(removeFriendUid);
            sb2.append(", ListStateSize: ");
            sb2.append(size);
            sb2.append(" -> ");
            sb2.append(arrayList.size());
            jl1(StringBuilderCache.release(sb2));
            fvm.dl1("");
            sl1(new ALambdaS51S0001000_38(iCoerceAtLeast, 5));
            sl1(new ALambdaS137S0101000_38(this, 1, 10));
        }
    }

    public final void gl1(ObservableEmitter<Pair<List<FriendList>, C194774112b>> emitter, C112Y searchIMUserManager, List<? extends User> list, Pair<? extends List<? extends FriendList>, C194774112b> pair, int i) {
        Integer numValueOf;
        Single singleCreate;
        Observable observableFromCallable;
        C194774112b second;
        List<String> list2;
        C194774112b second2;
        List<String> list3;
        List<? extends FriendList> first;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Intrinsics.checkNotNullParameter(searchIMUserManager, "searchIMUserManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            loadFriendFromCache:\n                usersFromNet=");
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("\n                friendsResponse: first.size=");
        if (pair != null && (first = pair.getFirst()) != null) {
            numValueOf2 = Integer.valueOf(first.size());
        }
        sb.append(numValueOf2);
        sb.append("\n        ");
        jl1(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        if (pair == null || (second2 = pair.getSecond()) == null || (list3 = second2.LJ) == null || (singleCreate = Single.just(list3)) == null) {
            singleCreate = Single.create(C1360870lPO.LIZ);
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        }
        Observable observable = singleCreate.toObservable();
        if (pair == null || (second = pair.getSecond()) == null || (list2 = second.LJFF) == null || (observableFromCallable = Observable.just(list2)) == null) {
            observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.0Es4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return CloseFriendsDataService.INSTANCE.LJIIIIZZ();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        }
        final AFLambdaS416S0000000_3 aFLambdaS416S0000000_3 = AFLambdaS416S0000000_3.get$arr$(17);
        Observable.zip(observable, observableFromCallable, new BiFunction(aFLambdaS416S0000000_3) { // from class: X.112p
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS416S0000000_3, "function");
                this.LIZ = aFLambdaS416S0000000_3;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS5S0501000_38(this, (RawFamiliarFriendsViewModel) searchIMUserManager, (C112Y) list, (List<? extends User>) pair, (Pair<? extends List<? extends FriendList>, C194774112b>) i, (int) emitter, (ObservableEmitter<Pair<List<FriendList>, C194774112b>>) 0), 98), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(334), 98));
    }
}
