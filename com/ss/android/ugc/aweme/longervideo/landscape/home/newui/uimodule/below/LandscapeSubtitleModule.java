package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below;

import X.C08K3;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LandscapeSubtitleModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeSubtitleModule";
    }

    public LandscapeSubtitleModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new LandscapeSubtitlePresenter(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        ClaInfo claInfo;
        List<SubtitleItem> list;
        if (!SubtitleAndTranslationExp.LIZ("landscape_mode") || !AccountProxyService.userService().isLogin() || !(qModel instanceof LandscapeFeedItem) || (landscapeFeedItem = (LandscapeFeedItem) qModel) == null || (aweme = landscapeFeedItem.getAweme()) == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        float fontScale;
        FontMode fontMode;
        Intrinsics.checkNotNullParameter(context, "context");
        C08K3 c08k3 = new C08K3(context);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.bottomToBottom = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08k3, layoutParams);
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setId(R.id.p75);
        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitleModule.onCreateView()");
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
        duxTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f = 8;
        duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f08447c);
        duxTextView.setTextColor(-1);
        duxTextView.setMaxLines(2);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setGravity(1);
        duxTextView.setVisibility(8);
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
        } else {
            fontScale = 1.0f;
        }
        duxTextView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * Math.min(fontScale, 1.15f));
        c08k3.addView(duxTextView);
        return c08k3;
    }
}
