package com.ss.android.ugc.aweme.openplatform.webjsb.xbridge;

import X.AbstractC532530Kno;
import X.C14RO;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform.utils.ChooseMediaHelper;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChooseAvatarMethod extends AbstractC532530Kno implements ActivityResultListener, StatefulMethod {
    public CompletionBlock<Object> d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 268));

    public final Context getContext() {
        ContextProviderFactory contextProviderFactory;
        Context context;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
            return context;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (Context) contextProviderFactory3.provideInstance(Context.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = callback;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != 0) {
            if (activity instanceof IActivityResult) {
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.IActivityResult");
                ((IActivityResult) activity).setActivityResultListener(this);
            } else if (activity instanceof C14RO) {
                Object baseContext = activity.getBaseContext();
                if (baseContext instanceof IActivityResult) {
                    ((IActivityResult) baseContext).setActivityResultListener(this);
                }
            }
            OpenPlatformServiceImpl.LJJIII().LJIIIZ(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) throws IOException {
        Context context = getContext();
        if ((context instanceof Activity) && context != null) {
            switch (i) {
                case 20001:
                    ChooseMediaHelper.LIZIZ(context, intent, (String) this.e.getValue());
                    return true;
                case 20002:
                    ChooseMediaHelper.LIZ(context, (String) this.e.getValue());
                    return true;
                case 20003:
                    ChooseMediaHelper.LIZJ(context, intent, AFLambdaS365S0000000_12.get$arr$(549));
                    CompletionBlock<Object> completionBlock = this.d;
                    if (completionBlock == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("callback");
                        completionBlock = null;
                    }
                    completionBlock.onRawSuccess(null);
                    return true;
                default:
                    return true;
            }
        }
        return false;
    }
}
