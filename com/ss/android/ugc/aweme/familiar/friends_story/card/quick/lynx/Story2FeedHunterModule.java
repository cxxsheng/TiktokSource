package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx;

import X.AbstractC1078480e3v;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedHunterModule extends QUIModule {
    public final QGroupPresenter2 a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedHunterModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public Story2FeedHunterModule() {
        super(R.id.y83);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new Story2FeedHunterPresenter());
        qGroupPresenter2.add(new AbstractC1078480e3v() { // from class: X.03dp
            public FrameLayout n;

            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.y83);
                this.n = frameLayout;
                ViewGroup.LayoutParams layoutParams = null;
                if (frameLayout != null) {
                    layoutParams = frameLayout.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMarginStart(0);
                    marginLayoutParams.setMarginEnd(0);
                    FrameLayout frameLayout2 = this.n;
                    if (frameLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
                    }
                }
            }
        });
        qGroupPresenter2.add(new Story2HunterDetailPresenter());
        this.a = qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e5, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
