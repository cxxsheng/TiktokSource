package com.ss.android.ugc.aweme.homepage.popview.task.lynxpop;

import X.AbstractC1022380cbR;
import X.C112J;
import X.C192203101e;
import X.C2243451Cke;
import X.C2243471Ckg;
import X.C2243641Ckx;
import X.C2243651Cky;
import X.C618880O9b;
import X.C856600XcF;
import X.RunnableC2243631Ckw;
import android.app.Dialog;
import android.net.Uri;
import android.os.Handler;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.AbsLynxDynamicPopViewTask;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxPopViewClickType;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxPopViewCloseType;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsLynxDynamicPopViewTask extends AbstractC1022380cbR {
    public final C2243471Ckg a;
    public final C2243451Cke b;
    public final IDynamicPopViewHandler c;
    public final Lazy d;
    public RunnableC2243631Ckw e;
    public String f;
    public final C2243651Cky g;
    public final C2243641Ckx h;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public final Map<String, String> LJFF() {
        C2243451Cke c2243451Cke = this.b;
        return MapsKt__MapsKt.mapOf(TuplesKt.to("pop_id", c2243451Cke.LIZ), TuplesKt.to("pop_trigger", c2243451Cke.LIZJ), TuplesKt.to("pop_priority", String.valueOf(c2243451Cke.LIZLLL)));
    }

    @Override // X.AbstractC856610XcG
    public void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        RunnableC2243631Ckw runnableC2243631Ckw;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if ((toState == PopViewState.ON_IGNORED || toState == PopViewState.ON_DISMISSED || toState == PopViewState.ON_FAILED) && (runnableC2243631Ckw = this.e) != null) {
            QmiHandler.removeCallbacks2((Handler) this.d.getValue(), runnableC2243631Ckw);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.1Ckw, java.lang.Runnable] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(final C112J context, final C856600XcF wrapper) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C192203101e c192203101eLIZIZ = this.a.LIZIZ();
        if (c192203101eLIZIZ != null) {
            strLIZJ = c192203101eLIZIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0 && fragmentActivityLIZJ != null) {
            Uri.Builder builderBuildUpon = Uri.parse(strLIZJ).buildUpon();
            for (Map.Entry<String, String> entry : LJFF().entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNull(uriBuild);
            if (!Intrinsics.areEqual(uriBuild.getHost(), "lynxview") && !Intrinsics.areEqual(uriBuild.getHost(), "lynxview_popup")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b.LIZ);
                sb.append(" url host error\nuri: ");
                sb.append(uriBuild);
                sb.append("\nuri host: ");
                sb.append(uriBuild.getHost());
                C618880O9b.LIZ(StringBuilderCache.release(sb), false);
                wrapper.LIZJ();
                return;
            }
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            lynxInitDataWrapper.put("params", LJFF());
            routerOpenConfig.setLynxInitData(lynxInitDataWrapper);
            if (Intrinsics.areEqual(uriBuild.getHost(), "lynxview_popup")) {
                routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.1Ckv
                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadSuccess(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                    }

                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onClose(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        wrapper.LIZIZ();
                        AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask = this;
                        IDynamicPopViewHandler iDynamicPopViewHandler = absLynxDynamicPopViewTask.c;
                        if (iDynamicPopViewHandler != null) {
                            iDynamicPopViewHandler.LLILL(new C2243481Ckh(context, absLynxDynamicPopViewTask.a, null));
                        }
                        AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask2 = this;
                        EventCenter.unregisterJsEventSubscriber("messageReachCommonLynxDialogClick", absLynxDynamicPopViewTask2.h);
                        EventCenter.unregisterJsEventSubscriber("messageReachCommonLynxDialogClose", absLynxDynamicPopViewTask2.g);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onOpen(IBulletUIComponent component) {
                        DialogFragment dialogFragment;
                        Dialog dialog;
                        IRouterAbilityProvider iRouterAbilityProvider;
                        Intrinsics.checkNotNullParameter(component, "component");
                        AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask = this;
                        IDynamicPopViewHandler iDynamicPopViewHandler = absLynxDynamicPopViewTask.c;
                        String containerId = null;
                        if (iDynamicPopViewHandler != null) {
                            iDynamicPopViewHandler.LLILLL(new C2243481Ckh(context, absLynxDynamicPopViewTask.a, null));
                        }
                        AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask2 = this;
                        if ((component instanceof IRouterAbilityProvider) && (iRouterAbilityProvider = (IRouterAbilityProvider) component) != null) {
                            containerId = iRouterAbilityProvider.getContainerId();
                        }
                        absLynxDynamicPopViewTask2.f = String.valueOf(containerId);
                        AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask3 = this;
                        EventCenter.registerJsEventSubscriber("messageReachCommonLynxDialogClose", absLynxDynamicPopViewTask3.g);
                        EventCenter.registerJsEventSubscriber("messageReachCommonLynxDialogClick", absLynxDynamicPopViewTask3.h);
                        AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask4 = this;
                        absLynxDynamicPopViewTask4.getClass();
                        if ((component instanceof DialogFragment) && (dialogFragment = (DialogFragment) component) != null && (dialog = dialogFragment.getDialog()) != null) {
                            C2252541CzJ.LIZIZ.LIZLLL(dialog, absLynxDynamicPopViewTask4.b.LIZ);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.b.LIZ);
                        sb2.append(" lynx load failed");
                        C618880O9b.LIZ(StringBuilderCache.release(sb2), false);
                        wrapper.LIZJ();
                    }
                });
            }
            if (!BulletSdk.INSTANCE.open(fragmentActivityLIZJ, uriBuild, routerOpenConfig, "default_bid")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.b.LIZ);
                sb2.append(" bullet open failed ");
                sb2.append(uriBuild);
                C618880O9b.LIZ(StringBuilderCache.release(sb2), false);
                wrapper.LIZJ();
            } else if (Intrinsics.areEqual(uriBuild.getHost(), "lynxview")) {
                wrapper.LIZIZ();
            }
            Integer numLIZLLL = this.a.LIZLLL();
            if (numLIZLLL != null && numLIZLLL.intValue() > 0) {
                ?? r4 = new Runnable() { // from class: X.1Ckw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (wrapper.LIZ == PopViewState.ON_SHOWED) {
                            IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                            if (iPizzaPopViewExtendServiceLJI != null) {
                                iPizzaPopViewExtendServiceLJI.LIZ(this.b.LIZ, PopViewCloseType.CLOSE_BY_AUTO_DISMISS);
                            }
                            BulletSdk.INSTANCE.close(this.f, "default_bid");
                            wrapper.LIZIZ();
                        }
                    }
                };
                ((Handler) this.d.getValue()).postDelayed(r4, TimeUnit.SECONDS.toMillis(numLIZLLL.intValue()));
                this.e = r4;
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.b.LIZ);
        sb3.append(" lynx schema or activity is null");
        C618880O9b.LIZ(StringBuilderCache.release(sb3), false);
        wrapper.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Cky] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Ckx] */
    public AbsLynxDynamicPopViewTask(C2243471Ckg config, C2243451Cke registryMsg, IDynamicPopViewHandler iDynamicPopViewHandler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registryMsg, "registryMsg");
        this.a = config;
        this.b = registryMsg;
        this.c = iDynamicPopViewHandler;
        this.d = LazyKt__LazyJVMKt.lazy((AbsLynxDynamicPopViewTask$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.AbsLynxDynamicPopViewTask$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AbsLynxDynamicPopViewTask$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.f = "";
        this.g = new JsEventSubscriber() { // from class: X.1Cky
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XDynamic xDynamic;
                String strAsString;
                XReadableMap params;
                XDynamic xDynamic2;
                String strAsString2;
                int i;
                PopViewCloseType popViewCloseType;
                IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (xDynamic = params2.get("alert_id")) != null && (strAsString = xDynamic.asString()) != null && (params = jsEvent.getParams()) != null && (xDynamic2 = params.get(MiPushCommandMessage.KEY_REASON)) != null && (strAsString2 = xDynamic2.asString()) != null) {
                    for (LynxPopViewCloseType lynxPopViewCloseType : LynxPopViewCloseType.values()) {
                        if (Intrinsics.areEqual(lynxPopViewCloseType.getValue(), strAsString2)) {
                            if (lynxPopViewCloseType != null && (i = C2243661Ckz.LIZIZ[lynxPopViewCloseType.ordinal()]) != -1) {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            popViewCloseType = PopViewCloseType.CLOSE_AFTER_CLICK_BTN;
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        popViewCloseType = PopViewCloseType.CLICK_OUTSIDE_CLOSE;
                                    }
                                } else {
                                    popViewCloseType = PopViewCloseType.CLOSE_BY_X_BTN;
                                }
                                if (popViewCloseType != null && (iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI()) != null) {
                                    iPizzaPopViewExtendServiceLJI.LIZ(strAsString, popViewCloseType);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        };
        this.h = new JsEventSubscriber() { // from class: X.1Ckx
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XDynamic xDynamic;
                String strAsString;
                XReadableMap params;
                XDynamic xDynamic2;
                String strAsString2;
                int i;
                PopViewClickType popViewClickType;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (xDynamic = params2.get("alert_id")) != null && (strAsString = xDynamic.asString()) != null && (params = jsEvent.getParams()) != null && (xDynamic2 = params.get("action_type")) != null && (strAsString2 = xDynamic2.asString()) != null) {
                    for (LynxPopViewClickType lynxPopViewClickType : LynxPopViewClickType.values()) {
                        if (Intrinsics.areEqual(lynxPopViewClickType.getValue(), strAsString2)) {
                            if (lynxPopViewClickType != null && (i = C2243661Ckz.LIZ[lynxPopViewClickType.ordinal()]) != -1) {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i == 5) {
                                                    popViewClickType = PopViewClickType.HOLD;
                                                } else {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            } else {
                                                popViewClickType = PopViewClickType.ACCEPT;
                                            }
                                        } else {
                                            popViewClickType = PopViewClickType.CLOSE;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    popViewClickType = PopViewClickType.OTHER;
                                }
                                if (popViewClickType != null) {
                                    AbsLynxDynamicPopViewTask absLynxDynamicPopViewTask = this.a;
                                    IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                                    String id = absLynxDynamicPopViewTask.b.LIZ;
                                    Intrinsics.checkNotNullParameter(id, "id");
                                    if (popViewClickType == PopViewClickType.ACCEPT) {
                                        if (iPizzaPopViewExtendServiceLJI != null) {
                                            iPizzaPopViewExtendServiceLJI.LIZJ(id);
                                        } else {
                                            return;
                                        }
                                    } else if (iPizzaPopViewExtendServiceLJI == null) {
                                        return;
                                    }
                                    iPizzaPopViewExtendServiceLJI.LIZIZ(strAsString, popViewClickType);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        };
    }
}
