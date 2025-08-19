package com.ss.android.ugc.aweme.social.camera.text.factory;

import X.AbstractC1386510m4k;
import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0T0F;
import X.C0T0H;
import X.C0T0I;
import X.C0T0J;
import X.C0T0K;
import X.C0U2I;
import X.C0U2N;
import X.C2252381Cz3;
import X.C2269431DlS;
import X.C738740Srd;
import X.InterfaceC738750Sre;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.config.ICustomEditSolidComponent;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialStickerInputIndicatorScene;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialStickerInputIndicatorUIComponent;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextAdapterRootComponent;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextEditPageHandlerComponent;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextEditTextViewAdapterComponent;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextMobComponent;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextStickerContentComponent;
import com.ss.android.ugc.aweme.social.camera.text.toolbar.InfiniSocialTextBgLogicComponent;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SocialTextSolidComponentFactory implements ICustomEditSolidComponent {
    public static volatile SocialTextSolidComponentFactory LIZ;

    public static SocialTextSolidComponentFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (SocialTextSolidComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new SocialTextSolidComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final String getTag() {
        return "social_text_mode_edit_page_inject_component";
    }

    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final void LIZ(AlsComponentBuilder diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AbstractC1386510m4k abstractC1386510m4k = diContainer.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "social_text", abstractC1386510m4k.LJ().LIZIZ);
        AttachOption attachOption = AttachOption.IMMEDIATE;
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0U2N.class, InfiniSocialTextAdapterRootComponent.class, new ALambdaS490S0200000_17(new C0GW1(), featureDSLComponentBuilder, 89));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0T0K.class, C738740Srd.class, new ALambdaS490S0200000_17(new C0GW1(), featureDSLComponentBuilder, 90));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0T0F.class, InfiniSocialTextEditPageHandlerComponent.class, new ALambdaS490S0200000_17(new C0GW1(), featureDSLComponentBuilder, 91));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0T0I.class, InfiniSocialTextMobComponent.class, new ALambdaS490S0200000_17(new C0GW1(), featureDSLComponentBuilder, 92));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC738750Sre.class, InfiniSocialTextStickerContentComponent.class, new ALambdaS490S0200000_17(new C0GW1(), featureDSLComponentBuilder, 93));
        if (C2252381Cz3.LIZIZ.LIZIZ().LIZLLL()) {
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0T0H.class, InfiniSocialTextEditTextViewAdapterComponent.class, new ALambdaS490S0200000_17(new C0GW1(), featureDSLComponentBuilder, 94));
        }
        featureDSLComponentBuilder.getAlsLogicContainer().LIZIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0T0J.class, InfiniSocialStickerInputIndicatorUIComponent.class, InfiniSocialStickerInputIndicatorScene.class, R.id.i7j, Visibility.HIDE, new ALambdaS240S0300000_17(new C0GW1(), featureDSLComponentBuilder, parentScene, 29));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(InfiniSocialTextBgLogicComponent.class.getName());
        sb.append(" api ");
        sb.append(C0U2I.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        diContainer.LIZ.LIZ(null, attachOption, null, C0U2I.class, InfiniSocialTextBgLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), diContainer, 276));
    }
}
