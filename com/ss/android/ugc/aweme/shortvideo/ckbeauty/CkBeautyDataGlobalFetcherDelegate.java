package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.C019N;
import X.C0GU1;
import X.C1339120kqJ;
import X.C1391640mD1;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C1G59;
import X.C700900RUn;
import X.C700940RUr;
import X.C700960RUt;
import X.C700970RUu;
import X.InterfaceC698250RKi;
import X.InterfaceC698290RKm;
import Y.AObjectS154S0100000_16;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.core.CKBeautyDataFetcher;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.property.RecordPageAddStyleBeauty;
import com.ss.android.ugc.aweme.property.ToolRecordOptiBeautyForceCache;
import com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CkBeautyDataGlobalFetcherDelegate;
import com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CkBeautyDataGlobalFetcherDelegate implements InterfaceC698290RKm {
    public static final CkBeautyDataGlobalFetcherDelegate LIZ = new CkBeautyDataGlobalFetcherDelegate();
    public static volatile FetchDataState LIZIZ;
    public static volatile Map<String, String> LIZJ;
    public static final MutableLiveData<Pair<FetchDataState, Object>> LIZLLL;
    public static final Lazy LJ;

    @Override // X.InterfaceC698290RKm
    public final void LIZ() {
    }

    static {
        FetchDataState fetchDataState = FetchDataState.NO_FETCH;
        LIZIZ = fetchDataState;
        LIZLLL = new MutableLiveData<>(new Pair(fetchDataState, null));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(488));
    }

    public static void LIZJ() {
        if (LIZIZ != FetchDataState.NO_FETCH) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger return, state=");
            sb.append(LIZIZ);
            C1G59.LJIILJJIL(c1339120kqJ, "PreFetchBeautyData", StringBuilderCache.release(sb));
            return;
        }
        LIZIZ = FetchDataState.FETCHING;
        LIZLLL.postValue(TuplesKt.to(LIZIZ, null));
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("triggerBeautyData ,thread=");
        sb2.append(ThreadMethodProxy.currentThread());
        C1G59.LJIILJJIL(c1339120kqJ2, "PreFetchBeautyData", StringBuilderCache.release(sb2));
        new CKBeautyDataFetcher(new C1391850mDM(C019N.LIZ(), RecordCKBeautyExperiment.LIZIZ().LIZ(), false, 0, false, false, false, false, true, false, ((Boolean) ToolRecordOptiBeautyForceCache.LIZ.getValue()).booleanValue(), true, true, true, true, false, true, ToolRecordUnifyDeleteEffectFile.LIZ(2), false, RecordPageAddStyleBeauty.LIZ(), ((C700940RUr) RecordPageAddStyleBeauty.LIZIZ.getValue()).LIZ(), false, null, BeautyArchitectureTransformation.LIZ(), 1715503086, 1), new C1391890mDQ(AFLambdaS314S0000000_16.get$arr$(487), new CKRecordBeautyMobImpl(null), "composer1", BeautyGsonUtils.LIZ(), null, 48), (C700970RUu) null, 12).LIZIZ(new InterfaceC698250RKi() { // from class: X.0RFC
            @Override // X.InterfaceC698250RKi
            public final void LIZIZ(Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                CkBeautyDataGlobalFetcherDelegate ckBeautyDataGlobalFetcherDelegate = CkBeautyDataGlobalFetcherDelegate.LIZ;
                CkBeautyDataGlobalFetcherDelegate.LIZJ = map;
            }

            @Override // X.InterfaceC698250RKi
            public final void onError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (CkBeautyDataGlobalFetcherDelegate.LIZIZ == FetchDataState.FETCHING) {
                    MutableLiveData<Pair<FetchDataState, Object>> mutableLiveData = CkBeautyDataGlobalFetcherDelegate.LIZLLL;
                    FetchDataState fetchDataState = FetchDataState.FETCH_ERROR;
                    mutableLiveData.postValue(TuplesKt.to(fetchDataState, msg));
                    CkBeautyDataGlobalFetcherDelegate.LIZIZ = fetchDataState;
                }
                C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onError: msg:");
                sb3.append(msg);
                sb3.append(" ，state=");
                sb3.append(CkBeautyDataGlobalFetcherDelegate.LIZIZ);
                C1G59.LJII(c1339120kqJ3, "PreFetchBeautyData", StringBuilderCache.release(sb3));
            }

            @Override // X.InterfaceC698250RKi
            public final void LIZ(C698360RKt data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (CkBeautyDataGlobalFetcherDelegate.LIZIZ == FetchDataState.FETCHING && (!data.LIZ.isEmpty())) {
                    CkBeautyDataGlobalFetcherDelegate ckBeautyDataGlobalFetcherDelegate = CkBeautyDataGlobalFetcherDelegate.LIZ;
                    C0GU1 c0gu1 = (C0GU1) CkBeautyDataGlobalFetcherDelegate.LJ.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    Iterator<T> it = data.LIZ.iterator();
                    while (it.hasNext()) {
                        for (C1391640mD1 c1391640mD1 : ((C1391680mD5) it.next()).LIZJ) {
                            if (c1391640mD1.LJIIJJI()) {
                                Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                                while (it2.hasNext()) {
                                    CkBeautyDataGlobalFetcherDelegate.LIZLLL(c0gu1, linkedHashMap2, linkedHashMap, linkedHashMap3, (C1391640mD1) it2.next());
                                }
                            } else {
                                CkBeautyDataGlobalFetcherDelegate.LIZLLL(c0gu1, linkedHashMap2, linkedHashMap, linkedHashMap3, c1391640mD1);
                            }
                        }
                    }
                    MutableLiveData<Pair<FetchDataState, Object>> mutableLiveData = CkBeautyDataGlobalFetcherDelegate.LIZLLL;
                    FetchDataState fetchDataState = FetchDataState.FETCH_SUCCESS;
                    mutableLiveData.postValue(TuplesKt.to(fetchDataState, data));
                    CkBeautyDataGlobalFetcherDelegate.LIZIZ = fetchDataState;
                }
                C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("success state=");
                sb3.append(CkBeautyDataGlobalFetcherDelegate.LIZIZ);
                C1G59.LJIILJJIL(c1339120kqJ3, "PreFetchBeautyData", StringBuilderCache.release(sb3));
            }
        });
    }

    @Override // X.InterfaceC698290RKm
    public final void LIZIZ(InterfaceC698250RKi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZLLL.observeForever(new AObjectS154S0100000_16(callback, 9));
    }

    public static final void LIZLLL(C0GU1 c0gu1, Map map, Map map2, Map map3, C1391640mD1 c1391640mD1) {
        if (C700900RUn.LIZ(c1391640mD1.LIZ.getEffectId()) >= 0) {
            C700960RUt c700960RUt = C700960RUt.LIZ;
            Effect effect = c1391640mD1.LIZ;
            c700960RUt.getClass();
            if (!C700960RUt.LIZ(c0gu1, map, map2, map3, "global", effect)) {
                return;
            }
        }
        c1391640mD1.LJIJ(4);
    }
}
