package com.bytedance.ies.ugc.aweme.novelapi.jsb;

import X.InterfaceC537170KvI;
import android.content.Context;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class s extends BaseCommonJavaMethod {
    public final IESJsBridge a;
    public WeakReference<Context> b;

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(WeakReference weakReference) {
        this.b = weakReference;
        return this;
    }

    /* loaded from: classes20.dex */
    public static final class b implements InterfaceC537170KvI {
        public final /* synthetic */ BaseCommonJavaMethod.IReturn LIZ;

        public b(BaseCommonJavaMethod.IReturn iReturn) {
            this.LIZ = iReturn;
        }

        @Override // X.InterfaceC537170KvI
        public final void onRawSuccess(JSONObject jSONObject) {
            BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
            if (iReturn != null) {
                iReturn.onRawSuccess(jSONObject);
            }
        }

        @Override // X.InterfaceC537170KvI
        public final void onSuccess(Object obj) {
            BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
            if (iReturn != null) {
                iReturn.onSuccess(obj);
            }
        }

        @Override // X.InterfaceC537170KvI
        public final void onFailed(int i, String str) {
            BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
            if (iReturn != null) {
                iReturn.onFailed(i, str);
            }
        }

        @Override // X.InterfaceC537170KvI
        public final void onFailed(int i, String str, Object obj) {
            BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
            if (iReturn != null) {
                iReturn.onFailed(i, str);
            }
        }

        @Override // X.InterfaceC537170KvI
        public final void onSuccess(Object obj, int i, String str) {
            BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
            if (iReturn != null) {
                iReturn.onSuccess(obj, i, str);
            }
        }
    }

    public static final class c implements com.bytedance.ies.ugc.aweme.novelapi.jsb.a {
        public c() {
        }

        @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.a
        public final void sendEvent(String name, JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            s.this.sendEvent(name, params, 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(IESJsBridge iesJsBridge) {
        super(iesJsBridge);
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        this.a = iesJsBridge;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        Context context;
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("func");
        NovelMethodProxy novelMethodProxy = NovelMethodProxy.LIZ;
        Intrinsics.checkNotNull(strOptString);
        b bVar = new b(iReturn);
        WebView webView = this.a.getWebView();
        WebView webView2 = this.a.getWebView();
        WeakReference<Context> weakReference = this.b;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        c cVar = new c();
        novelMethodProxy.getClass();
        NovelMethodProxy.LIZJ(strOptString, jSONObject, bVar, webView, webView2, context, cVar);
    }
}
