package com.ss.android.ugc.aweme.commerce.sdk.anchor.photos;

import X.AbstractC1883790z0o;
import X.InterfaceC1026350chq;
import android.graphics.drawable.Animatable;
import androidx.fragment.app.Fragment;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShopRichAnchorViewImpl implements InterfaceC1026350chq {
    public static final /* synthetic */ int LIZ = 0;

    public ShopRichAnchorViewImpl(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 333);
        new AbstractC1883790z0o<ImageInfo>(aLambdaS908S0100000_24) { // from class: X.0cje
            public final Function1<ImageInfo, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS908S0100000_24, "onImageSet");
                this.LIZ = aLambdaS908S0100000_24;
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.invoke(obj);
            }
        };
        final ALambdaS908S0100000_24 aLambdaS908S0100000_242 = new ALambdaS908S0100000_24(this, 334);
        new AbstractC1883790z0o<ImageInfo>(aLambdaS908S0100000_242) { // from class: X.0cje
            public final Function1<ImageInfo, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS908S0100000_242, "onImageSet");
                this.LIZ = aLambdaS908S0100000_242;
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.invoke(obj);
            }
        };
    }
}
