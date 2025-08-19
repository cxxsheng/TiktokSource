package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import X.C1724660us9;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C18GD;
import X.C18GF;
import X.C18GG;
import X.C2249231Cty;
import X.C2249241Ctz;
import X.InterfaceC1120380f9V;
import X.InterfaceC1123430fEQ;
import X.InterfaceC1709990uUU;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.im.infra.utils.IMToastUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class OpenFaceSharePanelMethod extends C18GF {
    /* JADX WARN: Removed duplicated region for block: B:67:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent LIZ(X.C18GG r6) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.OpenFaceSharePanelMethod.LIZ(X.18GG):com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent");
    }

    public static void LIZJ(final C18GG c18gg, final CompletionBlock completionBlock) {
        FacialGuessContent facialGuessContentLIZ = LIZ(c18gg);
        if (facialGuessContentLIZ != null) {
            C1724660us9 c1724660us9 = new C1724660us9();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("activity_enter_method", c18gg.getActivityEnterMethod());
            linkedHashMap.put("activity_enter_from", c18gg.getActivityEnterFrom());
            linkedHashMap.put("params_for_activity", "2025mango");
            linkedHashMap.put("activity_enter_from", c18gg.getActivityEnterFrom());
            c1724660us9.LJIIJJI.putAll(linkedHashMap);
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724660us9;
            c1743650vMmLIZIZ.LIZ.LIZIZ = c18gg.getCid();
            c1743650vMmLIZIZ.LJIIJ(facialGuessContentLIZ);
            c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.OpenFaceSharePanelMethod$sendMessage$1
                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                }

                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                }

                @Override // X.InterfaceC1709990uUU
                public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                }

                @Override // X.InterfaceC1709990uUU
                public final void LIZ(Conversation conversation, Message msg) {
                    String strLIZLLL;
                    String strLIZIZ;
                    String strLIZ;
                    Intrinsics.checkNotNullParameter(conversation, "conversation");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendMessage onSuccess, uuid = ");
                    sb.append(msg.getUuid());
                    String strLIZJ = null;
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    Lazy lazy = IMToastUtils.LIZ;
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    IMToastUtils.LIZ(topActivity, "发送成功", 1);
                    C2249231Cty c2249231Cty = (C2249231Cty) GsonUtil.LJ(C2249231Cty.class, c18gg.getShareConfig());
                    if (c2249231Cty != null) {
                        strLIZLLL = c2249231Cty.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    C2249241Ctz c2249241Ctz = (C2249241Ctz) GsonUtil.LJII(C2249241Ctz.class, strLIZLLL);
                    InterfaceC1123430fEQ ug = PlatformAbility.LIZIZ.getUg();
                    if (c2249241Ctz != null) {
                        strLIZIZ = c2249241Ctz.LIZIZ();
                        strLIZ = c2249241Ctz.LIZ();
                        strLIZJ = c2249241Ctz.LIZJ();
                    } else {
                        strLIZIZ = null;
                        strLIZ = null;
                    }
                    ug.LJII(strLIZIZ, strLIZ, strLIZJ, new InterfaceC1120380f9V() { // from class: X.1Cu1
                        @Override // X.InterfaceC1120380f9V
                        public final void LIZ(Integer num, List list, boolean z) {
                        }

                        @Override // X.InterfaceC1120380f9V
                        public final void LIZIZ(boolean z, Integer num, String str) {
                        }
                    });
                    MapModeKtxKt.runOnUiThread(this, 1000L, new ALambdaS875S0100000_44(completionBlock, (CompletionBlock<C18GD>) 401));
                }

                @Override // X.InterfaceC1709990uUU
                public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                    Intrinsics.checkNotNullParameter(conversation, "conversation");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(error, "error");
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendMessage onFailure, checkMsg = ");
                    sb.append(error.getCheckMsg());
                    sb.append(", statusMsg = ");
                    sb.append(error.getStatusMsg());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    CompletionBlock<C18GD> completionBlock2 = completionBlock;
                    int code = error.getCode();
                    String statusMsg = error.getStatusMsg();
                    Intrinsics.checkNotNullExpressionValue(statusMsg, "getStatusMsg(...)");
                    completionBlock2.onFailure(code, statusMsg, (XBaseResultModel) XBridgeKTXKt.createXModel(C18GD.class));
                }
            });
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.CHAT_MANGGUO_CARD, "sendMessage message is null", null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error fromPage, ");
        sb.append(c18gg.getFromPage());
        completionBlock.onFailure(-1, StringBuilderCache.release(sb), (XBaseResultModel) XBridgeKTXKt.createXModel(C18GD.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc A[PHI: r3
      0x00cc: PHI (r3v8 java.lang.String) = (r3v0 java.lang.String), (r3v9 java.lang.String) binds: [B:26:0x00ca, B:24:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8 A[PHI: r3
      0x00d8: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v8 java.lang.String), (r3v8 java.lang.String) binds: [B:26:0x00ca, B:28:0x00d0, B:30:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de A[PHI: r1 r3
      0x00de: PHI (r1v24 java.lang.String) = (r1v5 java.lang.String), (r1v25 java.lang.String) binds: [B:32:0x00dc, B:30:0x00d6] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r3v7 java.lang.String) = (r3v1 java.lang.String), (r3v8 java.lang.String) binds: [B:32:0x00dc, B:30:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea A[PHI: r1 r3
      0x00ea: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v24 java.lang.String), (r1v24 java.lang.String) binds: [B:32:0x00dc, B:34:0x00e2, B:36:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v7 java.lang.String), (r3v7 java.lang.String) binds: [B:32:0x00dc, B:34:0x00e2, B:36:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C18GG r12, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C18GD> r13) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.OpenFaceSharePanelMethod.LIZIZ(X.18GG, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C18GG params = (C18GG) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMLog2.LJIIJ(IMModuleTag.CHAT_MANGGUO_CARD, "OpenFaceSharePanelMethod", null);
        try {
            if (params.getOnlySendMessage()) {
                LIZJ(params, callback);
            } else {
                LIZIZ(params, callback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.ope134", "h", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openPanel exception, ");
            sb.append(e.getMessage());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            callback.onFailure(-1, message, (XBaseResultModel) XBridgeKTXKt.createXModel(C18GD.class));
        }
    }
}
