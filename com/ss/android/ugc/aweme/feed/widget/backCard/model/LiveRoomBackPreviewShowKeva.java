package com.ss.android.ugc.aweme.feed.widget.backCard.model;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class LiveRoomBackPreviewShowKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(859));

    public static long LIZ() {
        return ((Keva) LIZ.getValue()).getLong("room_back_preview_show_last_time", 0L);
    }
}
