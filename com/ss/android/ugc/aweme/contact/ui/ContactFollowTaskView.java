package com.ss.android.ugc.aweme.contact.ui;

import X.C0XNL;
import X.C1105510elW;
import X.C1141020fgn;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import defpackage.v2;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ContactFollowTaskView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public CountDownTimer f;

    private final SmartImageView getIconIv() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final ProgressBar getProgressBar() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProgressBar) value;
    }

    private final DuxTextView getProgressTv() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getTitleTv() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final DuxTextView getTimeTv() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.ContactFollowTaskView", "com_ss_android_ugc_aweme_contact_ui_ContactFollowTaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(C1105510elW taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        setVisibility(0);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("version", CoinServiceImpl.LJIIIZ().getCoinVersion());
        eventMapBuilderNewBuilder.appendParam("task_id", taskInfo.LJ);
        eventMapBuilderNewBuilder.appendParam("incentive_type", taskInfo.LIZJ());
        eventMapBuilderNewBuilder.appendParam("incentive_amount", taskInfo.LIZIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_follow_task_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.ui.ContactFollowTaskView", "com.ss.android.ugc.aweme.contact.ui.ContactFollowTaskView", "bindTask", "(Lcom/ss/android/ugc/aweme/task/business/model/FollowTaskShowInfo;)V", "0");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(taskInfo.LIZ());
        lightenImageRequestBuilderLoad.into(getIconIv());
        lightenImageRequestBuilderLoad.display();
        getTitleTv().setText(taskInfo.LJ());
        E1(taskInfo.LJFF, taskInfo.LJI);
        CountDownTimer countDownTimer = new CountDownTimer(1000 * taskInfo.LJIIIIZZ, 1000L, new C1141020fgn() { // from class: X.0fgm
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.setVisibility(8);
            }

            @Override // X.C1141020fgn, com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j) - TimeUnit.DAYS.toHours(timeUnit.toDays(j))), Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j)))}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                DuxTextView timeTv = this.a.getTimeTv();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("限时 ");
                sb.append(str);
                timeTv.setText(StringBuilderCache.release(sb));
            }
        });
        this.f = countDownTimer;
        countDownTimer.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContactFollowTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void E1(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        DuxTextView progressTv = getProgressTv();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已关注（");
        sb.append(i);
        sb.append('/');
        sb.append(i2);
        sb.append((char) 65289);
        progressTv.setText(StringBuilderCache.release(sb));
        getProgressBar().setProgress((i * 100) / i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactFollowTaskView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 136));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 140));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 139));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 138));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 137));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0a93, this, true);
    }
}
