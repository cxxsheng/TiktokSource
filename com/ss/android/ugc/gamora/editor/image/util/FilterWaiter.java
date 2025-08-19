package com.ss.android.ugc.gamora.editor.image.util;

import X.C1395270mIs;
import X.C2268221DjV;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S0110000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterWaiter {
    public final LifecycleOwner LIZ;
    public final String LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final AObjectS166S0100000_29 LIZLLL;
    public Disposable LJ;

    public final void LIZJ() {
        C1395270mIs.LIZJ(0L, new ALambdaS860S0100000_29(this, 1193));
    }

    public final void LIZ() {
        MutableLiveData mutableLiveDataC9 = C2268221DjV.LIZ().LJJZZI().LJI().LJIIL().C9();
        if (((List) mutableLiveDataC9.getValue()) != null && (!r0.isEmpty())) {
            T value = mutableLiveDataC9.getValue();
            Intrinsics.checkNotNull(value);
            LIZIZ((List) value, false);
            return;
        }
        C1395270mIs.LIZJ(0L, new ALambdaS554S0200000_29((LiveData) mutableLiveDataC9, (LiveData<List<FilterBean>>) this, (FilterWaiter) 124));
    }

    public final void LIZIZ(List list, boolean z) {
        Object next;
        if (TextUtils.isEmpty(this.LIZIZ)) {
            C1395270mIs.LIZJ(500L, new ALambdaS141S0110000_29(this, z, 1));
            LIZJ();
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(String.valueOf(((FilterBean) next).getId()), this.LIZIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FilterBean filterBean = (FilterBean) next;
        if (filterBean != null) {
            this.LJ = C2268221DjV.LIZ().LJJZZI().LJI().LJIIZILJ(filterBean).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS98S0110000_29(this, z, 10), 148), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1157), 148));
        } else {
            C1395270mIs.LIZJ(500L, new ALambdaS141S0110000_29(this, z, 1));
            LIZJ();
        }
    }

    public FilterWaiter(ImageEditingRootScene lifecycleOwner, String str, Function1 func) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(func, "func");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = str;
        this.LIZJ = func;
        this.LIZLLL = new AObjectS166S0100000_29(this, 246);
    }
}
