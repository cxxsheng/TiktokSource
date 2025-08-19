package com.ss.android.ugc.aweme.search.common.ambient.property;

import X.C0YJD;
import X.C2038507rw;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class ECPropertyManager extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public WeakReference<FragmentActivity> a;
    public ECBgScrollHelper b;
    public WeakReference<Fragment> c;
    public Integer d;
    public final Lazy e;
    public boolean f;
    public int g;
    public final Lazy h;
    public final Lazy i;

    public ECPropertyManager() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 793));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 794));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 795));
    }

    public final void release() {
        Fragment fragment;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        WeakReference<FragmentActivity> weakReference = this.a;
        Fragment fragment2 = null;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<Fragment> weakReference2 = this.c;
            if (weakReference2 != null) {
                fragment = weakReference2.get();
            } else {
                fragment = null;
            }
            ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(fragment);
            if (eCSearchViewModelLIZ != null && (nextLiveDataZk1 = eCSearchViewModelLIZ.Zk1()) != null) {
                nextLiveDataZk1.removeObserver((Observer) this.e.getValue());
            }
        }
        WeakReference<FragmentActivity> weakReference3 = this.a;
        if (weakReference3 != null && weakReference3.get() != null) {
            WeakReference<Fragment> weakReference4 = this.c;
            if (weakReference4 != null) {
                fragment2 = weakReference4.get();
            }
            ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(fragment2);
            if (eCSearchTabViewModelLIZ != null) {
                LiveData liveData = (LiveData) eCSearchTabViewModelLIZ.g.getValue();
                if (liveData != null) {
                    liveData.removeObserver((Observer) this.h.getValue());
                }
                LiveData liveData2 = (LiveData) eCSearchTabViewModelLIZ.e.getValue();
                if (liveData2 != null) {
                    liveData2.removeObserver((Observer) this.i.getValue());
                }
            }
        }
    }
}
