package com.bytedance.android.window.shop.widget;

import X.C504530Jjk;
import X.C609610Noq;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.window.base.shop.PrefetchScene;
import com.bytedance.android.window.shop.home.ECWindowJobKeys;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.prefetch.WindowComponentPrefetchJobKey;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.api.WindowComponentRequestParam;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowComponentUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(ECWindowViewModel viewModel, C504530Jjk c504530Jjk) {
        WindowComponentPrefetchJobKey componentJobKey;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ECWindowParam eCWindowParam = viewModel.i;
        ShopRepository shopRepository = ShopRepository.LIZ;
        WindowComponentRequestParam windowComponentRequestParam = new WindowComponentRequestParam();
        windowComponentRequestParam.setSecAuthorId(eCWindowParam.getSecAuthorId());
        windowComponentRequestParam.setSourceType(eCWindowParam.getSourceType());
        windowComponentRequestParam.setPassThroughApi(String.valueOf(eCWindowParam.getPassThroughParams().get("pass_through_api")));
        windowComponentRequestParam.setExtraSchema(eCWindowParam.getExtraSchema());
        windowComponentRequestParam.setSceneParams(c504530Jjk);
        ECWindowJobKeys windowJobKeys = eCWindowParam.getWindowJobKeys();
        if (windowJobKeys != null) {
            componentJobKey = windowJobKeys.getComponentJobKey();
        } else {
            componentJobKey = null;
        }
        shopRepository.getClass();
        Observable observableLIZIZ = C609610Noq.LIZIZ(PrefetchScene.WINDOW, componentJobKey);
        if (observableLIZIZ == null) {
            observableLIZIZ = ShopRepository.LIZ(windowComponentRequestParam);
        }
        Disposable disposableSubscribe = observableLIZIZ.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(viewModel, 499), 105), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(239), 105));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
