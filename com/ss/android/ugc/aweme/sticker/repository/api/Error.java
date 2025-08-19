package com.ss.android.ugc.aweme.sticker.repository.api;

import X.AbstractC413940G4v;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Error extends AbstractC413940G4v<Throwable> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Error(int i, Map map, Throwable throwable) {
        super(i, 0, throwable, map);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
