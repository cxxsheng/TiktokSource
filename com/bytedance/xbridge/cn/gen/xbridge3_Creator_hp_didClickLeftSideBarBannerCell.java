package com.bytedance.xbridge.cn.gen;

import X.AbstractC516300K6n;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_hp_didClickLeftSideBarBannerCell {
    public static IDLXBridgeMethod create() {
        return new AbstractC516300K6n() { // from class: X.0K6r
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC516320K6p params = (InterfaceC516320K6p) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
                    HomeSideBarDataViewModel homeSideBarDataViewModel = (HomeSideBarDataViewModel) ViewModelProviders.of(fragmentActivity).get(HomeSideBarDataViewModel.class);
                    String businessId = params.getBusinessID();
                    homeSideBarDataViewModel.getClass();
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                    homeSideBarDataViewModel.e.postValue(businessId);
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC516310K6o.class));
                    ((InterfaceC516310K6o) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 1, null, null, 6, null);
            }
        };
    }
}
