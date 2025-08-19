package com.ss.android.ugc.aweme.search.visualsearch.adapter;

import X.C1194990h5q;
import X.C837910WnC;
import android.graphics.Bitmap;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseSelectorViewHolder extends RecyclerView.ViewHolder {
    public final String a;
    public final Lazy b;
    public final Lazy c;
    public final Map<String, Boolean> d;

    public abstract void h2(C837910WnC c837910WnC, int i, Integer num);

    public abstract void i2(int i, Integer num);

    public Bitmap j2() {
        return null;
    }

    public abstract String k2();

    public final VisualSearchResultViewModel m2() {
        return (VisualSearchResultViewModel) this.c.getValue();
    }

    public final VisualSearchViewModel o2() {
        return (VisualSearchViewModel) this.b.getValue();
    }

    public final String l2(C837910WnC c837910WnC) {
        String strLIZIZ;
        MutableLiveData<String> mutableLiveData;
        String value;
        VisualSearchResultViewModel visualSearchResultViewModelM2 = m2();
        if (visualSearchResultViewModelM2 == null || (mutableLiveData = visualSearchResultViewModelM2.d) == null || (value = mutableLiveData.getValue()) == null) {
            C1194990h5q c1194990h5q = c837910WnC.LIZIZ;
            if (c1194990h5q == null || (strLIZIZ = c1194990h5q.LIZIZ()) == null) {
                return "";
            }
            return strLIZIZ;
        }
        return value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSelectorViewHolder(View view, String tabType) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.a = tabType;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1025));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 675));
        this.d = new LinkedHashMap();
    }
}
