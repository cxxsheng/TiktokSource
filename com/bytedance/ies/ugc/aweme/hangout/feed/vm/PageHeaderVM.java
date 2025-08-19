package com.bytedance.ies.ugc.aweme.hangout.feed.vm;

import X.C105Y;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutSearchApi;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.utils.LimitedSizeQueue;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PageHeaderVM extends ViewModel {
    public final QArchLiveData<Integer> a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Word> c;
    public long d;
    public Disposable e;
    public long f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public PageHeaderVM() {
        QArchLiveData<Integer> qArchLiveData = new QArchLiveData<>();
        qArchLiveData.setValue(0);
        this.a = qArchLiveData;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>(null);
    }

    public final void Yk1(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(owner, observer);
    }

    public final boolean Zk1(HangoutPageBridge pageBridge, String trigger, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(pageBridge, "pageBridge");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (!z2 && System.currentTimeMillis() - this.d <= 5000) {
            return false;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            CommonUtilsKt.LJJI(this.c, null);
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySugSelfApiReq: trigger=");
        sb.append(trigger);
        sb.append(", detailBack=");
        sb.append(pageBridge.d);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        this.d = System.currentTimeMillis();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        HangoutSearchApi.RealApi realApi = HangoutSearchApi.LIZ;
        if (!z) {
            AfterFeedExtra afterFeedExtra = new AfterFeedExtra(HangoutUtilsKt.LIZIZ(pageBridge.b), (LimitedSizeQueue) pageBridge.c.getValue());
            if (afterFeedExtra.isValid()) {
                JSONObject jSONObject = new JSONObject();
                if (pageBridge.d) {
                    afterFeedExtra.putToTarget(jSONObject, new String[]{"recent_click_items"});
                } else {
                    afterFeedExtra.putToTarget(jSONObject, AfterFeedExtra.DEFAULT_TARGET_KEYS);
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
        }
        this.e = CommonUtilsKt.LJIIIIZZ(RxExtKt.LIZ(HangoutSearchApi.LIZ.sugWordsObservable("90216", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)), new ALambdaS906S0100000_22(this, 258));
        return true;
    }
}
