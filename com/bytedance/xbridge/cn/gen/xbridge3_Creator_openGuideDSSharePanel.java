package com.bytedance.xbridge.cn.gen;

import X.AbstractC1831450xeO;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoClickInfo;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareOutInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class xbridge3_Creator_openGuideDSSharePanel {
    public static final xbridge3_Creator_openGuideDSSharePanel INSTANCE = new xbridge3_Creator_openGuideDSSharePanel();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1831450xeO() { // from class: X.0xeR
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final FragmentActivity fragmentActivity;
                final InterfaceC1831470xeQ params = (InterfaceC1831470xeQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMModuleTag iMModuleTag = IMModuleTag.MANGO_SHARE_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start handle. param: ");
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("buttonText:");
                String buttonText = params.getButtonText();
                String str = "null";
                if (buttonText == null) {
                    buttonText = "null";
                }
                sb3.append(buttonText);
                sb3.append('\n');
                sb2.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("enterFrom:");
                sb4.append(params.getEnterFrom());
                sb4.append('\n');
                sb2.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("enterMethod:");
                sb5.append(params.getEnterMethod());
                sb5.append('\n');
                sb2.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("activityType:");
                sb6.append(params.getActivityType());
                sb6.append('\n');
                sb2.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("needWithText:");
                sb7.append(params.getNeedWithText());
                sb7.append('\n');
                sb2.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("messageType:");
                sb8.append(params.getMessageType());
                sb8.append('\n');
                sb2.append(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("messageContent:");
                sb9.append(params.getMessageContent());
                sb9.append('\n');
                sb2.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("openSchema:");
                String openSchema = params.getOpenSchema();
                if (openSchema == null) {
                    openSchema = "null";
                }
                sb10.append(openSchema);
                sb10.append('\n');
                sb2.append(StringBuilderCache.release(sb10));
                StringBuilder sb11 = new StringBuilder("trackExt:");
                Map<String, Object> trackExt = params.getTrackExt();
                if (trackExt != null) {
                    StringBuilder sb12 = new StringBuilder();
                    for (Map.Entry<String, Object> entry : trackExt.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append('[');
                        sb13.append(key);
                        sb13.append("]:[");
                        sb13.append(value);
                        sb13.append("]\n");
                        sb12.append(StringBuilderCache.release(sb13));
                    }
                    String string = sb12.toString();
                    if (string != null) {
                        str = string;
                    }
                }
                sb11.append(str);
                sb11.append('\n');
                sb2.append(sb11.toString());
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb.append(string2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                    IMLog2.LJIIJ(IMModuleTag.MANGO_SHARE_PANEL, "build mango params", null);
                    C570200MHv c570200MHv = new C570200MHv();
                    String buttonText2 = params.getButtonText();
                    if (buttonText2 != null) {
                        c570200MHv.LIZ.LIZJ = buttonText2;
                    }
                    String enterFrom = params.getEnterFrom();
                    String enterMethod = params.getEnterMethod();
                    C575850MbU c575850MbU = c570200MHv.LIZ;
                    c575850MbU.LJFF = enterFrom;
                    c575850MbU.LJI = enterMethod;
                    MangoShareOutInfo mangoShareOutInfo = new MangoShareOutInfo();
                    mangoShareOutInfo.setActivityType(params.getActivityType());
                    String openSchema2 = params.getOpenSchema();
                    if (openSchema2 != null) {
                        mangoShareOutInfo.setSchema(openSchema2);
                    }
                    c570200MHv.LIZ.LJIIIZ = mangoShareOutInfo;
                    MangoClickInfo mangoClickInfo = new MangoClickInfo();
                    mangoClickInfo.setClosePage(false);
                    mangoClickInfo.setNeedEnter(false);
                    mangoClickInfo.setNeedHalfFloatAfterSendMessage(false);
                    mangoClickInfo.setNeedWithText(params.getNeedWithText());
                    c570200MHv.LIZ.LJIIJ = mangoClickInfo;
                    Map<String, Object> trackExt2 = params.getTrackExt();
                    if (trackExt2 != null) {
                        HashMap map = new HashMap();
                        for (Map.Entry<String, Object> entry2 : trackExt2.entrySet()) {
                            map.put(entry2.getKey(), entry2.getValue().toString());
                        }
                        c570200MHv.LIZ.LJII = map;
                    }
                    InterfaceC1831370xeG interfaceC1831370xeG = new InterfaceC1831370xeG() { // from class: X.0xeF
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
                        /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.String] */
                        @Override // X.InterfaceC1831370xeG
                        public final boolean LIZ(View view, IMContact iMContact, Function0<Unit> function0) {
                            String strRelease;
                            T t2;
                            String str2;
                            T t3;
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            if (iMContact instanceof IMUser) {
                                ?? uid = ((IMUser) iMContact).getUid();
                                if (uid != 0) {
                                    objectRef.element = uid;
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(C1754620veT.LIZJ(uid));
                                    if (conversationLJII == null) {
                                        StringBuilder sb14 = StringBuilderCache.get();
                                        sb14.append("conversation not found, uid = ");
                                        sb14.append((String) objectRef.element);
                                        strRelease = StringBuilderCache.release(sb14);
                                        t3 = 0;
                                    } else {
                                        strRelease = null;
                                        t3 = conversationLJII;
                                    }
                                    objectRef2.element = t3;
                                } else {
                                    strRelease = "contact is IMUser, but uid is null";
                                }
                            } else if (iMContact instanceof IMConversation) {
                                ?? conversationId = ((IMConversation) iMContact).getConversationId();
                                if (conversationId != 0) {
                                    objectRef.element = conversationId;
                                    Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(conversationId);
                                    if (conversationLJII2 == null) {
                                        StringBuilder sb15 = StringBuilderCache.get();
                                        sb15.append("conversation not found, group conversationId = ");
                                        sb15.append((String) objectRef.element);
                                        strRelease = StringBuilderCache.release(sb15);
                                        t2 = 0;
                                    } else {
                                        strRelease = null;
                                        t2 = conversationLJII2;
                                    }
                                    objectRef2.element = t2;
                                } else {
                                    strRelease = "contact is IMConversation, but conversationId is null";
                                }
                            } else {
                                strRelease = "contact is NOT IMUser or IMConversation";
                            }
                            if (objectRef.element == 0) {
                                IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_SHARE_PANEL;
                                String str3 = "targetID/conversationID is null, but errorMsg not set";
                                if (strRelease == null) {
                                    str2 = "targetID/conversationID is null, but errorMsg not set";
                                } else {
                                    str2 = strRelease;
                                }
                                IMLog2.LJIIJ(iMModuleTag2, str2, null);
                                CompletionBlock<InterfaceC1831440xeN> completionBlock = callback;
                                if (strRelease != null) {
                                    str3 = strRelease;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str3, null, 4, null);
                                C1745020vOz.LJIIIIZZ(fragmentActivity, "发送失败", 0, 12);
                                return false;
                            }
                            IMModuleTag iMModuleTag3 = IMModuleTag.MANGO_SHARE_PANEL;
                            StringBuilder sb16 = StringBuilderCache.get();
                            sb16.append("interceptClickItem, targetID = ");
                            sb16.append((String) objectRef.element);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb16), null);
                            InterfaceC557060LmH.LIZ.getClass();
                            C0MPA.LIZ();
                            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                            builderLIZ.conversation((Conversation) objectRef2.element);
                            builderLIZ.msgType(params.getMessageType().intValue());
                            builderLIZ.content(params.getMessageContent());
                            Message messageBuild = builderLIZ.build();
                            final FragmentActivity fragmentActivity2 = fragmentActivity;
                            final CompletionBlock<InterfaceC1831440xeN> completionBlock2 = callback;
                            C1736770vBg.LJJI(messageBuild, null, new IRequestListener<Message>() { // from class: X.0xeM
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError error) {
                                    Intrinsics.checkNotNullParameter(error, "error");
                                    IMModuleTag iMModuleTag4 = IMModuleTag.MANGO_SHARE_PANEL;
                                    StringBuilder sb17 = StringBuilderCache.get();
                                    sb17.append("sendMessage onFailure, code = ");
                                    sb17.append(error.getCode());
                                    sb17.append(", checkMsg = ");
                                    sb17.append(error.getCheckMsg());
                                    sb17.append(", statusMsg = ");
                                    sb17.append(error.getStatusMsg());
                                    IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb17), null);
                                    C1745020vOz.LJIIIIZZ(fragmentActivity2, "发送失败", 0, 12);
                                    CompletionBlock<InterfaceC1831440xeN> completionBlock3 = completionBlock2;
                                    String statusMsg = error.getStatusMsg();
                                    Intrinsics.checkNotNullExpressionValue(statusMsg, "getStatusMsg(...)");
                                    completionBlock3.onFailure(0, statusMsg, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1831440xeN.class));
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message) {
                                    IMLog2.LJIIJ(IMModuleTag.MANGO_SHARE_PANEL, "sendMessage onSuccess", null);
                                    C1745020vOz.LJIIIIZZ(fragmentActivity2, "已发送", 0, 12);
                                    long jLIZ = C1737530vCu.LIZ();
                                    StringBuilder sb17 = StringBuilderCache.get();
                                    sb17.append(objectRef.element);
                                    sb17.append('_');
                                    sb17.append(jLIZ);
                                    C1866710yZG.LJFF("share_video_to_chat", MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", "share_panel"), TuplesKt.to("enter_method", "normal_share"), TuplesKt.to("platform", "chat_merge"), TuplesKt.to("enter_from", "streak_achievement_page"), TuplesKt.to("share_id", StringBuilderCache.release(sb17)), TuplesKt.to("is_with_text", "0")));
                                    StringBuilder sb18 = StringBuilderCache.get();
                                    sb18.append(objectRef.element);
                                    sb18.append('_');
                                    sb18.append(jLIZ);
                                    C1866710yZG.LJFF("share_video_success", MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", "share_panel"), TuplesKt.to("enter_method", "normal_share"), TuplesKt.to("platform", "chat_merge"), TuplesKt.to("enter_from", "streak_achievement_page"), TuplesKt.to("share_id", StringBuilderCache.release(sb18)), TuplesKt.to("is_with_text", "0")));
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1831440xeN.class), null, 2, null);
                                }
                            });
                            function0.invoke();
                            return false;
                        }
                    };
                    C575850MbU c575850MbU2 = c570200MHv.LIZ;
                    c575850MbU2.LJIIL = interfaceC1831370xeG;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_SHARE_PANEL, "start mango contact select panel", null);
                    IMInternalProxy.get().getContactSelectPanelService().startMangoContactSelectPanel(fragmentActivity, c575850MbU2);
                    return;
                }
                IMLog2.LJIIJ(IMModuleTag.MANGO_SHARE_PANEL, "top activity is NOT fragmentActivity", null);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "top activity is NOT fragmentActivity", null, 4, null);
            }
        };
    }
}
