package kotlin.jvm.internal;

import android.content.DialogInterface;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS117S1300000_28 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS117S1300000_28 aLambdaS117S1300000_28, Object obj, Object obj2) throws JSONException {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS117S1300000_28.l3).invoke(Boolean.valueOf(((Boolean) ((Function2) aLambdaS117S1300000_28.l1).invoke((ResolutionInfo) aLambdaS117S1300000_28.l2, aLambdaS117S1300000_28.s0)).booleanValue()));
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_select_4k", 1);
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_4k_dialog_choose", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS117S1300000_28 aLambdaS117S1300000_28, Object obj, Object obj2) throws JSONException {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS117S1300000_28.l3).invoke(Boolean.valueOf(((Boolean) ((Function2) aLambdaS117S1300000_28.l1).invoke((ResolutionInfo) aLambdaS117S1300000_28.l2, aLambdaS117S1300000_28.s0)).booleanValue()));
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_select_4k_to_xsg", 1);
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_4k_dialog_choose", jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S1300000_28(Function2 function2, Function2<? super ResolutionInfo, ? super String, Boolean> function22, ResolutionInfo resolutionInfo, String str, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = function2;
        this.l2 = function22;
        this.s0 = resolutionInfo;
        this.l3 = str;
    }
}
