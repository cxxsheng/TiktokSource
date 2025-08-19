package com.ss.android.ugc.aweme.feed.widget.activities.redpacket;

import X.C0BH7;
import X.C0XNL;
import X.C916620Zqr;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.RedPacket;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewRedPacketExp;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesRedPacketView extends C0BH7 {
    public final TextView b;
    public long c;
    public final boolean d;
    public Disposable e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class RedPacketState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RedPacketState[] $VALUES;
        public static final RedPacketState Available;
        public static final RedPacketState Init;
        public static final RedPacketState Waiting;

        public static EnumEntries<RedPacketState> getEntries() {
            return $ENTRIES;
        }

        public static RedPacketState[] values() {
            return (RedPacketState[]) $VALUES.clone();
        }

        static {
            RedPacketState redPacketState = new RedPacketState("Init", 0);
            Init = redPacketState;
            RedPacketState redPacketState2 = new RedPacketState("Waiting", 1);
            Waiting = redPacketState2;
            RedPacketState redPacketState3 = new RedPacketState("Available", 2);
            Available = redPacketState3;
            RedPacketState[] redPacketStateArr = {redPacketState, redPacketState2, redPacketState3};
            $VALUES = redPacketStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(redPacketStateArr);
        }

        public static RedPacketState valueOf(String str) {
            return (RedPacketState) Enum.valueOf(RedPacketState.class, str);
        }

        public RedPacketState(String str, int i) {
        }
    }

    @Override // X.C0BH7
    public final void LIZIZ() {
        this.a = null;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
        RedPacketState redPacketState = RedPacketState.Init;
    }

    public final void LIZJ() {
        String string;
        RedPacket redPacket;
        String text;
        RedPacket redPacket2;
        RedPacketState redPacketState = RedPacketState.Init;
        TextView textView = this.b;
        if (textView != null) {
            PreviewPromotionSyncData previewPromotionSyncData = getPreviewPromotionSyncData();
            if (previewPromotionSyncData != null && (redPacket = previewPromotionSyncData.getRedPacket()) != null && (text = redPacket.getText()) != null && text.length() > 0) {
                PreviewPromotionSyncData previewPromotionSyncData2 = getPreviewPromotionSyncData();
                if (previewPromotionSyncData2 != null && (redPacket2 = previewPromotionSyncData2.getRedPacket()) != null) {
                    string = redPacket2.getText();
                } else {
                    string = null;
                }
            } else {
                string = getContext().getString(R.string.__res_0x7f1152ef);
            }
            textView.setText(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewActivitiesRedPacketView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LivePreviewRedPacketExp.LIZ().LIZ();
        RedPacketState redPacketState = RedPacketState.Init;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d226b, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhk);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
    }

    @Override // X.C0BH7, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.act18.red.pre81", "com_ss_android_ugc_aweme_feed_widget_activities_redpacket_PreviewActivitiesRedPacketView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0BH7
    public final void LIZ(PreviewPromotionSyncData previewPromotionSyncData) {
        RedPacket redPacket;
        long startTime;
        long delayTime;
        this.a = previewPromotionSyncData;
        if (previewPromotionSyncData != null) {
            redPacket = previewPromotionSyncData.getRedPacket();
        } else {
            redPacket = null;
        }
        if (redPacket != null) {
            startTime = redPacket.getStartTime();
            delayTime = redPacket.getDelayTime();
        } else {
            startTime = 0;
            delayTime = 0;
        }
        long jCurrentTimeMillis = (startTime + delayTime) - (System.currentTimeMillis() / 1000);
        this.c = jCurrentTimeMillis;
        if (this.d && jCurrentTimeMillis > 0 && redPacket != null && redPacket.getDelayTime() != 0) {
            setCountDown(this.c);
            RedPacketState redPacketState = RedPacketState.Init;
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startWaiting, currentSec: ");
            sb.append(this.c);
            C916620Zqr.LIZ(StringBuilderCache.release(sb));
            this.e = Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 464), 172));
            return;
        }
        LIZJ();
    }

    public final void setCountDown(long j) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object obj = "";
        if (j > 60) {
            long j2 = 60;
            long j3 = j / j2;
            long j4 = j % j2;
            TextView textView = this.b;
            if (textView != null) {
                try {
                    String string = getContext().getString(R.string.__res_0x7f1152f1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    objCreateFailure2 = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4)}, 2));
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "format(...)");
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.act18.red.pre81", "secoudow1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj = objCreateFailure2;
                }
                textView.setText((CharSequence) obj);
                return;
            }
            return;
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            try {
                String string2 = getContext().getString(R.string.__res_0x7f1152f0);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                objCreateFailure = String.format(string2, Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(objCreateFailure, "format(...)");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.w.act18.red.pre81", "secoudow1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            textView2.setText((CharSequence) obj);
        }
    }
}
