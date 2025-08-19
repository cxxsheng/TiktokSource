package com.bytedance.android.livesdk.message.linker;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes8.dex */
public final class MessageTypeKt {
    public static final boolean LIZ(MessageType messageType, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (messageType == null) {
            return false;
        }
        if (TextUtils.equals(messageType.getWsMethod(), method)) {
            return true;
        }
        String strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(StringsKt__StringsJVMKt.replaceFirst$default(method, "WebcastOpen", "", false, 4, (Object) null), "Webcast", "", false, 4, (Object) null);
        String wsMethod = messageType.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
        return Intrinsics.areEqual(StringsKt__StringsJVMKt.replaceFirst$default(StringsKt__StringsJVMKt.replaceFirst$default(wsMethod, "WebcastOpen", "", false, 4, (Object) null), "Webcast", "", false, 4, (Object) null), strReplaceFirst$default);
    }
}
