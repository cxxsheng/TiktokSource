package com.ss.android.ugc.aweme.visionsearch.model.viewmodel;

import X.AnonymousClass1032;
import X.C2271561Dot;
import X.C2271621Doz;
import X.C318920CVj;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PageFragmentViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final C2271561Dot a;
    public final MutableLiveData<C318920CVj> b;
    public final LiveData<C2271621Doz<AnonymousClass1032>> c;

    public PageFragmentViewModel(PageModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = new C2271561Dot(data);
        MutableLiveData<C318920CVj> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = Transformations.switchMap(mutableLiveData, new ALambdaS933S0100000_49(this, 281));
    }
}
