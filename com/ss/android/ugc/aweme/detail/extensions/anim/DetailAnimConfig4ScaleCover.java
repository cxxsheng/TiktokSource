package com.ss.android.ugc.aweme.detail.extensions.anim;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DetailAnimConfig4ScaleCover extends DetailFeedAnimConfig {
    public final View LIZ;
    public final Aweme LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailAnimConfig4ScaleCover(View viewToAnim, Aweme aweme) {
        super(0);
        Intrinsics.checkNotNullParameter(viewToAnim, "viewToAnim");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = viewToAnim;
        this.LIZIZ = aweme;
    }
}
