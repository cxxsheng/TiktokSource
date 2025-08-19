package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.unicorn.UniApp;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsworker.JsWorker;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS199S0101000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S0101000_11(int i, UniApp.WebViewEvent webViewEvent, int i2) {
        super(2);
        this.$t = i2;
        this.i1 = i;
        this.l0 = webViewEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S0101000_11(JsRuntimeService jsRuntimeService, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = jsRuntimeService;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS199S0101000_11 aLambdaS199S0101000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            JsRuntime jsRuntime = (JsRuntime) aLambdaS199S0101000_11.l0;
            int i = aLambdaS199S0101000_11.i1;
            UniApp uniApp = jsRuntime.getUniApp();
            if (uniApp != null) {
                uniApp.webviewReady(i);
            }
            return null;
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS199S0101000_11 aLambdaS199S0101000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        it.webviewEvent(aLambdaS199S0101000_11.i1, (UniApp.WebViewEvent) aLambdaS199S0101000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS199S0101000_11 aLambdaS199S0101000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            JsWorker jsWorker = (JsWorker) aLambdaS199S0101000_11.l0;
            int i = aLambdaS199S0101000_11.i1;
            UniApp uniApp = jsWorker.uniApp;
            if (uniApp != null) {
                uniApp.webviewReady(i);
            }
            return null;
        }
        return event;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S0101000_11(JsWorker jsWorker, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = jsWorker;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS199S0101000_11 aLambdaS199S0101000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event != null) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS199S0101000_11.l0;
            int i = aLambdaS199S0101000_11.i1;
            String tag = jsRuntimeService.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#notifyWebViewReady failed webId=");
            sb.append(i);
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb), event);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS199S0101000_11 aLambdaS199S0101000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event != null) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS199S0101000_11.l0;
            int i = aLambdaS199S0101000_11.i1;
            String tag = jsRuntimeService.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#notifyWebViewReady failed webId=");
            sb.append(i);
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb), event);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS199S0101000_11(Accumulate accumulate, Accumulate<Integer> accumulate2, int i) {
        super(2);
        this.$t = i;
        this.l0 = accumulate;
        this.i1 = accumulate2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [C, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS199S0101000_11 aLambdaS199S0101000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode == DefLocalErrorCode.netError.code && ((Number) ((Accumulate) aLambdaS199S0101000_11.l0).acc).intValue() < aLambdaS199S0101000_11.i1) {
            Accumulate accumulate = (Accumulate) aLambdaS199S0101000_11.l0;
            accumulate.acc = Integer.valueOf(((Number) accumulate.acc).intValue() + 1);
            ((Accumulate) aLambdaS199S0101000_11.l0).fold();
        }
        return it;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S0101000_11(JsRuntime jsRuntime, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = jsRuntime;
        this.i1 = i;
    }
}
