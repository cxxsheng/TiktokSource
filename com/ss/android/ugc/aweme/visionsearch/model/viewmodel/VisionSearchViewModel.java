package com.ss.android.ugc.aweme.visionsearch.model.viewmodel;

import X.C2269661Dlp;
import X.C2271551Dos;
import X.C2271621Doz;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.visionsearch.model.data.VisionSearchRsp;
import kotlin.jvm.internal.ALambdaS933S0100000_49;

/* loaded from: classes46.dex */
public final class VisionSearchViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final MutableLiveData<C2269661Dlp> a;
    public final LiveData<C2271621Doz<VisionSearchRsp>> b;
    public final C2271551Dos c;
    public final MutableLiveData<Boolean> d;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Dos] */
    public VisionSearchViewModel() {
        MutableLiveData<C2269661Dlp> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.c = new Object() { // from class: X.1Dos
        };
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        this.d = new MutableLiveData<>();
        this.b = Transformations.switchMap(mutableLiveData, new ALambdaS933S0100000_49(this, 282));
    }
}
