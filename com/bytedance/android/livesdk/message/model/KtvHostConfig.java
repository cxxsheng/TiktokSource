package com.bytedance.android.livesdk.message.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class KtvHostConfig {
    public final int LIZ;
    public final int LIZIZ;

    public KtvHostConfig(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    public static final class UpdateMcStatus extends KtvHostConfig {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateMcStatus(int i, int i2, String userId, int i3) {
            super(i, i2);
            Intrinsics.checkNotNullParameter(userId, "userId");
        }
    }
}
