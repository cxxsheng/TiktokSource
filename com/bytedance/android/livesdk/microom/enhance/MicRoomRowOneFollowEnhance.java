package com.bytedance.android.livesdk.microom.enhance;

import X.C1621630sBy;
import X.C1687906cU;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0110000_3;

/* loaded from: classes34.dex */
public final class MicRoomRowOneFollowEnhance {
    public View LIZ;
    public View LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public CompositeDisposable LJ;

    public final void LIZIZ(boolean z) {
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f0623b6);
        if (z) {
            C1687906cU.LIZ(this.LIZJ, iLJ);
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setTextColor(-1);
                return;
            }
            return;
        }
        C1687906cU.LIZ(this.LIZJ, -1);
        TextView textView2 = this.LIZLLL;
        if (textView2 == null) {
            return;
        }
        textView2.setTextColor(iLJ);
    }

    public final void LIZJ(boolean z) {
        CompositeDisposable compositeDisposable = this.LJ;
        if (compositeDisposable != null) {
            RxUtilKt.LIZIZ(Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS74S0110000_3(this, z, 16), 530)), compositeDisposable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r6, X.C1687506cQ r7, io.reactivex.disposables.CompositeDisposable r8) {
        /*
            r5 = this;
            java.lang.String r0 = "statusViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "subscriptions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5.LJ = r8
            r5.LIZ = r6
            boolean r0 = X.C1688206cX.LIZ()
            r2 = 0
            if (r0 == 0) goto L98
            if (r6 == 0) goto La3
            r0 = 2131392590(0x7f0a784e, float:1.8405812E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
        L1e:
            r5.LIZJ = r0
            if (r6 == 0) goto L96
            r0 = 2131368504(0x7f0a1a38, float:1.835696E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L2b:
            r5.LIZLLL = r0
            android.view.View r3 = r5.LIZJ
            boolean r0 = r3 instanceof android.widget.TextView
            r4 = 1
            r1 = 1093664768(0x41300000, float:11.0)
            if (r0 == 0) goto L8c
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3.setTextSize(r4, r1)
        L3b:
            android.widget.TextView r1 = r5.LIZLLL
            if (r1 == 0) goto L44
            r0 = 1091567616(0x41100000, float:9.0)
            r1.setTextSize(r4, r0)
        L44:
            r0 = 0
            r5.LIZIZ(r0)
            android.view.View r0 = r5.LIZJ
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L51
            r0.setScaleX(r1)
        L51:
            android.view.View r0 = r5.LIZJ
            if (r0 == 0) goto L58
            r0.setScaleY(r1)
        L58:
            android.widget.TextView r0 = r5.LIZLLL
            if (r0 == 0) goto L5f
            r0.setScaleX(r1)
        L5f:
            android.widget.TextView r0 = r5.LIZLLL
            if (r0 == 0) goto L66
            r0.setScaleY(r1)
        L66:
            if (r6 == 0) goto L6f
            r0 = 2131378187(0x7f0a400b, float:1.83766E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
        L6f:
            r5.LIZIZ = r2
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r3 = r7.b
            kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 825(0x339, float:1.156E-42)
            r2.<init>(r5, r0)
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 530(0x212, float:7.43E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r0, r8)
            r5.LIZJ(r4)
            return
        L8c:
            boolean r0 = r3 instanceof com.bytedance.android.livesdk.common.MarqueeTextView
            if (r0 == 0) goto L3b
            com.bytedance.android.livesdk.common.MarqueeTextView r3 = (com.bytedance.android.livesdk.common.MarqueeTextView) r3
            r3.setTextSize(r4, r1)
            goto L3b
        L96:
            r0 = r2
            goto L2b
        L98:
            if (r6 == 0) goto La3
            r0 = 2131406565(0x7f0aaee5, float:1.8434157E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            goto L1e
        La3:
            r0 = r2
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.microom.enhance.MicRoomRowOneFollowEnhance.LIZ(android.view.View, X.06cQ, io.reactivex.disposables.CompositeDisposable):void");
    }
}
