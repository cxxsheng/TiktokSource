package com.bytedance.android.window.shop.home.header;

import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS765S0100000_14;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHybridListOperationPlugin$createJsbActions$2 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public WindowHybridListOperationPlugin$createJsbActions$2(Object obj) {
        super(1, obj, WindowHybridListOperationPlugin.class, "updateHybridList", "updateHybridList(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        WindowHybridListOperationPlugin windowHybridListOperationPlugin = (WindowHybridListOperationPlugin) this.receiver;
        if (windowHybridListOperationPlugin.b.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0 && ECWindowJsbPlugin.LJI(windowHybridListOperationPlugin.c.i.getSecAuthorId(), p0)) {
            Disposable disposableSubscribe = Observable.create(new AOSubscribeS765S0100000_14(p0, 1)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(windowHybridListOperationPlugin, 429), 87), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(208), 87));
            ECWindowViewModel eCWindowViewModel = windowHybridListOperationPlugin.c;
            Intrinsics.checkNotNull(disposableSubscribe);
            eCWindowViewModel.add(disposableSubscribe);
        }
    }
}
