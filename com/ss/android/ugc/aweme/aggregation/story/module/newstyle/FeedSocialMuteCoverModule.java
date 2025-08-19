package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C14L0;
import X.C21629519e6;
import X.C2265751DfW;
import X.C791400UuN;
import X.C807040VeV;
import X.C807250Veq;
import X.InterfaceC2250201CvX;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.YoungLayoutServiceImpl;
import com.ss.android.ugc.aweme.young.api.quick.IYoungLayoutService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class FeedSocialMuteCoverModule extends FeedBasicModeModule {
    public final boolean a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialMuteCoverModule";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0L1Y] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return MuteModeService.LIZIZ.LJIILL(this.a, new InterfaceC2250201CvX() { // from class: X.0L1Y
            @Override // X.InterfaceC2250201CvX
            public final void LIZ() {
            }

            @Override // X.InterfaceC2250201CvX
            public final void LIZIZ(C501090JeC view) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(view, "view");
                View view2 = view.LIZ;
                if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                FrameLayout frameLayout = view.LIZJ;
                if (frameLayout != null) {
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            }
        });
    }

    public FeedSocialMuteCoverModule() {
        boolean z;
        super(R.id.ikg);
        if (!FeedRightAreaSizeHelper.LIZ() && !PadFeedRightAreaSizeHelper.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if ((qModel instanceof VideoItemParams) && C21629519e6.LJJIL(((VideoItemParams) qModel).getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        boolean z;
        IYoungLayoutService iYoungLayoutServiceLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!FeedRightAreaSizeHelper.LIZ() && !PadFeedRightAreaSizeHelper.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IYoungLayoutService.class, false);
        if (serviceFromMap != null) {
            iYoungLayoutServiceLIZIZ = (IYoungLayoutService) serviceFromMap;
        } else {
            iYoungLayoutServiceLIZIZ = YoungLayoutServiceImpl.LIZIZ();
        }
        iYoungLayoutServiceLIZIZ.LIZ();
        if (C791400UuN.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C14L0.LIZ(context, R.layout.__res_0x7f0d4592);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4592, new FrameLayout(context), false);
        }
        if (z) {
            C807040VeV c807040VeV = C807040VeV.LIZ;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            FeedRightMenu feedRightMenu = FeedRightMenu.MUTE;
            C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL(fragmentActivity);
            c807040VeV.getClass();
            C807040VeV.LIZ(feedRightMenu, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null, c807250VeqLIZLLL);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
