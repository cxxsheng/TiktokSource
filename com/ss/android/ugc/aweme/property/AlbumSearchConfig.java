package com.ss.android.ugc.aweme.property;

import X.C0QUJ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("album_search_config")
/* loaded from: classes9.dex */
public final class AlbumSearchConfig {

    @Group(isDefault = true)
    public static final C0QUJ LIZ = new C0QUJ(false, null, null, false, false, 0, 0, 0.0d, 0, 0, 1023, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(275));
    public static final String[] LIZJ = {"outer_tag", "people", "category", "location", "time"};

    public static C0QUJ LIZ() {
        return (C0QUJ) LIZIZ.getValue();
    }
}
