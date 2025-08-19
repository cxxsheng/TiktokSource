package com.ss.android.ugc.aweme.sticker.generic.view.tab;

import X.C1369710lde;
import X.C1825480xUl;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectCategoryViewProvider implements IGenericEffectCategoryViewProvider<C1369710lde, Fragment> {
    public final Function1<String, IGenericCategoryView<C1369710lde, Fragment>> LIZ;
    public final HashMap<String, IGenericCategoryView<C1369710lde, Fragment>> LIZIZ;

    public GenericEffectCategoryViewProvider() {
        this(null, 1, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider
    public final IGenericCategoryView<C1369710lde, Fragment> get(String str) {
        IGenericCategoryView<C1369710lde, Fragment> iGenericCategoryViewInvoke;
        IGenericCategoryView<C1369710lde, Fragment> iGenericCategoryView = this.LIZIZ.get(str);
        if (iGenericCategoryView == null) {
            Function1<String, IGenericCategoryView<C1369710lde, Fragment>> function1 = this.LIZ;
            if (function1 == null || (iGenericCategoryViewInvoke = function1.invoke(str)) == null) {
                return new C1825480xUl();
            }
            return iGenericCategoryViewInvoke;
        }
        return iGenericCategoryView;
    }

    public void addCategory(String category, IGenericCategoryView<C1369710lde, ? extends Fragment> categoryView) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(categoryView, "categoryView");
        this.LIZIZ.put(category, categoryView);
    }

    public GenericEffectCategoryViewProvider(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.LIZ = (i & 1) != 0 ? null : function1;
        this.LIZIZ = new HashMap<>();
    }
}
