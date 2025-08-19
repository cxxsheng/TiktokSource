package com.bytedance.android.shopping.mall.homepage.tools;

import X.C02SB;
import X.C0NFS;
import X.C2068807wp;
import X.C5643021u;
import X.C583450Mnk;
import X.C583890MoS;
import X.C583970Moa;
import X.C584120Mop;
import X.C584250Mp2;
import X.C587350Mu2;
import X.C588560Mvz;
import X.C589380MxJ;
import X.C589610Mxg;
import X.C591760N2t;
import X.InterfaceC584110Moo;
import X.InterfaceC587780Muj;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.INetworkExtraApplier;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridApiConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.data.utils.ECHybridChunkedApiHelper;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.IECMallAddressService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.StorageItemDataProvider;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallAddressService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS38S2200000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS79S0210000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS8S0211000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class DataEngineWrapper implements IECNativeDataEngine {
    public ECHybridDataEngine LIZ;
    public InterfaceC584110Moo LIZIZ;
    public Map<String, ? extends Object> LIZLLL;
    public ECFMPLynxLoadResult LJI;
    public C587350Mu2<String> LJIILJJIL;
    public volatile ECHybridNetworkVO.Metrics LJIILL;
    public volatile boolean LJIILLIIL;
    public volatile HomePageDTO LJIIZILJ;
    public volatile HomePageDTO LJIJ;
    public Integer LJIJI;
    public C583970Moa LJIJJ;
    public C583450Mnk LIZJ = new C583450Mnk(null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false);
    public final String LJ = "xtab_toast_info";
    public final String LJFF = "video_guide_mall";
    public final ConcurrentHashMap<String, Object> LJII = new ConcurrentHashMap<>();
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(336));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(334));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(335));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(333));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(337));
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(332));

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LIZJ() {
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LJ();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIIL() {
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LIZLLL("homepage");
        }
    }

    public final void LJIJJ() {
        C5643021u.LIZIZ(new ALambdaS845S0100000_14(this, 344));
    }

    public final C587350Mu2<String> LJIJJLI() {
        C587350Mu2<String> c587350Mu2 = this.LJIILJJIL;
        if (c587350Mu2 != null) {
            return c587350Mu2;
        }
        C587350Mu2<String> c587350Mu22 = new C587350Mu2<>(((Number) this.LJIIL.getValue()).intValue());
        this.LJIILJJIL = c587350Mu22;
        return c587350Mu22;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final boolean isReady() {
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine == null || eCHybridDataEngine.LJIIIZ == null || eCHybridDataEngine.LJIIJJI() == null) {
            return false;
        }
        return true;
    }

    public final void LJJJIL() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#resetPrefetchState()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        this.LJIILLIIL = false;
        this.LJIIZILJ = null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIIIZ() {
        List<String> clientAiFirstScreenKeyList;
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#aiFirstScreenFetch()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        C591760N2t c591760N2t = C591760N2t.LIZIZ;
        if (c591760N2t.needCheckLoginState() && !c591760N2t.getIHybridHostUserService().isLogin()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineWrapper#aiFirstScreenFetch()@");
        sb2.append(hashCode());
        sb2.append(", start prefetch");
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb2));
        this.LJIJ = null;
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            ECHybridNetworkTask.Callback callback = new ECHybridNetworkTask.Callback() { // from class: X.0MoK
                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
                    C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
                    C582800Mmh.LIZJ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aiFirstScreenFetch ");
                    sb3.append(apiKey);
                    sb3.append(" success, result:");
                    sb3.append(result);
                    ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb3));
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aiFirstScreenFetch ");
                    sb3.append(apiKey);
                    sb3.append(" error, message:");
                    sb3.append(t2.getMessage());
                    ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb3));
                }
            };
            ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI = eCHybridDataEngine.LJIIJJI();
            if (eCHybridApiConfigDTOLJIIJJI != null && (clientAiFirstScreenKeyList = eCHybridApiConfigDTOLJIIJJI.getClientAiFirstScreenKeyList()) != null) {
                eCHybridDataEngine.LJI.LJI(clientAiFirstScreenKeyList, callback, false, null);
            }
        }
    }

    public final void LJJJI() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#resetChunkedState()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        C583970Moa c583970Moa = this.LJIJJ;
        if (c583970Moa != null) {
            synchronized (c583970Moa.LIZIZ) {
                c583970Moa.LIZIZ.clear();
                c583970Moa.LIZJ.clear();
                c583970Moa.LIZLLL = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ECHybridChunkedDataProcessor#release()@");
                sb2.append(c583970Moa.hashCode());
                ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb2));
            }
        }
        this.LJIJJ = null;
        this.LJIILLIIL = false;
        this.LJIIZILJ = null;
    }

    public final void LJJJJ() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#resetPrefetchedImages()@");
        sb.append(hashCode());
        sb.append(", previousSize = ");
        sb.append(Integer.valueOf(LJIJJLI().size()));
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        this.LJIILJJIL = new C587350Mu2<>(((Number) this.LJIIL.getValue()).intValue());
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIJI() {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -33, -1, 1073741823);
    }

    public final void LJJIII() {
        Integer numLJII = this.LIZJ.LJII();
        if (numLJII != null && numLJII.intValue() == 1) {
            return;
        }
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -67108865, -1, -1, 1073741823);
    }

    public final void LJJIJIIJIL() {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -32769, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIIIIZZ(C584120Mop selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.LIZIZ = selector;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LIZ(params);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LIZIZ(Object obj) {
        if (obj == null) {
            this.LJII.remove("ec_mall_popup_page_dispatch_opt");
        } else {
            this.LJII.put("ec_mall_popup_page_dispatch_opt", obj);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIIZILJ(Function1<? super C583450Mnk, C583450Mnk> operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.LIZJ = operator.invoke(this.LIZJ);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final String getCacheByApiKey(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            return eCHybridDataEngine.getCacheByApiKey(apiKey);
        }
        return null;
    }

    public final void LJJJ(INetworkExtraApplier applier) {
        Intrinsics.checkNotNullParameter(applier, "applier");
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LIZJ = applier;
            eCHybridDataEngine.LJI.LJFF(applier);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIIJJI(final Function5<? super Boolean, ? super Throwable, ? super String, ? super Long, ? super ECHybridConfigDTO, Unit> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC587780Muj interfaceC587780Muj = new InterfaceC587780Muj() { // from class: X.0MoU
            @Override // X.InterfaceC587780Muj
            public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZJ(Long l, String str, Throwable th) {
                callback.invoke(Boolean.FALSE, th, str, l, null);
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                callback.invoke(Boolean.TRUE, null, str, l, eCHybridConfigDTO);
            }
        };
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            Lazy<Boolean> lazy = ECHybridDataEngine.LJIJ;
            if (!((Boolean) eCHybridDataEngine.LJIIL.getValue()).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            eCHybridDataEngine.LJIIJ(null, z, interfaceC587780Muj);
        }
    }

    public final int LJJIJLIJ(ECNAMallCardExtra config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C587350Mu2<String> c587350Mu2LJIJJLI = LJIJJLI();
        if (c587350Mu2LJIJJLI == null) {
            return 0;
        }
        return ((Number) C5643021u.LIZ(0, new ALambdaS539S0200000_14(config, (ECNAMallCardExtra) c587350Mu2LJIJJLI, (C587350Mu2<String>) 82))).intValue();
    }

    public final synchronized void LJIL(String path) {
        IVerseService iVerseService;
        if (this.LIZ != null) {
            return;
        }
        if (path == null) {
            NativeMallGeckoHelper.LIZ.getClass();
            path = NativeMallGeckoHelper.LIZJ();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFS c0nfs = C0NFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use config url is ");
        sb.append(path);
        ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
        if (HybridAppInfoService.INSTANCE.isLocalTest() && (iVerseService = (IVerseService) ServiceManager.get().getService(IVerseService.class)) != null) {
            iVerseService.getMallDebugService();
        }
        ECHybridDataEngine.Builder builder = new ECHybridDataEngine.Builder();
        String appVersionName = C591760N2t.LIZIZ.getIHybridHostAppInfo().getAppVersionName();
        if (appVersionName == null) {
            appVersionName = "";
        }
        builder.setHostVersionName(appVersionName);
        builder.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        builder.LIZ = path;
        builder.LJ = this.LIZIZ;
        builder.setNetworkExtraApplier(new INetworkExtraApplier() { // from class: X.0Mra
            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            public final /* synthetic */ Map LIZIZ(String str, String str2) {
                return INetworkExtraApplier.CC.$default$getDynamicParamsFromNative(this, str, str2);
            }

            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            public final /* synthetic */ Map LIZJ(String str, String str2, Map map) {
                return INetworkExtraApplier.CC.$default$getExtraParams(this, str, str2, map);
            }

            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            public final /* synthetic */ Map LIZLLL(String str, Map map) {
                return INetworkExtraApplier.CC.$default$getDynamicParams(this, str, map);
            }

            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            public final Map<String, String> getExtraHeader(String apiKey) {
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            public final Map<String, Object> LIZ(List<String> keys) {
                Intrinsics.checkNotNullParameter(keys, "keys");
                return new StorageItemDataProvider(C591760N2t.LIZIZ.getIHybridHostAppInfo().getApplicationContext()).LIZ(keys);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0196  */
            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> getExtraParams(java.lang.String r14) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 461
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C585830Mra.getExtraParams(java.lang.String):java.util.Map");
            }

            @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
            public final void LJ(String apiKey, Map extraParams) {
                IECMallAddressService iECMallAddressServiceLIZLLL;
                String strLIZ;
                Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                INetworkExtraApplier.CC.$default$dealParamsWithApiKey(this, apiKey, extraParams);
                if (!extraParams.containsKey("ec_address_data")) {
                    if (Intrinsics.areEqual(apiKey, "homepage") || Intrinsics.areEqual(apiKey, "favorite_feed") || Intrinsics.areEqual(apiKey, "popup_get") || Intrinsics.areEqual(apiKey, "homepage_refresh")) {
                        String str = C593580N9t.LIZIZ;
                        if (str.length() > 0 && (iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL()) != null && (strLIZ = iECMallAddressServiceLIZLLL.LIZ(null, str)) != null && strLIZ.length() > 0) {
                            extraParams.put("ec_address_data", strLIZ);
                        }
                    }
                }
            }
        });
        this.LIZ = builder.build();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LIZLLL(int i) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.valueOf(i), null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -65, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJ(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -513, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIIJ(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -257, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIILIIL(long j) {
        if (this.LIZJ.LJJIFFI() == null) {
            this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -5, -1, -1, 1073741823);
        }
    }

    public final void LJJI(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -16777217, -1, 1073741823);
    }

    public final void LJJII(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -2, -1, 1073741823);
    }

    public final void LJJIIJ(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -33554433, -1, -1, 1073741823);
    }

    public final void LJJIIJZLJL(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -262145, -1, 1073741823);
    }

    public final void LJJIIZ(long j) {
        if (this.LIZJ.LJIJJLI() == null) {
            this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -65, -1, -1, 1073741823);
        }
    }

    public final void LJJIJ(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1048577, -1, 1073741823);
    }

    public final void LJJIJIIJI(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -524289, -1, 1073741823);
    }

    public final void LJJIJIL(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -65537, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onBundleStart(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -32769, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onLoadStart(long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -8388609, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onNetEnd(long j) {
        if (this.LIZJ.LJIILLIIL() != null) {
            return;
        }
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -524289, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onNetStart(long j) {
        if (this.LIZJ.LJIJ() != null) {
            return;
        }
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -262145, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onOpenTime(long j) {
        if (this.LIZJ.LJIJI() != null) {
            return;
        }
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -129, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onReport(int i) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.valueOf(i), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, -134217729, -1, -1, 536870911);
    }

    public final void LJJIIZI(long j) {
        C583450Mnk c583450MnkLIZ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -131073, -1, 1073741823);
        this.LIZJ = c583450MnkLIZ;
        if (c583450MnkLIZ.LJJIIZ() == null) {
            this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -513, 1073741823);
        }
    }

    public final void LJJIZ(Integer num) {
        if (this.LIZJ.LIZIZ() != null) {
            return;
        }
        if (num != null) {
            this.LIZJ = C583450Mnk.LIZ(this.LIZJ, Integer.valueOf(num.intValue()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -2, -1, -1, 1073741823);
        }
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, Integer.valueOf(C591760N2t.LIZIZ.getIHybridHostUserService().isLogin() ? 1 : 0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -3, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onFirstScreen(long j) {
        C583450Mnk c583450MnkLIZ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -16777217, -1, -1, 1073741823);
        this.LIZJ = c583450MnkLIZ;
        if (c583450MnkLIZ.LJJIIZ() == null) {
            this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -513, 1073741823);
        }
    }

    public final void LJJIJL(HomePageDTO homepage, boolean z) {
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        C5643021u.LIZIZ(new ALambdaS79S0210000_14(this, homepage, z, 4));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void initDataEngine(String str, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2;
        if (map != null) {
            map2 = MapsKt__MapsKt.toMap(map);
        } else {
            map2 = null;
        }
        this.LIZLLL = map2;
        LJIL(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Mvu] */
    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJFF(final String url, final Function4<? super Boolean, ? super Throwable, ? super String, ? super byte[], Unit> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LIZIZ.Ou(url, new C02SB() { // from class: X.0Mvu
                @Override // X.C02SB
                public final void LIZ(boolean z, byte[] bArr, ResourceFrom resourceFrom) {
                    String strName;
                    String strName2;
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C0NFS c0nfs = C0NFS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch gecko url ");
                    sb.append(url);
                    sb.append(",  result: ");
                    sb.append(z);
                    sb.append(", result: ");
                    sb.append(bArr);
                    sb.append(", from: ");
                    sb.append(resourceFrom);
                    ECMallLogUtil.LJIIIIZZ(c0nfs, StringBuilderCache.release(sb));
                    if (!z) {
                        Function4<Boolean, Throwable, String, byte[], Unit> function4 = callback;
                        Boolean bool = Boolean.FALSE;
                        Throwable th = new Throwable(bArr.toString());
                        if (resourceFrom != null) {
                            strName2 = resourceFrom.name();
                        } else {
                            strName2 = null;
                        }
                        function4.invoke(bool, th, strName2, null);
                        return;
                    }
                    Function4<Boolean, Throwable, String, byte[], Unit> function42 = callback;
                    Boolean bool2 = Boolean.TRUE;
                    if (resourceFrom != null) {
                        strName = resourceFrom.name();
                    } else {
                        strName = null;
                    }
                    function42.invoke(bool2, null, strName, bArr);
                }
            });
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIILLIIL(RequestParams requestParams, final Function5 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC587780Muj interfaceC587780Muj = new InterfaceC587780Muj() { // from class: X.0MoV
            @Override // X.InterfaceC587780Muj
            public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZJ(Long l, String str, Throwable th) {
                callback.invoke(Boolean.FALSE, th, str, l, null);
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                callback.invoke(Boolean.TRUE, null, str, l, eCHybridConfigDTO);
            }
        };
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LJIIJ(requestParams, !((Boolean) eCHybridDataEngine.LJIIL.getValue()).booleanValue(), interfaceC587780Muj);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIJ(RequestParams requestParams, InterfaceC587780Muj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LJIIJ(requestParams, !((Boolean) eCHybridDataEngine.LJIIL.getValue()).booleanValue(), callback);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJI(final C589610Mxg callback, C2068807wp c2068807wp) {
        List<String> clientAiPrefetchKeyList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = ECMallLogUtil.LIZ;
        C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#aiPrefetch()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb));
        C591760N2t c591760N2t = C591760N2t.LIZIZ;
        if (c591760N2t.needCheckLoginState() && !c591760N2t.getIHybridHostUserService().isLogin()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineWrapper#aiPrefetch()@");
        sb2.append(hashCode());
        sb2.append(", start prefetch");
        ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb2));
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            ECHybridNetworkTask.Callback callback2 = new ECHybridNetworkTask.Callback() { // from class: X.0MoJ
                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
                    C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C584250Mp2 c584250Mp22 = C584250Mp2.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("DataEngineWrapper#aiPrefetch()@");
                    sb3.append(this.LIZ.hashCode());
                    sb3.append(", prefetch ");
                    sb3.append(apiKey);
                    sb3.append(" success, isChunked = ");
                    sb3.append(requestVO.LJFF);
                    ECMallLogUtil.LIZLLL(c584250Mp22, StringBuilderCache.release(sb3));
                    callback.LIZJ(requestVO, apiKey, result, z);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZLLL(final ECHybridNetworkVO requestVO, final String apiKey, final String result, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    C582800Mmh.LIZJ(apiKey, result, requestVO);
                    if (Intrinsics.areEqual(apiKey, "homepage") && !requestVO.LJFF && ((Number) this.LIZ.LJIILIIL.getValue()).intValue() > 0) {
                        AbstractC1633840sVf abstractC1633840sVfCreateWorker = Schedulers.io().createWorker();
                        final DataEngineWrapper dataEngineWrapper = this.LIZ;
                        abstractC1633840sVfCreateWorker.LIZIZ(new Runnable() { // from class: com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper$aiPrefetch$1$onResult$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C5643021u.LIZIZ(new ALambdaS38S2200000_14(dataEngineWrapper, apiKey, requestVO, result, 6));
                            }
                        });
                    }
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C584250Mp2 c584250Mp22 = C584250Mp2.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("DataEngineWrapper#aiPrefetch()@");
                    sb3.append(this.LIZ.hashCode());
                    sb3.append(", prefetch ");
                    sb3.append(apiKey);
                    sb3.append(" error, isChunked = ");
                    if (eCHybridNetworkVO != null) {
                        boolValueOf = Boolean.valueOf(eCHybridNetworkVO.LJFF);
                    } else {
                        boolValueOf = null;
                    }
                    sb3.append(boolValueOf);
                    sb3.append(", message = ");
                    sb3.append(t2.getMessage());
                    ECMallLogUtil.LIZLLL(c584250Mp22, StringBuilderCache.release(sb3));
                    callback.LJ(apiKey, t2, eCHybridNetworkVO, z);
                }
            };
            ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI = eCHybridDataEngine.LJIIJJI();
            if (eCHybridApiConfigDTOLJIIJJI != null && (clientAiPrefetchKeyList = eCHybridApiConfigDTOLJIIJJI.getClientAiPrefetchKeyList()) != null) {
                eCHybridDataEngine.LJI.LJI(clientAiPrefetchKeyList, callback2, false, c2068807wp);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJII(long j, String str) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -196609, -1, -1, 1073741823);
    }

    public final void LJJIFFI(int i, long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), Integer.valueOf(i), null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -7, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onBundleError(long j, Integer num) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, num, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -268500993, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onLeave(int i, long j) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.valueOf(i), Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 1073741823, -1, -1, 1073741823);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIILL(boolean z, C2068807wp c2068807wp) {
        Object obj;
        IHybridHostABService hostAB;
        Object value;
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#prefetch()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        LJJJJ();
        Boolean boolValueOf = null;
        this.LJIILL = null;
        LJJJIL();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZJ.LJJ() == null) {
            this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, Long.valueOf(jCurrentTimeMillis), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -33, -1, -1, 1073741823);
        }
        C591760N2t c591760N2t = C591760N2t.LIZIZ;
        if (c591760N2t.needCheckLoginState() && !c591760N2t.getIHybridHostUserService().isLogin()) {
            return;
        }
        Map<String, ? extends Object> map = this.LIZLLL;
        if (map != null) {
            obj = map.get("page_name");
        } else {
            obj = null;
        }
        String strValueOf = String.valueOf(obj);
        this.LJIJJ = new C583970Moa();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineWrapper#prefetch()@");
        sb2.append(hashCode());
        sb2.append(", start prefetch");
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb2));
        ECHybridDataEngine eCHybridDataEngine = this.LIZ;
        if (eCHybridDataEngine != null) {
            boolValueOf = Boolean.valueOf(eCHybridDataEngine.LJIILJJIL(ECHybridChunkedApiHelper.LIZ(strValueOf), new C583890MoS(this, this.LJIJJ), z, c2068807wp));
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DataEngineWrapper#prefetch()@");
            sb3.append(hashCode());
            sb3.append(", prefetch failed, going to invoke resetPrefetchState(), isPrefetched = ");
            sb3.append(boolValueOf);
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb3));
            LJJJIL();
        }
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_domain_connect_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 0) {
            LJIJJ();
        }
    }

    public static void LJJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.dat37", "instj", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJJIL(DataEngineWrapper dataEngineWrapper, HomePageDTO homepage, int i) {
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        C5643021u.LIZIZ(new ALambdaS8S0211000_14(dataEngineWrapper, i, homepage, true, 1));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void onNetError(long j, Integer num, String str) {
        this.LIZJ = C583450Mnk.LIZ(this.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, num, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -805830657, -1, -1, 1073741823);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeDataEngine
    public final void LJIILJJIL(long j, String str, boolean z) {
        String str2 = str;
        if (this.LIZJ.LJJI() == null) {
            C583450Mnk c583450Mnk = this.LIZJ;
            Long lValueOf = Long.valueOf(j);
            if (z) {
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "INVALID";
            }
            this.LIZJ = C583450Mnk.LIZ(c583450Mnk, null, null, null, lValueOf, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -25, -1, -1, 1073741823);
        }
    }
}
