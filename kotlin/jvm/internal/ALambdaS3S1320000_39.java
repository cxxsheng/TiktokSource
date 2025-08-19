package kotlin.jvm.internal;

import X.C1F0T;
import X.InterfaceC2303931F0a;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS3S1320000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1320000_39 aLambdaS3S1320000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dialog", aLambdaS3S1320000_39.s0);
        jSONObject.put("isPage", aLambdaS3S1320000_39.z5);
        jSONObject.put("isContainer", aLambdaS3S1320000_39.z4);
        jSONObject.put("tree", ((C1F0T) ((Ref.ObjectRef) aLambdaS3S1320000_39.l3).element).toString());
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1320000_39 aLambdaS3S1320000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fragment", aLambdaS3S1320000_39.s0);
        jSONObject.put("isPage", aLambdaS3S1320000_39.z5);
        jSONObject.put("isContainer", aLambdaS3S1320000_39.z4);
        return jSONObject.put("tree", ((C1F0T) ((Ref.ObjectRef) aLambdaS3S1320000_39.l3).element).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1320000_39 aLambdaS3S1320000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("view", aLambdaS3S1320000_39.s0);
        jSONObject.put("isPage", aLambdaS3S1320000_39.z5);
        jSONObject.put("isContainer", aLambdaS3S1320000_39.z4);
        jSONObject.put("tree", ((C1F0T) ((Ref.ObjectRef) aLambdaS3S1320000_39.l3).element).toString());
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1320000_39(String str, Ref.ObjectRef objectRef, InterfaceC2303931F0a interfaceC2303931F0a, View view, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = objectRef;
        this.l1 = interfaceC2303931F0a;
        this.l2 = view;
        this.z5 = z;
        this.z4 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1320000_39(String str, Ref.ObjectRef objectRef, Fragment fragment, InterfaceC2303931F0a interfaceC2303931F0a, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = objectRef;
        this.l2 = fragment;
        this.l1 = interfaceC2303931F0a;
        this.z5 = z;
        this.z4 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1320000_39(String str, Ref.ObjectRef objectRef, InterfaceC2303931F0a interfaceC2303931F0a, Dialog dialog, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = objectRef;
        this.l1 = interfaceC2303931F0a;
        this.l2 = dialog;
        this.z5 = z;
        this.z4 = z2;
    }
}
