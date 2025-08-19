package com.ss.android.ugc.aweme.face2face.v2;

import X.C08CP;
import X.C0W6H;
import X.C1376890lpE;
import X.C1381440lwZ;
import X.C2334108yW;
import X.C407010Fqq;
import X.C556160Lkp;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceResponse;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareMessageStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes24.dex */
public final class F2FUserViewModel extends ViewModel {
    public C1381440lwZ a;
    public Disposable b;
    public final MutableSharedFlow<List<Face2FaceUser>> c;
    public final SharedFlow<List<Face2FaceUser>> d;
    public List<? extends Face2FaceUser> e;
    public final User f;
    public final MutableStateFlow<User> g;
    public final StateFlow<User> h;
    public Aweme i;
    public AwemeSource j;
    public final MutableStateFlow<PageState> k;
    public final StateFlow<PageState> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9726m;
    public final MutableSharedFlow<VideoShareState> n;
    public final SharedFlow<VideoShareState> o;
    public final MutableStateFlow<C407010Fqq> p;
    public final Map<String, VideoShareState> q;
    public final Map<String, String> r;
    public final HashSet<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<String> f9727t;
    public final LinkedHashMap<String, VideoReceivingState> u;
    public final Map<String, InstantShareMessageStruct> v;
    public final HashSet<String> w;
    public final MutableSharedFlow<Map<String, VideoReceivingState>> x;
    public long y;
    public final Map<String, Long> z;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        gl1();
        this.a = null;
    }

    public final User cl1() {
        User value = this.g.getValue();
        if (!(!Intrinsics.areEqual(value, this.f))) {
            value = null;
        }
        return value;
    }

    public final void bl1() {
        for (Map.Entry<String, VideoReceivingState> entry : this.u.entrySet()) {
            if (entry.getValue() == VideoReceivingState.PENDING) {
                this.u.put(entry.getKey(), VideoReceivingState.SHOWING);
                al1(this.x, this.u);
                return;
            }
        }
    }

    public final void jl1() {
        al1(this.k, PageState.LOADING);
        gl1();
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        this.b = Observable.timer(C0W6H.LIZIZ().LJIIIIZZ(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 319), 53));
    }

    public final void Zk1() {
        String uid;
        String uid2;
        VideoShareState videoShareState = VideoShareState.IDLE;
        User userCl1 = cl1();
        if (userCl1 != null) {
            uid = userCl1.getUid();
        } else {
            uid = null;
        }
        ll1(videoShareState, uid);
        User userCl12 = cl1();
        if (userCl12 != null && (uid2 = userCl12.getUid()) != null && uid2.length() > 0) {
            this.f9727t.add(uid2);
            this.s.remove(uid2);
            String str = (String) ((LinkedHashMap) this.r).get(uid2);
            if (str == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain().getImmediate(), null, new F2FUserViewModel$cancelShareVideo$1$1(str, this, uid2, null), 2, null);
        }
    }

    public final void gl1() {
        RelationLog.i("F2FUserViewModel", "resetMemoryCache");
        ((LinkedHashMap) this.q).clear();
        ((LinkedHashMap) this.r).clear();
        this.s.clear();
        this.f9727t.clear();
        ((LinkedHashMap) this.v).clear();
        this.w.clear();
        Set<String> setKeySet = this.u.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            this.u.put(it.next(), VideoReceivingState.CANCELLED);
        }
        al1(this.x, this.u);
    }

    public final void il1() {
        String aid;
        User userCl1;
        String uid;
        Aweme aweme = this.i;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0 && 1 != 0 && (userCl1 = cl1()) != null && (uid = userCl1.getUid()) != null && uid.length() > 0) {
            ll1(VideoShareState.SENDING, uid);
            this.s.add(uid);
            this.f9727t.remove(uid);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new F2FUserViewModel$shareVideo$1(aid, uid, this, null), 3, null);
        }
    }

    public F2FUserViewModel() {
        MutableSharedFlow<List<Face2FaceUser>> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.c = mutableSharedFlowMutableSharedFlow$default;
        this.d = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.e = new ArrayList();
        User user = new User();
        user.setUid("EmptyUser");
        this.f = user;
        MutableStateFlow<User> MutableStateFlow = StateFlowKt.MutableStateFlow(user);
        this.g = MutableStateFlow;
        this.h = FlowKt.asStateFlow(MutableStateFlow);
        this.j = AwemeSource.VIDEO_PLAY;
        MutableStateFlow<PageState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(PageState.LOADING);
        this.k = MutableStateFlow2;
        this.l = FlowKt.asStateFlow(MutableStateFlow2);
        this.f9726m = new MutableLiveData<>(Boolean.FALSE);
        MutableSharedFlow<VideoShareState> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.n = mutableSharedFlowMutableSharedFlow$default2;
        this.o = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
        this.p = StateFlowKt.MutableStateFlow(null);
        this.q = new LinkedHashMap();
        this.r = new LinkedHashMap();
        this.s = new HashSet<>();
        this.f9727t = new HashSet<>();
        this.u = new LinkedHashMap<>();
        this.v = new LinkedHashMap();
        this.w = new HashSet<>();
        this.x = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.z = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d5  */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.ss.android.ugc.aweme.service.MainActivityTabService] */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Activity] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dl1() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.i
            if (r0 == 0) goto L5
            return
        L5:
            kotlinx.coroutines.flow.MutableSharedFlow<com.ss.android.ugc.aweme.face2face.v2.VideoShareState> r1 = r8.n
            com.ss.android.ugc.aweme.face2face.v2.VideoShareState r0 = com.ss.android.ugc.aweme.face2face.v2.VideoShareState.LOADING
            r8.al1(r1, r0)
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.face2face.Face2FacePermissionActivity
            if (r0 == 0) goto L18
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r1)
        L18:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            r4 = 0
            if (r0 == 0) goto Lbe
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lbe
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            r2 = 1
            if (r3 == 0) goto Lbe
            X.0M0g r0 = X.AbstractC21647719h2.w
            r0.getClass()
            X.19h2 r3 = X.C565630M0g.LIZ(r3)
            java.lang.String r0 = "page_feed"
            boolean r0 = r3.isCurrentPager(r0)
            if (r0 != r2) goto Lbe
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.currentShowTab()
        L42:
            java.lang.String r3 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L75
            boolean r0 = r0.onFeedPage()
            if (r0 != r2) goto L75
        L58:
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0tcu r0 = r0.getMainFragmentAbility()
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getCurrentAweme()
        L64:
            boolean r0 = X.C1389490m9Y.LIZ(r1)
            if (r0 == 0) goto Ld7
            if (r1 == 0) goto Ld7
            com.ss.android.ugc.aweme.face2face.v2.AwemeSource r0 = com.ss.android.ugc.aweme.face2face.v2.AwemeSource.VIDEO_PLAY
            r8.j = r0
            r0 = 2
            kl1(r8, r1, r4, r0)
            return
        L75:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L94
            java.lang.String r0 = r0.currentShowTab()
        L7f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L96
            boolean r0 = r0.mM()
            if (r0 != r2) goto L96
            goto L58
        L94:
            r0 = r4
            goto L7f
        L96:
            com.ss.android.ugc.aweme.service.MainActivityTabService r0 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            boolean r0 = r0.b0(r1)
            if (r0 != 0) goto L58
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto Laf
            boolean r0 = r0.z70()
            if (r0 != r2) goto Laf
            goto L58
        Laf:
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r0.baseService()
            boolean r0 = r0.LLIIL(r1)
            if (r0 == 0) goto Ld5
            goto L58
        Lbc:
            r0 = r4
            goto L42
        Lbe:
            boolean r0 = r1 instanceof X.AnonymousClass1463
            if (r0 == 0) goto Ld5
            X.1463 r1 = (X.AnonymousClass1463) r1
            X.07iN r1 = r1.LLIFFJFJJ()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r1
            if (r1 == 0) goto Ld5
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getCurrentAweme()
            goto L64
        Ld5:
            r1 = r4
            goto L64
        Ld7:
            com.ss.android.ugc.aweme.face2face.v2.AwemeSource r0 = com.ss.android.ugc.aweme.face2face.v2.AwemeSource.LAST_LIKE
            r8.j = r0
            kotlinx.coroutines.CoroutineScope r2 = androidx.lifecycle.ViewModelKt.getViewModelScope(r8)
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r3 = r0.getImmediate()
            com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$loadLastFavoriteAweme$1 r5 = new com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$loadLastFavoriteAweme$1
            r5.<init>(r8, r4)
            r6 = 2
            r7 = r4
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel.dl1():void");
    }

    public final void fl1(String shareId) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        el1(shareId, true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new F2FUserViewModel$rejectShareVideo$1(shareId, null), 3, null);
    }

    public final void hl1(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        jl1();
        if (this.a == null) {
            C1381440lwZ c1381440lwZ = new C1381440lwZ(owner);
            this.a = c1381440lwZ;
            MutableLiveData<Face2FaceResponse> mutableLiveData = c1381440lwZ.g;
            if (mutableLiveData != null) {
                mutableLiveData.observe(owner, new C2334108yW(new Function1<Face2FaceResponse, Unit>() { // from class: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$searchUser$1
                    {
                        super(1);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:308:0x06a4, code lost:
                    
                        r1 = (com.ss.android.ugc.aweme.face2face.net.Face2FaceUser) kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull((java.util.List) r3);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:309:0x06aa, code lost:
                    
                        if (r1 == null) goto L312;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:310:0x06ac, code lost:
                    
                        r2 = r1.user;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:311:0x06ae, code lost:
                    
                        if (r2 != null) goto L304;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:312:0x06b0, code lost:
                    
                        r2 = r0.f;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.face2face.net.Face2FaceResponse r29) {
                        /*
                            Method dump skipped, instructions count: 1733
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$searchUser$1.invoke(java.lang.Object):java.lang.Object");
                    }
                }));
            }
            C1381440lwZ c1381440lwZ2 = this.a;
            if (c1381440lwZ2 != null) {
                c1381440lwZ2.a.getLifecycle().addObserver(c1381440lwZ2);
                c1381440lwZ2.k = new C1376890lpE(c1381440lwZ2.a);
                C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS913S0100000_29(c1381440lwZ2, 313)), new AObjectS166S0100000_29(c1381440lwZ2, 123));
            }
        }
    }

    public final <T> void al1(MutableSharedFlow<T> mutableSharedFlow, T t2) {
        if (mutableSharedFlow.tryEmit(t2)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new F2FUserViewModel$doEmit$1(mutableSharedFlow, t2, null), 3, null);
    }

    public final void el1(String shareId, boolean z) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.u.put(shareId, VideoReceivingState.FINE);
        al1(this.x, this.u);
        if (z) {
            bl1();
        }
    }

    public final void Yk1(String shareId, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.u.put(shareId, VideoReceivingState.RECEIVING);
        al1(this.x, this.u);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain().getImmediate(), null, new F2FUserViewModel$acceptShareVideo$1(shareId, onError, this, null), 2, null);
    }

    public final void ll1(VideoShareState videoShareState, String str) {
        String uid = null;
        if (videoShareState.separateByUser()) {
            if (str != null) {
                if (str.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateUserVideoShareState, uid = ");
                    sb.append(str);
                    sb.append(", state = ");
                    sb.append(videoShareState);
                    RelationLog.i("F2FUserViewModel", StringBuilderCache.release(sb));
                    this.q.put(str, videoShareState);
                }
            } else {
                return;
            }
        } else if (str == null) {
            return;
        }
        User userCl1 = cl1();
        if (userCl1 != null) {
            uid = userCl1.getUid();
        }
        if (Intrinsics.areEqual(str, uid)) {
            al1(this.n, videoShareState);
        }
    }

    public static void kl1(F2FUserViewModel f2FUserViewModel, Aweme aweme, User user, int i) {
        if ((i & 1) != 0) {
            aweme = f2FUserViewModel.i;
        }
        if ((i & 2) != 0) {
            user = f2FUserViewModel.cl1();
        }
        f2FUserViewModel.i = aweme;
        if (user != null) {
            f2FUserViewModel.al1(f2FUserViewModel.g, user);
        }
        if (aweme != null) {
            if (user != null && !Intrinsics.areEqual(user, f2FUserViewModel.f)) {
                Object obj = ((LinkedHashMap) f2FUserViewModel.q).get(user.getUid());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCurrentAwemeAndUserState, uid = ");
                sb.append(user.getUid());
                sb.append(", videoShareStateInMap = ");
                sb.append(obj);
                RelationLog.i("F2FUserViewModel", StringBuilderCache.release(sb));
                if (obj != null) {
                    f2FUserViewModel.al1(f2FUserViewModel.n, obj);
                    return;
                } else {
                    f2FUserViewModel.ll1(VideoShareState.IDLE, user.getUid());
                    return;
                }
            }
            f2FUserViewModel.al1(f2FUserViewModel.n, VideoShareState.SUCCEEDED);
        }
    }
}
