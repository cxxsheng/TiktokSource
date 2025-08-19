package com.ss.android.ugc.aweme.memories.player.widgets;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryBottomUIOptimize;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class MemoriesVideoProgressModule extends DetailFeedQUIModule<MemoriesFeedParams> {
    public ViewGroup d;
    public ToolsCustomizedUISeekBar e;
    public TextView f;
    public RelativeLayout g;
    public final MemoriesVideoProgressPresenter h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MemoriesVideoProgressModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d44a4, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Memento mementoLIZIZ;
        if (qModel instanceof DetailAwemeQModel) {
            Aweme aweme = ((DetailAwemeQModel) qModel).getAweme();
            if ((aweme instanceof LocalThemeVideoMemoryAweme) || ((mementoLIZIZ = MemoriesDataCenter.LIZIZ(aweme)) != null && MementoExtKt.isVideo(mementoLIZIZ))) {
                return 0;
            }
            return 8;
        }
        if (qModel instanceof VideoItemParams) {
            Aweme aweme2 = ((VideoItemParams) qModel).getAweme();
            if (!(aweme2 instanceof LocalThemeVideoMemoryAweme)) {
                List<Aweme> list = MemoriesDataCenter.LIZ;
                Intrinsics.checkNotNull(aweme2);
                Memento mementoLIZIZ2 = MemoriesDataCenter.LIZIZ(aweme2);
                if (mementoLIZIZ2 == null || !MementoExtKt.isVideo(mementoLIZIZ2)) {
                    return 8;
                }
            }
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (ToolsCustomizedUISeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d8r), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0i9_res_0x7f0aacd9), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._03a_res_0x7f0ab016);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.e;
        RelativeLayout relativeLayout = null;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.LIZLLL(ToolsSeekBarState.Action.VIDEO_CHANGE);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (PastMemoryBottomUIOptimize.LIZ()) {
            RelativeLayout relativeLayout2 = this.g;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
            } else {
                relativeLayout = relativeLayout2;
            }
            ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), relativeLayout);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            return null;
        }
        return viewGroup2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesVideoProgressModule(int i, IDetailFeedContext<MemoriesFeedParams> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.h = new MemoriesVideoProgressPresenter(new ALambdaS913S0100000_29(this, 448), new ALambdaS860S0100000_29(this, 545), detailFeedContext);
    }
}
