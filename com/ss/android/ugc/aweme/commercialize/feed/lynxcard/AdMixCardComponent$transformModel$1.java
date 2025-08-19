package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes26.dex */
public final /* synthetic */ class AdMixCardComponent$transformModel$1 extends FunctionReferenceImpl implements Function0<Integer> {
    public AdMixCardComponent$transformModel$1(Object obj) {
        super(0, obj, AdMixCardComponent.class, "calculNativeAreaHeight", "calculNativeAreaHeight()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int height;
        int height2;
        View view;
        AwemeRawAd awemeRawAdLIZIZ;
        AdMixCardComponent adMixCardComponent = (AdMixCardComponent) this.receiver;
        View view2 = adMixCardComponent.R;
        int height3 = 0;
        if (view2 != null) {
            height = view2.getHeight();
        } else {
            height = 0;
        }
        View view3 = (View) adMixCardComponent.f9171O.getValue();
        if (view3 != null) {
            height2 = view3.getHeight();
        } else {
            height2 = 0;
        }
        float fFloatValue = height2 + ((Number) adMixCardComponent.C1.getValue()).floatValue() + height;
        Aweme awemeLJJLIIIJLJLI = adMixCardComponent.LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null && awemeRawAdLIZIZ.getIndicatorData() != null) {
            fFloatValue -= ((Number) adMixCardComponent.H1.getValue()).floatValue();
        }
        View view4 = (View) adMixCardComponent.P.getValue();
        if (view4 != null) {
            height3 = view4.getHeight();
        }
        adMixCardComponent.T = height3;
        if (height3 != 0 && (view = (View) adMixCardComponent.P.getValue()) != null) {
            view.removeOnLayoutChangeListener(adMixCardComponent.y1);
        }
        adMixCardComponent.f9173Y = true;
        return Integer.valueOf((int) fFloatValue);
    }
}
