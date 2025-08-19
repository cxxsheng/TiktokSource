package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.TrailerMuteButtonPresenter2;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class TrailerMuteButtonModuleV2 extends QUIModule {
    public final Fragment a;
    public final LVTPlayerViewModel b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TrailerMuteButtonModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new TrailerMuteButtonPresenter2(this.a, this.b);
    }

    public final int LJIIZILJ() {
        if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return DuxUnitExtensionKt.LJ(20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrailerMuteButtonModuleV2(Fragment fragment, LVTPlayerViewModel playerVM) {
        super(R.id.p_z_res_0x7f0a6c2f);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        this.a = fragment;
        this.b = playerVM;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(LJIIZILJ(), LJIIZILJ());
        float f = 12;
        marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams);
        duxImageView.setImageTintList(ContextCompat.getColorStateList(context, R.color.ConstTextInverse));
        duxImageView.setId(R.id.p_p_res_0x7f0a6c25);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.TrailerMuteButtonModuleV2.onCreateView()");
        frameLayout.addView(duxImageView);
        return frameLayout;
    }
}
