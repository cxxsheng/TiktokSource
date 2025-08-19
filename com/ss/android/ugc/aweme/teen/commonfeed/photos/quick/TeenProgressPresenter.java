package com.ss.android.ugc.aweme.teen.commonfeed.photos.quick;

import X.AbstractC1311350k7W;
import X.C1304100jvp;
import X.C1311360k7X;
import X.C1311370k7Y;
import Y.AObjectS165S0100000_28;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenListProgressBar;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProgressPresenter extends AbstractC1311350k7W {
    public C1311360k7X g;
    public TeenListProgressBar h;
    public boolean i;

    @Override // X.AbstractC1311350k7W, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        TeenListProgressBar teenListProgressBar = this.h;
        if (teenListProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
            teenListProgressBar = null;
        }
        teenListProgressBar.LJ();
    }

    @Override // X.AbstractC1311350k7W
    public final void T() {
        int size;
        List<ImageUrlStruct> list;
        TeenListProgressBar teenListProgressBar = this.h;
        TeenListProgressBar teenListProgressBar2 = null;
        if (teenListProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
            teenListProgressBar = null;
        }
        Aweme aweme = this.d;
        int i = 0;
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        teenListProgressBar.LJIIIIZZ(size);
        TeenListProgressBar teenListProgressBar3 = this.h;
        if (teenListProgressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
        } else {
            teenListProgressBar2 = teenListProgressBar3;
        }
        int childCount = teenListProgressBar2.getChildCount();
        while (i < childCount) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(teenListProgressBar2, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("图片");
            i++;
            sb.append(i);
            sb.append("，按钮");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC1311350k7W
    public final void observeVM(Fragment fragment) {
        QLiveData<Pair<String, Boolean>> qLiveData;
        QLiveData<C1311370k7Y> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1311360k7X c1311360k7XLIZ = C1304100jvp.LIZ(fragment);
        this.g = c1311360k7XLIZ;
        if (c1311360k7XLIZ != null && (qLiveData2 = c1311360k7XLIZ.b) != null) {
            qLiveData2.observe(fragment, new AObjectS165S0100000_28(this, 138));
        }
        C1311360k7X c1311360k7X = this.g;
        if (c1311360k7X != null && (qLiveData = c1311360k7X.g) != null) {
            qLiveData.observe(fragment, new AObjectS165S0100000_28(this, 139));
        }
    }

    @Override // X.AbstractC1311350k7W
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (TeenListProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        TeenListProgressBar teenListProgressBar = this.h;
        TeenListProgressBar teenListProgressBar2 = null;
        if (teenListProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
            teenListProgressBar = null;
        }
        teenListProgressBar.setMaskView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        TeenListProgressBar teenListProgressBar3 = this.h;
        if (teenListProgressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
            teenListProgressBar3 = null;
        }
        teenListProgressBar3.setOnProgressBarSelected(new ALambdaS912S0100000_28(this, 428));
        TeenListProgressBar teenListProgressBar4 = this.h;
        if (teenListProgressBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
        } else {
            teenListProgressBar2 = teenListProgressBar4;
        }
        teenListProgressBar2.setClickEnabled(true);
    }
}
