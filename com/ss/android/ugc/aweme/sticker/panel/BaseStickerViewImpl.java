package com.ss.android.ugc.aweme.sticker.panel;

import X.C0RGC;
import X.C0ROC;
import X.C0RS9;
import X.C0RSA;
import X.C0RVW;
import X.C699790RQg;
import X.InterfaceC1826580xWX;
import X.InterfaceC697260RGn;
import X.InterfaceC700110RRm;
import X.InterfaceC700130RRo;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.framework.services.StickerTagChangeData;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class BaseStickerViewImpl implements C0ROC {
    public final LifecycleOwner a;
    public final InterfaceC700130RRo b;
    public final MutableLiveData<Integer> c;
    public final MutableLiveData<IStickerService.FaceSticker> d;
    public final MutableLiveData<StickerTagChangeData> e;
    public final MutableLiveData<Boolean> f;
    public final List<StickerViewStateListener> g;
    public final List<C0RSA> h;
    public final C0RS9 i;
    public final Lazy j;
    public final C699790RQg k;

    @Override // X.C0ROC
    public final InterfaceC700110RRm VO() {
        return this.k;
    }

    @Override // X.C0ROC
    public final MutableLiveData gT() {
        return this.e;
    }

    @Override // X.C0ROC
    public final MutableLiveData uR() {
        return this.f;
    }

    @Override // X.InterfaceC697260RGn
    public final void hide() {
        LJ().hide();
    }

    @Override // X.InterfaceC697260RGn
    public final void prepare() {
        LJ().prepare();
    }

    @Override // X.InterfaceC697260RGn
    public final void show() {
        LJ().show();
    }

    @Override // X.InterfaceC697260RGn
    public final void showSearchStickerPanel() {
        LJ().showSearchStickerPanel();
    }

    @Override // X.C0RO6
    public final List<InterfaceC1826580xWX> LIZJ() {
        return LJ().LIZJ();
    }

    public final InterfaceC697260RGn LJ() {
        return (InterfaceC697260RGn) this.j.getValue();
    }

    @Override // X.InterfaceC697260RGn
    public final Observable<StickerViewState> LJLIL() {
        return LJ().LJLIL();
    }

    @Override // X.C0RS6
    public final Observable<Integer> LLLLZI() {
        return LJ().LLLLZI();
    }

    @Override // X.InterfaceC697260RGn
    public final C0RGC getStickerSearchView() {
        return LJ().getStickerSearchView();
    }

    @Override // X.InterfaceC697260RGn
    public final boolean isShowing() {
        return LJ().isShowing();
    }

    @Override // X.InterfaceC697260RGn
    public final View zo() {
        return LJ().zo();
    }

    @Override // X.InterfaceC697260RGn
    public final void I3(Function1<? super List<View>, Unit> function1) {
        LJ().I3(function1);
    }

    @Override // X.InterfaceC697260RGn
    public final void rb(boolean z) {
        LJ().rb(z);
    }

    @Override // X.InterfaceC697260RGn
    public final void sh(Function1<? super EffectCategoryModel, Boolean> function1) {
        LJ().sh(function1);
    }

    @Override // X.C0RS7
    public final void LIZ(List<? extends EffectCategoryModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJ().LIZ(list);
    }

    @Override // X.C0RO6
    public final void LIZIZ(InterfaceC1826580xWX stickerBarView) {
        Intrinsics.checkNotNullParameter(stickerBarView, "stickerBarView");
        LJ().LIZIZ(stickerBarView);
    }

    @Override // X.C0ROC
    public final void nF(Observer<StickerTagChangeData> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.observe(this.a, observer);
    }

    @Override // X.C0ROC
    public final void ES(StickerViewStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.g).contains(listener)) {
            ((ArrayList) this.g).add(listener);
        }
    }

    public final void LIZLLL(C0RVW stickerSelectedListener) {
        Intrinsics.checkNotNullParameter(stickerSelectedListener, "stickerSelectedListener");
        if (!((ArrayList) this.h).contains(stickerSelectedListener)) {
            ((ArrayList) this.h).add(stickerSelectedListener);
        }
    }

    @Override // X.C0RS8
    public final void Q0(int i, boolean z) {
        LJ().Q0(i, z);
    }

    @Override // X.C0RS6
    public final void l(int i, boolean z) {
        LJ().l(0, z);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0RS9] */
    public BaseStickerViewImpl(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.a = lifecycleOwner;
        this.b = stickerDataManager;
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new C0RSA() { // from class: X.0RS9
            @Override // X.C0RSA
            public final void LIZ(C700320RSh session) {
                Intrinsics.checkNotNullParameter(session, "session");
                Iterator it = ((ArrayList) this.LIZ.h).iterator();
                while (it.hasNext()) {
                    ((C0RSA) it.next()).LIZ(session);
                }
                this.LIZ.d.setValue(null);
            }

            @Override // X.C0RSA
            public final void LIZIZ(C700330RSi session) {
                Intrinsics.checkNotNullParameter(session, "session");
                Iterator it = ((ArrayList) this.LIZ.h).iterator();
                while (it.hasNext()) {
                    ((C0RSA) it.next()).LIZIZ(session);
                }
                this.LIZ.d.setValue(C1434690nKS.LIZIZ(session.LIZ));
            }
        };
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 874));
        this.k = new C699790RQg();
    }
}
