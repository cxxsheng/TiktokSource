package com.bytedance.android.window.shop.home;

import X.C279760Ar5;
import X.C607140Nkr;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.dto.WindowProductExtDataDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowTabExtViewModel extends BaseViewModel {
    public final ConcurrentHashMap<String, WeakReference<Function2<String, C279760Ar5, Unit>>> a;
    public final ConcurrentHashMap<String, C279760Ar5> b;

    public WindowTabExtViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new ConcurrentHashMap<>();
        this.b = new ConcurrentHashMap<>();
    }

    public final void Yk1(String secAuthorId, String passThroughApi, List<? extends WindowV2ProductItemVO> products) {
        Observable<WindowProductExtDataDTO> observableError;
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(passThroughApi, "passThroughApi");
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            String strTakeIfNotBlank = StringUtilsKt.takeIfNotBlank(((WindowV2ProductItemVO) it.next()).H);
            if (strTakeIfNotBlank != null) {
                arrayList.add(strTakeIfNotBlank);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ECWindowApi.LIZ.getClass();
        ECWindowApi eCWindowApi = C607140Nkr.LIZJ;
        if (eCWindowApi == null || (observableError = eCWindowApi.getCardExtData(secAuthorId, passThroughApi, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null))) == null) {
            observableError = Observable.error(new Throwable("ECNetworkService not init"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableError).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS891S0100000_7(this, 493), 86), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(207), 86));
        Intrinsics.checkNotNull(disposableSubscribe);
        add(disposableSubscribe);
    }
}
