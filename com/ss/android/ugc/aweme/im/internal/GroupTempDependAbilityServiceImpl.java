package com.ss.android.ugc.aweme.im.internal;

import X.AbstractC1838200xpH;
import X.C0FQ7;
import X.C0LKR;
import X.C0MR5;
import X.C0WV8;
import X.C1376980lpN;
import X.C1381240lwF;
import X.C1381405Mb;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1752090vaO;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1834820xjp;
import X.C1835430xko;
import X.C1835810xlQ;
import X.C1838230xpK;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.C1839010xqa;
import X.C1839320xr5;
import X.C1839330xr6;
import X.C1840390xso;
import X.C395900FXl;
import X.C397310FbC;
import X.C398590FdG;
import X.C556930Lm4;
import X.C557210LmW;
import X.C558580Loj;
import X.C558590Lok;
import X.InterfaceC1755020vf7;
import X.InterfaceC1836820xn3;
import X.InterfaceC1837500xo9;
import X.InterfaceC1838950xqU;
import X.InterfaceC375380Egv;
import X.InterfaceC383400Etr;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImRelationListClassLoaderFixSetting;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService;
import com.ss.android.ugc.aweme.im.internal.GroupTempDependAbilityServiceImpl$showContactSelectForGroupPasswordDouyinChannel$searchParams$1$doSearch$2;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupTokenMigrateSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.biz.item.ConsecutiveChatBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.component.ChatProfileGroupChatRenameDialog;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupSpeakPermissionManageActivity;
import com.ss.android.ugc.aweme.im.sdk.group.GroupListBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupManagerAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GetCreatePanelInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ShareAction;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.IMStoryVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.action.ShareChainAction;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupTempDependAbilityServiceImpl implements IGroupTempDependAbilityService {
    public static volatile GroupTempDependAbilityServiceImpl LIZ;

    public static GroupTempDependAbilityServiceImpl LJJIIJZLJL() {
        if (LIZ == null) {
            synchronized (GroupTempDependAbilityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GroupTempDependAbilityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJ() {
        C1376980lpN.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC1837500xo9 LJIIZILJ() {
        return new InterfaceC1837500xo9() { // from class: X.0xw9
            @Override // X.InterfaceC1837500xo9
            public final boolean LIZIZ(Fragment fragment) {
                if (fragment != null && (fragment instanceof GroupListFragment)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1837500xo9
            public final boolean LJI(Fragment fragment) {
                if (fragment != null && (fragment instanceof GroupListBottomSheetFragment)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1837500xo9
            public final boolean LJFF(Fragment fragment) {
                if (fragment != null && (fragment instanceof GroupListFragment) && ((BaseSelectFragment) fragment).handleBackPressed()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1837500xo9
            public final Fragment LIZLLL(int i, EnterRelationParams enterRelationParams) {
                return C397510FbW.LIZ(i, enterRelationParams);
            }

            @Override // X.InterfaceC1837500xo9
            public final void LIZ(Fragment fragment, Callback<C1842280xvr> callback) {
                if (fragment != null && (fragment instanceof GroupListBottomSheetFragment)) {
                    ((GroupListBottomSheetFragment) fragment).v = callback;
                }
            }

            @Override // X.InterfaceC1837500xo9
            public final void LIZJ(Fragment fragment, Callback<C1842280xvr> callback) {
                if (fragment != null && (fragment instanceof GroupListFragment)) {
                    ((GroupListFragment) fragment).C = callback;
                }
            }

            @Override // X.InterfaceC1837500xo9
            public final void LJ(Fragment fragment, Callback<RelationPanelData> callback) {
                if (fragment != null && (fragment instanceof GroupListFragment)) {
                    ((GroupListFragment) fragment).z = callback;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final float getBigFontScale() {
        return C0MR5.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LIZ() {
        EventBusWrapper.post(new C1839320xr5());
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final boolean LJIL() {
        return ((Boolean) ImRelationListClassLoaderFixSetting.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final int LJJI() {
        return ((Number) IMGroupTokenMigrateSetting.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC375380Egv LIZIZ() {
        RelationFilterParams relationFilterParams = new RelationFilterParams(0, true);
        relationFilterParams.LJI = true;
        relationFilterParams.LJIIIIZZ = false;
        relationFilterParams.LJIIIZ = false;
        relationFilterParams.LJIILL = 4;
        relationFilterParams.LJIILLIIL = false;
        relationFilterParams.LIZ(relationFilterParams.LJJIIJZLJL);
        relationFilterParams.LJIILIIL = CollectionsKt__CollectionsKt.mutableListOf(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createSortWeightRelationModel, RelationFilterParams ");
        sb.append(relationFilterParams);
        IMLog.i(StringBuilderCache.release(sb));
        return new SortWeightRelationModel("FollowEachOtherPickerRepository", relationFilterParams);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIJ(int i) {
        ImMemberListMonitor.LIZIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC1836820xn3 LJ(FragmentActivity fragmentActivity) {
        return C1381405Mb.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC1755020vf7 LJIIJJI(Object obj) {
        if (obj instanceof C0FQ7) {
            return new ConsecutiveChatBlock((C0FQ7) obj);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIIZ(C556930Lm4 media) {
        UrlModel urlModelConvert;
        StoryVideoContent storyVideoContent;
        EncryptUrlModel encryptUrlModelLIZ;
        String strLJ;
        Intrinsics.checkNotNullParameter(media, "media");
        if (media.LJIIJ()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113e7b, 0, 12);
            return;
        }
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = C1740710vI2.LIZJ();
        }
        String str = "";
        if (media.LJIIL()) {
            C1752090vaO c1752090vaOLJIIIZ = media.LJIIIZ();
            if (c1752090vaOLJIIIZ != null) {
                storyVideoContent = new StoryVideoContent();
                C558590Lok c558590LokLIZLLL = c1752090vaOLJIIIZ.LIZLLL();
                if (c558590LokLIZLLL != null && (strLJ = c558590LokLIZLLL.LJ()) != null) {
                    str = strLJ;
                }
                storyVideoContent.setCheckPics(CollectionsKt__CollectionsJVMKt.listOf(str));
                C558590Lok c558590LokLIZLLL2 = c1752090vaOLJIIIZ.LIZLLL();
                if (c558590LokLIZLLL2 != null) {
                    encryptUrlModelLIZ = C558580Loj.LIZ(c558590LokLIZLLL2);
                } else {
                    encryptUrlModelLIZ = null;
                }
                storyVideoContent.setPoster(encryptUrlModelLIZ);
                EncryptedVideoContent encryptedVideoContent = new EncryptedVideoContent();
                encryptedVideoContent.setNewEncrypt(Integer.valueOf(c1752090vaOLJIIIZ.LJIIIIZZ() ? 1 : 0));
                encryptedVideoContent.setVid(c1752090vaOLJIIIZ.LJI());
                encryptedVideoContent.setTosKey(c1752090vaOLJIIIZ.LJFF());
                encryptedVideoContent.setSecretKey(c1752090vaOLJIIIZ.LJ());
                encryptedVideoContent.setSourceMD5(c1752090vaOLJIIIZ.LIZJ());
                storyVideoContent.setVideo(encryptedVideoContent);
                storyVideoContent.setType(0);
            } else {
                storyVideoContent = null;
            }
            C0WV8.LIZ(topActivity);
            if (storyVideoContent != null) {
                storyVideoContent.getVideo();
            }
            new IMStoryVideoUtil(storyVideoContent, null, null).LIZ();
            return;
        }
        if (!media.LJIIJJI()) {
            return;
        }
        DownloadPicOrVideoUtil downloadPicOrVideoUtil = new DownloadPicOrVideoUtil();
        Intrinsics.checkNotNull(topActivity);
        C558590Lok c558590LokLJI = media.LJI();
        if (c558590LokLJI != null) {
            urlModelConvert = EncryptUrlModel.convert(C558580Loj.LIZ(c558590LokLJI), "");
            Intrinsics.checkNotNullExpressionValue(urlModelConvert, "convert(...)");
        } else {
            urlModelConvert = null;
        }
        downloadPicOrVideoUtil.LIZIZ(topActivity, urlModelConvert, null);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIJJ(String str, String str2) {
        C1838230xpK.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LIZLLL(Activity activity, EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        C1839330xr6.LIZ(activity, params);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final boolean LJII(FragmentActivity activity, Conversation conversation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RemindUpgradeMemberCountLimitDialog.Companion.getClass();
        return C395900FXl.LIZJ(activity, conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILIIL(FragmentActivity context, EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        RelationSelectActivity.Z3(context, params);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILL(String conversationId, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ShareAction.LIZ(conversationId, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILLIIL(CreateGroupParams params, Function1<? super AbstractC1838200xpH, Unit> createGroupCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
        C1754310vdy.LIZ.getClass();
        CreateGroupHelper.LIZJ(params, createGroupCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIJI(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, OtherPublicGroupActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final BottomSheetDialogFragment LJJIII(Conversation conversation, String initText) {
        Intrinsics.checkNotNullParameter(initText, "initText");
        ChatProfileGroupChatRenameDialog.Companion.getClass();
        return C1834820xjp.LIZ(conversation, 1, initText, "chat_setting");
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJIIJ(Context context, String str) {
        if (context == null) {
            return;
        }
        Intent intentPutExtra = new Intent(context, (Class<?>) GroupSpeakPermissionManageActivity.class).putExtra("conversation_id", str);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentPutExtra);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            if (r1 == 0) goto L29
            r1.intValue()
            int r0 = r1.intValue()
            if (r0 == 0) goto L1a
            java.lang.String r0 = r1.toString()
            int r1 = r0.length()
            r0 = 4
            if (r1 != r0) goto L29
        L1a:
            r0 = 1
        L1b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            X.C1376980lpN.LIZIZ = r0
            r0 = 0
            X.C1376980lpN.LIZJ = r0
            X.C1376980lpN.LIZLLL = r1
            X.C1376980lpN.LJ = r4
            return
        L29:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.internal.GroupTempDependAbilityServiceImpl.LJIIL(int, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final List LJFF(String keyword, List searchList, boolean z) {
        Intrinsics.checkNotNullParameter(searchList, "searchList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return C397310FbC.LIZ(keyword, searchList, z);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final Fragment LJIJ(int i, String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return C1381240lwF.LIZ(i, conversationId, z);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJIFFI(Activity activity, int i, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C557210LmW.LIZ(activity, str, "group_management_page");
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJI(TextView textView, IMContact user, String keyword) {
        IMMember iMMember;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if ((user instanceof IMMember) && (iMMember = (IMMember) user) != null) {
            C397310FbC.LIZIZ(textView, iMMember, keyword, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LIZJ(TextView textView, IMContact user, String keyword) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (user instanceof IMMember) {
            C397310FbC.LIZJ(textView, (IMMember) user, keyword, null);
        } else if (user instanceof IMUser) {
            C398590FdG.LJII(textView, (IMUser) user, keyword, false, false, null, Boolean.FALSE, null);
        } else {
            textView.setText(user.getDisplayName());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILJJIL(BaseBottomShareDialog dialog, C1839010xqa invitePasswordParams, Function0 onSuccess) {
        boolean enterChatWithFloatMode;
        String str;
        CreateGroupParams createGroupParams;
        Map<String, String> mobExt;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ActionChain actionChain = new ActionChain(new ALambdaS644S0200000_36(onSuccess, (Function0<Unit>) dialog, (BottomSheetDialog) 3));
        if (invitePasswordParams.LJ) {
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("if_with_share_album", "0"));
            CreateGroupParams createGroupParams2 = invitePasswordParams.LJFF;
            if (createGroupParams2 != null && (mobExt = createGroupParams2.getMobExt()) != null) {
                mapMutableMapOf.putAll(mobExt);
            }
            CreateGroupParams createGroupParams3 = invitePasswordParams.LJFF;
            if (createGroupParams3 != null) {
                createGroupParams3.setMobExt(mapMutableMapOf);
            }
            CreateGroupParams createGroupParams4 = invitePasswordParams.LJFF;
            if (createGroupParams4 != null) {
                createGroupParams4.setInviteWeChat(true);
            }
            Map<String, String> map = invitePasswordParams.LJIILJJIL;
            if (map != null && (str = map.get(UserBox.TYPE)) != null && str.length() != 0 && (createGroupParams = invitePasswordParams.LJFF) != null) {
                createGroupParams.addParamsToMobTechnicalExt(MapsKt__MapsKt.hashMapOf(TuplesKt.to("qos_type", "create_group_panel"), TuplesKt.to(UserBox.TYPE, str), TuplesKt.to("create_page", "wechat")));
            }
            actionChain.LIZ(C1838840xqJ.LIZIZ.create().LJIILJJIL(actionChain, dialog, invitePasswordParams.LJFF, null, null, new ALambdaS612S0200000_36(invitePasswordParams, dialog, 5)));
        }
        if (invitePasswordParams.LJIIIIZZ) {
            Context context = dialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            actionChain.LIZ(new ShareChainAction(actionChain, context, invitePasswordParams.LJI));
        }
        if (invitePasswordParams.LJIIL) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context2 = dialog.getContext();
            ChatEnterParams chatEnterParams = new ChatEnterParams();
            ChatEnterParams chatEnterParams2 = invitePasswordParams.LJIILIIL;
            if (chatEnterParams2 != null) {
                enterChatWithFloatMode = chatEnterParams2.getEnterChatWithFloatMode();
            } else {
                enterChatWithFloatMode = false;
            }
            chatEnterParams.setEnterChatWithFloatMode(enterChatWithFloatMode);
            chatEnterParams.setAutoFocus(true);
            chatEnterParams.setWithFastEmoji(true);
            chatEnterParams.setMobParams(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "message"), TuplesKt.to("entrance", "plus_panel"), TuplesKt.to("select_chat_type", "invite_weixin_friend")));
            actionChain.LIZ(iChatRoomServiceLIZIZ.LJLI(context2, actionChain, chatEnterParams, 500L));
        }
        actionChain.LIZIZ(invitePasswordParams.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIJJLI(FragmentActivity activity, C1839010xqa invitePasswordParams, PasswordDetail passwordDetail) {
        String desc;
        PasswordDetail passwordDetail2 = passwordDetail;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        SearchParams.Builder builder = new SearchParams.Builder();
        builder.searchHeightType(SearchHeightType.SHORT);
        builder.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqt
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 3)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((GroupTempDependAbilityServiceImpl$showContactSelectForGroupPasswordDouyinChannel$searchParams$1$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.internal.GroupTempDependAbilityServiceImpl$showContactSelectForGroupPasswordDouyinChannel$searchParams$1$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 25)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.GroupTempDependAbilityServiceImpl$showContactSelectForGroupPasswordDouyinChannel$searchParams$1$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 72), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.GroupTempDependAbilityServiceImpl$showContactSelectForGroupPasswordDouyinChannel$searchParams$1$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 72));
            }
        };
        SearchParams searchParamsBuild = builder.build();
        InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        EntranceParams entranceParams = new EntranceParams(CollectionsKt__CollectionsKt.mutableListOf(C1838960xqV.LIZIZ(interfaceC1838950xqUCreate, null, null, chatEnterParams, false, null, 27)), null, false, 6, null);
        ListParams.Builder builder2 = new ListParams.Builder();
        builder2.showType(ShowType.SHORT);
        builder2.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder2.chatIconLocation("more_share");
        ContactSelectHelper.LIZ.getClass();
        builder2.contactListConfig(ShareConfigRepo.LJI(ContactSelectHelper.LIZIZ, false, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        ListParams listParamsBuild = builder2.build();
        String str = invitePasswordParams.LIZIZ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        C1838770xqC.LIZ.getClass();
        String strLIZ = C1835430xko.LIZ(conversationLJII);
        SharePackage.Builder builder3 = new SharePackage.Builder();
        builder3.LIZIZ = str;
        builder3.itemType("group");
        builder3.LIZJ("conversation_id", str);
        String str2 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        builder3.LIZJ("conversation_icon", strLIZ);
        String string = activity.getString(R.string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder3.LIZJ("app_name", string);
        if ((passwordDetail2 != null || (passwordDetail2 = invitePasswordParams.LIZJ) != null) && (desc = passwordDetail2.getDesc()) != null) {
            str2 = desc;
        }
        TextContent textContentObtain = TextContent.obtain(str2);
        Intrinsics.checkNotNull(textContentObtain, "null cannot be cast to non-null type java.io.Serializable");
        builder3.LIZIZ("share_cur_content", textContentObtain);
        SharePackage sharePackage = new SharePackage(builder3);
        HashMap<String, String> map = new HashMap<>();
        Map<String, String> mapEmptyMap = invitePasswordParams.LJIILJJIL;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(mapEmptyMap);
        ContactParams.Builder builder4 = new ContactParams.Builder();
        builder4.LIZ.LJI = searchParamsBuild;
        builder4.LIZ.LJIIIIZZ = entranceParams;
        builder4.LIZIZ(listParamsBuild);
        builder4.LIZ.LJIIZILJ = sharePackage;
        builder4.LIZ.LJIIJJI = map;
        ContactParams contactParamsBuild = builder4.build();
        int i = ContactSelectFragment.L1;
        C1840390xso.LIZ(activity, contactParamsBuild);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final Object getGroupActionCheck(Integer num, Integer num2, Integer num3, Continuation<? super GroupActionCheckResponse> continuation) {
        CreatorFansGroupApi.LIZ.getClass();
        return CreatorFansGroupApi.Companion.LIZ().getGroupActionCheck(num, num2, num3, continuation);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final Object getGroupPanelInfo(long j, String str, Boolean bool, Continuation<? super GetCreatePanelInfoResponse> continuation) {
        CreatorFansGroupApi.LIZ.getClass();
        return CreatorFansGroupApi.Companion.LIZ().getGroupPanelInfo(j, str, bool, continuation);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIIIZZ(Context context, Long l, boolean z, Function1<? super C1835810xlQ, Unit> function1) {
        String string;
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        c0lkr.LIZLLL = string;
        c0lkr.LJI = "others_homepage";
        c0lkr.LJII = "others_fan_group_list";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(19);
        businessExtra.setNeedHalfScreen(z);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJII(String conversationId, String str, Integer num, FragmentManager fragmentManager, boolean z, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (C1740710vI2.LJ() != null) {
            C1723450uqC.LIZ().LJII(conversationId);
            Fragment groupManagerAddFragment = new GroupManagerAddFragment();
            Bundle bundle = new Bundle();
            FragmentTransaction fragmentTransactionBeginTransaction = null;
            EnterRelationParams.V2.getClass();
            EnterRelationParams enterRelationParams = EnterRelationParams.Companion.LIZ(9, null).LIZ;
            enterRelationParams.A = conversationId;
            enterRelationParams.R = z;
            enterRelationParams.F = "group_manager_settings";
            enterRelationParams.G = str;
            bundle.putParcelable("key_enter_relation_select_params", enterRelationParams);
            groupManagerAddFragment.setArguments(bundle);
            if (fragmentManager != null) {
                fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            }
            if (num != null && fragmentTransactionBeginTransaction != null) {
                int i4 = R.anim.__res_0x7f0101a2;
                if (z) {
                    i2 = R.anim.__res_0x7f0101a2;
                } else {
                    i2 = R.anim.__res_0x7f0101b7;
                }
                int i5 = R.anim.__res_0x7f0101a3;
                if (z) {
                    i3 = R.anim.__res_0x7f0101a3;
                } else {
                    i3 = R.anim.__res_0x7f0101b8;
                    i4 = R.anim.__res_0x7f0101b7;
                    i5 = R.anim.__res_0x7f0101b8;
                }
                fragmentTransactionBeginTransaction.setCustomAnimations(i2, i3, i4, i5);
                fragmentTransactionBeginTransaction.add(num.intValue(), groupManagerAddFragment, "group_manager_add_fragment");
                fragmentTransactionBeginTransaction.addToBackStack("group_manager_add_fragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
