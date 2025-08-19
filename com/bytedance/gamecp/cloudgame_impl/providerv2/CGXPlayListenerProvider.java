package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C0X5S;
import X.C123Y;
import X.C197412125n;
import X.C1EWE;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.xplaylistener.CGXPlayWrapperListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

@CloudGameRuntimeProvider(isLazyInit = false, priority = -2147483646)
/* loaded from: classes35.dex */
public final class CGXPlayListenerProvider extends C123Y implements C0X5S {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 337));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        CGXPlayWrapperListener cGXPlayWrapperListener = (CGXPlayWrapperListener) this.b.getValue();
        cGXPlayWrapperListener.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cGXPlayWrapperListener);
        sb.append(" clear ->>> map.size = ");
        sb.append(cGXPlayWrapperListener.LIZ().size());
        C1EWE.LIZIZ(6, "CGXPlayWrapperListener", StringBuilderCache.release(sb));
        cGXPlayWrapperListener.LIZ().clear();
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        Iterator<Map.Entry<String, C197412125n>> it = ((CGXPlayWrapperListener) this.b.getValue()).LIZ().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, C197412125n> next = it.next();
            String key = next.getKey();
            if (next.getValue().c == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryUnregisterOnActivityDestroy ->>> tag = ");
                sb.append(key);
                C1EWE.LIZIZ(4, "CGXPlayWrapperListener", StringBuilderCache.release(sb));
                it.remove();
            }
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }
}
