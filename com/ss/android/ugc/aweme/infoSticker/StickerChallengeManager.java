package com.ss.android.ugc.aweme.infoSticker;

import X.C0RQX;
import X.C0S02;
import X.C1375530ln2;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerChallengeManager implements C0S02 {
    public final FragmentActivity a;
    public final VideoPublishEditModel b;
    public final Lazy c;

    public final StickerChallenge LIZIZ() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StickerChallenge) value;
    }

    public StickerChallengeManager(FragmentActivity context, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = context;
        this.b = model;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 112));
    }

    @Override // X.C0S02
    public final void LIZ(FragmentActivity activity, Effect effect, Scene scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(scene, "scene");
        new C1375530ln2(activity, C0RQX.LIZJ(effect)).LIZ(new ALambdaS240S0300000_17(this, effect, scene, 5));
    }
}
