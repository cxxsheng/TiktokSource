package com.bytedance.ies.argus.strategy.provider.ttm;

import X.AbstractC1522550pcA;
import X.C1523800peB;
import X.C1524540pfN;
import X.C1524750pfi;
import X.C1524850pfs;
import X.C1524950pg2;
import X.C1525180pgP;
import X.C1525210pgS;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.strategy.ArgusTTMStrategyManagerWrapper;
import com.bytedance.ies.argus.strategy.GlobalStrategyManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tiktok.ttm.TTMCore;
import com.tiktok.ttm.TTMInput;
import com.tiktok.ttm.TTMOutput;
import com.tiktok.ttm.TTMParamData;
import com.tiktok.ttm.ttmparam.ITTMParamData;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTMStrategyManager implements ITTMStrategyManager {
    public static final C1525180pgP Companion = new Object() { // from class: X.0pgP
    };
    public final C1524540pfN strategyProvider = new AbstractC1522550pcA() { // from class: X.0pfN
        @Override // X.AbstractC1522550pcA
        public final ArgusStrategyProviderType LIZIZ() {
            return ArgusStrategyProviderType.TTMACHINE;
        }

        @Override // X.AbstractC1522550pcA
        public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, final AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) throws NoSuchAlgorithmException {
            C1524470pfG c1524470pfG;
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter(context, "context");
            C1524030peY<REWRITE_PAYLOAD> c1524030peY = context.LIZIZ;
            final String str = rule.LJ;
            String strLIZLLL = rule.LIZLLL();
            GlobalStrategyManager.LIZ.getClass();
            if (ArgusTTMStrategyManagerWrapper.LIZJ.getValue().LIZIZ == null) {
                C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.TTM_IS_NOT_ENABLED, null, 6);
                return;
            }
            if (str == null) {
                C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.TTM_RULE_NAME_IS_NULL, null, 6);
                return;
            }
            if (strLIZLLL == null) {
                C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.TTM_RULE_VERSION_IS_NULL, null, 6);
                return;
            }
            Map map = (Map) ((LinkedHashMap) GlobalStrategyManager.LIZJ).get(str);
            if (map != null && (c1524470pfG = (C1524470pfG) map.get(strLIZLLL)) != null) {
                Long l = c1524470pfG.LJFF;
                if (l == null) {
                    GlobalStrategyManager.LIZIZ(c1524470pfG);
                    l = c1524470pfG.LJFF;
                    if (l == null) {
                        C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.TTM_RULE_ADDRESS_IS_NULL, null, 6);
                        return;
                    }
                }
                TTMInput tTMInput = new TTMInput();
                tTMInput.machineCodeAddress = l.longValue();
                tTMInput.paramType = TTMInput.ParamType.TYPE_MAP;
                tTMInput.paramData = new TTMParamData(new ITTMParamData(context, str) { // from class: com.bytedance.ies.argus.strategy.provider.ttm.TTMStrategyProvider$initTTMData$1
                    public final Lazy LIZ;
                    public final Lazy LIZIZ;
                    public final Lazy LIZJ;
                    public final Lazy LIZLLL;
                    public final Lazy LJ;

                    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
                    public final int getType() {
                        return 10;
                    }

                    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
                    public final Object getInputData() {
                        return 10;
                    }

                    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
                    public final ITTMParamData getObjectItem(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        switch (key.hashCode()) {
                            case -1556604943:
                                if (!key.equals("container_context")) {
                                    return null;
                                }
                                return (ITTMParamData) this.LIZLLL.getValue();
                            case -1346395627:
                                if (!key.equals("view_context")) {
                                    return null;
                                }
                                return (ITTMParamData) this.LJ.getValue();
                            case -995427962:
                                if (!key.equals("params")) {
                                    return null;
                                }
                                return (ITTMParamData) this.LIZ.getValue();
                            case -934426595:
                                if (!key.equals("result")) {
                                    return null;
                                }
                                return (ITTMParamData) this.LIZIZ.getValue();
                            case 100589:
                                if (!key.equals("env")) {
                                    return null;
                                }
                                Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
                                return new C1525210pgS((C1524850pfs) C1523800peB.LIZ().LIZIZ.getValue());
                            case 200895963:
                                if (!key.equals("rewrite_payload")) {
                                    return null;
                                }
                                return (ITTMParamData) this.LIZJ.getValue();
                            default:
                                return null;
                        }
                    }

                    {
                        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(context, (AspectContext<?, ?>.a) 176));
                        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS207S1100000_31((AspectContext.a) context, (AspectContext<?, ?>.a) str, (String) 14));
                        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(context, (AspectContext<?, ?>.a) 177));
                        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(context, (AspectContext<?, ?>.a) 178));
                        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(context, (AspectContext<?, ?>.a) 179));
                    }
                });
                TTMOutput tTMOutputExecute = TTMCore.getInstance().execute(tTMInput);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttm_output: ");
                sb.append(tTMOutputExecute.getMsg());
                sb.append(' ');
                sb.append(tTMOutputExecute.getData());
                C1524950pg2.LIZ("TTMStrategyProvider", StringBuilderCache.release(sb));
                if (tTMOutputExecute.getType() != TTMOutput.ReturnType.ERROR) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("run ");
                sb2.append(str);
                sb2.append('#');
                sb2.append(strLIZLLL);
                sb2.append(" got ");
                sb2.append(tTMOutputExecute.getMsg());
                sb2.append(' ');
                sb2.append(tTMOutputExecute.getData());
                String strRelease = StringBuilderCache.release(sb2);
                C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.RUN_TTM_ERROR, strRelease, 4);
                C1524950pg2.LIZIZ("TTMStrategyProvider", strRelease, null, 12);
                return;
            }
            C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.TTM_RULE_INFO_IS_NULL, null, 6);
        }
    };

    @Override // com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager
    public AbstractC1522550pcA getStrategyProvider() {
        return this.strategyProvider;
    }

    @Override // com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager
    public boolean hasInit() {
        return TTMCore.getInstance().isInit();
    }

    @Override // com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager
    public boolean setup() {
        Application application;
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        C1524750pfi c1524750pfi = C1523800peB.LIZ().LIZ;
        if (c1524750pfi != null) {
            application = c1524750pfi.LIZLLL;
        } else {
            application = null;
        }
        if (application != null) {
            TTMCore.Config config = new TTMCore.Config();
            config.globalEnable = true;
            config.reportEnable = true;
            config.crashDumpEnable = true;
            config.multiInstCacheEnable = true;
            config.multiInstCacheMaxSize = 30;
            config.multiInstCacheDefaultSize = 20;
            config.timeStaticConfig = 0;
            config.coreBuriedSamplingRate = 100000;
            config.generalBuriedSamplingRate = 100000;
            config.openJniCallOptimize = true;
            config.metricReporter = new TTMCore.MetricReporter() { // from class: X.0pgQ
                @Override // com.tiktok.ttm.TTMCore.MetricReporter
                public final void report(String str, String str2) {
                }
            };
            config.machineWorkDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).getAbsolutePath();
            TTMCore.getInstance().initTTM(config);
        } else {
            C1524950pg2.LIZIZ("TTMStrategyManager", "init ttm error: application is null", null, 12);
        }
        boolean zHasInit = hasInit();
        if (!zHasInit) {
            C1524950pg2.LIZIZ("TTMStrategyManager", "ttm init failed", null, 12);
        }
        return zHasInit;
    }

    @Override // com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager
    public long parseTTMRuleByteCode(byte[] code, long j) {
        Intrinsics.checkNotNullParameter(code, "code");
        return TTMCore.getInstance().parseTTMRuleByteCode(code, j);
    }

    @Override // com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager
    public long processTTMRuleByteCodeLong(String codeString, long j) {
        Intrinsics.checkNotNullParameter(codeString, "codeString");
        return TTMCore.getInstance().parseTTMRuleByteCode(codeString, j);
    }
}
