package com.bytedance.xbridge.cn.gen;

import X.AbstractC20861716dY;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.LocationType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes38.dex */
public final class xbridge2_Creator_closeImBulletCard {
    public static final xbridge2_Creator_closeImBulletCard INSTANCE = new xbridge2_Creator_closeImBulletCard();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC20861716dY() { // from class: X.16dX
            public long d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws NumberFormatException {
                final long j;
                Long lValueOf;
                final InterfaceC20861816dZ params = (InterfaceC20861816dZ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                int iIntValue = params.getLocationType().intValue();
                if (iIntValue == LocationType.FloatBottom.getValue()) {
                    int iIntValue2 = params.getLocationType().intValue();
                    String conversationId = params.getConversationId();
                    String messageId = params.getMessageId();
                    if (messageId != null) {
                        lValueOf = Long.valueOf(Long.parseLong(messageId));
                    } else {
                        lValueOf = null;
                    }
                    EventBusWrapper.post(new C408110Fsc(conversationId, params.getMessageUuid(), iIntValue2, lValueOf));
                } else if (iIntValue == LocationType.Banner.getValue() || iIntValue == LocationType.Message.getValue()) {
                    String messageId2 = params.getMessageId();
                    if (messageId2 != null) {
                        j = Long.parseLong(messageId2);
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                        Runnable runnable = new Runnable() { // from class: X.0vRX
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                final C20861616dX c20861616dX = this.a;
                                final InterfaceC20861816dZ interfaceC20861816dZ = params;
                                final long j2 = j;
                                c20861616dX.getClass();
                                C1745320vPT.LIZ().LIZLLL(interfaceC20861816dZ.getConversationId(), CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j2)), new IRequestListener<List<? extends Message>>() { // from class: X.0vRW
                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onFailure(IMError iMError) {
                                        String checkMsg;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("closeBannerFail:getLocalMsgByServerId fail:");
                                        String statusMsg = null;
                                        if (iMError != null) {
                                            checkMsg = iMError.getCheckMsg();
                                        } else {
                                            checkMsg = null;
                                        }
                                        sb.append(checkMsg);
                                        if (iMError != null) {
                                            statusMsg = iMError.getStatusMsg();
                                        }
                                        sb.append(statusMsg);
                                        IMLog.LIZJ(StringBuilderCache.release(sb));
                                    }

                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onSuccess(List<? extends Message> list) {
                                        Message message;
                                        List<? extends Message> list2 = list;
                                        if (list2 == null) {
                                            message = null;
                                        } else {
                                            try {
                                                message = list2.get(0);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pla.bul.xb.idl.XCloseImBulletCardMethod$deleteMsg$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                                C20861616dX c20861616dX2 = c20861616dX;
                                                long j3 = j2;
                                                c20861616dX2.getClass();
                                                EventBusWrapper.post(new C405650Foe(j3));
                                                return;
                                            }
                                        }
                                        C1736770vBg.LIZIZ(message);
                                    }
                                });
                            }
                        };
                        IMLog iMLog = IMLog.LIZ;
                        C20861016dR.LIZLLL(validTopActivity, 1, true, runnable, null, null, null, null);
                    } else {
                        String conversationId2 = params.getConversationId();
                        String messageUuid = params.getMessageUuid();
                        if (messageUuid != null && messageUuid.length() != 0) {
                            C1745320vPT.LIZ().LJIIIIZZ(conversationId2, messageUuid, new IRequestListener<Message>() { // from class: X.05OG
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message) {
                                    C1736770vBg.LIZJ(message, true, null);
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    String checkMsg;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("closeBannerFail:getMsgByUuidAsync fail:");
                                    String statusMsg = null;
                                    if (iMError != null) {
                                        checkMsg = iMError.getCheckMsg();
                                    } else {
                                        checkMsg = null;
                                    }
                                    sb.append(checkMsg);
                                    if (iMError != null) {
                                        statusMsg = iMError.getStatusMsg();
                                    }
                                    sb.append(statusMsg);
                                    IMLog.LIZJ(StringBuilderCache.release(sb));
                                }
                            });
                        } else {
                            IMLog.LIZJ("closeBannerFail:uuid is nullOrEmpty");
                            return;
                        }
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC20861916da.class));
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
