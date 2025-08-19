package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api;

import X.AbstractC976890bQ4;
import X.C10K4;
import X.C415820GCb;
import X.C547560LSt;
import X.C972480bIx;
import X.C973590bKk;
import X.C973600bKl;
import X.C973650bKq;
import X.C973840bL9;
import X.C973850bLA;
import X.C976400bPH;
import X.C976430bPK;
import X.C976500bPR;
import X.C976690bPk;
import X.C976700bPl;
import X.C979750bUg;
import X.C980760bWJ;
import X.C984430bcE;
import X.C989900bl3;
import X.C997300bwz;
import X.InterfaceC973680bKt;
import Y.AFunctionS456S0100000_23;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.GrouponFeedNetRetryInterceptor;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.FloatInfoStruct;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.NearbyGrouponFeedApi;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyRequestParamsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyC2FeedRequestViewModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.NearbyCityBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS73S0201000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes17.dex */
public final class NearbyC2FeedRequestViewModel extends AbstractC976890bQ4 {
    public final List<Disposable> k = new ArrayList();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        try {
            super.onCleared();
            Iterator it = SequencesKt___SequencesKt.filterNot(CollectionsKt___CollectionsKt.asSequence(this.k), AFLambdaS353S0000000_1.get$arr$(81)).iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
            ((ArrayList) this.k).clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.api.nea150", "ocle2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC976890bQ4, X.AbstractC976330bPA
    public final void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC976890bQ4
    public final Object Yk1(InterfaceC973680bKt interfaceC973680bKt, final int i, C973590bKk c973590bKk, C973650bKq c973650bKq, Continuation continuation) {
        Integer numBoxInt;
        String str;
        final boolean z;
        final boolean z2;
        NearbyHalfScreenStruct halfScreen;
        String strLIZ;
        Observable<NearbyFeedItemList> observableFlatMap;
        C976430bPK c976430bPK;
        List<String> feedTansInfoType;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C973600bKl c973600bKl = c973590bKk.LIZ;
        final RefreshType refreshType = c973600bKl.LIZIZ;
        C973850bLA c973850bLA = ((C973840bL9) c973590bKk.LIZJ).LIZJ;
        int i2 = c973850bLA.LIZ;
        String str2 = c973850bLA.LIZIZ;
        String str3 = c973850bLA.LIZLLL;
        String str4 = c973600bKl.LIZLLL;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        NearbyContainerViewModel nearbyContainerViewModelLJII = interfaceC973680bKt.LJII();
        if (nearbyContainerViewModelLJII != null) {
            numBoxInt = Boxing.boxInt(nearbyContainerViewModelLJII.getFeedSwitchPullType());
        } else {
            numBoxInt = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, numBoxInt);
        C980760bWJ c980760bWJ = (C980760bWJ) interfaceC973680bKt.LIZJ(C980760bWJ.class);
        if (c980760bWJ != null) {
            str = c980760bWJ.c;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null) {
            str = "";
        }
        String strLJIIJ = c973650bKq.LIZ;
        String str6 = c973650bKq.LIZIZ;
        String str7 = c973650bKq.LIZJ;
        int i3 = c973650bKq.LJ;
        String str8 = c973650bKq.LJFF;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!this.e && i != 2) {
            z = false;
        } else {
            z = true;
        }
        NearbyPageType pageType = interfaceC973680bKt.getPageType();
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        if (pageType != nearbyPageType) {
            z2 = true;
        } else {
            z2 = false;
        }
        final C976500bPR c976500bPR = new C976500bPR("nearby_feed_dual_request_monitor");
        RefreshType refreshType2 = RefreshType.CLICK_BOTTOM_NAV;
        if (refreshType != refreshType2 && refreshType != RefreshType.PULL_DOWN) {
            c976500bPR.LIZIZ("is_manual", "0", NearbyMonitorParameterType.METRIC);
        } else {
            c976500bPR.LIZIZ("is_manual", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
        }
        if (refreshType == refreshType2) {
            c976500bPR.LIZIZ("area", "click_tab", NearbyMonitorParameterType.METRIC);
        }
        if (refreshType == RefreshType.PULL_DOWN) {
            c976500bPR.LIZIZ("area", "drop_down", NearbyMonitorParameterType.METRIC);
        }
        c976500bPR.LIZIZ("type", String.valueOf(i + 1), NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("page_type", C979750bUg.LIZLLL(getPageType()), NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("life_homepage_fresh_type", C997300bwz.LIZIZ(getPageType()), NearbyMonitorParameterType.METRIC);
        if (C989900bl3.LJIILJJIL(getPageType())) {
            NearbyPageType pageType2 = getPageType();
            Intrinsics.checkNotNullParameter(pageType2, "<this>");
            NewNearbyUndertakeManager.Companion.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType2);
            if (newNearbyUndertakeManagerLIZ != null && (feedTansInfoType = newNearbyUndertakeManagerLIZ.getFeedTansInfoType()) != null) {
                c976500bPR.LIZIZ("nearby_guide_tans_info_type", feedTansInfoType.toString(), NearbyMonitorParameterType.METRIC);
            }
        }
        c976500bPR.LIZIZ("load_brush", String.valueOf(this.c), NearbyMonitorParameterType.METRIC);
        int i4 = this.c;
        C984430bcE.LIZ = i4;
        this.c = i4 + 1;
        NearbyPageType pageType3 = getPageType();
        int i5 = this.c;
        String str9 = this.f;
        String str10 = this.g;
        FloatInfoStruct floatInfoStruct = new FloatInfoStruct();
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(getPageType());
        if (nearbyBottomDialogStructLJIIIZ != null) {
            halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
        } else {
            halfScreen = null;
        }
        floatInfoStruct.convert(halfScreen);
        String jSONStr = floatInfoStruct.toJSONStr();
        Object obj = c973590bKk.LIZ.LIZJ;
        if (!(obj instanceof C976430bPK) || (c976430bPK = (C976430bPK) obj) == null || (strLIZ = c976430bPK.LIZ()) == null) {
            strLIZ = "";
        }
        C976700bPl c976700bPlLIZIZ = NearbyRequestParamsKt.LIZIZ(pageType3, i, i2, str2, str3, i5, str9, str10, str7, str4, str8, jSONStr, strLIZ);
        if (getPageType() == nearbyPageType) {
            String strLIZ2 = C976400bPH.LIZ(C10K4.LIZ(101));
            Intrinsics.checkNotNullParameter(strLIZ2, "<set-?>");
            c976700bPlLIZIZ.LJIILIIL = strLIZ2;
        }
        c976500bPR.LIZIZ("districts_code", c976700bPlLIZIZ.LJI, NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("city_code", c976700bPlLIZIZ.LJFF, NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("roam_city_name", c976700bPlLIZIZ.LJII, NearbyMonitorParameterType.METRIC);
        if (z2) {
            int iLJI = C979750bUg.LJI(getPageType());
            if (C415820GCb.LIZ[getPageType().ordinal()] == 1) {
                strLJIIJ = C979750bUg.LJIIJ(getPageType());
            }
            if (!z) {
                i3 = 0;
            }
            if (strLJIIJ != null) {
                str5 = strLJIIJ;
            }
            observableFlatMap = NearbyRequestParamsKt.LIZ(new C976690bPk(c976700bPlLIZIZ, iLJI, str, str6, str5, i3));
        } else {
            observableFlatMap = Observable.just(Boxing.boxInt(1)).flatMap(new AFunctionS456S0100000_23(new ALambdaS73S0201000_23(this, c976700bPlLIZIZ, iLIZIZ, 1), 7));
        }
        observableFlatMap.subscribeOn(Schedulers.io()).subscribe(new Observer<NearbyFeedItemList>() { // from class: X.0bPT
            @Override // io.reactivex.Observer
            public final void onComplete() {
                List<Disposable> list = this.k;
                TypeIntrinsics.asMutableCollection(list).remove(objectRef.element);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                objectRef.element = d;
                ((ArrayList) this.k).add(d);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                int i6;
                Intrinsics.checkNotNullParameter(e, "e");
                ArrayList arrayList = new ArrayList();
                boolean z3 = z;
                if (this.e) {
                    i6 = 2;
                } else {
                    i6 = i;
                }
                NearbyC2FeedData nearbyC2FeedData = new NearbyC2FeedData(arrayList, z3, false, true, null, i6, null, false, false, refreshType, 0, false, null, null);
                CancellableContinuation<NearbyC2FeedData<NearbyC2CardData>> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(nearbyC2FeedData);
                cancellableContinuation.resumeWith(nearbyC2FeedData);
                NearbyC2FeedRequestViewModel nearbyC2FeedRequestViewModel = this;
                boolean z4 = false;
                nearbyC2FeedRequestViewModel.e = false;
                nearbyC2FeedRequestViewModel.h = false;
                String strLIZ3 = null;
                nearbyC2FeedRequestViewModel.f = null;
                nearbyC2FeedRequestViewModel.g = null;
                C976500bPR c976500bPR2 = c976500bPR;
                boolean z5 = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyC2FeedRequestViewModel.getPageType());
                if (nearbyEnterStatusHelperLIZ != null) {
                    strLIZ3 = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
                }
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                c976500bPR2.LIZIZ("enter_from", strLIZ3, NearbyMonitorParameterType.METRIC);
                GrouponFeedNetRetryInterceptor grouponFeedNetRetryInterceptor = NearbyGrouponFeedApi.LIZ;
                if (grouponFeedNetRetryInterceptor != null) {
                    z4 = grouponFeedNetRetryInterceptor.a;
                }
                c976500bPR.LIZIZ("error_message_no_simple", e.getMessage(), NearbyMonitorParameterType.METRIC);
                C976490bPQ.LIZ(c976500bPR, e, System.currentTimeMillis() - jCurrentTimeMillis, z4);
            }

            @Override // io.reactivex.Observer
            public final void onNext(NearbyFeedItemList nearbyFeedItemList) throws NumberFormatException {
                boolean z3;
                int i6;
                String strLIZ3;
                String string;
                boolean z4;
                String string2;
                int size;
                int awemeType;
                int cardType;
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ;
                Integer numValueOf;
                String strLIZIZ;
                final NearbyFeedItemList it = nearbyFeedItemList;
                Intrinsics.checkNotNullParameter(it, "it");
                C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
                NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(this.getPageType());
                if (nearbyFeedColdCacheManagerLIZ != null) {
                    NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.DUAL;
                    String strLJII = C1006140cBF.LJII(this.getPageType());
                    Intrinsics.checkNotNullExpressionValue(strLJII, "getNearbyCityCode(...)");
                    nearbyFeedColdCacheManagerLIZ.LJIIJJI(nearbyFeedStyle, strLJII, it);
                }
                C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.getPageType());
                int size2 = 0;
                if (nearbyC2FmpManagerLIZIZ != null) {
                    nearbyC2FmpManagerLIZIZ.LJJJI(false);
                }
                String requestId = it.getRequestId();
                if (requestId != null && requestId.length() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                String string3 = null;
                if (z3) {
                    Extra extra = it.getExtra();
                    if (extra != null) {
                        requestId = extra.LIZIZ();
                    } else {
                        requestId = null;
                    }
                }
                if (StringUtilsKt.isNonNullOrEmpty(requestId)) {
                    C1972707hK.LIZ.LJII(it.getLogPb(), requestId);
                    NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
                    List<Aweme> items = it.getItems();
                    nearbyExtensionUtils.getClass();
                    NearbyExtensionUtils.LJIILLIIL(requestId, items);
                }
                NearbyExtensionUtils nearbyExtensionUtils2 = NearbyExtensionUtils.LIZ;
                int i7 = i;
                boolean z5 = this.e;
                nearbyExtensionUtils2.getClass();
                List listLJIIL = NearbyExtensionUtils.LJIIL(it, i7, z5);
                boolean z6 = z;
                boolean zIsHasMore = it.isHasMore();
                Extra extra2 = it.getExtra();
                if (this.e) {
                    i6 = 2;
                } else {
                    i6 = i;
                }
                NearbyC2FeedData nearbyC2FeedData = new NearbyC2FeedData(listLJIIL, z6, zIsHasMore, false, extra2, i6, it.getServerLatency(), false, false, refreshType, 0, false, null, null);
                nearbyC2FeedData.setFeedControlInfo(it.getFeedControlInfo());
                nearbyC2FeedData.setFeedConfig(it.getFeedConfig());
                nearbyC2FeedData.setAtomicTaskConfig(it.getAtomicTaskConfig());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                CancellableContinuation<NearbyC2FeedData<NearbyC2CardData>> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(nearbyC2FeedData);
                cancellableContinuation.resumeWith(nearbyC2FeedData);
                if (!z || this.e) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final NearbyC2FeedRequestViewModel nearbyC2FeedRequestViewModel = this;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0bPV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NearbyCities.CityBean cityBeanLIZ;
                            MutableLiveData<NearbyCities.CityBean> mutableLiveData = nearbyC2FeedRequestViewModel.a;
                            NearbyCityBean currentCity = it.getCurrentCity();
                            if (currentCity != null) {
                                cityBeanLIZ = C976550bPW.LIZ(currentCity);
                            } else {
                                cityBeanLIZ = null;
                            }
                            mutableLiveData.setValue(cityBeanLIZ);
                        }
                    });
                }
                NearbyC2FeedRequestViewModel nearbyC2FeedRequestViewModel2 = this;
                nearbyC2FeedRequestViewModel2.e = false;
                nearbyC2FeedRequestViewModel2.h = false;
                nearbyC2FeedRequestViewModel2.f = null;
                nearbyC2FeedRequestViewModel2.g = null;
                if (z2) {
                    c976500bPR.LIZ(it.getMParameters(), NearbyMonitorParameterType.METRIC);
                }
                C976500bPR c976500bPR2 = c976500bPR;
                boolean z7 = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.getPageType());
                if (nearbyEnterStatusHelperLIZ != null) {
                    strLIZ3 = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
                } else {
                    strLIZ3 = null;
                }
                String str11 = "";
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                c976500bPR2.LIZIZ("enter_from", strLIZ3, NearbyMonitorParameterType.METRIC);
                C976500bPR c976500bPR3 = c976500bPR;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(this.getPageType());
                if (nearbyEnterStatusHelperLIZ2 != null && (strLIZIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ()) != null) {
                    str11 = strLIZIZ;
                }
                c976500bPR3.LIZIZ("enter_method", str11, NearbyMonitorParameterType.METRIC);
                C976500bPR c976500bPR4 = c976500bPR;
                RefreshType refreshType3 = refreshType;
                if (refreshType3 != null) {
                    string = refreshType3.toString();
                } else {
                    string = null;
                }
                c976500bPR4.LIZIZ("event_type", string, NearbyMonitorParameterType.METRIC);
                C978060bRx feedControlInfo = it.getFeedControlInfo();
                if (feedControlInfo != null) {
                    int iLIZLLL = feedControlInfo.LIZLLL();
                    C976500bPR c976500bPR5 = c976500bPR;
                    if (iLIZLLL >= 0) {
                        c976500bPR5.LIZIZ("top_card_index", String.valueOf(iLIZLLL), NearbyMonitorParameterType.METRIC);
                    }
                }
                GrouponFeedNetRetryInterceptor grouponFeedNetRetryInterceptor = NearbyGrouponFeedApi.LIZ;
                if (grouponFeedNetRetryInterceptor != null) {
                    z4 = grouponFeedNetRetryInterceptor.a;
                } else {
                    z4 = false;
                }
                C976500bPR c976500bPR6 = c976500bPR;
                List<C976630bPe> cardList = it.getCardList();
                if (cardList != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : cardList) {
                        if (((C976630bPe) obj2).LIZIZ() != null) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ2 = ((C976630bPe) it2.next()).LIZIZ();
                        if (nearbyC2DynamicCardLIZIZ2 != null && (numValueOf = Integer.valueOf(nearbyC2DynamicCardLIZIZ2.getCardType())) != null) {
                            arrayList2.add(numValueOf);
                        }
                    }
                    string2 = arrayList2.toString();
                } else {
                    string2 = null;
                }
                c976500bPR6.LIZIZ("feed_lynx_list", string2, NearbyMonitorParameterType.METRIC);
                C976500bPR c976500bPR7 = c976500bPR;
                List<C976630bPe> cardList2 = it.getCardList();
                if (cardList2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (C976630bPe c976630bPe : cardList2) {
                        if (c976630bPe != null && (nearbyC2DynamicCardLIZIZ = c976630bPe.LIZIZ()) != null) {
                            cardType = nearbyC2DynamicCardLIZIZ.getCardType();
                        } else {
                            Aweme awemeLIZ = c976630bPe.LIZ();
                            if (awemeLIZ != null) {
                                awemeType = awemeLIZ.getAwemeType();
                            } else {
                                awemeType = 0;
                            }
                            cardType = awemeType + 1000;
                        }
                        arrayList3.add(Integer.valueOf(cardType));
                    }
                    string3 = arrayList3.toString();
                }
                c976500bPR7.LIZIZ("feed_card_list", string3, NearbyMonitorParameterType.METRIC);
                C976500bPR c976500bPR8 = c976500bPR;
                List<Aweme> items2 = it.getItems();
                if (items2 != null) {
                    size = items2.size();
                } else {
                    size = 0;
                }
                List<NearbyC2DynamicCard> dynamicCardList = it.getDynamicCardList();
                if (dynamicCardList != null) {
                    size2 = dynamicCardList.size();
                }
                C976490bPQ.LIZJ(c976500bPR8, it, size2 + size, jCurrentTimeMillis2, it.getServerLatency(), z4);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
