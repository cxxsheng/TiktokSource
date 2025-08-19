package com.bytedance.locallife.aweme.groupon.container.impl.viewmodel;

import X.C02J0;
import X.C02J1;
import X.C1972707hK;
import X.C972830bJW;
import X.C973550bKg;
import X.C973600bKl;
import X.C973690bKu;
import X.C975700bO9;
import X.C975750bOE;
import X.C975910bOU;
import X.C976460bPN;
import X.C976620bPd;
import X.C976630bPe;
import X.C978060bRx;
import X.InterfaceC973830bL8;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.os.Looper;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRuntimeException;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageDitoResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RequesterCheckException;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRepository;
import com.bytedance.locallife.model.response.exceptions.ApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RequestThreadOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Observable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS26S0310000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class NearbyC2HomepageRepository extends HomepageBaseRepository {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2HomepageRepository(NearbyPageType pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse] */
    public final NearbyC2HomepageResponse LJFF(final C975700bO9 c975700bO9, final C973690bKu c973690bKu, final NearbyC2HomepageDitoResponse nearbyC2HomepageDitoResponse) {
        boolean z;
        Map<Integer, ? extends List<C976630bPe>> map;
        Integer numValueOf;
        String imprId;
        Integer numValueOf2;
        int statusCode;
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
        objectRef.element = new NearbyC2HomepageResponse();
        this.LJI.LIZIZ(nearbyC2HomepageDitoResponse.getDitoPage(), new InterfaceC973830bL8() { // from class: X.0bLe
            @Override // X.InterfaceC973830bL8
            public final void LIZ(C973690bKu c973690bKu2, C320280CaF c320280CaF) {
                String strLJIIJ;
                C973810bL6 c973810bL6LIZIZ;
                int iIntValue;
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
                    final NearbyC2HomepageRepository nearbyC2HomepageRepository = this.LIZ;
                    final NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter = nearbyC2HomepageRepository.LJII;
                    C973690bKu c973690bKu3 = c973690bKu;
                    final Ref.ObjectRef<NearbyC2HomepageResponse> objectRef2 = objectRef;
                    final C975700bO9 c975700bO92 = c975700bO9;
                    final NearbyC2HomepageDitoResponse nearbyC2HomepageDitoResponse2 = nearbyC2HomepageDitoResponse;
                    nearbyC2GrouponDataAdapter.LJ(c973690bKu3, c973690bKu2, new InterfaceC973820bL7() { // from class: X.0bLd
                        /* JADX WARN: Type inference failed for: r2v3, types: [T, com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse, com.ss.android.ugc.aweme.base.api.BaseResponse] */
                        @Override // X.InterfaceC973820bL7
                        public final void LIZ(C973690bKu c973690bKu4, C320280CaF c320280CaF2) {
                            String strLJIIJ2;
                            C973810bL6 c973810bL6LIZIZ2;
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
                                NearbyC2HomepageRepository nearbyC2HomepageRepository2 = nearbyC2HomepageRepository;
                                nearbyC2HomepageRepository2.LJ = c973690bKu4;
                                try {
                                    Ref.ObjectRef<NearbyC2HomepageResponse> objectRef3 = objectRef2;
                                    ?? LIZLLL = nearbyC2GrouponDataAdapter.LIZLLL(c973690bKu4, c975700bO92, nearbyC2HomepageRepository2.LIZ);
                                    NearbyC2HomepageDitoResponse nearbyC2HomepageDitoResponse3 = nearbyC2HomepageDitoResponse2;
                                    LIZLLL.b = nearbyC2HomepageDitoResponse3.getLogExtra();
                                    LIZLLL.c = nearbyC2HomepageDitoResponse3.getLogPb();
                                    LIZLLL.status_code = nearbyC2HomepageDitoResponse3.getStatusCode();
                                    objectRef3.element = LIZLLL;
                                    nearbyC2HomepageRepository.getClass();
                                    return;
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.vie1.NearbyC2HomepageRepository$handleHomepageDitoResponse$2$1$1", "onMergeFinish", "java/lang/InterruptedException", ProfileManager.VERSION);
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
        NearbyC2HomepageResponse nearbyC2HomepageResponse = (NearbyC2HomepageResponse) objectRef.element;
        if (nearbyC2HomepageResponse != null && (map = nearbyC2HomepageResponse.j) != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo = nearbyC2HomepageResponse.p;
            if (nearbyC2HomepageInfo != null) {
                numValueOf = Integer.valueOf(nearbyC2HomepageInfo.getCurrentFeedTab());
            } else {
                numValueOf = null;
            }
            List<C976630bPe> list = map.get(numValueOf);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Aweme awemeLIZ = ((C976630bPe) it.next()).LIZ();
                    if (awemeLIZ != null) {
                        arrayList.add(awemeLIZ);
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
        return (NearbyC2HomepageResponse) objectRef.element;
    }

    public final Observable<NearbyC2HomepageResponse> LJII(final C975700bO9 params, final C976460bPN requestMonitorEvent, boolean z) {
        final String strLJFF;
        NearbyC2PrefetchType nearbyC2PrefetchType;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestMonitorEvent, "requestMonitorEvent");
        this.LJFF = System.currentTimeMillis();
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LJJJJLL(this.LJFF);
        }
        HomepageBaseRepository.LIZJ(params, requestMonitorEvent);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(83), 17));
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Map<String, String> mapLIZIZ = HomepageBaseRepository.LIZIZ();
        Map<String, Object> mapLIZ2 = params.LIZ(this.LIZ);
        C975910bOU c975910bOU = params.LIZLLL;
        final NearbyC2PrefetchType nearbyC2PrefetchType2 = null;
        if (c975910bOU != null) {
            strLJFF = c975910bOU.LJFF();
        } else {
            strLJFF = null;
        }
        C973600bKl c973600bKl = params.LJFF;
        if (c973600bKl != null) {
            nearbyC2PrefetchType2 = c973600bKl.LJII;
        }
        if (NearbyC2PreHomepageApiExp.LIZ() && (nearbyC2PrefetchType2 == (nearbyC2PrefetchType = NearbyC2PrefetchType.CHECK) || nearbyC2PrefetchType2 == NearbyC2PrefetchType.PREFETCH)) {
            C02J0 c02j0 = C02J0.LIZ;
            synchronized (c02j0) {
                C02J1 c02j1 = new C02J1(mapLIZ2, mapLIZ, nearbyC2PrefetchType2);
                if (strLJFF == null) {
                    c02j0.LIZJ(c02j1, "sessionId is null");
                } else if (params.LJFF.LIZIZ == RefreshType.INIT) {
                    HashMap<String, C02J1> map = C02J0.LIZIZ;
                    C02J1 c02j12 = map.get(strLJFF);
                    if (c02j12 != null) {
                        if (nearbyC2PrefetchType2 == nearbyC2PrefetchType) {
                            if (!c02j0.LIZ(c02j1, c02j12)) {
                                c02j12.LIZLLL = true;
                                Log.INSTANCE.d("QNearbyRequester", "参数校验失败");
                            } else {
                                Log.INSTANCE.d("QNearbyRequester", "参数校验通过");
                                throw new NearbyC2RequesterCheckException(nearbyC2PrefetchType2, "参数校验通过");
                            }
                        } else {
                            Log.INSTANCE.d("QNearbyRequester", "提前请求被滞后");
                            c02j0.LIZJ(c02j1, "提前请求被滞后");
                            throw new NearbyC2RequesterCheckException(nearbyC2PrefetchType2, "提前请求被滞后");
                        }
                    } else {
                        map.put(strLJFF, c02j1);
                    }
                }
            }
        }
        Observable<NearbyC2HomepageDitoResponse> refreshHomepage = this.LIZLLL.refreshHomepage(mapLIZ2, mapLIZ, mapLIZIZ);
        Intrinsics.checkNotNullParameter(refreshHomepage, "refreshHomepage");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            refreshHomepage = refreshHomepage.subscribeOn(Schedulers.io());
            Intrinsics.checkNotNull(refreshHomepage);
        } else if (!((Boolean) NearbyC2RequestThreadOptExperiment.LIZ.getValue()).booleanValue()) {
            refreshHomepage = refreshHomepage.subscribeOn(Schedulers.io());
            Intrinsics.checkNotNull(refreshHomepage);
        }
        Observable<NearbyC2HomepageResponse> observableDoOnError = refreshHomepage.map(new AFunctionS456S0100000_23(new Function1<NearbyC2HomepageDitoResponse, NearbyC2HomepageResponse>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRepository$homepageRefresh$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ NearbyC2HomepageResponse invoke(NearbyC2HomepageDitoResponse nearbyC2HomepageDitoResponse) {
                String serverLatency;
                String strLIZIZ;
                NearbyC2PrefetchType nearbyC2PrefetchType3;
                NearbyC2HomepageDitoResponse it = nearbyC2HomepageDitoResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                C02J0 c02j02 = C02J0.LIZ;
                C02J1 c02j13 = C02J0.LIZIZ.get(strLJFF);
                String imprId = null;
                if (NearbyC2PreHomepageApiExp.LIZ()) {
                    NearbyC2PrefetchType nearbyC2PrefetchType4 = nearbyC2PrefetchType2;
                    NearbyC2PrefetchType nearbyC2PrefetchType5 = NearbyC2PrefetchType.PREFETCH;
                    if (nearbyC2PrefetchType4 == nearbyC2PrefetchType5) {
                        if (c02j13 != null) {
                            nearbyC2PrefetchType3 = c02j13.LIZJ;
                        } else {
                            nearbyC2PrefetchType3 = null;
                        }
                        if (nearbyC2PrefetchType3 == nearbyC2PrefetchType5 && c02j13.LIZLLL) {
                            Log.INSTANCE.d("QNearbyRequester", "参数校验失败，打断预请求更新数据");
                            c02j02.LIZJ(c02j13, "参数校验失败，打断预请求更新数据");
                            throw new NearbyC2RequesterCheckException(c02j13.LIZJ, "参数校验失败，打断预请求更新数据");
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onHomepageRequestEnd refresh");
                sb.append(System.currentTimeMillis() - this.LJFF);
                CrashlyticsWrapper.log("NearbyC2HomepageRepository", StringBuilderCache.release(sb));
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
                requestMonitorEvent.LJII = jCurrentTimeMillis;
                NearbyC2HomepageResponse nearbyC2HomepageResponseLJFF = this.LJFF(params, null, it);
                requestMonitorEvent.LJIIIIZZ = System.currentTimeMillis();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ4 = C973550bKg.LIZIZ(this.LIZ);
                if (nearbyC2FmpManagerLIZIZ4 != null) {
                    nearbyC2FmpManagerLIZIZ4.LJJIJLIJ();
                }
                if (!params.LIZIZ.isColdStart()) {
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ5 = C973550bKg.LIZIZ(this.LIZ);
                    if (nearbyC2FmpManagerLIZIZ5 != null) {
                        nearbyC2FmpManagerLIZIZ5.LJJJI(false);
                    }
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ6 = C973550bKg.LIZIZ(this.LIZ);
                    if (nearbyC2FmpManagerLIZIZ6 != null) {
                        NearbyC2HomepageInfo nearbyC2HomepageInfo = nearbyC2HomepageResponseLJFF.p;
                        if (nearbyC2HomepageInfo != null) {
                            serverLatency = nearbyC2HomepageInfo.getServerLatency();
                        } else {
                            serverLatency = null;
                        }
                        Extra extra = nearbyC2HomepageResponseLJFF.b;
                        if (extra != null && (strLIZIZ = extra.LIZIZ()) != null) {
                            imprId = strLIZIZ;
                        } else {
                            LogPbBean logPbBean = nearbyC2HomepageResponseLJFF.c;
                            if (logPbBean != null) {
                                imprId = logPbBean.getImprId();
                            }
                        }
                        nearbyC2FmpManagerLIZIZ6.LJJIJIL(serverLatency, imprId, false);
                    }
                }
                nearbyC2HomepageResponseLJFF.r = jCurrentTimeMillis2;
                return nearbyC2HomepageResponseLJFF;
            }
        }, 3)).doOnNext(new AConsumerS110S0100000_23((Function1) new ALambdaS26S0310000_23(this, params, requestMonitorEvent, z, 1), 17)).doOnError(new AConsumerS110S0100000_23((Function1) new ALambdaS26S0310000_23(this, params, requestMonitorEvent, z, 2), 17));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List<X.0bPe>] */
    public final void LJI(C975700bO9 params, C976460bPN event, NearbyC2HomepageResponse nearbyC2HomepageResponse, Throwable th) {
        String strLIZ;
        List<C976630bPe> list;
        Map<Integer, ? extends List<C976630bPe>> map;
        Integer numValueOf;
        ?? arrayList;
        List list2;
        int size;
        List list3;
        int size2;
        int size3;
        String string;
        String string2;
        String string3;
        FeedTabConfig feedTabConfig;
        List<FeedTabInfo> tabInfoList;
        FeedTabConfig feedTabConfig2;
        List<FeedTabInfo> tabInfoList2;
        List<C976630bPe> listLIZIZ;
        int awemeType;
        int cardType;
        List<C976630bPe> listLIZIZ2;
        Integer numValueOf2;
        C978060bRx controlInfo;
        int iLJ;
        C978060bRx controlInfo2;
        int iLIZLLL;
        Integer numValueOf3;
        List<C976630bPe> listLIZIZ3;
        String imprId;
        String serverLatency;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.LIZ);
        String string4 = null;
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
        if (nearbyC2HomepageResponse != null) {
            event.LIZIZ("status_code", Integer.valueOf(nearbyC2HomepageResponse.status_code).toString(), NearbyMonitorParameterType.METRIC);
            event.LIZIZ("result", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
            Extra extra = nearbyC2HomepageResponse.b;
            if (extra == null || (imprId = extra.LIZIZ()) == null) {
                LogPbBean logPbBean = nearbyC2HomepageResponse.c;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
            }
            event.LIZIZ("request_id", imprId, NearbyMonitorParameterType.METRIC);
            NearbyC2HomepageInfo nearbyC2HomepageInfo = nearbyC2HomepageResponse.p;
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
        if (nearbyC2HomepageResponse != null) {
            list = nearbyC2HomepageResponse.h;
        } else {
            list = null;
        }
        int size4 = 0;
        if (list != null && !list.isEmpty()) {
            if (nearbyC2HomepageResponse != null) {
                arrayList = nearbyC2HomepageResponse.h;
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
            if (nearbyC2HomepageResponse != null && (map = nearbyC2HomepageResponse.j) != null) {
                NearbyC2HomepageInfo nearbyC2HomepageInfo2 = nearbyC2HomepageResponse.p;
                if (nearbyC2HomepageInfo2 != null) {
                    numValueOf = Integer.valueOf(nearbyC2HomepageInfo2.getCurrentFeedTab());
                } else {
                    numValueOf = null;
                }
                List<C976630bPe> list4 = map.get(numValueOf);
                if (list4 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : list4) {
                        if (Intrinsics.areEqual(((C976630bPe) obj).LJIIIZ(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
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
        if (nearbyC2HomepageResponse != null && (listLIZIZ3 = C976620bPd.LIZIZ(nearbyC2HomepageResponse)) != null) {
            size2 = listLIZIZ3.size();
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
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = ((C976630bPe) it.next()).LIZIZ();
                if (nearbyC2DynamicCardLIZIZ != null && (numValueOf3 = Integer.valueOf(nearbyC2DynamicCardLIZIZ.getCardType())) != null) {
                    arrayList2.add(numValueOf3);
                }
            }
            string = arrayList2.toString();
        } else {
            string = null;
        }
        event.LIZIZ("diamond_card_list", string, NearbyMonitorParameterType.METRIC);
        if (nearbyC2HomepageResponse != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo3 = nearbyC2HomepageResponse.p;
            if (nearbyC2HomepageInfo3 != null && (controlInfo2 = nearbyC2HomepageInfo3.getControlInfo()) != null && (iLIZLLL = controlInfo2.LIZLLL()) >= 0) {
                event.LIZIZ("top_card_index", String.valueOf(iLIZLLL), NearbyMonitorParameterType.METRIC);
            }
            NearbyC2HomepageInfo nearbyC2HomepageInfo4 = nearbyC2HomepageResponse.p;
            if (nearbyC2HomepageInfo4 != null && (controlInfo = nearbyC2HomepageInfo4.getControlInfo()) != null && (iLJ = controlInfo.LJ()) > 0) {
                event.LIZIZ("top_card_type", String.valueOf(iLJ), NearbyMonitorParameterType.METRIC);
            }
        }
        NearbyMallStateManager nearbyMallStateManager = NearbyMallStateManager.LIZ;
        if (!NearbyMallStateManager.LJ()) {
            str2 = "0";
        }
        event.LIZIZ("mall_state", str2, NearbyMonitorParameterType.METRIC);
        if (nearbyC2HomepageResponse != null && (listLIZIZ2 = C976620bPd.LIZIZ(nearbyC2HomepageResponse)) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listLIZIZ2) {
                if (Intrinsics.areEqual(((C976630bPe) obj2).LJIIIZ(), NearbyC2CardSubType.FeedLynxCard.getSubType())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ2 = ((C976630bPe) it2.next()).LIZIZ();
                if (nearbyC2DynamicCardLIZIZ2 != null && (numValueOf2 = Integer.valueOf(nearbyC2DynamicCardLIZIZ2.getCardType())) != null) {
                    arrayList4.add(numValueOf2);
                }
            }
            string2 = arrayList4.toString();
        } else {
            string2 = null;
        }
        event.LIZIZ("feed_lynx_list", string2, NearbyMonitorParameterType.METRIC);
        if (nearbyC2HomepageResponse != null && (listLIZIZ = C976620bPd.LIZIZ(nearbyC2HomepageResponse)) != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : listLIZIZ) {
                if (!Intrinsics.areEqual(((C976630bPe) obj3).LJIIIZ(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                    arrayList5.add(obj3);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                C976630bPe c976630bPe = (C976630bPe) it3.next();
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ3 = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ3 != null) {
                    cardType = nearbyC2DynamicCardLIZIZ3.getCardType();
                } else {
                    Aweme awemeLIZ = c976630bPe.LIZ();
                    if (awemeLIZ != null) {
                        awemeType = awemeLIZ.getAwemeType();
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
        if (nearbyC2HomepageResponse != null && (feedTabConfig2 = nearbyC2HomepageResponse.i) != null && (tabInfoList2 = feedTabConfig2.getTabInfoList()) != null) {
            size4 = tabInfoList2.size();
        }
        event.LIZIZ("multi_tab_count", String.valueOf(size4), NearbyMonitorParameterType.METRIC);
        if (nearbyC2HomepageResponse != null && (feedTabConfig = nearbyC2HomepageResponse.i) != null && (tabInfoList = feedTabConfig.getTabInfoList()) != null) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it4 = tabInfoList.iterator();
            while (it4.hasNext()) {
                arrayList7.add(Integer.valueOf(((FeedTabInfo) it4.next()).getTabId()));
            }
            string4 = arrayList7.toString();
        }
        event.LIZIZ("multi_tab_list", string4, NearbyMonitorParameterType.METRIC);
        event.LIZIZ("request_type", "response", NearbyMonitorParameterType.METRIC);
    }
}
