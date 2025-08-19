package com.bytedance.xbridge.cn.gen;

import X.AbstractC1187870guM;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.ui.filter.area.SelectAreaPanelFragment;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_selectArea {
    public static IDLXBridgeMethod create() {
        return new AbstractC1187870guM() { // from class: X.0guN
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC1187860guL params = (InterfaceC1187860guL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (h.LIZ()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "XSelectAreaMethod_handle");
                    transmitHandler.post(new Runnable() { // from class: X.0guE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity fragmentActivity;
                            FragmentManager supportFragmentManager;
                            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                InterfaceC1187860guL interfaceC1187860guL = params;
                                CompletionBlock<InterfaceC1187890guO> completionBlock = callback;
                                List<String> allSelectedData = interfaceC1187860guL.getAllSelectedData();
                                if (allSelectedData != null) {
                                    ArrayList<String> arrayList = C0UYA.LIZ;
                                    arrayList.clear();
                                    arrayList.addAll(allSelectedData);
                                }
                                Map<String, Object> filterData = interfaceC1187860guL.getFilterData();
                                if (filterData != null) {
                                    HashMap<String, Object> map = C0UYA.LIZIZ;
                                    map.clear();
                                    map.putAll(filterData);
                                }
                                SelectAreaPanelFragment.Companion.getClass();
                                SelectAreaPanelFragment selectAreaPanelFragment = new SelectAreaPanelFragment();
                                selectAreaPanelFragment.show(supportFragmentManager, "SelectAreaPanelFragment");
                                selectAreaPanelFragment.setAreaSelectCallback(completionBlock);
                            }
                        }
                    });
                }
            }
        };
    }
}
