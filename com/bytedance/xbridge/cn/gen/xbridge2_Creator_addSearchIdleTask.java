package com.bytedance.xbridge.cn.gen;

import X.AbstractC1494790otO;
import X.AbstractRunnableC1494860otV;
import X.C1494830otS;
import X.C524630Kb4;
import X.C892520Yt5;
import X.InterfaceC1494820otR;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XAddSearchIdleTaskMethod$handle$task$1;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.performance.idle.SearchIdleTaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public class xbridge2_Creator_addSearchIdleTask {
    public static IDLXBridgeMethod create() {
        return new AbstractC1494790otO() { // from class: X.0otS
            /* JADX WARN: Type inference failed for: r4v1, types: [com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XAddSearchIdleTaskMethod$handle$task$1] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final Integer numValueOf;
                DynamicCardContext dynamicCardContext;
                InterfaceC889010YnQ interfaceC889010YnQ;
                final View viewLIZLLL;
                IKitViewService kitView;
                final InterfaceC1494820otR params = (InterfaceC1494820otR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    C892520Yt5 c892520Yt5 = (C892520Yt5) C524630Kb4.LIZ(getContextProviderFactory(), C892520Yt5.class);
                    if (c892520Yt5 != null) {
                        numValueOf = Integer.valueOf(c892520Yt5.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(numValueOf);
                    sb.append('_');
                    sb.append(params.getUniqueKey());
                    final String strRelease = StringBuilderCache.release(sb);
                    final int iIntValue = params.getPriority().intValue();
                    BulletContainerView bulletContainerView = (BulletContainerView) C524630Kb4.LIZ(getContextProviderFactory(), BulletContainerView.class);
                    if ((bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null && (viewLIZLLL = kitView.realView()) != null) || ((dynamicCardContext = (DynamicCardContext) C524630Kb4.LIZ(getContextProviderFactory(), DynamicCardContext.class)) != null && (interfaceC889010YnQ = dynamicCardContext.o) != null && (viewLIZLLL = interfaceC889010YnQ.LIZLLL()) != null)) {
                        final ?? r4 = new AbstractC1494850otU(strRelease, iIntValue, viewLIZLLL, this, numValueOf, params) { // from class: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XAddSearchIdleTaskMethod$handle$task$1
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ String c;
                            public final /* synthetic */ View d;
                            public final /* synthetic */ C1494830otS e;
                            public final /* synthetic */ Integer f;
                            public final /* synthetic */ InterfaceC1494820otR g;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Integer numValueOf2;
                                ALambdaS254S0300000_31 aLambdaS254S0300000_31 = new ALambdaS254S0300000_31(this.e, this.d, this.g, 28);
                                if (this.d.isAttachedToWindow()) {
                                    C892520Yt5 c892520Yt52 = (C892520Yt5) C524630Kb4.LIZ(getContextProviderFactory(), C892520Yt5.class);
                                    if (c892520Yt52 != null) {
                                        numValueOf2 = Integer.valueOf(c892520Yt52.LIZIZ);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    if (Intrinsics.areEqual(this.f, numValueOf2)) {
                                        aLambdaS254S0300000_31.invoke("run");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(this.c);
                                        sb2.append(": send event");
                                        StringBuilderCache.release(sb2);
                                        return;
                                    }
                                    aLambdaS254S0300000_31.invoke("cancel");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("run:");
                                    sb3.append(this.c);
                                    sb3.append(" sessionId is not same, ");
                                    sb3.append(this.f);
                                    sb3.append(" -> ");
                                    sb3.append(numValueOf2);
                                    StringBuilderCache.release(sb3);
                                    return;
                                }
                                aLambdaS254S0300000_31.invoke("cancel");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("run: ");
                                sb4.append(this.c);
                                sb4.append(" detached");
                                StringBuilderCache.release(sb4);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbstractRunnableC1494860otV(strRelease, iIntValue) { // from class: X.0otU
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(strRelease, "LynxPreload", iIntValue);
                                        Intrinsics.checkNotNullParameter(strRelease, "taskName");
                                    }
                                };
                                this.c = strRelease;
                                this.d = viewLIZLLL;
                                this.e = this;
                                this.f = numValueOf;
                                this.g = params;
                            }
                        };
                        final ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31((XAddSearchIdleTaskMethod$handle$task$1) r4, 374);
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        if (viewLIZLLL.isAttachedToWindow()) {
                            aLambdaS862S0100000_31.invoke();
                        } else {
                            booleanRef.element = true;
                        }
                        viewLIZLLL.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0otZ
                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewAttachedToWindow(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                if (booleanRef.element) {
                                    aLambdaS862S0100000_31.invoke();
                                }
                            }

                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewDetachedFromWindow(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                TransmitHandler transmitHandler = SearchIdleTaskManager.LIZ;
                                XAddSearchIdleTaskMethod$handle$task$1 task = r4;
                                Intrinsics.checkNotNullParameter(task, "task");
                                SearchIdleTaskManager.LIZJ.remove(task);
                                viewLIZLLL.removeOnAttachStateChangeListener(this);
                            }
                        });
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1494800otP.class), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "view is null", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xa", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XRegisterSearchIdleTaskMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    e.getMessage();
                }
            }
        };
    }
}
