package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import Y.ACallableS427S0100000_40;
import Y.AContinuationS14S0100100_40;
import Y.AContinuationS685S0100000_40;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes36.dex */
public final class h0 extends ViewModel {
    public int i;
    public int k;
    public final MutableLiveData<List<LandingPageMiniAppInfo>> a = new MutableLiveData<>();
    public final MutableLiveData<List<LandingPageMiniAppInfo>> b = new MutableLiveData<>();
    public final MutableLiveData<MiniAppOrderListResponse> c = new MutableLiveData<>();
    public final MutableLiveData<List<MiniAppDiamondInfo>> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final MutableLiveData<MiniAppGuidancePopupInfo> f = new MutableLiveData<>();
    public final MutableLiveData<String> g = new MutableLiveData<>();
    public final MutableLiveData<String> h = new MutableLiveData<>();
    public String j = "";
    public String l = "";

    public static final class a {
    }

    public final void Yk1(boolean z) {
        if ((this.k & DisableConfig.DiamondView.getValue()) == 0) {
            Task.callInBackground(new ACallableS427S0100000_40(this, 26)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 9), Task.UI_THREAD_EXECUTOR);
        }
        int i = this.k;
        DisableConfig disableConfig = DisableConfig.RecentUsedAndCollectedView;
        if ((i & disableConfig.getValue()) == 0) {
            Task.callInBackground(new ACallableS427S0100000_40(this, 21)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 5), Task.UI_THREAD_EXECUTOR);
        }
        if ((this.k & disableConfig.getValue()) == 0) {
            Task.callInBackground(new ACallableS427S0100000_40(this, 24)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 7), Task.UI_THREAD_EXECUTOR);
        }
        if (z) {
            if ((this.k & DisableConfig.UpdateView.getValue()) == 0) {
                Task.callInBackground(new ACallableS427S0100000_40(this, 25)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 8), Task.UI_THREAD_EXECUTOR);
            }
            if ((this.k & DisableConfig.BannerView.getValue()) == 0) {
                Task.callInBackground(new ACallableS427S0100000_40(this, 23)).continueWith(new AContinuationS685S0100000_40(this, 12), Task.UI_THREAD_EXECUTOR);
            }
            if ((this.k & DisableConfig.RankView.getValue()) == 0) {
                Task.callInBackground(new ACallableS427S0100000_40(this, 28)).continueWith(new AContinuationS685S0100000_40(this, 13), Task.UI_THREAD_EXECUTOR);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Task taskCallInBackground = Task.callInBackground(new ACallableS427S0100000_40(this, 22));
            AContinuationS14S0100100_40 aContinuationS14S0100100_40 = new AContinuationS14S0100100_40(jCurrentTimeMillis, this, 6);
            Executor executor = Task.UI_THREAD_EXECUTOR;
            taskCallInBackground.continueWith(aContinuationS14S0100100_40, executor);
            Task.callInBackground(new ACallableS427S0100000_40(this, 27)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 10), executor);
        }
    }
}
