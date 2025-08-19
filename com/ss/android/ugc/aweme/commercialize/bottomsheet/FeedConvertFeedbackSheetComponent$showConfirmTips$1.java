package com.ss.android.ugc.aweme.commercialize.bottomsheet;

import X.InterfaceC21314718Ms;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS83S0400000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedConvertFeedbackSheetComponent$showConfirmTips$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedConvertFeedbackSheetComponent a;

    public FeedConvertFeedbackSheetComponent$showConfirmTips$1(FeedConvertFeedbackSheetComponent feedConvertFeedbackSheetComponent) {
        this.a = feedConvertFeedbackSheetComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity activity;
        FragmentManager parentFragmentManager;
        AwemeRawAd awemeRawAdLIZIZ;
        final Aweme aweme = this.a.a.getAweme();
        Fragment fragment = this.a.a.getFragment();
        ConvertPopupInfo convertPopupInfo = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        Fragment fragment2 = this.a.a.getFragment();
        if (fragment2 != null) {
            parentFragmentManager = fragment2.getParentFragmentManager();
        } else {
            parentFragmentManager = null;
        }
        Aweme aweme2 = this.a.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            convertPopupInfo = awemeRawAdLIZIZ.getConvertPopupInfo();
        }
        if (aweme != null && activity != null && convertPopupInfo != null && parentFragmentManager != null) {
            FeedConvertFeedbackSheetComponent feedConvertFeedbackSheetComponent = this.a;
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.1937
            });
            builder.setLeftTitle(convertPopupInfo.getShortContent());
            builder.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(300));
            builder.setUseButtonStyleAtEnd(true);
            builder.setRightTitle("完成");
            builder.setRightTextAttrs(new ALambdaS83S0400000_2(activity, convertPopupInfo, feedConvertFeedbackSheetComponent, aweme, 0));
            builder.setRightIcon(ContextCompat.getDrawable(activity, R.drawable.__res_0x7f08302a));
            builder.setRightIconAttrs(new ALambdaS83S0400000_2(activity, convertPopupInfo, feedConvertFeedbackSheetComponent, aweme, 1));
            builder.setEnableAutoDismiss(true);
            builder.setDuration(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.0Xb5
                @Override // X.InterfaceC21314718Ms
                public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                    C1460505gu.LIZ(duxPopupNotice, hideReason);
                }

                @Override // X.InterfaceC21314718Ms
                public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                    AwemeRawAd awemeRawAdLIZIZ2;
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (reason == DuxPopupNotice.HideReason.HIDE_AUTO && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                        awemeRawAdLIZIZ2.setHasConfirmOrderCenterTips(true);
                    }
                }
            });
            feedConvertFeedbackSheetComponent.F = builder.build();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                awemeRawAdLIZIZ2.setHasConfirmOrderCenterTips(false);
            }
            DuxPopupNotice duxPopupNotice = this.a.F;
            if (duxPopupNotice != null) {
                duxPopupNotice.show();
            }
            this.a.LJJLIIIJL("othershow", "page");
        }
    }
}
