package com.ss.android.ugc.aweme.poi.share;

import X.C1017620cTl;
import X.C20686915qS;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int d = 0;
    public final PoiStruct a;
    public final PoiBundle b;
    public final C1017620cTl c;

    static {
        new C20686915qS();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSharePackage(SharePackage.Builder builder, PoiStruct poi, PoiBundle poiBundle) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(poi, "poi");
        this.a = poi;
        this.b = poiBundle;
        this.c = new C1017620cTl(poi);
    }
}
