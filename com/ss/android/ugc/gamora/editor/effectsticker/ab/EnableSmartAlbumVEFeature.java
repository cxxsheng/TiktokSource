package com.ss.android.ugc.gamora.editor.effectsticker.ab;

import X.C0TRM;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("enable_album_auto_film_ve_feature")
/* loaded from: classes32.dex */
public final class EnableSmartAlbumVEFeature {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(748));

    public static boolean LIZ() {
        if (C0TRM.LJIJI() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
