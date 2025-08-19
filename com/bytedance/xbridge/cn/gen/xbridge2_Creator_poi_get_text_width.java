package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493380or7;
import android.content.Context;
import android.graphics.Paint;
import android.util.TypedValue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poi_get_text_width {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493380or7() { // from class: X.0or6
            public final String c = "poi_get_text_width";

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            /* JADX WARN: Type inference failed for: r1v5, types: [X.0or9, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1493390or8 params = (InterfaceC1493390or8) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1493380or7() { // from class: X.0or9
                        public final String c = "poi_get_text_width";

                        @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
                        public final String getName() {
                            return this.c;
                        }

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1493390or8 params2, CompletionBlock<InterfaceC1493420orB> callback2, XBridgePlatformType type2) {
                            float fApplyDimension;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            InterfaceC1493420orB interfaceC1493420orB = (InterfaceC1493420orB) XBridgeKTXKt.createXModel(InterfaceC1493420orB.class);
                            try {
                                String text = params2.getText();
                                int iIntValue = params2.getFontSize().intValue();
                                if (text.length() > 0 && iIntValue > 0) {
                                    Context currentActivity = HostServiceUtilsKt.LJJII().getCurrentActivity();
                                    if (currentActivity == null) {
                                        currentActivity = HostServiceUtilsKt.LJJII().getApplicationContext();
                                    }
                                    Paint paint = new Paint();
                                    float f = iIntValue;
                                    if (currentActivity == null) {
                                        fApplyDimension = 0.0f;
                                    } else {
                                        fApplyDimension = TypedValue.applyDimension(2, f, currentActivity.getResources().getDisplayMetrics());
                                    }
                                    paint.setTextSize(fApplyDimension + 0.5f);
                                    interfaceC1493420orB.setWidth(Integer.valueOf(C1878450ysC.LIZJ(currentActivity, paint.measureText(text))));
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC1493420orB, null, 2, null);
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, null, null, 6, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.br.com.met.xpo7", "h", "java/lang/Exception", ProfileManager.VERSION);
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, null, null, 6, null);
                            }
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                InterfaceC1493420orB interfaceC1493420orB = (InterfaceC1493420orB) XBridgeKTXKt.createXModel(InterfaceC1493420orB.class);
                try {
                    String text = params.getText();
                    int iIntValue = params.getFontSize().intValue();
                    if (text.length() > 0 && iIntValue > 0) {
                        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        Paint paint = new Paint();
                        paint.setTextSize(UIUtils.sp2px(currentActivity, iIntValue) + 0.5f);
                        interfaceC1493420orB.setWidth(Integer.valueOf(UIUtils.px2dip(currentActivity, paint.measureText(text))));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1493420orB, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xpo7", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
