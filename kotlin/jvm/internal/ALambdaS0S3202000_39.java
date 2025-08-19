package kotlin.jvm.internal;

import X.C1EWE;
import X.InterfaceC19612711ha;
import android.content.Context;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ALambdaS0S3202000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public int i6;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3202000_39 aLambdaS0S3202000_39, Object obj) throws JSONException {
        C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", "取消预约请求成功");
        InterfaceC19612711ha interfaceC19612711ha = (InterfaceC19612711ha) aLambdaS0S3202000_39.l4;
        if (interfaceC19612711ha != null) {
            interfaceC19612711ha.onSuccess(null);
        }
        AudienceOrderEffect.Companion.LJI(aLambdaS0S3202000_39.i5, aLambdaS0S3202000_39.s1, aLambdaS0S3202000_39.s0, false, false, aLambdaS0S3202000_39.s2);
        AudienceOrderEffect.Companion.LJFF(aLambdaS0S3202000_39.i5, (Context) aLambdaS0S3202000_39.l3, aLambdaS0S3202000_39.i6, aLambdaS0S3202000_39.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3202000_39 aLambdaS0S3202000_39, Object obj) throws JSONException {
        C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", "取消预约请求成功");
        InterfaceC19612711ha interfaceC19612711ha = (InterfaceC19612711ha) aLambdaS0S3202000_39.l4;
        if (interfaceC19612711ha != null) {
            interfaceC19612711ha.onSuccess(null);
        }
        AudienceOrderEffect.Companion.LJI(aLambdaS0S3202000_39.i5, aLambdaS0S3202000_39.s1, aLambdaS0S3202000_39.s0, false, false, aLambdaS0S3202000_39.s2);
        AudienceOrderEffect.Companion.LJFF(aLambdaS0S3202000_39.i5, (Context) aLambdaS0S3202000_39.l3, aLambdaS0S3202000_39.i6, aLambdaS0S3202000_39.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3202000_39(InterfaceC19612711ha interfaceC19612711ha, String str, String str2, int i, String str3, Context context, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l4 = interfaceC19612711ha;
        this.s1 = str;
        this.s0 = str2;
        this.i5 = i;
        this.s2 = str3;
        this.l3 = context;
        this.i6 = i2;
    }
}
