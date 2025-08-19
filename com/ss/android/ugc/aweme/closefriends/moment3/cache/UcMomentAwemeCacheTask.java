package com.ss.android.ugc.aweme.closefriends.moment3.cache;

import X.C03WC;
import X.C1147850fro;
import X.C1354070lEQ;
import X.C1404260mXN;
import X.C1405530mZQ;
import X.C1406170maS;
import X.C1760180vnR;
import X.C1760190vnS;
import X.C1788460wX3;
import X.C1788500wX7;
import X.C1788510wX8;
import X.C1788920wXn;
import X.C19362310iI;
import X.C20224513y4;
import X.C809602zD;
import X.C813402zp;
import X.C991103nO;
import X.InterfaceC1788490wX6;
import Y.AComparatorS62S0000000_8;
import Y.AComparatorS82S0000000_29;
import Y.AConsumerS122S0100000_35;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.colorring.UcColorRingDataProvider;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentPreloadConfigSetting;
import com.ss.android.ugc.aweme.closefriends.moment.api.IMomentFeedApi;
import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.UCNotesInfo;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UcMomentAwemeCacheTask implements ISocialAwemeCacheTask {
    public static volatile UcMomentAwemeCacheTask LJFF;
    public CompositeDisposable LIZ = new CompositeDisposable();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(119));
    public final PublishSubject<Pair<String, List<String>>> LIZJ;
    public final PublishSubject<List<String>> LIZLLL;
    public final C1788460wX3 LJ;

    public static UcMomentAwemeCacheTask LIZJ() {
        if (LJFF == null) {
            synchronized (UcMomentAwemeCacheTask.class) {
                if (LJFF == null) {
                    LJFF = new UcMomentAwemeCacheTask();
                }
            }
        }
        return LJFF;
    }

    public UcMomentAwemeCacheTask() {
        PublishSubject<Pair<String, List<String>>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        PublishSubject<List<String>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LIZLLL = publishSubjectCreate2;
        this.LJ = new C1788460wX3();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.cache.ISocialAwemeCacheTask
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentCacheManager reset() uid = ");
        sb.append(AccountProxyService.userService().getCurUserId());
        C813402zp.LIZ(StringBuilderCache.release(sb));
        this.LIZ.dispose();
        this.LIZ = new CompositeDisposable();
        C813402zp.LIZ("UcMomentMemoryCacheHelper reset call");
        ((LinkedHashMap) C809602zD.LIZIZ).clear();
        C809602zD.LIZ.dispose();
        C809602zD.LIZ = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.cache.ISocialAwemeCacheTask
    public final boolean enable() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.cache.ISocialAwemeCacheTask
    public final void LIZ() {
        PublishSubject<C1406170maS> awemeDbChange = this.LJ.LIZJ;
        PublishSubject<Pair<String, List<String>>> ucModify = this.LIZJ;
        PublishSubject<List<String>> ucDelete = this.LIZLLL;
        Intrinsics.checkNotNullParameter(awemeDbChange, "awemeDbChange");
        Intrinsics.checkNotNullParameter(ucModify, "ucModify");
        Intrinsics.checkNotNullParameter(ucDelete, "ucDelete");
        C03WC.LIZ(awemeDbChange.subscribe(new AConsumerS122S0100000_35(AFLambdaS387S0000000_29.get$arr$(45), 17), new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(96), 17)), C809602zD.LIZ);
        C03WC.LIZ(ucModify.subscribe(new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(99), 17), new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(100), 17)), C809602zD.LIZ);
        C03WC.LIZ(ucDelete.subscribe(new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(97), 17), new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(98), 17)), C809602zD.LIZ);
        final C1788460wX3 c1788460wX3 = this.LJ;
        C1788500wX7 cacheSource = C1788500wX7.LIZIZ;
        c1788460wX3.getClass();
        Intrinsics.checkNotNullParameter(cacheSource, "cacheSource");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0wX4
            public final /* synthetic */ InterfaceC1788490wX6 LIZIZ = C1788500wX7.LIZIZ;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<AwemeCacheBean>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    List<AwemeCacheBean> listLIZIZ = c1788460wX3.LIZIZ(this.LIZIZ);
                    if (listLIZIZ == null) {
                        emitter.onError(new Throwable("queryAllSync return null"));
                    } else {
                        emitter.onNext(listLIZIZ);
                        emitter.onComplete();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.db.que1.SourceAwemeDbCacheQuery$queryAllAsync$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.onError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Disposable disposableSubscribe = observableCreate.doOnNext(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 132), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 133), 16), new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(93), 16));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.add(disposableSubscribe);
        Disposable disposableSubscribe2 = UcColorRingDataProvider.LIZ().observeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 135), 16), new AConsumerS122S0100000_35(AFLambdaS353S0000000_1.get$arr$(95), 16));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.LIZ.add(disposableSubscribe2);
    }

    public final void LIZLLL(List list) {
        Object next;
        List<InterfaceC1788490wX6> sources;
        Object objCreateFailure;
        BatchDetailList batchDetailList;
        List<Aweme> items;
        Object objCreateFailure2;
        C1405530mZQ c1405530mZQCreateFailure;
        C1405530mZQ c1405530mZQ;
        String itemId;
        Object next2;
        Object next3;
        Aweme aweme;
        List<CFIdStruct> list2;
        Boolean boolValueOf;
        String aid;
        CFGroupStruct cFGroupStruct;
        List<CFIdStruct> list3;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentCacheManager handleModifyListSync start, modifyList.size = ");
        sb.append(list.size());
        sb.append(", thread = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C813402zp.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            ArrayList arrayList2 = null;
            if (!it.hasNext()) {
                break;
            }
            ColorRingIdlModel colorRingIdlModel = (ColorRingIdlModel) it.next();
            String uid = colorRingIdlModel.getUid();
            if (uid != null) {
                StringBuilder sb2 = new StringBuilder("UcMomentCacheManager handleModifyListSync uid = ");
                sb2.append(uid);
                sb2.append(" start, items = ");
                List<C1760190vnS> items2 = colorRingIdlModel.getItems();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items2, 10));
                Iterator<T> it2 = items2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C1760190vnS) it2.next()).LIZLLL());
                }
                sb2.append(arrayList3);
                C813402zp.LIZ(sb2.toString());
                ArrayList arrayList4 = new ArrayList();
                List<C1760190vnS> items3 = colorRingIdlModel.getItems();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : items3) {
                    if (!((C1760190vnS) obj).LJ()) {
                        arrayList5.add(obj);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : items3) {
                    if (((C1760190vnS) obj2).LJ()) {
                        arrayList6.add(obj2);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList6, new AComparatorS62S0000000_8(5));
                arrayList4.addAll(arrayList5);
                int iLIZLLL = ((C1788510wX8) MomentPreloadConfigSetting.LIZIZ.getValue()).LIZLLL();
                if (arrayList4.size() < iLIZLLL && (!listSortedWith.isEmpty())) {
                    arrayList4.addAll(CollectionsKt___CollectionsKt.take(listSortedWith, iLIZLLL - arrayList4.size()));
                }
                UCNotesInfo notes = colorRingIdlModel.getNotes();
                if (notes != null) {
                    itemId = notes.getItemId();
                } else {
                    itemId = null;
                }
                Iterator<T> it3 = items3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (Intrinsics.areEqual(((C1760190vnS) next2).LIZLLL(), itemId)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C1760190vnS c1760190vnS = (C1760190vnS) next2;
                if (c1760190vnS != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("UcMomentCacheManager getShouldInDbItemInfo notesItem != null item = ");
                    sb3.append(c1760190vnS.LIZLLL());
                    C813402zp.LIZ(StringBuilderCache.release(sb3));
                    C20224513y4.LIZ(c1760190vnS, arrayList4);
                }
                PublishSubject<Pair<String, List<String>>> publishSubject = this.LIZJ;
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(((C1760190vnS) it4.next()).LIZLLL());
                }
                publishSubject.onNext(TuplesKt.to(uid, arrayList7));
                StringBuilder sb4 = new StringBuilder("UcMomentCacheManager handleModifyListSync，shouldInDbItemInfo = ");
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    arrayList8.add(((C1760190vnS) it5.next()).LIZLLL());
                }
                sb4.append(arrayList8);
                sb4.append(", uid = ");
                sb4.append(uid);
                C813402zp.LIZ(sb4.toString());
                List<C1760190vnS> items4 = colorRingIdlModel.getItems();
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items4, 10));
                Iterator<T> it6 = items4.iterator();
                while (it6.hasNext()) {
                    arrayList9.add(((C1760190vnS) it6.next()).LIZLLL());
                }
                List<AwemeCacheBean> listLIZJ = this.LJ.LIZJ(uid);
                if (listLIZJ != null) {
                    ArrayList arrayList10 = new ArrayList();
                    Iterator<T> it7 = listLIZJ.iterator();
                    while (it7.hasNext()) {
                        String aid2 = ((AwemeCacheBean) it7.next()).getAid();
                        if (aid2 != null) {
                            arrayList10.add(aid2);
                        }
                    }
                    ArrayList arrayList11 = new ArrayList();
                    Iterator it8 = arrayList10.iterator();
                    while (it8.hasNext()) {
                        Object next4 = it8.next();
                        if (!arrayList9.contains(next4)) {
                            arrayList11.add(next4);
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("deleteColorRingCache ");
                    sb5.append(arrayList11);
                    ALog.d("UcMomentCacheManager", StringBuilderCache.release(sb5));
                    this.LJ.LIZ(arrayList11);
                }
                List<C1760190vnS> items5 = colorRingIdlModel.getItems();
                ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items5, 10));
                Iterator<T> it9 = items5.iterator();
                while (it9.hasNext()) {
                    arrayList12.add(((C1760190vnS) it9.next()).LIZLLL());
                }
                List<AwemeCacheBean> listLIZJ2 = this.LJ.LIZJ(uid);
                ArrayList arrayList13 = new ArrayList();
                if (listLIZJ2 != null) {
                    ArrayList arrayList14 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ2, 10));
                    Iterator<T> it10 = listLIZJ2.iterator();
                    while (it10.hasNext()) {
                        arrayList14.add(((AwemeCacheBean) it10.next()).getAweme());
                    }
                    Iterator it11 = arrayList14.iterator();
                    while (it11.hasNext()) {
                        Aweme aweme2 = (Aweme) it11.next();
                        if (C1404260mXN.LIZLLL(aweme2)) {
                            if (aweme2 != null && (cFGroupStruct = aweme2.cfGroup) != null && (list3 = cFGroupStruct.cfIdList) != null) {
                                if ((list3 instanceof Collection) && list3.isEmpty()) {
                                    z = false;
                                    boolValueOf = Boolean.valueOf(z);
                                } else {
                                    Iterator<T> it12 = list3.iterator();
                                    while (it12.hasNext()) {
                                        if (!CollectionsKt___CollectionsKt.contains(arrayList12, ((CFIdStruct) it12.next()).id)) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    z = false;
                                    boolValueOf = Boolean.valueOf(z);
                                }
                            } else {
                                boolValueOf = null;
                                if (aweme2 == null) {
                                    aid = null;
                                }
                                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && aid != null && aid.length() != 0) {
                                    arrayList13.add(aid);
                                }
                            }
                            aid = aweme2.getAid();
                            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            }
                        }
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("UcMomentCacheManager delete aggregation aweme, aid list = ");
                sb6.append(arrayList13);
                C813402zp.LIZ(StringBuilderCache.release(sb6));
                this.LJ.LIZ(arrayList13);
                if (listLIZJ2 != null) {
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj3 : listLIZJ2) {
                        if (!CollectionsKt___CollectionsKt.contains(arrayList13, ((AwemeCacheBean) obj3).getAid())) {
                            arrayList15.add(obj3);
                        }
                    }
                    List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList15, new AComparatorS82S0000000_29(0));
                    if (listSortedWith2 != null) {
                        Iterator it13 = listSortedWith2.iterator();
                        while (true) {
                            if (it13.hasNext()) {
                                next3 = it13.next();
                                if (C1404260mXN.LIZLLL(((AwemeCacheBean) next3).getAweme())) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                        AwemeCacheBean awemeCacheBean = (AwemeCacheBean) next3;
                        if (awemeCacheBean != null && (aweme = awemeCacheBean.getAweme()) != null) {
                            C1354070lEQ.LIZ(aweme);
                            aweme.getAid();
                            aweme.getAuthorUid();
                            CFGroupStruct cFGroupStruct2 = aweme.cfGroup;
                            if (cFGroupStruct2 != null && (list2 = cFGroupStruct2.cfIdList) != null) {
                                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                Iterator<T> it14 = list2.iterator();
                                while (it14.hasNext()) {
                                    arrayList2.add(((CFIdStruct) it14.next()).id);
                                }
                            }
                            Objects.toString(arrayList2);
                        }
                    }
                }
                if (arrayList4.isEmpty()) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("UcMomentCacheManager handleModifyListSync shouldInDbItemInfo.isEmpty() == true, uid = ");
                    sb7.append(uid);
                    C813402zp.LIZ(StringBuilderCache.release(sb7));
                } else {
                    ArrayList arrayList16 = new ArrayList();
                    Iterator it15 = arrayList4.iterator();
                    while (it15.hasNext()) {
                        Object next5 = it15.next();
                        if (C809602zD.LIZ(((C1760190vnS) next5).LIZLLL()) == null) {
                            arrayList16.add(next5);
                        }
                    }
                    StringBuilder sb8 = new StringBuilder("UcMomentCacheManager calculatePendingRequestItems, notInMemoryCacheItemInfos = ");
                    ArrayList arrayList17 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList16, 10));
                    Iterator it16 = arrayList16.iterator();
                    while (it16.hasNext()) {
                        arrayList17.add(((C1760190vnS) it16.next()).LIZLLL());
                    }
                    sb8.append(arrayList17);
                    C813402zp.LIZ(sb8.toString());
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList18 = new ArrayList();
                    Iterator it17 = arrayList16.iterator();
                    while (it17.hasNext()) {
                        Object next6 = it17.next();
                        if (hashSet.add(((C1760190vnS) next6).LIZLLL())) {
                            arrayList18.add(next6);
                        }
                    }
                    ArrayList arrayList19 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList18, 10));
                    Iterator it18 = arrayList18.iterator();
                    while (it18.hasNext()) {
                        C1760190vnS c1760190vnS2 = (C1760190vnS) it18.next();
                        Intrinsics.checkNotNullParameter(c1760190vnS2, "<this>");
                        arrayList19.add(new C1760180vnR(c1760190vnS2.LIZLLL(), c1760190vnS2.LIZJ(), uid, c1760190vnS2.LIZ(), c1760190vnS2.LJI(), c1760190vnS2.LIZIZ(), c1760190vnS2.LJII()));
                    }
                    arrayList.addAll(arrayList19);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(arrayList, ((C1788510wX8) MomentPreloadConfigSetting.LIZIZ.getValue()).LIZIZ()));
            ArrayList arrayList20 = new ArrayList();
            while (!mutableList.isEmpty()) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("UcMomentCacheManager fetchFromServer totalRequestItems.isNotEmpty() == true，size = ");
                sb9.append(mutableList.size());
                C813402zp.LIZ(StringBuilderCache.release(sb9));
                List<C1760180vnR> items6 = CollectionsKt___CollectionsKt.take(mutableList, 20);
                mutableList.removeAll(items6);
                Intrinsics.checkNotNullParameter(items6, "items");
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                    if (!items6.isEmpty() && items6.size() <= 20) {
                        ArrayList arrayList21 = new ArrayList();
                        for (C1760180vnR c1760180vnR : items6) {
                            if (!TextUtils.isEmpty(c1760180vnR.LIZ())) {
                                String strLIZ = c1760180vnR.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                arrayList21.add(strLIZ);
                            }
                        }
                        try {
                            GsonProvider.CC.get().getGson().toJson(items6);
                            String string = arrayList21.toString();
                            DetailFeedManager.LIZ.getClass();
                            objCreateFailure = DetailFeedManager.LIZ().queryBatchAweme(string, null, null, null);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.ca.sto47", "fetitesy", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                            batchDetailList = (BatchDetailList) objCreateFailure;
                        } else {
                            batchDetailList = null;
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C813402zp.LIZ("MomentCacheItemsFetcher fetchItemsSync error as " + thM1869exceptionOrNullimpl);
                        }
                        if (batchDetailList != null) {
                            items = batchDetailList.getItems();
                            if (items == null && !items.isEmpty()) {
                                StringBuilder sb10 = new StringBuilder("UcMomentCacheManager fetchFromServer add response to result, response = ");
                                ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                                Iterator<T> it19 = items.iterator();
                                while (it19.hasNext()) {
                                    arrayList22.add(((Aweme) it19.next()).getAid());
                                }
                                sb10.append(arrayList22);
                                C813402zp.LIZ(sb10.toString());
                                arrayList20.addAll(items);
                                if (ABManager.getInstance().getBooleanValue(true, "moment_image_preload_enable", 31744, false)) {
                                    int i = 0;
                                    for (Object obj4 : items) {
                                        int i2 = i + 1;
                                        if (i < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        try {
                                            objCreateFailure2 = C991103nO.LIZ((Aweme) obj4);
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.clo.mom1.ca.mom19", "pre3img", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure2 = ResultKt.createFailure(th2);
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                            objCreateFailure2 = null;
                                        }
                                        String str = (String) objCreateFailure2;
                                        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                                            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(Uri.parse(str)), null);
                                        }
                                        if (i < 6) {
                                            i = i2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (!items6.isEmpty() && items6.size() <= 20) {
                    try {
                        String json = GsonProvider.CC.get().getGson().toJson(items6);
                        IMomentFeedApi.LIZ.getClass();
                        IMomentFeedApi iMomentFeedApi = C1147850fro.LIZIZ;
                        Intrinsics.checkNotNull(json);
                        c1405530mZQCreateFailure = iMomentFeedApi.preFetchItems(100, 20, C1788920wXn.LIZ.LIZ(MomentVersionScene.PATH_CF_FEED), json, null, 0, FamiliarTabService.INSTANCE.repetitionService().LJIJJ(), C19362310iI.LIZIZ.LJIIIIZZ(), CloseFriendsRelationService.LIZIZ.LIZLLL()).execute().body();
                        Result.m1866constructorimpl(c1405530mZQCreateFailure);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.clo.mom1.ca.mom33", "fetitesy", "java/lang/Throwable", ProfileManager.VERSION);
                        c1405530mZQCreateFailure = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(c1405530mZQCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(c1405530mZQCreateFailure)) {
                        c1405530mZQ = (C1405530mZQ) c1405530mZQCreateFailure;
                    } else {
                        c1405530mZQ = null;
                    }
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(c1405530mZQCreateFailure);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("MomentCacheItemsFetcher fetchItemsSync error as ");
                        sb11.append(thM1869exceptionOrNullimpl2);
                        C813402zp.LIZ(StringBuilderCache.release(sb11));
                    }
                    if (c1405530mZQ != null) {
                        items = c1405530mZQ.LIZ();
                        if (items == null) {
                        }
                    }
                }
            }
            ArrayList arrayList23 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList20, 10));
            Iterator it20 = arrayList20.iterator();
            while (it20.hasNext()) {
                Aweme aweme3 = (Aweme) it20.next();
                arrayList23.add(new AwemeCacheBean(aweme3.getAid(), aweme3.getAuthorUid(), aweme3, NetworkUtils.getServerTime(), CollectionsKt__CollectionsKt.mutableListOf(C1788500wX7.LIZIZ)));
            }
            C1788460wX3 c1788460wX3 = this.LJ;
            c1788460wX3.getClass();
            ArrayList arrayList24 = new ArrayList();
            Iterator it21 = arrayList23.iterator();
            while (it21.hasNext()) {
                String aid3 = ((AwemeCacheBean) it21.next()).getAid();
                if (aid3 != null) {
                    arrayList24.add(aid3);
                }
            }
            c1788460wX3.LIZIZ.writeLock().lock();
            List<AwemeCacheBean> listLIZJ3 = c1788460wX3.LIZLLL.LIZJ(arrayList24);
            if (listLIZJ3 == null) {
                listLIZJ3 = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it22 = arrayList23.iterator();
            while (it22.hasNext()) {
                AwemeCacheBean awemeCacheBean2 = (AwemeCacheBean) it22.next();
                Iterator<T> it23 = listLIZJ3.iterator();
                while (true) {
                    if (it23.hasNext()) {
                        next = it23.next();
                        if (Intrinsics.areEqual(awemeCacheBean2.getAid(), ((AwemeCacheBean) next).getAid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AwemeCacheBean awemeCacheBean3 = (AwemeCacheBean) next;
                if (awemeCacheBean3 != null && (sources = awemeCacheBean3.getSources()) != null) {
                    Iterator<T> it24 = sources.iterator();
                    while (it24.hasNext()) {
                        C20224513y4.LIZ(it24.next(), awemeCacheBean2.getSources());
                    }
                }
            }
            boolean zLIZIZ = c1788460wX3.LIZLLL.LIZIZ(arrayList23);
            c1788460wX3.LIZIZ.writeLock().unlock();
            if (zLIZIZ) {
                c1788460wX3.LIZJ.onNext(new C1406170maS(arrayList23, CollectionsKt__CollectionsKt.emptyList()));
            }
        }
    }
}
