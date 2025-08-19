package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("c2_rec_back_btn_opt")
/* loaded from: classes14.dex */
public final class C2RecBackBtnAnimExp {

    @Group(isDefault = true, value = "线上")
    public static final C2RecBackBtnExp LIZ = new C2RecBackBtnExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(184));

    public static boolean LIZ() {
        Integer btnFoldEnable = ((C2RecBackBtnExp) LIZIZ.getValue()).getBtnFoldEnable();
        if (btnFoldEnable != null && btnFoldEnable.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer newAnimEnable = ((C2RecBackBtnExp) LIZIZ.getValue()).getNewAnimEnable();
        if (newAnimEnable != null && newAnimEnable.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        List<String> foldForeverScene;
        if (str == null || (foldForeverScene = ((C2RecBackBtnExp) LIZIZ.getValue()).getFoldForeverScene()) == null || !foldForeverScene.contains(str)) {
            return false;
        }
        return true;
    }
}
