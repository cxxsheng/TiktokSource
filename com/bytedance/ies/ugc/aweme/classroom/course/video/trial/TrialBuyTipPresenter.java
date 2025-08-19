package com.bytedance.ies.ugc.aweme.classroom.course.video.trial;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C288380BBx;
import X.C398460Fd3;
import X.C842180Wu5;
import X.C843000WvP;
import X.C843460Ww9;
import X.C843490WwC;
import X.C843930Wwu;
import X.C844080Wx9;
import X.C844120WxD;
import X.C844740WyD;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.VideoTipsViewModel;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class TrialBuyTipPresenter extends AbstractC843410Ww4 implements InterfaceC2362161HRz {
    public LessonTrialType o;
    public String p;

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7626m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(VideoTipsViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public long n = -1;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 129));

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    public final VideoTipsViewModel w0() {
        return (VideoTipsViewModel) this.f7626m.getValue();
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        AbstractC374180Eez.dl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrialBuyTipPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).isTrialMode();
            }
        }, true, false, null, new TrialBuyTipPresenter$initComponent$1$2(this, null), 56);
    }

    public final void x0(boolean z) {
        long currentPlayPosition;
        InterfaceC842820Wv7 videoStateInquirer;
        this.n = -1L;
        w0().jl1();
        if (!z) {
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
            if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
                currentPlayPosition = videoStateInquirer.getCurrentPlayPosition();
            } else {
                currentPlayPosition = 0;
            }
            C844120WxD.LJIIJ(Long.valueOf(currentPlayPosition), o0().Zk1(), "trial_end");
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        x0(false);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) throws JSONException {
        int i;
        long j3;
        TipType tipType;
        TipType tipType2;
        InterfaceC842820Wv7 videoStateInquirer2;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        LessonTrialType lessonTrialType = this.o;
        if (lessonTrialType == null) {
            i = -1;
        } else {
            i = C843930Wwu.LIZ[lessonTrialType.ordinal()];
        }
        long durationMs = 0;
        switch (i) {
            case -1:
            case 5:
            case 6:
                j3 = 0;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                j3 = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                break;
            case 2:
                j3 = 600000;
                break;
            case 3:
                j3 = 900000;
                break;
            case 4:
                j3 = j2;
                break;
        }
        long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j3, j2) - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remain ");
        sb.append(jCoerceAtMost);
        sb.append("  remainTime ");
        sb.append(this.n);
        C844080Wx9.LIZ("Trail", StringBuilderCache.release(sb));
        if (j2 > 0 && j >= 0 && jCoerceAtMost != this.n) {
            if (jCoerceAtMost <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                if (jCoerceAtMost > 100) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(RangesKt___RangesKt.coerceAtLeast(jCoerceAtMost / 1000, 1L));
                    sb2.append("s 后试看结束");
                    w0().ll1(v0(StringBuilderCache.release(sb2), this.p, TipType.END_TRIAL, null, null));
                } else {
                    InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
                    if (interfaceC843780WwfLIZIZ != null) {
                        interfaceC843780WwfLIZIZ.stop();
                    }
                    QUIManager uiManager = getQContext().getUiManager();
                    Intrinsics.checkNotNullParameter(uiManager, "uiManager");
                    uiManager.setVisibility(TrailLessonModule.class, 0);
                    C398460Fd3.LIZ("show", o0().Zk1());
                    x0(false);
                }
            } else {
                C843460Ww9 showTip = w0().hl1().getShowTip();
                String textString = null;
                if (showTip != null) {
                    tipType = showTip.LIZIZ;
                } else {
                    tipType = null;
                }
                if (tipType == TipType.END_TRIAL) {
                    w0().ll1(v0(null, this.p, TipType.ON_TRIAL, null, null));
                } else {
                    TipType tipType3 = TipType.START_TRIAL;
                    if (tipType != tipType3 && tipType != (tipType2 = TipType.ON_TRIAL)) {
                        if (j <= 500) {
                            LessonTrialType lessonTrialType2 = this.o;
                            if (lessonTrialType2 != null) {
                                InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
                                if (interfaceC843780WwfLIZIZ2 != null && (videoStateInquirer2 = interfaceC843780WwfLIZIZ2.getVideoStateInquirer()) != null) {
                                    durationMs = videoStateInquirer2.getDurationMs();
                                }
                                textString = lessonTrialType2.toTextString(Long.valueOf(durationMs));
                            }
                            String str2 = this.p;
                            w0().ll1(v0(textString, str2, tipType3, v0(null, str2, tipType2, null, null), Long.valueOf(PageSessionHandleDelay.DEFAULT)));
                        } else {
                            w0().ll1(v0(null, this.p, tipType2, null, null));
                        }
                    }
                }
            }
            this.n = jCoerceAtMost;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    public final C843460Ww9 v0(String str, String str2, TipType tipType, C843460Ww9 c843460Ww9, Long l) {
        float f;
        DisplayMetrics displayMetrics;
        final Context context = QPresenterKt.getContext(this);
        final C843000WvP rightTextClick = (C843000WvP) this.q.getValue();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rightTextClick, "rightTextClick");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str != null) {
            spannableStringBuilder.append((CharSequence) C288380BBx.LIZ(str, new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096))));
            float f2 = 8;
            spannableStringBuilder.append((CharSequence) C288380BBx.LIZ("  ", new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06009d))));
            spannableStringBuilder.append((CharSequence) C288380BBx.LIZ("|", new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06009d))));
            spannableStringBuilder.append((CharSequence) C288380BBx.LIZ("  ", new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06009d))));
        }
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) C288380BBx.LIZ(str2, new AbsoluteSizeSpan(iRoundToInt), new StyleSpan(1), new ClickableSpan() { // from class: X.0Ww7
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    rightTextClick.onClick(widget);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060111));
                    ds.setUnderlineText(false);
                }
            }));
            spannableStringBuilder.append((CharSequence) C288380BBx.LIZ(" ", new ImageSpan(context, R.drawable.__res_0x7f08102c, 1)));
        }
        SpannedString spannedStringValueOf = SpannedString.valueOf(spannableStringBuilder);
        C843490WwC c843490WwC = C843490WwC.LIZ;
        if (tipType == TipType.ON_TRIAL) {
            f = 16;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 12;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return new C843460Ww9(spannedStringValueOf, tipType, c843490WwC, R.drawable.__res_0x7f081002, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)), l, c843460Ww9);
    }
}
