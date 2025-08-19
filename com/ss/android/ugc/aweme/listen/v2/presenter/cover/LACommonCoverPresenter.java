package com.ss.android.ugc.aweme.listen.v2.presenter.cover;

import X.C14KV;
import X.C20140813kZ;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.LACoverContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public final class LACommonCoverPresenter extends ListenAwemeBaseCoverPresenter {
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10988m;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        MutableLiveData<Integer> mutableLiveData;
        super.onUnBind();
        if (getFragment() != null && (listenAwemeFragmentVMU = U()) != null && (mutableLiveData = listenAwemeFragmentVMU.o) != null) {
            mutableLiveData.removeObserver((Observer) this.f10988m.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACommonCoverPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10988m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 327));
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter
    public final void d0(C20140813kZ c20140813kZ) {
        int iRoundToInt;
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        MutableLiveData<Integer> mutableLiveData;
        Aweme aweme;
        Video video;
        float fCoerceAtLeast;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3_1_res_0x7f0ac430);
        if (C14KV.LIZLLL()) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        LACoverContainer lACoverContainer = (LACoverContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n3__res_0x7f0a5e39);
        if (lACoverContainer != null) {
            lACoverContainer.setElevation(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            lACoverContainer.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
            if (ListenAwemeABKt.LIZ()) {
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null && (video = aweme.getVideo()) != null) {
                    int width = video.getWidth();
                    Video video2 = c20140813kZ.getAweme().getVideo();
                    if (video2 != null) {
                        int height = video2.getHeight();
                        if (width < height) {
                            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(width / height, 0.75f);
                        } else {
                            fCoerceAtLeast = width / height;
                        }
                        lACoverContainer.setExpectedContentRatio(Float.valueOf(fCoerceAtLeast));
                        lACoverContainer.requestLayout();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            Fragment fragment = getFragment();
            if (fragment != null && (listenAwemeFragmentVMU = U()) != null && (mutableLiveData = listenAwemeFragmentVMU.o) != null) {
                mutableLiveData.observe(fragment, (Observer) this.f10988m.getValue());
            }
        }
    }
}
