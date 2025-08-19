package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0FF8;
import X.C0FXG;
import X.C0FXR;
import X.C0FXT;
import X.C0LKR;
import X.C0MPM;
import X.C1722940upN;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1744320vNr;
import X.C1748700vUv;
import X.C1754270vdu;
import X.C1836790xn0;
import X.C1844710xzm;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C18C8;
import X.C18C9;
import X.C20433414qf;
import X.C2247661CrR;
import X.C2247681CrT;
import X.C233800oX;
import X.C398040FcN;
import X.C408080FsZ;
import X.C568800MCl;
import X.InterfaceC1120380f9V;
import X.InterfaceC2247651CrQ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS84S0100000_48;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.api.ability.ActionType;
import com.ss.android.ugc.aweme.im.group.api.exp.ABIMAIRemoveOptSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.join.api.JoinApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAddedAiDoubleActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupChatProfileActivity2;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInviteAIDoubleListActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.exview.ImAvatarImageView;
import com.ss.android.ugc.exview.ImImageView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class AIDoubleHalfDialog extends BaseBottomDialogFragment implements InterfaceC2247651CrQ {
    public static final C2247661CrR Companion = new C2247661CrR();
    public static final List<ActionType> validActionTypeList = CollectionsKt__CollectionsKt.mutableListOf(ActionType.INCENTIVE_INVITE, ActionType.BOOK, ActionType.CHAT_INVITE, ActionType.LOOK, ActionType.MANAGE, ActionType.GROUP_SETTING_INVITE);
    public ImAvatarImageView aiDoubleAvatarIv;
    public DmtTextView aiDoubleCreator;
    public DmtTextView aiDoubleDescTV;
    public DmtTextView aiDoubleName;
    public DuxButton bottomLeftBtn;
    public DuxButton bottomRightBtn;
    public View closeIv;
    public ImImageView closeIvIcon;
    public C0FXT enterParams;
    public boolean isGroupOwnerAIDouble;
    public ActionType mActionType;
    public IMUser mAiUser;
    public AIDoubleShowModel mAiUserModel;
    public Context mContext;
    public Conversation mConversation;
    public IMUser mCreatorUser;
    public LifecycleOwner mLifecycleOwner;
    public ImageView mangoColorBG;
    public View permissionSettingLayout;
    public ViewGroup redPacketContainer;
    public ImageView rightArrowIv;
    public View rootView;
    public final String PLACE_HOLDER = " ";
    public boolean isPermissionOpen = C233800oX.LIZ();

    @JvmStatic
    public static final AIDoubleHalfDialog newInstance(C0FXT c0fxt) {
        Companion.getClass();
        return C2247661CrR.LIZ(c0fxt);
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d187f;
    }

    public final C0FXT getEnterParams() {
        return this.enterParams;
    }

    public final ActionType getMActionType() {
        return this.mActionType;
    }

    public final IMUser getMAiUser() {
        return this.mAiUser;
    }

    public final AIDoubleShowModel getMAiUserModel() {
        return this.mAiUserModel;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final IMUser getMCreatorUser() {
        return this.mCreatorUser;
    }

    public final LifecycleOwner getMLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public final boolean isGroupOwnerAIDouble() {
        return this.isGroupOwnerAIDouble;
    }

    public final boolean isPermissionOpen() {
        return this.isPermissionOpen;
    }

    private final void setCloseIvClickListener() {
        View view = this.closeIv;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2608));
        }
    }

    private final void setRightArrowIvClickListener() {
        View view = this.permissionSettingLayout;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS84S0100000_48(this, 7));
        }
    }

    public final String getAIDoubleSecUid() {
        IMUser iMUser = this.mAiUser;
        if (iMUser != null) {
            return iMUser.getSecUid();
        }
        return null;
    }

    public final String getCreatorUid() {
        String uid;
        IMUser iMUser = this.mCreatorUser;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        return String.valueOf(uid);
    }

    private final void bindUserInfo() {
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final String getCreatorSecUid() {
        String botCreatorSecUId;
        AIDoubleShowModel aIDoubleShowModel = this.mAiUserModel;
        if (aIDoubleShowModel != null) {
            botCreatorSecUId = aIDoubleShowModel.getBotCreatorSecUId();
        } else {
            botCreatorSecUId = null;
        }
        if (String.valueOf(botCreatorSecUId).length() == 0) {
            IMUser iMUser = this.mCreatorUser;
            if (iMUser == null) {
                return null;
            }
            return iMUser.getSecUid();
        }
        return botCreatorSecUId;
    }

    public final boolean needUpdateAiCreatorUser() {
        String nickName;
        IMUser iMUser;
        IMUser iMUser2 = this.mCreatorUser;
        if (iMUser2 == null || (nickName = iMUser2.getNickName()) == null || nickName.length() == 0 || (iMUser = this.mCreatorUser) == null || iMUser.getAiFormatData() == null) {
            return true;
        }
        return false;
    }

    private final void bindChattingPageUserInfo() {
        UrlModel avatarSmall;
        String nickName;
        ImAvatarImageView imAvatarImageView = this.aiDoubleAvatarIv;
        if (imAvatarImageView != null) {
            imAvatarImageView.LJIIL(15.0f, 3.0f, true);
        }
        ImAvatarImageView imAvatarImageView2 = this.aiDoubleAvatarIv;
        IMUser iMUser = this.mAiUser;
        String signature = null;
        if (iMUser != null) {
            avatarSmall = iMUser.getAvatarSmall();
        } else {
            avatarSmall = null;
        }
        ImFrescoHelper.LIZ(imAvatarImageView2, avatarSmall, "ImFrescoHelper.bindAvatar1");
        IMUser iMUser2 = this.mCreatorUser;
        if (iMUser2 != null) {
            nickName = iMUser2.getNickName();
        } else {
            nickName = null;
        }
        setAIDoubleName(nickName);
        DmtTextView dmtTextView = this.aiDoubleDescTV;
        if (dmtTextView != null) {
            IMUser iMUser3 = this.mAiUser;
            if (iMUser3 != null) {
                signature = iMUser3.getSignature();
            }
            dmtTextView.setText(signature);
        }
    }

    private final void bindSettingPageUserInfo() {
        UrlModel botAvatarUrl;
        String nickName;
        ImAvatarImageView imAvatarImageView = this.aiDoubleAvatarIv;
        if (imAvatarImageView != null) {
            imAvatarImageView.LJIIL(15.0f, 3.0f, true);
        }
        ImAvatarImageView imAvatarImageView2 = this.aiDoubleAvatarIv;
        AIDoubleShowModel aIDoubleShowModel = this.mAiUserModel;
        String botDesc = null;
        if (aIDoubleShowModel != null) {
            botAvatarUrl = aIDoubleShowModel.getBotAvatarUrl();
        } else {
            botAvatarUrl = null;
        }
        ImFrescoHelper.LIZ(imAvatarImageView2, botAvatarUrl, "ImFrescoHelper.bindAvatar1");
        IMUser iMUser = this.mCreatorUser;
        if (iMUser != null) {
            nickName = iMUser.getNickName();
        } else {
            nickName = null;
        }
        setAIDoubleName(nickName);
        DmtTextView dmtTextView = this.aiDoubleDescTV;
        if (dmtTextView != null) {
            AIDoubleShowModel aIDoubleShowModel2 = this.mAiUserModel;
            if (aIDoubleShowModel2 != null) {
                botDesc = aIDoubleShowModel2.getBotDesc();
            }
            dmtTextView.setText(botDesc);
        }
    }

    private final void setBookAction() {
        DuxButton duxButton = this.bottomRightBtn;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 2607));
        }
        DuxButton duxButton2 = this.bottomRightBtn;
        if (duxButton2 != null) {
            duxButton2.setText("预约分身进群");
        }
        DuxButton duxButton3 = this.bottomRightBtn;
        if (duxButton3 != null) {
            ViewExtensionFunctionsKt.setMargin(duxButton3, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        DuxButton duxButton4 = this.bottomLeftBtn;
        if (duxButton4 != null) {
            duxButton4.setVisibility(8);
        }
    }

    private final void setViewClickListener() {
        setCloseIvClickListener();
        ActionType actionType = this.mActionType;
        if (actionType == null) {
            return;
        }
        switch (C0FXR.LIZ[actionType.ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                setRightArrowIvClickListener();
                break;
            case 3:
                View view = this.permissionSettingLayout;
                if (view != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
        }
    }

    public final void enterAIDoubleCreatorPage() {
        String str;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null) {
            str = c0fxt.LIZIZ;
        } else {
            str = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str);
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        String creatorUid = getCreatorUid();
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "enter_method", "click_ai_information");
        C1748700vUv.LJI(c1748700vUv, creatorUid, conversationLJII, null, false, null, null, null, bundle, null, 380);
    }

    public final String getAIDoubleUid() {
        Long lValueOf;
        AIDoubleShowModel aIDoubleShowModel = this.mAiUserModel;
        String uid = null;
        if (aIDoubleShowModel != null) {
            lValueOf = Long.valueOf(aIDoubleShowModel.getBotId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (strValueOf.length() == 0) {
            IMUser iMUser = this.mAiUser;
            if (iMUser != null) {
                uid = iMUser.getUid();
            }
            return String.valueOf(uid);
        }
        return strValueOf;
    }

    public final void mobCellClick() {
        String str;
        HashMap<String, String> map;
        ActionType actionType = this.mActionType;
        if (actionType == ActionType.MANAGE) {
            mobManageCellClick();
            return;
        }
        if (actionType != ActionType.GROUP_SETTING_INVITE) {
            C0FXT c0fxt = this.enterParams;
            if (c0fxt != null && (map = c0fxt.LJFF) != null) {
                str = map.get("should_mob");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "should_mob")) {
                return;
            }
        }
        mobGroupSettingInviteCellClick();
    }

    public final void postAirecommendListDismissEvent() {
        String str;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        C0FXT c0fxt = this.enterParams;
        String str2 = null;
        if (c0fxt != null && (map2 = c0fxt.LJFF) != null) {
            str = map2.get("should_dismiss");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "should_dismiss")) {
            IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "postAirecommendListDismissEvent", null);
            C0FXT c0fxt2 = this.enterParams;
            if (c0fxt2 != null && (map = c0fxt2.LJFF) != null) {
                str2 = map.get("source");
            }
            EventBus.getDefault().post(new C2247681CrT(str2));
        }
    }

    public final void reportBookIncentiveFinish() {
        String str;
        HashMap<String, String> map;
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null && (map = c0fxt.LJFF) != null) {
            str = map.get("source");
        } else {
            str = null;
        }
        if (this.mActionType == ActionType.BOOK && Intrinsics.areEqual(str, "main_task_panel")) {
            reportIncentiveTaskFinish();
        }
    }

    public final void updateAIInfo() {
        ActionType actionType = this.mActionType;
        if (actionType != null) {
            switch (C0FXR.LIZ[actionType.ordinal()]) {
                case 1:
                case 2:
                    bindSettingPageUserInfo();
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    bindChattingPageUserInfo();
                    break;
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mActionType illegal, mActionType = ");
        sb.append(this.mActionType);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    private final Object getAIDoubleTagSpan() {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        Intrinsics.checkNotNull(context);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_group_aidouble_dialog_tag);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Context context2 = this.mContext;
        Intrinsics.checkNotNull(context2);
        int iLJI = ZoomUtils.LJI(context2, 47);
        Context context3 = this.mContext;
        Intrinsics.checkNotNull(context3);
        int iLJI2 = ZoomUtils.LJI(context3, 21);
        Context context4 = this.mContext;
        Intrinsics.checkNotNull(context4);
        int iLJI3 = ZoomUtils.LJI(context4, 4);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        CenterImageSpan centerImageSpan = new CenterImageSpan(drawable);
        centerImageSpan.LIZ(iLJI, iLJI2);
        centerImageSpan.c = iLJI3;
        centerImageSpan.d = iLJI3;
        WeakReference<Drawable> weakReference = centerImageSpan.e;
        if (weakReference != null) {
            weakReference.clear();
        }
        return centerImageSpan;
    }

    private final void initActionView() {
        adjustActionType();
        ActionType actionType = this.mActionType;
        if (actionType != null) {
            switch (C0FXR.LIZ[actionType.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    setInviteAction();
                    break;
                case 2:
                    setManageAction();
                    break;
                case 3:
                    setLookAction();
                    break;
                case 4:
                    setBookAction();
                    break;
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mActionType illegal, mActionType = ");
        sb.append(this.mActionType);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    private final void mobGroupSettingInviteCellClick() {
        String str;
        String nickName;
        HashMap<String, String> map;
        String str2;
        HashMap<String, String> map2;
        HashMap map3 = new HashMap();
        C0FXT c0fxt = this.enterParams;
        String str3 = "";
        if (c0fxt == null || (map2 = c0fxt.LJFF) == null || (str = map2.get("enter_from")) == null) {
            str = "";
        }
        map3.put("enter_from", str);
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (map = c0fxt2.LJFF) != null && (str2 = map.get("enter_method")) != null) {
            str3 = str2;
        }
        map3.put("enter_method", str3);
        IMUser iMUser = this.mAiUser;
        String str4 = null;
        if (iMUser != null) {
            nickName = iMUser.getNickName();
        } else {
            nickName = null;
        }
        String strValueOf = String.valueOf(nickName);
        String aIDoubleUid = getAIDoubleUid();
        String creatorUid = getCreatorUid();
        map3.put("ai_name", strValueOf);
        map3.put("ai_user_id", aIDoubleUid);
        map3.put("format_owner_id", creatorUid);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt3 = this.enterParams;
        if (c0fxt3 != null) {
            str4 = c0fxt3.LIZIZ;
        }
        C1722940upN.LIZJ(c20433414qfLIZ.LJII(str4), "group_invite_ai_role_list_click", map3);
    }

    private final void mobManageCellClick() {
        String str;
        String str2;
        String botNickName;
        HashMap<String, String> map;
        HashMap map2 = new HashMap();
        C0FXT c0fxt = this.enterParams;
        String str3 = "";
        if (c0fxt == null || (map = c0fxt.LJFF) == null || (str = map.get("enter_from")) == null) {
            str = "";
        }
        map2.put("enter_from", str);
        AIDoubleShowModel aIDoubleShowModel = this.mAiUserModel;
        if (aIDoubleShowModel != null && (botNickName = aIDoubleShowModel.getBotNickName()) != null) {
            str3 = botNickName;
        }
        String aIDoubleUid = getAIDoubleUid();
        String creatorUid = getCreatorUid();
        map2.put("ai_name", str3);
        map2.put("ai_user_id", aIDoubleUid);
        map2.put("format_owner_id", creatorUid);
        map2.put("click_type", "manage");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null) {
            str2 = c0fxt2.LIZIZ;
        } else {
            str2 = null;
        }
        C1722940upN.LIZIZ(c20433414qfLIZ.LJII(str2), "group_ai_role_list_click", map2);
    }

    private final void reportIncentiveTaskFinish() {
        final String str;
        String str2;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        C0FXT c0fxt = this.enterParams;
        String str3 = null;
        if (c0fxt != null && (map3 = c0fxt.LJFF) != null) {
            str = map3.get("task_token");
        } else {
            str = null;
        }
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (map2 = c0fxt2.LJFF) != null) {
            str2 = map2.get("task_id");
        } else {
            str2 = null;
        }
        C0FXT c0fxt3 = this.enterParams;
        if (c0fxt3 != null && (map = c0fxt3.LJFF) != null) {
            str3 = map.get("task_group");
        }
        PlatformAbility.LIZIZ.getUg().LJII(str2, str3, str, new InterfaceC1120380f9V() { // from class: X.14So
            @Override // X.InterfaceC1120380f9V
            public final void LIZIZ(boolean z, Integer num, String str4) {
            }

            @Override // X.InterfaceC1120380f9V
            public final void LIZ(Integer num, List list, boolean z) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report token = ");
                sb.append(str);
                sb.append(", result = ");
                sb.append(z);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setInviteAction() {
        /*
            r4 = this;
            com.bytedance.dux.button.DuxButton r2 = r4.bottomRightBtn
            if (r2 == 0) goto Le
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2609(0xa31, float:3.656E-42)
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        Le:
            com.ss.android.ugc.aweme.im.group.api.ability.ActionType r1 = r4.mActionType
            com.ss.android.ugc.aweme.im.group.api.ability.ActionType r0 = com.ss.android.ugc.aweme.im.group.api.ability.ActionType.CHAT_INVITE
            if (r1 != r0) goto L5b
            X.0FXT r0 = r4.enterParams
            if (r0 == 0) goto L59
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r0.LJFF
            if (r1 == 0) goto L59
            java.lang.String r0 = "source"
            java.lang.Object r1 = r1.get(r0)
        L22:
            java.lang.String r0 = "incentive_task_panel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5b
            java.lang.String r1 = "添加进群并与分身互动"
        L2c:
            com.bytedance.dux.button.DuxButton r0 = r4.bottomRightBtn
            if (r0 == 0) goto L33
            r0.setText(r1)
        L33:
            com.bytedance.dux.button.DuxButton r3 = r4.bottomRightBtn
            if (r3 == 0) goto L4f
            r0 = 16
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1
            float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 0
            com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt.setMargin(r3, r0, r0, r1, r0)
        L4f:
            com.bytedance.dux.button.DuxButton r1 = r4.bottomLeftBtn
            if (r1 == 0) goto L58
            r0 = 8
            r1.setVisibility(r0)
        L58:
            return
        L59:
            r1 = 0
            goto L22
        L5b:
            java.lang.String r1 = "添加进群"
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog.setInviteAction():void");
    }

    public final void inviteAiDouble2Group() {
        String str;
        String str2;
        long conversationShortId;
        String str3;
        final C1744320vNr c1744320vNr = new C1744320vNr();
        c1744320vNr.LIZIZ = System.currentTimeMillis();
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null) {
            boolean z = this.isPermissionOpen;
            IRequestListener2<List<? extends ChatBot>> iRequestListener2 = new IRequestListener2<List<? extends ChatBot>>() { // from class: X.1CrM
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "inviteAiDouble2Group onSuccess", null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    String conversationId;
                    String conversationId2;
                    Integer numValueOf;
                    String checkMsg;
                    String checkMsg2;
                    CheckMsgInfo checkMsgInfo;
                    String string;
                    String statusMsg;
                    c1744320vNr.LIZ();
                    Boolean boolValueOf = Boolean.valueOf(this.isPermissionOpen());
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.getAIDoubleUid());
                    Conversation mConversation = this.getMConversation();
                    if (mConversation == null || (conversationId = mConversation.getConversationId()) == null) {
                        conversationId = "";
                    }
                    HashMap mapLIZIZ = AIDoubleManageUtils.LIZIZ(longOrNull, conversationId, "add_bot", boolValueOf);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" inviteAiDouble2Group onFailure, cid = ");
                    Conversation mConversation2 = this.getMConversation();
                    Integer statusCode = null;
                    if (mConversation2 != null) {
                        conversationId2 = mConversation2.getConversationId();
                    } else {
                        conversationId2 = null;
                    }
                    sb.append(conversationId2);
                    sb.append(", error = ");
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
                    if (iMError == null) {
                        checkMsg2 = null;
                    } else {
                        try {
                            checkMsg2 = iMError.getCheckMsg();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoubleHalfDialog$inviteAiDouble2Group$1$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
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
                    AIDoubleHalfDialog aIDoubleHalfDialog = this;
                    aIDoubleHalfDialog.mobGroupAiRoleInvite(aIDoubleHalfDialog.isPermissionOpen(), false);
                    this.dismissAllowingStateLoss();
                    this.postAirecommendListDismissEvent();
                }

                /* JADX WARN: Removed duplicated region for block: B:38:0x00dd A[PHI: r1
                  0x00dd: PHI (r1v6 boolean) = (r1v5 boolean), (r1v5 boolean), (r1v5 boolean), (r1v10 boolean) binds: [B:23:0x0074, B:25:0x007a, B:27:0x0082, B:37:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccessWithInfo(java.util.List<? extends com.bytedance.im.core.model.ChatBot> r20, com.bytedance.im.core.model.IMError r21) {
                    /*
                        Method dump skipped, instructions count: 314
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2247611CrM.onSuccessWithInfo(java.lang.Object, com.bytedance.im.core.model.IMError):void");
                }
            };
            long botId = c0fxt.LIZ.getBotId();
            if (z) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            HashMap map = new HashMap();
            map.put("a:bot_perm", str);
            HashMap<String, String> map2 = c0fxt.LJFF;
            String str4 = "default";
            if (map2 == null || (str2 = map2.get("enter_from")) == null) {
                str2 = "default";
            }
            map.put("a:enter_from", str2);
            HashMap<String, String> map3 = c0fxt.LJFF;
            if (map3 != null && (str3 = map3.get("enter_method")) != null) {
                str4 = str3;
            }
            map.put("a:enter_method", str4);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c0fxt.LIZIZ);
            if (conversationLJII != null) {
                conversationShortId = conversationLJII.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            C398040FcN.LIZ(c0fxt.LIZIZ, Long.valueOf(conversationShortId), CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(botId)), iRequestListener2, map);
        }
    }

    public final void openShareSelectDialog() {
        IMUser iMUser = this.mAiUser;
        if (iMUser != null) {
            ShareUserContent shareUserContentObtainAIContent = ShareUserContent.obtainAIContent(iMUser);
            SharePackage sharePackageLIZ = C0MPM.LIZ("user");
            sharePackageLIZ.getExtras().putSerializable("share_cur_content", shareUserContentObtainAIContent);
            sharePackageLIZ.getExtras().putString("enter_method", "click_share_button_friends");
            Context activity = getActivity();
            if (activity == null) {
                activity = ActivityStack.getTopActivity();
            }
            if (activity != null) {
                IIMInternalService.Companion.getClass();
                C1844710xzm.LIZ().getContactSelectPanelService().enterChooseContactForNormalShare(activity, sharePackageLIZ, null, MapsKt__MapsKt.emptyMap(), null);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_AI, "openShareSelectDialog user is null");
    }

    public final void removeAiDoubleFromGroup() {
        long conversationShortId;
        final C1744320vNr c1744320vNr = new C1744320vNr();
        c1744320vNr.LIZIZ = System.currentTimeMillis();
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null) {
            IRequestListener2<List<? extends ChatBot>> iRequestListener2 = new IRequestListener2<List<? extends ChatBot>>() { // from class: X.1CrN
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "removeAidouble onSuccess", null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    String conversationId;
                    String conversationId2;
                    Integer numValueOf;
                    String checkMsg;
                    String checkMsg2;
                    CheckMsgInfo checkMsgInfo;
                    String string;
                    String statusMsg;
                    c1744320vNr.LIZ();
                    Boolean boolValueOf = Boolean.valueOf(this.isPermissionOpen());
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.getAIDoubleUid());
                    Conversation mConversation = this.getMConversation();
                    if (mConversation == null || (conversationId = mConversation.getConversationId()) == null) {
                        conversationId = "";
                    }
                    HashMap mapLIZIZ = AIDoubleManageUtils.LIZIZ(longOrNull, conversationId, "remove_bot", boolValueOf);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeAidouble onFailure,cid = ");
                    Conversation mConversation2 = this.getMConversation();
                    Integer statusCode = null;
                    if (mConversation2 != null) {
                        conversationId2 = mConversation2.getConversationId();
                    } else {
                        conversationId2 = null;
                    }
                    sb.append(conversationId2);
                    sb.append(", error = ");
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
                    if (iMError == null) {
                        checkMsg2 = null;
                    } else {
                        try {
                            checkMsg2 = iMError.getCheckMsg();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoubleHalfDialog$removeAiDoubleFromGroup$1$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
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
                public final void onSuccessWithInfo(List<? extends ChatBot> list, IMError iMError) {
                    String conversationId;
                    String checkMsg;
                    CheckMsgInfo checkMsgInfo;
                    C0FXU c0fxu;
                    Integer num;
                    Integer statusCode;
                    c1744320vNr.LIZ();
                    Boolean boolValueOf = Boolean.valueOf(this.isPermissionOpen());
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.getAIDoubleUid());
                    Conversation mConversation = this.getMConversation();
                    if (mConversation == null || (conversationId = mConversation.getConversationId()) == null) {
                        conversationId = "";
                    }
                    String string = null;
                    c1744320vNr.LIZIZ(null, AIDoubleManageUtils.LIZIZ(longOrNull, conversationId, "remove_bot", boolValueOf), true);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "removeAidouble onSuccessWithInfo", null);
                    if (iMError == null) {
                        checkMsg = null;
                    } else {
                        try {
                            checkMsg = iMError.getCheckMsg();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoubleHalfDialog$removeAiDoubleFromGroup$1$1", "onSuccessWithInfo", "java/lang/Exception", ProfileManager.VERSION);
                            checkMsgInfo = null;
                        }
                    }
                    checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg);
                    if (iMError == null || checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                        this.dismissAllowingStateLoss();
                    } else {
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
                        if (mContext2 != null) {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, mContext2, string, null, null, 0, false, null, false, 252, null);
                        }
                        this.dismissAllowingStateLoss();
                    }
                    C0FXT enterParams = this.getEnterParams();
                    if (enterParams != null && (c0fxu = enterParams.LJ) != null) {
                        C0FXT enterParams2 = this.getEnterParams();
                        if (enterParams2 != null && (num = enterParams2.LIZLLL) != null) {
                            num.intValue();
                        }
                        AIDoubleShowModel mAiUserModel = this.getMAiUserModel();
                        Intrinsics.checkNotNull(mAiUserModel);
                        c0fxu.LIZ(mAiUserModel);
                    }
                }
            };
            long botId = c0fxt.LIZ.getBotId();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c0fxt.LIZIZ);
            if (conversationLJII != null) {
                conversationShortId = conversationLJII.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            C398040FcN.LIZIZ(c0fxt.LIZIZ, Long.valueOf(conversationShortId), CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(botId)), iRequestListener2);
        }
    }

    public final void reportInviteIncentiveTaskFinish() {
        String str;
        String str2;
        String str3;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportInviteIncentiveTaskFinish, source = ");
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null && (map3 = c0fxt.LJFF) != null) {
            str = map3.get("source");
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (map2 = c0fxt2.LJFF) != null) {
            str2 = map2.get("source");
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "main_task_panel")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real reportInviteIncentiveTaskFinish, source = ");
            C0FXT c0fxt3 = this.enterParams;
            if (c0fxt3 != null && (map = c0fxt3.LJFF) != null) {
                str3 = map.get("source");
            } else {
                str3 = null;
            }
            sb2.append(str3);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            reportIncentiveTaskFinish();
        }
    }

    public final void updateCreateInfo() {
        String nickName;
        IMUser iMUser = this.mCreatorUser;
        if (iMUser == null || (nickName = iMUser.getNickName()) == null) {
            nickName = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("由 @");
        sb.append(nickName);
        sb.append(" 创建");
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.1CrS
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.a.enterAIDoubleCreatorPage();
                AIDoubleHalfDialog.mobGroupAiRoleManage$default(this.a, "view_profile", null, 2, null);
                this.a.dismissAllowingStateLoss();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                Context mContext = this.a.getMContext();
                if (mContext != null) {
                    if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mContext, R.color.__res_0x7f0611ad);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mContext, R.color.__res_0x7f0611af);
                    }
                    ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
                ds.setUnderlineText(false);
            }
        }, 2, nickName.length() + 2 + 1, 33);
        DmtTextView dmtTextView = this.aiDoubleCreator;
        if (dmtTextView != null) {
            dmtTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
        DmtTextView dmtTextView2 = this.aiDoubleCreator;
        if (dmtTextView2 != null) {
            dmtTextView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private final void setLookAction() {
        boolean z;
        C18C8 c18c8 = (C18C8) SettingsManager.getInstance().getValueSafely("im_ai_double_panel_config", C18C8.class, C18C9.LIZ);
        if (c18c8 != null && c18c8.LIZLLL() == 1) {
            z = true;
        } else {
            z = false;
        }
        String string = null;
        if (z) {
            DuxButton duxButton = this.bottomLeftBtn;
            if (duxButton != null) {
                Context context = this.mContext;
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11491d);
                }
                duxButton.setText(string);
            }
            DuxButton duxButton2 = this.bottomLeftBtn;
            if (duxButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 2610));
            }
            DuxButton duxButton3 = this.bottomRightBtn;
            if (duxButton3 != null) {
                ViewExtensionFunctionsKt.setMargin(duxButton3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
        } else {
            DuxButton duxButton4 = this.bottomRightBtn;
            if (duxButton4 != null) {
                ViewExtensionFunctionsKt.setMargin(duxButton4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
            DuxButton duxButton5 = this.bottomLeftBtn;
            if (duxButton5 != null) {
                duxButton5.setVisibility(8);
            }
            IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "disable share, cause AIDoubleManageUtils.enableShareAiDouble2Other() = false", null);
        }
        View view = this.permissionSettingLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        DuxButton duxButton6 = this.bottomRightBtn;
        if (duxButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton6, new ACListenerS40S0100000_2(this, 2611));
        }
    }

    private final void setManageAction() {
        String str;
        boolean z;
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null) {
            str = c0fxt.LIZIZ;
        } else {
            str = null;
        }
        long jLIZLLL = C568800MCl.LIZLLL();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if ((((Boolean) ABIMAIRemoveOptSetting.LIZ.getValue()).booleanValue() && ConversationExtKt.LLJJ(conversationLJII)) || Intrinsics.areEqual(ConversationExtKt.LJJJJZ(conversationLJII), String.valueOf(jLIZLLL))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DuxButton duxButton = this.bottomLeftBtn;
            if (duxButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 2612));
            }
            DuxButton duxButton2 = this.bottomLeftBtn;
            if (duxButton2 != null) {
                duxButton2.setText("移除");
            }
            DuxButton duxButton3 = this.bottomRightBtn;
            if (duxButton3 != null) {
                ViewExtensionFunctionsKt.setMargin(duxButton3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
            View view = this.permissionSettingLayout;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            DuxButton duxButton4 = this.bottomRightBtn;
            if (duxButton4 != null) {
                ViewExtensionFunctionsKt.setMargin(duxButton4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
            DuxButton duxButton5 = this.bottomLeftBtn;
            if (duxButton5 != null) {
                duxButton5.setVisibility(8);
            }
            View view2 = this.permissionSettingLayout;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        DuxButton duxButton6 = this.bottomRightBtn;
        if (duxButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton6, new ACListenerS40S0100000_2(this, 2613));
        }
    }

    public final void afterInviteFinish() {
        String str;
        String str2;
        String str3;
        String str4;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String str5;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        if (this.mActionType == ActionType.CHAT_INVITE) {
            C0FXT c0fxt = this.enterParams;
            if (c0fxt != null && (map4 = c0fxt.LJFF) != null) {
                str = map4.get("source");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "incentive_task_panel")) {
                C0FXT c0fxt2 = this.enterParams;
                if (c0fxt2 != null) {
                    str2 = c0fxt2.LIZIZ;
                } else {
                    str2 = null;
                }
                String strValueOf = String.valueOf(str2);
                C0FXT c0fxt3 = this.enterParams;
                String str6 = "";
                if (c0fxt3 == null || (map3 = c0fxt3.LJFF) == null || (str3 = map3.get("source")) == null) {
                    str3 = "";
                }
                C0FXT c0fxt4 = this.enterParams;
                if (c0fxt4 != null && (map2 = c0fxt4.LJFF) != null && (str5 = map2.get(MiPushMessage.KEY_CONTENT)) != null) {
                    str6 = str5;
                }
                C0FXT c0fxt5 = this.enterParams;
                if (c0fxt5 != null && (map = c0fxt5.LJFF) != null) {
                    str4 = map.get("is_from_recommend_dialog");
                } else {
                    str4 = null;
                }
                if (Intrinsics.areEqual(str4, "is_from_recommend_dialog")) {
                    HashMap map5 = new HashMap();
                    if (str6.length() > 0) {
                        map5.put(MiPushMessage.KEY_CONTENT, str6);
                    }
                    IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "real jump to mention ai panel", null);
                    AIDoubleManageUtils.LJFF(str3, strValueOf, map5);
                    return;
                }
                String aIDoubleUid = getAIDoubleUid();
                IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "real jump to mention input", null);
                AIDoubleManageUtils.LJIIIIZZ(aIDoubleUid, str6, strValueOf, str3);
            }
        }
    }

    public final void bookAiDouble2Group() {
        String str;
        long botId;
        int i;
        AIDoubleShowModel aIDoubleShowModel;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null) {
            str = c0fxt.LIZIZ;
        } else {
            str = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str);
        if (conversationLJII == null) {
            return;
        }
        long conversationShortId = conversationLJII.getConversationShortId();
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (aIDoubleShowModel = c0fxt2.LIZ) != null) {
            botId = aIDoubleShowModel.getBotId();
        } else {
            botId = 0;
        }
        boolean z = this.isPermissionOpen;
        ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 143);
        C1744320vNr c1744320vNr = new C1744320vNr();
        HashMap mapLIZIZ = AIDoubleManageUtils.LIZIZ(Long.valueOf(botId), String.valueOf(conversationShortId), "book_bot", Boolean.valueOf(z));
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        try {
            c1744320vNr.LIZIZ = System.currentTimeMillis();
            JoinApi joinApi = C1836790xn0.LIZ;
            C1836790xn0.LIZ.groupBookAIDoubleBot(new C408080FsZ(Long.valueOf(conversationShortId), Long.valueOf(botId), Integer.valueOf(i))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS267S0300000_44(c1744320vNr, (C1744320vNr) aLambdaS928S0100000_44, (Function1<? super GroupBookAIDoubleResponse, Unit>) mapLIZIZ, (HashMap<String, String>) 14), 28), new AConsumerS135S0100000_48((Function1) new ALambdaS267S0300000_44((Function1) aLambdaS928S0100000_44, (Function1<? super GroupBookAIDoubleResponse, Unit>) c1744320vNr, (C1744320vNr) mapLIZIZ, (HashMap<String, String>) 15), 28));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.aid1", "boo5aidou6gr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void enterChatRoomDetail() {
        String str;
        String str2;
        String str3;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        C0FXT c0fxt = this.enterParams;
        if (c0fxt != null && (str = c0fxt.LIZIZ) != null) {
            if (c0fxt != null && (map2 = c0fxt.LJFF) != null) {
                str2 = map2.get("source");
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, "chat_setting")) {
                C0FXT c0fxt2 = this.enterParams;
                if (c0fxt2 != null && (map = c0fxt2.LJFF) != null) {
                    str3 = map.get("source");
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, "plus_panel")) {
                    return;
                }
            }
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                if (activity instanceof GroupInviteAIDoubleListActivity) {
                    ((AmeSSActivity) activity).finish();
                }
                if (activity instanceof GroupAddedAiDoubleActivity) {
                    ((AmeSSActivity) activity).finish();
                }
                if (activity instanceof GroupAIManageActivity) {
                    ((AmeSSActivity) activity).finish();
                }
                if (activity instanceof GroupChatProfileActivity2) {
                    ((AmeSSActivity) activity).finish();
                }
            }
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = str;
            C1754270vdu.LIZIZ().LJJLIIIJJI(this.mContext, c0lkr.LIZ(), null);
        }
    }

    public final boolean needUpdateAiUser() {
        IMUser iMUser;
        String nickName;
        IMUser iMUser2;
        String signature;
        Long lValueOf;
        IMUser iMUser3 = this.mAiUser;
        if (iMUser3 == null || iMUser3.getAvatarSmall() == null || (iMUser = this.mAiUser) == null || (nickName = iMUser.getNickName()) == null || nickName.length() == 0 || (iMUser2 = this.mAiUser) == null || (signature = iMUser2.getSignature()) == null || signature.length() == 0) {
            return true;
        }
        IMUser iMUser4 = this.mAiUser;
        if (iMUser4 != null) {
            lValueOf = Long.valueOf(iMUser4.getLocalCreateDataTime());
        } else {
            lValueOf = null;
        }
        long serverTime = 0;
        if (lValueOf != null && lValueOf.longValue() != 0) {
            serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime() - lValueOf.longValue();
        }
        if (serverTime > SettingsManager.getInstance().getIntValue("im_ai_panel_user_interval", 300) * 1000) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needUpdateAiUser = true, lastRequestTime=");
            sb.append(lValueOf);
            sb.append(", timeInterval = ");
            sb.append(serverTime);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return true;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_AI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("already have data, lastRequestTime=");
        sb2.append(lValueOf);
        sb2.append(", cant request");
        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return false;
    }

    public final void openFormatSingleChatOrCreatorDetail() throws JSONException, UnsupportedEncodingException {
        boolean zIsShow;
        String str;
        String str2;
        FormatData formatData;
        String str3;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        FormatData aiFormatData;
        IMUser iMUser = this.mCreatorUser;
        if (iMUser != null && (aiFormatData = iMUser.getAiFormatData()) != null) {
            zIsShow = aiFormatData.isShow();
        } else {
            zIsShow = false;
        }
        if (zIsShow) {
            if (C1754270vdu.LJ().isSingleFormatAdaptEnable()) {
                C0FXT c0fxt = this.enterParams;
                String str4 = "";
                if (c0fxt == null || (map2 = c0fxt.LJFF) == null || (str = map2.get("enter_from")) == null) {
                    str = "";
                }
                C0FXT c0fxt2 = this.enterParams;
                if (c0fxt2 == null || (map = c0fxt2.LJFF) == null || (str2 = map.get("enter_method")) == null) {
                    str2 = "";
                }
                IMUser iMUser2 = this.mCreatorUser;
                if (iMUser2 != null) {
                    formatData = iMUser2.getAiFormatData();
                } else {
                    formatData = null;
                }
                Intrinsics.checkNotNull(formatData);
                C0FXT c0fxt3 = this.enterParams;
                if (c0fxt3 != null && (str3 = c0fxt3.LIZIZ) != null) {
                    str4 = str3;
                }
                Intrinsics.checkNotNullParameter(formatData, "formatData");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("conversation_id", str4);
                String strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://webcast_format?format_id=");
                sb.append(formatData.getFormatId());
                sb.append("&im_bot_id=");
                sb.append(formatData.getBotId());
                sb.append("&enter_from=");
                sb.append(str);
                sb.append("&enter_method=");
                sb.append(str2);
                sb.append("&action_type=");
                sb.append("click_ai_information");
                sb.append("&log_extra=");
                sb.append(strEncode);
                C1726060uuP.LIZIZ(StringBuilderCache.release(sb), "aidouble_format_space");
                mobGroupAiRoleManage$default(this, "enter_chat", null, 2, null);
                return;
            }
            Context context = this.mContext;
            if (context == null) {
                return;
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "暂不支持该能力，请前往抖音使用", null, null, 0, false, null, false, 252, null);
            return;
        }
        enterAIDoubleCreatorPage();
        mobGroupAiRoleManage$default(this, "enter_homepage", null, 2, null);
    }

    public final void setBottomBottonText() {
        FormatData aiFormatData;
        C18C8 c18c8;
        String str;
        HashMap<String, String> map;
        String str2;
        HashMap<String, String> map2;
        ActionType actionType = this.mActionType;
        if (actionType == ActionType.LOOK || actionType == ActionType.MANAGE) {
            IMUser iMUser = this.mCreatorUser;
            String string = null;
            if (iMUser != null && (aiFormatData = iMUser.getAiFormatData()) != null && aiFormatData.isShow() && (c18c8 = (C18C8) SettingsManager.getInstance().getValueSafely("im_ai_double_panel_config", C18C8.class, C18C9.LIZ)) != null && c18c8.LIZ() == 1) {
                DuxButton duxButton = this.bottomRightBtn;
                if (duxButton != null) {
                    Context context = this.mContext;
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f1141e9);
                    }
                    duxButton.setText(string);
                }
                C0FXT c0fxt = this.enterParams;
                String str3 = "";
                if (c0fxt == null || (map2 = c0fxt.LJFF) == null || (str = map2.get("enter_from")) == null) {
                    str = "";
                }
                C0FXT c0fxt2 = this.enterParams;
                if (c0fxt2 != null && (map = c0fxt2.LJFF) != null && (str2 = map.get("enter_method")) != null) {
                    str3 = str2;
                }
                mobFormatEntranceShow(str, str3);
                return;
            }
            DuxButton duxButton2 = this.bottomRightBtn;
            if (duxButton2 == null) {
                return;
            }
            Context context2 = this.mContext;
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f114ae7);
            }
            duxButton2.setText(string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void adjustActionType() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog.adjustActionType():void");
    }

    public final void setEnterParams(C0FXT c0fxt) {
        this.enterParams = c0fxt;
    }

    public final void setGroupOwnerAIDouble(boolean z) {
        this.isGroupOwnerAIDouble = z;
    }

    public final void setMActionType(ActionType actionType) {
        this.mActionType = actionType;
    }

    public final void setMAiUser(IMUser iMUser) {
        this.mAiUser = iMUser;
    }

    public final void setMAiUserModel(AIDoubleShowModel aIDoubleShowModel) {
        this.mAiUserModel = aIDoubleShowModel;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setMCreatorUser(IMUser iMUser) {
        this.mCreatorUser = iMUser;
    }

    public final void setMLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.mLifecycleOwner = lifecycleOwner;
    }

    @Override // X.InterfaceC2247651CrQ
    public void setPermission(boolean z) {
        this.isPermissionOpen = z;
    }

    public final void setPermissionOpen(boolean z) {
        this.isPermissionOpen = z;
    }

    private final void setAIDoubleName(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) String.valueOf(str)).append((CharSequence) this.PLACE_HOLDER);
        int length = spannableStringBuilder.length() - 1;
        spannableStringBuilder.setSpan(getAIDoubleTagSpan(), length, this.PLACE_HOLDER.length() + length, 33);
        DmtTextView dmtTextView = this.aiDoubleName;
        if (dmtTextView != null) {
            dmtTextView.setText(spannableStringBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        LifecycleOwner lifecycleOwnerLIZJ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.k5i);
        this.closeIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cjk);
        this.closeIvIcon = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dx6);
        this.aiDoubleAvatarIv = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.acu);
        this.aiDoubleName = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ac1);
        this.aiDoubleCreator = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.acv);
        this.aiDoubleDescTV = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.acw);
        this.rightArrowIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.right_arrow_iv);
        this.permissionSettingLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.j_q_res_0x7f0a45e3);
        this.bottomRightBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b_d);
        this.bottomLeftBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b8__res_0x7f0a127f);
        this.redPacketContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vs2);
        this.mangoColorBG = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qg9);
        Context contextRequireContext = requireContext();
        this.mContext = contextRequireContext;
        if (contextRequireContext != null) {
            lifecycleOwnerLIZJ = C0FXG.LIZJ(contextRequireContext);
        } else {
            lifecycleOwnerLIZJ = null;
        }
        Intrinsics.checkNotNull(lifecycleOwnerLIZJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        this.mLifecycleOwner = lifecycleOwnerLIZJ;
        bindUserInfo();
        initActionView();
        setViewClickListener();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog$bindUserInfo$1", f = "AIDoubleHalfDialog.kt", i = {0, 1, 2, 3, 4, 4, 5}, l = {183, 188, 193, 198, 206, 207}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", "$this$launch", "creatorUserJob", "$this$launch"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog$bindUserInfo$1, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AIDoubleHalfDialog.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c9 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0156 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01b7 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 474
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void mobGroupAiRoleBook(boolean z) {
        String str;
        String nickName;
        Object obj;
        String str2;
        String str3;
        String strLJJJI;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        HashMap<String, String> map;
        String str4;
        HashMap<String, String> map2;
        HashMap map3 = new HashMap();
        C0FXT c0fxt = this.enterParams;
        String str5 = "";
        if (c0fxt == null || (map2 = c0fxt.LJFF) == null || (str = map2.get("enter_from")) == null) {
            str = "";
        }
        map3.put("enter_from", str);
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (map = c0fxt2.LJFF) != null && (str4 = map.get("enter_method")) != null) {
            str5 = str4;
        }
        map3.put("enter_method", str5);
        IMUser iMUser = this.mAiUser;
        String conversationId = null;
        if (iMUser != null) {
            nickName = iMUser.getNickName();
        } else {
            nickName = null;
        }
        map3.put("ai_name", String.valueOf(nickName));
        map3.put("ai_user_id", getAIDoubleUid());
        map3.put("format_owner_id", getCreatorUid());
        boolean z2 = this.isPermissionOpen;
        String str6 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map3.put("if_allow_msg_first", obj);
        if (z) {
            str2 = "success";
        } else {
            str2 = "failure";
        }
        map3.put("invite_status", str2);
        if (!this.isPermissionOpen) {
            str6 = "0";
        }
        map3.put("if_allow_msg_first", str6);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt3 = this.enterParams;
        if (c0fxt3 != null) {
            str3 = c0fxt3.LIZIZ;
        } else {
            str3 = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str3);
        if (conversationLJII != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        } else {
            strLJJJI = null;
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
        c1849320y7DLJI.LJJIFFI("group_category", strLJJJI);
        c1849320y7DLJI.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7DLJI.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7DLJI.LJJIFFI("enter_from", (String) map3.get("enter_from"));
        c1849320y7DLJI.LJJIFFI("enter_method", (String) map3.get("enter_method"));
        c1849320y7DLJI.LJJIFFI("ai_name", (String) map3.get("ai_name"));
        c1849320y7DLJI.LJJIFFI("ai_user_id", (String) map3.get("ai_user_id"));
        c1849320y7DLJI.LJJIFFI("format_owner_id", (String) map3.get("format_owner_id"));
        c1849320y7DLJI.LJJIFFI("if_allow_msg_first", (String) map3.get("if_allow_msg_first"));
        c1849320y7DLJI.LJJIFFI("invite_status", (String) map3.get("invite_status"));
        platformAbility.getMobEvent().onEventV3("group_ai_role_booking", c1849320y7DLJI.builder());
    }

    private final void mobGroupAiRoleManage(String str, Boolean bool) {
        String str2;
        String nickName;
        String str3;
        HashMap<String, String> map;
        String str4;
        HashMap<String, String> map2;
        HashMap map3 = new HashMap();
        C0FXT c0fxt = this.enterParams;
        String str5 = "";
        if (c0fxt == null || (map2 = c0fxt.LJFF) == null || (str2 = map2.get("enter_from")) == null) {
            str2 = "";
        }
        map3.put("enter_from", str2);
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (map = c0fxt2.LJFF) != null && (str4 = map.get("enter_method")) != null) {
            str5 = str4;
        }
        map3.put("enter_method", str5);
        IMUser iMUser = this.mAiUser;
        String str6 = null;
        if (iMUser != null) {
            nickName = iMUser.getNickName();
        } else {
            nickName = null;
        }
        String strValueOf = String.valueOf(nickName);
        String aIDoubleUid = getAIDoubleUid();
        String creatorUid = getCreatorUid();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map3.put("ai_name", strValueOf);
        map3.put("ai_user_id", aIDoubleUid);
        map3.put("format_owner_id", creatorUid);
        map3.put("click_type", str);
        if (bool != null) {
            map3.put("if_allow_msg_first", str3);
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt3 = this.enterParams;
        if (c0fxt3 != null) {
            str6 = c0fxt3.LIZIZ;
        }
        C1722940upN.LIZ(c20433414qfLIZ.LJII(str6), map3);
    }

    private final void mobFormatEntranceShow(String str, String str2) {
        String str3;
        String aiDoubleAscriptionSecUid;
        String str4;
        FormatData aiFormatData;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt = this.enterParams;
        Long lValueOf = null;
        if (c0fxt != null) {
            str3 = c0fxt.LIZIZ;
        } else {
            str3 = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str3);
        IMUser iMUser = this.mAiUser;
        if (iMUser != null) {
            aiDoubleAscriptionSecUid = iMUser.getAiDoubleAscriptionSecUid();
        } else {
            aiDoubleAscriptionSecUid = null;
        }
        this.isGroupOwnerAIDouble = Intrinsics.areEqual(aiDoubleAscriptionSecUid, ConversationExtKt.LJJJJZI(conversationLJII));
        HashMap map = new HashMap();
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null) {
            str4 = c0fxt2.LIZIZ;
        } else {
            str4 = null;
        }
        map.put("conversation_id", String.valueOf(str4));
        map.put("enter_from", str);
        map.put("enter_method", str2);
        map.put("format_owner_id", getCreatorUid());
        IMUser iMUser2 = this.mCreatorUser;
        if (iMUser2 != null && (aiFormatData = iMUser2.getAiFormatData()) != null) {
            lValueOf = Long.valueOf(aiFormatData.getFormatId());
        }
        map.put("format_id", String.valueOf(lValueOf));
        map.put("format_digital_human_id", getAIDoubleUid());
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", (String) map.get("enter_from"));
        c1849320y7DLJI.LJJIFFI("enter_method", (String) map.get("enter_method"));
        c1849320y7DLJI.LJJIFFI("format_id", (String) map.get("format_id"));
        c1849320y7DLJI.LJJIFFI("format_owner_id", (String) map.get("format_owner_id"));
        c1849320y7DLJI.LJJIFFI("format_digital_human_id", (String) map.get("format_digital_human_id"));
        c1849320y7DLJI.LJJIFFI("conversation_id", (String) map.get("conversation_id"));
        platformAbility.getMobEvent().onEventV3("format_entrance_show", c1849320y7DLJI.builder());
    }

    public final void mobGroupAiRoleInvite(boolean z, boolean z2) {
        String str;
        String nickName;
        String str2;
        String str3;
        String str4;
        String strLJJJI;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        HashMap<String, String> map;
        String str5;
        HashMap<String, String> map2;
        HashMap map3 = new HashMap();
        C0FXT c0fxt = this.enterParams;
        String str6 = "";
        if (c0fxt == null || (map2 = c0fxt.LJFF) == null || (str = map2.get("enter_from")) == null) {
            str = "";
        }
        map3.put("enter_from", str);
        C0FXT c0fxt2 = this.enterParams;
        if (c0fxt2 != null && (map = c0fxt2.LJFF) != null && (str5 = map.get("enter_method")) != null) {
            str6 = str5;
        }
        map3.put("enter_method", str6);
        IMUser iMUser = this.mAiUser;
        String conversationId = null;
        if (iMUser != null) {
            nickName = iMUser.getNickName();
        } else {
            nickName = null;
        }
        String strValueOf = String.valueOf(nickName);
        String aIDoubleUid = getAIDoubleUid();
        String creatorUid = getCreatorUid();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        if (z2) {
            str3 = "success";
        } else {
            str3 = "failure";
        }
        map3.put("ai_name", strValueOf);
        map3.put("ai_user_id", aIDoubleUid);
        map3.put("format_owner_id", creatorUid);
        map3.put("if_allow_msg_first", str2);
        map3.put("invite_status", str3);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0FXT c0fxt3 = this.enterParams;
        if (c0fxt3 != null) {
            str4 = c0fxt3.LIZIZ;
        } else {
            str4 = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str4);
        if (conversationLJII != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        } else {
            strLJJJI = null;
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
        c1849320y7DLJI.LJJIFFI("group_category", strLJJJI);
        c1849320y7DLJI.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7DLJI.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7DLJI.LJJIFFI("enter_from", (String) map3.get("enter_from"));
        c1849320y7DLJI.LJJIFFI("enter_method", (String) map3.get("enter_method"));
        c1849320y7DLJI.LJJIFFI("ai_name", (String) map3.get("ai_name"));
        c1849320y7DLJI.LJJIFFI("ai_user_id", (String) map3.get("ai_user_id"));
        c1849320y7DLJI.LJJIFFI("format_owner_id", (String) map3.get("format_owner_id"));
        c1849320y7DLJI.LJJIFFI("if_allow_msg_first", (String) map3.get("if_allow_msg_first"));
        c1849320y7DLJI.LJJIFFI("invite_status", (String) map3.get("invite_status"));
        c1849320y7DLJI.LJJIFFI("user_role", C1854550yFe.LJJIJIL(conversationLJII));
        if (map3.get("params_for_activity") != null) {
            c1849320y7DLJI.LJJIFFI("params_for_activity", (String) map3.get("params_for_activity"));
        }
        platformAbility.getMobEvent().onEventV3("group_ai_role_invite", c1849320y7DLJI.builder());
    }

    public final Object getIMUser(String str, String str2, Continuation<? super IMUser> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str2;
        userRequestParam.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "AIDoubleHalfDialog-getIMUser";
        IMUserRepository.LJIILJJIL(userRequestParam2, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog$getIMUser$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                IMUser iMUser2 = iMUser;
                Continuation<IMUser> continuation2 = safeContinuation;
                Result.m1866constructorimpl(iMUser2);
                continuation2.resumeWith(iMUser2);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static /* synthetic */ void mobGroupAiRoleManage$default(AIDoubleHalfDialog aIDoubleHalfDialog, String str, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        aIDoubleHalfDialog.mobGroupAiRoleManage(str, bool);
    }
}
