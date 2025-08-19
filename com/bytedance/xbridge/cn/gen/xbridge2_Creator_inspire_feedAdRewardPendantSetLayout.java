package com.bytedance.xbridge.cn.gen;

import X.AbstractC1223550hpu;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public class xbridge2_Creator_inspire_feedAdRewardPendantSetLayout {
    public static IDLXBridgeMethod create() {
        return new AbstractC1223550hpu() { // from class: X.0hpx
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                View view;
                Integer numValueOf;
                Integer numValueOf2;
                int i;
                InterfaceC1223590hpy params = (InterfaceC1223590hpy) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (view = (View) contextProviderFactory.provideInstance(FeedAdRewardLynxPendant.class)) != null) {
                    Boolean visible = params.getVisible();
                    Number width = params.getWidth();
                    if (width != null) {
                        numValueOf = Integer.valueOf(width.intValue());
                    } else {
                        numValueOf = null;
                    }
                    Number height = params.getHeight();
                    if (height != null) {
                        numValueOf2 = Integer.valueOf(height.intValue());
                    } else {
                        numValueOf2 = null;
                    }
                    if (visible != null) {
                        if (visible.booleanValue()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        view.setVisibility(i);
                    }
                    if (numValueOf != null) {
                        view.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numValueOf.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    if (numValueOf2 != null) {
                        view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numValueOf2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1223560hpv.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "pendantView is not registered", null, 4, null);
            }
        };
    }
}
