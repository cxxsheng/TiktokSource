package com.ss.android.ugc.aweme.property;

import X.C1385740m3V;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("edit_page_add_beauty")
/* loaded from: classes24.dex */
public final class EditPageAddBeauty {

    @Group(isDefault = true, value = "默认配置")
    public static final C1385740m3V LIZ = new C1385740m3V(false, 1, 0.01f, "未识别到人脸或人脸过小", 2, true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(462));

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ().LIZJ();
    }

    public static C1385740m3V LIZIZ() {
        return (C1385740m3V) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ() && LIZIZ().LIZ() == 2) {
            return true;
        }
        return false;
    }
}
