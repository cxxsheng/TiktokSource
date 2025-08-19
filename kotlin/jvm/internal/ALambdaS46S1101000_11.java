package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS46S1101000_11 extends Lambda implements Function3 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S1101000_11(JsRuntimeService jsRuntimeService, String str, int i, int i2) {
        super(3);
        this.$t = i2;
        this.l1 = jsRuntimeService;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S1101000_11(JscCoreService jscCoreService, int i, String str, int i2) {
        super(3);
        this.$t = i2;
        this.l1 = jscCoreService;
        this.i2 = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S1101000_11 aLambdaS46S1101000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS46S1101000_11.l1;
            String tag = jsRuntimeService.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#sendMsgToJsCore event=");
            sb.append(aLambdaS46S1101000_11.s0);
            sb.append(" webId:");
            sb.append(aLambdaS46S1101000_11.i2);
            sb.append(" error");
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb), th);
        } else {
            JsRuntimeService jsRuntimeService2 = (JsRuntimeService) aLambdaS46S1101000_11.l1;
            String tag2 = jsRuntimeService2.getTAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#sendMsgToJsCore event=");
            sb2.append(aLambdaS46S1101000_11.s0);
            sb2.append(" webId:");
            sb2.append(aLambdaS46S1101000_11.i2);
            jsRuntimeService2.logInfo(tag2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S1101000_11 aLambdaS46S1101000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS46S1101000_11.l1;
        int i = aLambdaS46S1101000_11.i2;
        String str = aLambdaS46S1101000_11.s0;
        if (th != null) {
            JsRuntimeService jsRuntimeService = jscCoreService.mJsc;
            String tag = jscCoreService.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendLineUpDataToJsc webId:");
            sb.append(i);
            sb.append(" data:");
            sb.append(str);
            sb.append(" err:");
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb), th);
            return th;
        }
        JsRuntimeService jsRuntimeService2 = jscCoreService.mJsc;
        String tag2 = jscCoreService.getTAG();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendLineUpDataToJsc webId:");
        sb2.append(i);
        sb2.append(" success");
        jsRuntimeService2.logInfo(tag2, StringBuilderCache.release(sb2));
        return th;
    }
}
