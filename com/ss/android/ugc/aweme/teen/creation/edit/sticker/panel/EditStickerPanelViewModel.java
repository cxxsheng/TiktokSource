package com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel;

import X.C693740R2z;
import X.InterfaceC1370190leQ;
import X.InterfaceC722100SEb;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.google.common.base.Function;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS9S1010000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditStickerPanelViewModel extends JediViewModel<EditStickerPanelState> implements InterfaceC722100SEb, LifecycleOwner {
    public final EditStickerPanelScene a;
    public final Lifecycle b;
    public final CompositeDisposable c;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // X.InterfaceC722100SEb
    public final void fc() {
        setState(AFLambdaS387S0000000_29.get$arr$(208));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.dispose();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditStickerPanelState(null, null, null, null, null, null, new C693740R2z());
    }

    @Override // X.InterfaceC722100SEb
    public final void pi0(InterfaceC1370190leQ onStickerSelectListener) {
        Intrinsics.checkNotNullParameter(onStickerSelectListener, "onStickerSelectListener");
        EditStickerPanelScene editStickerPanelScene = this.a;
        editStickerPanelScene.getClass();
        editStickerPanelScene.k = onStickerSelectListener;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0GqW] */
    public final void Yk1(ProviderEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Effect effect2 = new Function<ProviderEffect, Effect>() { // from class: X.0GqW
            @Override // com.google.common.base.Function
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final Effect apply(ProviderEffect providerEffect) {
                if (providerEffect == null) {
                    return new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                }
                Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                effect3.setEffectId(providerEffect.getId());
                String title = providerEffect.getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                effect3.setName(title);
                String path = providerEffect.getPath();
                if (path != null) {
                    str = path;
                }
                effect3.setUnzipPath(str);
                effect3.setEffectType(10);
                return effect3;
            }
        }.apply(effect);
        String extra = effect.getExtra();
        Intrinsics.checkNotNullParameter(effect2, "effect");
        setState(new ALambdaS154S1100000_29(effect2, extra, 15));
    }

    @Override // X.InterfaceC722100SEb
    public final void LJJLIIJ(String str, boolean z) {
        setState(new ALambdaS9S1010000_29(z, str, 1));
    }

    public EditStickerPanelViewModel(EditStickerPanelScene scene, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = scene;
        this.b = lifecycle;
        this.c = new CompositeDisposable();
    }
}
