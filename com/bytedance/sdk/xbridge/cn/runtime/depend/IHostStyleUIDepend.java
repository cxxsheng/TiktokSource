package com.bytedance.sdk.xbridge.cn.runtime.depend;

import X.C1501500p4D;
import android.app.Activity;
import com.bytedance.sdk.xbridge.base.runtime.model.XShowLoadingParams;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IHostStyleUIDepend {
    public static final C1501500p4D Companion = new Object() { // from class: X.0p4D
    };

    public static final class DefaultImpls {
        public static void setPageNaviStyle(IHostStyleUIDepend iHostStyleUIDepend, IBDXBridgeContext iBDXBridgeContext, Activity activity, PageTitleBar pageTitleBar) {
        }

        public static Boolean showActionSheet(IHostStyleUIDepend iHostStyleUIDepend, ActionSheetBuilder actionSheetBuilder, ShowActionSheetListener showActionSheetListener) {
            Intrinsics.checkNotNullParameter(actionSheetBuilder, "actionSheetBuilder");
            Intrinsics.checkNotNullParameter(showActionSheetListener, "showActionSheetListener");
            return null;
        }

        public static Boolean showDialog(IHostStyleUIDepend iHostStyleUIDepend, DialogBuilder dialogBuilder) {
            Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
            return null;
        }

        public static Boolean showLoading(IHostStyleUIDepend iHostStyleUIDepend, XShowLoadingParams showLoadingParams, IBDXBridgeContext iBDXBridgeContext) {
            Intrinsics.checkNotNullParameter(showLoadingParams, "showLoadingParams");
            return null;
        }
    }

    Boolean hideLoading(IBDXBridgeContext iBDXBridgeContext);

    void setPageNaviStyle(IBDXBridgeContext iBDXBridgeContext, Activity activity, PageTitleBar pageTitleBar);

    Boolean showActionSheet(ActionSheetBuilder actionSheetBuilder, ShowActionSheetListener showActionSheetListener);

    Boolean showDialog(DialogBuilder dialogBuilder);

    Boolean showLoading(XShowLoadingParams xShowLoadingParams, IBDXBridgeContext iBDXBridgeContext);

    Boolean showLoading(IBDXBridgeContext iBDXBridgeContext);

    Boolean showToast(ToastBuilder toastBuilder);
}
