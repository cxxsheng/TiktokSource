package com.bytedance.xbridge.cn.gen;

import android.text.TextUtils;
import com.byted.mgl.merge.local.BuildConfig;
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
import com.ss.android.ugc.aweme.external.PitayaFlashMobRedPacketServiceImpl;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import defpackage.AbsActionForChallengeRedEnvelopeMethodIDL;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_actionForChallengeRedEnvelope {
    public static IDLXBridgeMethod create() {
        return new AbsActionForChallengeRedEnvelopeMethodIDL() { // from class: X.0KDb
            public static boolean LIZ(String str) {
                if (!TextUtils.equals(str, "delete_commerce_video") && !TextUtils.equals(str, "delete_normal_video") && !TextUtils.equals(str, "delete_charge_aweme")) {
                    return false;
                }
                return true;
            }

            public static boolean LIZIZ(String str) {
                if (!TextUtils.equals(str, "privacy_normal_video") && !TextUtils.equals(str, "privacy_commerce_video") && !TextUtils.equals(str, "privacy_mix_info")) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String str;
                InterfaceC517990KDa params = (InterfaceC517990KDa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String awemeID = params.getAwemeID();
                boolean hasShowPanel = params.getHasShowPanel();
                String scene = params.getScene();
                int iIntValue = params.getActionType().intValue();
                ToolsLogBusiness.PitayaFlashMob pitayaFlashMob = ToolsLogBusiness.PitayaFlashMob.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("awemeId:");
                sb.append(awemeID);
                sb.append(", actionType: ");
                sb.append(iIntValue);
                sb.append(", hasShowPanel:");
                sb.append(hasShowPanel);
                sb.append(", scene:");
                sb.append(scene);
                C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod", StringBuilderCache.release(sb));
                String str2 = "delete_original_action";
                try {
                    if (iIntValue != 1 && iIntValue != 2) {
                        if (iIntValue != 3) {
                            if (iIntValue == 5) {
                                if (LIZ(scene)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("awemeId:");
                                    sb2.append(awemeID);
                                    sb2.append(", actionType: CancelAction, hasShowPanel:");
                                    sb2.append(hasShowPanel);
                                    sb2.append(", scene:");
                                    sb2.append(scene);
                                    C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod setDeleteAction", StringBuilderCache.release(sb2));
                                    Lazy<PitayaFlashMobRedPacketServiceImpl> lazy = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                                    C518010KDc.LIZ().handleDeleteActionCallBack(awemeID, iIntValue, "delete_cancel_action");
                                } else if (LIZIZ(scene)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("awemeId:");
                                    sb3.append(awemeID);
                                    sb3.append(", actionType: CancelAction, hasShowPanel:");
                                    sb3.append(hasShowPanel);
                                    sb3.append(", scene:");
                                    sb3.append(scene);
                                    C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod setPrivacyAction", StringBuilderCache.release(sb3));
                                    Lazy<PitayaFlashMobRedPacketServiceImpl> lazy2 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                                    C518010KDc.LIZ().handlePrivacyActionCallBack(awemeID, iIntValue, "privacy_cancel_action");
                                } else {
                                    Lazy<PitayaFlashMobRedPacketServiceImpl> lazy3 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                                    C518010KDc.LIZ().mobPitayaRedPacketJsbEvent(false, iIntValue, scene, Integer.valueOf(BuildConfig.VERSION_CODE));
                                }
                            } else {
                                Lazy<PitayaFlashMobRedPacketServiceImpl> lazy4 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                                C518010KDc.LIZ().mobPitayaRedPacketJsbEvent(false, iIntValue, scene, 10003);
                            }
                        } else if (LIZ(scene)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("awemeId:");
                            sb4.append(awemeID);
                            sb4.append(", actionType: SetPrivate, hasShowPanel:");
                            sb4.append(hasShowPanel);
                            sb4.append(", scene:");
                            sb4.append(scene);
                            C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod setDeleteAction", StringBuilderCache.release(sb4));
                            Lazy<PitayaFlashMobRedPacketServiceImpl> lazy5 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                            PitayaFlashMobRedPacketServiceImpl pitayaFlashMobRedPacketServiceImplLIZ = C518010KDc.LIZ();
                            if (hasShowPanel) {
                                str2 = scene;
                            }
                            pitayaFlashMobRedPacketServiceImplLIZ.handleDeleteActionCallBack(awemeID, iIntValue, str2);
                        } else if (LIZIZ(scene)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("awemeId:");
                            sb5.append(awemeID);
                            sb5.append(", actionType: SetPrivate, hasShowPanel:");
                            sb5.append(hasShowPanel);
                            sb5.append(", scene:");
                            sb5.append(scene);
                            C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod setPrivacyAction", StringBuilderCache.release(sb5));
                            Lazy<PitayaFlashMobRedPacketServiceImpl> lazy6 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                            PitayaFlashMobRedPacketServiceImpl pitayaFlashMobRedPacketServiceImplLIZ2 = C518010KDc.LIZ();
                            if (hasShowPanel) {
                                str = scene;
                            } else {
                                str = "privacy_original_action";
                            }
                            pitayaFlashMobRedPacketServiceImplLIZ2.handlePrivacyActionCallBack(awemeID, iIntValue, str);
                        } else {
                            Lazy<PitayaFlashMobRedPacketServiceImpl> lazy7 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                            C518010KDc.LIZ().mobPitayaRedPacketJsbEvent(false, iIntValue, scene, Integer.valueOf(BuildConfig.VERSION_CODE));
                        }
                    } else {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("awemeId:");
                        sb6.append(awemeID);
                        sb6.append(", actionType: ");
                        sb6.append(iIntValue);
                        sb6.append(", hasShowPanel:");
                        sb6.append(hasShowPanel);
                        sb6.append(", scene:");
                        sb6.append(scene);
                        C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod setDeleteAction", StringBuilderCache.release(sb6));
                        Lazy<PitayaFlashMobRedPacketServiceImpl> lazy8 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                        PitayaFlashMobRedPacketServiceImpl pitayaFlashMobRedPacketServiceImplLIZ3 = C518010KDc.LIZ();
                        if (hasShowPanel) {
                            str2 = scene;
                        }
                        pitayaFlashMobRedPacketServiceImplLIZ3.handleDeleteActionCallBack(awemeID, iIntValue, str2);
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KDY.class));
                    ((C0KDY) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pit.xpi2", "h", "java/lang/Exception", ProfileManager.VERSION);
                    callback.onFailure(0, String.valueOf(e.getMessage()), (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KDY.class)));
                    Lazy<PitayaFlashMobRedPacketServiceImpl> lazy9 = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
                    C518010KDc.LIZ().mobPitayaRedPacketJsbEvent(false, iIntValue, scene, 10004);
                }
            }
        };
    }
}
