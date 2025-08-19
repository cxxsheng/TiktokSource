package com.ss.android.ugc.aweme.common_interaction_bar;

import X.C1077650e2a;
import X.C20288614Kb;
import X.C21629419e5;
import X.InterfaceC2178708Ys;
import X.InterfaceC2178808Yt;
import X.InterfaceC2238708j8;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class BottomActionSharePresenter extends QPresenter implements InterfaceC2238708j8<C21629419e5> {
    public final C20288614Kb a;
    public ImageView b;
    public DuxTextView c;
    public InterfaceC2178708Ys d;

    public final void U() {
        long shareCount;
        Aweme aweme;
        AwemeStatistics statistics;
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            C1077650e2a c1077650e2a = C1077650e2a.LIZ;
            InterfaceC2178708Ys interfaceC2178708Ys = this.d;
            if (interfaceC2178708Ys != null && (aweme = interfaceC2178708Ys.getAweme()) != null && (statistics = aweme.getStatistics()) != null) {
                shareCount = statistics.getShareCount();
            } else {
                shareCount = 0;
            }
            duxTextView.setText(C1077650e2a.LIZIZ(c1077650e2a, shareCount, "分享", true, false, false, 24));
        }
    }

    public final void T() {
        InterfaceC2178708Ys interfaceC2178708Ys = this.d;
        if (interfaceC2178708Ys == null) {
            return;
        }
        Aweme aweme = interfaceC2178708Ys.getAweme();
        if (aweme.isPaidLiveVideo()) {
            DmtToast.makeNeutralToast(getQContext().context(), R.string.__res_0x7f111c2e).show();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("event_type", interfaceC2178708Ys.getEnterFrom());
        bundle.putString("enter_method", this.a.LJIIIZ);
        bundle.putInt("share_aweme_dialog_style", 0);
        ShareProxyService.shareService().shareAweme(getQContext().activity(), getQContext().getFragment(), aweme, false, this, bundle);
        String eventType = interfaceC2178708Ys.getEnterFrom();
        String enterMethod = this.a.LJIIIZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
        clickMoreButtonEvent.LIZJ = eventType;
        clickMoreButtonEvent.LJJLIIIJJIZ = enterMethod;
        clickMoreButtonEvent.LJJJJIZL(aweme);
        String authorUid = aweme.getAuthorUid();
        String str = "";
        if (authorUid == null) {
            authorUid = "";
        }
        clickMoreButtonEvent.LJJJJZ = authorUid;
        String aid = aweme.getAid();
        if (aid != null) {
            str = aid;
        }
        clickMoreButtonEvent.LJJIIJZLJL = str;
        clickMoreButtonEvent.post();
    }

    public BottomActionSharePresenter(C20288614Kb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        if (c21629419e5 != null && 28 == c21629419e5.LIZ) {
            U();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC2178808Yt interfaceC2178808Yt;
        InterfaceC2178708Ys interfaceC2178708YsLIZLLL;
        if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null && (interfaceC2178708YsLIZLLL = interfaceC2178808Yt.LIZLLL()) != null) {
            this.d = interfaceC2178708YsLIZLLL;
            View viewViewNullable = getQuery().viewNullable();
            this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), this.a.LJII);
            this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), this.a.LJIIIIZZ);
            if (viewViewNullable instanceof LinearLayout) {
                this.a.getClass();
                ((LinearLayout) viewViewNullable).setOrientation(1);
            }
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                duxTextView.setTextSpec(this.a.LJIIJ);
            }
            DuxTextView duxTextView2 = this.c;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), this.a.LJIIL));
            }
            U();
            ImageView imageView = this.b;
            if (imageView != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new LongTouchListener(imageView, UserPublishActiveness.INVALID_VALUE, true, AFLambdaS356S0000000_4.get$arr$(217)));
                imageView.setImageTintList(ContextCompat.getColorStateList(getQContext().context(), this.a.LJIIL));
                int i = this.a.LJIIJJI;
                if (i > 0) {
                    ViewExtensionFunctionsKt.updateLayoutSize(i, i, imageView);
                    ViewExtensionFunctionsKt.setMargin(imageView, -1, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 1714));
            }
            if (viewViewNullable != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS16S0200000_2(viewViewNullable, this, 404));
                viewViewNullable.setVisibility(0);
            }
        }
    }
}
