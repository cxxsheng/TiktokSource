package com.bytedance.android.xr.business.chat.controller;

import X.C1817500xHt;
import X.C1821260xNx;
import X.C1822560xQ3;
import X.InterfaceC1817040xH9;
import X.InterfaceC1831410xeK;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.CoPlayIMMsgSendRequest;
import com.bytedance.android.xr.xrsdk_api.model.CoPlayIMMsgSendResponse;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrXtmMsgModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrChatMsgController {
    public static final /* synthetic */ int LJFF = 0;
    public final XrChatMsgPresenter LIZ;
    public final XrRoomInfo LIZIZ;
    public String LIZJ;
    public volatile boolean LIZLLL;
    public final Lazy LJ;

    public XrChatMsgController(XrChatMsgPresenter xrChatMsgPresenter, XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = xrChatMsgPresenter;
        this.LIZIZ = roomInfo;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(54));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0xI3] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0xNx, java.lang.Object] */
    public final void LIZ(C1821260xNx c1821260xNx, String str) throws JSONException {
        C1821260xNx c1821260xNx2;
        String strLJIIL;
        Integer numValueOf;
        Long lSafeToLong;
        String str2;
        final ?? messageModel = c1821260xNx;
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        boolean zLJJJJZ = this.LIZIZ.LJJJJZ();
        if (zLJJJJZ) {
            XRLiveCoreController.a.getClass();
            XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
            c1821260xNx2 = messageModel;
            if (xrRoomInfo != null) {
                new XrMsgModel(UUID.randomUUID().toString(), Integer.valueOf(XrMsgType.MESSAGE.getValue()), GsonUtil.toJson(new XrXtmMsgModel(messageModel.LIZ, messageModel.LIZIZ, UUID.randomUUID().toString(), messageModel.LJ, messageModel.LJFF)), null);
                InterfaceC1817040xH9 interfaceC1817040xH9 = (InterfaceC1817040xH9) this.LJ.getValue();
                if (interfaceC1817040xH9 != 0) {
                    strLJIIL = interfaceC1817040xH9.LJIIL(messageModel);
                } else {
                    strLJIIL = null;
                }
                InterfaceC1817040xH9 interfaceC1817040xH92 = (InterfaceC1817040xH9) this.LJ.getValue();
                if (interfaceC1817040xH92 != 0) {
                    numValueOf = Integer.valueOf(interfaceC1817040xH92.LJJIJLIJ(messageModel));
                } else {
                    numValueOf = null;
                }
                String strLJIIZILJ = xrRoomInfo.LJIIZILJ();
                if (strLJIIZILJ != null) {
                    lSafeToLong = IMExtKt.safeToLong(strLJIIZILJ);
                } else {
                    lSafeToLong = null;
                }
                CoPlayIMMsgSendRequest coPlayIMMsgSendRequest = new CoPlayIMMsgSendRequest(lSafeToLong, UUID.randomUUID().toString(), numValueOf, strLJIIL);
                INetworkCallBack<ResultData<CoPlayIMMsgSendResponse>> iNetworkCallBack = new INetworkCallBack<ResultData<CoPlayIMMsgSendResponse>>() { // from class: X.0xGj
                    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
                    public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                        Intrinsics.checkNotNullParameter(errorData, "errorData");
                    }

                    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
                    public final /* bridge */ /* synthetic */ void onSuccess(ResultData<CoPlayIMMsgSendResponse> resultData, List list) {
                    }
                };
                Lazy lazy = XQNetworkUtils.LIZ;
                XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "im/voip/room/send_message/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), coPlayIMMsgSendRequest, iNetworkCallBack, new TypeToken<ResultData<CoPlayIMMsgSendResponse>>() { // from class: X.0xGk
                }.getType(), false, 192);
                String str3 = C1817500xHt.LIZ;
                String strLJIIZILJ2 = xrRoomInfo.LJIIZILJ();
                if (xrRoomInfo.LIZ == RoomRole.CALLER) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                JSONObject jSONObject = new JSONObject();
                if (strLJIIZILJ2 == null) {
                    strLJIIZILJ2 = "";
                }
                jSONObject.put("room_id", strLJIIZILJ2);
                jSONObject.put("is_host", str2);
                C1817500xHt.LJJIIZI("livesdk_co_play_send_message", jSONObject);
                c1821260xNx2 = messageModel;
            }
        } else {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMessage msgId = ");
            sb.append(messageModel.LIZLLL);
            sb.append(", msgType = ");
            sb.append(messageModel.LJ);
            sb.append(", msgContent = ");
            sb.append(messageModel.LJFF);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrChatMsgController", StringBuilderCache.release(sb), 1);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = messageModel;
            InterfaceC1817040xH9 interfaceC1817040xH93 = (InterfaceC1817040xH9) this.LJ.getValue();
            if (interfaceC1817040xH93 != 0) {
                interfaceC1817040xH93.LJJIIZ((C1821260xNx) objectRef.element, str, new InterfaceC1831410xeK() { // from class: X.0xI3
                    @Override // X.InterfaceC1831410xeK
                    public final void LIZIZ(C1821260xNx c1821260xNx3) {
                        Long lValueOf;
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendIMMessage, onSendMessageSuccess chatMsgModel = ");
                        if (c1821260xNx3 != null) {
                            lValueOf = Long.valueOf(c1821260xNx3.LIZLLL);
                        } else {
                            lValueOf = null;
                        }
                        sb2.append(lValueOf);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrChatMsgController", StringBuilderCache.release(sb2), 1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1831410xeK
                    public final void LIZJ(C1821260xNx c1821260xNx3) {
                        Long lValueOf;
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendIMMessage, onBuildMsgSucceed chatMsgModel = ");
                        if (c1821260xNx3 != 0) {
                            lValueOf = Long.valueOf(c1821260xNx3.LIZLLL);
                        } else {
                            lValueOf = null;
                        }
                        sb2.append(lValueOf);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrChatMsgController", StringBuilderCache.release(sb2), 1);
                        if (c1821260xNx3 != 0) {
                            objectRef.element = c1821260xNx3;
                        }
                        if (messageModel.LJ == XrChatMsgType.INTERACTIVE_EMOJI.getValue()) {
                            objectRef.element.LJFF = messageModel.LJFF;
                        }
                    }

                    @Override // X.InterfaceC1831410xeK
                    public final void LIZ(String str4, String str5) {
                        JsonElement jsonElement;
                        Integer numValueOf2;
                        if (str4 == null) {
                            return;
                        }
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendIMMessage, onSendMessageFail checkMsg = ");
                        sb2.append(str4);
                        sb2.append(", errorMsg = ");
                        sb2.append(str5);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrChatMsgController", StringBuilderCache.release(sb2), 1);
                        try {
                            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str4, JsonObject.class);
                            if (jsonObject != null && (jsonElement = jsonObject.get("status_code")) != null && (numValueOf2 = Integer.valueOf(jsonElement.getAsInt())) != null) {
                                if (numValueOf2.intValue() == 7192 || numValueOf2.intValue() == 7193) {
                                    XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11baad, null, null, 13);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.con2.XrChatMsgController$sendMessage$1", "onSendMessageFail", "java/lang/Exception", ProfileManager.VERSION);
                            XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                            XrRtcLogger.LIZ.LJFF("XrChatMsgController", null, e);
                        }
                    }
                });
            }
            c1821260xNx2 = (C1821260xNx) objectRef.element;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(",useRtmSendMsg->");
        sb2.append(zLJJJJZ);
        sb2.append("  msgId = ");
        sb2.append(c1821260xNx2.LIZLLL);
        sb2.append(", msgType = ");
        sb2.append(c1821260xNx2.LJ);
        sb2.append(", msgContent = ");
        sb2.append(c1821260xNx2.LJFF);
        xrRtcLogger2.LJI("XrChatMsgController", StringBuilderCache.release(sb2));
        XrChatMsgPresenter xrChatMsgPresenter = this.LIZ;
        if (xrChatMsgPresenter != null) {
            xrChatMsgPresenter.LIZ(c1821260xNx2);
        }
    }
}
