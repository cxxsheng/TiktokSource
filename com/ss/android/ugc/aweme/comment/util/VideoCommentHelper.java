package com.ss.android.ugc.aweme.comment.util;

import X.C10W6;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoCommentHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(219));

    @JvmStatic
    public static final boolean LIZ() {
        String uid;
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null) {
            uid = userLIZJ.getUid();
        } else {
            uid = null;
        }
        if (uid == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        int length = uid.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = uid.charAt(i);
            if (!TextUtils.isEmpty(uid)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Keva) value).getBoolean(string, false);
    }
}
