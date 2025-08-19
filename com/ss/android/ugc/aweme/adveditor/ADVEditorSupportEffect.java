package com.ss.android.ugc.aweme.adveditor;

import X.C725500SRd;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("advance_editor_support_effect")
/* loaded from: classes10.dex */
public final class ADVEditorSupportEffect {
    public static final ADVEditorSupportEffect LIZ = new ADVEditorSupportEffect();

    @Group(isDefault = true, value = "close")
    public static final C725500SRd LIZIZ;
    public static final Lazy LIZJ;

    public static C725500SRd LIZ() {
        return (C725500SRd) LIZJ.getValue();
    }

    public static String LIZIZ() {
        String strLJFF = LIZ().LJFF();
        if (strLJFF == null) {
            return "hot";
        }
        return strLJFF;
    }

    public static int LIZJ() {
        return LIZ().LJII();
    }

    static {
        new C725500SRd(true, "gaobiantexiao", "hot", "basis", "ins", 0, 0, 20, 5, true, true, true);
        LIZIZ = new C725500SRd(false, "gaobiantexiao", "hot", "basis", "ins", 0, 0, 20, 5, true, true, true);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(9));
    }
}
