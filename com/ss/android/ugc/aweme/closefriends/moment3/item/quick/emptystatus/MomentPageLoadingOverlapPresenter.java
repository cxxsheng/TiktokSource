package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.emptystatus;

import X.C1168504au;
import X.C1400610mRU;
import X.C1401650mTA;
import X.C1402610mUi;
import X.C1402880mV9;
import X.InterfaceC1402700mUr;
import X.InterfaceC1403140mVZ;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageLoadingOverlapPresenter extends MomentSyncPresenter {
    public MomentPageLoadingOverlapPresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            Z(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData2 = c1401650mTA.b) != null) {
            qArchLiveData2.observe(fragment, new C1168504au(new ALambdaS913S0100000_29(this, CameraPositionSearchWaitTime.DEFAULT)), true);
        }
        C1402880mV9 c1402880mV9 = this.a.LIZ;
        if (c1402880mV9 != null && (qArchLiveData = c1402880mV9.b) != null) {
            qArchLiveData.observe(fragment, new C1168504au(new ALambdaS913S0100000_29(this, 201)));
        }
    }

    public final void Z(boolean z) {
        InterfaceC1403140mVZ interfaceC1403140mVZLIZJ;
        InterfaceC1403140mVZ interfaceC1403140mVZLIZJ2;
        C1400610mRU c1400610mRU = this.a;
        if (c1400610mRU.LJI instanceof C1402610mUi) {
            View viewRootView = getQContext().getUiManager().rootView();
            int measuredHeight = (int) (((viewRootView.getMeasuredHeight() - viewRootView.getMeasuredWidth()) * 0.434d) + 0.5d);
            InterfaceC1402700mUr interfaceC1402700mUr = this.a.LIZLLL;
            if (interfaceC1402700mUr != null && (interfaceC1403140mVZLIZJ2 = interfaceC1402700mUr.LIZJ()) != null) {
                interfaceC1403140mVZLIZJ2.o11(FunctoolsKt.LIZJ(22), measuredHeight, !z);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showLoading: Notify TopSpace: ");
            sb.append(measuredHeight);
            StringBuilderCache.release(sb);
            return;
        }
        InterfaceC1402700mUr interfaceC1402700mUr2 = c1400610mRU.LIZLLL;
        if (interfaceC1402700mUr2 == null || (interfaceC1403140mVZLIZJ = interfaceC1402700mUr2.LIZJ()) == null) {
            return;
        }
        interfaceC1403140mVZLIZJ.o11(0.0f, 0, !z);
    }
}
