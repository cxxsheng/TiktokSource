package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout;

import X.C1401650mTA;
import X.C508190Jpe;
import X.InterfaceC1402700mUr;
import X.InterfaceC1403140mVZ;
import Y.AObserverS259S0100000_29;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class MomentPageTopLayoutPresenter extends MomentSyncPresenter {
    public View n;
    public DuxTextView o;
    public DuxImageView p;
    public View q;
    public Integer r;
    public final double s;

    public void Z(ConstraintSet cs) {
        Intrinsics.checkNotNullParameter(cs, "cs");
    }

    public MomentPageTopLayoutPresenter() {
        super(0);
        this.s = 0.5d;
    }

    public final int b0() {
        return DimensUtilKt.LIZ(44) + DeviceUtils.getStatusBarHeight(getQContext().context());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0381  */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0() {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter.a0():void");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        this.r = null;
        a0();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        QLiveData<Integer> doAdaptation;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS259S0100000_29(this, 55));
        }
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.b) != null) {
            qArchLiveData.observe(fragment, new C508190Jpe(new ALambdaS913S0100000_29(this, 215)), true);
        }
    }

    public void c0(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        View view;
        InterfaceC1403140mVZ interfaceC1403140mVZLIZJ;
        QArchLiveData<Boolean> qArchLiveData2;
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        boolean zAreEqual = false;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            C1401650mTA c1401650mTA2 = this.a.LIZIZ;
            if (c1401650mTA2 != null && (qArchLiveData2 = c1401650mTA2.c) != null) {
                zAreEqual = Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.FALSE);
            }
            InterfaceC1402700mUr interfaceC1402700mUr = this.a.LIZLLL;
            if (interfaceC1402700mUr != null && (interfaceC1403140mVZLIZJ = interfaceC1402700mUr.LIZJ()) != null) {
                interfaceC1403140mVZLIZJ.o11(FunctoolsKt.LIZJ(22), i, zAreEqual);
            }
            if (!zAreEqual && (view = this.f) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0mT5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2 = this.a.f;
                        if (view2 != null) {
                            view2.requestLayout();
                        }
                    }
                });
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyOnFirstItem: Notify TopSpace: ");
            sb.append(i);
            StringBuilderCache.release(sb);
            return;
        }
        this.r = Integer.valueOf(i);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.ris);
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w0m);
        this.p = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mm8);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.rit);
    }

    public final void d0(DuxTextView duxTextView, boolean z) {
        if (z) {
            if (duxTextView != null) {
                duxTextView.setShadowLayer(DimensUtilKt.LIZ(2), 0.0f, DimensUtilKt.LIZ(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }
}
