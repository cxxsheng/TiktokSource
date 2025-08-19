package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.LandscapeNavigator;
import defpackage.n;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class xbridge3_Creator_enterHunterVideoFullscreen {
    public static IDLXBridgeMethod create() {
        return new n() { // from class: X.0twN
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                View engineView;
                boolean zBooleanValue;
                LynxView lynxView;
                InterfaceC1688850twO params = (InterfaceC1688850twO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
                String cacheKey = params.getCacheKey();
                int iIntValue = params.getAwemeIndex().intValue();
                hunterDataManager.getClass();
                Aweme awemeLIZJ = HunterDataManager.LIZJ(iIntValue, cacheKey);
                if (awemeLIZJ != null && Intrinsics.areEqual(params.getCanScroll(), Boolean.FALSE)) {
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        View engineView2 = bridgeContext.getEngineView();
                        if (!(engineView2 instanceof LynxView) || (lynxView = (LynxView) engineView2) == null || (engineView = lynxView.findViewByIdSelector(params.getComponentId())) == null) {
                            engineView = bridgeContext.getEngineView();
                        }
                        LandscapeNavigator landscapeNavigator = new LandscapeNavigator(fragmentActivity, params.getEventType());
                        landscapeNavigator.LIZLLL = new ALambdaS970S0100000_33(params, 4);
                        landscapeNavigator.LJ = new ALambdaS970S0100000_33(params, 5);
                        landscapeNavigator.LJFF = new ALambdaS506S0200000_33(awemeLIZJ, params, 3);
                        Boolean pausePlay = params.getPausePlay();
                        if (pausePlay != null) {
                            zBooleanValue = pausePlay.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        LandscapeNavigator.LIZIZ(landscapeNavigator, awemeLIZJ, zBooleanValue, engineView, null, false, 24);
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1688860twP.class);
                        ((InterfaceC1688860twP) xBaseModelCreateXModel).setStartEnter(Boolean.TRUE);
                        callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "success");
                    }
                }
            }
        };
    }
}
