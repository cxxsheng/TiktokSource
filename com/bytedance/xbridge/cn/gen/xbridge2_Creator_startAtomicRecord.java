package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493250oqu;
import Y.AObjectS286S0100000_16;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_startAtomicRecord {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493250oqu() { // from class: X.0ouD
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                long jLongValue;
                InterfaceC1493260oqv params = (InterfaceC1493260oqv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                C706090Rg4 c706090Rg4 = (C706090Rg4) contextProviderFactory.provideInstance(C706090Rg4.class);
                if (c706090Rg4 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "RecordController not found", null, 4, null);
                    return;
                }
                ComponentActivity componentActivity = (ComponentActivity) contextProviderFactory.provideInstance(FragmentActivity.class);
                if (componentActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "FragmentActivity not found", null, 4, null);
                    return;
                }
                if (componentActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    Number shootMaxTime = params.getShootMaxTime();
                    if (shootMaxTime != null) {
                        jLongValue = shootMaxTime.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    c706090Rg4.LJ = jLongValue;
                    if (c706090Rg4.LJFF.compareAndSet(false, true)) {
                        c706090Rg4.LJI = 0L;
                        Workspace workspace = c706090Rg4.LIZIZ.vD0().j;
                        if (workspace != null) {
                            workspace.a.E8();
                        }
                        c706090Rg4.LIZJ.Xq().LIZ(c706090Rg4.LJII);
                        c706090Rg4.LIZJ.Xq().observe(c706090Rg4.LIZ, c706090Rg4.LJII);
                        c706090Rg4.LIZJ.sg0().observe(c706090Rg4.LIZ, new AObjectS286S0100000_16(c706090Rg4, 586));
                        c706090Rg4.LIZJ.Bl(new C0R56(RecordingSpeed.NORMAL));
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1493270oqw.class), null, 2, null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("activity state is ");
                sb.append(componentActivity.getLifecycle().getCurrentState().name());
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
