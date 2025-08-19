package com.bytedance.sdk.xbridge.cn.service;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IContainerInstance {

    public static final class DefaultImpls {
        public static void sendEvent(IContainerInstance iContainerInstance, String eventName, Object obj) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        public static String sessionId(IContainerInstance iContainerInstance) {
            return "";
        }
    }

    String bid();

    Context context();

    void sendEvent(String str, Object obj);

    String sessionId();

    Uri uri();

    View view();
}
