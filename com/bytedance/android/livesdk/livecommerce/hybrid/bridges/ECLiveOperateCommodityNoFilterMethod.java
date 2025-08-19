package com.bytedance.android.livesdk.livecommerce.hybrid.bridges;

import X.C1E8C;
import X.InterfaceC2346611Gme;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ECLiveOperateCommodityNoFilterMethod extends ECBaseBridgeMethod {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(41));

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "operateCommodityNoFilter";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        RealRoomController realRoomController;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (params.optBoolean("is_write")) {
            final boolean zOptBoolean = params.optBoolean("switch_enable");
            if (EComABUtils.enableFixCommodityNoFilter().booleanValue()) {
                final C1E8C c1e8c = (C1E8C) this.a.getValue();
                final ALambdaS925S0100000_41 aLambdaS925S0100000_41 = new ALambdaS925S0100000_41(iReturn, 9);
                c1e8c.getClass();
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null) {
                    iAdapterService.notifyCommodityNoFilterStatus(true, zOptBoolean, new IECCommodityNoFilterUploadCallBack() { // from class: X.1E8A
                        @Override // com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack
                        public final void onFail() {
                            final Function1<Boolean, Unit> function1 = aLambdaS925S0100000_41;
                            C0OP7.LJIILJJIL(new Runnable() { // from class: X.01UC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Function1<Boolean, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(Boolean.FALSE);
                                    }
                                }
                            });
                        }

                        @Override // com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack
                        public final void onSuccess() {
                            final C1E8C c1e8c2 = c1e8c;
                            final boolean z = zOptBoolean;
                            final Function1<Boolean, Unit> function1 = aLambdaS925S0100000_41;
                            C0OP7.LJIILJJIL(new Runnable() { // from class: X.1E8B
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Bundle extra;
                                    Bundle extra2;
                                    C1E8C c1e8c3 = c1e8c2;
                                    boolean z2 = z;
                                    c1e8c3.getClass();
                                    ECRoomState eCRoomStateLJJJJZ = ControllerCenter.LIZLLL(null, null).LJJJJZ();
                                    if (eCRoomStateLJJJJZ != null) {
                                        extra = eCRoomStateLJJJJZ.getExtra();
                                    } else {
                                        extra = null;
                                    }
                                    if (extra != null) {
                                        extra.putBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER", z2);
                                    }
                                    getClass();
                                    ECRoomState eCRoomStateLJJJJZ2 = ControllerCenter.LIZLLL(null, null).LJJJJZ();
                                    if (eCRoomStateLJJJJZ2 != null && (extra2 = eCRoomStateLJJJJZ2.getExtra()) != null) {
                                        extra2.putBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER_DEFAULT_OPEN", false);
                                    }
                                    Function1<Boolean, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(Boolean.TRUE);
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                return;
            }
            String str = ControllerCenter.LIZJ;
            String str2 = ControllerCenter.LIZLLL;
            LiveRoomProvider liveRoomProvider = LiveRoomProvider.INSTANCE;
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC2346611Gme interfaceC2346611GmeTraceController = liveRoomProvider.traceController(str, str2);
            if ((interfaceC2346611GmeTraceController instanceof RealRoomController) && (realRoomController = (RealRoomController) interfaceC2346611GmeTraceController) != null && realRoomController.LJJIZ()) {
                final C1E8C c1e8c2 = (C1E8C) this.a.getValue();
                final ALambdaS925S0100000_41 aLambdaS925S0100000_412 = new ALambdaS925S0100000_41(iReturn, 10);
                c1e8c2.getClass();
                IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService2 == null) {
                    return;
                }
                iAdapterService2.notifyCommodityNoFilterStatus(true, zOptBoolean, new IECCommodityNoFilterUploadCallBack() { // from class: X.1E8A
                    @Override // com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack
                    public final void onFail() {
                        final Function1<? super Boolean, Unit> function1 = aLambdaS925S0100000_412;
                        C0OP7.LJIILJJIL(new Runnable() { // from class: X.01UC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1<Boolean, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Boolean.FALSE);
                                }
                            }
                        });
                    }

                    @Override // com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack
                    public final void onSuccess() {
                        final C1E8C c1e8c22 = c1e8c2;
                        final boolean z = zOptBoolean;
                        final Function1 function1 = aLambdaS925S0100000_412;
                        C0OP7.LJIILJJIL(new Runnable() { // from class: X.1E8B
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Bundle extra;
                                Bundle extra2;
                                C1E8C c1e8c3 = c1e8c22;
                                boolean z2 = z;
                                c1e8c3.getClass();
                                ECRoomState eCRoomStateLJJJJZ = ControllerCenter.LIZLLL(null, null).LJJJJZ();
                                if (eCRoomStateLJJJJZ != null) {
                                    extra = eCRoomStateLJJJJZ.getExtra();
                                } else {
                                    extra = null;
                                }
                                if (extra != null) {
                                    extra.putBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER", z2);
                                }
                                getClass();
                                ECRoomState eCRoomStateLJJJJZ2 = ControllerCenter.LIZLLL(null, null).LJJJJZ();
                                if (eCRoomStateLJJJJZ2 != null && (extra2 = eCRoomStateLJJJJZ2.getExtra()) != null) {
                                    extra2.putBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER_DEFAULT_OPEN", false);
                                }
                                Function1<Boolean, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Boolean.TRUE);
                                }
                            }
                        });
                    }
                });
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER", zOptBoolean);
            bundle.putBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER_DEFAULT_OPEN", false);
            IAdapterService iAdapterService3 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService3 != null) {
                iAdapterService3.preOperateNoFilterStatus(true, bundle);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("operate_result", true);
            iReturn.onSuccess(jSONObject);
            return;
        }
        Bundle bundle2 = new Bundle();
        IAdapterService iAdapterService4 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService4 != null) {
            iAdapterService4.preOperateNoFilterStatus(false, bundle2);
        }
        boolean z = bundle2.getBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER", false);
        boolean z2 = bundle2.getBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER_DEFAULT_OPEN", false);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("switch_enable", z);
        jSONObject2.put("switch_default_enable", z2);
        iReturn.onSuccess(jSONObject2);
    }
}
