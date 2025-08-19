package com.ss.android.ugc.aweme.familiar.multitab.component;

import X.C039G;
import X.C0O4K;
import X.C972703kQ;
import X.C972803kR;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class FFPageReportComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final HashMap<String, Boolean> a = new HashMap<>();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 178));

    static {
        ArrayList arrayList = new ArrayList(1);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "FFPageReportComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Fragment fragment;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (fragment = getFragment()) != null) {
            C972803kR c972803kR = (C972803kR) this.b.getValue();
            if (c972803kR != null && (mutableLiveData2 = c972803kR.c) != null) {
                mutableLiveData2.observe(fragment, new C972703kQ(new ALambdaS885S0100000_1(this, 123)));
            }
            C972803kR c972803kR2 = (C972803kR) this.b.getValue();
            if (c972803kR2 != null && (mutableLiveData = c972803kR2.b) != null) {
                mutableLiveData.observe(fragment, new C972703kQ(new ALambdaS885S0100000_1(this, 124)));
            }
        }
    }
}
