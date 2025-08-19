package com.ss.android.ugc.aweme.experiment;

import X.C685602fD;
import X.C978530bSi;
import X.RunnableC685702fE;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("commit_opt_scene_ab")
/* loaded from: classes.dex */
public final class CommitOptSceneAB {
    public static boolean LIZJ;

    @Group(isDefault = true, value = "关")
    public static final C685602fD LIZ = new C685602fD(false, "", 5000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<C685602fD>() { // from class: com.ss.android.ugc.aweme.experiment.CommitOptSceneAB$commitConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C685602fD invoke() {
            ABManager aBManager = ABManager.getInstance();
            C685602fD c685602fD = CommitOptSceneAB.LIZ;
            C685602fD c685602fD2 = (C685602fD) aBManager.getValueSafely(true, "commit_opt_scene_ab", 31744, C685602fD.class, c685602fD);
            if (c685602fD2 == null) {
                C685602fD c685602fD3 = CommitOptSceneAB.LIZ;
                return c685602fD;
            }
            return c685602fD2;
        }
    });
    public static final RunnableC685702fE LIZLLL = RunnableC685702fE.a;

    @JvmStatic
    public static final void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = LIZIZ;
        if (((C685602fD) lazy.getValue()).LIZJ() && !TextUtils.isEmpty(((C685602fD) lazy.getValue()).LIZ())) {
            String strLIZ = ((C685602fD) lazy.getValue()).LIZ();
            Intrinsics.checkNotNull(strLIZ);
            if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) scene, false, 2, (Object) null)) {
                return;
            }
            LIZJ = true;
            C978530bSi c978530bSi = C978530bSi.LIZ;
            RunnableC685702fE runnableC685702fE = LIZLLL;
            c978530bSi.getClass();
            C978530bSi.LIZ(runnableC685702fE);
        }
    }
}
