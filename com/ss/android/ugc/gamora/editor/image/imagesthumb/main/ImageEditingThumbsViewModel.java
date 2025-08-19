package com.ss.android.ugc.gamora.editor.image.imagesthumb.main;

import X.C693740R2z;
import X.InterfaceC719750S5a;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageEditingThumbsViewModel extends JediViewModel<ImageEditingThumbsState> implements InterfaceC719750S5a {
    public final MutableLiveData<List<String>> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Float> d;

    @Override // X.InterfaceC719750S5a
    public final void Pf1() {
        this.c.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ImageEditingThumbsState(new C693740R2z());
    }

    @Override // X.InterfaceC719750S5a
    public final void show() {
        setState(AFLambdaS373S0000000_17.get$arr$(289));
    }

    public ImageEditingThumbsViewModel() {
        new MutableLiveData();
        this.d = new MutableLiveData<>();
    }

    @Override // X.InterfaceC719750S5a
    public final void fJ0(int i) {
        this.b.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC719750S5a
    public final void rV0(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setValue(data);
    }

    @Override // X.InterfaceC719750S5a
    public final void zm0(float f) {
        this.d.setValue(Float.valueOf(f));
    }
}
