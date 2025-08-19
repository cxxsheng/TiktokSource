package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491540oo9;
import android.content.Context;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poi_split_text_by_width {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491540oo9() { // from class: X.0or4
            public final String c = "poi_split_text_by_width";

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1493360or5 params = (InterfaceC1493360or5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1491550ooA interfaceC1491550ooA = (InterfaceC1491550ooA) XBridgeKTXKt.createXModel(InterfaceC1491550ooA.class);
                try {
                    int iIntValue = params.getMaxWidth().intValue();
                    String text = params.getText();
                    int iIntValue2 = params.getFontSize().intValue();
                    if (iIntValue > 0 && text.length() > 0 && iIntValue2 > 0) {
                        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        float fDip2Px = UIUtils.dip2Px(currentActivity, iIntValue);
                        int length = text.length();
                        TextPaint textPaint = new TextPaint();
                        textPaint.setTextSize(UIUtils.sp2px(currentActivity, iIntValue2));
                        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, length, textPaint, (int) fDip2Px);
                        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
                        StaticLayout staticLayoutBuild = builderObtain.build();
                        Intrinsics.checkNotNull(staticLayoutBuild);
                        if (staticLayoutBuild.getLineCount() > 1) {
                            String strSubstring = text.substring(0, staticLayoutBuild.getLineEnd(0));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            interfaceC1491550ooA.setSplitStr(strSubstring);
                        } else {
                            interfaceC1491550ooA.setSplitStr(text);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1491550ooA, null, 2, null);
                        return;
                    }
                    interfaceC1491550ooA.setSplitStr("");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1491550ooA, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xpo11", "h", "java/lang/Exception", ProfileManager.VERSION);
                    interfaceC1491550ooA.setSplitStr("");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1491550ooA, null, 2, null);
                }
            }
        };
    }
}
