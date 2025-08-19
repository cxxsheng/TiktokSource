package com.ss.android.ugc.aweme.homepage.popview.task.lynxpop;

import X.C1017170cT2;
import X.C112J;
import X.C1140930fge;
import X.C1541590q6s;
import X.C192203101e;
import X.C2243451Cke;
import X.C2243471Ckg;
import X.C2243481Ckh;
import X.C549160LYx;
import X.RunnableC1017180cT3;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.homepage.dialog.source.PopViewTriggerIdentifyKt;
import com.ss.android.ugc.aweme.homepage.popview.registry.DynamicPopViewRegistry;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class LynxDynamicPopViewTask extends AbsLynxDynamicPopViewTask {
    public final C2243471Ckg i;
    public final DynamicPopViewRegistry j;
    public final IDynamicPopViewHandler k;
    public RunnableC1017180cT3 l;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null || C1140930fge.LIZIZ(fragmentActivityLIZJ)) {
            return false;
        }
        IDynamicPopViewHandler iDynamicPopViewHandler = this.k;
        if (iDynamicPopViewHandler != null) {
            return iDynamicPopViewHandler.LLILIL(new C2243481Ckh(context, this.i, null));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0cT3, java.lang.Runnable] */
    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(final C112J context) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        C192203101e c192203101eLIZIZ = this.i.LIZIZ();
        final String strLIZ = null;
        if (c192203101eLIZIZ != null) {
            strLIZ = c192203101eLIZIZ.LIZ();
        }
        final String str = this.j.LIZLLL;
        final Activity activityLIZJ = context.LIZJ();
        if (activityLIZJ == null) {
            activityLIZJ = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (strLIZ != null && strLIZ.length() != 0 && str.length() != 0 && activityLIZJ != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxDynamicPopViewTask.runAsyncTask.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView = new BulletContainerView(activityLIZJ, null, 0);
                    C1541590q6s c1541590q6s = new C1541590q6s(activityLIZJ);
                    Object context2 = bulletContainerView.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    c1541590q6s.LJFF((LifecycleOwner) context2);
                    bulletContainerView.setActivityWrapper(c1541590q6s);
                    Uri.Builder builderBuildUpon = BulletUriBuilder.oldToNew(strLIZ).buildUpon();
                    for (Map.Entry<String, String> entry : this.LJFF().entrySet()) {
                        builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                    Uri uriBuild = builderBuildUpon.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    LynxDynamicPopViewTask lynxDynamicPopViewTask = this;
                    lynxDynamicPopViewTask.getClass();
                    LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
                    lynxInitDataWrapper.put("params", lynxDynamicPopViewTask.LJFF());
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapper);
                    final LynxDynamicPopViewTask lynxDynamicPopViewTask2 = this;
                    final String str2 = str;
                    final C112J c112j = context;
                    bulletContainerView.loadUri(uriBuild, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxDynamicPopViewTask.runAsyncTask.1.4
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            C549160LYx.LIZ(lynxDynamicPopViewTask2, false);
                            C1017170cT2.LIZ(str2);
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onLoadUriSuccess(uri, iKitViewService);
                            String id = str2;
                            ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(lynxDynamicPopViewTask2, 401);
                            Intrinsics.checkNotNullParameter(id, "id");
                            C1017170cT2.LIZ.put(id, aLambdaS907S0100000_23);
                            Lifecycle lifecycle = c112j.LIZIZ.getLifecycle();
                            final LynxDynamicPopViewTask lynxDynamicPopViewTask3 = lynxDynamicPopViewTask2;
                            final String str3 = str2;
                            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0cT1
                                @Override // androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    if (event == Lifecycle.Event.ON_DESTROY) {
                                        onDestroy();
                                    }
                                }

                                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                public final void onDestroy() {
                                    if (lynxDynamicPopViewTask3.isAsyncTaskRunning().get()) {
                                        C549160LYx.LIZ(lynxDynamicPopViewTask3, false);
                                        C1017170cT2.LIZ(str3);
                                    }
                                }
                            });
                        }
                    });
                }
            });
            if (this.i.LIZIZ() != null && (lValueOf = Long.valueOf(r0.LIZIZ())) != null && lValueOf.longValue() > 0) {
                ?? r4 = new Runnable() { // from class: X.0cT3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.isAsyncTaskRunning().get()) {
                            C549160LYx.LIZ(this.a, false);
                            C1017170cT2.LIZ(str);
                        }
                    }
                };
                ((Handler) this.d.getValue()).postDelayed(r4, TimeUnit.SECONDS.toMillis(lValueOf.longValue()));
                this.l = r4;
                return;
            }
            return;
        }
        C549160LYx.LIZ(this, false);
    }

    @Override // com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.AbsLynxDynamicPopViewTask, X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        RunnableC1017180cT3 runnableC1017180cT3;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if ((toState == PopViewState.ON_IGNORED || toState == PopViewState.ON_DISMISSED || toState == PopViewState.ON_FAILED) && (runnableC1017180cT3 = this.l) != null) {
            QmiHandler.removeCallbacks2((Handler) this.d.getValue(), runnableC1017180cT3);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LynxDynamicPopViewTask(C2243471Ckg config, DynamicPopViewRegistry registry, IDynamicPopViewHandler iDynamicPopViewHandler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registry, "registry");
        String str = registry.LIZLLL;
        String str2 = registry.LIZ;
        String strLIZ = PopViewTriggerIdentifyKt.LIZ(registry.LIZIZ);
        super(config, new C2243451Cke(str, str2, strLIZ == null ? registry.LIZIZ.getTag() : strLIZ, registry.LIZJ), iDynamicPopViewHandler);
        this.i = config;
        this.j = registry;
        this.k = iDynamicPopViewHandler;
    }
}
