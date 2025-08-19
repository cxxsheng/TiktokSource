package com.ss.android.ugc.aweme.feed.formatlvideo.presenter;

import X.C1318760kJT;
import X.C1348700l5l;
import X.ViewOnTouchListenerC2204408db;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes45.dex */
public final class FormatFeedTitlePresenter extends C1348700l5l {
    public Aweme u;
    public String v = "";
    public int w;
    public int x;
    public C1318760kJT y;
    public LottieAnimationView z;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onFollowEvent(final FollowStatus followStatus) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Runnable runnable = new Runnable() { // from class: X.08da
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                User author;
                if (!TextUtils.isEmpty(followStatus.getUserId()) && TextUtils.equals(C16EO.LIZJ(this.u), followStatus.getUserId())) {
                    Aweme aweme = this.u;
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        author.setFollowStatus(followStatus.getFollowStatus());
                    }
                    this.LJJJIL(followStatus.getFollowStatus());
                }
            }
        };
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else if (this.z != null) {
            getQuery().LJJ(new ALambdaS835S0100000_4(runnable, 241));
        } else {
            CrashlyticsWrapper.log("onFollowEvent mFollowView is null!");
        }
    }

    public final void LJJJIL(int i) {
        User author;
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            if (!TextUtils.equals(author.getUid(), AccountProxyService.userService().getCurUserId()) && i == 0) {
                getQuery().LJIIJ(R.id.jgy).LJIILL(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0813eb));
                getQuery().LJIIJ(R.id.jgy).LJJIJLIJ(0);
            } else {
                getQuery().LJIIJ(R.id.jgy).LJJIJLIJ(4);
            }
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        getQuery().LJIIJ(R.id._2al_res_0x7f0ab822).LJJIJIIJI(viewOnTouchListenerC2204408db);
        getQuery().LJIIJ(R.id.jgy).LJJIJIIJI(viewOnTouchListenerC2204408db);
        getQuery().LJJ(new ALambdaS835S0100000_4(this, ReportExperiment.MASK_REPORT));
        EventBusWrapper.register(this);
    }
}
