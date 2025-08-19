package kotlin.jvm.internal;

import X.C028N;
import X.C041T;
import X.C20827716Vk;
import X.C20827816Vl;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class ALambdaS22S3100000_42 extends Lambda implements Function3 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S3100000_42 aLambdaS22S3100000_42, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        C20827816Vl c20827816Vl = (C20827816Vl) aLambdaS22S3100000_42.l3;
        String str = aLambdaS22S3100000_42.s0;
        String str2 = aLambdaS22S3100000_42.s1;
        String str3 = aLambdaS22S3100000_42.s2;
        c20827816Vl.getClass();
        StringBuilder sb = new StringBuilder();
        if (C028N.LIZ(str) && zBooleanValue) {
            sb.append("_biz_code_");
            sb.append(str);
        }
        if (C028N.LIZ(str2) && zBooleanValue2) {
            sb.append("_industry_biz_type_");
            sb.append(str2);
        }
        if (C028N.LIZ(str3) && zBooleanValue3) {
            sb.append("_product_type_");
            sb.append(str3);
        }
        String string = sb.toString();
        if (string.length() > 1) {
            String strSubstring = string.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S3100000_42 aLambdaS22S3100000_42, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        C20827716Vk c20827716Vk = (C20827716Vk) aLambdaS22S3100000_42.l3;
        String str = aLambdaS22S3100000_42.s0;
        String str2 = aLambdaS22S3100000_42.s1;
        String str3 = aLambdaS22S3100000_42.s2;
        c20827716Vk.getClass();
        StringBuilder sb = new StringBuilder();
        if (C041T.LIZ(str) && zBooleanValue) {
            sb.append("_biz_code_");
            sb.append(str);
        }
        if (C041T.LIZ(str2) && zBooleanValue2) {
            sb.append("_industry_biz_type_");
            sb.append(str2);
        }
        if (C041T.LIZ(str3) && zBooleanValue3) {
            sb.append("_product_type_");
            sb.append(str3);
        }
        String string = sb.toString();
        if (string.length() > 1) {
            Intrinsics.checkNotNull(string);
            String strSubstring = string.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S3100000_42(C20827716Vk c20827716Vk, String str, String str2, String str3, int i) {
        super(3);
        this.$t = i;
        this.l3 = c20827716Vk;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S3100000_42(C20827816Vl c20827816Vl, String str, String str2, String str3, int i) {
        super(3);
        this.$t = i;
        this.l3 = c20827816Vl;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
