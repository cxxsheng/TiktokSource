package com.ss.android.ugc.aweme.im.business.refmsgpage;

import X.C1729720v0J;
import X.C1787740wVt;
import X.InterfaceC1712690uYq;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RefMsgNameOptHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(441));

    public static String LIZ(RefMsgHint refMsgHint, Object obj, Message msg, String str, boolean z, Function2 function2) {
        String refMsgUid;
        Intrinsics.checkNotNullParameter(refMsgHint, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Lazy lazy = LIZ;
        String str2 = (String) ((HashMap) lazy.getValue()).get(refMsgHint.getRefMsgUid());
        if (str2 != null) {
            return IMUserExtKt.LIZ(str2, z);
        }
        InterfaceC1712690uYq.LIZ.getClass();
        C1787740wVt c1787740wVt = new C1787740wVt(obj, msg, function2);
        String strLIZIZ = C1729720v0J.LIZIZ(refMsgHint, str, c1787740wVt);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        if (!c1787740wVt.LJFF() && strLIZIZ.length() > 0 && (refMsgUid = refMsgHint.getRefMsgUid()) != null) {
            ((HashMap) lazy.getValue()).put(refMsgUid, strLIZIZ);
        }
        return IMUserExtKt.LIZ(strLIZIZ, z);
    }
}
