package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.text.StringsKt__StringsKt;

@ABKey("ent_bill_schema_key_words")
/* loaded from: classes28.dex */
public final class EntBillSchemaKeyWords {

    @Group(isDefault = true, value = "配置")
    public static final String[] LIZ = {"ent_bill", "block_bill", "douyin_ent_bill"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(597));

    public static boolean LIZ(String str) {
        String[] strArr;
        if (str == null || (strArr = (String[]) LIZIZ.getValue()) == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
