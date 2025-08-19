package com.ss.android.ugc.aweme.invite.calling;

import X.AbstractC2246591Cpi;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.model.NoticePushExtra;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.notification.PushWithGestureDetectorLayout;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DirectInviteNotificationWidget extends AbstractC2246591Cpi implements ByteXGenericLifecycleObserver {
    public final View i;
    public CircleImageView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f10967m;
    public final Context n;
    public final Vibrator o;
    public boolean p;
    public NoticePushMessage q;
    public final long r;
    public Disposable s;

    @Override // X.AbstractC2246591Cpi
    public final void LJIIIIZZ() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onActivityStop();
        }
    }

    @Override // X.AbstractC2246591Cpi
    public final View LIZIZ() {
        return this.i;
    }

    @Override // X.AbstractC2246591Cpi
    public final long LIZJ() {
        return this.r;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        LIZ(true);
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIIZ() {
        Vibrator vibrator;
        super.LJIIIZ();
        if (this.p && (vibrator = this.o) != null) {
            vibrator.cancel();
        }
        Object obj = this.n;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().removeObserver(this);
        }
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIJ() {
        boolean z = true;
        this.b = true;
        Vibrator vibrator = this.o;
        if (vibrator != null) {
            long[] jArr = {500, 1000, 500, 1000};
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createWaveform(jArr, 0));
            } else {
                vibrator.vibrate(jArr, 0);
            }
        } else {
            z = false;
        }
        this.p = z;
        this.s = Observable.interval(500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 247), 40));
    }

    public final void LJIIJJI(NoticePushMessage message) {
        String buttonText;
        Intrinsics.checkNotNullParameter(message, "message");
        this.q = message;
        FrescoHelper.bindImage((RemoteImageView) this.j, message.getImageUrl());
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(message.getTitle());
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setText(message.getContent());
        }
        TextView textView3 = this.f10967m;
        if (textView3 != null) {
            NoticePushExtra extra = message.getExtra();
            if (extra == null || (buttonText = extra.getButtonText()) == null) {
                buttonText = "加入";
            }
            textView3.setText(buttonText);
        }
        View view = this.i;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.notification.PushWithGestureDetectorLayout");
        PushWithGestureDetectorLayout pushWithGestureDetectorLayout = (PushWithGestureDetectorLayout) view;
        pushWithGestureDetectorLayout.setOnSingleTapUpCallback(new ALambdaS270S0300000_48(pushWithGestureDetectorLayout, message, this, 13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DirectInviteNotificationWidget(Context context) throws Throwable {
        long j;
        super("direct_invite");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1077, new FrameLayout(context), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.n = context;
        this.o = (Vibrator) context.getSystemService("vibrator");
        if (TextUtils.equals("direct_invite", "direct_invite")) {
            j = 30000;
        } else {
            j = 5000;
        }
        this.r = j;
        this.j = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.li5);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3n7_res_0x7f0ac096);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3nw_res_0x7f0ac08b);
        this.f10967m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3n4_res_0x7f0ac093);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.notification.PushWithGestureDetectorLayout");
        ((PushWithGestureDetectorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).setOnFlingCallback(new ALambdaS984S0100000_48(this, 31));
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
    }
}
