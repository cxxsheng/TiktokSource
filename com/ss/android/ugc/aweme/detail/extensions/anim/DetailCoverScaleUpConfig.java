package com.ss.android.ugc.aweme.detail.extensions.anim;

import X.C551540LdN;
import X.C555660Lk1;
import android.view.View;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes6.dex */
public final class DetailCoverScaleUpConfig extends DetailFeedAnimConfig {
    public final View LIZ;
    public final UrlModel LIZIZ;
    public final Float LIZJ;
    public final Float LIZLLL;
    public final String LJ;
    public final Aweme LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    public DetailCoverScaleUpConfig() {
        this(null, null, Float.valueOf(0.0f), Float.valueOf(0.0f), null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DetailCoverScaleUpConfig(View view, Aweme aweme) {
        Float fValueOf;
        Float fValueOf2;
        UrlModel urlModelLIZ = C555660Lk1.LIZ(aweme);
        if (C551540LdN.LIZIZ(aweme) != null) {
            fValueOf = Float.valueOf(r0.getWidth());
        } else {
            fValueOf = null;
        }
        if (C551540LdN.LIZIZ(aweme) != null) {
            fValueOf2 = Float.valueOf(r0.getHeight());
        } else {
            fValueOf2 = null;
        }
        this(view, urlModelLIZ, fValueOf, fValueOf2, aweme != null ? aweme.getAid() : null, aweme);
    }

    public DetailCoverScaleUpConfig(View view, UrlModel urlModel, Float f, Float f2, String str, Aweme aweme) {
        super(0);
        this.LIZ = view;
        this.LIZIZ = urlModel;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = str;
        this.LJFF = aweme;
        this.LJI = true;
        this.LJII = true;
        this.LJIIIIZZ = true;
    }
}
