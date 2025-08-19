package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class TimeCellUI extends StubCellUI<TimeState> {
    public TextView mTimeTv;
    public TextView mUnreadMessageTips;
    public final Lazy mMargin$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 318));
    public final Lazy verticalPadding$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 321));
    public final Lazy horizontalPadding$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 317));
    public final int timeTvColorFixed = R.color.__res_0x7f060f4e;
    public final Lazy textColorWithWallPaper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 319));
    public final Lazy textColorWithoutWallPaper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 320));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_9_res_0x7f0a4cb2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16ce;
    }

    private final int getHorizontalPadding() {
        return ((Number) this.horizontalPadding$delegate.getValue()).intValue();
    }

    private final int getMMargin() {
        return ((Number) this.mMargin$delegate.getValue()).intValue();
    }

    private final int getTextColorWithWallPaper() {
        return ((Number) this.textColorWithWallPaper$delegate.getValue()).intValue();
    }

    private final int getTextColorWithoutWallPaper() {
        return ((Number) this.textColorWithoutWallPaper$delegate.getValue()).intValue();
    }

    private final int getVerticalPadding() {
        return ((Number) this.verticalPadding$delegate.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        TextView textView;
        this.mUnreadMessageTips = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._3um_res_0x7f0ac19e);
        this.mTimeTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.rmw);
        if (IMExperienceOpt.LIZ(9) && (textView = this.mTimeTv) != null) {
            LayoutParamsExtKt.setLayoutMarginBottom(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView2 = this.mUnreadMessageTips;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getMHolderContext().getContext().getResources(), R.color.__res_0x7f060098));
        }
        TextView textView3 = this.mUnreadMessageTips;
        if (textView3 != null) {
            Intrinsics.checkNotNull(textView3);
            int paddingLeft = textView3.getPaddingLeft();
            TextView textView4 = this.mUnreadMessageTips;
            Intrinsics.checkNotNull(textView4);
            int paddingTop = textView4.getPaddingTop();
            TextView textView5 = this.mUnreadMessageTips;
            Intrinsics.checkNotNull(textView5);
            textView3.setPadding(paddingLeft, paddingTop, textView5.getPaddingRight(), getMMargin() * 2);
        }
    }

    private final void adaptWallpaperBg(TextView textView, boolean z) {
        if (z) {
            textView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
            textView.setTextColor(getTextColorWithWallPaper());
        } else {
            textView.setBackgroundResource(0);
            textView.setTextColor(getTextColorWithoutWallPaper());
        }
        textView.setPadding(getHorizontalPadding(), getVerticalPadding(), getHorizontalPadding(), getVerticalPadding());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TimeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TimeState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getVisible()) {
            inflate();
            TextView textView = this.mTimeTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.mTimeTv;
            if (textView2 != null) {
                textView2.setText(state.getText());
            }
            TextView textView3 = this.mTimeTv;
            if (textView3 != null) {
                textView3.setContentDescription(state.getContentDescription());
            }
            TextView textView4 = this.mTimeTv;
            if (textView4 != null) {
                LayoutParamsExtKt.setLayoutMarginBottom(textView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, state.getLayoutMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (state.getHasWallpaper()) {
                TextView textView5 = this.mTimeTv;
                if (textView5 != null) {
                    adaptWallpaperBg(textView5, true);
                }
            } else {
                TextView textView6 = this.mTimeTv;
                if (textView6 != null) {
                    adaptWallpaperBg(textView6, false);
                }
            }
        } else {
            TextView textView7 = this.mTimeTv;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
        }
        if (state.getUnreadTipsInfoVisible()) {
            inflate();
            if (state.getHasWallpaper()) {
                TextView textView8 = this.mUnreadMessageTips;
                if (textView8 != null) {
                    adaptWallpaperBg(textView8, true);
                }
            } else {
                TextView textView9 = this.mUnreadMessageTips;
                if (textView9 != null) {
                    adaptWallpaperBg(textView9, false);
                }
            }
            TextView textView10 = this.mUnreadMessageTips;
            if (textView10 != null) {
                textView10.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView11 = this.mUnreadMessageTips;
        if (textView11 == null) {
            return;
        }
        textView11.setVisibility(8);
    }
}
