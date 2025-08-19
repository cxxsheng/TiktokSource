package com.ss.android.ugc.aweme.detail.extensions.anim;

import android.view.View;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DetailCoverScaleInVHStyle extends DetailFeedAnimConfig {
    public final View LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailCoverScaleInVHStyle(View viewToAnim, UrlModel coverUrl, String aid) {
        super(0);
        Intrinsics.checkNotNullParameter(viewToAnim, "viewToAnim");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = viewToAnim;
        this.LIZIZ = coverUrl;
        this.LIZJ = aid;
    }
}
