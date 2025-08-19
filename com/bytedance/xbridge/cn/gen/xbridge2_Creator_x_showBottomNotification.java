package com.bytedance.xbridge.cn.gen;

import X.AbstractC21314218Mn;
import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS120S0400000_44;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class xbridge2_Creator_x_showBottomNotification {
    public static IDLXBridgeMethod create() {
        return new AbstractC21314218Mn() { // from class: X.18Oc
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                Activity topActivity;
                InterfaceC21314318Mo params = (InterfaceC21314318Mo) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Object objProvideContext = provideContext(Context.class);
                if ((!(objProvideContext instanceof Activity) || (topActivity = (Activity) objProvideContext) == null) && (topActivity = ActivityStack.getTopActivity()) == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context not valid", null, 4, null);
                    return;
                }
                DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(topActivity, new NoticeBiz() { // from class: X.18Oe
                });
                builder.setLeftTitle(params.getContent());
                builder.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(109));
                builder.setRightTitle(params.getLinkText());
                builder.setRightTextAttrs(new ALambdaS515S0200000_42(topActivity, params, 15));
                builder.setRightIconAttrs(new ALambdaS913S0100000_29(params, 54));
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                builder.setRightAction(new ALambdaS120S0400000_44(booleanRef, (Ref.BooleanRef) callback, (CompletionBlock<InterfaceC21314418Mp>) topActivity, (Activity) params, (InterfaceC21314318Mo) 0));
                builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.18Mr
                    @Override // X.InterfaceC21314718Ms
                    public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                        C1460505gu.LIZ(duxPopupNotice, hideReason);
                    }

                    @Override // X.InterfaceC21314718Ms
                    public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        if (booleanRef.element) {
                            return;
                        }
                        CompletionBlock<InterfaceC21314418Mp> completionBlock = callback;
                        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC21314418Mp.class);
                        ((InterfaceC21314418Mp) xBaseModelCreateModel).setAction("dismiss");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                    }
                });
                builder.build().show();
            }
        };
    }
}
