package com.bytedance.xbridge.cn.gen;

import X.AbstractC1830940xdZ;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.PublicGroupChoosePickerLauncher;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge3_Creator_im_GroupOpenJsb {
    public static IDLXBridgeMethod create() {
        return new AbstractC1830940xdZ() { // from class: X.0xdc
            /* JADX WARN: Type inference failed for: r4v0, types: [X.0xdd] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1830960xdb params = (InterfaceC1830960xdb) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMModuleTag iMModuleTag = IMModuleTag.OPEN_GROUP_JSB;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("target:");
                sb.append(params.getTarget());
                sb.append(" bizLine:");
                sb.append(params.getBizLine());
                sb.append(" bizScene:");
                sb.append(params.getBizScene());
                sb.append(" enterFrom:");
                sb.append(params.getEnterFrom());
                sb.append(" enterMethod:");
                sb.append(params.getEnterMethod());
                sb.append(" mobExt:");
                sb.append(params.getMobExt());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                String target = params.getTarget();
                Intrinsics.checkNotNullParameter(target, "target");
                if (Intrinsics.areEqual(target, "choose_self_public_group")) {
                    ?? r4 = new AbstractC1830990xde() { // from class: X.0xdd
                    };
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        new PublicGroupChoosePickerLauncher(new ALambdaS509S0200000_36(callback, (CompletionBlock<Object>) r4, (C1830980xdd) 33)).LJIIIIZZ(topActivity);
                        return;
                    } else {
                        new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.open.jsb.ChooseSelfPublicGroupHandler$handle$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "get top activity is null ", null, 4, null);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                }
                new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.open.jsb.ImGroupOpenJsbMethod$handle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "not find handler", null, 4, null);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }
}
