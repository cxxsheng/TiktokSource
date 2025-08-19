package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497070ox4;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes26.dex */
public class xbridge3_Creator_ImUpdateGroupGoSettingPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497070ox4() { // from class: X.0p3S
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                long jLongValue;
                InterfaceC1497080ox5 params = (InterfaceC1497080ox5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (!(ownerActivity instanceof FragmentActivity)) {
                    ownerActivity = null;
                }
                String conversationId = params.getConversationId();
                if (conversationId.length() > 0) {
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationId);
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    c20433414qfLIZ.LJJ(jLongValue, new IRequestListener<Conversation>() { // from class: X.0FEg
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ImUpdateGroupGoSettingPage pullConversationInfo error: ");
                            sb.append(iMError);
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            String conversationId2;
                            String strLJJJI;
                            Conversation conversation2 = conversation;
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ImUpdateGroupGoSettingPage pullConversationInfo success: conv_id:");
                            if (conversation2 != null) {
                                conversationId2 = conversation2.getConversationId();
                            } else {
                                conversationId2 = null;
                            }
                            sb.append(conversationId2);
                            sb.append(" category:");
                            if (conversation2 != null) {
                                strLJJJI = ConversationExtKt.LJJJI(conversation2);
                            } else {
                                strLJJJI = null;
                            }
                            sb.append(strLJJJI);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        }
                    }, conversationId);
                    if (ownerActivity instanceof C0FXQ) {
                        ownerActivity.finish();
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1497090ox6.class), null, 2, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                } else {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ImUpdateGroupGoSettingPage handle error: activity: ");
                    sb.append(ownerActivity);
                    sb.append(" conv_id: ");
                    sb.append(conversationId);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    C553401yz.LIZ(0, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                }
                EventBusWrapper.post(new C1830460xcn(RefreshFrom.SOCIAL_TO_PUBLIC.getValue(), conversationId, null));
            }
        };
    }
}
