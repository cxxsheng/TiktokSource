package com.bytedance.ies.ugc.aweme.novelapi.jsb;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public abstract class e0 extends AbstractC1506330pC0 {
    public final ContextProviderFactory a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    public static final class a implements com.bytedance.ies.ugc.aweme.novelapi.jsb.a {
        public final /* synthetic */ IBulletContainer LIZ;

        public a(IBulletContainer iBulletContainer) {
            this.LIZ = iBulletContainer;
        }

        @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.a
        public final void sendEvent(String name, JSONObject params) {
            IKitViewService kitView;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            IBulletContainer iBulletContainer = this.LIZ;
            if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null) {
                kitView.sendEvent(name, params);
            }
        }
    }

    public static final class b implements com.bytedance.ies.ugc.aweme.novelapi.jsb.a {
        public final /* synthetic */ IBulletContainer LIZ;

        public b(IBulletContainer iBulletContainer) {
            this.LIZ = iBulletContainer;
        }

        @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.a
        public final void sendEvent(String name, JSONObject params) {
            IKitViewService kitView;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            IBulletContainer iBulletContainer = this.LIZ;
            if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null) {
                kitView.sendEvent(name, params);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ContextProviderFactory provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = IBridgeMethod.Access.PROTECT;
    }

    @Override // X.AbstractC1506330pC0
    public void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        View viewRealView;
        boolean z;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IBulletContainer iBulletContainer = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
        Context context = (Context) this.a.provideInstance(Context.class);
        if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView == null) {
            z = true;
        } else {
            z = viewRealView instanceof WebView;
        }
        if (z) {
            ALog.i("NovelServiceImpl", "webview jsb 入口 ");
            NovelMethodProxy novelMethodProxy = NovelMethodProxy.LIZ;
            a aVar = new a(iBulletContainer);
            novelMethodProxy.getClass();
            NovelMethodProxy.LIZJ(getName(), params, iReturn, (WebView) viewRealView, viewRealView, context, aVar);
            return;
        }
        ALog.i("NovelServiceImpl", "其他 jsb 入口 ");
        NovelMethodProxy novelMethodProxy2 = NovelMethodProxy.LIZ;
        String name = getName();
        b bVar = new b(iBulletContainer);
        novelMethodProxy2.getClass();
        NovelMethodProxy.LIZJ(name, params, iReturn, null, viewRealView, context, bVar);
    }
}
