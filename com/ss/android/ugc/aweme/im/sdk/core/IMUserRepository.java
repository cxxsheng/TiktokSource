package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FF8;
import X.C0FQE;
import X.C0FS6;
import X.C1848800y6N;
import X.C1849560y7b;
import X.C1866710yZG;
import X.C194974119t;
import X.C23469091k;
import X.C23472091n;
import X.C380920Epr;
import X.C381010Eq0;
import X.C559630LqQ;
import X.C568800MCl;
import X.C721102kw;
import X.InterfaceC1866510yYw;
import X.InterfaceC380980Epx;
import X.InterfaceC969590bEI;
import Y.ACallableS110S0200000_13;
import Y.ACallableS21S1100000_36;
import Y.AConsumerS123S0100000_36;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.relation.contacts.IMContactBridgeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.abtest.ABUserLRUSizeExperiment;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbIMUserRepoLogOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMRelationQueryFilterExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMUserErrorFilterExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUpdateUserFilterEmptySettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUpdateUserFilterFakeUserSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRefreshSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.setting.IMUserRepositoryAutoCancelSettings;
import com.ss.android.ugc.aweme.im.sdk.setting.ImGetUserMainThreadIoLogSettings;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.ImUserRepositoryMemoryCacheDebugSettings;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS37S0100100_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class IMUserRepository {
    public static final IMUserRepository LIZ = new IMUserRepository();
    public static final IMModuleTag LIZIZ = IMModuleTag.IM_USER;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(525));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(523));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(635));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(634));
    public static final PublishSubject<UserRequestParam> LJI;
    public static final CoroutineContext LJII;
    public static final CoroutineScope LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final CompletableJob LJIIJ;
    public static final C23469091k LJIIJJI;
    public static final CopyOnWriteArraySet<InterfaceC969590bEI> LJIIL;

    public static Set LJIIJ() {
        return (Set) LJFF.getValue();
    }

    public static Set LJIIJJI() {
        return (Set) LJ.getValue();
    }

    public static InterfaceC1866510yYw LJIIL() {
        return (InterfaceC1866510yYw) LIZLLL.getValue();
    }

    public static InterfaceC1866510yYw LJIILIIL() {
        return (InterfaceC1866510yYw) LIZJ.getValue();
    }

    public static InterfaceC1866510yYw LIZ() {
        if (((Boolean) ImUserRepositoryMemoryCacheDebugSettings.LIZ.getValue()).booleanValue()) {
            return new InterfaceC1866510yYw<K, V>() { // from class: X.02Ge
                @Override // X.InterfaceC1866510yYw
                public final void clear() {
                }

                @Override // X.InterfaceC1866510yYw
                public final boolean containsKey(K k) {
                    return false;
                }

                @Override // X.InterfaceC1866510yYw
                public final V get(K k) {
                    return null;
                }

                @Override // X.InterfaceC1866510yYw
                public final Set<K> keySet() {
                    return null;
                }

                @Override // X.InterfaceC1866510yYw
                public final V put(K k, V v) {
                    return null;
                }

                @Override // X.InterfaceC1866510yYw
                public final V remove(K k) {
                    return null;
                }

                @Override // X.InterfaceC1866510yYw
                public final int size() {
                    return 0;
                }

                @Override // X.InterfaceC1866510yYw
                public final Map<String, String> LIZ() {
                    return MapsKt__MapsKt.emptyMap();
                }
            };
        }
        return new C721102kw(((Number) ABUserLRUSizeExperiment.LIZ.getValue()).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0Epx, X.0y7a] */
    static {
        PublishSubject<UserRequestParam> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LJI = publishSubjectCreate;
        CoroutineContext coroutineContextPlus = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        LJII = coroutineContextPlus;
        LJIIIIZZ = CoroutineScopeKt.CoroutineScope(coroutineContextPlus);
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(524));
        LJIIJ = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        LJIIJJI = new C23469091k(CoroutineExceptionHandler.Key);
        LJIIL = new CopyOnWriteArraySet<>();
        C0FS6.LJFF("IMUserRepository init");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        Observable<UserRequestParam> observableDebounce = publishSubjectCreate.debounce(40L, TimeUnit.MILLISECONDS);
        final ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(intRef, 230);
        Observable<UserRequestParam> observableFilter = publishSubjectCreate.filter(new Predicate(aLambdaS892S0100000_8) { // from class: X.0y7e
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS892S0100000_8, "function");
                this.a = aLambdaS892S0100000_8;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        final ALambdaS37S0100100_8 aLambdaS37S0100100_8 = new ALambdaS37S0100100_8(longRef, 200L, 5);
        Observable<List<UserRequestParam>> observableDoOnNext = publishSubjectCreate.buffer(Observable.merge(observableDebounce, observableFilter, publishSubjectCreate.filter(new Predicate(aLambdaS37S0100100_8) { // from class: X.0y7e
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS37S0100100_8, "function");
                this.a = aLambdaS37S0100100_8;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }))).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS481S0200000_8(intRef, longRef, 83), 44));
        final AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(211);
        observableDoOnNext.filter(new Predicate(aFLambdaS360S0000000_8) { // from class: X.0y7e
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS360S0000000_8, "function");
                this.a = aFLambdaS360S0000000_8;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS892S0100000_8(longRef2, 231), 44));
        PlatformAbility.LIZIZ.getAwemeUser().LJIIIIZZ();
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ()) {
            ?? r1 = new InterfaceC380980Epx() { // from class: X.0y7a
                @Override // X.InterfaceC380980Epx
                public final List<String> LIZ() {
                    IMUserRepository.LIZ.getClass();
                    Set setKeySet = IMUserRepository.LJIILIIL().keySet();
                    if (setKeySet != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : setKeySet) {
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.InterfaceC380980Epx
                public final List<String> LIZIZ() {
                    IMUserRepository.LIZ.getClass();
                    Set setKeySet = IMUserRepository.LJIIL().keySet();
                    if (setKeySet != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : setKeySet) {
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.InterfaceC380980Epx
                public final InterfaceC375520Eh9 read(String uid) {
                    String strLJJJ;
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    IMUserRepository.LIZ.getClass();
                    Object obj = IMUserRepository.LJIILIIL().get(uid);
                    IMUser iMUser = (IMUser) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IIMUserMemoryDataProvider read, uid: ");
                    sb.append(uid);
                    sb.append(", user: ");
                    if (iMUser != null) {
                        strLJJJ = IMUserRepository.LJJJ(iMUser);
                    } else {
                        strLJJJ = null;
                    }
                    sb.append(strLJJJ);
                    C0FS6.LIZJ(StringBuilderCache.release(sb));
                    return (InterfaceC375520Eh9) obj;
                }

                @Override // X.InterfaceC380980Epx
                public final void LIZJ(List<? extends InterfaceC375520Eh9> items) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    ArrayList arrayList = new ArrayList();
                    for (InterfaceC375520Eh9 interfaceC375520Eh9 : items) {
                        if ((interfaceC375520Eh9 instanceof IMUser) && interfaceC375520Eh9 != null) {
                            arrayList.add(interfaceC375520Eh9);
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IIMUserMemoryDataProvider write, items: ");
                    IMUserRepository.LIZ.getClass();
                    sb.append(IMUserRepository.LJJJI(arrayList));
                    C0FS6.LJFF(StringBuilderCache.release(sb));
                    C23641098a c23641098a = new C23641098a(arrayList);
                    c23641098a.LIZJ = "IMUserRepository-write";
                    IMUserRepository.LJJJJI(c23641098a.LIZ());
                    IMUserRepository.LJJIIZI(UserRequestParam.Scene.CACHE_DB_NET, arrayList);
                }
            };
            IMContactAdaptDataLayer.LIZLLL = r1;
            IMContactAdaptDataLayer.LIZLLL();
            IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
            if (IMContactAdaptDataLayer.LJIIIZ()) {
                iMContactBridgeService.LJIILIIL(r1);
            }
            AFLambdaS334S0000000_36 onChange = AFLambdaS334S0000000_36.get$arr$(522);
            Intrinsics.checkNotNullParameter(onChange, "onChange");
            IMContactAdaptDataLayer.LIZLLL();
            if (IMContactAdaptDataLayer.LJIIIZ()) {
                C381010Eq0.LIZ("onUserFtsInfoChange");
                iMContactBridgeService.LJIIJ(onChange);
            }
            AFLambdaS367S0000000_13 onChange2 = AFLambdaS367S0000000_13.get$arr$(162);
            Intrinsics.checkNotNullParameter(onChange2, "onChange");
            IMContactAdaptDataLayer.LIZLLL();
            if (IMContactAdaptDataLayer.LJIIIZ()) {
                iMContactBridgeService.LJIIIZ(onChange2);
            }
            AFLambdaS360S0000000_8 aFLambdaS360S0000000_82 = AFLambdaS360S0000000_8.get$arr$(212);
            Intrinsics.checkNotNullParameter(aFLambdaS360S0000000_82, "<set-?>");
            IMContactAdaptDataLayer.LIZJ = aFLambdaS360S0000000_82;
        }
    }

    @JvmStatic
    public static final List<IMUser> LJIJ(UserRequestParam p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return LJIJI(p, false);
    }

    @Deprecated(message = "use getUserListSync instead", replaceWith = @ReplaceWith(expression = "getUserListSync", imports = {}))
    @JvmStatic
    public static final List<IMUser> LJIJJ(UserRequestParam p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return LJIJI(p, true);
    }

    @JvmStatic
    public static final IMUser LJJ(UserRequestParam p) {
        Intrinsics.checkNotNullParameter(p, "p");
        LIZ.getClass();
        return LJJI(p, false);
    }

    @Deprecated(message = "use getUserSync instead", replaceWith = @ReplaceWith(expression = "getUserSync", imports = {}))
    @JvmStatic
    public static final IMUser LJJIFFI(UserRequestParam p) {
        Intrinsics.checkNotNullParameter(p, "p");
        LIZ.getClass();
        return LJJI(p, true);
    }

    public static boolean LJJIIZ(String str) {
        if (str == null || str.length() == 0 || Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID) || Intrinsics.areEqual(str, "0")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(String str) {
        String secUid;
        if (str == null) {
            return;
        }
        LIZ.getClass();
        IMContact iMContact = (IMContact) LJIILIIL().remove(str);
        if (iMContact != null && (secUid = iMContact.getSecUid()) != null && secUid.length() != 0) {
            LJIIL().remove(iMContact.getSecUid());
        }
        BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ, LJJIIJ(false), null, new IMUserRepository$deleteUserByUid$1(str, null), 2, null);
    }

    @JvmStatic
    public static final void LJJIII(IMUser iMUser) {
        if (iMUser != null) {
            String uid = iMUser.getUid();
            if (uid != null) {
                LIZ.getClass();
                LJIILIIL().put(uid, iMUser);
            }
            String secUid = iMUser.getSecUid();
            if (secUid != null) {
                LIZ.getClass();
                LJIIL().put(secUid, iMUser);
            }
        }
    }

    public static CoroutineContext LJJIIJ(boolean z) {
        CoroutineContext coroutineContextLJ;
        if (!C568800MCl.LJFF() && z) {
            coroutineContextLJ = Dispatchers.getUnconfined();
        } else {
            coroutineContextLJ = ImThreadManager.LJ();
        }
        if (((Boolean) IMUserRepositoryAutoCancelSettings.LIZ.getValue()).booleanValue()) {
            return coroutineContextLJ.plus(SupervisorKt.SupervisorJob((Job) LJIIJ));
        }
        return coroutineContextLJ;
    }

    public static String LJJJ(IMUser iMUser) {
        String string;
        try {
            if (!((Boolean) AbIMUserRepoLogOpt.LIZ.getValue()).booleanValue() ? iMUser == null || (string = iMUser.toString()) == null : iMUser == null || (string = iMUser.toSimpleString()) == null) {
                string = "";
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.co.imu3", "toSimpleLogString", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            string = null;
        }
        if (string == null) {
            return "";
        }
        return string;
    }

    public static List LIZJ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            LIZ.getClass();
            if (!LJJIIZ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid user id ");
                sb.append(str);
                sb.append(", please check it");
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
            } else if (str != null) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        return arrayList;
    }

    public static Pair LJIIIIZZ(List list) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(list.size());
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new IMUserRepository$fetchUserListSync$1(list, objectRef, arrayList, null), 1, null);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "fetuslisy", "java/lang/InterruptedException", ProfileManager.VERSION);
            IMLog2.LJFF(LIZIZ, e);
        }
        IMLog2.LJIIJ(LIZIZ, "secUidList=" + list + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return new Pair(CollectionsKt___CollectionsKt.filterNotNull(arrayList), objectRef.element);
    }

    @JvmStatic
    public static final void LJJIJ(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            LIZ.getClass();
            if (LJJIIZ(str)) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = str;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "Subscription";
                if (LJJIFFI(userRequestParam) != null) {
                    arrayList.add(obj);
                }
            }
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        if (mutableSet.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new IMUserRepository$preloadUserListBySecUid$1(mutableSet, "Subscription", C0FQE.LIZ(), null), 3, null);
    }

    public static String LJJJI(List list) {
        String strRelease;
        if (list == null) {
            return "";
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.co.imu3", "toTruncatedSimpleLogString", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            strRelease = null;
        }
        if (((Boolean) AbIMUserRepoLogOpt.LIZ.getValue()).booleanValue()) {
            if (list.size() > 20) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("size: ");
                sb.append(list.size());
                sb.append(", size > ");
                sb.append(20);
                sb.append(" log is truncated.");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(list, 20), null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(373), 31, null));
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("size: ");
                sb2.append(list.size());
                sb2.append(", ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(374), 31, null));
                strRelease = StringBuilderCache.release(sb2);
            }
            if (strRelease == null) {
                return "";
            }
            return strRelease;
        }
        return list.toString();
    }

    public static void LJJJJ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMUser iMUser = (IMUser) it.next();
            IMUserRepository iMUserRepository = LIZ;
            String secUid = iMUser.getSecUid();
            iMUserRepository.getClass();
            if (LJJIIZ(secUid)) {
                IMUser iMUser2 = (IMUser) LJIIL().get(iMUser.getSecUid());
                if (iMUser2 != null) {
                    InterfaceC1866510yYw interfaceC1866510yYwLJIIL = LJIIL();
                    String secUid2 = iMUser.getSecUid();
                    iMUser2.copy(iMUser);
                    interfaceC1866510yYwLJIIL.put(secUid2, iMUser2);
                } else {
                    LJIIL().put(iMUser.getSecUid(), iMUser);
                }
            }
            if (LJJIIZ(iMUser.getUid())) {
                IMUser iMUser3 = (IMUser) LJIILIIL().get(iMUser.getUid());
                if (iMUser3 != null) {
                    InterfaceC1866510yYw interfaceC1866510yYwLJIILIIL = LJIILIIL();
                    String uid = iMUser.getUid();
                    iMUser3.copy(iMUser);
                    interfaceC1866510yYwLJIILIIL.put(uid, iMUser3);
                } else {
                    LJIILIIL().put(iMUser.getUid(), iMUser);
                }
            }
        }
        Iterator<InterfaceC969590bEI> it2 = LJIIL.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ(list);
        }
    }

    public static void LJJJJI(C1849560y7b updateParams) {
        List<IMUser> list;
        Intrinsics.checkNotNullParameter(updateParams, "updateParams");
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ() && (list = updateParams.LIZIZ) != null && !list.isEmpty()) {
            if (((Number) IMUserErrorFilterExp.LIZ.getValue()).intValue() == 1) {
                String strLIZ = C0FQE.LIZ();
                String str = updateParams.LIZLLL;
                if (str != null && !Intrinsics.areEqual(str, strLIZ)) {
                    ImTask.callInBackground("FetchUserListAsynScene_updateUCIMUser", new ACallableS21S1100000_36(updateParams, strLIZ, 2));
                    return;
                }
            }
            List<IMUser> list2 = updateParams.LIZIZ;
            IMUserRepository iMUserRepository = LIZ;
            ArrayList arrayList = new ArrayList(list2);
            iMUserRepository.getClass();
            LJJJJ(arrayList);
            IMUserWriteParam iMUserWriteParam = updateParams.LIZ;
            if (iMUserWriteParam != null) {
                IMContactAdaptDataLayer.LJIILLIIL(iMUserWriteParam, updateParams.LIZLLL, new ArrayList(list2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateUCIMUser db, from = ");
                sb.append(updateParams.LIZJ);
                sb.append(", user = ");
                sb.append(LJJJI(list2));
                sb.append(", writeParam=");
                sb.append(updateParams.LIZ);
                C0FS6.LJFF(StringBuilderCache.release(sb));
                return;
            }
            LJJIIZI(UserRequestParam.Scene.CACHE_DB_NET, list2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateUCIMUser memory, from = ");
            sb2.append(updateParams.LIZJ);
            sb2.append(", user = ");
            sb2.append(LJJJI(list2));
            sb2.append(", writeParam=");
            sb2.append(updateParams.LIZ);
            C0FS6.LJFF(StringBuilderCache.release(sb2));
        }
    }

    public static IMUser LJIIIZ(UserRequestParam userRequestParam) {
        String str;
        Object obj;
        String message;
        String secUid;
        String uid;
        if (!LJJIIZ(userRequestParam.LIZ) && !LJJIIZ(userRequestParam.LIZIZ)) {
            IMModuleTag iMModuleTag = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Query user error with invalid uid=");
            sb.append(userRequestParam.LIZ);
            sb.append(" and secUid=");
            sb.append(userRequestParam.LIZIZ);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return null;
        }
        synchronized (LJIIJJI()) {
            String str2 = userRequestParam.LIZ;
            if (str2 != null) {
                LIZ.getClass();
                LJIIJJI().add(str2);
            }
        }
        synchronized (LJIIJ()) {
            String str3 = userRequestParam.LIZIZ;
            if (str3 != null) {
                LIZ.getClass();
                LJIIJ().add(str3);
            }
        }
        String str4 = userRequestParam.LIZ;
        String str5 = userRequestParam.LIZIZ;
        if (str5 == null) {
            str5 = "";
        }
        Map<String, String> map = userRequestParam.LJIIJ;
        if (map == null || (str = (String) ((LinkedHashMap) map).get("wish_flag")) == null) {
            str = "0";
        }
        String str6 = userRequestParam.LJ;
        Map<String, String> map2 = userRequestParam.LJIIJ;
        if (map2 != null) {
            obj = ((LinkedHashMap) map2).get("accept_downgrade");
        } else {
            obj = null;
        }
        Task<IMUser> taskQueryIMUserWithScene = CommonNetApiUtil.LIZ.queryIMUserWithScene(str4, str5, str6, str, 5, Intrinsics.areEqual(obj, "true") ? 1 : 0);
        try {
            taskQueryIMUserWithScene.waitForCompletion();
            Exception error = taskQueryIMUserWithScene.getError();
            if (taskQueryIMUserWithScene.isFaulted() && error != null) {
                if ((error instanceof ApiServerException) && ((ApiException) error).getErrorCode() == 2065) {
                    C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
                    String str7 = userRequestParam.LIZ;
                    c194974119tLJIILLIIL.getClass();
                    C194974119t.LJFF(str7);
                }
                C559630LqQ.LJI(error, false, false, 12);
                IMLog2.LIZJ(LIZIZ, "fetch imuser faulted" + error.getMessage());
                return null;
            }
            IMUser result = taskQueryIMUserWithScene.getResult();
            if (taskQueryIMUserWithScene.isCompleted() && result != null) {
                if (userRequestParam.LJII && ((secUid = result.getSecUid()) == null || secUid.length() == 0 || (uid = result.getUid()) == null || uid.length() == 0)) {
                    IMModuleTag iMModuleTag2 = LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetch imuser id error, uid: ");
                    sb2.append(result.getUid());
                    sb2.append(", secUid: ");
                    sb2.append(result.getSecUid());
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    return null;
                }
                return result;
            }
            if (error != null) {
                IMLog2.LJFF(LIZIZ, error);
            }
            IMModuleTag iMModuleTag3 = LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fetch imuser task error");
            if (error != null) {
                message = error.getMessage();
            } else {
                message = null;
            }
            sb3.append(message);
            IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
            return null;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "fetussy", "java/lang/InterruptedException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            IMModuleTag iMModuleTag4 = LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("fetch imuser Exception, ");
            sb4.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb4));
            return null;
        }
    }

    public static IMUser LJJIL(UserRequestParam userRequestParam) {
        String secUid;
        String uid;
        IMContactAdaptDataLayer.LIZ.getClass();
        if (!IMContactAdaptDataLayer.LJIIIZ()) {
            return null;
        }
        if (!LJJIIZ(userRequestParam.LIZ) && !LJJIIZ(userRequestParam.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Query user error with invalid uid=");
            sb.append(userRequestParam.LIZ);
            sb.append(" and secUid=");
            sb.append(userRequestParam.LIZIZ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            IMLog2.LIZJ(IMModuleTag.UC_MIGRATE, msg);
            return null;
        }
        synchronized (LJIIJJI()) {
            String str = userRequestParam.LIZ;
            if (str != null) {
                LIZ.getClass();
                LJIIJJI().add(str);
            }
        }
        synchronized (LJIIJ()) {
            String str2 = userRequestParam.LIZIZ;
            if (str2 != null) {
                LIZ.getClass();
                LJIIJ().add(str2);
            }
        }
        try {
            IMUser iMUser = (IMUser) BuildersKt__BuildersKt.runBlocking$default(null, new IMUserRepository$sendFetchRequestForNewRepo$result$1(userRequestParam, null), 1, null);
            if (iMUser == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch imuser task error, uid=");
                sb2.append(userRequestParam.LIZ);
                sb2.append(", secUid=");
                sb2.append(userRequestParam.LIZIZ);
                String msg2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg2, "msg");
                IMLog2.LIZJ(IMModuleTag.UC_MIGRATE, msg2);
                return null;
            }
            if (userRequestParam.LJII && ((secUid = iMUser.getSecUid()) == null || secUid.length() == 0 || (uid = iMUser.getUid()) == null || uid.length() == 0)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("fetch imuser id error, uid: ");
                sb3.append(iMUser.getUid());
                sb3.append(", secUid: ");
                sb3.append(iMUser.getSecUid());
                String msg3 = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullParameter(msg3, "msg");
                IMLog2.LIZJ(IMModuleTag.UC_MIGRATE, msg3);
                return null;
            }
            return iMUser;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "sendFetchRequestForNewRepo", "java/lang/Exception", ProfileManager.VERSION);
            C0FS6.LJ("fetch imuser Exception", e);
            return null;
        }
    }

    public static void LJJIIZI(UserRequestParam.Scene scene, List list) {
        Task.call(new ACallableS110S0200000_13(scene, list, 11), Task.UI_THREAD_EXECUTOR);
    }

    @JvmStatic
    public static final Object LJIIZILJ(UserRequestParam userRequestParam, ContinuationImpl continuationImpl) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        LJIILLIIL(userRequestParam, new Function1<List<? extends IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUserListSuspend$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMUser> list) {
                List<? extends IMUser> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                Continuation<List<? extends IMUser>> continuation = safeContinuation;
                Result.m1866constructorimpl(it);
                continuation.resumeWith(it);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    @JvmStatic
    public static final Object LJIJJLI(UserRequestParam userRequestParam, Continuation<? super IMUser> continuation) {
        LIZ.getClass();
        return BuildersKt.withContext(LJJIIJ(false), new IMUserRepository$getUserSuspend$2(userRequestParam, null), continuation);
    }

    @JvmStatic
    public static final boolean LJJII(String str, String str2) {
        LIZ.getClass();
        if (LJIILIIL().get(str) == null && LJJIJIL(str, str2, "", false) == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Object LJIL(UserRequestParam userRequestParam, Continuation<? super IMUser> continuation) {
        LIZ.getClass();
        C568800MCl.LJFF();
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        CoroutineContext coroutineContextFrom = ExecutorsKt.from((ExecutorService) ImThreadManager.LIZJ());
        if (((Boolean) IMUserRepositoryAutoCancelSettings.LIZ.getValue()).booleanValue()) {
            coroutineContextFrom = coroutineContextFrom.plus(SupervisorKt.SupervisorJob((Job) LJIIJ));
        }
        return BuildersKt.withContext(coroutineContextFrom, new IMUserRepository$getUserSuspendWithHighPriority$2(userRequestParam, null), continuation);
    }

    public static void LIZIZ(UserRequestParam userRequestParam, boolean z) {
        if (!C568800MCl.LJFF()) {
            return;
        }
        int i = C23472091n.LIZ[userRequestParam.LJI.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
            } else {
                if (ImGetUserMainThreadIoLogSettings.LIZ()) {
                    C559630LqQ.LJI(new IllegalArgumentException("Potential network in main thread"), true, false, 12);
                }
                UserRequestParam.Scene scene = UserRequestParam.Scene.CACHE_DB;
                Intrinsics.checkNotNullParameter(scene, "<set-?>");
                userRequestParam.LJI = scene;
                return;
            }
        }
        if (!z && !ImGetUserMainThreadIoLogSettings.LIZ()) {
        }
    }

    public static Pair LJJIZ(String str, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(list.size());
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new IMUserRepository$sendFetchRequestListForNewRepo$1(list, str, arrayList, null), 1, null);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "sendFetchRequestListForNewRepo", "java/lang/InterruptedException", ProfileManager.VERSION);
            C0FS6.LJ("sendFetchRequestListForNewRepo", e);
        }
        C0FS6.LJFF("sendFetchRequestListForNewRepo, secUidList=" + list + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return new Pair(CollectionsKt___CollectionsKt.filterNotNull(arrayList), null);
    }

    public static IMUser LJ(UserRequestParam userRequestParam, Function1 function1) {
        String strLJJJ = null;
        if (C568800MCl.LJFF() && ImGetUserMainThreadIoLogSettings.LIZ()) {
            C559630LqQ.LJI(new IllegalArgumentException("Potential network in main thread"), true, false, 12);
            return null;
        }
        boolean z = userRequestParam.LJFF;
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ() && !z) {
            try {
                return (IMUser) BuildersKt__BuildersKt.runBlocking$default(null, new IMUserRepository$fetchIMUser$1$1(userRequestParam, function1, null), 1, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "fetchIMUser", "java/lang/Exception", ProfileManager.VERSION);
                C0FS6.LJ("fetchIMUser Exception", e);
                return null;
            }
        }
        LIZ.getClass();
        IMUser iMUserLJIIIZ = LJIIIZ(userRequestParam);
        function1.invoke(iMUserLJIIIZ);
        BuildersKt__Builders_commonKt.launch$default(IMContactAdaptDataLayer.LJ(), null, null, new IMUserRepository$fetchIMUser$2$1(userRequestParam, null), 3, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchIMUser, from: old, forceOld: ");
        sb.append(userRequestParam.LJFF);
        sb.append(", uid: ");
        sb.append(userRequestParam.LIZ);
        sb.append(", secUid: ");
        sb.append(userRequestParam.LIZIZ);
        sb.append(", source = ");
        sb.append(userRequestParam.LJ);
        sb.append(", old = ");
        if (iMUserLJIIIZ != null) {
            strLJJJ = LJJJ(iMUserLJIIIZ);
        }
        sb.append(strLJJJ);
        C0FS6.LJFF(StringBuilderCache.release(sb));
        return iMUserLJIIIZ;
    }

    @JvmStatic
    public static final IMUser LJIILJJIL(UserRequestParam p, Function1<? super IMUser, Unit> function1) {
        boolean z;
        boolean z2;
        boolean z3;
        IMUser iMUser;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(p, "p");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        if (p.LJ.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            IMUserRepository iMUserRepository = LIZ;
            String str = p.LIZ;
            iMUserRepository.getClass();
            if (LJJIIZ(str) || LJJIIZ(p.LIZIZ)) {
                String strLIZ = C0FQE.LIZ();
                if (UserRequestParam.Scene.NET != p.LJI) {
                    IMContactAdaptDataLayer.LIZ.getClass();
                    String str2 = "";
                    if (!IMContactAdaptDataLayer.LJIIJ()) {
                        InterfaceC1866510yYw interfaceC1866510yYwLJIILIIL = LJIILIIL();
                        String str3 = p.LIZ;
                        if (str3 == null) {
                            str3 = "";
                        }
                        iMUser = (IMUser) interfaceC1866510yYwLJIILIIL.get(str3);
                        if (iMUser == null) {
                            InterfaceC1866510yYw interfaceC1866510yYwLJIIL = LJIIL();
                            String str4 = p.LIZIZ;
                            if (str4 != null) {
                                str2 = str4;
                            }
                            iMUser = (IMUser) interfaceC1866510yYwLJIIL.get(str2);
                        }
                    } else if (!p.LJFF) {
                        InterfaceC1866510yYw interfaceC1866510yYwLJIILIIL2 = LJIILIIL();
                        String str5 = p.LIZ;
                        if (str5 == null) {
                            str5 = "";
                        }
                        iMUser = (IMUser) interfaceC1866510yYwLJIILIIL2.get(str5);
                        if (iMUser == null) {
                            InterfaceC1866510yYw interfaceC1866510yYwLJIIL2 = LJIIL();
                            String str6 = p.LIZIZ;
                            if (str6 != null) {
                                str2 = str6;
                            }
                            iMUser = (IMUser) interfaceC1866510yYwLJIIL2.get(str2);
                        }
                    } else {
                        iMUser = null;
                    }
                    UserRequestParam.Scene scene = p.LJI;
                    if (scene != UserRequestParam.Scene.CACHE && iMUser == null) {
                        if (!C568800MCl.LJFF()) {
                            IMUser iMUserLJJIJIL = LJJIJIL(p.LIZ, p.LIZIZ, p.LJ, p.LJFF);
                            if (iMUserLJJIJIL != null) {
                                if (!IMContactAdaptDataLayer.LJIIJ()) {
                                    LJJJJ(CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJIJIL));
                                } else if (!p.LJFF) {
                                    LJJJJ(CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJIJIL));
                                }
                                String str7 = p.LJ;
                                UserRequestParam.Scene scene2 = p.LJI;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (function1 != null) {
                                    function1.invoke(iMUserLJJIJIL);
                                }
                                String str8 = C1848800y6N.LIZ;
                                if (function1 != null) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                C1848800y6N.LLIIIL(true, str7, scene2, "db", false, z, jCurrentTimeMillis2, z7, 1, 1);
                                if (p.LJIIIIZZ) {
                                    LJJIIZI(UserRequestParam.Scene.CACHE_DB, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJIJIL));
                                }
                                return iMUserLJJIJIL;
                            }
                            int i2 = C23472091n.LIZ[p.LJI.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    LJI(p, jCurrentTimeMillis, function1);
                                }
                                return null;
                            }
                            String str9 = p.LJ;
                            UserRequestParam.Scene scene3 = p.LJI;
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (function1 != null) {
                                function1.invoke(null);
                            }
                            String str10 = C1848800y6N.LIZ;
                            if (function1 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            C1848800y6N.LLIIIL(false, str9, scene3, "db", false, z, jCurrentTimeMillis3, z6, 1, 0);
                            return null;
                        }
                        BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ, null, null, new IMUserRepository$getUser$4(function1, p, z, jCurrentTimeMillis, null), 3, null);
                        return null;
                    }
                    String str11 = p.LJ;
                    if (iMUser != null) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function1 != null) {
                        function1.invoke(iMUser);
                    }
                    String str12 = C1848800y6N.LIZ;
                    if (iMUser != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (function1 != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    C1848800y6N.LLIIIL(z4, str11, scene, "cache", false, z, jCurrentTimeMillis4, z5, 1, i);
                    return iMUser;
                }
                BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ, null, null, new IMUserRepository$getUser$1(function1, p, z, jCurrentTimeMillis, strLIZ, null), 3, null);
                return null;
            }
        }
        String str13 = p.LJ;
        UserRequestParam.Scene scene4 = p.LJI;
        long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (function1 != null) {
            function1.invoke(null);
        }
        String str14 = C1848800y6N.LIZ;
        if (function1 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1848800y6N.LLIIIL(false, str13, scene4, null, false, z, jCurrentTimeMillis5, z3, 0, 0);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILLIIL(com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r20, kotlin.jvm.functions.Function1<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMUser>, kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILLIIL(com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[PHI: r12
      0x009b: PHI (r12v6 com.ss.android.ugc.aweme.im.service.model.IMUser) = (r12v0 com.ss.android.ugc.aweme.im.service.model.IMUser), (r12v9 com.ss.android.ugc.aweme.im.service.model.IMUser) binds: [B:56:0x00ea, B:35:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.IMUser LJJI(com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJI(com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam, boolean):com.ss.android.ugc.aweme.im.service.model.IMUser");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJJIJIIJIL(java.util.Collection r15, java.util.Collection r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJIJIIJIL(java.util.Collection, java.util.Collection):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> LJIJI(com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIJI(com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam, boolean):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @JvmStatic
    public static final void LJII(final String secUid, final String source, final Function1<? super IMUser, Unit> function1) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(source, "source");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZ.getClass();
        if (!LJJIIZ(secUid)) {
            IMModuleTag iMModuleTag = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid secUid: ");
            sb.append(secUid);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = LJIIL().get(secUid);
        objectRef.element = r0;
        if (r0 != 0 && System.currentTimeMillis() - ((IMUser) objectRef.element).getLocalCreateDataTime() <= ((Number) IMUserRefreshSettings.LIZ.getValue()).longValue()) {
            if (function1 != null) {
                function1.invoke(objectRef.element);
                return;
            }
            return;
        }
        ((ExecutorService) LJIIIZ.getValue()).execute(new Runnable() { // from class: X.09DJ
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.im.service.model.IMUser] */
            @Override // java.lang.Runnable
            public final void run() {
                Ref.ObjectRef<IMUser> objectRef2 = objectRef;
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                String str = secUid;
                String str2 = source;
                iMUserRepository.getClass();
                objectRef2.element = IMUserRepository.LJJIJIL("", str, str2, false);
                if (objectRef.element != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    IMUser iMUser = objectRef.element;
                    Intrinsics.checkNotNull(iMUser);
                    if (jCurrentTimeMillis2 - iMUser.getLocalCreateDataTime() <= ((Number) IMUserRefreshSettings.LIZ.getValue()).longValue()) {
                        Function1<IMUser, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(objectRef.element);
                            return;
                        }
                        return;
                    }
                }
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = secUid;
                c0ff8.LIZJ(source);
                IMUserRepository.LJI(c0ff8.LIZ, jCurrentTimeMillis, function1);
            }
        });
    }

    public static List LJJIJIIJI(Collection collection, Collection collection2, UserRequestParam userRequestParam) {
        boolean z = userRequestParam.LJFF;
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ() && !z) {
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            try {
                if (!collection.isEmpty()) {
                    arrayList.addAll(C0FS6.LIZIZ(IMContactAdaptDataLayer.LJIIL(C380920Epr.LIZ(CollectionsKt___CollectionsKt.toList(collection), null, userRequestParam.LJ, CollectionsKt__CollectionsKt.emptyList()))));
                }
                if (!collection2.isEmpty()) {
                    arrayList.addAll(C0FS6.LIZIZ(IMContactAdaptDataLayer.LJIIL(C380920Epr.LIZ(CollectionsKt__CollectionsKt.emptyList(), null, userRequestParam.LJ, CollectionsKt___CollectionsKt.toList(collection2)))));
                    return arrayList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "queryDbUserList", "java/lang/Exception", ProfileManager.VERSION);
                C0FS6.LJ("queryDbUserList failed", e);
            }
            return arrayList;
        }
        LIZ.getClass();
        return LJJIJIIJIL(collection, collection2);
    }

    public static void LJI(final UserRequestParam userRequestParam, long j, Function1 function1) {
        boolean z;
        if (!LJJIIZ(userRequestParam.LIZ) && !LJJIIZ(userRequestParam.LIZIZ)) {
            IMModuleTag iMModuleTag = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Query user error with invalid id: uid=");
            sb.append(userRequestParam.LIZ);
            sb.append(" and secUid=");
            sb.append(userRequestParam.LIZIZ);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        if (function1 == null) {
            synchronized (LJIIJJI()) {
                LIZ.getClass();
                if (CollectionsKt___CollectionsKt.contains(LJIIJJI(), userRequestParam.LIZ)) {
                    return;
                }
                synchronized (LJIIJ()) {
                    if (CollectionsKt___CollectionsKt.contains(LJIIJ(), userRequestParam.LIZIZ)) {
                        return;
                    }
                    if (LJJIIZ(userRequestParam.LIZIZ)) {
                        ((ExecutorService) LJIIIZ.getValue()).execute(new Runnable() { // from class: X.0y7d
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IMUserRepository.LJI.onNext(userRequestParam);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
        String strLIZ = C0FQE.LIZ();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ, null, null, new IMUserRepository$fetchUserAndUpdateAsync$4(function1, userRequestParam, z, j, strLIZ, null), 3, null);
    }

    @JvmStatic
    public static final void LJJIJLIJ(String str, String str2, String str3, String from) throws JSONException {
        Intrinsics.checkNotNullParameter(from, "from");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reqUid", str);
        jSONObject.put("curUid", str2);
        jSONObject.put(Scene.SCENE_SERVICE, str3);
        jSONObject.put("from", from);
        jSONObject.put("type", "secUid");
        C1866710yZG.LJI("im_user_error_filter", jSONObject);
    }

    public static void LJJJIL(final String str, final String str2, final String str3, final List list) {
        if (C568800MCl.LJFF()) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0FSS
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Object> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
                    List<IMUser> list2 = list;
                    String str4 = str;
                    String str5 = str2;
                    String str6 = str3;
                    c194974119tLJIILLIIL.getClass();
                    C194974119t.LJIILL(str4, str5, str6, list2);
                    it.onComplete();
                }
            }).subscribeOn(ImThreadManager.LIZLLL()).subscribe();
        } else {
            C194974119t.LJIILLIIL().getClass();
            C194974119t.LJIILL(str, str2, str3, list);
        }
    }

    public static Pair LJFF(List list, String str, boolean z, Function1 function1) {
        if (C568800MCl.LJFF() && ImGetUserMainThreadIoLogSettings.LIZ()) {
            C559630LqQ.LJI(new IllegalArgumentException("Potential network in main thread"), true, false, 12);
            return new Pair(CollectionsKt__CollectionsKt.emptyList(), null);
        }
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ() && !z) {
            try {
                return (Pair) BuildersKt__BuildersKt.runBlocking$default(null, new IMUserRepository$fetchIMUserList$1$1(list, str, function1, null), 1, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.imu3", "fetchIMUserList", "java/lang/Exception", ProfileManager.VERSION);
                C0FS6.LJ("fetchIMUserList Exception", e);
                return new Pair(CollectionsKt__CollectionsKt.emptyList(), null);
            }
        }
        LIZ.getClass();
        Pair pairLJIIIIZZ = LJIIIIZZ(list);
        function1.invoke(pairLJIIIIZZ);
        BuildersKt__Builders_commonKt.launch$default(IMContactAdaptDataLayer.LJ(), null, null, new IMUserRepository$fetchIMUserList$2$1(list, str, null), 3, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchIMUserList, from: old, forceOld: ");
        sb.append(z);
        sb.append(", uidList: ");
        sb.append(list);
        sb.append(", source = ");
        sb.append(str);
        sb.append(", old = ");
        sb.append(LJJJI((List) pairLJIIIIZZ.getFirst()));
        C0FS6.LJFF(StringBuilderCache.release(sb));
        return pairLJIIIIZZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
    
        if (r6 == null) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.IMUser LJJIJIL(java.lang.String r8, java.lang.String r9, java.lang.String r10, boolean r11) {
        /*
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIJ()
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            r3 = 0
            if (r0 == 0) goto L2d
            if (r11 != 0) goto L2d
            X.0Epq r0 = X.C380920Epr.LIZIZ(r8, r9, r10)     // Catch: java.lang.Exception -> L1f
            X.0Epn r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIL(r0)     // Catch: java.lang.Exception -> L1f
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = X.C0FS6.LIZ(r0)     // Catch: java.lang.Exception -> L1f
            return r3
        L1f:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.u.aw.i.sd.co.imu3"
            java.lang.String r0 = "queryDbUserSync"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r5)
            java.lang.String r0 = "queryIMUserWithId error"
            X.C0FS6.LJ(r0, r2)
            return r3
        L2d:
            X.119t r0 = X.C194974119t.LJIILLIIL()
            r0.getClass()
            boolean r7 = X.C194974119t.LJIJJ(r8)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = "select * from SIMPLE_USER where "
            r2.append(r0)
            java.lang.String r6 = "'"
            java.lang.String r1 = " = '"
            if (r7 == 0) goto L58
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBIMUserColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBIMUserColumn.COLUMN_UID
            java.lang.String r0 = r0.key
            r2.append(r0)
            r2.append(r1)
            r2.append(r8)
            r2.append(r6)
        L58:
            boolean r0 = X.C194974119t.LJIJJ(r9)
            if (r0 == 0) goto L75
            if (r7 == 0) goto L65
            java.lang.String r0 = " and "
            r2.append(r0)
        L65:
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBIMUserColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBIMUserColumn.COLUMN_SEC_UID
            java.lang.String r0 = r0.key
            r2.append(r0)
            r2.append(r1)
            r2.append(r9)
            r2.append(r6)
        L75:
            int r1 = r2.length()
            r0 = 32
            if (r1 <= r0) goto Lc1
            X.14sj r1 = X.C20446214sj.LIZLLL()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lbf
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lbf
            X.0v0Y r6 = r1.LJFF(r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lbf
            if (r6 == 0) goto Lc1
            r1 = r6
            com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl r1 = (com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl) r1     // Catch: java.lang.Exception -> La0 java.lang.Throwable -> Lb6
            java.lang.Boolean r0 = r1.moveToNext()     // Catch: java.lang.Exception -> La0 java.lang.Throwable -> Lb6
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> La0 java.lang.Throwable -> Lb6
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = X.C194974119t.LIZ(r6)     // Catch: java.lang.Exception -> La0 java.lang.Throwable -> Lb6
            r1.close()
            return r3
        La0:
            r2 = move-exception
            goto La4
        La2:
            r2 = move-exception
            r6 = r3
        La4:
            java.lang.String r1 = "c.s.a.u.aw.i.sd.sto1.da.imu"
            java.lang.String r0 = "gimus"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r5)     // Catch: java.lang.Throwable -> Lb6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)     // Catch: java.lang.Throwable -> Lb6
            if (r6 == 0) goto Lc1
        Lb0:
            com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl r6 = (com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl) r6
            r6.close()
            return r3
        Lb6:
            r0 = move-exception
            if (r6 == 0) goto Lc0
            com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl r6 = (com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl) r6
            r6.close()
            throw r0
        Lbf:
            r0 = move-exception
        Lc0:
            throw r0
        Lc1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJIJIL(java.lang.String, java.lang.String, java.lang.String, boolean):com.ss.android.ugc.aweme.im.service.model.IMUser");
    }

    public static void LJJIJL(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "uid");
        jSONObject.put("reqUid", str);
        jSONObject.put("curUid", str2);
        jSONObject.put(Scene.SCENE_SERVICE, str3);
        jSONObject.put("from", str4);
        jSONObject.put("is_from_uc", z);
        C1866710yZG.LJI("im_user_error_filter", jSONObject);
    }

    @Deprecated(message = "use updateUCIMUser instead")
    @JvmStatic
    public static final void LJJJJIZL(final String from, final String str, final String str2, String str3, List list) {
        String secUid;
        User userLIZIZ;
        String secUid2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (list != null && !list.isEmpty()) {
            if (((Number) IMUserErrorFilterExp.LIZ.getValue()).intValue() == 1) {
                final String strLIZ = C0FQE.LIZ();
                if (str != null && !Intrinsics.areEqual(str, strLIZ)) {
                    ImTask.callInBackground("FetchUserListAsynScene_updateUser", new Callable() { // from class: X.0y7c
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws JSONException {
                            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                            String str4 = str;
                            String str5 = strLIZ;
                            String str6 = str2;
                            String str7 = from;
                            iMUserRepository.getClass();
                            IMUserRepository.LJJIJL(str4, str5, str6, str7, false);
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
            }
            if (IMRelationQueryFilterExperiment.INSTANCE.isEnable() && (userLIZIZ = C0FQE.LIZIZ()) != null && (secUid2 = userLIZIZ.getSecUid()) != null && secUid2.length() != 0 && str3 != null && str3.length() != 0 && !Intrinsics.areEqual(secUid2, str3)) {
                IMModuleTag iMModuleTag = LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("user sec uid check failed, curSecUid: ");
                sb.append(secUid2);
                sb.append(", fromSecUid: ");
                sb.append(str3);
                sb.append(", result: ");
                sb.append(list);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                LJJIJLIJ(str3, secUid2, str2, from);
                return;
            }
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                if (((Boolean) ImUpdateUserFilterEmptySettings.LIZ.getValue()).booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        IMUser iMUser = (IMUser) obj;
                        String uid = iMUser.getUid();
                        if (uid != null && uid.length() != 0 && (secUid = iMUser.getSecUid()) != null && secUid.length() != 0 && (!((Boolean) ImUpdateUserFilterFakeUserSettings.LIZ.getValue()).booleanValue() || !iMUser.isFake())) {
                            arrayList.add(obj);
                        }
                    }
                    LIZ.getClass();
                    LJJJJ(arrayList);
                    LJJJIL(from, str, str2, arrayList);
                    LJJIIZI(UserRequestParam.Scene.CACHE_DB_NET, arrayList);
                    return;
                }
                IMUserRepository iMUserRepository = LIZ;
                ArrayList arrayList2 = new ArrayList(list);
                iMUserRepository.getClass();
                LJJJJ(arrayList2);
                LJJJIL(from, str, str2, new ArrayList(list));
                LJJIIZI(UserRequestParam.Scene.CACHE_DB_NET, list);
                return;
            }
            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                IMUserRepository iMUserRepository2 = LIZ;
                ArrayList arrayList3 = new ArrayList(list);
                iMUserRepository2.getClass();
                LJJJIL(from, str, str2, arrayList3);
            }
        }
    }
}
