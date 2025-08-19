package com.ss.android.ugc.aweme.feed.extend.digg;

import X.InterfaceC1328530kZE;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class DiggExtendEventHelper$disableSendDiggUpdateFailedEventKFunction$1 extends FunctionReferenceImpl implements Function1<InterfaceC1328530kZE, Boolean> {
    public static final DiggExtendEventHelper$disableSendDiggUpdateFailedEventKFunction$1 INSTANCE = new DiggExtendEventHelper$disableSendDiggUpdateFailedEventKFunction$1();

    public DiggExtendEventHelper$disableSendDiggUpdateFailedEventKFunction$1() {
        super(1, InterfaceC1328530kZE.class, "disableSendDiggUpdateFailedEvent", "disableSendDiggUpdateFailedEvent()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(InterfaceC1328530kZE p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.disableSendDiggUpdateFailedEvent());
    }
}
