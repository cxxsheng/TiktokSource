package com.bytedance.xbridge.cn.gen;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_keepCleanMode {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new BaseBridgeMethod(contextProviderFactory) { // from class: X.0qol
            public final String a;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "keepCleanMode";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
                final Fragment fragmentLIZLLL;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                final boolean zOptBoolean = params.optBoolean("keep");
                SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("keepCleanModeXBridge: ");
                sb.append(zOptBoolean);
                splashAdLogger.i(str, StringBuilderCache.release(sb));
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null) {
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qom
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1673720tXz c1673720tXz;
                            C1673830tYA<Boolean> c1673830tYA;
                            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
                            if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.e) != null) {
                                c1673830tYA.setValue(Boolean.valueOf(zOptBoolean));
                            }
                        }
                    });
                }
            }
        };
    }
}
