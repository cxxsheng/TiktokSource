package com.bytedance.android.livesdk.revenue.room;

import X.C17NH;
import X.C17O1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class RevLiveMode$Companion$mapper$1 extends FunctionReferenceImpl implements Function1<RevLiveMode, C17NH> {
    public RevLiveMode$Companion$mapper$1(Object obj) {
        super(1, obj, C17O1.class, "mapLiveMode", "mapLiveMode(Lcom/bytedance/android/livesdk/revenue/room/RevLiveMode;)Lcom/bytedance/android/livesdkapi/depend/model/live/ILiveMode;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C17NH invoke(RevLiveMode p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C17O1) this.receiver).iQ(p0);
    }
}
