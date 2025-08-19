package com.ss.android.ugc.aweme.openplatform.auth;

import X.C2334721GKl;
import X.InterfaceC2334751GKo;
import X.RunnableC1558590qYI;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.openplatform.auth.BulletAuthLynxCard;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class BulletAuthLynxCard implements InterfaceC2334751GKo {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final Lazy LIZJ;
    public ILynxKitViewService LIZLLL;
    public RunnableC1558590qYI LJ;
    public final Map<String, Object> LJFF;

    @Override // X.InterfaceC2334751GKo
    public final void release() {
        LIZLLL().release();
    }

    public final BulletContainerView LIZLLL() {
        return (BulletContainerView) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC2334751GKo
    public final String getSessionId() {
        return LIZLLL().getSessionId();
    }

    @Override // X.InterfaceC2334751GKo
    public final View LIZ() {
        IBulletContainer.DefaultImpls.setLoadingView$default(LIZLLL(), BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(this.LIZ), 0, 0, 0, 0, 0, 62, null);
        return LIZLLL();
    }

    @Override // X.InterfaceC2334751GKo
    public final Object LIZIZ(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(true);
    }

    @Override // X.InterfaceC2334751GKo
    public final void LIZJ(final C2334721GKl c2334721GKl) {
        LIZLLL().loadUri(this.LIZIZ, null, new IBulletLifeCycle.Base() { // from class: X.0qYF
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    interfaceC1558600qYJ.LIZ(uri);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    interfaceC1558600qYJ.LIZIZ();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    interfaceC1558600qYJ.onLoadFail(uri, e);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                ILynxKitViewService iLynxKitViewService;
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                BulletAuthLynxCard bulletAuthLynxCard = this;
                if (iKitViewService instanceof ILynxKitViewService) {
                    iLynxKitViewService = (ILynxKitViewService) iKitViewService;
                } else {
                    iLynxKitViewService = null;
                }
                bulletAuthLynxCard.LIZLLL = iLynxKitViewService;
                RunnableC1558590qYI runnableC1558590qYI = bulletAuthLynxCard.LJ;
                if (runnableC1558590qYI != null) {
                    runnableC1558590qYI.run();
                }
                BulletAuthLynxCard bulletAuthLynxCard2 = this;
                bulletAuthLynxCard2.LJ = null;
                ILynxKitViewService iLynxKitViewService2 = bulletAuthLynxCard2.LIZLLL;
                if (iLynxKitViewService2 != null) {
                    iLynxKitViewService2.updateGlobalProps(bulletAuthLynxCard2.LJFF);
                }
                ILynxKitViewService iLynxKitViewService3 = this.LIZLLL;
                if (iLynxKitViewService3 != null) {
                    iLynxKitViewService3.registerSecureService(new AbstractC1526600pih() { // from class: X.0qYD
                        @Override // X.AbstractC1526600pih
                        public final String LIZ() {
                            return "open_platform";
                        }
                    });
                }
            }
        });
    }

    @Override // X.InterfaceC2334751GKo
    public final void updateGlobalProps(final Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qYG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BulletAuthLynxCard bulletAuthLynxCard = this.a;
                ILynxKitViewService iLynxKitViewService = bulletAuthLynxCard.LIZLLL;
                if (iLynxKitViewService != null) {
                    iLynxKitViewService.updateGlobalProps(props);
                    return;
                }
                Map<String, Object> map = bulletAuthLynxCard.LJFF;
                Map<String, Object> map2 = props;
                synchronized (map) {
                    ((HashMap) bulletAuthLynxCard.LJFF).putAll(map2);
                }
            }
        });
    }

    @Override // X.InterfaceC2334751GKo
    public final void updateScreenMetrics(int i, int i2) {
        ILynxKitViewService iLynxKitViewService = this.LIZLLL;
        if (iLynxKitViewService != null) {
            iLynxKitViewService.updateScreenMetrics(i, i2);
        } else {
            this.LJ = new RunnableC1558590qYI(this, i, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0qYK] */
    @Override // X.InterfaceC2334751GKo
    public final void sendEvent(final String eventName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        final ?? r2 = new IEvent() { // from class: X.0qYK
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return eventName;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    return new JSONObject();
                }
                return jSONObject2;
            }
        };
        TimonTransmit.android_view_View_post(LIZLLL(), new Runnable() { // from class: X.0qYH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL().onEvent(r2);
            }
        });
    }

    public BulletAuthLynxCard(Context context, Uri authSchema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authSchema, "authSchema");
        this.LIZ = context;
        this.LIZIZ = authSchema;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 398));
        this.LJFF = new HashMap();
    }
}
