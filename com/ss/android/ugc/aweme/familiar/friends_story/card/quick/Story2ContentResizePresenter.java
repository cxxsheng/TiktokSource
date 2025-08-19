package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.C03LJ;
import X.C045D;
import X.C1078470e3u;
import X.C1677760teV;
import X.InterfaceC972203kL;
import X.InterfaceC986203mb;
import X.InterfaceC987503mo;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.friends_story.card.view.RoundedCornerMaskView;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.Story2CornerMaskUISwitch;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public class Story2ContentResizePresenter extends AbstractC1078480e3v {
    public View n;

    public float X() {
        return 0.0f;
    }

    public final void Y() {
        float fX = X();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resizeView: videoLayoutHWRatio = ");
        sb.append(fX);
        sb.append(", screenWidth ");
        sb.append(ScreenUtils.getScreenWidth2(this.d));
        sb.append(", UIScreenWidth ");
        sb.append(UIUtils.getScreenWidth(this.d));
        C1677760teV.LIZIZ("Story2ResizePresenter", StringBuilderCache.release(sb));
        View view = this.n;
        if (view != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            Pair<Integer, Integer> pairLIZ = C045D.LIZ(fX, C045D.LIZIZ(context));
            layoutParams.width = pairLIZ.getFirst().intValue();
            layoutParams.height = pairLIZ.getSecond().intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            InterfaceC987503mo interfaceC987503mo = this.k;
            if (interfaceC987503mo != null) {
                interfaceC987503mo.xI(pairLIZ);
            }
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        Y();
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        QArchLiveData<Configuration> qArchLiveDataX20;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC972203kL interfaceC972203kL = this.g.i;
        if (interfaceC972203kL != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null && (qArchLiveDataX20 = interfaceC986203mbLIZIZ.x20()) != null) {
            qArchLiveDataX20.observe(fragment, new C03LJ(new ALambdaS885S0100000_1(this, 107)), false);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y84);
        if (((Boolean) Story2CornerMaskUISwitch.LIZ.getValue()).booleanValue()) {
            RoundedCornerMaskView roundedCornerMaskView = (RoundedCornerMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e48);
            if (roundedCornerMaskView != null) {
                roundedCornerMaskView.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(roundedCornerMaskView.getContext(), R.color.BGPrimary));
                roundedCornerMaskView.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float f = 0;
                roundedCornerMaskView.b = f;
                roundedCornerMaskView.c = f;
                roundedCornerMaskView.invalidate();
                roundedCornerMaskView.setClickable(false);
                roundedCornerMaskView.setVisibility(0);
            }
        } else {
            View view = this.n;
            final float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (view != null) {
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.045o
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        if (outline != null) {
                            outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), fRoundToInt);
                        }
                    }
                });
                view.setClipToOutline(true);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fqf);
    }
}
