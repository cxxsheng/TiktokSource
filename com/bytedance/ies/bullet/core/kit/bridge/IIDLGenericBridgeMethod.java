package com.bytedance.ies.bullet.core.kit.bridge;

import X.C1504780p9V;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public interface IIDLGenericBridgeMethod<INPUT, OUTPUT> extends IGenericBridgeMethod {

    public interface ICallback<OUTPUT> extends IGenericBridgeMethod.ICallback {
        void onComplete(OUTPUT output);

        void onError(int i, String str);

        void onError(int i, String str, OUTPUT output);
    }

    void Nz(INPUT input, ICallback<OUTPUT> iCallback);

    ICallback Qj(C1504780p9V c1504780p9V);

    Class<?> getInnerClassType();

    void setLocalInputConverter(Function1<Object, ? extends Object> function1);

    void setLocalOutputConverter(Function1<Object, ? extends Object> function1);
}
