package com.bytedance.ies.bullet.ui.common;

import X.C0XNL;
import X.C1533490pto;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import defpackage.v2;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class BulletContainerView extends BulletCardView {
    public BDXContainerModel containerModel;
    public Function0<Unit> errorCloseMethod;
    public Function0<Unit> errorReloadMethod;
    public View errorView;
    public IViewService errorViewService;
    public long loadingDelayInMilliSeconds;
    public Timer loadingTimer;
    public TimerTask loadingTimerTask;
    public View loadingView;
    public IViewService loadingViewService;
    public Drawable originBackground;
    public View placeholderView;
    public View secureDenyView;
    public View secureNoticeView;
    public boolean shouldInterceptShowLoading;
    public boolean useCustomBackground;

    public boolean com_bytedance_ies_bullet_ui_common_BulletContainerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_bullet_ui_common_BulletContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void dispatchHideLoading() {
        BulletLogger.INSTANCE.printLog("message:BulletContainerView dispatchHideLoading", LogLevel.I, "");
        hideLoadingView();
    }

    public void dispatchShowLoading() {
        BulletLogger.INSTANCE.printLog("message:BulletContainerView dispatchShowLoading", LogLevel.I, "");
        showLoadingView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View getLoadingView() {
        ILoadingView iLoadingView;
        initLoadingViewByService();
        View view = this.loadingView;
        if (view instanceof ILoadingView) {
            if (!(view instanceof ILoadingView) || (iLoadingView = (ILoadingView) view) == null) {
                return null;
            }
            return iLoadingView.getView();
        }
        return view;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView
    public boolean hasErrorView() {
        boolean z;
        BulletContainerContext containerContext;
        if (this.errorView != null) {
            z = true;
        } else {
            z = false;
        }
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (containerContext = bulletContext.getContainerContext()) != null) {
            containerContext.LJIILL = z;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void hideErrorView() {
        IErrorView iErrorView;
        View view = this.errorView;
        String sessionId = null;
        if (view instanceof IErrorView) {
            if ((view instanceof IErrorView) && (iErrorView = (IErrorView) view) != null) {
                iErrorView.hide();
            }
        } else if (view != 0) {
            view.setVisibility(8);
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        }
        bulletLogger.printCoreLog(sessionId, "hide error page", "XView", LogLevel.I);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initErrorViewByService() {
        /*
            r6 = this;
            com.bytedance.ies.bullet.core.common.Scenes r1 = r6.getMCurrentScene()
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.PopupFragment
            if (r1 != r0) goto L3a
            java.lang.String r5 = "popup"
        La:
            com.bytedance.ies.bullet.service.base.IViewService r4 = r6.errorViewService
            r3 = 0
            if (r4 == 0) goto L37
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.ies.bullet.service.base.IErrorView r2 = r4.createErrorView(r1, r5)
            if (r2 == 0) goto L37
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r6.errorCloseMethod
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r6.errorReloadMethod
            android.view.View r1 = r2.getView(r1, r0)
            android.widget.FrameLayout$LayoutParams r0 = r4.getErrorViewLayoutParams(r5)
            if (r0 == 0) goto L33
            r6.setErrorView(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L37
        L33:
            r0 = 2
            setErrorView$default(r6, r1, r3, r0, r3)
        L37:
            r6.errorViewService = r3
            return
        L3a:
            java.lang.String r5 = "page"
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletContainerView.initErrorViewByService():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initLoadingViewByService() {
        /*
            r13 = this;
            r4 = r13
            com.bytedance.ies.bullet.core.common.Scenes r1 = r4.getMCurrentScene()
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.PopupFragment
            if (r1 != r0) goto L3d
            java.lang.String r3 = "popup"
        Lb:
            com.bytedance.ies.bullet.service.base.IViewService r2 = r4.loadingViewService
            r12 = 0
            if (r2 == 0) goto L3a
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.ies.bullet.service.base.ILoadingView r0 = r2.createLoadingView(r1, r3)
            if (r0 == 0) goto L3a
            android.view.View r5 = r0.getView()
            android.widget.FrameLayout$LayoutParams r0 = r2.getLoadingViewLayoutParams(r3)
            if (r0 == 0) goto L30
            r4.setLoadingView(r5, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L3a
        L30:
            r6 = 0
            r11 = 62
            r7 = r6
            r8 = r6
            r9 = r6
            r10 = r6
            com.bytedance.ies.bullet.core.container.IBulletContainer.DefaultImpls.setLoadingView$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L3a:
            r4.loadingViewService = r12
            return
        L3d:
            java.lang.String r3 = "page"
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletContainerView.initLoadingViewByService():void");
    }

    private final void setBackgroundColor() {
        BDXContainerModel bDXContainerModel = this.containerModel;
        Intrinsics.checkNotNull(bDXContainerModel);
        Integer value = bDXContainerModel.LIZ().getValue();
        if (value != null) {
            setBackgroundColor(value.intValue());
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        if (this.useCustomBackground) {
            setBackground(this.originBackground);
            this.useCustomBackground = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideLoadingView() {
        ILoadingView iLoadingView;
        View view = this.loadingView;
        String sessionId = null;
        if (view instanceof ILoadingView) {
            if ((view instanceof ILoadingView) && (iLoadingView = (ILoadingView) view) != null) {
                iLoadingView.hide();
            }
        } else if (view != 0) {
            view.setVisibility(8);
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        }
        bulletLogger.printCoreLog(sessionId, "hide loading", "XView", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewRelease() {
        super.onBulletViewRelease();
        KeyEvent.Callback callback = this.loadingView;
        if (callback instanceof IReleasable) {
            Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.IReleasable");
            ((IReleasable) callback).release();
        }
        KeyEvent.Callback callback2 = this.errorView;
        if (callback2 instanceof IReleasable) {
            Intrinsics.checkNotNull(callback2, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.IReleasable");
            ((IReleasable) callback2).release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showLoadingView() {
        ILoadingView iLoadingView;
        initLoadingViewByService();
        View view = this.loadingView;
        String sessionId = null;
        if (view instanceof ILoadingView) {
            if ((view instanceof ILoadingView) && (iLoadingView = (ILoadingView) view) != null) {
                iLoadingView.show();
            }
        } else if (view != 0) {
            view.setVisibility(0);
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        }
        bulletLogger.printCoreLog(sessionId, "show loading", "XView", LogLevel.I);
    }

    private final void initContainerBgColor() {
        BDXContainerModel bDXContainerModel;
        UIColorParam uIColorParamLIZ;
        Integer value;
        Drawable.ConstantState constantState;
        UIColorParam uIColorParamLIZIZ;
        BDXContainerModel bDXContainerModel2 = this.containerModel;
        Drawable drawableNewDrawable = null;
        if ((bDXContainerModel2 != null && (uIColorParamLIZIZ = bDXContainerModel2.LIZIZ()) != null && (value = uIColorParamLIZIZ.getValue()) != null) || ((bDXContainerModel = this.containerModel) != null && (uIColorParamLIZ = bDXContainerModel.LIZ()) != null && (value = uIColorParamLIZ.getValue()) != null)) {
            int iIntValue = value.intValue();
            Drawable background = getBackground();
            if (background != null && (constantState = background.getConstantState()) != null) {
                drawableNewDrawable = constantState.newDrawable();
            }
            this.originBackground = drawableNewDrawable;
            this.useCustomBackground = true;
            setBackgroundColor(iIntValue);
        }
    }

    private final void setContainerBgColor() {
        String skinName;
        BDXContainerModel bDXContainerModel = this.containerModel;
        if (bDXContainerModel != null) {
            IHostContextDepend hostContextDepend = XBaseRuntime.INSTANCE.getHostContextDepend();
            if (hostContextDepend != null && (skinName = hostContextDepend.getSkinName()) != null) {
                String lowerCase = skinName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "light")) {
                    UIColorParam uIColorParam = bDXContainerModel.LJ;
                    if (uIColorParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLightBgColor");
                        uIColorParam = null;
                    }
                    Integer value = uIColorParam.getValue();
                    if (value != null) {
                        setBackgroundColor(value.intValue());
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    setBackgroundColor();
                    return;
                }
                UIColorParam uIColorParam2 = bDXContainerModel.LJFF;
                if (uIColorParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerDarkBgColor");
                    uIColorParam2 = null;
                }
                Integer value2 = uIColorParam2.getValue();
                if (value2 != null) {
                    setBackgroundColor(value2.intValue());
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                setBackgroundColor();
                return;
            }
            setBackgroundColor();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorView() {
        AbsBulletMonitorCallback monitorCallback;
        IErrorView iErrorView;
        initErrorViewByService();
        View view = this.errorView;
        String sessionId = null;
        if (view instanceof IErrorView) {
            if ((view instanceof IErrorView) && (iErrorView = (IErrorView) view) != null) {
                iErrorView.show();
            }
        } else if (view != 0) {
            view.setVisibility(0);
        }
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
            monitorCallback.LJJIIZI();
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext2 = getBulletContext();
        if (bulletContext2 != null) {
            sessionId = bulletContext2.getSessionId();
        }
        bulletLogger.printCoreLog(sessionId, "show error page", "XView", LogLevel.I);
    }

    private final void showSecureDenyView() {
        String str;
        View viewInvoke;
        HybridSecureConfig hybridSecureConfigLIZ;
        Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> function3;
        View view = this.secureDenyView;
        if (view == null) {
            if (getMCurrentScene() == Scenes.PopupFragment) {
                str = "popup";
            } else {
                str = "page";
            }
            BulletContext bulletContext = getBulletContext();
            if (bulletContext != null && (hybridSecureConfigLIZ = BulletContextKt.LIZ(bulletContext)) != null && (function3 = hybridSecureConfigLIZ.LIZ) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                viewInvoke = function3.invoke(context, str, new ALambdaS862S0100000_31(this, 210));
            } else {
                viewInvoke = null;
            }
            this.secureDenyView = viewInvoke;
        } else {
            hideSecureView(view);
        }
        View view2 = this.secureDenyView;
        if (view2 != null) {
            view2.setVisibility(0);
            addView(view2);
        }
    }

    private final void showSecureNoticeView() {
        String str;
        View viewInvoke;
        HybridSecureConfig hybridSecureConfigLIZ;
        Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> function3;
        View view = this.secureNoticeView;
        if (view == null) {
            if (getMCurrentScene() == Scenes.PopupFragment) {
                str = "popup";
            } else {
                str = "page";
            }
            BulletContext bulletContext = getBulletContext();
            if (bulletContext != null && (hybridSecureConfigLIZ = BulletContextKt.LIZ(bulletContext)) != null && (function3 = hybridSecureConfigLIZ.LIZIZ) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                viewInvoke = function3.invoke(context, str, new ALambdaS862S0100000_31(this, 211));
            } else {
                viewInvoke = null;
            }
            this.secureNoticeView = viewInvoke;
        } else {
            hideSecureView(view);
        }
        View view2 = this.secureNoticeView;
        if (view2 != null) {
            view2.setVisibility(0);
            addView(view2);
        }
    }

    public final void setLoadingView(IViewService loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        this.loadingViewService = loadingView;
    }

    public final void hideSecureView(View view) {
        if (view != null) {
            view.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
    }

    public final void setLoadingDelay(long j) {
        if (j >= 0) {
            this.loadingDelayInMilliSeconds = j;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletContainerView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setLoadingViewInternal$anniex_release(View loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        View view = this.loadingView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        loadingView.setVisibility(0);
        addView(loadingView);
        this.loadingView = loadingView;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setStatusView(android.net.Uri r7) {
        /*
            r6 = this;
            com.bytedance.ies.bullet.core.BulletContext r4 = r6.getBulletContext()
            if (r4 == 0) goto L2a
            com.bytedance.ies.bullet.core.BulletContainerContext r0 = r4.getContainerContext()
            com.bytedance.ies.bullet.service.base.IViewService r0 = r0.LJIIL
            if (r0 == 0) goto L2a
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r2 = "BulletContainerView.setStatusView: getViewService from bullet Context"
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printLog(r2, r0, r1)
            com.bytedance.ies.bullet.core.BulletContainerContext r0 = r4.getContainerContext()
            com.bytedance.ies.bullet.service.base.IViewService r0 = r0.LJIIL
            r6.loadingViewService = r0
            com.bytedance.ies.bullet.core.BulletContainerContext r0 = r4.getContainerContext()
            com.bytedance.ies.bullet.service.base.IViewService r0 = r0.LJIIL
            r6.errorViewService = r0
            return
        L2a:
            r5 = 0
            if (r7 == 0) goto L35
            java.lang.String r0 = "url"
            java.lang.String r0 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r7, r0)     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L37
        L35:
            java.lang.String r0 = ""
        L37:
            android.net.Uri r3 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L3f
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L3f
            goto L52
        L3f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ui.com.bul29"
            java.lang.String r0 = "sestav"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L52:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 == 0) goto L59
            r3 = r5
        L59:
            android.net.Uri r3 = (android.net.Uri) r3
            if (r3 == 0) goto La4
            java.lang.String r0 = "loading_style"
            java.lang.String r0 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r3, r0)
        L63:
            java.lang.String r2 = "host"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r3 == 0) goto L71
            java.lang.String r0 = "error_page_style"
            java.lang.String r5 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r3, r0)
        L71:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            java.lang.String r4 = "default_bid"
            if (r1 == 0) goto L9f
            r3 = r4
        L7a:
            if (r0 != 0) goto L80
            java.lang.String r4 = r6.getBid()
        L80:
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r2 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r2.instance()
            java.lang.Class<com.bytedance.ies.bullet.service.base.IViewService> r0 = com.bytedance.ies.bullet.service.base.IViewService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r1.get(r3, r0)
            com.bytedance.ies.bullet.service.base.IViewService r0 = (com.bytedance.ies.bullet.service.base.IViewService) r0
            r6.loadingViewService = r0
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r2.instance()
            java.lang.Class<com.bytedance.ies.bullet.service.base.IViewService> r0 = com.bytedance.ies.bullet.service.base.IViewService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r1.get(r4, r0)
            com.bytedance.ies.bullet.service.base.IViewService r0 = (com.bytedance.ies.bullet.service.base.IViewService) r0
            r6.errorViewService = r0
            return
        L9f:
            java.lang.String r3 = r6.getBid()
            goto L7a
        La4:
            r0 = r5
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletContainerView.setStatusView(android.net.Uri):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[PHI: r4
      0x007a: PHI (r4v2 boolean) = (r4v1 boolean), (r4v4 boolean) binds: [B:8:0x0019, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showLoading(android.net.Uri r11) {
        /*
            r10 = this;
            com.bytedance.ies.bullet.core.common.Scenes r1 = r10.getMCurrentScene()
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.Container
            r6 = 1
            r5 = 0
            if (r1 == r0) goto L7d
            com.bytedance.ies.bullet.core.common.Scenes r1 = r10.getMCurrentScene()
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.Card
            if (r1 == r0) goto L7d
            r4 = 1
        L13:
            com.bytedance.ies.bullet.core.BulletContext r9 = r10.getBulletContext()
            r7 = 0
            if (r9 == 0) goto L7a
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r2 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r9.getSchemaModelUnion()
            com.bytedance.ies.bullet.service.schema.ISchemaData r1 = r0.LIZ
            java.lang.String r0 = "show_loading"
            r3 = 0
            r2.<init>(r1, r0, r3)
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L35
            boolean r4 = r0.booleanValue()
        L35:
            X.0pLr r2 = new X.0pLr
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r9.getSchemaModelUnion()
            com.bytedance.ies.bullet.service.schema.ISchemaData r1 = r0.LIZ
            java.lang.String r0 = "loading_duration"
            r2.<init>(r1, r0, r3)
            java.lang.Object r0 = r2.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L7a
            long r2 = r0.longValue()
        L4e:
            com.bytedance.ies.bullet.core.BulletContext r0 = r10.getBulletContext()
            if (r0 == 0) goto L7f
            com.bytedance.ies.bullet.core.BulletContainerContext r0 = r0.getContainerContext()
            if (r0 == 0) goto L7f
            boolean r0 = r0.LIZ
            if (r0 != r6) goto L7f
            boolean r0 = r10.isLoadFail()
            if (r0 == 0) goto L7f
            r10.showLoadingView()
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 == 0) goto L79
            android.view.View r1 = r10.getLoadingView()
            if (r1 == 0) goto L79
            X.0hvE r0 = new X.0hvE
            r0.<init>()
            t.TimonTransmit.android_view_View_postDelayed(r1, r0, r2)
        L79:
            return
        L7a:
            r2 = 0
            goto L4e
        L7d:
            r4 = 0
            goto L13
        L7f:
            r10.shouldInterceptShowLoading = r5
            r10.dispatchShowLoadingAfterDelay(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletContainerView.showLoading(android.net.Uri):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        View view = this.placeholderView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        if (getMCurrentScene() == Scenes.Container) {
            setStatusView(uri);
        }
        hideErrorView();
        showLoading(uri);
    }

    public final void setLoadingView(View loadingView, FrameLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(params, "params");
        View view = this.loadingView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadingView, params);
        loadingView.setVisibility(8);
        addView(loadingView);
        this.loadingView = loadingView;
    }

    public final void setPlaceholderView(View placeholderView, FrameLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        View view = this.placeholderView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(placeholderView, layoutParams);
        placeholderView.setVisibility(8);
        addView(placeholderView);
        this.placeholderView = placeholderView;
    }

    public static boolean com_bytedance_ies_bullet_ui_common_BulletContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BulletContainerView bulletContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bulletContainerView.com_bytedance_ies_bullet_ui_common_BulletContainerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bulletContainerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul29", "com_bytedance_ies_bullet_ui_common_BulletContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void dispatchShowLoadingAfterDelay(boolean z, final long j) {
        if (this.loadingTimer == null && z) {
            this.loadingTimer = new PthreadTimer("BulletContainerView");
            TimerTask timerTask = this.loadingTimerTask;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0hv8
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        Context context = this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        Activity activityLIZ = C1226520huh.LIZ(context);
                        if (activityLIZ != null) {
                            final BulletContainerView bulletContainerView = this;
                            final long j2 = j;
                            TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0hvC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View loadingView;
                                    BulletContainerView bulletContainerView2 = bulletContainerView;
                                    bulletContainerView2.loadingTimer = null;
                                    bulletContainerView2.loadingTimerTask = null;
                                    if (!bulletContainerView2.shouldInterceptShowLoading) {
                                        bulletContainerView2.showLoadingView();
                                        if (j2 != 0 && (loadingView = bulletContainerView.getLoadingView()) != null) {
                                            final BulletContainerView bulletContainerView3 = bulletContainerView;
                                            TimonTransmit.android_view_View_postDelayed(loadingView, new Runnable() { // from class: X.0hvD
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    bulletContainerView3.hideLoadingView();
                                                }
                                            }, j2);
                                        }
                                    }
                                }
                            });
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            this.loadingTimerTask = transmitTimerTask;
            Timer timer = this.loadingTimer;
            if (timer != null) {
                timer.schedule(transmitTimerTask, this.loadingDelayInMilliSeconds);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        setContainerBgColor();
        this.shouldInterceptShowLoading = true;
        TimerTask timerTask = this.loadingTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.loadingTimerTask = null;
        }
        Timer timer = this.loadingTimer;
        if (timer != null) {
            timer.cancel();
            this.loadingTimer = null;
        }
        hideLoadingView();
        hideErrorView();
    }

    public final void setErrorView(View errorView, FrameLayout.LayoutParams layoutParams) {
        BulletContainerContext containerContext;
        Intrinsics.checkNotNullParameter(errorView, "errorView");
        View view = this.errorView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(errorView, layoutParams);
        errorView.setVisibility(8);
        addView(errorView);
        this.errorView = errorView;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (containerContext = bulletContext.getContainerContext()) != null) {
            containerContext.LJIILL = true;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        SccConfig.SccLevel sccLevel;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        setContainerBgColor();
        boolean z = true;
        this.shouldInterceptShowLoading = true;
        TimerTask timerTask = this.loadingTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.loadingTimerTask = null;
        }
        Timer timer = this.loadingTimer;
        if (timer != null) {
            timer.cancel();
            this.loadingTimer = null;
        }
        hideLoadingView();
        IKitViewService kitView = getKitView();
        if (kitView == null || (sccLevel = kitView.getSccLevel()) == null) {
            sccLevel = SccConfig.SccLevel.SAFE;
        }
        int i = C1533490pto.LIZ[sccLevel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                BulletContext bulletContext = getBulletContext();
                if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
                    if (getMCurrentScene() == Scenes.Container || getMCurrentScene() == Scenes.Card) {
                        z = false;
                    }
                    if (Intrinsics.areEqual(new BooleanParam(iSchemaData, "show_error", Boolean.valueOf(z)).getValue(), Boolean.TRUE)) {
                        showErrorView();
                        return;
                    }
                    return;
                }
                return;
            }
            showSecureDenyView();
            return;
        }
        showSecureNoticeView();
    }

    public final void setErrorView(IViewService errorView, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(errorView, "errorView");
        this.errorViewService = errorView;
        this.errorCloseMethod = function0;
        this.errorReloadMethod = new ALambdaS556S0200000_31(this, (BulletContainerView) function02, (Function0<Unit>) 31);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.loadingDelayInMilliSeconds = 500L;
        this.errorReloadMethod = new ALambdaS862S0100000_31(this, 209);
        setMCurrentScene(Scenes.Container);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BDXContainerModel bDXContainerModel;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        BooleanParam booleanParam = null;
        if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
            this.containerModel = bDXContainerModel;
            BooleanParam booleanParam2 = bDXContainerModel.LJIILL;
            if (booleanParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLoading");
                booleanParam2 = null;
            }
            if (booleanParam2.isSet()) {
                BooleanParam booleanParam3 = bDXContainerModel.LJIILL;
                if (booleanParam3 != null) {
                    booleanParam = booleanParam3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("showLoading");
                }
                if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                    this.shouldInterceptShowLoading = false;
                    dispatchShowLoadingAfterDelay$default(this, true, 0L, 2, null);
                } else {
                    hideLoadingView();
                }
            } else if (getMCurrentScene() != Scenes.Container && getMCurrentScene() != Scenes.Card) {
                this.shouldInterceptShowLoading = false;
                dispatchShowLoadingAfterDelay$default(this, true, 0L, 2, null);
            } else {
                hideLoadingView();
            }
            initContainerBgColor();
        }
    }

    public static /* synthetic */ void dispatchShowLoadingAfterDelay$default(BulletContainerView bulletContainerView, boolean z, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 0;
            }
            bulletContainerView.dispatchShowLoadingAfterDelay(z, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchShowLoadingAfterDelay");
    }

    public static /* synthetic */ void setErrorView$default(BulletContainerView bulletContainerView, View view, FrameLayout.LayoutParams layoutParams, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            bulletContainerView.setErrorView(view, layoutParams);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setErrorView");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView
    public void loadUri(Uri uri, Bundle bundle, BulletContext bulletContext, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        contextProviderFactory.registerWeakHolder(BulletContainerView.class, this);
        super.loadUri(uri, bundle, bulletContext, contextProviderFactory, iBulletLifeCycle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setErrorView$default(BulletContainerView bulletContainerView, IViewService iViewService, Function0 function0, Function0 function02, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function0 = null;
            }
            if ((i & 4) != 0) {
                function02 = null;
            }
            bulletContainerView.setErrorView(iViewService, function0, function02);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setErrorView");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        View view = this.loadingView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i4;
        layoutParams.topMargin = i3;
        layoutParams.bottomMargin = i5;
        layoutParams.gravity = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadingView, layoutParams);
        loadingView.setVisibility(8);
        addView(loadingView);
        this.loadingView = loadingView;
    }
}
