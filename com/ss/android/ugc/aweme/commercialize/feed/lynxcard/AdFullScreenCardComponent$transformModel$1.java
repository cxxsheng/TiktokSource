package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes26.dex */
public final /* synthetic */ class AdFullScreenCardComponent$transformModel$1 extends FunctionReferenceImpl implements Function0<Integer> {
    public AdFullScreenCardComponent$transformModel$1(Object obj) {
        super(0, obj, AdFullScreenCardComponent.class, "calculNativeAreaHeight", "calculNativeAreaHeight()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int height;
        AwemeRawAd awemeRawAdLIZIZ;
        AdFullScreenCardComponent adFullScreenCardComponent = (AdFullScreenCardComponent) this.receiver;
        View view = adFullScreenCardComponent.I;
        int height2 = 0;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        View view2 = (View) adFullScreenCardComponent.L.getValue();
        if (view2 != null) {
            height2 = view2.getHeight();
        }
        float fFloatValue = height2 + ((Number) adFullScreenCardComponent.f9170J.getValue()).floatValue() + height;
        Aweme aweme = adFullScreenCardComponent.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getIndicatorData() != null) {
            fFloatValue -= ((Number) adFullScreenCardComponent.K.getValue()).floatValue();
        }
        return Integer.valueOf((int) fFloatValue);
    }
}
