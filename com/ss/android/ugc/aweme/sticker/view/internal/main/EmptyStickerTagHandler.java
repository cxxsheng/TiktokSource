package com.ss.android.ugc.aweme.sticker.view.internal.main;

import X.InterfaceC708930Rke;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EmptyStickerTagHandler implements InterfaceC708930Rke {
    public static final EmptyStickerTagHandler LIZ = new EmptyStickerTagHandler();

    @Override // X.InterfaceC708930Rke
    public void isTagUpdated(Effect effect, IIsTagNeedUpdatedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC708930Rke
    public void isTagUpdated(EffectCategoryModel effectCategoryModel, IIsTagNeedUpdatedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC708930Rke
    public void updateTag(Effect effect, IUpdateTagListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC708930Rke
    public void updateTag(EffectCategoryModel effectCategoryModel, IUpdateTagListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
