package com.bytedance.android.livesdk.microom.enhance;

import X.C1687606cR;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S0001000_1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class MicRoomCenterCountDownWidget extends RowRecyclableWidget {
    public TextView countDownTips;
    public TextView countDownTv;
    public CompositeDisposable subscriptions = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3f5e;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        this.subscriptions.clear();
    }

    public final void trick() {
        startCountDown(5, 5);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        TextView textView;
        View view = this.contentView;
        TextView textView2 = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9s);
        } else {
            textView = null;
        }
        this.countDownTv = textView;
        View view2 = this.contentView;
        if (view2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e9v);
        }
        this.countDownTips = textView2;
        View view3 = this.contentView;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(view3);
        }
        this.subscriptions = new CompositeDisposable();
        RxUtilKt.LIZIZ(C1687606cR.LIZ(this.dataCenter).f.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 823), 529)), this.subscriptions);
    }

    private final void startCountDown(int i, int i2) {
        RxUtilKt.LIZIZ(Observable.interval(1L, TimeUnit.SECONDS).map(new AFunctionS439S0100000_3((Function1) new ALambdaS18S0001000_1(i, 2), 34)).take(i2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 824), 529)), this.subscriptions);
    }
}
