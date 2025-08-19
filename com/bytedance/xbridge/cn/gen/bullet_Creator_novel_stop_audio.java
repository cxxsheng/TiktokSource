package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.novelapi.AudioPlayMgr;
import com.bytedance.ies.ugc.aweme.novelapi.AudioPlayMgr$observer$2$a;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelMethodProxy;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.e0;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class bullet_Creator_novel_stop_audio {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new e0(contextProviderFactory) { // from class: X.0l6l
            public final String c;

            @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.e0, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "provider");
                this.c = "novel.stop_audio";
            }

            @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.e0, X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                String sessionId;
                Activity activityLIZ;
                Object objCreateFailure;
                Lifecycle lifecycle;
                IKitViewService kitView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String bookId = params.optString("book_id");
                IBulletContainer iBulletContainer = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
                if (iBulletContainer == null || (kitView = iBulletContainer.getKitView()) == null || (sessionId = kitView.getSessionId()) == null) {
                    sessionId = "";
                }
                Context context = (Context) this.a.provideInstance(Context.class);
                Object obj = null;
                if (context == null) {
                    activityLIZ = null;
                } else {
                    try {
                        NovelMethodProxy.LIZ.getClass();
                        activityLIZ = NovelMethodProxy.LIZ(context);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.js.ada.nov9", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                if (activityLIZ instanceof FragmentActivity) {
                    objCreateFailure = (FragmentActivity) activityLIZ;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                ComponentActivity componentActivity = (ComponentActivity) obj;
                Lazy lazy = AudioPlayMgr.LIZ;
                Intrinsics.checkNotNull(bookId);
                Intrinsics.checkNotNullParameter(bookId, "bookId");
                if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.removeObserver((AudioPlayMgr$observer$2$a) AudioPlayMgr.LJI.getValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(bookId);
                sb.append('_');
                sb.append(sessionId);
                AudioPlayMgr.LIZJ(StringBuilderCache.release(sb));
                iReturn.onRawSuccess(new JSONObject());
            }
        };
    }
}
