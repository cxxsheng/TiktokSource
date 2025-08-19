package com.bytedance.im.core.internal.link.handler.conversation;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ConversationRequestHelper {
    static {
        new ConversationRequestHelper();
    }

    @JvmStatic
    public static final Map<String, String> LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_from", str));
    }
}
