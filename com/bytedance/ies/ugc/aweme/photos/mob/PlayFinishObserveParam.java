package com.bytedance.ies.ugc.aweme.photos.mob;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PlayFinishObserveParam {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final Function1<String, Integer> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Map<String, Object>> LJ;
    public final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayFinishObserveParam(Context context, LifecycleOwner lifecycleOwner, Function1<? super String, Integer> src, Function0<Unit> function0, Function0<? extends Map<String, ? extends Object>> function02, boolean z) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = src;
        this.LIZLLL = function0;
        this.LJ = function02;
        this.LJFF = z;
    }
}
