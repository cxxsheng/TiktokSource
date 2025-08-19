package com.bytedance.im.core.internal.task.db;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class DbTaskThreadCheck extends MultiInstanceBaseObject {
    public static final Companion a = new Companion();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbTaskThreadCheck(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final class Companion {
        public static boolean LIZ(String str) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "create", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "drop", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "alter", false, 2, null)) {
                return false;
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3(com.bytedance.im.core.internal.task.db.DbOperation r11, com.bytedance.im.core.db.thread.DbType r12, final java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.task.db.DbTaskThreadCheck.g3(com.bytedance.im.core.internal.task.db.DbOperation, com.bytedance.im.core.db.thread.DbType, java.lang.String):void");
    }
}
