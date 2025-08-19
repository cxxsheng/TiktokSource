package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.C1292890jdk;
import X.C1304650jwi;
import X.C1314940kDJ;
import Y.AConsumerS97S0100000_9;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class FlashMobDetailViewModel extends C1304650jwi {
    public final FlashMobDetailApi u;
    public String v;
    public String w;

    public FlashMobDetailViewModel() {
        FlashMobDetailApi.LIZ.getClass();
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX_SI);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ.put(CachePolicy.class, new CachePolicy(300000, 1, 16, null, 8));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        Object objCreate = iBuilderCreateBuilder.build().create(FlashMobDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.u = (FlashMobDetailApi) objCreate;
        this.v = "";
    }

    public final void Zk1(boolean z) {
        Integer num = -3;
        if (StringUtilsKt.isNonNullOrEmpty(this.v)) {
            MutableLiveData<Integer> mutableLiveData = this.e;
            if (!z) {
                num = -2;
            }
            mutableLiveData.setValue(num);
            return;
        }
        MutableLiveData<Integer> mutableLiveData2 = this.d;
        if (!z) {
            num = -2;
        }
        mutableLiveData2.setValue(num);
    }

    public final void Yk1(final CompositeDisposable compositeDisposable) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0G1s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Yk1(compositeDisposable);
                }
            });
            return;
        }
        String str = this.w;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Boolean value = this.c.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                if (StringUtilsKt.isNonNullOrEmpty(this.v)) {
                    Boolean value2 = this.h.getValue();
                    Boolean bool2 = Boolean.FALSE;
                    if (Intrinsics.areEqual(value2, bool2)) {
                        this.h.setValue(bool2);
                        this.e.setValue(-1);
                        return;
                    }
                }
                this.c.setValue(bool);
                FlashMobDetailApi flashMobDetailApi = this.u;
                String str2 = this.w;
                Intrinsics.checkNotNull(str2);
                String str3 = this.v;
                if (str3 == null) {
                    str3 = "";
                }
                Disposable disposableSubscribe = flashMobDetailApi.getCreationResourceDetail(str2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 679), 75), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 680), 75));
                if (compositeDisposable != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
        }
    }
}
