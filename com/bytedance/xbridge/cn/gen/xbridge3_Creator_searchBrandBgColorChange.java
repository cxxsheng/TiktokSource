package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.e1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_searchBrandBgColorChange {
    public static IDLXBridgeMethod create() {
        return new e1() { // from class: X.0gg3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String color;
                FragmentActivity fragmentActivity;
                BackgroundColorConfig backgroundColorConfigDark;
                InterfaceC1179010gg4 params = (InterfaceC1179010gg4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getSearchBgConfig() != null) {
                    SearchBackgroundConfig searchBackgroundConfig = (SearchBackgroundConfig) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600602Ft.LIZIZ(params.getSearchBgConfig())), SearchBackgroundConfig.class);
                    SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = searchBackgroundConfig.getSearchHeaderBackgroundConfig();
                    if (searchHeaderBackgroundConfig == null || (backgroundColorConfigDark = searchHeaderBackgroundConfig.getBackgroundColorConfigDark()) == null || (color = backgroundColorConfigDark.getColor()) == null) {
                        color = "";
                    }
                    Log.e("gxj", color);
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        if (SearchAmbientRefactorAB.LIZ()) {
                            AmbientBackgroundHelper ambientBackgroundHelper = C0ZIJ.LIZIZ(fragmentActivity).f;
                            if (ambientBackgroundHelper != null) {
                                Intrinsics.checkNotNull(searchBackgroundConfig);
                                ambientBackgroundHelper.yl1(searchBackgroundConfig);
                                return;
                            }
                            return;
                        }
                        ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
                        if (scrollHeadBgHelper == null) {
                            return;
                        }
                        Intrinsics.checkNotNull(searchBackgroundConfig);
                        scrollHeadBgHelper.Al1(searchBackgroundConfig);
                    }
                }
            }
        };
    }
}
