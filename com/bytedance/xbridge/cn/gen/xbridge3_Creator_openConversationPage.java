package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskEnterGroupConfig;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.q0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class xbridge3_Creator_openConversationPage {
    public static final xbridge3_Creator_openConversationPage INSTANCE = new xbridge3_Creator_openConversationPage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new q0() { // from class: X.0xlE
            public static final void LIZ(InterfaceC1829140xaf interfaceC1829140xaf, Map map) {
                int intValue;
                Long lSafeToLong;
                Activity topActivity = ActivityStack.getTopActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle params = ");
                sb.append(interfaceC1829140xaf.getSceneType());
                sb.append(", activity=");
                sb.append(topActivity);
                IMLog.i("ImOpenConversation", StringBuilderCache.release(sb));
                if (topActivity != null) {
                    if (Intrinsics.areEqual(interfaceC1829140xaf.getChatType(), "group")) {
                        intValue = ChatRoomEnterType.TypeGroup.getIntValue();
                    } else {
                        intValue = ChatRoomEnterType.TypeFriend.getIntValue();
                    }
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    C0LKR c0lkr = new C0LKR(intValue);
                    c0lkr.LIZLLL = interfaceC1829140xaf.getCid();
                    c0lkr.LJI = interfaceC1829140xaf.getEnterFrom();
                    c0lkr.LJII = interfaceC1829140xaf.getEnterMethod();
                    c0lkr.LIZIZ(map);
                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                    businessExtra.setNeedHalfScreen(false);
                    businessExtra.setEnterFromEnum(39);
                    businessExtra.setMultiActivity(Boolean.TRUE);
                    businessExtra.setActionType(2);
                    String schema = interfaceC1829140xaf.getSchema();
                    String str = "";
                    if (schema == null) {
                        schema = "";
                    }
                    businessExtra.setOpenSchema(schema);
                    String taskType = interfaceC1829140xaf.getTaskType();
                    if (taskType != null) {
                        str = taskType;
                    }
                    businessExtra.setTaskType(str);
                    HuolongguoTaskEnterGroupConfig huolongguoTaskEnterGroupConfig = IMTaskEnterGroupSettings.LIZ;
                    String taskType2 = interfaceC1829140xaf.getTaskType();
                    if (taskType2 != null) {
                        lSafeToLong = IMExtKt.safeToLong(taskType2);
                    } else {
                        lSafeToLong = null;
                    }
                    businessExtra.setRightSlideIn(IMTaskEnterGroupSettings.LIZIZ(lSafeToLong));
                    c0lkr.LJIIIIZZ = businessExtra;
                    iChatRoomServiceLIZIZ.LJJLIIIJJI(topActivity, c0lkr.LIZ(), null);
                }
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C344801Fj c344801Fj;
                Long lSafeToLong;
                InterfaceC1829140xaf params = (InterfaceC1829140xaf) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle params = ");
                sb.append(params.getSceneType());
                IMLog.i("ImOpenConversation", StringBuilderCache.release(sb));
                if (IMExtensionsKt.isNonNullOrEmpty(params.getExt())) {
                    try {
                        c344801Fj = (C344801Fj) GsonUtil.fromJson(params.getExt(), C344801Fj.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.imo3", "h", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    c344801Fj = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (c344801Fj != null) {
                    linkedHashMap.put("pitaya_create_group_type", null);
                }
                String taskType = params.getTaskType();
                if (taskType != null) {
                    lSafeToLong = IMExtKt.safeToLong(taskType);
                } else {
                    lSafeToLong = null;
                }
                linkedHashMap.put("chat_game_type", C1842380xw1.LIZ(lSafeToLong));
                linkedHashMap.put("params_for_activity", "ug_activity");
                String taskType2 = params.getTaskType();
                if (taskType2 != null) {
                    linkedHashMap.put("task_type", taskType2);
                }
                String sceneType = params.getSceneType();
                if (!Intrinsics.areEqual(sceneType, "group_task_panel") && !Intrinsics.areEqual(sceneType, "collect_card")) {
                    String str = this.a;
                    String strValueOf = String.valueOf(params.toJSON());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("wrong params.sceneType = ");
                    sb2.append(params.getSceneType());
                    C553401yz.LIZ(1, str, System.currentTimeMillis() - 0, strValueOf, StringBuilderCache.release(sb2), null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("wrong params.sceneType = ");
                    sb3.append(params.getSceneType());
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 1, StringBuilderCache.release(sb3), null, 4, null);
                    return;
                }
                LIZ(params, linkedHashMap);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1829100xab.class);
                ((InterfaceC1829100xab) xBaseModelCreateXModel).setSuccess(Boolean.TRUE);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - 0, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
