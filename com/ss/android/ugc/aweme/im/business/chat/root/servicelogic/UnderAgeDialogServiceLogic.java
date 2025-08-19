package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0FQE;
import X.C0FXC;
import X.C1451405fR;
import X.C15IG;
import X.C15IJ;
import X.C15IL;
import X.C15IM;
import X.C15IN;
import X.C1705310uMw;
import X.C1722320uoN;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433714qi;
import X.C205067155y;
import X.C20523615Cl;
import X.C20535615Hb;
import X.C20537315Hs;
import X.C20541815Jl;
import X.C20548015Lv;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.abtest.IMOneWayCFSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.ChatStatusDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ChatBaseOpenPushDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveCommonApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.ImOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.CloseFriendPushDialogExitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSafelyPhase2Experiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShowFriendRemindOpenPushExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingFriendRemindOpenConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogSkyEyeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.PushBannerApi;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class UnderAgeDialogServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] n;
    public int c;
    public final SessionInfo d;
    public BottomSheetDialog e;
    public boolean f;
    public boolean g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final C20548015Lv j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10519m;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final boolean LJIIZILJ() {
        BottomSheetDialog bottomSheetDialog = this.e;
        if (bottomSheetDialog != null && bottomSheetDialog.isShowing()) {
            return true;
        }
        DialogFragment dialogFragmentLIZJ = C20523615Cl.LIZIZ.LIZJ();
        if (dialogFragmentLIZJ != null && dialogFragmentLIZJ.isVisible()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnderAgeDialogServiceLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnderAgeDialogServiceLogic.class, "pushBannerApi", "getPushBannerApi()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/topbar/pushbanner/tabview/PushBannerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnderAgeDialogServiceLogic.class, "interactiveCommonApi", "getInteractiveCommonApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/fullscreenemoji/InteractiveCommonApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnderAgeDialogServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x012b  */
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic.onResume():void");
    }

    public final void LJIILLIIL() {
        int i;
        String secUid;
        PushGuideMessage pushGuideMessage;
        IMUser singleChatFromUser;
        String str;
        String strLJ;
        List<String> urlList;
        BottomSheetDialog bottomSheetDialog;
        String secUid2;
        BottomSheetDialog bottomSheetDialog2;
        if (!this.d.getLoadingByHalfScreen() && (i = this.c) > 0) {
            String conversationId = null;
            if (i != 7 || ((bottomSheetDialog2 = this.e) != null && bottomSheetDialog2.isShowing())) {
                if (this.c != 8 || ((bottomSheetDialog = this.e) != null && bottomSheetDialog.isShowing())) {
                    if (this.c == 11 && !LJIIZILJ()) {
                        Context context = (Context) getInjectionAware().get(Context.class, null);
                        IMUser singleChatFromUser2 = this.d.getSingleChatFromUser();
                        if (singleChatFromUser2 != null) {
                            secUid = singleChatFromUser2.getSecUid();
                        } else {
                            secUid = null;
                        }
                        C15IG c15ig = (C15IG) this.f10519m.getValue();
                        if (c15ig != null) {
                            SessionInfo sessionInfo = c15ig.c;
                            if (sessionInfo != null) {
                                singleChatFromUser = sessionInfo.getSingleChatFromUser();
                            } else {
                                singleChatFromUser = null;
                            }
                            UrlModel urlModelLIZIZ = C0FXC.LIZIZ(singleChatFromUser);
                            if (urlModelLIZIZ != null && (urlList = urlModelLIZIZ.getUrlList()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
                            } else {
                                str = null;
                            }
                            pushGuideMessage = new PushGuideMessage();
                            pushGuideMessage.setLeftBtnText(CloseFriendPushDialogExitSetting.LIZ().LIZJ());
                            pushGuideMessage.setRightBtnText(CloseFriendPushDialogExitSetting.LIZ().LIZLLL());
                            pushGuideMessage.setIconResId(R.drawable.im_ic_close_friend_heart_purple);
                            String strLJFF = CloseFriendPushDialogExitSetting.LIZ().LJFF();
                            if (strLJFF == null) {
                                strLJFF = "";
                            }
                            if (IMOneWayCFSettings.LIZ()) {
                                strLJ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11487c);
                            } else {
                                strLJ = CloseFriendPushDialogExitSetting.LIZ().LJ();
                                if (strLJ == null) {
                                    strLJ = "";
                                }
                            }
                            Intrinsics.checkNotNull(strLJ);
                            pushGuideMessage.setHeaderContentModels(CollectionsKt__CollectionsJVMKt.listOf(new PushGuideHeaderContentModel(strLJFF, strLJ, null, UserPublishActiveness.INVALID_VALUE, str, false, "", null)));
                        } else {
                            pushGuideMessage = null;
                        }
                        this.e = new ChatBaseOpenPushDialog(context, secUid, "chat_from_close_friend", pushGuideMessage);
                        BottomSheetDialog bottomSheetDialog3 = this.e;
                        if (bottomSheetDialog3 != null) {
                            C1451405fR.LIZ(bottomSheetDialog3, 4, (LifecycleOwner) getInjectionAware().LIZ(LifecycleOwner.class, null));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog3);
                        }
                        this.f = true;
                        return;
                    }
                    int i2 = this.c;
                    if ((i2 != 1 && i2 != 3 && i2 != 5) || ((Number) IMSafelyPhase2Experiment.LIZ.getValue()).intValue() == 0) {
                        if (this.c == 3) {
                            C1754050vdY.LJ().LJLLLLLL(false);
                        }
                        C205067155y c205067155yLIZ = UnderAgeDialogSkyEyeSetting.LIZ(this.c, this.d.isGroupChat());
                        if (c205067155yLIZ != null) {
                            if (c205067155yLIZ.LIZIZ() != null && c205067155yLIZ.LIZJ() != null && c205067155yLIZ.LIZ() != null) {
                                int i3 = this.c;
                                Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
                                long jLJJJZ = C1754050vdY.LJ().LJJJZ(this.c);
                                String strLIZJ = c205067155yLIZ.LIZJ();
                                Intrinsics.checkNotNull(strLIZJ);
                                String strLIZ = c205067155yLIZ.LIZ();
                                Intrinsics.checkNotNull(strLIZ);
                                ImSecurityInterventionConfig imSecurityInterventionConfigLIZIZ = c205067155yLIZ.LIZIZ();
                                Intrinsics.checkNotNull(imSecurityInterventionConfigLIZIZ);
                                if (C20541815Jl.LIZIZ(i3, activity, jLJJJZ, strLIZJ, strLIZ, imSecurityInterventionConfigLIZIZ, C1723450uqC.LIZ().LJII(this.d.getConversationId()))) {
                                    this.f = true;
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("config ");
                            sb.append(c205067155yLIZ.LIZIZ());
                            sb.append(", interventionCode ");
                            sb.append(c205067155yLIZ.LIZJ());
                            sb.append(", bizScene ");
                            sb.append(c205067155yLIZ.LIZ());
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    return;
                }
                Context context2 = (Context) getInjectionAware().get(Context.class, null);
                IMUser singleChatFromUser3 = this.d.getSingleChatFromUser();
                if (singleChatFromUser3 != null) {
                    secUid2 = singleChatFromUser3.getSecUid();
                } else {
                    secUid2 = null;
                }
                SessionInfo sessionInfo2 = this.d;
                if (sessionInfo2 != null) {
                    conversationId = sessionInfo2.getConversationId();
                }
                ImOpenPushTipDialog imOpenPushTipDialog = new ImOpenPushTipDialog(context2, secUid2, conversationId);
                this.e = imOpenPushTipDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(imOpenPushTipDialog);
                this.f = true;
                return;
            }
            this.e = new ChatStatusDialog((Context) getInjectionAware().get(Context.class, null));
            BottomSheetDialog bottomSheetDialog4 = this.e;
            if (bottomSheetDialog4 != null) {
                C1451405fR.LIZ(bottomSheetDialog4, 19, (LifecycleOwner) getInjectionAware().LIZ(LifecycleOwner.class, null));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog4);
            }
            this.f = true;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sessionInfo.loadingByHalfScreen = ");
        sb2.append(this.d.getLoadingByHalfScreen());
        sb2.append(", dialogType = ");
        sb2.append(this.c);
        IMLog.i("ChatRoomRootLogic", StringBuilderCache.release(sb2));
    }

    public final void LJIJ() throws JSONException {
        boolean z;
        IMUser singleChatFromUser;
        int iIntValue;
        long jLongValue;
        List listLJIILLIIL;
        int iIntValue2;
        IMUser fromUser;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Fragment fragment;
        String uid;
        UrlModel avatarSmall;
        List<String> urlList;
        SingleSessionInfo singleSessionInfo;
        String str = null;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        SessionInfo sessionInfo = this.d;
        PushBannerApi pushBannerApi = (PushBannerApi) this.i.getValue(this, n[1]);
        if (pushBannerApi != null && pushBannerApi.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (C20535615Hb.LIZ()) {
            if (!(true ^ z)) {
                return;
            }
        } else {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            PushGuideScene scene = PushGuideScene.CHAT;
            pushGuideManager.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            pushGuideManager.getClass();
            if (!PushGuideManager.LIZLLL("chat", true, scene, false) || C20535615Hb.LIZIZ(z, sessionInfo, false) || sessionInfo == null || !sessionInfo.isSingleChat() || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2) {
                return;
            }
            Lazy lazy = SettingFriendRemindOpenConfig.LIZIZ;
            Integer numLIZJ = ((C15IL) lazy.getValue()).LIZJ();
            if (numLIZJ == null || (iIntValue = numLIZJ.intValue()) == 0) {
                return;
            }
            Lazy lazy2 = TopKFriendsManager.LIZ;
            if (!TopKFriendsManager.LJI(iIntValue, singleChatFromUser.getSecUid())) {
                return;
            }
            AdapterController adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
            if (adapterController != null && (listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) != null) {
                Integer numLIZIZ = ((C15IL) lazy.getValue()).LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue2 = numLIZIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (listLJIILLIIL.size() > iIntValue2) {
                    listLJIILLIIL = listLJIILLIIL.subList(0, iIntValue2);
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILLIIL, 10));
                Iterator it = listLJIILLIIL.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((Message) it.next()).getMsgType()));
                }
                if (arrayList.contains(9989)) {
                    return;
                }
            }
            IMKevaConfig.Companion.getClass();
            long pushGuideLogTime = C1750190vXK.LIZ().getPushGuideLogTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            long jLongValue2 = 0;
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            int iCeil = (int) Math.ceil(((jCurrentTimeMillis + jLongValue) - pushGuideLogTime) / 3600000.0d);
            Long lLIZ = ((C15IL) SettingFriendRemindOpenConfig.LIZIZ.getValue()).LIZ();
            if (lLIZ != null) {
                jLongValue2 = lLIZ.longValue();
            }
            if (iCeil <= jLongValue2) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            ImContinuesChatOpenPushTipDialog.Companion.getClass();
            sb.append(ImContinuesChatOpenPushTipDialog.logTag);
            sb.append(' ');
            sb.append("PushGuideNotificationManager");
            sb.append(" canShow");
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
        if (this.c <= 0 && !this.d.getLoadingByHalfScreen()) {
            this.c = 9;
            SessionInfo sessionInfo2 = this.d;
            if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null) {
                fromUser = singleSessionInfo.getFromUser();
            } else {
                fromUser = null;
            }
            Context context2 = (Context) getInjectionAware().get(Context.class, null);
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 303);
            Intrinsics.checkNotNullParameter(context2, "context");
            if ((fromUser == null && !C20535615Hb.LIZ()) || !(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null || (fragment = (Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments)) == null) {
                return;
            }
            C20523615Cl c20523615Cl = C20523615Cl.LIZIZ;
            c20523615Cl.LIZ("enter_im_chat", "chat", null);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (fromUser == null || (uid = fromUser.getUid()) == null) {
                uid = C0FQE.LIZIZ().getUid();
            }
            JSONObject jSONObjectPut = jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2.put("event_author_id", uid)));
            ArrayList arrayList2 = new ArrayList();
            if (fromUser != null && (((avatarSmall = fromUser.getAvatarSmall()) != null || (avatarSmall = fromUser.getDisplayAvatar()) != null) && (urlList = avatarSmall.getUrlList()) != null)) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            }
            arrayList2.add(new PushGuideHeaderContentModel("打开私信通知，及时接收朋友消息", "打开后，仅接收来自朋友的私信通知", null, UserPublishActiveness.INVALID_VALUE, str, false, "", null));
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
            c20523615Cl.LIZIZ("enter_im_chat", fragment, arrayList2, c1849320y7D.builder(), null, aLambdaS873S0100000_42);
        }
    }

    public final boolean LJIJI(int i) {
        int i2;
        if (i != 8) {
            if (i == 11 && !LJIIZILJ()) {
                this.c = 11;
                LJIILLIIL();
                return true;
            }
        } else if (!LJIIZILJ()) {
            C15IN c15in = ImOpenPushTipDialog.Companion;
            SessionInfo sessionInfo = this.d;
            c15in.getClass();
            if (ImShowFriendRemindOpenPushExperiment.LIZ() && c15in.LIZ(false, sessionInfo) && ((i2 = this.c) <= 0 || i2 == 8)) {
                this.c = 8;
                LJIILLIIL();
                return true;
            }
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1705310uMw event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.d.isSameConversation(event.LIZIZ) && event.LIZ != 6 && UnderAgeDialogShowExperiment.LIZ()) {
            if ((event.LIZ == 3 && !C1722320uoN.LIZIZ(3)) || this.d.getLoadingByHalfScreen()) {
                return;
            }
            this.c = event.LIZ;
            LJIILLIIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderAgeDialogServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = true;
        this.h = getInjectionAware().LJI(this, PanelApi.class, null);
        this.i = getInjectionAware().LJI(this, PushBannerApi.class, null);
        this.j = new C20548015Lv();
        this.k = getInjectionAware().LJI(this, InteractiveCommonApi.class, null);
        this.l = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.f10519m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 302));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPushGuideEvent(C15IM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.d.getConversationId()) && !LJIIZILJ() && C20537315Hs.LIZ(ImContinuesChatOpenPushTipDialog.Companion, (Context) getInjectionAware().get(Context.class, null), this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ImContinuesChatOpenPushTipDialog.logTag);
            sb.append("get continues chat achieve event");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            ImContinuesChatOpenPushTipDialog.EnterFrom enterFrom = ImContinuesChatOpenPushTipDialog.EnterFrom.FLAME_ON;
            this.c = 10;
            ThreadUtils.LIZJ(PageSessionHandleDelay.DEFAULT, new C15IJ(this, enterFrom));
        }
    }
}
