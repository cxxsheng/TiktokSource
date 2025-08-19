package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg;

import X.AbstractC2204171B8i;
import X.C1BG0;
import X.C21629419e5;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class DiggCntPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 653));

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        super.onViewRecycled();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        TextView textView = (TextView) this.a.getValue();
        if (textView != null) {
            textView.setText(CardUIUtilsKt.LIZIZ(aweme));
        }
        View rootView = getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_icon)) != null) {
            C1BG0.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        TextView textView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13 && (textView = (TextView) this.a.getValue()) != null) {
            textView.setText(CardUIUtilsKt.LIZIZ(getAweme()));
        }
    }
}
