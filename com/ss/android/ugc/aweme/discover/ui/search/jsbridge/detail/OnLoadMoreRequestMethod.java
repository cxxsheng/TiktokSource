package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail;

import X.C1166420gLl;
import X.C1213630hZu;
import X.C562600LvD;
import Y.AConsumerS113S0100000_26;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.OnLoadMoreRequestMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.RNAweme;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class OnLoadMoreRequestMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnLoadMoreRequestMethod(IESJsBridge bridge) {
        super(bridge);
        Intrinsics.checkNotNullParameter(bridge, "bridge");
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(final JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        try {
            C562600LvD.LIZ = C1213630hZu.LIZ();
            if (jSONObject != null) {
                Observable.create(new ObservableOnSubscribe() { // from class: X.026P
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<Aweme>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "message");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if (TextUtils.equals("success", string)) {
                            if (C562600LvD.LIZ instanceof C1213590hZq) {
                                OnLoadMoreRequestMethod onLoadMoreRequestMethod = this;
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "awemeList");
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                onLoadMoreRequestMethod.getClass();
                                Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), string2, new TypeToken<List<? extends RNAweme>>() { // from class: X.026Q
                                }.getType());
                                Intrinsics.checkNotNull(objFromJson);
                                if (objFromJson == null) {
                                    objFromJson = CollectionsKt__CollectionsKt.emptyList();
                                }
                                emitter.onNext(objFromJson);
                                return;
                            }
                            return;
                        }
                        emitter.onNext(CollectionsKt__CollectionsKt.emptyList());
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(jSONObject, iReturn, 21), 11));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.onl5", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "OnLoadMoreRequestMethod");
            if (iReturn != null) {
                iReturn.onFailed(0, e.getMessage());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
