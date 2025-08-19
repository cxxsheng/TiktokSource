package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.aweme.services.StubServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StubServiceDelegateKt {
    public static final /* synthetic */ <T> T stubServiceDelegate() {
        StubServiceDelegate.Companion companion = StubServiceDelegate.Companion;
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) companion.create(Object.class);
    }
}
