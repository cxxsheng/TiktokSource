package com.bytedance.locallife.aweme.groupon.container.impl.viewmodel;

import X.C02J0;
import X.C02J1;
import X.C03WC;
import X.C1972707hK;
import X.C972460bIv;
import X.C972560bJ5;
import X.C972830bJW;
import X.C973460bKX;
import X.C973470bKY;
import X.C973480bKZ;
import X.C973550bKg;
import X.C973600bKl;
import X.C973690bKu;
import X.C975700bO9;
import X.C975750bOE;
import X.C975910bOU;
import X.C976460bPN;
import X.C978060bRx;
import X.InterfaceC973830bL8;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponLog;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRuntimeException;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageDitoResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RequesterCheckException;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.locallife.model.response.exceptions.ApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS26S0310000_23;
import kotlin.jvm.internal.ALambdaS33S0500000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes17.dex */
public final class GrouponHomePageRepository extends HomepageBaseRepository {
    public static final C972830bJW<GrouponHomePageRepository> LJIIIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(78));
    public final CompositeDisposable LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponHomePageRepository(NearbyPageType pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LJIIIIZZ = new CompositeDisposable();
    }

    public static C973460bKX LJFF(C975700bO9 c975700bO9, boolean z, boolean z2, C976460bPN c976460bPN) {
        boolean z3;
        int iIntValue;
        RefreshType refreshType;
        Integer numLIZIZ;
        boolean z4;
        int iIntValue2;
        Integer numLIZIZ2;
        Log.INSTANCE.d("NearbyC2HomepageRequest", "handleRequestFailed");
        c976460bPN.report();
        C973460bKX c973460bKX = new C973460bKX();
        c973460bKX.c = false;
        c973460bKX.d = c975700bO9.LIZ;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        if (!z2 && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        RefreshType refreshType2 = null;
        Integer pullType = c975700bO9.LIZ.getPullType();
        if (pullType != null) {
            iIntValue = pullType.intValue();
        } else {
            iIntValue = 0;
        }
        C973600bKl refreshEvent = c975700bO9.LIZ.getRefreshEvent();
        if (refreshEvent != null) {
            refreshType = refreshEvent.LIZIZ;
        } else {
            refreshType = null;
        }
        NearbyC2FeedData nearbyC2FeedData = new NearbyC2FeedData(arrayList, z3, false, true, null, iIntValue, null, false, false, refreshType, 0, true, null, null);
        C975910bOU c975910bOU = c975700bO9.LIZLLL;
        if (c975910bOU != null && (numLIZIZ2 = c975910bOU.LIZIZ()) != null) {
            map.put(Integer.valueOf(numLIZIZ2.intValue()), nearbyC2FeedData);
        }
        c973460bKX.l = map;
        HashMap map2 = new HashMap();
        C975910bOU c975910bOU2 = c975700bO9.LIZLLL;
        if (c975910bOU2 != null && (numLIZIZ = c975910bOU2.LIZIZ()) != null) {
            Integer numValueOf = Integer.valueOf(numLIZIZ.intValue());
            if (!z2 && !z) {
                z4 = false;
            } else {
                z4 = true;
            }
            Integer pullType2 = c975700bO9.LIZ.getPullType();
            if (pullType2 != null) {
                iIntValue2 = pullType2.intValue();
            } else {
                iIntValue2 = 0;
            }
            C973600bKl refreshEvent2 = c975700bO9.LIZ.getRefreshEvent();
            if (refreshEvent2 != null) {
                refreshType2 = refreshEvent2.LIZIZ;
            }
            C973470bKY c973470bKY = new C973470bKY(z4, iIntValue2, refreshType2);
            c973470bKY.LJ = false;
            map2.put(numValueOf, c973470bKY);
        }
        c973460bKX.f2755m = map2;
        return c973460bKX;
    }

    public final Object LJIIIIZZ(C975700bO9 c975700bO9, C976460bPN c976460bPN, C972460bIv c972460bIv, Continuation<? super C973460bKX> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageLoadMore");
        }
        this.LJFF = System.currentTimeMillis();
        HomepageBaseRepository.LIZJ(c975700bO9, c976460bPN);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(79), 16));
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Map<String, String> mapLIZIZ = HomepageBaseRepository.LIZIZ();
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageLoadMore_start");
        }
        C03WC.LIZ(this.LIZLLL.refreshHomepage(c975700bO9.LIZ(this.LIZ), mapLIZ, mapLIZIZ).subscribeOn(Schedulers.io()).map(new AFunctionS456S0100000_23(new ALambdaS33S0500000_23(c972460bIv, (C972460bIv) this, (GrouponHomePageRepository) c976460bPN, (C976460bPN) c975700bO9, (C975700bO9) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 0), 2)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(this, c975700bO9, c976460bPN, 8), 16), new AConsumerS110S0100000_23((Function1) new ALambdaS33S0500000_23(c972460bIv, (C972460bIv) this, (GrouponHomePageRepository) c975700bO9, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 1), 16)), this.LJIIIIZZ);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object LJIIJ(C975700bO9 c975700bO9, C976460bPN c976460bPN, C972460bIv c972460bIv, Continuation<? super C973460bKX> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageUpdate");
        }
        this.LJFF = System.currentTimeMillis();
        HomepageBaseRepository.LIZJ(c975700bO9, c976460bPN);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(81), 16));
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Map<String, String> mapLIZIZ = HomepageBaseRepository.LIZIZ();
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageUpdate_start");
        }
        C03WC.LIZ(this.LIZLLL.refreshHomepage(c975700bO9.LIZ(this.LIZ), mapLIZ, mapLIZIZ).subscribeOn(Schedulers.io()).map(new AFunctionS456S0100000_23(new ALambdaS33S0500000_23(c972460bIv, (C972460bIv) this, (GrouponHomePageRepository) c976460bPN, (C976460bPN) c975700bO9, (C975700bO9) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 2), 2)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(this, c975700bO9, c976460bPN, 9), 16), new AConsumerS110S0100000_23((Function1) new ALambdaS33S0500000_23(c972460bIv, (C972460bIv) this, (GrouponHomePageRepository) c975700bO9, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 3), 16)), this.LJIIIIZZ);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0bKX] */
    public final C973460bKX LJI(final C975700bO9 c975700bO9, final C973690bKu c973690bKu, NearbyC2HomepageDitoResponse nearbyC2HomepageDitoResponse, final C972460bIv c972460bIv) {
        boolean z;
        Integer numValueOf;
        Collection cardList;
        String imprId;
        Integer numValueOf2;
        int statusCode;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "handleDitoRspToStruct");
        }
        if (nearbyC2HomepageDitoResponse != null && nearbyC2HomepageDitoResponse.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = null;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("response failed statusCode: ");
            if (nearbyC2HomepageDitoResponse != null) {
                numValueOf2 = Integer.valueOf(nearbyC2HomepageDitoResponse.getStatusCode());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            CrashlyticsWrapper.logExcludePoorDevice(4, "GrouponDataParserTask", StringBuilderCache.release(sb));
            if (nearbyC2HomepageDitoResponse != null) {
                statusCode = nearbyC2HomepageDitoResponse.getStatusCode();
            } else {
                statusCode = -1;
            }
            ApiServerException apiServerException = new ApiServerException(statusCode);
            if (nearbyC2HomepageDitoResponse != null && (strLIZIZ = nearbyC2HomepageDitoResponse.getStatusMsg()) == null) {
                strLIZIZ = nearbyC2HomepageDitoResponse.getErrorMsg();
            }
            apiServerException.setErrorMsg(strLIZIZ);
            throw apiServerException;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? c973460bKX = new C973460bKX();
        HomepageRefreshParams homepageRefreshParams = c975700bO9.LIZ;
        c973460bKX.d = homepageRefreshParams;
        c973460bKX.b = homepageRefreshParams.getRefreshEvent();
        c973460bKX.u = nearbyC2HomepageDitoResponse.getLogExtra();
        c973460bKX.v = nearbyC2HomepageDitoResponse.getLogPb();
        c973460bKX.w = nearbyC2HomepageDitoResponse.getStatusCode();
        objectRef.element = c973460bKX;
        this.LJI.LIZIZ(nearbyC2HomepageDitoResponse.getDitoPage(), new InterfaceC973830bL8() { // from class: X.0bLb
            @Override // X.InterfaceC973830bL8
            public final void LIZ(C973690bKu c973690bKu2, C320280CaF c320280CaF) {
                String strLJIIJ;
                C973810bL6 c973810bL6LIZIZ;
                int iIntValue;
                C972460bIv c972460bIv2 = c972460bIv;
                if (c972460bIv2 != null) {
                    C972460bIv.LIZ(c972460bIv2, "parseDitoResponse");
                }
                if (c320280CaF != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parse failed ");
                    sb2.append(c320280CaF);
                    CrashlyticsWrapper.log("GrouponDataParserTask", StringBuilderCache.release(sb2));
                    Integer numLIZ = c320280CaF.LIZ();
                    if (numLIZ != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    String strLIZIZ2 = c320280CaF.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    throw new HomepageRuntimeException(iIntValue, strLIZIZ2);
                }
                Log log = Log.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("parse success [");
                if (c973690bKu2 != null && (c973810bL6LIZIZ = c973690bKu2.LIZIZ()) != null) {
                    strLJIIJ = c973810bL6LIZIZ.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                sb3.append(strLJIIJ);
                sb3.append(']');
                log.d("GrouponDataParserTask", StringBuilderCache.release(sb3));
                if (c973690bKu2 != null) {
                    final GrouponHomePageRepository grouponHomePageRepository = this;
                    final NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter = grouponHomePageRepository.LJII;
                    C973690bKu c973690bKu3 = c973690bKu;
                    final C972460bIv c972460bIv3 = c972460bIv;
                    final C975700bO9 c975700bO92 = c975700bO9;
                    final Ref.ObjectRef<C973460bKX> objectRef2 = objectRef;
                    nearbyC2GrouponDataAdapter.LJ(c973690bKu3, c973690bKu2, new InterfaceC973820bL7() { // from class: X.0bLc
                        @Override // X.InterfaceC973820bL7
                        public final void LIZ(C973690bKu c973690bKu4, C320280CaF c320280CaF2) {
                            String strLJIIJ2;
                            C973810bL6 c973810bL6LIZIZ2;
                            C972460bIv c972460bIv4 = c972460bIv3;
                            if (c972460bIv4 != null) {
                                C972460bIv.LIZ(c972460bIv4, "mergeModel");
                            }
                            int iIntValue2 = -1;
                            if (c320280CaF2 != null) {
                                Log log2 = Log.INSTANCE;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("merge failed ");
                                sb4.append(c320280CaF2);
                                log2.d("GrouponDataParserTask", StringBuilderCache.release(sb4));
                                Integer numLIZ2 = c320280CaF2.LIZ();
                                if (numLIZ2 != null) {
                                    iIntValue2 = numLIZ2.intValue();
                                }
                                String strLIZIZ3 = c320280CaF2.LIZIZ();
                                if (strLIZIZ3 == null) {
                                    strLIZIZ3 = "";
                                }
                                throw new HomepageRuntimeException(iIntValue2, strLIZIZ3);
                            }
                            Log log3 = Log.INSTANCE;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("merge success [");
                            if (c973690bKu4 != null && (c973810bL6LIZIZ2 = c973690bKu4.LIZIZ()) != null) {
                                strLJIIJ2 = c973810bL6LIZIZ2.LJIIJ();
                            } else {
                                strLJIIJ2 = null;
                            }
                            sb5.append(strLJIIJ2);
                            sb5.append(']');
                            log3.d("GrouponDataParserTask", StringBuilderCache.release(sb5));
                            if (c973690bKu4 != null) {
                                grouponHomePageRepository.LJ = c973690bKu4;
                                try {
                                    C972460bIv c972460bIv5 = c972460bIv3;
                                    if (c972460bIv5 != null) {
                                        C972460bIv.LIZ(c972460bIv5, "buildHomepageStructFromModel_start");
                                    }
                                    nearbyC2GrouponDataAdapter.LIZ(c973690bKu4, c975700bO92, grouponHomePageRepository.LIZ, objectRef2.element, c972460bIv3);
                                    C972460bIv c972460bIv6 = c972460bIv3;
                                    if (c972460bIv6 != null) {
                                        C972460bIv.LIZ(c972460bIv6, "buildHomepageStructFromModel_end");
                                        return;
                                    }
                                    return;
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.vie1.GrouponHomePageRepository$handleDitoRspToStruct$2$1$1", "onMergeFinish", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    throw new HomepageRuntimeException(-1, String.valueOf(e.getMessage()));
                                }
                            }
                            "Required value was null.".toString();
                            throw new IllegalStateException("Required value was null.");
                        }
                    });
                    return;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        });
        C973460bKX c973460bKX2 = (C973460bKX) objectRef.element;
        Map<Integer, NearbyC2FeedData<NearbyC2CardData>> map = c973460bKX2.l;
        if (map != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo = c973460bKX2.s;
            if (nearbyC2HomepageInfo != null) {
                numValueOf = Integer.valueOf(nearbyC2HomepageInfo.getCurrentFeedTab());
            } else {
                numValueOf = null;
            }
            NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData = map.get(numValueOf);
            if (nearbyC2FeedData != null && (cardList = nearbyC2FeedData.getCardList()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = cardList.iterator();
                while (it.hasNext()) {
                    Aweme aweme = ((NearbyC2CardData) it.next()).getAweme();
                    if (aweme != null) {
                        arrayList.add(aweme);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (mutableList != null) {
                    LogPbBean logPb = nearbyC2HomepageDitoResponse.getLogPb();
                    if (logPb != null && (imprId = logPb.getImprId()) != null) {
                        strLIZIZ = imprId;
                    } else {
                        Extra logExtra = nearbyC2HomepageDitoResponse.getLogExtra();
                        if (logExtra != null) {
                            strLIZIZ = logExtra.LIZIZ();
                        }
                    }
                    C1972707hK.LIZ.LJII(nearbyC2HomepageDitoResponse.getLogPb(), strLIZIZ);
                    NearbyExtensionUtils.LIZ.getClass();
                    NearbyExtensionUtils.LJIILLIIL(strLIZIZ, mutableList);
                }
            }
        }
        return (C973460bKX) objectRef.element;
    }

    public final Object LJIIIZ(final C975700bO9 c975700bO9, final C976460bPN c976460bPN, final C972460bIv c972460bIv, Continuation continuation) {
        String strLJFF;
        NearbyC2PrefetchType nearbyC2PrefetchType;
        NearbyC2PrefetchType nearbyC2PrefetchType2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageRefresh");
        }
        C972560bJ5.LIZ("homepageRefresh", c975700bO9.LIZ(this.LIZ));
        this.LJFF = System.currentTimeMillis();
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LJJJJLL(this.LJFF);
        }
        HomepageBaseRepository.LIZJ(c975700bO9, c976460bPN);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(80), 16));
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Map<String, String> mapLIZIZ = HomepageBaseRepository.LIZIZ();
        Map<String, Object> mapLIZ2 = c975700bO9.LIZ(this.LIZ);
        C975910bOU c975910bOU = c975700bO9.LIZLLL;
        if (c975910bOU != null) {
            strLJFF = c975910bOU.LJFF();
        } else {
            strLJFF = null;
        }
        C973600bKl c973600bKl = c975700bO9.LJFF;
        if (c973600bKl != null) {
            nearbyC2PrefetchType = c973600bKl.LJII;
        } else {
            nearbyC2PrefetchType = null;
        }
        if (GrouponRefreshRefactorExp.LIZJ().LIZJ() && (nearbyC2PrefetchType == (nearbyC2PrefetchType2 = NearbyC2PrefetchType.CHECK) || nearbyC2PrefetchType == NearbyC2PrefetchType.PREFETCH)) {
            C02J0 c02j0 = C02J0.LIZ;
            synchronized (c02j0) {
                C02J1 c02j1 = new C02J1(mapLIZ2, mapLIZ, nearbyC2PrefetchType);
                if (strLJFF == null) {
                    c02j0.LIZJ(c02j1, "sessionId is null");
                } else if (c975700bO9.LJFF.LIZIZ == RefreshType.INIT) {
                    HashMap<String, C02J1> map = C02J0.LIZIZ;
                    C02J1 c02j12 = map.get(strLJFF);
                    if (c02j12 != null) {
                        if (nearbyC2PrefetchType == nearbyC2PrefetchType2) {
                            if (c02j0.LIZ(c02j1, c02j12)) {
                                if (c972460bIv != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("QNearbyRequester_");
                                    sb.append("参数校验通过");
                                    C972460bIv.LIZ(c972460bIv, StringBuilderCache.release(sb));
                                }
                                throw new NearbyC2RequesterCheckException(nearbyC2PrefetchType, "参数校验通过");
                            }
                            c02j12.LIZLLL = true;
                            if (c972460bIv != null) {
                                C972460bIv.LIZ(c972460bIv, "QNearbyRequester_参数校验失败");
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("QNearbyRequester_check false old: ");
                            sb2.append(c02j12);
                            sb2.append(" new: ");
                            sb2.append(c02j1);
                            C972560bJ5.LIZ(StringBuilderCache.release(sb2), null);
                        } else {
                            if (c972460bIv != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("QNearbyRequester_");
                                sb3.append("提前请求被滞后");
                                C972460bIv.LIZ(c972460bIv, StringBuilderCache.release(sb3));
                            }
                            c02j0.LIZJ(c02j1, "提前请求被滞后");
                            throw new NearbyC2RequesterCheckException(nearbyC2PrefetchType, "提前请求被滞后");
                        }
                    } else {
                        if (c972460bIv != null) {
                            C972460bIv.LIZ(c972460bIv, "QNearbyRequester_prefetch");
                        }
                        map.put(strLJFF, c02j1);
                    }
                }
            }
        }
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageRefresh_request");
        }
        Observable<NearbyC2HomepageDitoResponse> observableRefreshHomepage = this.LIZLLL.refreshHomepage(mapLIZ2, mapLIZ, mapLIZIZ);
        final NearbyC2PrefetchType nearbyC2PrefetchType3 = nearbyC2PrefetchType;
        final String str = strLJFF;
        final boolean z = false;
        C03WC.LIZ(observableRefreshHomepage.map(new AFunctionS456S0100000_23(new Function1<NearbyC2HomepageDitoResponse, C973460bKX>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository$homepageRefresh$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C973460bKX invoke(NearbyC2HomepageDitoResponse nearbyC2HomepageDitoResponse) {
                String serverLatency;
                String strLIZIZ;
                NearbyC2PrefetchType nearbyC2PrefetchType4;
                NearbyC2HomepageDitoResponse it = nearbyC2HomepageDitoResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                C972460bIv c972460bIv2 = c972460bIv;
                if (c972460bIv2 != null) {
                    C972460bIv.LIZ(c972460bIv2, "homepageRefresh_response");
                }
                C02J0 c02j02 = C02J0.LIZ;
                C02J1 c02j13 = C02J0.LIZIZ.get(str);
                String imprId = null;
                if (GrouponRefreshRefactorExp.LIZJ().LIZJ()) {
                    NearbyC2PrefetchType nearbyC2PrefetchType5 = nearbyC2PrefetchType3;
                    NearbyC2PrefetchType nearbyC2PrefetchType6 = NearbyC2PrefetchType.PREFETCH;
                    if (nearbyC2PrefetchType5 == nearbyC2PrefetchType6) {
                        if (c02j13 != null) {
                            nearbyC2PrefetchType4 = c02j13.LIZJ;
                        } else {
                            nearbyC2PrefetchType4 = null;
                        }
                        if (nearbyC2PrefetchType4 == nearbyC2PrefetchType6 && c02j13.LIZLLL) {
                            C972460bIv c972460bIv3 = c972460bIv;
                            if (c972460bIv3 != null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("QNearbyRequester_");
                                sb4.append("参数校验失败，打断预请求更新数据");
                                C972460bIv.LIZ(c972460bIv3, StringBuilderCache.release(sb4));
                            }
                            c02j02.LIZJ(c02j13, "参数校验失败，打断预请求更新数据");
                            throw new NearbyC2RequesterCheckException(c02j13.LIZJ, "参数校验失败，打断预请求更新数据");
                        }
                    }
                }
                C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(this.LIZ);
                if (nearbyC2FmpManagerLIZIZ2 != null) {
                    NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = this.LIZJ;
                    nearbyC2FmpManagerLIZIZ2.LJJJJL(nearbyConnectMonitorInterceptor.b, nearbyConnectMonitorInterceptor.c);
                }
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ3 = C973550bKg.LIZIZ(this.LIZ);
                if (nearbyC2FmpManagerLIZIZ3 != null) {
                    nearbyC2FmpManagerLIZIZ3.LJJIL();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                c976460bPN.LJII = jCurrentTimeMillis;
                C972460bIv c972460bIv4 = c972460bIv;
                if (c972460bIv4 != null) {
                    C972460bIv.LIZ(c972460bIv4, "handleDitoRspToStruct_start");
                }
                C973460bKX c973460bKXLJI = this.LJI(c975700bO9, null, it, c972460bIv);
                c976460bPN.LJIIIIZZ = System.currentTimeMillis();
                C972460bIv c972460bIv5 = c972460bIv;
                if (c972460bIv5 != null) {
                    C972460bIv.LIZ(c972460bIv5, "handleDitoRspToStruct_end");
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ4 = C973550bKg.LIZIZ(this.LIZ);
                if (nearbyC2FmpManagerLIZIZ4 != null) {
                    nearbyC2FmpManagerLIZIZ4.LJJIJLIJ();
                }
                if (!c975700bO9.LIZIZ.isColdStart()) {
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ5 = C973550bKg.LIZIZ(this.LIZ);
                    if (nearbyC2FmpManagerLIZIZ5 != null) {
                        nearbyC2FmpManagerLIZIZ5.LJJJI(false);
                    }
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ6 = C973550bKg.LIZIZ(this.LIZ);
                    if (nearbyC2FmpManagerLIZIZ6 != null) {
                        NearbyC2HomepageInfo nearbyC2HomepageInfo = c973460bKXLJI.s;
                        if (nearbyC2HomepageInfo != null) {
                            serverLatency = nearbyC2HomepageInfo.getServerLatency();
                        } else {
                            serverLatency = null;
                        }
                        Extra extra = c973460bKXLJI.u;
                        if (extra != null && (strLIZIZ = extra.LIZIZ()) != null) {
                            imprId = strLIZIZ;
                        } else {
                            LogPbBean logPbBean = c973460bKXLJI.v;
                            if (logPbBean != null) {
                                imprId = logPbBean.getImprId();
                            }
                        }
                        nearbyC2FmpManagerLIZIZ6.LJJIJIL(serverLatency, imprId, false);
                    }
                }
                c973460bKXLJI.x = jCurrentTimeMillis2;
                CancellableContinuation<C973460bKX> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(c973460bKXLJI);
                cancellableContinuation.resumeWith(c973460bKXLJI);
                C972460bIv c972460bIv6 = c972460bIv;
                if (c972460bIv6 != null) {
                    C972460bIv.LIZ(c972460bIv6, "homepageRefresh_resume");
                }
                return c973460bKXLJI;
            }
        }, 2)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS26S0310000_23(this, c975700bO9, c976460bPN, false, 0), 16), new AConsumerS110S0100000_23((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository$homepageRefresh$2$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                C972460bIv c972460bIv2 = c972460bIv;
                if (c972460bIv2 != null) {
                    C972460bIv.LIZ(c972460bIv2, "homepageRefresh_fail");
                }
                GrouponTag grouponTag = GrouponTag.HOMEPAGE_REFRESH;
                Intrinsics.checkNotNull(th2);
                GrouponLog.LIZ(grouponTag, "homepageRefresh fail", th2);
                this.LJII(c975700bO9, c976460bPN, null, th2);
                if (z) {
                    c976460bPN.report();
                }
                if (th2 instanceof NearbyC2RequesterCheckException) {
                    CancellableContinuation.DefaultImpls.cancel$default(cancellableContinuationImpl, null, 1, null);
                } else {
                    CrashlyticsWrapper.log(android.util.Log.getStackTraceString(th2));
                    GrouponHomePageRepository grouponHomePageRepository = this;
                    C975700bO9 c975700bO92 = c975700bO9;
                    C976460bPN c976460bPN2 = c976460bPN;
                    grouponHomePageRepository.getClass();
                    C973460bKX c973460bKXLJFF = GrouponHomePageRepository.LJFF(c975700bO92, false, false, c976460bPN2);
                    C972460bIv c972460bIv3 = c972460bIv;
                    if (c972460bIv3 != null) {
                        C972460bIv.LIZ(c972460bIv3, "homepageRefresh_resume");
                    }
                    CancellableContinuation<C973460bKX> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(c973460bKXLJFF);
                    cancellableContinuation.resumeWith(c973460bKXLJFF);
                }
                return Unit.INSTANCE;
            }
        }, 16)), this.LJIIIIZZ);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List<? extends com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData>] */
    public final void LJII(C975700bO9 params, C976460bPN event, C973460bKX c973460bKX, Throwable th) {
        String strLIZ;
        List<? extends NearbyC2CardData> list;
        Map<Integer, NearbyC2FeedData<NearbyC2CardData>> map;
        Integer numValueOf;
        Collection cardList;
        ?? arrayList;
        List list2;
        int size;
        List list3;
        int size2;
        int size3;
        String string;
        String string2;
        String string3;
        String string4;
        FeedTabConfig feedTabConfig;
        List<FeedTabInfo> tabInfoList;
        FeedTabConfig feedTabConfig2;
        List<FeedTabInfo> tabInfoList2;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ;
        Collection cardList2;
        int awemeType;
        int cardType;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ2;
        Collection cardList3;
        Integer numValueOf2;
        C978060bRx controlInfo;
        int iLJ;
        C978060bRx controlInfo2;
        int iLIZLLL;
        Integer numValueOf3;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ3;
        List cardList4;
        String imprId;
        String serverLatency;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.LIZ);
        Integer numValueOf4 = null;
        if (nearbyEnterStatusHelperLIZ != null) {
            strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
        } else {
            strLIZ = null;
        }
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        event.LIZIZ("enter_from", strLIZ, NearbyMonitorParameterType.METRIC);
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(this.LIZ);
        if (nearbyEnterStatusHelperLIZ2 != null && (strLIZIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ()) != null) {
            str = strLIZIZ;
        }
        event.LIZIZ("enter_method", str, NearbyMonitorParameterType.METRIC);
        event.LJI = System.currentTimeMillis();
        this.LIZJ.getClass();
        event.LIZLLL(this.LIZJ.a, NearbyMonitorParameterType.CATEGORY);
        String str2 = ProfileManager.VERSION;
        if (c973460bKX != null) {
            event.LIZIZ("status_code", String.valueOf(c973460bKX.w), NearbyMonitorParameterType.METRIC);
            event.LIZIZ("result", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
            Extra extra = c973460bKX.u;
            if (extra == null || (imprId = extra.LIZIZ()) == null) {
                LogPbBean logPbBean = c973460bKX.v;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
            }
            event.LIZIZ("request_id", imprId, NearbyMonitorParameterType.METRIC);
            NearbyC2HomepageInfo nearbyC2HomepageInfo = c973460bKX.s;
            if (nearbyC2HomepageInfo != null) {
                serverLatency = nearbyC2HomepageInfo.getServerLatency();
            } else {
                serverLatency = null;
            }
            event.LJ(serverLatency);
        } else {
            event.LIZIZ("result", "0", NearbyMonitorParameterType.METRIC);
        }
        NearbyExtensionUtils.LIZ.getClass();
        event.LIZIZ("error_code", String.valueOf(NearbyExtensionUtils.LJII(th)), NearbyMonitorParameterType.METRIC);
        event.LIZIZ("error_msg", NearbyExtensionUtils.LJIIIIZZ(th), NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null) {
            list = c973460bKX.i;
        } else {
            list = null;
        }
        int size4 = 0;
        if (list != null && !list.isEmpty()) {
            if (c973460bKX != null) {
                arrayList = c973460bKX.i;
                list2 = arrayList;
                if (arrayList != 0) {
                    size = arrayList.size();
                    list3 = arrayList;
                }
            } else {
                list2 = null;
            }
            size = 0;
            list3 = list2;
        } else {
            if (c973460bKX != null && (map = c973460bKX.l) != null) {
                NearbyC2HomepageInfo nearbyC2HomepageInfo2 = c973460bKX.s;
                if (nearbyC2HomepageInfo2 != null) {
                    numValueOf = Integer.valueOf(nearbyC2HomepageInfo2.getCurrentFeedTab());
                } else {
                    numValueOf = null;
                }
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData = map.get(numValueOf);
                if (nearbyC2FeedData != null && (cardList = nearbyC2FeedData.getCardList()) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : cardList) {
                        if (Intrinsics.areEqual(((NearbyC2CardData) obj).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                            arrayList.add(obj);
                        }
                    }
                    size = arrayList.size();
                    list3 = arrayList;
                }
            }
            list2 = null;
            size = 0;
            list3 = list2;
        }
        event.LIZIZ("diamond_card_count", String.valueOf(size), NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null && (nearbyC2FeedDataLIZ3 = C973480bKZ.LIZ(c973460bKX)) != null && (cardList4 = nearbyC2FeedDataLIZ3.getCardList()) != null) {
            size2 = cardList4.size();
        } else {
            size2 = 0;
        }
        if (list3 != null) {
            size3 = list3.size();
        } else {
            size3 = 0;
        }
        event.LIZIZ("feed_card_count", String.valueOf(size2 - size3), NearbyMonitorParameterType.METRIC);
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                NearbyC2DynamicCard nearbyC2DynamicCard = ((NearbyC2CardData) it.next()).getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard != null && (numValueOf3 = Integer.valueOf(nearbyC2DynamicCard.getCardType())) != null) {
                    arrayList2.add(numValueOf3);
                }
            }
            string = arrayList2.toString();
        } else {
            string = null;
        }
        event.LIZIZ("diamond_card_list", string, NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo3 = c973460bKX.s;
            if (nearbyC2HomepageInfo3 != null && (controlInfo2 = nearbyC2HomepageInfo3.getControlInfo()) != null && (iLIZLLL = controlInfo2.LIZLLL()) >= 0) {
                event.LIZIZ("top_card_index", String.valueOf(iLIZLLL), NearbyMonitorParameterType.METRIC);
            }
            NearbyC2HomepageInfo nearbyC2HomepageInfo4 = c973460bKX.s;
            if (nearbyC2HomepageInfo4 != null && (controlInfo = nearbyC2HomepageInfo4.getControlInfo()) != null && (iLJ = controlInfo.LJ()) > 0) {
                event.LIZIZ("top_card_type", String.valueOf(iLJ), NearbyMonitorParameterType.METRIC);
            }
        }
        NearbyMallStateManager nearbyMallStateManager = NearbyMallStateManager.LIZ;
        if (!NearbyMallStateManager.LJ()) {
            str2 = "0";
        }
        event.LIZIZ("mall_state", str2, NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null && (nearbyC2FeedDataLIZ2 = C973480bKZ.LIZ(c973460bKX)) != null && (cardList3 = nearbyC2FeedDataLIZ2.getCardList()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : cardList3) {
                if (Intrinsics.areEqual(((NearbyC2CardData) obj2).getCardSubType(), NearbyC2CardSubType.FeedLynxCard.getSubType())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                NearbyC2DynamicCard nearbyC2DynamicCard2 = ((NearbyC2CardData) it2.next()).getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard2 != null && (numValueOf2 = Integer.valueOf(nearbyC2DynamicCard2.getCardType())) != null) {
                    arrayList4.add(numValueOf2);
                }
            }
            string2 = arrayList4.toString();
        } else {
            string2 = null;
        }
        event.LIZIZ("feed_lynx_list", string2, NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null && (nearbyC2FeedDataLIZ = C973480bKZ.LIZ(c973460bKX)) != null && (cardList2 = nearbyC2FeedDataLIZ.getCardList()) != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : cardList2) {
                if (!Intrinsics.areEqual(((NearbyC2CardData) obj3).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                    arrayList5.add(obj3);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it3.next();
                NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard3 != null) {
                    cardType = nearbyC2DynamicCard3.getCardType();
                } else {
                    Aweme aweme = nearbyC2CardData.getAweme();
                    if (aweme != null) {
                        awemeType = aweme.getAwemeType();
                    } else {
                        awemeType = 0;
                    }
                    cardType = awemeType + 1000;
                }
                arrayList6.add(Integer.valueOf(cardType));
            }
            string3 = arrayList6.toString();
        } else {
            string3 = null;
        }
        event.LIZIZ("feed_card_list", string3, NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null && (feedTabConfig2 = c973460bKX.k) != null && (tabInfoList2 = feedTabConfig2.getTabInfoList()) != null) {
            size4 = tabInfoList2.size();
        }
        event.LIZIZ("multi_tab_count", String.valueOf(size4), NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null && (feedTabConfig = c973460bKX.k) != null && (tabInfoList = feedTabConfig.getTabInfoList()) != null) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it4 = tabInfoList.iterator();
            while (it4.hasNext()) {
                arrayList7.add(Integer.valueOf(((FeedTabInfo) it4.next()).getTabId()));
            }
            string4 = arrayList7.toString();
        } else {
            string4 = null;
        }
        event.LIZIZ("multi_tab_list", string4, NearbyMonitorParameterType.METRIC);
        event.LIZIZ("request_type", "response", NearbyMonitorParameterType.METRIC);
        if (c973460bKX != null) {
            numValueOf4 = Integer.valueOf(C973480bKZ.LIZIZ(c973460bKX));
        }
        event.LIZIZ("feed_card_count", String.valueOf(numValueOf4), NearbyMonitorParameterType.METRIC);
        event.report();
    }
}
