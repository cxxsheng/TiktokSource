package kotlin.jvm.internal;

import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdk.interactivity.interactive.utils.LiveInteractiveUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class ALambdaS0S1100101_3 extends Lambda implements Function1 {
    public final int $t;
    public float f3;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1100101_3 aLambdaS0S1100101_3, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", aLambdaS0S1100101_3.s0);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("room_id", String.valueOf(((LiveInteractiveAnnieXHelper) aLambdaS0S1100101_3.l1).LJIIIIZZ()));
        jSONObject2.put("time_point", aLambdaS0S1100101_3.j2);
        jSONObject2.put("speed", aLambdaS0S1100101_3.f3);
        jSONObject2.put("sei_ts", LiveInteractiveUtils.LIZJ(((LiveInteractiveAnnieXHelper) aLambdaS0S1100101_3.l1).b));
        jSONObject2.put(MiPushMessage.KEY_EXTRA, (JSONObject) obj);
        jSONObject.put("data", jSONObject2);
        jSONObject.put("log", ((LiveInteractiveAnnieXHelper) aLambdaS0S1100101_3.l1).LJ());
        for (Map.Entry<String, String> entry : ((LiveInteractiveAnnieXHelper) aLambdaS0S1100101_3.l1).LJI().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1100101_3 aLambdaS0S1100101_3, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", aLambdaS0S1100101_3.s0);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("room_id", String.valueOf(((LiveInteractiveHelper) aLambdaS0S1100101_3.l1).LJIIIIZZ()));
        jSONObject2.put("time_point", aLambdaS0S1100101_3.j2);
        jSONObject2.put("speed", aLambdaS0S1100101_3.f3);
        jSONObject2.put("sei_ts", LiveInteractiveUtils.LIZJ(((LiveInteractiveHelper) aLambdaS0S1100101_3.l1).b));
        jSONObject2.put(MiPushMessage.KEY_EXTRA, (JSONObject) obj);
        jSONObject.put("data", jSONObject2);
        jSONObject.put("log", ((LiveInteractiveHelper) aLambdaS0S1100101_3.l1).LJ());
        for (Map.Entry<String, String> entry : ((LiveInteractiveHelper) aLambdaS0S1100101_3.l1).LJI().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1100101_3(String str, LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, long j, float f, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = liveInteractiveAnnieXHelper;
        this.j2 = j;
        this.f3 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1100101_3(String str, LiveInteractiveHelper liveInteractiveHelper, long j, float f, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = liveInteractiveHelper;
        this.j2 = j;
        this.f3 = f;
    }
}
