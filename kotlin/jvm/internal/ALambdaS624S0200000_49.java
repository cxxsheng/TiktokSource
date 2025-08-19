package kotlin.jvm.internal;

import X.C1029870cnW;
import X.C2269391DlO;
import X.C2270201Dmh;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.JSModuleWrapper;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.SchemaFromDolphinInNative;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public class ALambdaS624S0200000_49 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS624S0200000_49(SchemaFromDolphinInNative schemaFromDolphinInNative, C2269391DlO c2269391DlO, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaFromDolphinInNative;
        this.l0 = c2269391DlO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS624S0200000_49(C2270201Dmh c2270201Dmh, C2269391DlO c2269391DlO, int i) {
        super(2);
        this.$t = i;
        this.l1 = c2270201Dmh;
        this.l0 = c2269391DlO;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS624S0200000_49(kotlin.jvm.internal.Ref.ObjectRef r3, kotlin.jvm.internal.Ref.ObjectRef<com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.Perform> r4, kotlin.jvm.internal.Ref.ObjectRef<com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.Perform> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 2: goto Lf;
                case 3: goto L5;
                case 4: goto Lf;
                case 5: goto Lf;
                case 6: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 2
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS624S0200000_49.<init>(kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean z;
        final String str = (String) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("js from gecko is ");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        Logger.i("ec_transfer_interceptor", StringBuilderCache.release(sb));
        final C2270201Dmh c2270201Dmh = (C2270201Dmh) aLambdaS624S0200000_49.l1;
        final C2269391DlO c2269391DlO = (C2269391DlO) aLambdaS624S0200000_49.l0;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.intercepter.SchemaFromDolphinInLynx$startJsWorker$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TransferModule transferModule;
                JSModuleManager moduleManager;
                JSModuleWrapper module;
                LIZLLL().LJI = System.currentTimeMillis();
                LIZLLL().LJIIIZ = zBooleanValue;
                if (str == null && !LJ().LIZIZ) {
                    LJ().LIZIZ = true;
                    LIZLLL().LIZIZ = true;
                    ECTransferInterceptorEvent eCTransferInterceptorEventLIZLLL = LIZLLL();
                    eCTransferInterceptorEventLIZLLL.getClass();
                    eCTransferInterceptorEventLIZLLL.LIZJ = "gecko错误";
                    C2269391DlO c2269391DlO2 = c2269391DlO;
                    C1029870cnW.LIZIZ(c2269391DlO2.LIZ, c2269391DlO2.LIZJ);
                    C2270201Dmh c2270201Dmh2 = c2270201Dmh;
                    Function0<Unit> function02 = c2269391DlO.LJFF;
                    c2270201Dmh2.getClass();
                    AbstractSchemaFromDolphin.LIZJ(function02);
                    LIZLLL().LIZ();
                } else {
                    LIZLLL().LJII = System.currentTimeMillis();
                    C2270201Dmh c2270201Dmh3 = c2270201Dmh;
                    if (c2270201Dmh3.LIZ == null) {
                        c2270201Dmh3.LIZ = AbstractSchemaFromDolphin.LIZIZ();
                    }
                    JsWorker jsWorker = c2270201Dmh.LIZ;
                    JSModule module2 = null;
                    if (jsWorker != null && (moduleManager = jsWorker.getModuleManager()) != null && (module = moduleManager.getModule("TransferModule")) != null) {
                        module2 = module.getModule();
                    }
                    if ((module2 instanceof TransferModule) && (transferModule = (TransferModule) module2) != null) {
                        C2270201Dmh c2270201Dmh4 = c2270201Dmh;
                        transferModule.setEvent(c2270201Dmh4.LIZLLL());
                        transferModule.setParams(c2270201Dmh4.LJ());
                    }
                    C2270201Dmh c2270201Dmh5 = c2270201Dmh;
                    JsWorker jsWorker2 = c2270201Dmh5.LIZ;
                    if (jsWorker2 != null) {
                        jsWorker2.setGlobalProperties(c2270201Dmh5.LIZ(c2269391DlO.LIZJ, c2270201Dmh5.LIZLLL(), c2269391DlO.LIZLLL));
                    }
                    LIZLLL().LJIIIIZZ = System.currentTimeMillis();
                    LIZLLL().LJIIJJI = System.currentTimeMillis();
                    JsWorker jsWorker3 = c2270201Dmh.LIZ;
                    if (jsWorker3 != null) {
                        jsWorker3.evaluateJavaScript(str);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        c2270201Dmh.getClass();
        AbstractSchemaFromDolphin.LJFF(function0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l1).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        if (zBooleanValue2) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l0).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l0).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        if (zBooleanValue2) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l1).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l1).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        if (zBooleanValue2) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l0).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l1).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        if (zBooleanValue2) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l0).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l1).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        if (zBooleanValue2) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l0).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$Perform] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l0).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        if (zBooleanValue2) {
            ((Ref.ObjectRef) aLambdaS624S0200000_49.l1).element = InfiniWindowsDealerView.Perform.IDLE;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS624S0200000_49 aLambdaS624S0200000_49, Object obj, Object obj2) {
        boolean z;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gecko in native type is ");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        com.ss.android.ugc.aweme.utils.Logger.i("ec_transfer_interceptor", StringBuilderCache.release(sb));
        ((SchemaFromDolphinInNative) aLambdaS624S0200000_49.l1).LIZLLL().LJI = System.currentTimeMillis();
        ((SchemaFromDolphinInNative) aLambdaS624S0200000_49.l1).LIZLLL().LJIIIZ = zBooleanValue;
        if (str == null) {
            SchemaFromDolphinInNative schemaFromDolphinInNative = (SchemaFromDolphinInNative) aLambdaS624S0200000_49.l1;
            C2269391DlO c2269391DlO = (C2269391DlO) aLambdaS624S0200000_49.l0;
            ECTransferInterceptorEvent eCTransferInterceptorEventLIZLLL = schemaFromDolphinInNative.LIZLLL();
            eCTransferInterceptorEventLIZLLL.getClass();
            eCTransferInterceptorEventLIZLLL.LIZJ = "gecko错误";
            schemaFromDolphinInNative.LJIIL(c2269391DlO);
        } else {
            SchemaFromDolphinInNative schemaFromDolphinInNative2 = (SchemaFromDolphinInNative) aLambdaS624S0200000_49.l1;
            C2269391DlO c2269391DlO2 = (C2269391DlO) aLambdaS624S0200000_49.l0;
            synchronized (schemaFromDolphinInNative2.LJIIJJI) {
                schemaFromDolphinInNative2.LJIIL = str;
                schemaFromDolphinInNative2.LJIIIZ(c2269391DlO2);
            }
        }
        return Unit.INSTANCE;
    }
}
