package com.ss.android.ugc.aweme.search.visualsearch.container.mix;

import X.C1214150hak;
import X.C850710XIs;
import X.C901310ZHi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MixStatusViewModule extends C901310ZHi {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1028));

    @Override // X.C901310ZHi
    public final int LJIL() {
        return (int) C850710XIs.LIZIZ(110);
    }

    @Override // X.C901310ZHi
    public final View LJIJJ() {
        FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
        String string = fragmentActivity.getString(R.string.__res_0x7f1179ff);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.__res_0x7f1179fd);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        DuxVacantView duxVacantView = new DuxVacantView(LJIILLIIL().LIZ, null, null, 14);
        duxVacantView.setTitle(string);
        duxVacantView.setDesc(string2);
        ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
        duxVacantView.setStatusImage(ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0840be));
        duxVacantView.setAlignment(DuxVacantView.Alignment.TOP);
        C1214150hak.LJIIIIZZ(duxVacantView.getDescView(), (int) C850710XIs.LIZIZ(6));
        duxVacantView.getTitleView().setPadding(0, 0, 0, 0);
        return duxVacantView;
    }

    @Override // X.C901310ZHi
    public final DmtStatusView LJIJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setEmptyView(LJIJJ());
        FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
        String string = fragmentActivity.getString(R.string.__res_0x7f116154);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.__res_0x7f117a00);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        DuxVacantView duxVacantView = new DuxVacantView(LJIILLIIL().LIZ, null, null, 14);
        duxVacantView.setTitle(string);
        DuxButton btnView = duxVacantView.getBtnView();
        btnView.setText(string2);
        ViewGroup.LayoutParams layoutParams = btnView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = (int) C850710XIs.LIZIZ(40);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getDescView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0840bf));
            duxVacantView.setAlignment(DuxVacantView.Alignment.TOP);
            duxVacantView.setOnGuideBtnClickListener(new ACListenerS40S0100000_2(this, 3722));
            builderCreateDefaultBuilder.setErrorView(duxVacantView);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.LJIIJ(new FrameLayout.LayoutParams(-1, CameraPositionSearchWaitTime.DEFAULT));
            DmtStatusView dmtStatusView = new DmtStatusView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new ViewGroup.MarginLayoutParams(-1, -1));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            return dmtStatusView;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
