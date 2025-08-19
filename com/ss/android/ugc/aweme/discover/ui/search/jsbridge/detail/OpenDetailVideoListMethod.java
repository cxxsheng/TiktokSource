package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail;

import X.C1166420gLl;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.RNAweme;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OpenDetailVideoListMethod extends BaseCommonJavaMethod {
    public Disposable a;
    public final WeakReference<Context> b;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenDetailVideoListMethod(WeakReference<Context> contextRef, IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.b = contextRef;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(final JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        try {
            Disposable disposable = this.a;
            if (disposable != null) {
                Intrinsics.checkNotNull(disposable);
                if (!disposable.isDisposed()) {
                    Disposable disposable2 = this.a;
                    Intrinsics.checkNotNull(disposable2);
                    disposable2.dispose();
                }
            }
            if (jSONObject != null) {
                this.a = Observable.create(new ObservableOnSubscribe() { // from class: X.026L
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<RNAweme>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "awemeList");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        emitter.onNext(GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), string, new TypeToken<List<? extends RNAweme>>() { // from class: X.026M
                        }.getType()));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS249S0300000_26(jSONObject, this, iReturn, 9), 22));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.ope164", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "OpenDetailVideoListMethod");
            if (iReturn != null) {
                iReturn.onFailed(0, e.getMessage());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
