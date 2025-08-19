package com.ss.android.ugc.aweme.discover.series;

import X.C1181130gjU;
import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.SeriesIcpPosStruct;
import com.ss.ugc.aweme.SeriesIcpStruct;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes15.dex */
public final class SeriesFilingsHolder {
    public Job LIZ;
    public TextView LIZIZ;
    public SeriesIcpStruct LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;

    public final void LIZLLL(LifecycleCoroutineScope lifecycleScope) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        if (SeriesFilingsExperiment.LIZ() && this.LJ && !this.LIZLLL) {
            C1181130gjU.LIZJ("SeriesFilingsHolder", "onPlaying");
            this.LIZ = lifecycleScope.launchWhenResumed(new SeriesFilingsHolder$onPlaying$1(this, null));
        }
    }

    public static TextView LIZIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!SeriesFilingsExperiment.LIZ()) {
            return null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.xib);
        if (textView == null) {
            Context context = parent.getContext();
            if (context == null) {
                return null;
            }
            DuxTextView duxTextView = new DuxTextView(context, null, 0);
            duxTextView.setVisibility(8);
            duxTextView.setGravity(8388613);
            duxTextView.setIncludeFontPadding(false);
            duxTextView.setId(R.id.xib);
            SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder.obtainSeriesFilingsView()");
            parent.addView(duxTextView, new ViewGroup.LayoutParams(-2, -2));
            return duxTextView;
        }
        return textView;
    }

    public final void LIZ(String str) {
        boolean z;
        Job job;
        if (!SeriesFilingsExperiment.LIZ() || !this.LJ || this.LIZ == null) {
            return;
        }
        this.LJFF += System.currentTimeMillis() - this.LJI;
        Job job2 = this.LIZ;
        if (job2 != null && job2.isActive()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (job = this.LIZ) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (UIUtils.isViewVisible(this.LIZIZ)) {
            TextView textView = this.LIZIZ;
            if (textView != null) {
                textView.setVisibility(8);
            }
            C1181130gjU.LIZJ("SeriesFilingsHolder", "hideSeriesICP");
        }
        this.LIZ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss: from=");
        sb.append(str);
        C1181130gjU.LIZJ("SeriesFilingsHolder", StringBuilderCache.release(sb));
    }

    public final void LIZJ(TextView textView, SeriesIcpStruct seriesIcpStruct) {
        Object objCreateFailure;
        int iIntValue;
        FrameLayout.LayoutParams layoutParams;
        int i;
        if (!SeriesFilingsExperiment.LIZ()) {
            return;
        }
        int i2 = 0;
        Object obj = null;
        if (textView != null && seriesIcpStruct != null) {
            C1181130gjU.LIZJ("SeriesFilingsHolder", "onBind");
            this.LIZIZ = textView;
            this.LIZJ = seriesIcpStruct;
            this.LJ = true;
            this.LIZLLL = false;
            this.LJI = 0L;
            this.LJFF = 0L;
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 8388661;
                Context context = textView.getContext();
                SeriesIcpPosStruct seriesIcpPosStruct = seriesIcpStruct.cardPos;
                if (seriesIcpPosStruct != null) {
                    i = seriesIcpPosStruct.yPos;
                } else {
                    i = 0;
                }
                layoutParams.topMargin = (int) UIUtils.dip2Px(context, i);
                Context context2 = textView.getContext();
                SeriesIcpPosStruct seriesIcpPosStruct2 = seriesIcpStruct.cardPos;
                if (seriesIcpPosStruct2 != null) {
                    i2 = seriesIcpPosStruct2.xPos;
                }
                layoutParams.rightMargin = (int) UIUtils.dip2Px(context2, i2);
            }
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(seriesIcpStruct.fontColor));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ser32.ser33", "inser2icpv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            textView.setTextColor(iIntValue);
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context3 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context3, "playlet_watermark.ttf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            textView.setTypeface(fontSync);
            textView.setTextSize(1, seriesIcpStruct.cardFontSize);
            textView.setVisibility(8);
            return;
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = false;
        this.LIZ = null;
    }
}
