package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.d2;
import defpackage.e2;
import defpackage.h1;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_doAiSearchAction {
    public static IDLXBridgeMethod create() {
        return new h1() { // from class: X.0hJZ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                Set<? extends ActionStrategy> set;
                d2 d2Var;
                Object next;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(params.toJSON(), "agent"));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("获取的agentJsonStr:");
                    sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C1200500hEj.LIZIZ("SearchDoAiSearchActionMethodIDL", StringBuilderCache.release(sb));
                    C1203050hIq c1203050hIqLIZ = C1201920hH1.LIZ(fragmentActivity);
                    if (c1203050hIqLIZ != null) {
                        set = c1203050hIqLIZ.a;
                    } else {
                        set = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("注册策略完成 ");
                    sb2.append(set);
                    C1200500hEj.LIZIZ("SearchDoAiSearchActionMethodIDL", StringBuilderCache.release(sb2));
                    try {
                        d2Var = (d2) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, d2.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.br.id.SearchDoAiSearchActionMethodIDL", "h", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C1181120gjT.LIZJ("SearchAiLog", message, e);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("json转换失败:");
                        sb3.append(e);
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb3), null, 4, null);
                        d2Var = null;
                    }
                    C1200500hEj.LIZIZ("SearchDoAiSearchActionMethodIDL", "gson转出来的agent对象：" + d2Var);
                    if (d2Var != null && set != null) {
                        Iterator<T> it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                ActionStrategy actionStrategy = (ActionStrategy) next;
                                e2 e2VarLIZ = d2Var.LIZ();
                                if (e2VarLIZ != null) {
                                    int actionType = actionStrategy.getActionType().getActionType();
                                    Integer numLIZ = e2VarLIZ.LIZ();
                                    if (numLIZ != null && actionType == numLIZ.intValue()) {
                                        break;
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ActionStrategy actionStrategy2 = (ActionStrategy) next;
                        if (actionStrategy2 != null) {
                            actionStrategy2.LIZ(d2Var);
                        }
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1204220hKj.class)), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
