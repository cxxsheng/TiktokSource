package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC1226670huw;
import X.AbstractC2377509De;
import X.C1226630hus;
import X.C1226640hut;
import X.C1226650huu;
import X.C1226660huv;
import X.C1226690huy;
import X.C13299052g;
import X.C2258008mF;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ArticleLoadingPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1160));
    public ImageView c;
    public DmtStatusView d;

    @Override // X.AbstractC2377409Dd
    public final void V() {
        ((C1226630hus) this.b.getValue()).a.observe(getFragment(), new C13299052g(new ALambdaS910S0100000_26(this, 685)));
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        Drawable lightDrawable;
        Drawable lightDrawable2;
        View viewT = T(R.id.a4__res_0x7f0a0b79);
        ViewGroup.LayoutParams layoutParams = viewT.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(getQContext().context());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewT, layoutParams);
            this.c = (ImageView) T(R.id.a4e);
            this.d = (DmtStatusView) T(R.id.a4__res_0x7f0a0b7b);
            ImageView imageView = this.c;
            DmtStatusView dmtStatusView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                imageView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 934));
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3733);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getQContext().context());
            Context context = getQContext().context();
            if (context == null) {
                lightDrawable = null;
            } else {
                lightDrawable = ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840be);
            }
            builder.placeHolderDrawable(lightDrawable);
            builder.LJFF(" ");
            builder.LIZJ("数据加载失败");
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getQContext().context(), aCListenerS40S0100000_2);
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getQContext().context());
            Context context2 = getQContext().context();
            if (context2 == null) {
                lightDrawable2 = null;
            } else {
                lightDrawable2 = ThemeHelperKt.getLightDrawable(context2, R.drawable.__res_0x7f0804a1);
            }
            builder2.placeHolderDrawable(lightDrawable2);
            builder2.LJFF("内容为空");
            builder2.LIZJ("文章已被删除或不可见");
            DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
            DmtStatusView dmtStatusView2 = this.d;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
            builderCreateDefaultBuilder.LJI(dmtDefaultStatusBuild2);
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            DmtStatusView dmtStatusView3 = this.d;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            dmtStatusView3.setForceLightTheme(Boolean.TRUE);
            DmtStatusView dmtStatusView4 = this.d;
            if (dmtStatusView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView4 = null;
            }
            dmtStatusView4.setForceDarkTheme(Boolean.FALSE);
            AbstractC1226670huw value = ((C1226630hus) this.b.getValue()).a.getValue();
            if (value != null) {
                X(value);
                return;
            }
            DmtStatusView dmtStatusView5 = this.d;
            if (dmtStatusView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView5;
            }
            dmtStatusView.showLoading();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void X(AbstractC1226670huw abstractC1226670huw) {
        DmtStatusView dmtStatusView = null;
        if (abstractC1226670huw instanceof C1226660huv) {
            DmtStatusView dmtStatusView2 = this.d;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError();
            return;
        }
        if (abstractC1226670huw instanceof C1226650huu) {
            DmtStatusView dmtStatusView3 = this.d;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showEmpty();
            return;
        }
        if (abstractC1226670huw instanceof C1226690huy) {
            DmtStatusView dmtStatusView4 = this.d;
            if (dmtStatusView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView4;
            }
            dmtStatusView.showError();
            return;
        }
        if (!(abstractC1226670huw instanceof C1226640hut)) {
            return;
        }
        DmtStatusView dmtStatusView5 = this.d;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.showError2();
    }
}
