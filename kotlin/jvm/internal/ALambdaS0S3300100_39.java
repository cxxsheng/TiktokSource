package kotlin.jvm.internal;

import X.C19862012gh;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.bridge.douplus.DouplusShowResultMethod;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS0S3300100_39 extends Lambda implements Function1 {
    public final int $t;
    public long j6;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3300100_39 aLambdaS0S3300100_39, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS0S3300100_39.l3;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i == 4) {
            ((DouplusShowResultMethod) aLambdaS0S3300100_39.l5).LIZLLL(false, aLambdaS0S3300100_39.j6, aLambdaS0S3300100_39.s2, aLambdaS0S3300100_39.s0, aLambdaS0S3300100_39.s1, (JSONObject) aLambdaS0S3300100_39.l4);
            ((DouplusShowResultMethod) aLambdaS0S3300100_39.l5).LIZIZ();
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125b0).show();
            EventBusWrapper.post(new C19862012gh("order_check"));
        } else {
            ((DouplusShowResultMethod) aLambdaS0S3300100_39.l5).LIZJ(i, aLambdaS0S3300100_39.j6, aLambdaS0S3300100_39.s0, aLambdaS0S3300100_39.s2, aLambdaS0S3300100_39.s1, (JSONObject) aLambdaS0S3300100_39.l4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3300100_39 aLambdaS0S3300100_39, Object obj) throws JSONException {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS0S3300100_39.l3;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i == 4) {
            ((JSONObject) aLambdaS0S3300100_39.l4).put("task_id", aLambdaS0S3300100_39.s2);
            ((JSONObject) aLambdaS0S3300100_39.l4).put("order_id", aLambdaS0S3300100_39.s0);
            ((JSONObject) aLambdaS0S3300100_39.l4).put("seq_id", aLambdaS0S3300100_39.s1);
            ((com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3300100_39.l5).LJIIJJI((JSONObject) aLambdaS0S3300100_39.l4, aLambdaS0S3300100_39.j6, false);
            ((com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3300100_39.l5).LJIIIIZZ();
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125b0).show();
            EventBusWrapper.post(new C19862012gh("order_check"));
        } else {
            ((com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3300100_39.l5).LJIIIZ(i, aLambdaS0S3300100_39.j6, aLambdaS0S3300100_39.s2, aLambdaS0S3300100_39.s0, aLambdaS0S3300100_39.s1, (JSONObject) aLambdaS0S3300100_39.l4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3300100_39(Ref.IntRef intRef, JSONObject jSONObject, String str, String str2, String str3, com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod douplusShowResultMethod, long j, int i) {
        super(1);
        this.$t = i;
        this.l3 = intRef;
        this.l4 = jSONObject;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l5 = douplusShowResultMethod;
        this.j6 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3300100_39(Ref.IntRef intRef, DouplusShowResultMethod douplusShowResultMethod, long j, String str, String str2, String str3, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l3 = intRef;
        this.l5 = douplusShowResultMethod;
        this.j6 = j;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = jSONObject;
    }
}
