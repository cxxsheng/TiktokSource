package com.ss.android.ugc.aweme.payment.adcharge;

import X.C1136680fZn;
import X.C1137030faM;
import X.C1140280ffb;
import X.C2219308g0;
import X.C537001wL;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes19.dex */
public final class PlayletGoldTaskViewModel extends QViewModel {
    public boolean c;
    public final MutableLiveData<C1140280ffb> a = new MutableLiveData<>();
    public final MutableLiveData<C1137030faM> b = new MutableLiveData<>();
    public int d = -1;
    public String e = "";
    public String f = "";

    public final void Zk1() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PlayletGoldTaskViewModel$requestTaskData$1(this, null), 3, null);
    }

    public final void al1(Context context) {
        C1140280ffb value;
        ALog.i("PlayletGoldTaskViewModel", "开始请求requestTaskDone, track:");
        if (this.a.getValue() == null || ((value = this.a.getValue()) != null && value.LIZIZ)) {
            ALog.i("PlayletGoldTaskViewModel", "短剧激励金币任务完成, 但当日已经完成任务 跳过上报");
            C1140280ffb value2 = this.a.getValue();
            if (value2 != null && value2.LIZIZ) {
                EventBusWrapper.post(new C1136680fZn(true));
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PlayletGoldTaskViewModel$requestTaskDone$1(this, context, null), 3, null);
    }

    public final void bl1(Context context) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.d > 0 && !this.c) {
            DuxToast.showText(context, "本集需看满指定时长才能领取奖励");
            this.c = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            int i = this.d;
            if (i != 1) {
                if (i != 2) {
                    str = "";
                } else {
                    str = "inc_pay";
                }
            } else {
                str = "inc_ad";
            }
            eventMapBuilderNewBuilder.appendParam("page_name", str);
            eventMapBuilderNewBuilder.appendParam("type", "hint");
            eventMapBuilderNewBuilder.appendParam("text", "本集需看满指定时长才能领取奖励");
            C1140280ffb value = this.a.getValue();
            String str2 = null;
            if (value != null) {
                numValueOf = Integer.valueOf(value.LIZ);
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("task_id", numValueOf);
            C1140280ffb value2 = this.a.getValue();
            if (value2 != null) {
                str2 = value2.LJII;
            }
            eventMapBuilderNewBuilder.appendParam("task_name", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("inc_playlet_video_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel", "com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel", "showPlayStatusChangeToast", "(Landroid/content/Context;)V", "0");
        }
    }

    public final SpannableStringBuilder Yk1(Context context, String defaultText) {
        C1140280ffb value;
        C537001wL c537001wL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        MutableLiveData<C1140280ffb> mutableLiveData = this.a;
        Long lValueOf = null;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            try {
                String str = value.LJFF;
                if (str == null) {
                    str = "";
                }
                C537001wL c537001wL2 = value.LJ;
                if (c537001wL2 != null) {
                    lValueOf = Long.valueOf(c537001wL2.LIZIZ);
                }
                String strValueOf = String.valueOf(lValueOf);
                boolean z = false;
                if (strValueOf.length() > 5) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(StringsKt__StringsKt.substring(strValueOf, new IntRange(0, 5)));
                    sb.append("...");
                    strValueOf = StringBuilderCache.release(sb);
                }
                if (str.length() == 0) {
                    z = true;
                }
                if (!z && (c537001wL = value.LJ) != null && c537001wL.LIZIZ >= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(strValueOf);
                    String strRelease = StringBuilderCache.release(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDB7F")), str.length() + 1, strRelease.length(), 18);
                    spannableStringBuilder.setSpan(new C2219308g0(context, R.drawable.__res_0x7f081594), str.length(), str.length() + 1, 18);
                    return spannableStringBuilder;
                }
                return new SpannableStringBuilder(defaultText);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.pla76", "bugoltacarss", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("buildGoldTaskCardSS error:");
                sb3.append(e);
                ALog.i("PlayletGoldTaskViewModel", StringBuilderCache.release(sb3));
                return new SpannableStringBuilder(defaultText);
            }
        }
        return new SpannableStringBuilder(defaultText);
    }
}
