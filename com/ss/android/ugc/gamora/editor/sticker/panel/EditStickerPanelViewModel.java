package com.ss.android.ugc.gamora.editor.sticker.panel;

import X.C0S5B;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C693740R2z;
import X.InterfaceC1372970liu;
import X.InterfaceC1375510ln0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerRepository;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS111S1200000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS9S1010000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditStickerPanelViewModel extends JediViewModel<EditStickerPanelState> implements C0S5B, LifecycleOwner {
    public final EditStickerPanelScene a;
    public final boolean b;
    public final Lifecycle c;
    public final InfoStickerRepository d;
    public final CompositeDisposable e;
    public final Lazy f;

    public static final class TemperatureException extends Exception {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final InfoStickerRepositoryImpl Yk1() {
        return (InfoStickerRepositoryImpl) this.f.getValue();
    }

    @Override // X.C0S5B
    public final void fc() {
        setState(AFLambdaS387S0000000_29.get$arr$(431));
    }

    @Override // X.C0S5B
    public final void lH0() {
        setStateImmediate(AFLambdaS387S0000000_29.get$arr$(430));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.dispose();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditStickerPanelState(null, null, null, null, null, null, null, null, new C693740R2z());
    }

    @Override // X.C0S5B
    public final boolean LJIIIIZZ() {
        EditStickerPanelScene editStickerPanelScene = this.a;
        editStickerPanelScene.getClass();
        try {
            if (!SceneExtensionsKt.LIZIZ(editStickerPanelScene)) {
                if (((InterfaceC1372970liu) editStickerPanelScene.f13866Y.getValue()).LIZIZ()) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.edi42", "ispansho5", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C418520GMl.LIZIZ, "panel", e);
            return false;
        }
    }

    @Override // X.C0S5B
    public final void Nb(InterfaceC1375510ln0 onStickerSelectListener) {
        Intrinsics.checkNotNullParameter(onStickerSelectListener, "onStickerSelectListener");
        EditStickerPanelScene editStickerPanelScene = this.a;
        editStickerPanelScene.getClass();
        editStickerPanelScene.f = onStickerSelectListener;
    }

    @Override // X.C0S5B
    public final void we(boolean z) {
        setStateImmediate(new ALambdaS37S0010000_29(z, 30));
    }

    @Override // X.C0S5B
    public final void LJJLIIJ(String str, boolean z) {
        setState(new ALambdaS9S1010000_29(z, str, 3));
    }

    @Override // X.C0S5B
    public final void e4(Effect effect, String str, StickerMobParams stickerMobParams) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        setState(new ALambdaS111S1200000_29(effect, str, stickerMobParams, 9));
    }

    public EditStickerPanelViewModel(EditStickerPanelScene scene, boolean z, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = scene;
        this.b = z;
        this.c = lifecycle;
        this.d = new InfoStickerRepository(C2268221DjV.LIZIZ());
        this.e = new CompositeDisposable();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(755));
    }
}
