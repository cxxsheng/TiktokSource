package com.ss.android.ugc.aweme.following.experiment;

import X.C01QI;
import X.C01QJ;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("following_category_item_settings")
/* loaded from: classes.dex */
public final class FollowingCategoryItemSettings {

    @Group(isDefault = true, value = "默认值")
    public static final C01QI LIZ = new C01QI(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FollowingCategoryItemSettings$value$2) new Function0<C01QI>() { // from class: com.ss.android.ugc.aweme.following.experiment.FollowingCategoryItemSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01QI invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01QI c01qi = FollowingCategoryItemSettings.LIZ;
            C01QI c01qi2 = (C01QI) settingsManager.getValueSafely("following_category_item_settings", C01QI.class, c01qi);
            if (c01qi2 != null) {
                return c01qi2;
            }
            return c01qi;
        }
    });

    @JvmStatic
    public static final int LIZ(String tag) {
        Object next;
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<C01QJ> listLIZ = ((C01QI) LIZIZ.getValue()).LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C01QJ) next).LIZLLL(), tag)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C01QJ c01qj = (C01QJ) next;
            if (c01qj != null) {
                return c01qj.LIZ();
            }
            return 0;
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZIZ(String tag) {
        Object next;
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<C01QJ> listLIZ = ((C01QI) LIZIZ.getValue()).LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C01QJ) next).LIZLLL(), tag)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C01QJ c01qj = (C01QJ) next;
            if (c01qj != null) {
                return c01qj.LIZIZ();
            }
            return false;
        }
        return false;
    }
}
