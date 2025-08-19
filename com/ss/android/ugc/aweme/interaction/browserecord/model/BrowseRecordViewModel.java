package com.ss.android.ugc.aweme.interaction.browserecord.model;

import X.C114B;
import X.C1401890mTY;
import X.InterfaceC1402090mTs;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AOSubscribeS762S0100000_9;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.CachedVisitorStruct;
import com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS152S1100000_27;
import kotlin.jvm.internal.ALambdaS17S1210000_38;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes33.dex */
public final class BrowseRecordViewModel extends ViewModel implements InterfaceC1402090mTs {
    public static final /* synthetic */ int p = 0;
    public int a;
    public boolean b;
    public boolean c;
    public long e;
    public String g;
    public final MutableLiveData<C1401890mTY> d = new MutableLiveData<>();
    public final ConcurrentHashMap<String, Long> f = new ConcurrentHashMap<>();
    public final Map<String, String> h = new LinkedHashMap();
    public final MutableLiveData<Long> i = new MutableLiveData<>();
    public final HashSet<String> j = new HashSet<>();
    public final ConcurrentHashMap<String, BrowseListResponse> k = new ConcurrentHashMap<>();
    public final List<C114B> l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f10934m = new CompositeDisposable();
    public String n = "";
    public volatile int o = -1;

    @Override // X.InterfaceC1402090mTs
    public final void FZ() {
        this.o = 2;
    }

    @Override // X.InterfaceC1402090mTs
    public final void Gx0() {
        this.o = -1;
    }

    @Override // X.InterfaceC1402090mTs
    public final void J91() {
        this.o = 4;
    }

    @Override // X.InterfaceC1402090mTs
    public final void KW0() {
        this.o = 1;
    }

    @Override // X.InterfaceC1402090mTs
    public final void MN0() {
        this.c = true;
    }

    @Override // X.InterfaceC1402090mTs
    public final void ZA() {
        this.o = 3;
    }

    @Override // X.InterfaceC1402090mTs
    public final void ZQ0() {
        this.o = 0;
    }

    @Override // X.InterfaceC1402090mTs
    public final MutableLiveData oo0() {
        return this.d;
    }

    @Override // X.InterfaceC1402090mTs
    public final boolean isEnabled() {
        if (this.o == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1402090mTs
    public final boolean jr() {
        if (this.o == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1402090mTs
    public final boolean ig0() {
        if (!isEnabled() && !isLoading()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1402090mTs
    public final boolean isLoading() {
        if (this.o == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1402090mTs
    public final boolean s2() {
        if (this.o == 2) {
            return true;
        }
        return false;
    }

    public BrowseRecordViewModel() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) validTopActivity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.114E
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.f10934m.dispose();
                }
            });
        }
    }

    @Override // X.InterfaceC1402090mTs
    public final void BY0(String str) {
        this.g = str;
    }

    @Override // X.InterfaceC1402090mTs
    public final void Jv(int i) {
        this.a = i;
    }

    @Override // X.InterfaceC1402090mTs
    public final void NS0(boolean z) {
        this.b = z;
    }

    @Override // X.InterfaceC1402090mTs
    public final void jp0(String uids) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        this.n = uids;
    }

    @Override // X.InterfaceC1402090mTs
    public final String V20(String str) {
        return (String) TypeIntrinsics.asMutableMap(this.h).remove(str);
    }

    @Override // X.InterfaceC1402090mTs
    public final BrowseListResponse tW0(String str) {
        return this.k.get(str);
    }

    @Override // X.InterfaceC1402090mTs
    public final void Ez0(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.k.remove(aid);
        this.j.remove(aid);
        this.f.remove(aid);
    }

    @Override // X.InterfaceC1402090mTs
    public final Long q91(String str) {
        Long l = this.f.get(str);
        if (l == null) {
            BrowseListResponse browseListResponse = this.k.get(str);
            if (browseListResponse != null) {
                return Long.valueOf(browseListResponse.getPlayUvCount());
            }
            return null;
        }
        return l;
    }

    public final void cl1(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hit_type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("browse_record_disk_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel", "com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel", "mobOnHitDiskCache", "(I)V", "0");
        ALog.i("browse_record_disk_cache", "hit use browse record cache, hit_type = " + i);
    }

    @Override // X.InterfaceC1402090mTs
    public final boolean jh0(String str) {
        if (!isEnabled()) {
            if (this.o == 4) {
                ConcurrentHashMap<String, BrowseListResponse> concurrentHashMap = this.k;
                if (str == null) {
                    str = "";
                }
                BrowseListResponse browseListResponse = concurrentHashMap.get(str);
                if (browseListResponse == null || browseListResponse.getPlayCount() <= 0) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC1402090mTs
    public final void zb1(long j, String str) {
        this.e = j;
        if (str != null) {
            this.f.put(str, Long.valueOf(j));
        }
    }

    public final long Zk1(long j, String str) {
        long size;
        int i;
        List<BrowseItem> visitorList;
        BrowseListResponse browseListResponse = this.k.get(str);
        if (browseListResponse != null && (visitorList = browseListResponse.getVisitorList()) != null) {
            size = visitorList.size();
        } else {
            size = 0;
        }
        if (j < size && ((i = this.a) == 2 || i == 4)) {
            return size;
        }
        return j;
    }

    public final void bl1(Throwable th, boolean z) {
        if (z) {
            Iterator<C114B> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().onLoadMoreFailed(th);
            }
        } else {
            Iterator<C114B> it2 = this.l.iterator();
            while (it2.hasNext()) {
                it2.next().onRefreshFailed(th);
            }
        }
    }

    @Override // X.InterfaceC1402090mTs
    public final void Qs0(String str, CreatorDiagnoseSturct creatorDiagnose) {
        Intrinsics.checkNotNullParameter(creatorDiagnose, "creatorDiagnose");
        if (str == null) {
            return;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS762S0100000_9(new UpdateInfo(str, creatorDiagnose.getDiagnoseType(), creatorDiagnose.getDisableExtra()), 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        this.f10934m.add(RxExtKt.LIZ(observableCreate).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(271), 100), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(420), 100)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0180  */
    /* JADX WARN: Type inference failed for: r2v61, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(java.lang.String r37, com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse r38, boolean r39, java.lang.Integer r40) {
        /*
            Method dump skipped, instructions count: 1073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel.al1(java.lang.String, com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse, boolean, java.lang.Integer):void");
    }

    @Override // X.InterfaceC1402090mTs
    public final void DS(String aid, long j, Integer num, Integer num2, Boolean bool, Long l, Boolean bool2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        BrowseListResponse browseListResponse = this.k.get(aid);
        if (browseListResponse != null) {
            Iterator it = ((ArrayList) this.l).iterator();
            while (it.hasNext()) {
                C114B c114b = (C114B) it.next();
                List<BrowseItem> visitorList = browseListResponse.getVisitorList();
                if (visitorList == null) {
                    visitorList = CollectionsKt__CollectionsKt.emptyList();
                }
                c114b.onRefreshResult(aid, visitorList, browseListResponse.getExpireTime(), browseListResponse.getHasMore(), true, j, browseListResponse.getPlayUvCount(), browseListResponse.getColdStartPlayCount(), num2);
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                HashSet<String> hashSet = this.j;
                if (hashSet != null) {
                    hashSet.clear();
                }
            } else {
                return;
            }
        }
        if (!isLoading()) {
            Iterator it2 = ((ArrayList) this.l).iterator();
            while (it2.hasNext()) {
                ((C114B) it2.next()).onLoading();
            }
            Yk1(this, aid, 0L, 0L, j, num, num2, l, bool2, 12);
        }
    }

    public static void Yk1(final BrowseRecordViewModel browseRecordViewModel, final String str, long j, long j2, final long j3, final Integer num, final Integer num2, Long l, Boolean bool, int i) {
        final boolean z;
        final Boolean bool2 = bool;
        final Long l2 = l;
        final long j4 = j2;
        final long j5 = j;
        final int i2 = 20;
        if ((i & 4) != 0) {
            j5 = 0;
        }
        if ((i & 8) != 0) {
            j4 = 0;
        }
        if ((i & 128) != 0) {
            l2 = 0L;
        }
        if ((i & 256) != 0) {
            bool2 = null;
        }
        browseRecordViewModel.getClass();
        if (j5 <= 0 && j4 <= 0) {
            z = false;
        } else {
            z = true;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        browseRecordViewModel.f10934m.add(Observable.create(new ObservableOnSubscribe() { // from class: X.0jfx
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Not initialized variable reg: 7, insn: 0x00c0: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:17170624), block:B:44:0x00c0 */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<java.util.List<com.ss.android.ugc.aweme.interaction.api.browserecord.model.CachedVisitorStruct>> r11) throws java.lang.Throwable {
                /*
                    r10 = this;
                    java.lang.String r0 = "emitter"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    boolean r0 = r3
                    if (r0 == 0) goto L14
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                    r11.onNext(r0)
                L10:
                    r11.onComplete()
                    return
                L14:
                    kotlin.jvm.internal.Ref$ObjectRef<com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse> r5 = r1
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZ
                    java.lang.String r9 = r2
                    java.lang.String r8 = "getSimpleRespFromDisk error, aid = "
                    r4 = 0
                    if (r9 == 0) goto L9e
                    X.0jg1 r3 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZIZ
                    if (r3 == 0) goto L9e
                    r2 = 0
                    java.lang.String r1 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZIZ(r9, r2)
                    java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZLLL()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    r0.lock()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    X.0jfu r0 = r3.LJI(r1)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    if (r0 == 0) goto L7e
                    java.io.InputStream[] r0 = r0.a     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    r0 = r0[r2]     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    if (r0 == 0) goto L7e
                    java.io.ObjectInputStream r7 = new java.io.ObjectInputStream     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    r7.<init>(r0)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> Lbd
                    java.lang.Object r3 = r7.readObject()     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> Lbf
                    boolean r0 = r3 instanceof com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> Lbf
                    if (r0 == 0) goto L4f
                    com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse r3 = (com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse) r3     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> Lbf
                    goto L80
                L4f:
                    r3 = r4
                    goto L80
                L51:
                    r6 = move-exception
                    goto L55
                L53:
                    r6 = move-exception
                    r7 = r4
                L55:
                    java.lang.String r3 = "c.s.a.u.aw.int1.bro3.bro4"
                    java.lang.String r2 = "gsimres11fdis3"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r2 = "BrowseRecordLruCache"
                    java.lang.String r1 = ", e = "
                    java.lang.String r0 = r6.getMessage()     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r0 = O.O.C(r8, r9, r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    com.ss.android.agilelogger.ALog.i(r2, r0)     // Catch: java.lang.Throwable -> Lbf
                    com.bytedance.common.utility.io.IOUtils.close(r7)
                    java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZLLL()
                    java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
                    r0.unlock()
                    goto L9e
                L7e:
                    r3 = r4
                    r7 = r4
                L80:
                    com.bytedance.common.utility.io.IOUtils.close(r7)
                    java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZLLL()
                    java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
                    r0.unlock()
                    if (r3 == 0) goto L9e
                    int r0 = com.ss.android.common.util.NetworkUtils.getServerTime()
                    long r1 = (long) r0
                    long r6 = r3.getCacheExpireTimeStamp()
                    int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                    if (r0 >= 0) goto L9e
                    r4 = r3
                L9e:
                    r5.element = r4
                    kotlin.jvm.internal.Ref$ObjectRef<com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse> r0 = r1
                    T r0 = r0.element
                    com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse r0 = (com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse) r0
                    if (r0 == 0) goto Lb4
                    java.util.List r0 = r0.getVisitors()
                    if (r0 == 0) goto Lb4
                    java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
                    if (r0 != 0) goto Lb8
                Lb4:
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                Lb8:
                    r11.onNext(r0)
                    goto L10
                Lbd:
                    r1 = move-exception
                    goto Lc1
                Lbf:
                    r1 = move-exception
                    r4 = r7
                Lc1:
                    com.bytedance.common.utility.io.IOUtils.close(r4)
                    java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordLruCache.LIZLLL()
                    java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
                    r0.unlock()
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1294260jfx.subscribe(io.reactivex.ObservableEmitter):void");
            }
        }).onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS356S0000000_4.get$arr$(391), 23)).flatMap(new AFunctionS470S0100000_38(new Function1<List<? extends CachedVisitorStruct>, ObservableSource<? extends BrowseListResponse>>() { // from class: com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel$fetchBrowseRecordList$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ io.reactivex.ObservableSource<? extends com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse> invoke(java.util.List<? extends com.ss.android.ugc.aweme.interaction.api.browserecord.model.CachedVisitorStruct> r41) {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel$fetchBrowseRecordList$3.invoke(java.lang.Object):java.lang.Object");
            }
        }, 23)).map(new AFunctionS470S0100000_38(new Function1<BrowseListResponse, BrowseListResponse>() { // from class: com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel$fetchBrowseRecordList$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ BrowseListResponse invoke(BrowseListResponse browseListResponse) throws Throwable {
                List<CachedVisitorStruct> visitors;
                List<BrowseItem> visitorList;
                List<BrowseItem> visitorList2;
                String uid;
                BrowseListResponse resp = browseListResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                BrowseListSimpleResponse browseListSimpleResponse = objectRef.element;
                ArrayList arrayList = null;
                if (browseListSimpleResponse != null) {
                    visitors = browseListSimpleResponse.getVisitors();
                } else {
                    visitors = null;
                }
                List<CachedVisitorStruct> validCachedVisitors = resp.getValidCachedVisitors();
                if (!z && visitors != null && !visitors.isEmpty() && (((visitorList = resp.getVisitorList()) == null || visitorList.isEmpty()) && validCachedVisitors != null && !validCachedVisitors.isEmpty())) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(validCachedVisitors, 10));
                    Iterator<T> it = validCachedVisitors.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((CachedVisitorStruct) it.next()).getUid());
                    }
                    Lazy lazy = BrowseRecordLruCache.LIZ;
                    BrowseListResponse browseListResponseLIZJ = BrowseRecordLruCache.LIZJ(str);
                    if (browseListResponseLIZJ != null && (visitorList2 = browseListResponseLIZJ.getVisitorList()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : visitorList2) {
                            User user = ((BrowseItem) obj).getUser();
                            if (user != null) {
                                uid = user.getUid();
                            } else {
                                uid = null;
                            }
                            if (arrayList2.contains(uid)) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList = arrayList3;
                    }
                    resp.setVisitorList(arrayList);
                    browseRecordViewModel.cl1(1);
                }
                return resp;
            }
        }, 23)).map(new AFunctionS470S0100000_38(new ALambdaS892S0100000_8(browseRecordViewModel, 298), 23)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS17S1210000_38(browseRecordViewModel, str, z, num2, 0), 100)).doOnError(new AConsumerS125S0100000_38((Function1) new ALambdaS17S1210000_38(browseRecordViewModel, z, str, num2, 1), 100)).observeOn(Schedulers.io()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS152S1100000_27(objectRef, (Ref.ObjectRef<BrowseListSimpleResponse>) str, (String) 7), 100), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(419), 100)));
    }
}
