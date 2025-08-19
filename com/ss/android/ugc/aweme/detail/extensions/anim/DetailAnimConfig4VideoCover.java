package com.ss.android.ugc.aweme.detail.extensions.anim;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DetailAnimConfig4VideoCover extends DetailFeedAnimConfig {
    public final String LIZ;
    public final View LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailAnimConfig4VideoCover(String innerAwemeId, View viewToAnimate) {
        super(0);
        Intrinsics.checkNotNullParameter(innerAwemeId, "innerAwemeId");
        Intrinsics.checkNotNullParameter(viewToAnimate, "viewToAnimate");
        this.LIZ = innerAwemeId;
        this.LIZIZ = viewToAnimate;
    }
}
