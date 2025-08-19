package com.ss.android.ugc.aweme.openplatform.auth;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AuthLynxJsEventSubscriber implements JsEventSubscriber {
    public final AuthLevelViewModel a;
    public final String b;
    public final Lazy c;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0176 A[PHI: r10
      0x0176: PHI (r10v4 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:87:0x0174, B:85:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r21) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.auth.AuthLynxJsEventSubscriber.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
    }

    public AuthLynxJsEventSubscriber(AuthLevelViewModel authLevelViewModel, String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.a = authLevelViewModel;
        this.b = containerId;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 233));
    }

    public static void LIZ(AuthLynxJsEventSubscriber authLynxJsEventSubscriber, Map map) {
        authLynxJsEventSubscriber.getClass();
        Event event = new Event("openplatform_auth_native_event", System.currentTimeMillis(), null);
        event.setMapParams(map);
        event.setTargetContainerID(authLynxJsEventSubscriber.b);
        EventCenter.enqueueEvent(event);
    }
}
