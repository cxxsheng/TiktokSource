package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.AbstractActivityC396180FYn;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1754270vdu;
import X.C1839810xrs;
import X.C1840390xso;
import X.InterfaceC1840010xsC;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CommentShareGroupStatus;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareFullScreenActivity extends AbstractActivityC396180FYn implements ActivityStack.OnAppBackGroundListener {
    public static final Map<String, C1839810xrs> f = new LinkedHashMap();
    public SharePackage d;
    public String e = "";

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "ShareFullScreenActivity";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        X3(3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f.remove(this.e);
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC396180FYn, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.new24.ShareFullScreenActivity", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_ShareFullScreenActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.rel.new24.ShareFullScreenActivity", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_ShareFullScreenActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(int i) {
        SharePackage sharePackage = this.d;
        if (sharePackage != null && CommonExtKt.LJJJIL(sharePackage)) {
            C1754270vdu.LIZ().getProxy().sendShareOverEvent("ShareFullScreenActivity", i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        SharePackage sharePackage;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        String name = ShareFullScreenActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle extras4 = getIntent().getExtras();
        final Callback<RelationPanelData> callback = null;
        if (extras4 == null || (string = extras4.getString("params_key")) == null) {
            string = "";
        }
        this.e = string;
        LinkedHashMap linkedHashMap = (LinkedHashMap) f;
        C1839810xrs c1839810xrs = (C1839810xrs) linkedHashMap.get(string);
        if (c1839810xrs != null) {
            sharePackage = c1839810xrs.LIZ;
        } else {
            sharePackage = null;
        }
        this.d = sharePackage;
        if (sharePackage != null && (extras3 = sharePackage.getExtras()) != null) {
            extras3.putString("enter_method", "fullscreen_vertical_share");
        }
        SharePackage sharePackage2 = this.d;
        if (sharePackage2 != null && (extras2 = sharePackage2.getExtras()) != null) {
            extras2.remove("hideBottomTips");
        }
        SharePackage sharePackage3 = this.d;
        if (sharePackage3 != null && (extras = sharePackage3.getExtras()) != null) {
            extras.putBoolean("share_full_screen", true);
        }
        int i = ContactSelectFragment.L1;
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        SharePackage sharePackage4 = this.d;
        InterfaceC1840010xsC interfaceC1840010xsC = new InterfaceC1840010xsC() { // from class: X.0y1K
            @Override // X.InterfaceC1840010xsC
            public final void onDialogDismiss() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void onDialogShow() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void LIZJ(Bundle data) {
                ArrayList arrayList;
                String strLIZJ;
                ChatRoomEnterType chatRoomEnterType;
                String uid;
                IMUser iMUser;
                String appName;
                String packageName;
                int shareType;
                String linkId;
                String clientKey;
                int iIntValue;
                String appIcon;
                String sdkVersion;
                String coldStart;
                long sdkLaunchTime;
                long shareLaunchTime;
                Integer inviteAppId;
                IMContact iMContactLIZLLL;
                Intrinsics.checkNotNullParameter(data, "data");
                String[] stringArray = data.getStringArray("conversation_ids");
                if (stringArray != null) {
                    arrayList = new ArrayList();
                    for (String str : stringArray) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                        if (conversationLJII != null && (iMContactLIZLLL = C1841960xvL.LIZLLL(conversationLJII)) != null) {
                            arrayList.add(iMContactLIZLLL);
                        }
                    }
                } else {
                    arrayList = null;
                }
                SharePackage sharePackage5 = this.LIZ.d;
                if (sharePackage5 != null && CommonExtKt.LJJJIL(sharePackage5) && arrayList != null && !arrayList.isEmpty()) {
                    ShareFromThirdPartModel shareFromThirdPartModelLIZ = C1845680y1L.LIZ(sharePackage5, false);
                    String str2 = "";
                    if (shareFromThirdPartModelLIZ == null) {
                        ThirdShareParamsStub thirdShareParamsStubLJIIIIZZ = PlatformAbility.LIZIZ.getOpenPlatform().LJIIIIZZ(sharePackage5.getExtras());
                        shareFromThirdPartModelLIZ = new ShareFromThirdPartModel();
                        if (thirdShareParamsStubLJIIIIZZ == null || (appName = thirdShareParamsStubLJIIIIZZ.getAppName()) == null) {
                            appName = "";
                        }
                        shareFromThirdPartModelLIZ.setAppName(appName);
                        if (thirdShareParamsStubLJIIIIZZ == null || (packageName = thirdShareParamsStubLJIIIIZZ.getPackageName()) == null) {
                            packageName = "";
                        }
                        shareFromThirdPartModelLIZ.setThirdPackage(packageName);
                        if (thirdShareParamsStubLJIIIIZZ != null) {
                            shareType = thirdShareParamsStubLJIIIIZZ.getShareType();
                        } else {
                            shareType = 0;
                        }
                        shareFromThirdPartModelLIZ.setThirdShareType(shareType);
                        if (thirdShareParamsStubLJIIIIZZ == null || (linkId = thirdShareParamsStubLJIIIIZZ.getLinkId()) == null) {
                            linkId = "";
                        }
                        shareFromThirdPartModelLIZ.setThirdLinkId(linkId);
                        if (thirdShareParamsStubLJIIIIZZ == null || (clientKey = thirdShareParamsStubLJIIIIZZ.getClientKey()) == null) {
                            clientKey = "";
                        }
                        shareFromThirdPartModelLIZ.setThirdClientKey(clientKey);
                        if (thirdShareParamsStubLJIIIIZZ != null && (inviteAppId = thirdShareParamsStubLJIIIIZZ.getInviteAppId()) != null) {
                            iIntValue = inviteAppId.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        shareFromThirdPartModelLIZ.setThirdInviteAppId(iIntValue);
                        if (thirdShareParamsStubLJIIIIZZ == null || (appIcon = thirdShareParamsStubLJIIIIZZ.getAppIcon()) == null) {
                            appIcon = "";
                        }
                        shareFromThirdPartModelLIZ.setAppIcon(appIcon);
                        if (thirdShareParamsStubLJIIIIZZ == null || (sdkVersion = thirdShareParamsStubLJIIIIZZ.getSdkVersion()) == null) {
                            sdkVersion = "";
                        }
                        shareFromThirdPartModelLIZ.setSdkVersion(sdkVersion);
                        if (thirdShareParamsStubLJIIIIZZ == null || (coldStart = thirdShareParamsStubLJIIIIZZ.getColdStart()) == null) {
                            coldStart = "";
                        }
                        shareFromThirdPartModelLIZ.setColdStart(coldStart);
                        if (thirdShareParamsStubLJIIIIZZ == null || (sdkLaunchTime = thirdShareParamsStubLJIIIIZZ.getSdkLaunchTime()) == null) {
                            sdkLaunchTime = 0L;
                        }
                        shareFromThirdPartModelLIZ.setSdkLaunchTime(sdkLaunchTime);
                        if (thirdShareParamsStubLJIIIIZZ == null || (shareLaunchTime = thirdShareParamsStubLJIIIIZZ.getShareLaunchTime()) == null) {
                            shareLaunchTime = 0L;
                        }
                        shareFromThirdPartModelLIZ.setShareLaunchTime(shareLaunchTime);
                    }
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (iMContact != null && arrayList.size() == 1) {
                        shareFromThirdPartModelLIZ.setImSelectNumber(1);
                        Conversation conversationLIZ = C1841960xvL.LIZ(iMContact);
                        if (conversationLIZ != null && conversationLIZ.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
                        } else {
                            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
                        }
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
                        if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null) {
                            uid = iMUser.getUid();
                        } else {
                            uid = null;
                        }
                        c0lkr.LIZIZ = uid;
                        c0lkr.LIZLLL = C1841960xvL.LIZIZ(iMContact);
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra.setEnterFromEnum(4);
                        businessExtra.setThirdPartModel(shareFromThirdPartModelLIZ);
                        c0lkr.LJIIIIZZ = businessExtra;
                        iChatRoomServiceLIZIZ.LJJLIIIJJI(validTopActivity, c0lkr.LIZ(), null);
                        return;
                    }
                    C1754270vdu.LIZIZ().LL(validTopActivity);
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    ThirdShareParamsStub thirdShareParamsStubLJIIIIZZ2 = platformAbility.getOpenPlatform().LJIIIIZZ(sharePackage5.getExtras());
                    if (thirdShareParamsStubLJIIIIZZ2 != null) {
                        thirdShareParamsStubLJIIIIZZ2.setImSelectNumber(arrayList.size());
                    }
                    C16ET c16etLIZ = C1726060uuP.LIZ("aweme://main", "relation_select_share_empty_list");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZJ.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
                    platformAbility.getOpenPlatform().LJII();
                    c16etLIZ.LIZJ.putExtra("third_app_name", shareFromThirdPartModelLIZ.getAppName());
                    platformAbility.getOpenPlatform().LJIIJ();
                    c16etLIZ.LIZJ.putExtra("third_package_name", shareFromThirdPartModelLIZ.getThirdPackage());
                    platformAbility.getOpenPlatform().LJIIIZ();
                    c16etLIZ.LIZJ.putExtra("third_link_id", shareFromThirdPartModelLIZ.getThirdLinkId());
                    platformAbility.getOpenPlatform().LIZIZ();
                    c16etLIZ.LIZJ.putExtra("third_share_type", shareFromThirdPartModelLIZ.getThirdShareType());
                    platformAbility.getOpenPlatform().LJIIJJI();
                    c16etLIZ.LIZJ.putExtra("third_client_key", shareFromThirdPartModelLIZ.getThirdClientKey());
                    platformAbility.getOpenPlatform().LIZJ();
                    c16etLIZ.LIZJ.putExtra("third_invite_app_id", shareFromThirdPartModelLIZ.getThirdInviteAppId());
                    platformAbility.getOpenPlatform().LIZLLL();
                    if (thirdShareParamsStubLJIIIIZZ2 != null && (strLIZJ = C0WXH.LIZJ(thirdShareParamsStubLJIIIIZZ2)) != null) {
                        str2 = strLIZJ;
                    }
                    c16etLIZ.LIZJ.putExtra("third_share_param_json_string", str2);
                    c16etLIZ.LIZJ.addFlags(67108864);
                    c16etLIZ.LIZIZ();
                    return;
                }
                EventBusWrapper.post(new Object() { // from class: X.0xvK
                });
            }
        };
        C1839810xrs c1839810xrs2 = (C1839810xrs) linkedHashMap.get(this.e);
        if (c1839810xrs2 != null) {
            callback = c1839810xrs2.LIZJ;
        }
        Callback<RelationPanelData> callback2 = new Callback() { // from class: X.0xs2
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                Callback<RelationPanelData> callback3 = callback;
                if (callback3 != null) {
                    callback3.run(relationPanelData);
                }
                if (relationPanelData != null && relationPanelData.getShareStatus() == CommentShareGroupStatus.StatusCancel.getStatus()) {
                    this.X3(-1);
                }
            }
        };
        if (c1839810xrs2 != null) {
            c1839810xrs2.LIZJ = callback2;
        } else {
            c1839810xrs2 = new C1839810xrs();
            c1839810xrs2.LIZIZ = "fullscreen_vertical_share";
            c1839810xrs2.LIZJ = callback2;
        }
        C1840390xso.LIZ(this, ContactSelectHelper.LJIIIIZZ(contactSelectHelper, this, sharePackage4, null, null, null, null, null, null, null, false, false, null, null, null, false, false, null, false, interfaceC1840010xsC, false, true, c1839810xrs2, false, 4980732));
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShareFullScreenActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
