package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar;

import X.C1474405j9;
import X.InterfaceC1403230mVi;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageBottomListPresenter extends MomentSyncPresenter {
    public final InterfaceC1403230mVi n;
    public View o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageBottomListPresenter(InterfaceC1403230mVi unionContext) {
        super(0);
        Intrinsics.checkNotNullParameter(unionContext, "unionContext");
        this.n = unionContext;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.mn2);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS913S0100000_29(this, 172));
        }
        View view = this.o;
        if (view != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ResUtilKt.getString(R.string.__res_0x7f115df3));
            sb.append("，按钮");
            C1474405j9.LIZ(view, StringBuilderCache.release(sb));
        }
    }
}
