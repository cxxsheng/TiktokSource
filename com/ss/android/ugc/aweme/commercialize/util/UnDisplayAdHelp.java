package com.ss.android.ugc.aweme.commercialize.util;

import com.bytedance.keva.Keva;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class UnDisplayAdHelp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(244));
    public static boolean LIZIZ = true;
    public static String LIZJ;

    public static void LIZ(Set discardCidSet) {
        Intrinsics.checkNotNullParameter(discardCidSet, "discardCidSet");
        HashSet hashSet = new HashSet(discardCidSet);
        StringBuilder sb = new StringBuilder();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            Intrinsics.checkNotNull(l);
            sb.append(l.longValue());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(StringsKt__StringsKt.getLastIndex(sb));
        }
        LIZJ = sb.toString();
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeString("discard_cid_list_key", LIZJ);
    }
}
