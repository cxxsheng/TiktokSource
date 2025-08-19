package com.ss.android.ecom.pigeon.base.init.impl;

import X.C0BI0;
import X.C783000Ugp;
import android.content.Context;
import com.ss.android.ecom.pigeon.base.debug.IPigeonDebugDepend;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.net.DefaultNetDependHolder;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class AbsPigeonBridge {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(156));
    public C0BI0 LIZIZ;

    public IPigeonDebugDepend getDebugDepend() {
        return null;
    }

    public abstract IPigeonHttpDepend getHttpDepend();

    public abstract ILogDepend getLogDepend();

    public boolean interceptNoWsPullLink() {
        return false;
    }

    public abstract boolean isLogin();

    public boolean isMsgAlwaysRead(IMessageModel pigeonMessage) {
        Intrinsics.checkNotNullParameter(pigeonMessage, "pigeonMessage");
        return false;
    }

    public void onIMInitResult(int i, int i2) {
    }

    public void onPullMsg(int i, int i2) {
    }

    public abstract void onTokenInvalid(int i);

    public boolean shouldIgnoreMsg(Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        return false;
    }

    public IPigeonFrontierDepend getFrontierDepend() {
        return DefaultNetDependHolder.LIZ.getFrontierImpl();
    }

    public IPigeonKVCacheDepend getKVCacheDepend(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (C783000Ugp) this.LIZ.getValue();
    }

    @Deprecated(message = "use getKVCacheDepend", replaceWith = @ReplaceWith(expression = "getKVCacheDepend(context)", imports = {}))
    public IPigeonKVCacheDepend getKVCacheDependOld(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new C0BI0(context);
            }
        }
        C0BI0 c0bi0 = this.LIZIZ;
        if (c0bi0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kvCacheDependOld");
            return null;
        }
        return c0bi0;
    }
}
