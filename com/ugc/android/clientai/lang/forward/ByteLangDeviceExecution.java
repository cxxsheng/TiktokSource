package com.ugc.android.clientai.lang.forward;

import X.AbstractC780110UcA;
import X.C02ZL;
import X.C13JG;
import X.C13JS;
import X.C13JV;
import X.C13JY;
import X.C13JZ;
import X.C20031713Jg;
import X.C780100Uc9;
import X.C780120UcB;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ugc.android.clientai.lang.exception.LangForwardException;
import com.ugc.android.clientai.lang.exception.LangModelException;
import com.ugc.android.clientai.lang.message.Message;
import com.ugc.android.clientai.lang.model.engine.EngineState;
import com.ugc.android.clientai.lang.model.engine.ILangEngineReflect;
import com.ugc.android.clientai.lang.model.engine.LangEnginePerfCallback;
import com.ugc.android.clientai.lang.request.ChatCompletionRequest;
import com.ugc.android.clientai.lang.response.ChatCompletionResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class ByteLangDeviceExecution {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final Class<? extends ILangEngineReflect> LIZIZ;
    public final C13JG LIZJ;
    public final String LIZLLL;
    public volatile EngineState LJ;
    public final Lazy LJFF;
    public final C13JV LJI;

    public final ILangEngineReflect LIZIZ() {
        return (ILangEngineReflect) this.LJFF.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r9 = this;
            com.ugc.android.clientai.lang.model.engine.EngineState r1 = r9.LJ
            com.ugc.android.clientai.lang.model.engine.EngineState r0 = com.ugc.android.clientai.lang.model.engine.EngineState.MODEL_LOADED
            if (r1 != r0) goto L4e
            com.ugc.android.clientai.lang.model.engine.EngineState r1 = com.ugc.android.clientai.lang.model.engine.EngineState.NOT_INIT
            r9.LJ = r1
            com.ugc.android.clientai.lang.model.engine.ILangEngineReflect r0 = r9.LIZIZ()     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L20
            boolean r0 = r0.unloadModel()     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L21
        L16:
            r9.LJ = r1     // Catch: java.lang.Throwable -> L24
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L24
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L24
            goto L2c
        L20:
            r0 = 0
        L21:
            com.ugc.android.clientai.lang.model.engine.EngineState r1 = com.ugc.android.clientai.lang.model.engine.EngineState.ERROR     // Catch: java.lang.Throwable -> L24
            goto L16
        L24:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L2c:
            java.lang.Throwable r8 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r8 == 0) goto L4e
            X.13JV r1 = r9.LJI
            com.ugc.android.clientai.lang.exception.LangModelException r2 = new com.ugc.android.clientai.lang.exception.LangModelException
            X.13JG r0 = r9.LIZJ
            java.lang.String r3 = r0.LIZ()
            com.ugc.android.clientai.lang.model.engine.EngineState r4 = r9.LJ
            r5 = -1
            java.lang.String r7 = ""
            r2.<init>(r3, r4, r5, r7, r8)
            java.lang.String r0 = "unload model failed"
            r1.LIZ(r0, r2)
            com.ugc.android.clientai.lang.model.engine.EngineState r0 = com.ugc.android.clientai.lang.model.engine.EngineState.ERROR
            r9.LJ = r0
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugc.android.clientai.lang.forward.ByteLangDeviceExecution.LIZLLL():void");
    }

    public final void LIZJ() {
        Object objCreateFailure;
        EngineState engineState = this.LJ;
        EngineState engineState2 = EngineState.MODEL_LOADED;
        if (engineState == engineState2) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        File fileLIZIZ = C13JS.LIZIZ(this.LIZLLL, this.LIZ);
        if (fileLIZIZ != null && fileLIZIZ.exists()) {
            this.LIZJ.LIZ = C13JS.LIZIZ(this.LIZLLL, this.LIZ);
            if (this.LJ == EngineState.NOT_INIT || this.LJ == EngineState.ERROR) {
                boolean zInit = LIZIZ().init(this.LIZJ);
                if (zInit) {
                    this.LJ = EngineState.INIT;
                } else {
                    C13JV c13jv = this.LJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("engine init error ");
                    sb.append(zInit);
                    c13jv.LIZ(StringBuilderCache.release(sb), new LangModelException(this.LIZ, this.LJ, SystemClock.uptimeMillis() - jUptimeMillis, "", null));
                    return;
                }
            }
            if (this.LJ == engineState2) {
                return;
            }
            C13JV c13jv2 = this.LJI;
            String modelName = this.LIZJ.LIZ();
            EngineState status = this.LJ;
            ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 287);
            c13jv2.getClass();
            Intrinsics.checkNotNullParameter(modelName, "modelName");
            Intrinsics.checkNotNullParameter(status, "status");
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            try {
                objCreateFailure = (Pair) aLambdaS871S0100000_40.invoke();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                long j = new C780100Uc9(0, SystemClock.uptimeMillis() - jUptimeMillis2, false, c13jv2.LIZ, modelName, "load model failed").LIZJ;
                modelName = modelName;
                c13jv2.LIZ("load model failed", new LangModelException(modelName, status, j, "", thM1869exceptionOrNullimpl));
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                Pair pair = (Pair) objCreateFailure;
                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    C780100Uc9 c780100Uc9 = new C780100Uc9(-1, jUptimeMillis3, ((Boolean) pair.getFirst()).booleanValue(), c13jv2.LIZ, modelName, (String) pair.getSecond());
                    C13JZ c13jz = c13jv2.LIZJ;
                    if (c13jz != null) {
                        c13jz.LIZIZ(c780100Uc9);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load model failed with code ");
                    sb2.append((String) pair.getSecond());
                    c13jv2.LIZ(StringBuilderCache.release(sb2), new LangModelException(modelName, status, jUptimeMillis3, "", null));
                }
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Pair pair2 = (Pair) objCreateFailure;
            if (pair2 == null) {
                pair2 = new Pair(Boolean.FALSE, "get result null");
            }
            if (((Boolean) pair2.getFirst()).booleanValue()) {
                this.LJ = EngineState.MODEL_LOADED;
                this.LJI.LIZLLL = this.LIZJ;
                return;
            }
            return;
        }
        C13JV c13jv3 = this.LJI;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("load mode :");
        sb3.append(this.LIZ);
        sb3.append(" is not exist");
        c13jv3.LIZ(StringBuilderCache.release(sb3), new LangModelException(this.LIZ, this.LJ, -1L, "", null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [T, X.0UcB] */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, X.0UcB] */
    public final ChatCompletionResponse LIZ(ChatCompletionRequest chatRequest) {
        Object objCreateFailure;
        boolean z;
        String strLIZ;
        long j;
        long j2;
        Double dValueOf;
        int i;
        String strLIZ2;
        long j3;
        long j4;
        Double dValueOf2;
        int i2;
        long j5;
        double d;
        Intrinsics.checkNotNullParameter(chatRequest, "chatRequest");
        C13JV c13jv = this.LJI;
        EngineState status = this.LJ;
        ALambdaS513S0200000_40 aLambdaS513S0200000_40 = new ALambdaS513S0200000_40(this, chatRequest, 49);
        c13jv.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        SystemClock.uptimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            objCreateFailure = aLambdaS513S0200000_40.invoke(new LangEnginePerfCallback() { // from class: X.01gA
                /* JADX WARN: Type inference failed for: r3v1, types: [T, X.02ZL] */
                @Override // com.ugc.android.clientai.lang.model.engine.LangEnginePerfCallback
                public final void onPerformance(String perfString) {
                    int iIntValue;
                    float fFloatValue;
                    float fFloatValue2;
                    float fFloatValue3;
                    float fFloatValue4;
                    float fFloatValue5;
                    int iIntValue2;
                    float fFloatValue6;
                    float fFloatValue7;
                    float fFloatValue8;
                    Float floatOrNull;
                    Integer intOrNull;
                    Float floatOrNull2;
                    Float floatOrNull3;
                    Integer intOrNull2;
                    Float floatOrNull4;
                    Float floatOrNull5;
                    Float floatOrNull6;
                    Float floatOrNull7;
                    Float floatOrNull8;
                    Intrinsics.checkNotNullParameter(perfString, "perfString");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = StringsKt__StringsKt.split$default((CharSequence) perfString, new String[]{";"}, false, 0, 6, (Object) null).iterator();
                    while (true) {
                        iIntValue = 0;
                        if (!it.hasNext()) {
                            break;
                        }
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) it.next()).toString(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() >= 2) {
                            linkedHashMap.put(listSplit$default.get(0), listSplit$default.get(1));
                        }
                    }
                    Ref.ObjectRef<C02ZL> objectRef3 = objectRef2;
                    String str = (String) linkedHashMap.get("load_ms");
                    if (str != null && (floatOrNull8 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                        fFloatValue = floatOrNull8.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    String str2 = (String) linkedHashMap.get("prefill_ms");
                    if (str2 != null && (floatOrNull7 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str2)) != null) {
                        fFloatValue2 = floatOrNull7.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    String str3 = (String) linkedHashMap.get("prefill_tokens");
                    if (str3 != null && (floatOrNull6 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str3)) != null) {
                        fFloatValue3 = floatOrNull6.floatValue();
                    } else {
                        fFloatValue3 = 0.0f;
                    }
                    String str4 = (String) linkedHashMap.get("prefill_sample_ms");
                    if (str4 != null && (floatOrNull5 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str4)) != null) {
                        fFloatValue4 = floatOrNull5.floatValue();
                    } else {
                        fFloatValue4 = 0.0f;
                    }
                    String str5 = (String) linkedHashMap.get("decoding_ms");
                    if (str5 != null && (floatOrNull4 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str5)) != null) {
                        fFloatValue5 = floatOrNull4.floatValue();
                    } else {
                        fFloatValue5 = 0.0f;
                    }
                    String str6 = (String) linkedHashMap.get("decoding_tokens");
                    if (str6 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
                        iIntValue2 = intOrNull2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    String str7 = (String) linkedHashMap.get("decoding_sample_ms");
                    if (str7 != null && (floatOrNull3 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str7)) != null) {
                        fFloatValue6 = floatOrNull3.floatValue();
                    } else {
                        fFloatValue6 = 0.0f;
                    }
                    String str8 = (String) linkedHashMap.get("sample_ms");
                    if (str8 != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str8)) != null) {
                        fFloatValue7 = floatOrNull2.floatValue();
                    } else {
                        fFloatValue7 = 0.0f;
                    }
                    String str9 = (String) linkedHashMap.get("sample_tokens");
                    if (str9 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str9)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    String str10 = (String) linkedHashMap.get("total_ms");
                    if (str10 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str10)) != null) {
                        fFloatValue8 = floatOrNull.floatValue();
                    } else {
                        fFloatValue8 = 0.0f;
                    }
                    ?? c02zl = new C02ZL(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, iIntValue2, fFloatValue6, fFloatValue7, iIntValue, fFloatValue8);
                    c02zl.LJIIJ = linkedHashMap;
                    objectRef3.element = c02zl;
                }
            });
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        double d2 = 0.0d;
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            String str = c13jv.LIZ;
            C13JG c13jg = c13jv.LIZLLL;
            if (c13jg == null || (strLIZ2 = c13jg.LIZ()) == null) {
                strLIZ2 = "";
            }
            T t2 = objectRef2.element;
            C02ZL c02zl = (C02ZL) t2;
            if (c02zl != null) {
                j3 = (long) (c02zl.LIZIZ + c02zl.LIZLLL);
            } else {
                j3 = -1;
            }
            C02ZL c02zl2 = (C02ZL) t2;
            if (c02zl2 != null) {
                j4 = (long) c02zl2.LJIIIZ;
            } else {
                j4 = -1;
            }
            if (c02zl2 != null) {
                float f = c02zl2.LIZJ + c02zl2.LJFF;
                float f2 = c02zl2.LJIIIZ;
                if (f2 > 0.0f) {
                    d = (f * 1000.0d) / f2;
                } else {
                    d = 0.0d;
                }
                dValueOf2 = Double.valueOf(d);
            } else {
                dValueOf2 = null;
            }
            String strValueOf = String.valueOf(dValueOf2);
            C02ZL c02zl3 = (C02ZL) objectRef2.element;
            if (c02zl3 != null) {
                i2 = (int) (c02zl3.LIZJ + c02zl3.LJFF);
            } else {
                i2 = -1;
            }
            ?? c780120UcB = new C780120UcB(str, strLIZ2, j3, j4, false, strValueOf, i2, "forward failed", 0);
            c780120UcB.LJIIIZ = (C02ZL) objectRef2.element;
            objectRef.element = c780120UcB;
            C02ZL c02zl4 = (C02ZL) objectRef2.element;
            if (c02zl4 != null) {
                j5 = (long) c02zl4.LJIIIZ;
            } else {
                j5 = -1;
            }
            LangForwardException langForwardException = new LangForwardException(status, j5, chatRequest, "", null);
            C13JY c13jy = c13jv.LIZIZ;
            if (c13jy != null) {
                c13jy.LIZ(langForwardException);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(langForwardException);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            boolean z2 = objCreateFailure instanceof String;
            int i3 = 0;
            if (z2 && (!StringsKt__StringsKt.isBlank((CharSequence) objCreateFailure))) {
                z = true;
                i3 = -1;
            } else {
                z = false;
                if (z2 && StringsKt__StringsKt.isBlank((CharSequence) objCreateFailure)) {
                    i3 = 1;
                }
            }
            String str2 = c13jv.LIZ;
            C13JG c13jg2 = c13jv.LIZLLL;
            if (c13jg2 == null || (strLIZ = c13jg2.LIZ()) == null) {
                strLIZ = "";
            }
            T t3 = objectRef2.element;
            C02ZL c02zl5 = (C02ZL) t3;
            if (c02zl5 != null) {
                j = (long) (c02zl5.LIZIZ + c02zl5.LIZLLL);
            } else {
                j = -1;
            }
            C02ZL c02zl6 = (C02ZL) t3;
            if (c02zl6 != null) {
                j2 = (long) c02zl6.LJIIIZ;
                float f3 = c02zl6.LIZJ + c02zl6.LJFF;
                float f4 = c02zl6.LJIIIZ;
                if (f4 > 0.0f) {
                    d2 = (f3 * 1000.0d) / f4;
                }
                dValueOf = Double.valueOf(d2);
            } else {
                j2 = -1;
                dValueOf = null;
            }
            String strValueOf2 = String.valueOf(dValueOf);
            C02ZL c02zl7 = (C02ZL) objectRef2.element;
            if (c02zl7 != null) {
                i = (int) (c02zl7.LIZJ + c02zl7.LJFF);
            } else {
                i = -1;
            }
            ?? c780120UcB2 = new C780120UcB(str2, strLIZ, j, j2, z, strValueOf2, i, null, i3);
            c780120UcB2.LJIIIZ = (C02ZL) objectRef2.element;
            C13JY c13jy2 = c13jv.LIZIZ;
            if (c13jy2 != 0) {
                c13jy2.LIZIZ(c780120UcB2);
            }
            objectRef.element = c780120UcB2;
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Pair pair = TuplesKt.to(objCreateFailure, objectRef.element);
        if (pair.getFirst() == null) {
            return null;
        }
        C20031713Jg c20031713Jg = ChatCompletionResponse.Companion;
        String str3 = (String) pair.getFirst();
        if (str3 == null) {
            str3 = "";
        }
        AbstractC780110UcA abstractC780110UcA = (AbstractC780110UcA) pair.getSecond();
        c20031713Jg.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Message.Companion.getClass();
        return new ChatCompletionResponse(jCurrentTimeMillis, false, CollectionsKt__CollectionsJVMKt.listOf(new ChatCompletionResponse.Choice(new Message(Message.Role.ASSISTANT, str3), null, true, null)), abstractC780110UcA);
    }

    public ByteLangDeviceExecution(String modelName, Class<? extends ILangEngineReflect> engineReflect, C13JG modelParamInstance, String scene, C13JY c13jy, C13JZ c13jz) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(engineReflect, "engineReflect");
        Intrinsics.checkNotNullParameter(modelParamInstance, "modelParamInstance");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = modelName;
        this.LIZIZ = engineReflect;
        this.LIZJ = modelParamInstance;
        this.LIZLLL = scene;
        this.LJ = EngineState.NOT_INIT;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 286));
        this.LJI = new C13JV(LIZIZ().getName(), c13jy, c13jz);
    }
}
