package com.bytedance.express;

import X.C027W;
import X.C715402k1;
import X.C715502k2;
import X.C718502kW;
import X.C718602kX;
import X.C718702kY;
import X.C718802kZ;
import X.C720702ks;
import X.C720902ku;
import X.C721002kv;
import X.InterfaceC719102kc;
import X.InterfaceC720802kt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.cache.CacheManager;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.express.parser.ExprParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprException;
import com.bytedance.ruler.base.models.ExprResponse;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ExprRunner {
    public static InterfaceC720802kt LJ;
    public static final C718702kY LJFF = new C718702kY();
    public final C718602kX LIZ;
    public final ExprParser LIZIZ;
    public final C718502kW LIZJ;
    public String LIZLLL;

    public ExprRunner() {
        this(1000, new FunctionManager());
    }

    public final void addFunction(Func func) {
        this.LIZIZ.LIZJ.LIZIZ.LIZ.put(func.getSymbol(), func);
    }

    public final void addOperator(Operator operator) {
        this.LIZIZ.LIZJ.LIZ.LIZ.put(operator.getSymbol(), operator);
    }

    public final List<InterfaceC719102kc> LJ(final String str) {
        try {
            return this.LIZIZ.LIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.express.ExprRunner", "preParse", "java/lang/Throwable", ProfileManager.VERSION);
            C720702ks.LIZ(6, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner$preParse$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                    C721002kv c721002kv2 = c721002kv;
                    c721002kv2.LIZIZ = "PreExecute";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expr:");
                    sb.append(str.hashCode());
                    c721002kv2.LIZ = StringBuilderCache.release(sb);
                    c721002kv2.LIZJ = th;
                    return Unit.INSTANCE;
                }
            });
            return null;
        }
    }

    public final boolean preExecute(final String str) {
        try {
            C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner.preExecute.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                    C721002kv c721002kv2 = c721002kv;
                    c721002kv2.LIZIZ = "PreExecute";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expr:");
                    sb.append(str);
                    sb.append(" hash:");
                    sb.append(str.hashCode());
                    c721002kv2.LIZ = StringBuilderCache.release(sb);
                    return Unit.INSTANCE;
                }
            });
            List<InterfaceC719102kc> listLIZIZ = this.LIZ.LIZJ.LIZIZ(str);
            if (listLIZIZ != null) {
                C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner.preExecute.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        C721002kv c721002kv2 = c721002kv;
                        c721002kv2.LIZIZ = "PreExecute";
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("expr:");
                        sb.append(str.hashCode());
                        sb.append(" parse from cache");
                        c721002kv2.LIZ = StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                listLIZIZ = this.LIZIZ.LIZ(str);
                C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner.preExecute.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        C721002kv c721002kv2 = c721002kv;
                        c721002kv2.LIZIZ = "PreExecute";
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("expr:");
                        sb.append(str.hashCode());
                        sb.append(" parse");
                        c721002kv2.LIZ = StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                });
            }
            this.LIZ.LIZJ.LIZ(str, listLIZIZ);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.express.ExprRunner", "preExecute", "java/lang/Throwable", ProfileManager.VERSION);
            C720702ks.LIZ(6, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner.preExecute.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                    C721002kv c721002kv2 = c721002kv;
                    c721002kv2.LIZIZ = "Execute";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expr:");
                    sb.append(str.hashCode());
                    c721002kv2.LIZ = StringBuilderCache.release(sb);
                    c721002kv2.LIZJ = th;
                    return Unit.INSTANCE;
                }
            });
            return false;
        }
    }

    public ExprRunner(int i, FunctionManager functionManager) {
        C718602kX c718602kX = new C718602kX(functionManager, new CacheManager(i));
        this.LIZ = c718602kX;
        this.LIZIZ = new ExprParser(c718602kX);
        this.LIZJ = new C718502kW();
    }

    public final ExprResponse LIZ(C027W c027w, final String str) {
        ExprResponse exprResponseLIZLLL;
        int iIntValue;
        RuleHardCodeModel ruleHardCodeModel;
        C718802kZ c718802kZ = new C718802kZ();
        try {
            C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner$execute$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                    C721002kv c721002kv2 = c721002kv;
                    c721002kv2.LIZIZ = "Parse";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expr:");
                    sb.append(str);
                    sb.append(" hash:");
                    sb.append(str.hashCode());
                    c721002kv2.LIZ = StringBuilderCache.release(sb);
                    return Unit.INSTANCE;
                }
            });
            HashMap<String, RuleHardCodeModel> map = this.LIZ.LIZLLL.LIZ;
            if (map != null) {
                ruleHardCodeModel = map.get(str);
            } else {
                ruleHardCodeModel = null;
            }
            if (C715502k2.LIZ && ruleHardCodeModel != null) {
                Pair<ExprResponse, Integer> pairLIZJ = LIZJ(str, c027w, c718802kZ, ruleHardCodeModel);
                exprResponseLIZLLL = pairLIZJ.getFirst();
                iIntValue = pairLIZJ.getSecond().intValue();
            } else {
                Pair<ExprResponse, Integer> pairLIZIZ = LIZIZ(str, c027w, c718802kZ);
                exprResponseLIZLLL = pairLIZIZ.getFirst();
                iIntValue = pairLIZIZ.getSecond().intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.express.ExprRunner", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            exprResponseLIZLLL = LIZLLL(this, null, 100, th, 5);
            iIntValue = 0;
        }
        c718802kZ.LIZ();
        C718702kY c718702kY = LJFF;
        String str2 = this.LIZLLL;
        c718702kY.getClass();
        C718702kY.LIZ(exprResponseLIZLLL, iIntValue, 0, 0, str, str2, c718802kZ);
        return exprResponseLIZLLL;
    }

    public final Pair<ExprResponse, Integer> LIZIZ(final String str, C027W c027w, C718802kZ c718802kZ) {
        int i;
        List<InterfaceC719102kc> listLIZIZ = this.LIZ.LIZJ.LIZIZ(str);
        if (listLIZIZ != null) {
            C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner$executeDynamic$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                    C721002kv c721002kv2 = c721002kv;
                    c721002kv2.LIZIZ = "Parse";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expr hash:");
                    sb.append(str.hashCode());
                    sb.append(" parse from cache");
                    c721002kv2.LIZ = StringBuilderCache.release(sb);
                    return Unit.INSTANCE;
                }
            });
            i = 1;
        } else {
            listLIZIZ = this.LIZIZ.LIZ(str);
            i = 0;
        }
        this.LIZ.LIZJ.LIZ(str, listLIZIZ);
        this.LIZJ.getClass();
        return new Pair<>(LIZLLL(this, C718502kW.LIZ(listLIZIZ, c027w, c718802kZ), 0, null, 14), Integer.valueOf(i));
    }

    public final Pair<ExprResponse, Integer> LIZJ(final String str, C027W c027w, C718802kZ c718802kZ, RuleHardCodeModel ruleHardCodeModel) throws ExprException {
        final Object objInvoke = ruleHardCodeModel.f.invoke(c027w);
        if (C715402k1.LIZ) {
            List<InterfaceC719102kc> listLIZIZ = this.LIZ.LIZJ.LIZIZ(str);
            if (listLIZIZ == null) {
                listLIZIZ = this.LIZIZ.LIZ(str);
            }
            this.LIZ.LIZJ.LIZ(str, listLIZIZ);
            this.LIZJ.getClass();
            final Object objLIZ = C718502kW.LIZ(listLIZIZ, c027w, c718802kZ);
            if (!Intrinsics.areEqual(objInvoke, objLIZ)) {
                Function1<C720902ku, Unit> function1 = new Function1<C720902ku, Unit>() { // from class: com.bytedance.express.ExprRunner$executeHardCode$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C720902ku c720902ku) throws JSONException {
                        C720902ku c720902ku2 = c720902ku;
                        c720902ku2.LIZ = "rule_engine_hardcode_stability_result";
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cel", str);
                        Object obj = objInvoke;
                        Object obj2 = "null";
                        if (obj == null) {
                            obj = "null";
                        }
                        jSONObject.put("hardcode_result", obj);
                        Object obj3 = objLIZ;
                        if (obj3 != null) {
                            obj2 = obj3;
                        }
                        jSONObject.put("expr_result", obj2);
                        c720902ku2.LIZIZ = jSONObject;
                        return Unit.INSTANCE;
                    }
                };
                LJFF.getClass();
                InterfaceC720802kt interfaceC720802kt = LJ;
                if (interfaceC720802kt != null) {
                    interfaceC720802kt.LIZJ(function1);
                }
            }
        }
        ExprResponse exprResponseLIZLLL = LIZLLL(this, objInvoke, 0, null, 14);
        exprResponseLIZLLL.LIZ = true;
        return new Pair<>(exprResponseLIZLLL, 1);
    }

    public static ExprResponse LIZLLL(ExprRunner exprRunner, Object obj, int i, Throwable th, int i2) {
        if ((i2 & 1) != 0) {
            obj = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            th = null;
        }
        exprRunner.getClass();
        ExprResponse exprResponse = new ExprResponse(obj, th, i, (String) null);
        if (th instanceof ExprException) {
            exprResponse.LIZJ = ((ExprException) th).getErrorCode();
        }
        return exprResponse;
    }
}
