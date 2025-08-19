package com.bytedance.expressecom;

import X.C2302181ExB;
import X.C2302231ExG;
import X.C2302241ExH;
import X.C2302251ExI;
import X.C2302261ExJ;
import X.InterfaceC2302191ExC;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.expressecom.func.FunctionManager;
import com.bytedance.expressecom.parser.ExprParser;
import com.bytedance.expressecom.util.ThreadTimeUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.baseecom.models.ExprException;
import com.bytedance.ruler.baseecom.models.ExprResponse;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS28S1201000_50;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ExprRunner {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C2302261ExJ LIZ;
    public final ExprParser LIZIZ;
    public final C2302231ExG LIZJ;

    public ExprRunner() {
        this(0, null, 3, null);
    }

    public final ExprResponse execute(final String str, IEnv iEnv) {
        final int i;
        List<InterfaceC2302191ExC> listLIZ;
        final C2302241ExH c2302241ExH = new C2302241ExH();
        final ExprResponse exprResponseLIZ = null;
        int i2 = 0;
        try {
            new ALambdaS99S1000000_50(str, 2);
            LruCache<String, List<InterfaceC2302191ExC>> lruCache = this.LIZ.LIZJ.LIZ;
            if (lruCache != null && (listLIZ = lruCache.get(StringsKt__StringsKt.trim((CharSequence) str).toString())) != null) {
                i = 1;
                try {
                    new ALambdaS99S1000000_50(str, 3);
                } catch (Throwable th) {
                    th = th;
                    i2 = 1;
                    i = i2;
                    CatcherTrace.reportThrowable(th, "c.b.expressecom.ExprRunner", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                    exprResponseLIZ = LIZ(this, exprResponseLIZ, 100, th, 5);
                    c2302241ExH.LIZJ = System.nanoTime() - c2302241ExH.LIZ;
                    c2302241ExH.LIZLLL = ThreadTimeUtil.currentThreadTimeMicro() - c2302241ExH.LIZIZ;
                    final int i3 = 0;
                    final String str2 = null;
                    new Function1<C2302181ExB, Unit>() { // from class: com.bytedance.expressecom.ExprRunner$Companion$trackExecuteEvent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C2302181ExB c2302181ExB) throws JSONException {
                            c2302181ExB.getClass();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", exprResponseLIZ.LIZIZ);
                            jSONObject.put("cache", i);
                            jSONObject.put("is_il_cache", i3);
                            jSONObject.put("is_quick_executor", i3);
                            String str3 = str2;
                            if (str3 != null && str3.length() != 0) {
                                jSONObject.put("ab_tag", str2);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            String str4 = str;
                            if (str4 != null) {
                                jSONObject2.put("cel", StringsKt__StringsKt.trim((CharSequence) str4).toString());
                                JSONObject jSONObject3 = new JSONObject();
                                long j = 1000;
                                jSONObject3.put("cost", c2302241ExH.LIZJ / j);
                                C2302241ExH c2302241ExH2 = c2302241ExH;
                                long j2 = c2302241ExH2.LIZJ;
                                c2302241ExH2.getClass();
                                jSONObject3.put("net_cost", (j2 - 0) / j);
                                jSONObject3.put("thread_cost", c2302241ExH.LIZLLL);
                                return Unit.INSTANCE;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                    };
                    new ALambdaS28S1201000_50(str, exprResponseLIZ, c2302241ExH, i, 1);
                    return exprResponseLIZ;
                }
            } else {
                listLIZ = this.LIZIZ.LIZ(str);
                i = 0;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.LIZ.LIZJ.getClass();
            this.LIZJ.getClass();
            exprResponseLIZ = LIZ(this, C2302231ExG.LIZ(listLIZ, iEnv, c2302241ExH), 0, null, 14);
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.b.expressecom.ExprRunner", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            exprResponseLIZ = LIZ(this, exprResponseLIZ, 100, th, 5);
            c2302241ExH.LIZJ = System.nanoTime() - c2302241ExH.LIZ;
            c2302241ExH.LIZLLL = ThreadTimeUtil.currentThreadTimeMicro() - c2302241ExH.LIZIZ;
            final int i32 = 0;
            final String str22 = null;
            new Function1<C2302181ExB, Unit>() { // from class: com.bytedance.expressecom.ExprRunner$Companion$trackExecuteEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C2302181ExB c2302181ExB) throws JSONException {
                    c2302181ExB.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", exprResponseLIZ.LIZIZ);
                    jSONObject.put("cache", i);
                    jSONObject.put("is_il_cache", i32);
                    jSONObject.put("is_quick_executor", i32);
                    String str3 = str22;
                    if (str3 != null && str3.length() != 0) {
                        jSONObject.put("ab_tag", str22);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String str4 = str;
                    if (str4 != null) {
                        jSONObject2.put("cel", StringsKt__StringsKt.trim((CharSequence) str4).toString());
                        JSONObject jSONObject3 = new JSONObject();
                        long j = 1000;
                        jSONObject3.put("cost", c2302241ExH.LIZJ / j);
                        C2302241ExH c2302241ExH2 = c2302241ExH;
                        long j2 = c2302241ExH2.LIZJ;
                        c2302241ExH2.getClass();
                        jSONObject3.put("net_cost", (j2 - 0) / j);
                        jSONObject3.put("thread_cost", c2302241ExH.LIZLLL);
                        return Unit.INSTANCE;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
            };
            new ALambdaS28S1201000_50(str, exprResponseLIZ, c2302241ExH, i, 1);
            return exprResponseLIZ;
        }
        c2302241ExH.LIZJ = System.nanoTime() - c2302241ExH.LIZ;
        c2302241ExH.LIZLLL = ThreadTimeUtil.currentThreadTimeMicro() - c2302241ExH.LIZIZ;
        final int i322 = 0;
        final String str222 = null;
        new Function1<C2302181ExB, Unit>() { // from class: com.bytedance.expressecom.ExprRunner$Companion$trackExecuteEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2302181ExB c2302181ExB) throws JSONException {
                c2302181ExB.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", exprResponseLIZ.LIZIZ);
                jSONObject.put("cache", i);
                jSONObject.put("is_il_cache", i322);
                jSONObject.put("is_quick_executor", i322);
                String str3 = str222;
                if (str3 != null && str3.length() != 0) {
                    jSONObject.put("ab_tag", str222);
                }
                JSONObject jSONObject2 = new JSONObject();
                String str4 = str;
                if (str4 != null) {
                    jSONObject2.put("cel", StringsKt__StringsKt.trim((CharSequence) str4).toString());
                    JSONObject jSONObject3 = new JSONObject();
                    long j = 1000;
                    jSONObject3.put("cost", c2302241ExH.LIZJ / j);
                    C2302241ExH c2302241ExH2 = c2302241ExH;
                    long j2 = c2302241ExH2.LIZJ;
                    c2302241ExH2.getClass();
                    jSONObject3.put("net_cost", (j2 - 0) / j);
                    jSONObject3.put("thread_cost", c2302241ExH.LIZLLL);
                    return Unit.INSTANCE;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        };
        new ALambdaS28S1201000_50(str, exprResponseLIZ, c2302241ExH, i, 1);
        return exprResponseLIZ;
    }

    public ExprRunner(int i, FunctionManager functionManager, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        C2302261ExJ c2302261ExJ = new C2302261ExJ((i2 & 2) != 0 ? new FunctionManager() : functionManager, new C2302251ExI((i2 & 1) != 0 ? 1000 : i));
        this.LIZ = c2302261ExJ;
        this.LIZIZ = new ExprParser(c2302261ExJ);
        this.LIZJ = new C2302231ExG();
    }

    public static ExprResponse LIZ(ExprRunner exprRunner, Object obj, int i, Throwable th, int i2) {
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
        ExprResponse exprResponse = new ExprResponse(obj, th, i, null);
        if (th instanceof ExprException) {
            exprResponse.LIZIZ = ((ExprException) th).getErrorCode();
        }
        return exprResponse;
    }
}
