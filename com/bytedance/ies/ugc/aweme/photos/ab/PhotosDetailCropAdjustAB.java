package com.bytedance.ies.ugc.aweme.photos.ab;

import X.C1663400tHL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("PhotosDetailCropAdjustAB")
/* loaded from: classes28.dex */
public final class PhotosDetailCropAdjustAB {

    @Group(isDefault = true, value = "线上样式")
    public static final C1663400tHL LIZ = new C1663400tHL(0, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_square", "homepage_hangout"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(39));

    public static boolean LIZ(String str) {
        List<String> listLIZJ;
        Lazy lazy = LIZIZ;
        if (((C1663400tHL) lazy.getValue()).LIZ() != 1 || (listLIZJ = ((C1663400tHL) lazy.getValue()).LIZJ()) == null || !CollectionsKt___CollectionsKt.contains(listLIZJ, str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZJ;
        Lazy lazy = LIZIZ;
        if (((C1663400tHL) lazy.getValue()).LIZIZ() != 1 || (listLIZJ = ((C1663400tHL) lazy.getValue()).LIZJ()) == null || !CollectionsKt___CollectionsKt.contains(listLIZJ, str)) {
            return false;
        }
        return true;
    }
}
