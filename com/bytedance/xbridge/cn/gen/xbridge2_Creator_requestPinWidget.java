package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120620f9t;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.common.base.Enums;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_requestPinWidget {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120620f9t() { // from class: X.0f9l
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                AppWidgetKey appWidgetKey;
                InterfaceC1120550f9m params = (InterfaceC1120550f9m) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Optional ifPresent = Enums.getIfPresent(AppWidgetKey.class, params.getKey());
                if (ifPresent != null) {
                    if (ifPresent.orNull() == AppWidgetKey.LIVE_WIDGET) {
                        appWidgetKey = AppWidgetKey.LIVE_SMALL_APP_WIDGET;
                    } else {
                        appWidgetKey = (AppWidgetKey) ifPresent.orNull();
                        if (appWidgetKey == null) {
                            return;
                        }
                    }
                    Number operation = params.getOperation();
                    if (Intrinsics.areEqual((Object) operation, (Object) 1)) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("enter_from", 1);
                        bundle.putBoolean("is_from_jsb", true);
                        Activity topActivity = ActivityStack.getTopActivity();
                        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                        C464620I3t.LIZ(topActivity, bundle, appWidgetKey);
                        return;
                    }
                    if (!Intrinsics.areEqual((Object) operation, (Object) 2)) {
                        return;
                    }
                    C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, appWidgetKey);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "widget not exist", null, 4, null);
            }
        };
    }
}
