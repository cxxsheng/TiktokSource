package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C0LNP;
import X.C1068460dnl;
import X.C1068580dnx;
import X.C1077650e2a;
import X.C21629419e5;
import X.C2177108Yc;
import X.InterfaceC1068720doB;
import Y.ACListenerS25S0300000_24;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleBottomShareBtnPresenter extends AbstractC2377509De implements InterfaceC1068720doB {
    public View b;
    public TextView c;
    public ItemDeletePresenter d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 645));

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
        super.onUnBind();
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        long shareCount;
        Aweme aweme;
        AwemeStatistics statistics;
        Aweme aweme2;
        EventBusWrapper.register(this);
        this.b = T(R.id.a46);
        this.c = (TextView) T(R.id.a49);
        C2177108Yc c2177108Yc = this.a;
        TextView textView = null;
        if (c2177108Yc != null && (aweme2 = c2177108Yc.b) != null) {
            View view = this.b;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareContainer");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS25S0300000_24(view, this, aweme2, 30));
        }
        C2177108Yc c2177108Yc2 = this.a;
        if (c2177108Yc2 != null && (aweme = c2177108Yc2.b) != null && (statistics = aweme.getStatistics()) != null) {
            shareCount = statistics.getShareCount();
        } else {
            shareCount = 0;
        }
        TextView textView2 = this.c;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareNumbersText");
        } else {
            textView = textView2;
        }
        textView.setText(C1077650e2a.LIZIZ(C1077650e2a.LIZ, shareCount, "分享", false, false, false, 28));
        ItemDeletePresenter itemDeletePresenter = new ItemDeletePresenter();
        this.d = itemDeletePresenter;
        itemDeletePresenter.bindModel(new C1068580dnx());
        ItemDeletePresenter itemDeletePresenter2 = this.d;
        if (itemDeletePresenter2 != null) {
            itemDeletePresenter2.LJJ(this);
        }
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, QPresenterKt.getActivity(this), "删除失败", null, null, 0, false, null, false, 252, null);
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
        String str2;
        if (str == null) {
            return;
        }
        C21629419e5 c21629419e5 = new C21629419e5(2, str);
        ItemDeletePresenter itemDeletePresenter = this.d;
        Aweme aweme = null;
        if (itemDeletePresenter != null) {
            str2 = itemDeletePresenter.a;
        } else {
            str2 = null;
        }
        c21629419e5.LJIILIIL = str2;
        if (itemDeletePresenter != null) {
            aweme = itemDeletePresenter.b;
        }
        c21629419e5.LJIILJJIL = aweme;
        EventBusWrapper.post(c21629419e5);
        Activity previousActivity = ActivityStack.getPreviousActivity();
        C1068460dnl c1068460dnl = (C1068460dnl) this.e.getValue();
        c1068460dnl.getClass();
        c1068460dnl.l.setValue(str);
        if (c0lnp != null) {
            c0lnp.LIZ(previousActivity);
        }
    }
}
