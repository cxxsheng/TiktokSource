package kotlin.jvm.internal;

import X.InterfaceC472570IYi;
import com.bytedance.ies.im.core.opt.PreloadMessageTask;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.common.UnslidableTaskExecutor;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS26S0001000_11 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0001000_11(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0001000_11 aLambdaS26S0001000_11, Object obj) {
        InterfaceC472570IYi it = (InterfaceC472570IYi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAppExit(aLambdaS26S0001000_11.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0001000_11 aLambdaS26S0001000_11, Object obj) throws JSONException {
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jSONObjectPut = extra.put("tech_type", aLambdaS26S0001000_11.i0);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "extra.put(MiniAppFileManager.TECH_TYPE, type)");
        return jSONObjectPut;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0001000_11 aLambdaS26S0001000_11, Object obj) {
        JSONObject metrics = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
        ((Map) PreloadMessageTask.LIZLLL.getValue()).put(Integer.valueOf(aLambdaS26S0001000_11.i0), metrics);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S0001000_11 aLambdaS26S0001000_11, Object obj) {
        Runnable runnable = (Runnable) ((HashMap) UnslidableTaskExecutor.LIZ).remove(Integer.valueOf(aLambdaS26S0001000_11.i0));
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }
}
