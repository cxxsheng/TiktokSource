package com.bytedance.xbridge.cn.gen;

import X.AbstractC21301718Hs;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.widget.XrtcSecurityDialog;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class xbridge2_Creator_showSecurityVoipAlert {
    public static IDLXBridgeMethod create() {
        return new AbstractC21301718Hs() { // from class: X.18JA
            public static final TransmitHandler d;

            static {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XShowSecurityVoipAlertMethod_<clinit>_mainHandler");
                d = transmitHandler;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final InterfaceC21301918Hu params = (InterfaceC21301918Hu) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                List<C18JB> contentHighlights = params.getContentHighlights();
                final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contentHighlights, 10));
                for (C18JB c18jb : contentHighlights) {
                    arrayList.add(new C824470WFu(c18jb.getKey(), c18jb.getText(), c18jb.getSchema(), c18jb.getColor()));
                }
                d.postDelayed(new Runnable() { // from class: X.0WJ4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ActivityStack.getValidTopActivity() != null) {
                            InterfaceC21301918Hu interfaceC21301918Hu = params;
                            List<C824470WFu> list = arrayList;
                            Activity validTopActivity = ActivityStack.getValidTopActivity();
                            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XrtcSecurityDialog(validTopActivity, new C824480WFv(interfaceC21301918Hu.getHeadImageURL(), interfaceC21301918Hu.getContent(), interfaceC21301918Hu.getTitle(), interfaceC21301918Hu.getConfirmTitle(), list)));
                        }
                    }
                }, 1000L);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01Zo
                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.emptyMap();
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, null, 2, null);
            }
        };
    }
}
