package com.bytedance.android.shopping.anchorv4.data;

import X.C0CU9;
import X.C328250Cn6;
import X.C328490CnU;
import X.C328790Cny;
import X.C328820Co1;
import X.C329060CoP;
import X.C333640Cvn;
import X.C333980CwL;
import X.C334320Cwt;
import X.C335630Cz0;
import X.C337140D3l;
import X.C337620D5h;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import android.os.Bundle;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.base.pdp.PackDataSource;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.SchemaPackRequest;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor;
import com.bytedance.android.shopping.slice.PdpSliceRegister;
import com.bytedance.android.shopping.slice.PdpSliceRegister$register$1;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4DataManager {
    public static String LJ;
    public static boolean LJFF;
    public static final AnchorV4DataManager LIZ = new AnchorV4DataManager();
    public static final C328790Cny LIZIZ = new C328790Cny();
    public static final HashMap<String, AnchorV4Repository> LIZJ = new HashMap<>();
    public static final HashMap<String, PdpPackRequestParam> LIZLLL = new HashMap<>();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(306));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(307));
    public static final HashMap<String, C329060CoP> LJIIIIZZ = new HashMap<>();
    public static final HashSet<String> LJIIIZ = new HashSet<>();
    public static final boolean LJIIJ = ECSettingKeys.getECOM_PDP_ENABLE_FIX_RESTORE();
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(305));

    static {
        PdpSliceRegister.LIZ.getClass();
        SlcOsUtils.executeOnUIThread(new PdpSliceRegister$register$1());
        if (C337140D3l.LIZIZ.LJIILJJIL() == 2) {
            C328820Co1.LIZ = PackResponseDTO.class;
        }
    }

    public static PdpPackRequestParam LJFF(String str) {
        if (str == null) {
            return null;
        }
        return LIZLLL.get(str);
    }

    public static AnchorV4Repository LJII(String str) {
        HashMap<String, AnchorV4Repository> map = LIZJ;
        AnchorV4Repository anchorV4Repository = map.get(str);
        if (anchorV4Repository == null) {
            anchorV4Repository = new AnchorV4Repository(str, LIZIZ);
            map.put(str, anchorV4Repository);
        }
        return anchorV4Repository;
    }

    public static boolean LJI(PdpPackRequestParam pdpPackRequestParam) {
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            String string = ECBaseHostService.INSTANCE.getIECSPService().getString("ec_pdp_disable_cache", "");
            if (C337620D5h.LIZJ(string)) {
                return Intrinsics.areEqual(string, ProfileManager.VERSION);
            }
        }
        if (pdpPackRequestParam == null) {
            return false;
        }
        if (pdpPackRequestParam instanceof SchemaPackRequest) {
            JSONObject clientParams = ((SchemaPackRequest) pdpPackRequestParam).getClientParams();
            if (clientParams == null || !clientParams.optBoolean("client_cache_disable")) {
                return false;
            }
        } else if (!(pdpPackRequestParam instanceof AnchorV3PromotionRequestParam) || !((AnchorV3PromotionRequestParam) pdpPackRequestParam).getClientCacheDisable()) {
            return false;
        }
        return true;
    }

    public static void LJIIJ(Object obj, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AnchorV4Repository anchorV4RepositoryLJII = LJII(sessionId);
        if (obj != null) {
            anchorV4RepositoryLJII.i = new WeakReference<>(obj);
        }
    }

    public static void LJIIL(String sessionId, C0CU9 watch) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(watch, "watch");
        AnchorV4Repository anchorV4RepositoryLJII = LJII(sessionId);
        PackResponseDTO packResponseDTO = anchorV4RepositoryLJII.d;
        if (packResponseDTO != null) {
            watch.Up0(packResponseDTO, false);
        }
        anchorV4RepositoryLJII.LJJIIJZLJL().add(watch);
    }

    public static void LIZLLL(AnchorV3PromotionRequestParam reqParam, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Observable<R> map = LJII(sessionId).LJJIII(reqParam).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(88), 6));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        SchedulerUtilKt.io2main(map).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(89), 26));
    }

    public static void LJ(PdpPackRequestParam reqParam, String extra) {
        String str;
        Object next;
        String str2;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (PdpOpenMonitor.LJFF) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIIJJI.getValue();
            Set setEntrySet = concurrentHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator it = setEntrySet.iterator();
            while (true) {
                str = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Map.Entry) next).getValue(), reqParam)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && (str2 = (String) entry.getKey()) != null) {
                concurrentHashMap.remove(str2);
                str = str2;
            }
            Lazy<Integer> lazy = PdpOpenMonitor.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishLoadingPack mapSize=");
            sb.append(concurrentHashMap.size());
            sb.append(" extra=");
            sb.append(extra);
            C328250Cn6.LIZ(StringBuilderCache.release(sb), str, false);
        }
    }

    public static void LJIIIZ(String sessionId, boolean z) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (LJIIJ) {
            boolean zContains = LJIIIZ.contains(sessionId);
            Lazy<Integer> lazy = PdpOpenMonitor.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call release fromDestroy=");
            sb.append(z);
            sb.append(" hasSavedState=");
            sb.append(zContains);
            C328250Cn6.LIZ(StringBuilderCache.release(sb), sessionId, false);
            if (!z || !zContains) {
                LIZLLL.remove(sessionId);
            }
        } else {
            LIZLLL.remove(sessionId);
        }
        if (PdpOpenMonitor.LJFF) {
            ((ConcurrentHashMap) LJIIJJI.getValue()).remove(sessionId);
        }
        AnchorV4Repository anchorV4RepositoryRemove = LIZJ.remove(sessionId);
        if (anchorV4RepositoryRemove != null) {
            anchorV4RepositoryRemove.LJJIIJ().dispose();
        }
    }

    public static void LJIIJJI(String str, String str2) {
        boolean z;
        if (PdpOpenMonitor.LJFF) {
            HashMap<String, PdpPackRequestParam> map = LIZLLL;
            PdpPackRequestParam pdpPackRequestParam = map.get(str);
            if (pdpPackRequestParam != null) {
                ((ConcurrentHashMap) LJIIJJI.getValue()).put(str, pdpPackRequestParam);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLoadingPack requestParamNotNull=");
            if (pdpPackRequestParam != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" curSize=");
            sb.append(map.size());
            sb.append(" extra=");
            sb.append(str2);
            C328250Cn6.LIZ(StringBuilderCache.release(sb), str, false);
        }
    }

    public static void LJIIIIZZ(Bundle bundle, String str, boolean z) {
        if (!LJIIJ || str == null || bundle == null) {
            return;
        }
        Lazy<Integer> lazy = PdpOpenMonitor.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onSaveInstanceState isSave=");
        sb.append(z);
        C328250Cn6.LIZ(StringBuilderCache.release(sb), str, false);
        if (z) {
            LJIIIZ.add(str);
        } else {
            LJIIIZ.remove(str);
        }
    }

    public static void LIZJ(final String sessionId, final Function1 function1, final Function2 function2, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPackByReload useChunk=");
        boolean z3 = C335630Cz0.LIZ;
        if (z3 && !LJFF) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(" forRestore=");
        sb.append(z);
        LJIIJJI(sessionId, StringBuilderCache.release(sb));
        final PdpPackRequestParam pdpPackRequestParam = LIZLLL.get(sessionId);
        if (pdpPackRequestParam != null) {
            if (z3 && !LJFF) {
                LIZ.getClass();
                LJII(sessionId).LJJII(pdpPackRequestParam, false, sessionId, new Function3<Integer, String, Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager$fetchPackByReload$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Throwable th) {
                        Function1<Throwable, Unit> function12;
                        int iIntValue = num.intValue();
                        String msg = str;
                        Throwable th2 = th;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Function2<Integer, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Integer.valueOf(iIntValue), msg);
                        }
                        if (iIntValue == 7192) {
                            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                            String str2 = sessionId;
                            anchorV4DataManager.getClass();
                            AnchorV4DataManager.LJII(str2).LJJIFFI(pdpPackRequestParam, false, function1);
                            AnchorV4DataManager.LJFF = true;
                        } else {
                            if (th2 != null && (function12 = function1) != null) {
                                function12.invoke(th2);
                            }
                            if (!ECExperiments.LJIIIZ()) {
                                ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getCurrentActivity(), C333640Cvn.LIZJ(R.string.__res_0x7f116154), true, false);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS136S1200000_7(sessionId, (String) pdpPackRequestParam, (PdpPackRequestParam) function1, (Function1<? super Throwable, Unit>) 6));
            } else {
                LIZ.getClass();
                LJII(sessionId).LJJIFFI(pdpPackRequestParam, false, function1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(AnchorV4DataManager anchorV4DataManager, final String sessionId, final PdpPackRequestParam reqParam, PDPPreloadStrategy strategy, Function1 function1, int i) {
        boolean z;
        final Function1 function12 = function1;
        if ((i & 4) != 0) {
            strategy = PDPPreloadStrategy.Companion.getDEFAULT();
        }
        if ((i & 8) != 0) {
            function12 = null;
        }
        final Function2 function2 = null;
        anchorV4DataManager.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        LJ = sessionId;
        if (!reqParam.mo332isPreload()) {
            LIZLLL.put(sessionId, reqParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPack1 useChunk=");
        boolean z2 = C335630Cz0.LIZ;
        boolean z3 = true;
        if (z2 && !LJFF) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        LJIIJJI(sessionId, StringBuilderCache.release(sb));
        C328490CnU c328490CnU = C328490CnU.LIZ;
        Boolean boolValueOf = Boolean.valueOf(LJI(reqParam));
        c328490CnU.getClass();
        final boolean zLIZ = C328490CnU.LIZ(boolValueOf);
        if (strategy.getDataSource() != PackDataSource.FORCE_NET || !ECSettingKeys.getEC_PDP_FORCE_PRELOAD_USE_PACK()) {
            z3 = false;
        }
        if (z2 && !LJFF && !z3) {
            LJII(sessionId).LJJII(reqParam, zLIZ, sessionId, new Function3<Integer, String, Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager$fetchPack$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Throwable th) throws JSONException {
                    Function1<Throwable, Unit> function13;
                    String message;
                    int iIntValue = num.intValue();
                    String msg = str;
                    Throwable th2 = th;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Function2<Integer, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(iIntValue), msg);
                    }
                    if (th2 != null && (message = th2.getMessage()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(msg);
                        sb2.append('_');
                        sb2.append(message);
                        String strRelease = StringBuilderCache.release(sb2);
                        if (strRelease != null) {
                            msg = strRelease;
                        }
                    }
                    C333980CwL.LIZJ(iIntValue, msg);
                    if (iIntValue == 7192) {
                        AnchorV4DataManager anchorV4DataManager2 = AnchorV4DataManager.LIZ;
                        String str2 = sessionId;
                        anchorV4DataManager2.getClass();
                        AnchorV4DataManager.LJII(str2).LJJIFFI(reqParam, zLIZ, function12);
                        AnchorV4DataManager.LJFF = true;
                    } else {
                        if (th2 != null && (function13 = function12) != null) {
                            function13.invoke(th2);
                        }
                        if (!ECExperiments.LJIIIZ()) {
                            ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getCurrentActivity(), C333640Cvn.LIZJ(R.string.__res_0x7f116154), true, false);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager$fetchPack$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    AnchorV4DataManager anchorV4DataManager2 = AnchorV4DataManager.LIZ;
                    String str = sessionId;
                    anchorV4DataManager2.getClass();
                    AnchorV4DataManager.LJII(str).LJJIFFI(reqParam, zLIZ, function12);
                    return Unit.INSTANCE;
                }
            });
        } else {
            LJII(sessionId).LJJIFFI(reqParam, zLIZ, function12);
        }
    }

    public static Observable LIZ(final String sessionId, String str, Integer num, String str2, String str3, List list, boolean z, Integer num2) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJIIJJI(sessionId, "fetchPack2");
        final PdpPackRequestParam pdpPackRequestParam = LIZLLL.get(sessionId);
        if (pdpPackRequestParam != null) {
            pdpPackRequestParam.updateAddressId(str, num);
            pdpPackRequestParam.updateClientStorage(str2);
            if (BusinessSample.LIZIZ() && !z) {
                pdpPackRequestParam.updateNormalSkuId(str3);
            }
            pdpPackRequestParam.updateSkuSwitch(str3);
            pdpPackRequestParam.updateSelectedIds(list);
            pdpPackRequestParam.updateIsAuth(((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin());
            pdpPackRequestParam.updateShopRecommendTabIndex(num2);
            if (C334320Cwt.LIZJ) {
                LIZ.getClass();
                pdpPackRequestParam.updateFullResp(true);
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager$handleFetchPackInChunkMode$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<PackResponseDTO> source) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                        String str4 = sessionId;
                        anchorV4DataManager.getClass();
                        AnchorV4DataManager.LJII(str4).LJJI(pdpPackRequestParam, false).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(source, (ObservableEmitter<PackResponseDTO>) 135), 26));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
            LIZ.getClass();
            return LJII(sessionId).LJJIII(pdpPackRequestParam);
        }
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }
}
