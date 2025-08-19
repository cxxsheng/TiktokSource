package com.ss.android.ugc.aweme.collection;

import X.C0M64;
import X.C10JW;
import X.C10O2;
import X.C10O8;
import X.C10O9;
import X.C1113910ez4;
import X.C19269810Kf;
import X.C19274310Ly;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C415230G9u;
import X.C997103oM;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.knowledge.api.IKnowledgeService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.api.CollectTabCategorySortApi;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Completable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class CollectCategoryViewModel extends ViewModel {
    public static final Companion b = new Companion();
    public static final Lazy<CollectTabCategorySortApi> c = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(158));
    public static final Keva d;
    public static final Lazy<List<C19269810Kf>> e;
    public final CompositeDisposable a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ON_FAILED;
        public static final State ON_SUCCESS;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("ON_SUCCESS", 0, 1);
            ON_SUCCESS = state;
            State state2 = new State("ON_FAILED", 1, 0);
            ON_FAILED = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public CollectCategoryViewModel() {
        new C0M64();
        this.a = new CompositeDisposable();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
        super.onCleared();
    }

    static {
        Keva repo = Keva.getRepo("profile_collect_category_data_cache");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        d = repo;
        e = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(143));
    }

    public static final class Companion {
        public final Single<List<C19269810Kf>> LIZIZ(final String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Single<List<C19269810Kf>> singleSubscribeOn = Single.fromObservable(new ObservableSource() { // from class: X.0G7P
                @Override // io.reactivex.ObservableSource
                public final void subscribe(Observer<? super List<C19269810Kf>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        Keva keva = CollectCategoryViewModel.d;
                        if (TextUtils.isEmpty(keva.getString(uid, ""))) {
                            CollectCategoryViewModel.b.getClass();
                            it.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectCategoryViewModel.e.getValue()));
                        } else {
                            List list = (List) new Gson().fromJson(keva.getString(uid, ""), new TypeToken<List<? extends C19269810Kf>>() { // from class: X.0G5t
                            }.getType());
                            Intrinsics.checkNotNull(list);
                            it.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
                        }
                        it.onComplete();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.CollectCategoryViewModel$Companion$getCacheData$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        CollectCategoryViewModel.b.getClass();
                        it.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectCategoryViewModel.e.getValue()));
                        it.onError(e);
                    }
                }
            }).map(new AFunctionS470S0100000_38(new CollectCategoryViewModel$Companion$getCacheData$2(this), 6)).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
            return singleSubscribeOn;
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
        public static List LIZ(List list) {
            boolean z;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C19269810Kf c19269810Kf = (C19269810Kf) it.next();
                arrayList.add(TuplesKt.to(c19269810Kf.LIZJ(), Integer.valueOf(c19269810Kf.LIZ())));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                ((IKnowledgeService) ServiceManager.get().getService(IKnowledgeService.class)).LIZ();
                if (((C19269810Kf) obj).LIZLLL().getClientType() != 12) {
                    z = true;
                } else {
                    z = false;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (z) {
                    arrayList2.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }

        public static void LIZLLL(Function1 function1) {
            C10JW.LIZIZ("preReqSubTabList...");
            String curUserId = AccountProxyService.userService().getCurUserId();
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preReqSubTabList...uid=");
            sb.append(curUserId);
            sb.append(" secUid=");
            sb.append(curSecUserId);
            C10JW.LIZIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preReqSubTabList...sortType=");
            sb2.append(0);
            sb2.append(" isHitCollectExplored=");
            sb2.append(true);
            C10JW.LIZIZ(StringBuilderCache.release(sb2));
            CollectTabCategorySortApi value = CollectCategoryViewModel.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Intrinsics.checkNotNull(curUserId);
            Intrinsics.checkNotNull(curSecUserId);
            C1113910ez4.LIZ(value, curUserId, curSecUserId, true, null, 48).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS163S1100000_38(curUserId, (String) function1, (Function1<? super Boolean, Unit>) 3), 33), new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(function1, NitaOptAB.OPEN_ALL), 33));
        }

        public static void LJ(final String uid, final List data) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(data, "data");
            Completable.fromAction(new Action() { // from class: X.10O5
                @Override // io.reactivex.functions.Action
                public final void run() {
                    try {
                        CollectCategoryViewModel.d.storeString(uid, C931360aEd.LJI(data));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.CollectCategoryViewModel$Companion$storeDataToKeva$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }

        public static boolean LIZJ(CollectionType tabType, String uid) {
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            Intrinsics.checkNotNullParameter(uid, "uid");
            String string = CollectCategoryViewModel.d.getString(uid, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\"collection_type\":");
            sb.append(tabType.getClientType());
            boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("缓存数据是否有");
            sb2.append(tabType);
            sb2.append('=');
            sb2.append(zContains$default);
            sb2.append(' ');
            C415230G9u.LIZ(StringBuilderCache.release(sb2));
            return zContains$default;
        }
    }

    public final void Yk1(Fragment fragment, String uid, String secUid, C10O8 callback) {
        Map<String, String> mapLJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCategoryData uid=");
        sb.append(uid);
        sb.append(" secUid=");
        sb.append(secUid);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestCategoryData...sortType=");
        sb2.append(0);
        sb2.append(" isHitCollectExplored=");
        sb2.append(true);
        C10JW.LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("requestCategoryData...tpsaMap = ");
        C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(fragment);
        Map<String, String> mapLJ2 = null;
        if (c19290610SfLIZ != null) {
            mapLJ = c19290610SfLIZ.LJ();
        } else {
            mapLJ = null;
        }
        sb3.append(mapLJ);
        C10JW.LIZIZ(StringBuilderCache.release(sb3));
        b.getClass();
        CollectTabCategorySortApi value = c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        CollectTabCategorySortApi collectTabCategorySortApi = value;
        C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(fragment);
        if (c19290610SfLIZ2 != null) {
            mapLJ2 = c19290610SfLIZ2.LJ();
        }
        Disposable disposableSubscribe = C1113910ez4.LIZ(collectTabCategorySortApi, uid, secUid, true, mapLJ2, 32).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS163S1100000_38(uid, callback, 4), 33), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(callback, 209), 33));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }

    public final void Zk1(Fragment fragment, String uid, String secUid, C10O9 callback) {
        Map<String, String> mapLJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCategoryData uid=");
        sb.append(uid);
        sb.append(" secUid=");
        sb.append(secUid);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestCategoryData...sortType=");
        sb2.append(0);
        sb2.append(" isHitCollectExplored=");
        sb2.append(true);
        C10JW.LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("requestCategoryData...tpsaMap = ");
        C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(fragment);
        Map<String, String> mapLJ2 = null;
        if (c19290610SfLIZ != null) {
            mapLJ = c19290610SfLIZ.LJ();
        } else {
            mapLJ = null;
        }
        sb3.append(mapLJ);
        C10JW.LIZIZ(StringBuilderCache.release(sb3));
        b.getClass();
        CollectTabCategorySortApi value = c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        CollectTabCategorySortApi collectTabCategorySortApi = value;
        C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(fragment);
        if (c19290610SfLIZ2 != null) {
            mapLJ2 = c19290610SfLIZ2.LJ();
        }
        Disposable disposableSubscribe = collectTabCategorySortApi.getCollectTabCategorySortV2(uid, secUid, 0, true, mapLJ2, String.valueOf(C997103oM.LIZ.LJIIIIZZ), Integer.valueOf(C19274310Ly.LIZIZ()), Integer.valueOf(C10O2.LIZ)).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS163S1100000_38(callback, uid, 5), 33), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(callback, 210), 33));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }
}
