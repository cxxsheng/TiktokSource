package kotlin.jvm.internal;

import X.C1435700nM5;
import X.C1486650ogG;
import X.InterfaceC1636390sZm;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.effect.composer.LiveComposerManagerB;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS6S2500000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2500000_30 aLambdaS6S2500000_30, Object obj) {
        LiveComposerManagerB.LJIJ(aLambdaS6S2500000_30.s0, aLambdaS6S2500000_30.s1, (Ref.IntRef) aLambdaS6S2500000_30.l4, (LiveComposerManagerB) aLambdaS6S2500000_30.l6, (List) aLambdaS6S2500000_30.l2, (List) aLambdaS6S2500000_30.l3, (StringBuilder) aLambdaS6S2500000_30.l5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2500000_30 aLambdaS6S2500000_30, Object obj) throws JSONException, IOException {
        JSONObject jSONObjectHandleGet;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FetchTimingSession fetchTimingSession = ((FetchV3Method) aLambdaS6S2500000_30.l6).timingSession;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordNetStartTiming();
        }
        if (it.hashCode() == 3446944 && it.equals("post")) {
            FetchV3Method fetchV3Method = (FetchV3Method) aLambdaS6S2500000_30.l6;
            String str = aLambdaS6S2500000_30.s1;
            Intrinsics.checkNotNull(str);
            jSONObjectHandleGet = fetchV3Method.handlePost(str, (JSONObject) aLambdaS6S2500000_30.l2, (JSONObject) ((Ref.ObjectRef) aLambdaS6S2500000_30.l5).element, (JSONObject) aLambdaS6S2500000_30.l4, aLambdaS6S2500000_30.s0, (JSONObject) aLambdaS6S2500000_30.l3);
        } else {
            FetchV3Method fetchV3Method2 = (FetchV3Method) aLambdaS6S2500000_30.l6;
            String str2 = aLambdaS6S2500000_30.s1;
            Intrinsics.checkNotNull(str2);
            jSONObjectHandleGet = fetchV3Method2.handleGet(str2, (JSONObject) aLambdaS6S2500000_30.l2, (JSONObject) ((Ref.ObjectRef) aLambdaS6S2500000_30.l5).element, aLambdaS6S2500000_30.s0, (JSONObject) aLambdaS6S2500000_30.l3);
        }
        FetchTimingSession fetchTimingSession2 = ((FetchV3Method) aLambdaS6S2500000_30.l6).timingSession;
        if (fetchTimingSession2 != null) {
            fetchTimingSession2.recordNetEndTiming();
        }
        InterfaceC1636390sZm interfaceC1636390sZm = (InterfaceC1636390sZm) C1486650ogG.LIZLLL(InterfaceC1636390sZm.class);
        if (interfaceC1636390sZm != null) {
            interfaceC1636390sZm.processRevenueApiResponse(aLambdaS6S2500000_30.s1, jSONObjectHandleGet);
        }
        return jSONObjectHandleGet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S2500000_30(String str, String str2, String str3, Ref.IntRef intRef, LiveComposerManagerB liveComposerManagerB, List<C1435700nM5> list, List<C1435700nM5> list2, StringBuilder sb) {
        super(1);
        this.$t = sb;
        this.s0 = str;
        this.s1 = str2;
        this.l4 = str3;
        this.l6 = intRef;
        this.l2 = liveComposerManagerB;
        this.l3 = list;
        this.l5 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S2500000_30(FetchV3Method fetchV3Method, FetchV3Method fetchV3Method2, String str, JSONObject jSONObject, Ref.ObjectRef<JSONObject> objectRef, JSONObject jSONObject2, String str2, JSONObject jSONObject3) {
        super(1);
        this.$t = jSONObject3;
        this.l6 = fetchV3Method;
        this.s1 = fetchV3Method2;
        this.l2 = str;
        this.l5 = jSONObject;
        this.l4 = objectRef;
        this.s0 = jSONObject2;
        this.l3 = str2;
    }
}
