package com.ss.android.ugc.aweme.im.sdk.service;

import X.C1084620eDp;
import X.C10ZF;
import X.C1280360jJX;
import X.C1839790xrq;
import X.C1GPY;
import X.InterfaceC1840010xsC;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMChatPanelShowGroupCountSettings;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImContactSelectPanelServiceImpl extends C1839790xrq implements IExternalContactSelectPanelService {
    public static final ImContactSelectPanelServiceImpl LIZ = new ImContactSelectPanelServiceImpl();
    public static volatile ImContactSelectPanelServiceImpl LIZIZ;

    public static ImContactSelectPanelServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ImContactSelectPanelServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ImContactSelectPanelServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService
    public final boolean LIZIZ() {
        return IMChatPanelShowGroupCountSettings.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService
    public final void LIZJ(Context context, final SharePackage sharePackage, String enterFrom, EnterRelationParams enterRelationParams, boolean z, Integer num, boolean z2, String key, int i, Callback callback) {
        ShowType showType;
        String str;
        C10ZF xPlanService;
        Callback callback2 = callback;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!z) {
            if (sharePackage.getExtras().getBoolean("is_self_see")) {
                String string = sharePackage.getExtras().getString("aid");
                if (!TextUtils.isEmpty(string)) {
                    ShareExtService shareExtServiceExtService = ShareProxyService.extService();
                    Intrinsics.checkNotNull(string);
                    shareExtServiceExtService.LJJIIZI(context, string, true);
                    return;
                }
                return;
            }
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f117aa8).show();
            return;
        }
        if (enterRelationParams != null) {
            enterRelationParams.U = callback2;
            if (sharePackage.getExtras().getBoolean("is_landscape_opt_enable") && C1084620eDp.LIZ(C1280360jJX.LIZIZ(context))) {
                enterRelationParams.d = 20;
                enterRelationParams.z = 3;
            }
            enterChooseContact(context, enterRelationParams);
        } else {
            Bundle bundle = new Bundle();
            IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
            if (iIMServiceLJIILLIIL != null && (xPlanService = iIMServiceLJIILLIIL.getXPlanService()) != null && xPlanService.LIZIZ() && num != null && num.intValue() == 1 && z2) {
                bundle.putInt("key_share_type", i);
            }
            if (sharePackage instanceof AwemeSharePackage) {
                INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(((AwemeSharePackage) sharePackage).a)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                sharePackage.setLocal(str);
                sharePackage.setDistanceKm(iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(((AwemeSharePackage) sharePackage).a, TokenCert.Companion.with("bpea-nearby_im_channel_share_get_mob_distance_from_cache")));
            }
            bundle.putParcelable("share_package", sharePackage);
            String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
            if (strLJFF != null) {
                sharePackage.getExtras().putString("life_share_ext", strLJFF);
            }
            IImShareCallback iImShareCallback = null;
            if ((sharePackage.getExtras().getInt("episode_stage_type") != 0 || sharePackage.getExtras().getBoolean("use_new_style_landscape_share_panel") || sharePackage.getExtras().getBoolean("is_landscape_opt_enable")) && C1084620eDp.LIZ(C1280360jJX.LIZIZ(context))) {
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(20, null);
                EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
                enterRelationParams2.z = 3;
                enterRelationParams2.b = sharePackage;
                builderLIZ.setCallback(callback2);
                EnterRelationParams enterRelationParams3 = builderLIZ.LIZ;
                sharePackage.getExtras().putString("click_from", "im_channel");
                if (IMShareVideoSuccessMobFixExp.LIZ()) {
                    sharePackage.getExtras().putString("enter_method", "click_share_button_friends");
                }
                enterChooseContact(context, enterRelationParams3);
            } else {
                if (callback2 == null && (sharePackage instanceof AwemeSharePackage)) {
                    callback2 = new Callback() { // from class: X.0eCQ
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            if (((RelationPanelData) obj).getShareStatus() == 1) {
                                String aid = ((AwemeSharePackage) sharePackage).a.getAid();
                                if (aid == null) {
                                    aid = "";
                                }
                                EventBusWrapper.post(new C1083730eCO(aid));
                            }
                        }
                    };
                }
                boolean zLJJIIJ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJIIJ();
                Object obj = sharePackage.getExtras().get("function_type");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "group")) {
                    iImShareCallback = new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.service.ImContactSelectPanelServiceImpl$enterImChannelShare$shareCallback$1
                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareFailedWithUser(SharePackage sharePackage2, List<? extends IMContact> contractList, IMError iMError) {
                            Intrinsics.checkNotNullParameter(contractList, "contractList");
                            IMProxy.get().getGroupService().LJIJI(sharePackage2, iMError);
                        }
                    };
                } else if (sharePackage instanceof MiniLunaSharePackage) {
                    iImShareCallback = ((MiniLunaSharePackage) sharePackage).c;
                }
                sharePackage.getExtras().putString("click_from", "im_channel");
                sharePackage.getExtras().putString("enter_method", "click_share_button_friends");
                C1GPY c1gpy = C1GPY.LIZIZ;
                if (c1gpy.showDyliteSocialGold(sharePackage.getExtras())) {
                    enterChooseContactForSocialGoldWithOutGroup(context, c1gpy.showDyliteSocialGold(sharePackage.getExtras()), sharePackage, iImShareCallback, callback2, "share_to_friend", "share_to_friend");
                } else {
                    if (zLJJIIJ) {
                        showType = ShowType.SHORT_NEW;
                    } else {
                        showType = ShowType.SHORT;
                    }
                    ChatEnterParams chatEnterParams = new ChatEnterParams();
                    if (sharePackage instanceof LiveSharePackage) {
                        chatEnterParams.setEnterChatWithFloatMode(sharePackage.getExtras().getBoolean("half_im_chat_fragment_enable", true));
                    } else {
                        chatEnterParams.setEnterChatWithFloatMode(true);
                    }
                    enterChooseContactForFeedMore(context, sharePackage, iImShareCallback, "share_to_friend", "share_to_friend", callback2, "8", showType, new ChooseMode.Button("分享"), false, false, null, null, null, true, true, chatEnterParams, false, null, false, false);
                }
            }
        }
        ShareUtilImpl.LJJJLIIL().recordLastShareType(key);
        long j = sharePackage.getExtras().getLong("ad_id");
        if (j != 0) {
            ShareDependServiceImpl.LJJLIIIJ().LJIJ(context, AwemeService.LJIJI().LJIIJJI(String.valueOf(j)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService
    public final void LIZ(SharePackage sharePackage, String chooseContactMethod, final Aweme aweme, boolean z, String str, boolean z2, boolean z3, View v, String mEnterFrom, String str2, String str3, final Function2 function2, List list) {
        String str4;
        InterfaceC1840010xsC interfaceC1840010xsC;
        boolean z4;
        String str5;
        String str6;
        String aid;
        String authorUid;
        List listEmptyList = list;
        String mEnterMethod = str2;
        String str7 = str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(chooseContactMethod, "chooseContactMethod");
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        sharePackage.getExtras().putString("enter_method", chooseContactMethod);
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        if (!iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        sharePackage.setLocal(str4);
        sharePackage.setDistanceKm(iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.Companion.with("bpea-nearby_to_more_friend_share_get_mob_distance_from_cache")));
        sharePackage.getExtras().putBoolean("hideToast", true);
        String str8 = null;
        if (function2 != null) {
            interfaceC1840010xsC = new InterfaceC1840010xsC(function2) { // from class: X.0e5C
                public final Function2<LongPressPanelClickEvent, Bundle, Unit> LIZ;
                public final /* synthetic */ Function2<LongPressPanelClickEvent, Bundle, Unit> LIZIZ;

                @Override // X.InterfaceC1840010xsC
                public final void onDialogDismiss() {
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function22 = this.LIZIZ;
                    if (function22 != null) {
                        function22.invoke(LongPressPanelClickEvent.DISMISS_DIALOG, null);
                    }
                }

                @Override // X.InterfaceC1840010xsC
                public final void onDialogShow() {
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function22 = this.LIZIZ;
                    if (function22 != null) {
                        function22.invoke(LongPressPanelClickEvent.ON_DIALOG_SHOW, null);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZIZ = function2;
                    this.LIZ = function2;
                }

                @Override // X.InterfaceC1840010xsC
                public final void LIZJ(Bundle data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function22 = this.LIZIZ;
                    if (function22 != null) {
                        function22.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, data);
                    }
                }
            };
        } else {
            interfaceC1840010xsC = null;
        }
        if (z && ShareProxyService.shareService().sharePanelSupportMultiSelectContacts()) {
            z4 = true;
        } else {
            z4 = false;
            Bundle extras = sharePackage.getExtras();
            if (extras != null) {
                extras.putBoolean("hideBottomTips", z3);
            }
        }
        ShowType showType = ShowType.HIGH;
        ChooseMode.Button button = new ChooseMode.Button("分享");
        if (!z4) {
            if (sharePackage.getExtras().getBoolean("enable_new_panel_ui") && ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJIIJ()) {
                showType = ShowType.SHORT_NEW;
            } else {
                showType = ShowType.SHORT;
            }
            if (StringExtKt.isNotNullOrEmpty(str7)) {
                if (str7 == null) {
                    str7 = "";
                }
                button = new ChooseMode.Button(str7);
            }
        }
        IExternalContactSelectPanelService contactSelectPanelService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService();
        Context contextLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (contextLIZIZ == null) {
            contextLIZIZ = v.getContext();
        }
        Intrinsics.checkNotNull(contextLIZIZ);
        Callback<RelationPanelData> callback = new Callback() { // from class: X.0eCR
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                String aid2;
                if (((RelationPanelData) obj).getShareStatus() == 1) {
                    Aweme aweme2 = aweme;
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    EventBusWrapper.post(new C1083730eCO(aid2));
                }
            }
        };
        if (z4) {
            str5 = "";
        } else {
            str5 = "long_press_more";
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedHashSet<IMContact> linkedHashSet = new LinkedHashSet<>(listEmptyList);
        if (!z4) {
            str8 = "8";
        }
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        contactSelectPanelService.enterChooseContactForFeedMore(contextLIZIZ, sharePackage, null, str5, chooseContactMethod, callback, str8, showType, button, false, false, null, null, linkedHashSet, true, true, chatEnterParams, z2, interfaceC1840010xsC, false, false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", mEnterFrom);
        if (Intrinsics.areEqual(mEnterMethod, "")) {
            str6 = "long_press";
        } else {
            str6 = mEnterMethod;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str6);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_trans_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.service.ImContactSelectPanelServiceImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImContactSelectPanelServiceImpl", "enterToMoreFriendAction", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;ZZILandroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/util/List;)V", "0");
        if (Intrinsics.areEqual(mEnterMethod, "edit_share_btn")) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", mEnterFrom);
            if (Intrinsics.areEqual(mEnterMethod, "")) {
                mEnterMethod = "long_press";
            }
            eventMapBuilderNewBuilder2.appendParam("enter_method", mEnterMethod);
            eventMapBuilderNewBuilder2.appendParam("group_id", "0");
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId == null) {
                curUserId = "";
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", curUserId);
            eventMapBuilderNewBuilder2.appendParam("panel_type", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_page_more_trans_layer", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.im.sdk.service.ImContactSelectPanelServiceImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImContactSelectPanelServiceImpl", "enterToMoreFriendAction", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;ZZILandroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/util/List;)V", "0");
        }
    }
}
