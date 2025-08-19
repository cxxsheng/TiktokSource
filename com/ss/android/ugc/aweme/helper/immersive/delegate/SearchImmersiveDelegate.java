package com.ss.android.ugc.aweme.helper.immersive.delegate;

import X.C158300cM;
import X.C876240YIx;
import X.C893390YuU;
import X.C893470Yuc;
import X.C893560Yul;
import X.C893570Yum;
import X.C893660Yuv;
import X.InterfaceC1177560gdj;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchImmersiveDelegate implements InterfaceC1177560gdj {
    @Override // X.InterfaceC1177560gdj
    public final void LIZ(SearchImmersiveHelper.ImmersiveDisplay by) {
        Intrinsics.checkNotNullParameter(by, "by");
    }

    @Override // X.InterfaceC1177560gdj
    public final InterfaceC873680Y9b LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final View LIZLLL(FragmentActivity activity, SearchImmersiveConfig config, Function0<? extends InterfaceC872300Y3t> containerStatusProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJ(FragmentActivity activity, SearchImmersiveConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final C876240YIx LJFF(FragmentActivity activity, SearchImmersiveConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJI(FragmentActivity activity, SearchImmersiveConfig config, Function0<? extends InterfaceC872300Y3t> containerStatusProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final void LJII(SearchImmersiveHelper.ImmersiveDisplay by) {
        Intrinsics.checkNotNullParameter(by, "by");
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJIIIZ(FragmentActivity activity, SearchImmersiveConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final boolean LIZJ(String businessType) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        return Intrinsics.areEqual(businessType, "search");
    }

    @Override // X.InterfaceC1177560gdj
    public final SmartImageView LJIIIIZZ(FragmentActivity activity, SearchImmersiveConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        SmartImageView smartImageView = new SmartImageView(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(UIUtils.getScreenWidth(activity), (int) (UIUtils.getScreenWidth(activity) / config.getRatio())));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) config.getImageURL());
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_START);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        return smartImageView;
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJIIJ(FragmentActivity activity, SearchImmersiveConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        GenericDynamicDataProvider genericDynamicDataProvider = new GenericDynamicDataProvider();
        C893570Yum c893570YumLIZ = C893660Yuv.LIZ("general", ThreadStrategyForRendering.PART_ON_LAYOUT);
        c893570YumLIZ.LJIIIIZZ = true;
        c893570YumLIZ.LJIILIIL = true;
        boolean z = C158300cM.LIZ;
        c893570YumLIZ.LIZLLL = z;
        DynamicDocument dynamicDocument = new DynamicDocument(activity, new C893390YuU("general_search", "general", null, AFLambdaS379S0000000_21.get$arr$(51), genericDynamicDataProvider, null, null, c893570YumLIZ, false, null, activity, null, null, false, null, null, false, null, 2095972));
        dynamicDocument.h = new C893470Yuc(dynamicDocument);
        dynamicDocument.g = new MixCardLayoutProvider(activity, dynamicDocument, false);
        C893560Yul c893560YulLIZ = dynamicDocument.i.LIZ();
        Intrinsics.checkNotNull(c893560YulLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
        final ALambdaS295S0300000_21 aLambdaS295S0300000_21 = new ALambdaS295S0300000_21(c893560YulLIZ, config, this, 12);
        if (z) {
            Task.callInBackground(new Callable() { // from class: X.01nP
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aLambdaS295S0300000_21.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            aLambdaS295S0300000_21.invoke();
        }
        return c893560YulLIZ.itemView;
    }
}
