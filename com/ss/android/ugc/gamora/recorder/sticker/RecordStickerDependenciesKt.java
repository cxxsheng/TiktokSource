package com.ss.android.ugc.gamora.recorder.sticker;

import X.AbstractC2274651Dts;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordStickerDependenciesKt {
    public static final Function1<Boolean, Boolean> LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new ALambdaS888S0100000_4(activity, 799);
    }

    public static final AwemeStickerPanelUiComponent LIZIZ(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        return new AwemeStickerPanelUiComponent(diContainer, parentScene, z, function1);
    }
}
