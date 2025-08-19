package com.ss.android.ugc.aweme.im.group.impl.service;

import X.InterfaceC1709440uTb;
import X.InterfaceC1717370ugO;
import X.InterfaceC1718870uio;
import X.InterfaceC1749770vWe;
import X.InterfaceC1836900xnB;
import X.InterfaceC1836980xnJ;
import X.InterfaceC1838920xqR;
import X.InterfaceC1838950xqU;
import X.InterfaceC1848890y6W;
import X.InterfaceC393790FPi;
import X.InterfaceC559180Lph;
import X.InterfaceC576400McN;
import Y.ACListenerS23S1300000_8;
import Y.ADListenerS698S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bd.im.model.share.MobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.localmsg.GroupLocalMessageUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI;
import com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting.GroupAssistantAINoticeConfigModel;
import com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting.GroupAssistantAINoticeData;
import com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting.IMGroupAssistantAINoticeSettings;
import com.ss.android.ugc.aweme.im.group.api.IGroupBizService;
import com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumMediaCardRequestHandler;
import com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumSireCell;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumMorePopover;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController;
import com.ss.android.ugc.aweme.im.group.impl.business.create.GroupListActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.create.config.exp.IMCreateGroupPanelTopCellSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.create.config.exp.IMCreateGroupShareQrcodeExp;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.CreateGroupShareEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswQQCreateOrInviteGroupEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswWeChatCreateOrInviteGroupEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker;
import com.ss.android.ugc.aweme.im.group.impl.business.create.picker.chain.CreateGroupChainAction;
import com.ss.android.ugc.aweme.im.group.impl.business.create.topEntrance.TopEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.quit.LeaveGroupHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAssistantAIDetailDialog;
import com.ss.android.ugc.aweme.im.group.impl.common.exp.GroupMsgPublishExp;
import com.ss.android.ugc.aweme.im.group.impl.common.util.GroupContactLaunchHelper;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.JoinServiceImpl;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.SettingServiceImpl;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.ShareGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class GroupBizServiceImpl implements IGroupBizService {
    public static volatile GroupBizServiceImpl LIZ;

    public static GroupBizServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (GroupBizServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GroupBizServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC559180Lph LIZ() {
        return CollectServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1836900xnB LIZIZ() {
        return new InterfaceC1836900xnB() { // from class: X.0xkl
            @Override // X.InterfaceC1836900xnB
            public final void LIZ(String enterFrom, String enterMethod, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1835370xki c1835370xki = new C1835370xki(enterFrom, enterMethod) { // from class: X.0xkk
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("im_group_apply_entrance_show", enterFrom, enterMethod);
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    }
                };
                c1835370xki.LIZLLL(extra);
                c1835370xki.report();
            }

            @Override // X.InterfaceC1836900xnB
            public final void LIZIZ(final String enterFrom, final String enterMethod, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1835370xki c1835370xki = new C1835370xki(enterFrom, enterMethod) { // from class: X.0xkm
                    @Override // X.C1835370xki
                    public final List<String> LJI() {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"join_group_method", "source_type"});
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("im_group_apply", enterFrom, enterMethod);
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    }
                };
                c1835370xki.LIZLLL(extra);
                c1835370xki.report();
            }

            @Override // X.InterfaceC1836900xnB
            public final void LIZJ(final String enterFrom, final String enterMethod, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1835370xki c1835370xki = new C1835370xki(enterFrom, enterMethod) { // from class: X.0xkn
                    @Override // X.C1835370xki
                    public final List<String> LJI() {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"button_name", "join_group_method"});
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("im_group_apply_panel_click", enterFrom, enterMethod);
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    }
                };
                c1835370xki.LIZLLL(extra);
                c1835370xki.report();
            }

            @Override // X.InterfaceC1836900xnB
            public final void LIZLLL(String enterFrom, String enterMethod, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1835370xki c1835370xki = new C1835370xki(enterFrom, enterMethod) { // from class: X.0xkj
                    @Override // X.C1835370xki
                    public final List<String> LJI() {
                        return CollectionsKt__CollectionsJVMKt.listOf("button_name");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("im_group_apply_panel_show", enterFrom, enterMethod);
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    }
                };
                c1835370xki.LIZLLL(extra);
                c1835370xki.report();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1848890y6W LIZJ() {
        return new InterfaceC1848890y6W() { // from class: X.0vUg
            @Override // X.InterfaceC1848890y6W
            public final void LJFF() {
            }

            @Override // X.InterfaceC1848890y6W
            public final void LJIIIIZZ() {
                C531960Kmt c531960Kmt = C531960Kmt.LIZ;
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJIILIIL() {
                return PlatformAbility.LIZIZ.getProfile().LJIIIZ(C0FQE.LIZIZ());
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJII(Conversation conversation) {
                return C0KJZ.LIZ(conversation);
            }

            @Override // X.InterfaceC1848890y6W
            public final String LIZJ(String str) {
                return ConversationExtKt.LJJJJ(C1723450uqC.LIZ().LJII(str));
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJIIL(String str) {
                return C0KJZ.LIZ(C1723450uqC.LIZ().LJII(str));
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LIZIZ(String str) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (conversationLJII == null || !conversationLJII.isMember() || C0KJZ.LIZ(conversationLJII) || conversationLJII.isDissolved()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJIIIZ(Conversation conversation) {
                if (conversation != null && conversation.isGroupChat() && conversation.isMember()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJIIJ(Conversation conversation) {
                if (conversation == null || !conversation.isMember() || C0KJZ.LIZ(conversation) || conversation.isDissolved()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJIIJJI(String str) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (conversationLJII != null && ConversationExtKt.LLILZIL(conversationLJII)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LIZ(IMConversation iMConversation) {
                if (iMConversation == null || !iMConversation.isMember() || ((iMConversation.isGroupChat() && iMConversation.getCoreInfo() != null && iMConversation.getCoreInfo().getExt() != null && Intrinsics.areEqual(iMConversation.getCoreInfo().getExt().get("a:s_banned"), ProfileManager.VERSION)) || iMConversation.isDissolved())) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1848890y6W
            public final boolean LJ(Conversation conversation) {
                String str;
                Map<String, String> ext;
                if (conversation != null) {
                    if (conversation.isGroupChat()) {
                        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
                            str = ext.get("a:dissolve_history_invisible");
                        } else {
                            str = null;
                        }
                        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1848890y6W
            public final int LJI(Conversation conversation) {
                String str;
                if (conversation == null || !conversation.isGroupChat() || conversation.getCoreInfo() == null || conversation.getCoreInfo().getExt() == null || (str = conversation.getCoreInfo().getExt().get("a:s_punish_info")) == null || StringsKt__StringsKt.isBlank(str)) {
                    return 0;
                }
                JSONObject jSONObject = new JSONObject(str);
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "group_mute_status");
                int iOptInt = jSONObject.optInt("group_mute_tip");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(conversation.getConversationId());
                sb.append(" isGroupMute:");
                sb.append(i);
                sb.append(" muteTips:");
                sb.append(iOptInt);
                IMLog.i("im_group", StringBuilderCache.release(sb));
                if (iOptInt == 1) {
                    return 3;
                }
                if (i != 1) {
                    return 0;
                }
                if (JSONObjectProtectorUtils.getLong(jSONObject, "group_mute_duration") == -1) {
                    return 2;
                }
                return 1;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC1848890y6W
            public final String LIZLLL(String groupTypeIndex) {
                Intrinsics.checkNotNullParameter(groupTypeIndex, "groupTypeIndex");
                int iHashCode = groupTypeIndex.hashCode();
                if (iHashCode != 50) {
                    if (iHashCode != 55) {
                        if (iHashCode != 57) {
                            if (iHashCode != 52) {
                                if (iHashCode != 53) {
                                    switch (iHashCode) {
                                        case 1567:
                                            if (!groupTypeIndex.equals("10")) {
                                                return LiveAudienceAvatarConfig.DEFAULT;
                                            }
                                            return "circle";
                                        case 1568:
                                            if (!groupTypeIndex.equals("11")) {
                                                return LiveAudienceAvatarConfig.DEFAULT;
                                            }
                                            return "live_song_v2";
                                        case 1569:
                                            if (!groupTypeIndex.equals("12")) {
                                                return LiveAudienceAvatarConfig.DEFAULT;
                                            }
                                            return "cloud_game_group";
                                        default:
                                            return LiveAudienceAvatarConfig.DEFAULT;
                                    }
                                }
                                if (!groupTypeIndex.equals("5")) {
                                    return LiveAudienceAvatarConfig.DEFAULT;
                                }
                                return "creator_fans";
                            }
                            if (!groupTypeIndex.equals("4")) {
                                return LiveAudienceAvatarConfig.DEFAULT;
                            }
                            return "class_group";
                        }
                        if (!groupTypeIndex.equals(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                            return LiveAudienceAvatarConfig.DEFAULT;
                        }
                        return "face_to_face";
                    }
                    if (!groupTypeIndex.equals("7")) {
                        return LiveAudienceAvatarConfig.DEFAULT;
                    }
                    return "live_song_v1";
                }
                if (!groupTypeIndex.equals("2")) {
                    return LiveAudienceAvatarConfig.DEFAULT;
                }
                return "fans";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC576400McN LIZLLL() {
        return new InterfaceC576400McN() { // from class: X.0LfZ
            @Override // X.InterfaceC576400McN
            public final SharedAlbumDataController LIZLLL() {
                return SharedAlbumDataController.LIZ;
            }

            @Override // X.InterfaceC576400McN
            public final void permission() {
            }

            @Override // X.InterfaceC576400McN
            public final boolean LJFF() {
                return C1740710vI2.LJ() instanceof InterfaceC1496805ml;
            }

            @Override // X.InterfaceC576400McN
            public final SharedAlbumMorePopover LJIIIIZZ() {
                return new SharedAlbumMorePopover();
            }

            @Override // X.InterfaceC576400McN
            public final SharedAlbumMediaCardRequestHandler LIZJ() {
                if (C399130Fe8.LIZ()) {
                    return new SharedAlbumMediaCardRequestHandler();
                }
                return null;
            }

            @Override // X.InterfaceC576400McN
            public final void LJ(Aweme aweme) {
                List<Integer> list = C575280MaZ.LIZ;
                Message messageLIZJ = C575280MaZ.LIZJ(aweme, true);
                if (messageLIZJ == null) {
                    C556850Llw.LIZ("sendAwemeSharedAlbumLog error", null);
                    return;
                }
                String conversationId = messageLIZJ.getConversationId();
                conversationId.toString();
                C555430Lje.LIZIZ(conversationId, C555430Lje.LIZ(aweme), false);
            }

            @Override // X.InterfaceC576400McN
            public final SharedAlbumSireCell LIZIZ(int i, ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new SharedAlbumSireCell(i, parentView);
            }

            @Override // X.InterfaceC576400McN
            public final boolean LJII(Integer num, Integer num2) {
                if (num != null && num.intValue() == 83 && num2 != null) {
                    if (num2.intValue() == 8309 || num2.intValue() == 8308) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC576400McN
            public final String LJI(Integer num, String str) {
                String strLJFF;
                String strLJFF2;
                if (num != null && num.intValue() == 8309) {
                    if (CollectServiceImpl.LIZ.LJII(str)) {
                        strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1140c6);
                    } else {
                        strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114aa5);
                    }
                    Intrinsics.checkNotNull(strLJFF2);
                    return strLJFF2;
                }
                if (CollectServiceImpl.LIZ.LJII(str)) {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1140c5);
                } else {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aa4);
                }
                Intrinsics.checkNotNull(strLJFF);
                return strLJFF;
            }

            @Override // X.InterfaceC576400McN
            public final void LIZ(long j, String errorCode, boolean z) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                C1849320y7D c1849320y7DLJI = PlatformAbility.LIZIZ.getMobEvent().LJI();
                c1849320y7DLJI.LJJIFFI("type", UGCMonitor.TYPE_VIDEO);
                c1849320y7DLJI.LJIJJLI(j, "duration");
                c1849320y7DLJI.LJIL(z ? 1 : 0, "success");
                c1849320y7DLJI.LJJIFFI("error_code", errorCode);
                C1866710yZG.LJFF("im_friend_album_decryption_performance", c1849320y7DLJI.builder());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1718870uio LJ() {
        return new InterfaceC1718870uio() { // from class: X.0uiz
            @Override // X.InterfaceC1718870uio
            public final GroupLocalMessageUI LIZ(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                return new GroupLocalMessageUI(ripsContext, null);
            }

            @Override // X.InterfaceC1718870uio
            public final GroupInputUI LIZIZ(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                return new GroupInputUI(ripsContext);
            }

            @Override // X.InterfaceC1718870uio
            public final GroupAtUI LIZJ(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                return new GroupAtUI(ripsContext);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1749770vWe LJFF() {
        return SettingServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1838920xqR LJI() {
        return new InterfaceC1838920xqR() { // from class: X.0xqk
            @Override // X.InterfaceC1838920xqR
            public final void jg() {
            }

            @Override // X.InterfaceC1838920xqR
            public final void LIZ(C1750440vXj params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1750360vXb.LIZIZ(params);
            }

            @Override // X.InterfaceC1838920xqR
            public final void LIZIZ(C1056600dUd p) {
                Intrinsics.checkNotNullParameter(p, "p");
                CommentGroupChatHelper.LIZ(p);
            }

            @Override // X.InterfaceC1838920xqR
            public final void LJIIJJI(C1833860xiH params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1839560xrT.LIZ(params);
            }

            @Override // X.InterfaceC1838920xqR
            public final boolean LIZLLL(String str) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (conversationLJII == null || !ConversationExtKt.LLILZ(conversationLJII) || ConversationExtKt.LJJIIZ(conversationLJII) == 1) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1838920xqR
            public final boolean LJIIJ(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (C1750360vXb.LIZ(conversationId) <= 0) {
                    IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "supportGroupLink exp not support", null);
                    return false;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                if (!ConversationExtKt.LLIIII(conversationLJII)) {
                    IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "supportGroupLink isGroupStatusValid not support", null);
                    return false;
                }
                if (conversationLJII != null && ConversationExtKt.LLILZ(conversationLJII)) {
                    if (ConversationExtKt.LJJIIJZLJL(conversationLJII) == 0) {
                        IMKevaConfig.Companion.getClass();
                        GroupLinkInfo imGroupLinkInfo = C1750190vXK.LIZ().getImGroupLinkInfo(conversationId);
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_LINK;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("supportGroupLink localGroupLinkInfo:");
                        sb.append(imGroupLinkInfo);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (imGroupLinkInfo != null) {
                            return imGroupLinkInfo.getShowShareLinkButton();
                        }
                        return true;
                    }
                    IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "supportGroupLink GroupInfoPermission not support", null);
                    return false;
                }
                IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "supportGroupLink isPublicGroupCategory not support", null);
                return false;
            }

            @Override // X.InterfaceC1838920xqR
            public final void LJII(Activity activity, C1839120xql params) {
                boolean z;
                String strLJJJJ;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(params, "params");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZ);
                boolean zLLILL = ConversationExtKt.LLILL(conversationLJII);
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                boolean zLJIILJJIL = GroupConfigsManager.LJIILJJIL(conversationLJII);
                boolean zLLIIIL = GroupConfigsManager.LLIIIL(conversationLJII);
                if (GroupConfigsManager.LLI(conversationLJII) && ConversationExtKt.LLILL(conversationLJII)) {
                    z = true;
                } else {
                    z = false;
                }
                ShareGroupParams shareGroupParams = new ShareGroupParams(true, zLLILL, zLJIILJJIL, zLLIIIL, z);
                String conversationId = params.LIZ;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C970390bFa.LIZ.put(conversationId, 0);
                IShareAbility share = PlatformAbility.LIZIZ.getShare();
                String str = params.LIZ;
                String str2 = params.LIZIZ;
                String str3 = params.LIZJ;
                String str4 = params.LIZLLL;
                boolean z2 = params.LJ;
                boolean z3 = params.LJFF;
                String str5 = params.LJI;
                String str6 = params.LJII;
                String str7 = params.LJIIIIZZ;
                if (conversationLJII == null || (strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII)) == null) {
                    strLJJJJ = "";
                }
                share.shareGroup(activity, str, str2, new MobParams(str6, str7, strLJJJJ), z2, str4, str3, z3, str5, shareGroupParams);
            }

            @Override // X.InterfaceC1838920xqR
            public final void LIZJ(Context context, C1839130xqm params) {
                String icon;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZ);
                if (conversationLJII == null) {
                    return;
                }
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("group");
                builder.LIZIZ = conversationLJII.getConversationId();
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                String name = null;
                if (coreInfo != null) {
                    name = coreInfo.getName();
                }
                String str = "";
                if (name == null) {
                    name = "";
                }
                builder.LIZJ = name;
                Bundle bundle = builder.LJIIJ;
                Bundle bundle2 = params.LIZLLL;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                String conversationId = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                builder.LIZJ("conversation_id", conversationId);
                ConversationCoreInfo coreInfo2 = conversationLJII.getCoreInfo();
                if (coreInfo2 == null || (icon = coreInfo2.getIcon()) == null) {
                    icon = "";
                }
                builder.LIZJ("conversation_icon", icon);
                String string = context.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                builder.LIZJ("app_name", string);
                String str2 = params.LIZIZ;
                if (str2 == null) {
                    str2 = "message";
                }
                builder.LIZJ("enter_from", str2);
                String str3 = params.LIZJ;
                if (str3 != null) {
                    str = str3;
                }
                builder.LIZJ("enter_method", str);
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                builder.LIZLLL("key_invite_group_card_new_style", GroupConfigsManager.LJL(conversationLJII));
                PlatformAbility.LIZIZ.getShare().executeSharePlatformQRCodeAction(context, new SharePackage(builder));
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x003d A[PHI: r3
              0x003d: PHI (r3v6 boolean) = (r3v1 boolean), (r3v0 boolean) binds: [B:49:0x0088, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1838920xqR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(android.content.Context r12, final X.InterfaceC1838970xqW r13) {
                /*
                    r11 = this;
                    java.lang.String r0 = "context"
                    r2 = r12
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    r9 = 0
                    if (r13 == 0) goto Lae
                    X.0xsS r0 = r13.getPageData()
                    if (r0 == 0) goto Lae
                    com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment r0 = r0.LIZ
                    com.ss.android.ugc.aweme.im.service.model.ContactParams r1 = r0.r
                L13:
                    r3 = 1
                    if (r1 == 0) goto L94
                    com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r1.LJIIIZ
                    if (r0 == 0) goto L94
                    boolean r0 = r0.LJJ
                    if (r0 != r3) goto L94
                    X.0xsS r0 = r13.getPageData()
                    java.util.List r0 = r0.LIZJ()
                    if (r0 == 0) goto L2e
                    java.util.List r8 = kotlin.collections.CollectionsKt.toMutableList(r0)
                    if (r8 != 0) goto L33
                L2e:
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r8.<init>()
                L33:
                    if (r1 == 0) goto L87
                    X.0xrU r0 = r1.LIZ
                    if (r0 == 0) goto L87
                    java.lang.Integer r0 = r0.LIZIZ
                    if (r0 != 0) goto L87
                L3d:
                    X.0xrY r4 = r1.LIZIZ
                    X.0xrU r0 = r1.LIZ
                    if (r0 == 0) goto L8b
                    java.lang.Integer r5 = r0.LIZIZ
                L45:
                    com.ss.android.ugc.aweme.sharer.ui.SharePackage r6 = r1.LJIIZILJ
                    com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r1.LJIIIZ
                    if (r0 == 0) goto L8f
                    com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig r0 = r0.LIZ
                    if (r0 == 0) goto L8f
                    java.util.List<X.0xrp> r0 = r0.LIZ
                    if (r0 == 0) goto L8f
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    X.0xrp r0 = (X.C1839780xrp) r0
                    if (r0 == 0) goto L8f
                    java.util.List<X.0xu7> r0 = r0.LIZ
                    if (r0 == 0) goto L8f
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    X.0xu7 r0 = (X.C1841200xu7) r0
                    if (r0 == 0) goto L8f
                    java.util.List<X.0xth> r7 = r0.LJ
                    if (r7 == 0) goto L8f
                L6b:
                    if (r13 == 0) goto L7d
                    X.0xsS r0 = r13.getPageData()
                    if (r0 == 0) goto L7d
                    com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment r0 = r0.LIZ
                    X.0xsf r0 = r0.z
                    if (r0 == 0) goto L7d
                    X.0b16 r9 = r0.LIZ()
                L7d:
                    X.0xrf r10 = new X.0xrf
                    r10.<init>()
                    r1 = r11
                    r1.LJIIIIZZ(r2, r3, r4, r5, r6, r7, r8, r9, r10)
                    return
                L87:
                    r3 = 0
                    if (r1 != 0) goto L3d
                    r4 = r9
                L8b:
                    r5 = r9
                    if (r1 != 0) goto L45
                    r6 = r9
                L8f:
                    java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
                    goto L6b
                L94:
                    if (r13 == 0) goto La8
                    X.0xsS r0 = r13.getPageData()
                    if (r0 == 0) goto La8
                    java.util.List r0 = r0.LIZ()
                    if (r0 == 0) goto La8
                    java.util.List r8 = kotlin.collections.CollectionsKt.toMutableList(r0)
                    if (r8 != 0) goto L33
                La8:
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r8.<init>()
                    goto L33
                Lae:
                    r1 = r9
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1839110xqk.LJ(android.content.Context, X.0xqW):void");
            }

            @Override // X.InterfaceC1838920xqR
            public final void LJFF(List data, String str, ShareParams shareParams, Function1 panelDestoryCallback) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(panelDestoryCallback, "panelDestoryCallback");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    new C1841120xtz(data, str, shareParams, panelDestoryCallback).LJIIIIZZ(topActivity);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
            @Override // X.InterfaceC1838920xqR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.content.Context r11, X.C1839010xqa r12, kotlin.jvm.functions.Function1<? super com.google.android.material.bottomsheet.BottomSheetDialog, java.lang.Boolean> r13, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r14) {
                /*
                    Method dump skipped, instructions count: 423
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1839110xqk.LJI(android.content.Context, X.0xqa, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
            }

            @Override // X.InterfaceC1838920xqR
            public final void LJIIIZ(Context context, ShareParams shareParams, CreateGroupParams createGroupParams, ChatEnterParams chatEnterParams, Function0<Unit> dismissCaller) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dismissCaller, "dismissCaller");
                PlatformAbility.LIZIZ.getShare().showCreateGroupShareQrCodeDialog(context, shareParams, createGroupParams, chatEnterParams, dismissCaller);
            }

            @Override // X.InterfaceC1838920xqR
            public final void LJIIIIZZ(Context context, boolean z, C1839610xrY c1839610xrY, Integer num, SharePackage sharePackage, List<C1840940xth> oldFilterList, List<IMContact> defaultSharedSelectedList, C961410b16 c961410b16, IContactSelectFragmentDismissListener dismssListener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(oldFilterList, "oldFilterList");
                Intrinsics.checkNotNullParameter(defaultSharedSelectedList, "defaultSharedSelectedList");
                Intrinsics.checkNotNullParameter(dismssListener, "dismssListener");
                GroupContactLaunchHelper.LIZ.getClass();
                GroupContactLaunchHelper.LIZ(context, z, c1839610xrY, num, sharePackage, oldFilterList, defaultSharedSelectedList, c961410b16, dismssListener);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1717370ugO LJII() {
        return new InterfaceC1717370ugO() { // from class: X.0FXx
            @Override // X.InterfaceC1717370ugO
            public final int LJFF() {
                GroupAssistantAINoticeData publicUnread = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicUnread();
                if (publicUnread != null) {
                    return publicUnread.getCount();
                }
                return 5;
            }

            @Override // X.InterfaceC1717370ugO
            public final boolean LIZ(String convId) {
                Intrinsics.checkNotNullParameter(convId, "convId");
                return C397460FbR.LIZ(convId);
            }

            @Override // X.InterfaceC1717370ugO
            public final boolean LJI(String str) {
                if (str == null) {
                    str = "";
                }
                return C397460FbR.LIZIZ(str);
            }

            @Override // X.InterfaceC1717370ugO
            public final void LJII(Conversation conversation) {
                new GroupBaseEvent<C0FSM>(conversation) { // from class: X.0FSM
                    @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
                    public final GroupBaseEvent LJIIJJI() {
                        return this;
                    }
                }.report();
            }

            @Override // X.InterfaceC1717370ugO
            public final void LIZLLL(final Message message) {
                if (message != null && message.getMsgStatus() == 2) {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0FXy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Conversation conversationLJII;
                            int count;
                            String content;
                            String highLight;
                            int count2;
                            String content2;
                            String highLight2;
                            if (C20456814uR.LIZIZ(message) && message.isSelf() && (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) != null && ConversationExtKt.LLILL(conversationLJII)) {
                                String conversationId = message.getConversationId();
                                String str = "";
                                if (conversationId == null) {
                                    conversationId = "";
                                }
                                if (C397460FbR.LIZ(conversationId)) {
                                    String conversationId2 = message.getConversationId();
                                    if (conversationId2 == null) {
                                        conversationId2 = "";
                                    }
                                    if (!C397460FbR.LIZIZ(conversationId2)) {
                                        SystemContent systemContentLIZ = null;
                                        String schema = null;
                                        SystemContent systemContentLIZ2 = null;
                                        String schema2 = null;
                                        if (ConversationExtKt.LLILZ(conversationLJII)) {
                                            IMKevaConfig.Companion.getClass();
                                            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
                                            String conversationId3 = conversationLJII.getConversationId();
                                            if (conversationId3 == null) {
                                                conversationId3 = "";
                                            }
                                            if (!iMKevaConfigLIZ.isPublicGroupAIGuideNoticeShown(conversationId3)) {
                                                IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
                                                String conversationId4 = conversationLJII.getConversationId();
                                                if (conversationId4 == null) {
                                                    conversationId4 = "";
                                                }
                                                int pubGroupAIGuideNoticeMsgCnt = iMKevaConfigLIZ2.getPubGroupAIGuideNoticeMsgCnt(conversationId4) + 1;
                                                GroupAssistantAINoticeData publicSend = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicSend();
                                                if (publicSend != null) {
                                                    count2 = publicSend.getCount();
                                                } else {
                                                    count2 = 1;
                                                }
                                                if (pubGroupAIGuideNoticeMsgCnt >= count2) {
                                                    IMKevaConfig iMKevaConfigLIZ3 = C1750190vXK.LIZ();
                                                    String conversationId5 = conversationLJII.getConversationId();
                                                    if (conversationId5 == null) {
                                                        conversationId5 = "";
                                                    }
                                                    iMKevaConfigLIZ3.setPublicGroupAIGuideNoticeShown(conversationId5, true);
                                                    String conversationId6 = conversationLJII.getConversationId();
                                                    if (conversationId6 != null) {
                                                        str = conversationId6;
                                                    }
                                                    if (IMGroupAssistantAINoticeSettings.LIZIZ().getPublicSend() != null) {
                                                        GroupAssistantAINoticeData publicSend2 = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicSend();
                                                        if (publicSend2 != null) {
                                                            content2 = publicSend2.getContent();
                                                        } else {
                                                            content2 = null;
                                                        }
                                                        GroupAssistantAINoticeData publicSend3 = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicSend();
                                                        if (publicSend3 != null) {
                                                            highLight2 = publicSend3.getHighLight();
                                                        } else {
                                                            highLight2 = null;
                                                        }
                                                        GroupAssistantAINoticeData publicSend4 = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicSend();
                                                        if (publicSend4 != null) {
                                                            schema = publicSend4.getSchema();
                                                        }
                                                        systemContentLIZ2 = IMGroupAssistantAINoticeSettings.LIZ(9991, content2, highLight2, schema, str, "owner_send_messages_to_activate");
                                                    }
                                                    C560310LrW.LIZ(conversationLJII, systemContentLIZ2);
                                                    return;
                                                }
                                                IMKevaConfig iMKevaConfigLIZ4 = C1750190vXK.LIZ();
                                                String conversationId7 = conversationLJII.getConversationId();
                                                if (conversationId7 != null) {
                                                    str = conversationId7;
                                                }
                                                iMKevaConfigLIZ4.setPubGroupAIGuideNoticeMsgCnt(str, pubGroupAIGuideNoticeMsgCnt);
                                                return;
                                            }
                                        }
                                        if (ConversationExtKt.LLJJ(conversationLJII)) {
                                            IMKevaConfig.Companion.getClass();
                                            IMKevaConfig iMKevaConfigLIZ5 = C1750190vXK.LIZ();
                                            String conversationId8 = conversationLJII.getConversationId();
                                            if (conversationId8 == null) {
                                                conversationId8 = "";
                                            }
                                            if (!iMKevaConfigLIZ5.isSocialGroupAIGuideNoticeShown(conversationId8)) {
                                                IMKevaConfig iMKevaConfigLIZ6 = C1750190vXK.LIZ();
                                                String conversationId9 = conversationLJII.getConversationId();
                                                if (conversationId9 == null) {
                                                    conversationId9 = "";
                                                }
                                                int socialGroupAIGuideNoticeMsgCnt = iMKevaConfigLIZ6.getSocialGroupAIGuideNoticeMsgCnt(conversationId9) + 1;
                                                GroupAssistantAINoticeData socialSend = IMGroupAssistantAINoticeSettings.LIZIZ().getSocialSend();
                                                if (socialSend != null) {
                                                    count = socialSend.getCount();
                                                } else {
                                                    count = 1;
                                                }
                                                if (socialGroupAIGuideNoticeMsgCnt >= count) {
                                                    IMKevaConfig iMKevaConfigLIZ7 = C1750190vXK.LIZ();
                                                    String conversationId10 = conversationLJII.getConversationId();
                                                    if (conversationId10 == null) {
                                                        conversationId10 = "";
                                                    }
                                                    iMKevaConfigLIZ7.setSocialGroupAIGuideNoticeShown(conversationId10, true);
                                                    String conversationId11 = conversationLJII.getConversationId();
                                                    if (conversationId11 != null) {
                                                        str = conversationId11;
                                                    }
                                                    if (IMGroupAssistantAINoticeSettings.LIZIZ().getSocialSend() != null) {
                                                        GroupAssistantAINoticeData socialSend2 = IMGroupAssistantAINoticeSettings.LIZIZ().getSocialSend();
                                                        if (socialSend2 != null) {
                                                            content = socialSend2.getContent();
                                                        } else {
                                                            content = null;
                                                        }
                                                        GroupAssistantAINoticeData socialSend3 = IMGroupAssistantAINoticeSettings.LIZIZ().getSocialSend();
                                                        if (socialSend3 != null) {
                                                            highLight = socialSend3.getHighLight();
                                                        } else {
                                                            highLight = null;
                                                        }
                                                        GroupAssistantAINoticeData socialSend4 = IMGroupAssistantAINoticeSettings.LIZIZ().getSocialSend();
                                                        if (socialSend4 != null) {
                                                            schema2 = socialSend4.getSchema();
                                                        }
                                                        systemContentLIZ = IMGroupAssistantAINoticeSettings.LIZ(9992, content, highLight, schema2, str, "owner_send_messages_to_activate");
                                                    }
                                                    C560310LrW.LIZ(conversationLJII, systemContentLIZ);
                                                    return;
                                                }
                                                IMKevaConfig iMKevaConfigLIZ8 = C1750190vXK.LIZ();
                                                String conversationId12 = conversationLJII.getConversationId();
                                                if (conversationId12 != null) {
                                                    str = conversationId12;
                                                }
                                                iMKevaConfigLIZ8.setSocialGroupAIGuideNoticeMsgCnt(str, socialGroupAIGuideNoticeMsgCnt);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            }

            @Override // X.InterfaceC1717370ugO
            public final void LIZIZ(Conversation conversation) {
                String content;
                String highLight;
                if (conversation != null) {
                    GroupAssistantAINoticeConfigModel groupAssistantAINoticeConfigModel = IMGroupAssistantAINoticeSettings.LIZ;
                    String conversationId = conversation.getConversationId();
                    if (conversationId == null) {
                        conversationId = "";
                    }
                    SystemContent systemContentLIZ = null;
                    String schema = null;
                    if (IMGroupAssistantAINoticeSettings.LIZIZ().getPublicUnread() != null) {
                        GroupAssistantAINoticeData publicUnread = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicUnread();
                        if (publicUnread != null) {
                            content = publicUnread.getContent();
                        } else {
                            content = null;
                        }
                        GroupAssistantAINoticeData publicUnread2 = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicUnread();
                        if (publicUnread2 != null) {
                            highLight = publicUnread2.getHighLight();
                        } else {
                            highLight = null;
                        }
                        GroupAssistantAINoticeData publicUnread3 = IMGroupAssistantAINoticeSettings.LIZIZ().getPublicUnread();
                        if (publicUnread3 != null) {
                            schema = publicUnread3.getSchema();
                        }
                        systemContentLIZ = IMGroupAssistantAINoticeSettings.LIZ(9990, content, highLight, schema, conversationId, "multiple_unread_messages");
                    }
                    C560310LrW.LIZ(conversation, systemContentLIZ);
                }
            }

            @Override // X.InterfaceC1717370ugO
            public final void LIZJ(Conversation conversation, String selectedUid) {
                Intrinsics.checkNotNullParameter(selectedUid, "selectedUid");
                C0FSO.LIZ(conversation, selectedUid, "long_press_head");
            }

            @Override // X.InterfaceC1717370ugO
            public final void LJ(String str, List<String> secUidList) {
                Intrinsics.checkNotNullParameter(secUidList, "secUidList");
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZLLL = secUidList;
                c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "AIServiceImpl-updateAIBots";
                IMUserRepository.LJIILLIIL(userRequestParam, null);
                if (str == null) {
                    str = "";
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (conversationLJII != null) {
                    ConversationExtKt.LLLII(conversationLJII, "im:group_available_bots", CollectionsKt___CollectionsKt.joinToString$default(secUidList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), true);
                }
            }

            @Override // X.InterfaceC1717370ugO
            public final void LJIIIIZZ(Conversation conversation, Context context, String uid) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uid, "uid");
                FragmentActivity fragmentActivity = (FragmentActivity) C0FXG.LIZIZ(context, FragmentActivity.class);
                if (fragmentActivity == null) {
                    return;
                }
                C394270FRe c394270FRe = GroupAssistantAIDetailDialog.Companion;
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c394270FRe.getClass();
                GroupAssistantAIDetailDialog groupAssistantAIDetailDialog = new GroupAssistantAIDetailDialog();
                Bundle bundle = new Bundle();
                bundle.putString("uid", uid);
                bundle.putSerializable("conversation", conversation);
                groupAssistantAIDetailDialog.setArguments(bundle);
                groupAssistantAIDetailDialog.show(supportFragmentManager, "GroupAssistantAIDetailDialog");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1709440uTb config() {
        return new InterfaceC1709440uTb() { // from class: X.0uix
            @Override // X.InterfaceC1709440uTb
            public final boolean LIZ(String str) {
                C1719090ujA c1719090ujALJIJI = IMMsgPublishConfigSetting.LIZJ().LJIJI();
                if ((c1719090ujALJIJI != null && c1719090ujALJIJI.LIZ()) || ((C561790Ltu) GroupMsgPublishExp.LIZIZ.getValue()).LIZJ(str)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709440uTb
            public final boolean LIZIZ(String str) {
                C1719090ujA c1719090ujALJIJI = IMMsgPublishConfigSetting.LIZJ().LJIJI();
                if ((c1719090ujALJIJI != null && c1719090ujALJIJI.LIZ()) || ((C561790Ltu) GroupMsgPublishExp.LIZIZ.getValue()).LIZIZ(str)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1838950xqU create() {
        return new InterfaceC1838950xqU() { // from class: X.0xqO
            @Override // X.InterfaceC1838950xqU
            public final int LJIILIIL() {
                return ((Number) IMCreateGroupShareQrcodeExp.LIZ.getValue()).intValue();
            }

            @Override // X.InterfaceC1838950xqU
            public final String LJIIIIZZ() {
                int iIntValue = ((Number) IMCreateGroupShareQrcodeExp.LIZ.getValue()).intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            return null;
                        }
                        return "group_video_qr_code";
                    }
                    return "video_group_qr_code";
                }
                return "group_qr_code";
            }

            @Override // X.InterfaceC1838950xqU
            public final String LIZIZ() {
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellItem groupListEntrance;
                String title;
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig createGroupPanelTopCellConfig = (IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig) IMCreateGroupPanelTopCellSetting.LIZIZ.getValue();
                if (createGroupPanelTopCellConfig == null || (groupListEntrance = createGroupPanelTopCellConfig.getGroupListEntrance()) == null || (title = groupListEntrance.getTitle()) == null) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11492a);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                return title;
            }

            @Override // X.InterfaceC1838950xqU
            public final String LJII() {
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellItem publicGroupCreateEntrance;
                String subTitle;
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig createGroupPanelTopCellConfig = (IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig) IMCreateGroupPanelTopCellSetting.LIZIZ.getValue();
                if (createGroupPanelTopCellConfig == null || (publicGroupCreateEntrance = createGroupPanelTopCellConfig.getPublicGroupCreateEntrance()) == null || (subTitle = publicGroupCreateEntrance.getSubTitle()) == null) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114695);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                return subTitle;
            }

            @Override // X.InterfaceC1838950xqU
            public final String LJIIIZ() {
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellItem publicGroupCreateEntrance;
                String title;
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig createGroupPanelTopCellConfig = (IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig) IMCreateGroupPanelTopCellSetting.LIZIZ.getValue();
                if (createGroupPanelTopCellConfig == null || (publicGroupCreateEntrance = createGroupPanelTopCellConfig.getPublicGroupCreateEntrance()) == null || (title = publicGroupCreateEntrance.getTitle()) == null) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113de1);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                return title;
            }

            @Override // X.InterfaceC1838950xqU
            public final String LJIIJJI() {
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellItem f2fGroupCreateEntrance;
                String subTitle;
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig createGroupPanelTopCellConfig = (IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig) IMCreateGroupPanelTopCellSetting.LIZIZ.getValue();
                if (createGroupPanelTopCellConfig == null || (f2fGroupCreateEntrance = createGroupPanelTopCellConfig.getF2fGroupCreateEntrance()) == null || (subTitle = f2fGroupCreateEntrance.getSubTitle()) == null) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113ddc);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                return subTitle;
            }

            @Override // X.InterfaceC1838950xqU
            public final String LJIILL() {
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellItem f2fGroupCreateEntrance;
                String title;
                IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig createGroupPanelTopCellConfig = (IMCreateGroupPanelTopCellSetting.CreateGroupPanelTopCellConfig) IMCreateGroupPanelTopCellSetting.LIZIZ.getValue();
                if (createGroupPanelTopCellConfig == null || (f2fGroupCreateEntrance = createGroupPanelTopCellConfig.getF2fGroupCreateEntrance()) == null || (title = f2fGroupCreateEntrance.getTitle()) == null) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113f04);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                return title;
            }

            @Override // X.InterfaceC1838950xqU
            public final PswQQCreateOrInviteGroupEntrance LJFF(Map map) {
                return new PswQQCreateOrInviteGroupEntrance(map);
            }

            @Override // X.InterfaceC1838950xqU
            public final TopEntrance LJI(boolean z) {
                return new TopEntrance(z, true);
            }

            @Override // X.InterfaceC1838950xqU
            public final void LIZ(C1838900xqP params) {
                String str;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(params, "params");
                String str4 = params.LIZ;
                String str5 = params.LJIILIIL;
                String str6 = params.LIZIZ;
                String str7 = params.LIZLLL;
                String str8 = "";
                if (str7 == null) {
                    str7 = "";
                }
                String str9 = params.LIZJ;
                if (str9 != null) {
                    str8 = str9;
                }
                GroupBaseEvent<C0FSK> groupBaseEvent = new GroupBaseEvent<C0FSK>(str4, str5, str6, str7, str8) { // from class: X.0FSK
                    public final String LJI;
                    public final String LJII;

                    @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
                    public final GroupBaseEvent LJIIJJI() {
                        return this;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
                    public final List<String> LIZIZ() {
                        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                        listCreateListBuilder.add("enter_method");
                        listCreateListBuilder.add("enter_from");
                        listCreateListBuilder.add("group_category");
                        listCreateListBuilder.add("group_create_type_new");
                        listCreateListBuilder.add("group_user_cnt");
                        listCreateListBuilder.add("group_threshold");
                        if (Intrinsics.areEqual(this.LJI, "2")) {
                            listCreateListBuilder.add("group_name");
                        }
                        if (Intrinsics.areEqual(this.LJII, "success")) {
                            listCreateListBuilder.add("conversation_id");
                        }
                        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_group", C1723450uqC.LIZ().LJII(str4), str7, str8);
                        Intrinsics.checkNotNullParameter(str7, "enterFrom");
                        Intrinsics.checkNotNullParameter(str8, "enterMethod");
                        this.LJI = str5;
                        this.LJII = str6;
                    }
                };
                groupBaseEvent.LJII(params.LJIILLIIL);
                groupBaseEvent.LJI("conversation_id", params.LIZ);
                groupBaseEvent.LJI("chat_type", "group");
                groupBaseEvent.LJI("master_id", C0FQE.LIZ());
                groupBaseEvent.LJI("status", params.LIZIZ);
                groupBaseEvent.LJI(C1848800y6N.LIZ, params.LIZJ);
                groupBaseEvent.LJIIJ("scene_type", params.LJIIJ);
                Boolean bool = params.LJFF;
                Boolean bool2 = Boolean.TRUE;
                boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
                String str10 = ProfileManager.VERSION;
                if (zAreEqual) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                groupBaseEvent.LJIIJ("is_invite_weixin_friend", str);
                if (Intrinsics.areEqual(params.LJFF, bool2)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = params.LJIIIIZZ;
                }
                groupBaseEvent.LJIIJ("user_cnt", str2);
                if (!Intrinsics.areEqual(params.LJFF, bool2)) {
                    str10 = params.LJIIIIZZ;
                }
                groupBaseEvent.LJIIJ("group_user_cnt", str10);
                groupBaseEvent.LJIIJ("is_share_to_group", params.LJ);
                String str11 = params.LJI;
                if (str11 != null && str11.length() != 0) {
                    str3 = params.LJI;
                } else {
                    str3 = LiveAudienceAvatarConfig.DEFAULT;
                }
                groupBaseEvent.LJI("group_type", str3);
                groupBaseEvent.LJIIIZ("recommend_reason", params.LJII);
                groupBaseEvent.LJIIIZ("group_id", params.LJIIIZ);
                groupBaseEvent.LJIIIZ("group_create_type", params.LJIIJJI);
                groupBaseEvent.LJIIIZ("group_create_type_new", params.LJIIL);
                groupBaseEvent.LJIIIZ("group_category", params.LJIILIIL);
                groupBaseEvent.LJIIIZ("is_show_at_profile", params.LJIILJJIL);
                groupBaseEvent.LJIIIZ("group_name", params.LJIILL);
                groupBaseEvent.report();
            }

            @Override // X.InterfaceC1838950xqU
            public final void LJIILLIIL(AbstractC1838680xq3 abstractC1838680xq3, View view) {
                if ((abstractC1838680xq3 instanceof C1838540xpp) && view != null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ((C1838540xpp) abstractC1838680xq3).LIZIZ(context);
                }
            }

            @Override // X.InterfaceC1838950xqU
            public final void LJ(Activity activity, EnterRelationParams params) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(params, "params");
                C1839270xr0.LIZIZ.LJIIJ(params.d);
                Intent intent = new Intent(activity, (Class<?>) GroupListActivity.class);
                GroupListActivity.d = params.U;
                GroupListActivity.e = params.V;
                GroupListActivity.f = params.c;
                GroupListActivity.g = params.H1;
                GroupListActivity.h = params.b;
                params.b = null;
                intent.putExtra("key_enter_relation_select_params", params);
                int i = params.D;
                if (i != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                }
            }

            @Override // X.InterfaceC1838950xqU
            public final void LJIIJ(Context context, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> createGroupCallback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(recommendNormalGroupStruct, "recommendNormalGroupStruct");
                Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
                IncentiveRecGroupPicker.Companion.LIZ(context, recommendNormalGroupStruct, createGroupCallback);
            }

            @Override // X.InterfaceC1838950xqU
            public final PswWeChatCreateOrInviteGroupEntrance LIZJ(Map map, String str, boolean z, boolean z2) {
                return new PswWeChatCreateOrInviteGroupEntrance(map, str, z, z2);
            }

            @Override // X.InterfaceC1838950xqU
            public final CreateGroupShareEntrance LJIIL(CreateGroupParams createGroupParams, Function2 function2, ChatEnterParams chatEnterParams, boolean z, Map map) {
                return new CreateGroupShareEntrance(createGroupParams, function2, chatEnterParams, z, map);
            }

            @Override // X.InterfaceC1838950xqU
            public final CreateGroupChainAction LJIILJJIL(ActionChain chain, BottomSheetDialog bottomSheetDialog, CreateGroupParams createGroupParams, Long l, String str, Function2 createGroupCallback) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
                return new CreateGroupChainAction(chain, bottomSheetDialog, createGroupParams, l, str, createGroupCallback);
            }

            @Override // X.InterfaceC1838950xqU
            public final C1838540xpp LIZLLL(String str, String str2, Function2 function2, ChatEnterParams chatEnterParams, String str3, boolean z, SharePackage sharePackage, IImShareCallback iImShareCallback, boolean z2, Integer num) {
                String str4;
                String str5;
                String str6;
                String str7;
                C1838280xpP c1838280xpP = new C1838280xpP();
                c1838280xpP.LIZ = str3;
                c1838280xpP.LJIIL = z;
                c1838280xpP.LJIILJJIL = true;
                c1838280xpP.LJIILIIL = true;
                Pair[] pairArr = new Pair[2];
                String str8 = "";
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                pairArr[0] = TuplesKt.to("enter_from", str4);
                if (str2 == null) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                pairArr[1] = TuplesKt.to("enter_method", str5);
                c1838280xpP.LJI = MapsKt__MapsKt.mutableMapOf(pairArr);
                Pair[] pairArr2 = new Pair[3];
                if (str == null) {
                    str6 = "";
                } else {
                    str6 = str;
                }
                pairArr2[0] = TuplesKt.to("enter_from", str6);
                if (str2 != null) {
                    str8 = str2;
                }
                pairArr2[1] = TuplesKt.to("enter_method", str8);
                pairArr2[2] = TuplesKt.to("call_from", "createCreateGroupShareView");
                c1838280xpP.LJII = MapsKt__MapsKt.mapOf(pairArr2);
                CreateGroupParams createGroupParamsLIZ = c1838280xpP.LIZ();
                createGroupParamsLIZ.addParamsToMobTechnicalExt(MapsKt__MapsKt.hashMapOf(TuplesKt.to("qos_type", "create_group_panel"), TuplesKt.to("create_page", "relation")));
                C1842350xvy c1842350xvy = new C1842350xvy();
                c1842350xvy.LIZJ = sharePackage;
                c1842350xvy.LJFF = iImShareCallback;
                Pair[] pairArr3 = new Pair[1];
                if (str2 == null) {
                    str7 = "forward";
                } else {
                    str7 = str2;
                }
                pairArr3[0] = TuplesKt.to("enter_method", str7);
                c1842350xvy.LJI = MapsKt__MapsKt.hashMapOf(pairArr3);
                return new C1838540xpp(str, str2, createGroupParamsLIZ, function2, chatEnterParams, c1842350xvy.LIZ(), z2, num);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1836980xnJ join() {
        return JoinServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC393790FPi quit() {
        return new InterfaceC393790FPi() { // from class: X.0xji
            @Override // X.InterfaceC393790FPi
            public final boolean LIZIZ(Conversation conversation) {
                ConversationCoreInfo coreInfo;
                if (conversation != null && conversation.isGroupChat() && conversation.isDissolved() && (coreInfo = conversation.getCoreInfo()) != null) {
                    long owner = coreInfo.getOwner();
                    String strLIZ = C0FQE.LIZ();
                    strLIZ.toString();
                    if (Intrinsics.areEqual(strLIZ, String.valueOf(owner))) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0vWW] */
            @Override // X.InterfaceC393790FPi
            public final void LIZJ(final String str, final IRequestListener<String> iRequestListener) {
                LeaveGroupHelper.LIZ.getClass();
                if (str == null) {
                    IMLog.LIZJ("leave group the groupId is null");
                    return;
                }
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
                conversationModelImplLIZ.LJIJJ().LLI(new IRequestListener<String>() { // from class: X.0vWW
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String strLJJJJ;
                        String strLJJJLL;
                        String strLJJJJZ;
                        int code;
                        String statusMsg;
                        C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                        IRequestListener<String> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onFailure(iMError);
                        }
                        C1720690ulk c1720690ulk = C1720690ulk.LIZIZ;
                        Conversation conversation = conversationLIZIZ;
                        Integer numValueOf = null;
                        if (conversation != null) {
                            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                        } else {
                            strLJJJJ = null;
                        }
                        Conversation conversation2 = conversationLIZIZ;
                        if (conversation2 != null) {
                            strLJJJLL = ConversationExtKt.LJJJLL(conversation2);
                        } else {
                            strLJJJLL = null;
                        }
                        Conversation conversation3 = conversationLIZIZ;
                        if (conversation3 != null) {
                            strLJJJJZ = ConversationExtKt.LJJJJZ(conversation3);
                        } else {
                            strLJJJJZ = null;
                        }
                        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (iMError != null) {
                            code = iMError.getCode();
                            CheckMsgInfo checkMsgInfoLIZ = C1835800xlP.LIZ(iMError);
                            if (checkMsgInfoLIZ == null || (numValueOf = checkMsgInfoLIZ.getStatusCode()) == null) {
                                numValueOf = Integer.valueOf(iMError.getStatus());
                            }
                            statusMsg = iMError.getStatusMsg();
                        } else {
                            code = -1;
                            statusMsg = null;
                        }
                        c1720690ulk.LIZJ(Integer.valueOf(code), strLJJJJ, Long.valueOf(jCurrentTimeMillis2), numValueOf, strLJJJLL, str, strLJJJJZ, "0", curUserId, statusMsg);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(String str2) {
                        String strLJJJJ;
                        String strLJJJLL;
                        String strLJJJJZ;
                        DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f114106);
                        IRequestListener<String> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(str2);
                        }
                        C1720690ulk c1720690ulk = C1720690ulk.LIZIZ;
                        Conversation conversation = conversationLIZIZ;
                        if (conversation != null) {
                            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                        } else {
                            strLJJJJ = null;
                        }
                        Conversation conversation2 = conversationLIZIZ;
                        if (conversation2 != null) {
                            strLJJJLL = ConversationExtKt.LJJJLL(conversation2);
                        } else {
                            strLJJJLL = null;
                        }
                        String str3 = str;
                        Conversation conversation3 = conversationLIZIZ;
                        if (conversation3 != null) {
                            strLJJJJZ = ConversationExtKt.LJJJJZ(conversation3);
                        } else {
                            strLJJJJZ = null;
                        }
                        c1720690ulk.LIZJ(null, strLJJJJ, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), null, strLJJJLL, str3, strLJJJJZ, ProfileManager.VERSION, PlatformAbility.LIZIZ.getAccount().getCurUserId(), null);
                    }
                });
            }

            @Override // X.InterfaceC393790FPi
            public final void LIZLLL(Context context, String str, String str2, Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(context, "context");
                LeaveGroupHelper.LIZIZ(context, str, str2, function0);
            }

            @Override // X.InterfaceC393790FPi
            public final void LJFF(final Context context, boolean z, final String str, final Function0 function0) {
                Intrinsics.checkNotNullParameter(context, "context");
                final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (z && C337810D6a.LIZ(context, new InterfaceC337820D6b() { // from class: X.0FPh
                    @Override // X.InterfaceC337820D6b
                    public final void LIZ(FragmentActivity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        DuxAlertDialog duxAlertDialogLIZ = LeaveGroupHelper.LIZ(conversationLJII, context, function0, str, activity);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogLIZ, new ADListenerS698S0100000_4(activity, 3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
                    }
                })) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LeaveGroupHelper.LIZ(conversationLJII, context, function0, str, context));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0xj4] */
            @Override // X.InterfaceC393790FPi
            public final void LIZ(final String str, boolean z, boolean z2, boolean z3, final IRequestListener<String> iRequestListener) {
                LeaveGroupHelper.LIZ.getClass();
                if (str == null) {
                    IMLog.LIZJ("dissolve group the groupId is null");
                    return;
                }
                final ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
                final Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                conversationModelImplLIZ.LJIJJ().D1(z, z2, z3, new IRequestListener<String>() { // from class: X.0xj4
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String strLJJJJ;
                        String strLJJJLL;
                        int code;
                        C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                        IRequestListener<String> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onFailure(iMError);
                        }
                        C1720690ulk c1720690ulk = C1720690ulk.LIZIZ;
                        Conversation conversation = conversationLIZIZ;
                        String strLJJJJZ = null;
                        if (conversation != null) {
                            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                        } else {
                            strLJJJJ = null;
                        }
                        Conversation conversation2 = conversationLIZIZ;
                        if (conversation2 != null) {
                            strLJJJLL = ConversationExtKt.LJJJLL(conversation2);
                        } else {
                            strLJJJLL = null;
                        }
                        String strLIZJ = conversationModelImplLIZ.LIZJ();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        Conversation conversation3 = conversationLIZIZ;
                        if (conversation3 != null) {
                            strLJJJJZ = ConversationExtKt.LJJJJZ(conversation3);
                        }
                        int i = -1;
                        if (iMError != null) {
                            code = iMError.getCode();
                            i = C1835800xlP.LJI(iMError).LJFF;
                        } else {
                            code = -1;
                        }
                        c1720690ulk.LIZIZ(strLJJJJ, strLJJJLL, strLIZJ, strLJJJJZ, "0", Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(code), Integer.valueOf(i));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(String str2) {
                        String strLJJJJ;
                        String strLJJJLL;
                        DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f1140fb);
                        IRequestListener<String> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(str2);
                        }
                        String strLJJJJZ = null;
                        EventBusWrapper.post(new C1830460xcn(RefreshFrom.DISSOLVE_GROUP.getValue(), str, null));
                        C1720690ulk c1720690ulk = C1720690ulk.LIZIZ;
                        Conversation conversation = conversationLIZIZ;
                        if (conversation != null) {
                            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                        } else {
                            strLJJJJ = null;
                        }
                        Conversation conversation2 = conversationLIZIZ;
                        if (conversation2 != null) {
                            strLJJJLL = ConversationExtKt.LJJJLL(conversation2);
                        } else {
                            strLJJJLL = null;
                        }
                        String strLIZJ = conversationModelImplLIZ.LIZJ();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        Conversation conversation3 = conversationLIZIZ;
                        if (conversation3 != null) {
                            strLJJJJZ = ConversationExtKt.LJJJJZ(conversation3);
                        }
                        c1720690ulk.LIZIZ(strLJJJJ, strLJJJLL, strLIZJ, strLJJJJZ, ProfileManager.VERSION, Long.valueOf(jCurrentTimeMillis2), null, null);
                    }
                });
            }

            @Override // X.InterfaceC393790FPi
            public final void LJ(Context context, String enterFrom, Conversation conversation, Function0 function0, Function0 function02) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                LeaveGroupHelper.LIZ.getClass();
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setMessage(R.string.__res_0x7f114363);
                builder.setThemeRes(R.style.Theme_AppCompat_Light_Dialog_Alert);
                builder.setPositiveButton(R.string.__res_0x7f113d5f, new ACListenerS23S1300000_8(conversation, function0, function02, enterFrom, 2));
                builder.setNegativeButton(R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null);
                builder.create().showDefaultDialog();
            }
        };
    }
}
