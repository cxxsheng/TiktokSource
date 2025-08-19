package com.ss.android.ugc.aweme.playlet.uimodule;

import X.C14HE;
import X.C1695020u6L;
import X.C920003bv;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletInnerRightBottomSkipAdModule extends DetailFeedQUIModule<FeedParam> {
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayletInnerRightBottomSkipAdModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QPresenter) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerRightBottomSkipAdModule(IDetailFeedContext detailFeedContext) {
        super(R.id.to6, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(detailFeedContext, (IDetailFeedContext<FeedParam>) 974));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        ALog.i("PlayletInnerRightBottomSkipAdModule", "onViewCreated");
        C1695020u6L c1695020u6L = (C1695020u6L) this.d.getValue();
        if (c1695020u6L != null) {
            view.setVisibility(8);
            c1695020u6L.b = view;
            c1695020u6L.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.to__res_0x7f0a817f);
            View view2 = c1695020u6L.b;
            if (view2 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.to_);
            } else {
                dmtTextView = null;
            }
            c1695020u6L.c = dmtTextView;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2841, viewGroup, false);
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        if (C14HE.LJIIJ(context) < 51) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = UnitExtKt.LIZIZ(36);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
