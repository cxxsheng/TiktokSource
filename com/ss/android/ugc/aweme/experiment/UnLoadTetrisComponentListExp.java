package com.ss.android.ugc.aweme.experiment;

import X.AnonymousClass0302;
import X.C8251034c;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("un_load_tetris_component_List")
/* loaded from: classes12.dex */
public final class UnLoadTetrisComponentListExp {

    @Group(isDefault = true, value = "list")
    public static final C8251034c LIZ = new C8251034c(false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(252));

    public static boolean LIZ() {
        List<AnonymousClass0302> listLIZIZ;
        Lazy lazy = LIZIZ;
        if (!((C8251034c) lazy.getValue()).LIZ() || (listLIZIZ = ((C8251034c) lazy.getValue()).LIZIZ()) == null || listLIZIZ.isEmpty()) {
            return false;
        }
        return true;
    }
}
