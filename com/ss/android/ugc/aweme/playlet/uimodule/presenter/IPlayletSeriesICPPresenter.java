package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.ugc.aweme.SeriesIcpPosStruct;
import com.ss.ugc.aweme.SeriesIcpStruct;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes15.dex */
public interface IPlayletSeriesICPPresenter {
    Job D();

    void LLD(Job job);

    TextView LLI();

    void LLIIJI();

    SeriesIcpStruct LLIILII();

    boolean LLJIJIL();

    void LLLF(boolean z);

    void i();

    public static final class DefaultImpls {
        public static void LIZ(IPlayletSeriesICPPresenter iPlayletSeriesICPPresenter) {
            iPlayletSeriesICPPresenter.LLLF(false);
            iPlayletSeriesICPPresenter.LLIIJI();
            Job jobD = iPlayletSeriesICPPresenter.D();
            if (jobD != null) {
                Job.DefaultImpls.cancel$default(jobD, (CancellationException) null, 1, (Object) null);
            }
        }

        public static void LIZIZ(IPlayletSeriesICPPresenter iPlayletSeriesICPPresenter) {
            ALog.e("IPlayletSeriesICPPresenter", "hideSeriesICP");
            TextView textViewLLI = iPlayletSeriesICPPresenter.LLI();
            if (textViewLLI != null) {
                textViewLLI.setVisibility(8);
            }
        }

        public static void LJ(IPlayletSeriesICPPresenter iPlayletSeriesICPPresenter) {
            String str;
            ALog.e("IPlayletSeriesICPPresenter", "showSeriesICP");
            if (iPlayletSeriesICPPresenter.LLIILII() == null) {
                return;
            }
            TextView textViewLLI = iPlayletSeriesICPPresenter.LLI();
            if (textViewLLI != null) {
                textViewLLI.setVisibility(0);
            }
            TextView textViewLLI2 = iPlayletSeriesICPPresenter.LLI();
            if (textViewLLI2 != null) {
                SeriesIcpStruct seriesIcpStructLLIILII = iPlayletSeriesICPPresenter.LLIILII();
                if (seriesIcpStructLLIILII == null || (str = seriesIcpStructLLIILII.icpNumber) == null) {
                    str = "";
                }
                textViewLLI2.setText(str);
            }
        }

        public static void LIZLLL(IPlayletSeriesICPPresenter iPlayletSeriesICPPresenter, LifecycleCoroutineScope lifecycleScope) {
            Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
            if (iPlayletSeriesICPPresenter.LLJIJIL()) {
                return;
            }
            iPlayletSeriesICPPresenter.LLLF(true);
            iPlayletSeriesICPPresenter.LLD(lifecycleScope.launchWhenCreated(new IPlayletSeriesICPPresenter$renderFirstFrame$1(iPlayletSeriesICPPresenter, null)));
        }

        public static void LIZJ(IPlayletSeriesICPPresenter iPlayletSeriesICPPresenter, TextView textView, SeriesIcpStruct seriesIcpStruct, boolean z) {
            SeriesIcpPosStruct seriesIcpPosStruct;
            FrameLayout.LayoutParams layoutParams;
            int i;
            int i2;
            if (seriesIcpStruct == null || textView == null) {
                return;
            }
            if (z) {
                seriesIcpPosStruct = seriesIcpStruct.verticalPos;
            } else {
                seriesIcpPosStruct = seriesIcpStruct.horizonalPos;
            }
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (seriesIcpPosStruct != null) {
                    i = seriesIcpPosStruct.yPos;
                } else {
                    i = 0;
                }
                layoutParams.topMargin = DuxUnitExtensionKt.dp2px(i);
                if (seriesIcpPosStruct != null) {
                    i2 = seriesIcpPosStruct.xPos;
                } else {
                    i2 = 0;
                }
                layoutParams.rightMargin = DuxUnitExtensionKt.dp2px(i2);
            }
            try {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(seriesIcpStruct.fontColor));
                DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Typeface fontSync = duxFontHelper.getFontSync(context, "playlet_watermark.ttf", "dux_typeface");
                if (fontSync == null) {
                    fontSync = Typeface.DEFAULT;
                }
                textView.setTypeface(fontSync);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.uim.pre.ipl", "inser2icpv", "java/lang/Throwable", ProfileManager.VERSION);
            }
            textView.setTextSize(1, seriesIcpStruct.fontSize);
            textView.setVisibility(8);
            iPlayletSeriesICPPresenter.LLLF(false);
        }
    }
}
