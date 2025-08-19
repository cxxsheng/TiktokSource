package com.ss.android.ugc.aweme.sticker.types.composer;

import X.C0RQ2;
import X.C1827240xXb;
import X.C1828700xZx;
import X.C700330RSi;
import X.InterfaceC1762070vqU;
import X.InterfaceC1827660xYH;
import X.InterfaceC700130RRo;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.ComposerHelper;
import com.ss.android.ugc.effectmanager.effect.model.ComposerNode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ComposerStickerPresenter extends C0RQ2 implements StickerViewStateListener {
    public final Function0<String> b;
    public final AppCompatActivity c;
    public final ObjectContainer d;
    public final InterfaceC700130RRo e;
    public final InterfaceC1762070vqU f;
    public final C1827240xXb g;
    public final List<ComposerNode> h;
    public final C1828700xZx i;
    public final MutableLiveData<List<ComposerNode>> j;
    public Lazy<? extends InterfaceC1827660xYH> k;

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        Lazy<? extends InterfaceC1827660xYH> lazy;
        InterfaceC1827660xYH value;
        Lazy<? extends InterfaceC1827660xYH> lazy2 = this.k;
        if (lazy2 != null && lazy2.isInitialized() && (lazy = this.k) != null && (value = lazy.getValue()) != null) {
            value.hideStickerView();
        }
        clear();
    }

    public final void clear() {
        Lazy<? extends InterfaceC1827660xYH> lazy;
        InterfaceC1827660xYH value;
        Lazy<? extends InterfaceC1827660xYH> lazy2 = this.k;
        if (lazy2 != null && lazy2.isInitialized() && (lazy = this.k) != null && (value = lazy.getValue()) != null) {
            value.LIZJ();
        }
        this.i.clear();
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        if (this.k != null) {
            return;
        }
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS561S0200000_36(this, stickerView, 170));
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        if (effect != null && effect.getTypes() != null && effect.getTypes().contains("Composer")) {
            return true;
        }
        return false;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        InterfaceC1827660xYH value;
        InterfaceC1827660xYH value2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Lazy<? extends InterfaceC1827660xYH> lazy = this.k;
        if (lazy != null && (value2 = lazy.getValue()) != null) {
            value2.LJIILLIIL();
        }
        Effect effect = session.LIZ;
        ComposerNode composerMaterial = ComposerHelper.parseComposerMaterial(effect.getUnzipPath(), this.b.invoke(), new File(effect.getUnzipPath()).getParent());
        Lazy<? extends InterfaceC1827660xYH> lazy2 = this.k;
        if (lazy2 != null && (value = lazy2.getValue()) != null) {
            value.LIZIZ(composerMaterial);
        }
    }

    public ComposerStickerPresenter(Function0 effectSdkVersion, AppCompatActivity activity, ObjectContainer diContainer, InterfaceC700130RRo stickerDataManager, IEffectController composer, C1827240xXb configure) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.b = effectSdkVersion;
        this.c = activity;
        this.d = diContainer;
        this.e = stickerDataManager;
        this.f = composer;
        this.g = configure;
        this.h = new ArrayList();
        C1828700xZx c1828700xZx = new C1828700xZx(this);
        this.i = c1828700xZx;
        MutableLiveData<List<ComposerNode>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(c1828700xZx);
        this.j = mutableLiveData;
    }
}
