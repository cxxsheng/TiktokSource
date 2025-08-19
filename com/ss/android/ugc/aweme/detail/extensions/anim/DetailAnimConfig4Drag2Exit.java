package com.ss.android.ugc.aweme.detail.extensions.anim;

import android.view.View;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DetailAnimConfig4Drag2Exit extends DetailFeedAnimConfig {
    public final String LIZ;
    public final View LIZIZ;
    public final Boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final DragSwipeType LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailAnimConfig4Drag2Exit(String aid, View outView, Boolean bool, boolean z, boolean z2, DragSwipeType dragSwipeType, int i) {
        super(0);
        bool = (i & 4) != 0 ? Boolean.FALSE : bool;
        z = (i & 8) != 0 ? true : z;
        z2 = (i & 16) != 0 ? false : z2;
        dragSwipeType = (i & 32) != 0 ? null : dragSwipeType;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(outView, "outView");
        this.LIZ = aid;
        this.LIZIZ = outView;
        this.LIZJ = bool;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = dragSwipeType;
    }
}
