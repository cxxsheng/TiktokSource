package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0FXT;
import X.C1722940upN;
import X.C1723450uqC;
import X.C1744320vNr;
import X.C1754620veT;
import X.C2247641CrP;
import X.C233800oX;
import X.InterfaceC2247651CrQ;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.api.ability.ActionType;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AIDoublePermissionSettingDialog extends BaseBottomDialogFragment {
    public static final C2247641CrP Companion = new C2247641CrP();
    public ImageView autoReplyCheckmarkIv;
    public View autoReplyIv;
    public C0FXT enterParams;
    public ImageView limitReplyCheckmarkIv;
    public View limitReplyIv;
    public ActionType mActionType;
    public AIDoubleShowModel mAiUser;
    public InterfaceC2247651CrQ mCallback;
    public Context mContext;
    public Conversation mConversation;
    public boolean finalStatus = C233800oX.LIZ();
    public boolean originStatus = C233800oX.LIZ();

    @JvmStatic
    public static final AIDoublePermissionSettingDialog newInstance(C0FXT c0fxt, boolean z, InterfaceC2247651CrQ interfaceC2247651CrQ) {
        Companion.getClass();
        return C2247641CrP.LIZ(c0fxt, z, interfaceC2247651CrQ);
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1881;
    }

    public final C0FXT getEnterParams() {
        return this.enterParams;
    }

    public final boolean getFinalStatus() {
        return this.finalStatus;
    }

    public final ActionType getMActionType() {
        return this.mActionType;
    }

    public final AIDoubleShowModel getMAiUser() {
        return this.mAiUser;
    }

    public final InterfaceC2247651CrQ getMCallback() {
        return this.mCallback;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final boolean getOriginStatus() {
        return this.originStatus;
    }

    private final void setViewClickListener() {
        View view = this.autoReplyIv;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 348));
        }
        View view2 = this.limitReplyIv;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 349));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IMLog2.LJIIJ(IMModuleTag.GROUP_AI, " AIDoublePermissionSettingDialog, destroy!", null);
        boolean z = this.originStatus;
        boolean z2 = this.finalStatus;
        if (z != z2) {
            mobGroupAiRoleManage(Boolean.valueOf(z2));
        }
    }

    private final void initCheckmarkStatus() {
        long botId;
        String str;
        List<ChatBot> chatBots;
        Conversation conversation = this.mConversation;
        AIDoubleShowModel aIDoubleShowModel = this.mAiUser;
        if (aIDoubleShowModel != null) {
            botId = aIDoubleShowModel.getBotId();
        } else {
            botId = 0;
        }
        if (conversation == null || (chatBots = conversation.getChatBots()) == null) {
            str = "";
        } else {
            Iterator<T> it = chatBots.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ChatBot chatBot = (ChatBot) it.next();
                Long uid = chatBot.getUid();
                if (uid != null && uid.longValue() == botId) {
                    Map<String, String> ext = chatBot.getExt();
                    if (ext == null || (str = ext.get("a:bot_perm")) == null) {
                        break;
                    }
                }
            }
            str = "";
        }
        if (Intrinsics.areEqual(str, "")) {
            if (this.originStatus) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
        }
        if (Intrinsics.areEqual(str, "2")) {
            ImageView imageView = this.autoReplyCheckmarkIv;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.limitReplyCheckmarkIv;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            this.originStatus = true;
            return;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            ImageView imageView3 = this.autoReplyCheckmarkIv;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.limitReplyCheckmarkIv;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            this.originStatus = false;
            return;
        }
        if (C233800oX.LIZ()) {
            ImageView imageView5 = this.autoReplyCheckmarkIv;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
            ImageView imageView6 = this.limitReplyCheckmarkIv;
            if (imageView6 == null) {
                return;
            }
            imageView6.setVisibility(8);
            return;
        }
        ImageView imageView7 = this.autoReplyCheckmarkIv;
        if (imageView7 != null) {
            imageView7.setVisibility(8);
        }
        ImageView imageView8 = this.limitReplyCheckmarkIv;
        if (imageView8 == null) {
            return;
        }
        imageView8.setVisibility(0);
    }

    public final void setEnterParams(C0FXT c0fxt) {
        this.enterParams = c0fxt;
    }

    public final void setFinalStatus(boolean z) {
        this.finalStatus = z;
    }

    public final void setMActionType(ActionType actionType) {
        this.mActionType = actionType;
    }

    public final void setMAiUser(AIDoubleShowModel aIDoubleShowModel) {
        this.mAiUser = aIDoubleShowModel;
    }

    public final void setMCallback(InterfaceC2247651CrQ interfaceC2247651CrQ) {
        this.mCallback = interfaceC2247651CrQ;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setOriginStatus(boolean z) {
        this.originStatus = z;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.autoReplyIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ba3);
        this.autoReplyCheckmarkIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ba2);
        this.limitReplyIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.osu);
        this.limitReplyCheckmarkIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ost);
        this.mContext = requireContext();
        initCheckmarkStatus();
        setViewClickListener();
    }

    private final void mobGroupAiRoleManage(Boolean bool) {
        String str;
        String str2;
        String botNickName;
        String str3;
        HashMap<String, String> map;
        String str4;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        C0FXT c0fxt = this.enterParams;
        String str5 = "";
        if (c0fxt == null || (map3 = c0fxt.LJFF) == null || (str = map3.get("enter_from")) == null) {
            str = "";
        }
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 == null || (map2 = c0fxt2.LJFF) == null || (str2 = map2.get("enter_method")) == null) {
            str2 = "";
        }
        HashMap map4 = new HashMap();
        map4.put("enter_from", str);
        map4.put("enter_method", str2);
        AIDoubleShowModel aIDoubleShowModel = this.mAiUser;
        Long lValueOf = null;
        if (aIDoubleShowModel != null) {
            botNickName = aIDoubleShowModel.getBotNickName();
        } else {
            botNickName = null;
        }
        String strValueOf = String.valueOf(botNickName);
        AIDoubleShowModel aIDoubleShowModel2 = this.mAiUser;
        if (aIDoubleShowModel2 != null) {
            lValueOf = Long.valueOf(aIDoubleShowModel2.getBotId());
        }
        String strValueOf2 = String.valueOf(lValueOf);
        C0FXT c0fxt3 = this.enterParams;
        if (c0fxt3 != null && (map = c0fxt3.LJFF) != null && (str4 = map.get("format_owner_id")) != null) {
            str5 = str4;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map4.put("ai_name", strValueOf);
        map4.put("ai_user_id", strValueOf2);
        map4.put("format_owner_id", str5);
        map4.put("click_type", "set_msg_status");
        if (bool != null) {
            map4.put("if_allow_msg_first", str3);
        }
        C1722940upN.LIZ(this.mConversation, map4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1CrO] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.14qE] */
    public final void updateAIDoublePermission(boolean z) {
        int i;
        long conversationShortId;
        final C1744320vNr c1744320vNr = new C1744320vNr();
        c1744320vNr.LIZIZ = System.currentTimeMillis();
        InterfaceC2247651CrQ interfaceC2247651CrQ = this.mCallback;
        if (interfaceC2247651CrQ != null) {
            interfaceC2247651CrQ.setPermission(z);
        }
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null) {
            final ?? r2 = new IRequestListener2<Boolean>() { // from class: X.1CrO
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result=");
                    sb.append(obj);
                    sb.append(", AIDoublePermissionSettingDialog, success!");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    String conversationId;
                    Integer numValueOf;
                    String checkMsg;
                    Long lValueOf;
                    String conversationId2;
                    String checkMsg2;
                    CheckMsgInfo checkMsgInfo;
                    String string;
                    String statusMsg;
                    AIDoubleShowModel aIDoubleShowModel;
                    c1744320vNr.LIZ();
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" AIDoublePermissionSettingDialog, onFailure!, cid = ");
                    Conversation mConversation = this.getMConversation();
                    Integer statusCode = null;
                    if (mConversation != null) {
                        conversationId = mConversation.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    sb.append(conversationId);
                    sb.append(",error = ");
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", checkMsg = ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    } else {
                        checkMsg = null;
                    }
                    sb.append(checkMsg);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    Boolean boolValueOf = Boolean.valueOf(this.getFinalStatus());
                    C0FXT enterParams = this.getEnterParams();
                    if (enterParams != null && (aIDoubleShowModel = enterParams.LIZ) != null) {
                        lValueOf = Long.valueOf(aIDoubleShowModel.getBotId());
                    } else {
                        lValueOf = null;
                    }
                    Conversation mConversation2 = this.getMConversation();
                    if (mConversation2 == null || (conversationId2 = mConversation2.getConversationId()) == null) {
                        conversationId2 = "";
                    }
                    HashMap mapLIZIZ = AIDoubleManageUtils.LIZIZ(lValueOf, conversationId2, "update_bot_permission", boolValueOf);
                    if (iMError == null) {
                        checkMsg2 = null;
                    } else {
                        try {
                            checkMsg2 = iMError.getCheckMsg();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoublePermissionSettingDialog$updateAIDoublePermission$1$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                            checkMsgInfo = null;
                        }
                    }
                    checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg2);
                    if (checkMsgInfo != null && (statusMsg = checkMsgInfo.getStatusMsg()) != null && statusMsg.length() > 0) {
                        string = checkMsgInfo.getStatusMsg();
                    } else {
                        Context mContext = this.getMContext();
                        if (mContext != null) {
                            string = mContext.getString(R.string.__res_0x7f1145f0);
                        } else {
                            string = null;
                        }
                    }
                    if (checkMsgInfo != null) {
                        statusCode = checkMsgInfo.getStatusCode();
                    }
                    mapLIZIZ.put("error_code", String.valueOf(statusCode));
                    c1744320vNr.LIZIZ(String.valueOf(string), mapLIZIZ, false);
                    Context mContext2 = this.getMContext();
                    if (mContext2 != null) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, mContext2, string, null, null, 0, false, null, false, 252, null);
                    }
                    this.dismissAllowingStateLoss();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(Boolean bool, IMError iMError) {
                    Long lValueOf;
                    String conversationId;
                    String checkMsg;
                    CheckMsgInfo checkMsgInfo;
                    Integer statusCode;
                    AIDoubleShowModel aIDoubleShowModel;
                    c1744320vNr.LIZ();
                    String string = null;
                    IMLog2.LJIIJ(IMModuleTag.GROUP_AI, " AIDoublePermissionSettingDialog, onSuccessWithInfo!", null);
                    Boolean boolValueOf = Boolean.valueOf(this.getFinalStatus());
                    C0FXT enterParams = this.getEnterParams();
                    if (enterParams != null && (aIDoubleShowModel = enterParams.LIZ) != null) {
                        lValueOf = Long.valueOf(aIDoubleShowModel.getBotId());
                    } else {
                        lValueOf = null;
                    }
                    Conversation mConversation = this.getMConversation();
                    if (mConversation == null || (conversationId = mConversation.getConversationId()) == null) {
                        conversationId = "";
                    }
                    c1744320vNr.LIZIZ(null, AIDoubleManageUtils.LIZIZ(lValueOf, conversationId, "update_bot_permission", boolValueOf), true);
                    if (iMError == null) {
                        checkMsg = null;
                    } else {
                        try {
                            checkMsg = iMError.getCheckMsg();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoublePermissionSettingDialog$updateAIDoublePermission$1$1", "onSuccessWithInfo", "java/lang/Exception", ProfileManager.VERSION);
                            checkMsgInfo = null;
                        }
                    }
                    checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg);
                    if (iMError == null || checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                        this.dismissAllowingStateLoss();
                        return;
                    }
                    this.dismissAllowingStateLoss();
                    String statusMsg = checkMsgInfo.getStatusMsg();
                    if (statusMsg != null && statusMsg.length() > 0) {
                        string = checkMsgInfo.getStatusMsg();
                    } else {
                        Context mContext = this.getMContext();
                        if (mContext != null) {
                            string = mContext.getString(R.string.__res_0x7f1145f0);
                        }
                    }
                    Context mContext2 = this.getMContext();
                    if (mContext2 == null) {
                        return;
                    }
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, mContext2, string, null, null, 0, false, null, false, 252, null);
                }
            };
            long botId = c0fxt.LIZ.getBotId();
            if (ConversationExtKt.LJLJJLL(botId, C1723450uqC.LIZ().LJII(c0fxt.LIZIZ))) {
                if (z) {
                    i = 2;
                } else {
                    i = 1;
                }
                HashMap map = new HashMap();
                map.put("a:bot_perm", String.valueOf(i));
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(c0fxt.LIZIZ);
                if (conversationLJII != null) {
                    conversationShortId = conversationLJII.getConversationShortId();
                } else {
                    conversationShortId = 0;
                }
                String str = c0fxt.LIZIZ;
                Long lValueOf = Long.valueOf(conversationShortId);
                if (str != null && lValueOf != null) {
                    ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
                    conversationModelImplLIZ.LJIJJ().J2(lValueOf.longValue(), botId, map, new IRequestListener2<Boolean>() { // from class: X.14qE
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            IRequestListener2<Boolean> iRequestListener2 = r2;
                            if (iRequestListener2 != null) {
                                iRequestListener2.onFailure(iMError);
                            }
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj) {
                            IRequestListener2<Boolean> iRequestListener2 = r2;
                            if (iRequestListener2 != null) {
                                iRequestListener2.onSuccess(obj);
                            }
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener2
                        public final void onSuccessWithInfo(Boolean bool, IMError iMError) {
                            IRequestListener2<Boolean> iRequestListener2 = r2;
                            if (iRequestListener2 != null) {
                                iRequestListener2.onSuccessWithInfo(bool, iMError);
                            }
                        }
                    });
                    return;
                }
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LJ = "params is invalid";
                r2.onFailure(iMError);
            }
        }
    }
}
