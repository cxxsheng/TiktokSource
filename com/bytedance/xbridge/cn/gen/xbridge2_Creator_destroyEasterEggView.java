package com.bytedance.xbridge.cn.gen;

import X.AbstractC880650YZw;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge2_Creator_destroyEasterEggView {
    public static IDLXBridgeMethod create() {
        return new AbstractC880650YZw() { // from class: X.0YZu
            public C880470YZe d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                String canonicalName;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    Context context = (Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class);
                    if (context instanceof SearchResultActivity) {
                        this.d = (C880470YZe) ViewModelProviders.of((FragmentActivity) context).get(C880470YZe.class);
                    }
                    C880470YZe c880470YZe = this.d;
                    if (c880470YZe != null) {
                        c880470YZe.Yk1(1);
                    }
                    XBaseResultModel xBaseResultModel = (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC880640YZv.class);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success");
                    if (context == null) {
                        canonicalName = "context is null";
                    } else {
                        canonicalName = context.getClass().getCanonicalName();
                    }
                    sb.append(canonicalName);
                    callback.onSuccess(xBaseResultModel, StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xde", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "ShowEasterEggMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
