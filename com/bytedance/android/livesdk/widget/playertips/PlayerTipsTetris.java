package com.bytedance.android.livesdk.widget.playertips;

import X.C06N3;
import X.C1699506eM;
import X.C1948407dP;
import X.InterfaceC1162704Zy;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayerTipsTetris extends LiveTetris {
    public ImageView o;
    public TextView p;
    public TextView q;
    public View r;
    public final CompositeDisposable s = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.s.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        ALogger.d("PlayerTipsLog", "PlayerTipsTetris onViewCreated");
        InterfaceC1162704Zy interfaceC1162704ZyLIZIZ = C1948407dP.LIZIZ();
        if (interfaceC1162704ZyLIZIZ != null && (observableOnValueChanged = interfaceC1162704ZyLIZIZ.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 968), 629))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.s);
        }
        C1948407dP.LIZJ(new C06N3(0, 0, NitaOptAB.OPEN_ALL));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d439a);
        viewLIZJ.setVisibility(8);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ln__res_0x7f0a4f10);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._3fa_res_0x7f0abf2e);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._1m6_res_0x7f0ab3d1);
        this.r = viewLIZJ;
        return viewLIZJ;
    }

    public final void LJJJIL(int i, boolean z) {
        int i2;
        View view = this.r;
        if (view != null) {
            view.setVisibility(i);
        }
        ImageView imageView = this.o;
        if (imageView != null) {
            if (z) {
                i2 = i;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        View view2 = this.r;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        TextView textView = this.q;
        if (textView != null) {
            textView.setVisibility(i);
        }
        TextView textView2 = this.p;
        if (textView2 != null) {
            textView2.setVisibility(i);
        }
    }
}
