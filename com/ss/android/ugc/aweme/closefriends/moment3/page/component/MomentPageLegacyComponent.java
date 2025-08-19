package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C1121080fAd;
import X.C1400630mRW;
import X.C1404970mYW;
import X.C1405340mZ7;
import X.C1407020mbp;
import X.C194921117s;
import X.C508220Jph;
import X.C895103Va;
import X.C983003m5;
import Y.AConsumerS116S0100000_29;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.moment3.container.MomentActivity;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.TouchableLayout;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.event.ImFastReplyDialogEvent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentPageLegacyComponent extends AbstractC1403370mVw {
    public TouchableLayout e;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStop() {
        EventBusWrapper.post(new C1407020mbp(3, null));
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJIIL(LLFII());
    }

    public final void LLIFFJFJJ() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNull(activityStack);
        ArrayList arrayList = new ArrayList();
        for (Activity activity : activityStack) {
            if (activity instanceof MomentActivity) {
                arrayList.add(activity);
            }
        }
        if (arrayList.isEmpty()) {
            DoubleCameraController.LIZIZ();
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        LLIFFJFJJ();
        C194921117s.LIZIZ.LJIIIZ(null);
        if (Intrinsics.areEqual(LJIIJ().getPreviousPage(), "homepage_familiar")) {
            Observable.timer(500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS381S0000000_23.get$arr$(186), 40));
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        EventBusWrapper.register(this);
        LLIFFJFJJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageLegacyComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImReplyDialogStatusChanged(ImFastReplyDialogEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1121080fAd(event.getShow(), "cf_im_reply_dialog"));
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        C983003m5<Boolean> c983003m5;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().u81().observe(lifecycleOwner, new C508220Jph(new ALambdaS913S0100000_29(this, 237)));
        lifecycleOwner.getLifecycle().addObserver(C895103Va.a);
        CloseFriendsRelationService.LIZIZ.r8(AFLambdaS387S0000000_29.get$arr$(50));
        LJIILIIL().ds().observe(lifecycleOwner, new C508220Jph(new ALambdaS913S0100000_29(this, 238)));
        C1400630mRW c1400630mRWLJII = LJIIIIZZ().LIZIZ().LJII();
        if (c1400630mRWLJII != null && (c983003m5 = c1400630mRWLJII.a) != null) {
            c983003m5.observe(lifecycleOwner(), new C508220Jph(new ALambdaS913S0100000_29(this, 236)));
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh);
        textView.setText(C1404970mYW.LIZ(textView.getText().toString()));
        this.e = (TouchableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.od2);
    }
}
