package com.tt.miniapp.jsworker;

import com.bytedance.bdp.appbase.chain.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NoPreloadCreateEvent extends Event {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoPreloadCreateEvent(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
