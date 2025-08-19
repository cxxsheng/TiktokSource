package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C0FEA;
import X.C0LKR;
import X.C0WXH;
import X.C16ET;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1748520vUd;
import X.C1754270vdu;
import X.C1844280xz5;
import X.C1845680y1L;
import X.C1845760y1T;
import X.C2348771Gq8;
import X.C571090MLg;
import X.InterfaceC1066490dka;
import X.InterfaceC1722900upJ;
import X.InterfaceC1844290xz6;
import X.InterfaceC2348781Gq9;
import Y.AActionS417S0200000_36;
import Y.ACListenerS558S0100000_36;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.bd.im.model.IIMContact;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.IMiniAppService;
import com.ss.android.ugc.aweme.im.sdk.MiniAppServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareSendEmojiPanel;
import com.ss.android.ugc.aweme.im.sdk.widget.SendMsgProgressDialog;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.exview.ImImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class RelationSelectShareDelegate implements InterfaceC1844290xz6 {
    public static final float s = UnitUtils.dp2px(80.0d);

    /* renamed from: t, reason: collision with root package name */
    public static final int f10797t = UnitUtils.dp2px(162.0d);
    public final Activity a;
    public final Callback<RelationPanelData> b;
    public final ViewGroup c;
    public final ViewGroup d;
    public final SharePackage e;
    public final List<SharePackage> f;
    public final BaseContent g;
    public final Bundle h;
    public final MeasureLinearLayout i;
    public final ITipParams j;
    public final DmtEditText k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f10798m;
    public ShareSendEmojiPanel n;
    public final C1844280xz5 o;
    public LinkedHashSet<IMContact> p;
    public boolean q;
    public final InterfaceC1066490dka r;

    public final boolean LIZLLL() {
        String itemType;
        SharePackage sharePackage = this.e;
        if (sharePackage != null) {
            itemType = sharePackage.getItemType();
        } else {
            itemType = null;
        }
        return Intrinsics.areEqual(itemType, "cloud_game_invite");
    }

    public final boolean LJ() {
        String itemType;
        SharePackage sharePackage = this.e;
        if (sharePackage != null) {
            itemType = sharePackage.getItemType();
        } else {
            itemType = null;
        }
        return Intrinsics.areEqual(itemType, "game_share_invite");
    }

    public final boolean LJFF() {
        Bundle extras;
        SharePackage sharePackage = this.e;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || !extras.getBoolean("is_ldi")) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        int i;
        boolean z;
        float f;
        LinkedHashSet<IMContact> linkedHashSet;
        LinkedHashSet<IMContact> linkedHashSet2 = this.p;
        if (linkedHashSet2 != null && !linkedHashSet2.isEmpty() && (linkedHashSet = this.p) != null && linkedHashSet.size() > 1) {
            C1844280xz5 c1844280xz5 = this.o;
            if (c1844280xz5 != null && c1844280xz5.LIZLLL) {
                SharePackage sharePackage = this.e;
                if (sharePackage != null && sharePackage.isFeedLiveShare()) {
                    i = R.string.__res_0x7f1149e3;
                    z = false;
                } else {
                    i = R.string.__res_0x7f1112f8;
                    z = true;
                }
            } else {
                SharePackage sharePackage2 = this.e;
                if ((sharePackage2 != null && sharePackage2.isFeedLiveShare()) || LJFF() || LIZLLL() || LJ()) {
                    i = R.string.__res_0x7f1149e2;
                    z = false;
                } else {
                    i = R.string.__res_0x7f1112fd;
                    z = true;
                }
            }
        } else {
            SharePackage sharePackage3 = this.e;
            if ((sharePackage3 != null && sharePackage3.isFeedLiveShare()) || LJFF() || LIZLLL() || LJ()) {
                i = R.string.__res_0x7f1149e1;
                z = false;
            } else {
                i = R.string.__res_0x7f114952;
                z = true;
            }
        }
        this.l.setText(i);
        if (z) {
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJLLI(this.l, false, Boolean.FALSE, null);
        }
        DmtTextView dmtTextView = this.l;
        LinkedHashSet<IMContact> linkedHashSet3 = this.p;
        if (linkedHashSet3 != null && !linkedHashSet3.isEmpty()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        dmtTextView.setAlpha(f);
    }

    @Override // X.InterfaceC1844290xz6
    public final void LIZIZ(boolean z) {
        LJIIIZ();
    }

    public final void LJII(boolean z) {
        int i;
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z) {
            i = f10797t;
        } else {
            i = 0;
        }
        marginLayoutParams.bottomMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
    }

    @Override // X.InterfaceC1844290xz6
    public final boolean LIZ(int i) {
        Bundle bundle = this.h;
        String string = null;
        if (bundle != null) {
            string = bundle.getString("key_config_share_panel_uncheck_tips", null);
        }
        if (string == null) {
            return false;
        }
        if (i == 0) {
            String string2 = this.h.getString("key_config_share_panel_check_tips", "");
            ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.mty)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.dhz).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.dhz)).setText(string2);
            return true;
        }
        String string3 = this.h.getString("key_config_share_panel_uncheck_tips", "");
        ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.mty)).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.dhz).setVisibility(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.dhz)).setText(string3);
        return true;
    }

    public final boolean LIZJ(IMContact iMContact) {
        String strLIZJ;
        ChatRoomEnterType chatRoomEnterType;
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
        SharePackage sharePackage = this.e;
        int size = 1;
        if (sharePackage != null && CommonExtKt.LJJJIL(sharePackage)) {
            SharePackage sharePackage2 = this.e;
            ShareFromThirdPartModel shareFromThirdPartModelLIZ = C1845680y1L.LIZ(sharePackage2, false);
            String str = "";
            if (shareFromThirdPartModelLIZ == null) {
                ThirdShareParamsStub thirdShareParamsStubLJIIIIZZ = PlatformAbility.LIZIZ.getOpenPlatform().LJIIIIZZ(sharePackage2.getExtras());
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
            if (iMContact != null && (iMContact instanceof IMConversation)) {
                Context validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity == null) {
                    validTopActivity = C1740710vI2.LIZJ();
                }
                shareFromThirdPartModelLIZ.setImSelectNumber(1);
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                c0lkr.LIZLLL = ((IMConversation) iMContact).getConversationId();
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setEnterFromEnum(4);
                businessExtra.setThirdPartModel(shareFromThirdPartModelLIZ);
                c0lkr.LJIIIIZZ = businessExtra;
                iChatRoomServiceLIZIZ.LJJLIIIJJI(validTopActivity, c0lkr.LIZ(), null);
                return false;
            }
            LinkedHashSet<IMContact> linkedHashSet = this.p;
            if (linkedHashSet != null && linkedHashSet.size() == 1) {
                shareFromThirdPartModelLIZ.setImSelectNumber(1);
                LinkedHashSet<IMContact> linkedHashSet2 = this.p;
                if (linkedHashSet2 != null) {
                    Iterator<IMContact> it = linkedHashSet2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    if (it.hasNext()) {
                        IMContact next = it.next();
                        Context validTopActivity2 = ActivityStack.getValidTopActivity();
                        if (validTopActivity2 == null) {
                            validTopActivity2 = C1740710vI2.LIZJ();
                        }
                        if (next instanceof IMUser) {
                            IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
                            C0LKR c0lkr2 = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                            c0lkr2.LIZIZ = ((IMUser) next).getUid();
                            EnterChatParamsV2.BusinessExtra businessExtra2 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                            businessExtra2.setEnterFromEnum(4);
                            businessExtra2.setThirdPartModel(shareFromThirdPartModelLIZ);
                            c0lkr2.LJIIIIZZ = businessExtra2;
                            iChatRoomServiceLIZIZ2.LJJLIIIJJI(validTopActivity2, c0lkr2.LIZ(), null);
                        } else if (next instanceof IMConversation) {
                            IMConversation iMConversation = (IMConversation) next;
                            if (iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                                chatRoomEnterType = ChatRoomEnterType.TypeGroup;
                            } else {
                                chatRoomEnterType = ChatRoomEnterType.TypeFriend;
                            }
                            IChatRoomService iChatRoomServiceLIZIZ3 = C1754270vdu.LIZIZ();
                            C0LKR c0lkr3 = new C0LKR(chatRoomEnterType.getIntValue());
                            c0lkr3.LIZLLL = iMConversation.getConversationId();
                            EnterChatParamsV2.BusinessExtra businessExtra3 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                            businessExtra3.setEnterFromEnum(4);
                            businessExtra3.setThirdPartModel(shareFromThirdPartModelLIZ);
                            c0lkr3.LJIIIIZZ = businessExtra3;
                            iChatRoomServiceLIZIZ3.LJJLIIIJJI(validTopActivity2, c0lkr3.LIZ(), null);
                            return false;
                        }
                    }
                }
                return false;
            }
            C1754270vdu.LIZIZ().LL(this.a);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            ThirdShareParamsStub thirdShareParamsStubLJIIIIZZ2 = platformAbility.getOpenPlatform().LJIIIIZZ(this.e.getExtras());
            if (thirdShareParamsStubLJIIIIZZ2 != null) {
                LinkedHashSet<IMContact> linkedHashSet3 = this.p;
                if (linkedHashSet3 != null) {
                    size = linkedHashSet3.size();
                }
                thirdShareParamsStubLJIIIIZZ2.setImSelectNumber(size);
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
                str = strLIZJ;
            }
            c16etLIZ.LIZJ.putExtra("third_share_param_json_string", str);
            c16etLIZ.LIZJ.addFlags(67108864);
            c16etLIZ.LIZIZ();
        } else {
            SharePackage sharePackage3 = this.e;
            if (sharePackage3 != null && CommonExtKt.LJJIII(sharePackage3)) {
                DmtDialog.Builder builder = new DmtDialog.Builder(this.a);
                builder.setTitle(R.string.__res_0x7f11495a);
                builder.setMessage(R.string.__res_0x7f114b8a);
                builder.setPositiveButton(R.string.__res_0x7f114b89, new ACListenerS558S0100000_36(this, 15));
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0y1N
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        this.a.a.finish();
                    }
                });
                builder.setNegativeButton(R.string.__res_0x7f113d12, new ACListenerS558S0100000_36(this, 16));
                builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(final List<? extends IMContact> list, final boolean z) {
        Bundle extras;
        IMiniAppService iMiniAppServiceLIZLLL;
        if (LJFF()) {
            PlatformAbility.LIZIZ.getRelation().LIZIZ(String.valueOf(this.k.getText()), CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            this.a.finish();
            return;
        }
        boolean z2 = false;
        if (LIZLLL()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppService.class, false);
            if (serviceFromMap != null) {
                iMiniAppServiceLIZLLL = (IMiniAppService) serviceFromMap;
            } else {
                iMiniAppServiceLIZLLL = MiniAppServiceImpl.LIZLLL();
            }
            iMiniAppServiceLIZLLL.LIZJ(this.e, list, String.valueOf(this.k.getText()), this.b);
            this.a.finish();
            return;
        }
        SharePackage sharePackage = this.e;
        if (sharePackage != null && sharePackage.isFeedLiveShare()) {
            InterfaceC1722900upJ feedLiveShare = PlatformAbility.LIZIZ.getFeedLiveShare();
            Activity activity = this.a;
            List<IIMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            C1844280xz5 c1844280xz5 = this.o;
            if (c1844280xz5 != null && c1844280xz5.LIZLLL) {
                z2 = true;
            }
            feedLiveShare.LIZLLL(activity, mutableList, z2, String.valueOf(this.k.getText()));
            this.a.finish();
            return;
        }
        SharePackage sharePackage2 = this.e;
        if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null && extras.getBoolean("key_just_choose")) {
            Callback<RelationPanelData> callback = this.b;
            if (callback != null) {
                RelationPanelData relationPanelData = new RelationPanelData();
                relationPanelData.setShareStatus(1);
                relationPanelData.getExtra().putStringArray("conversation_ids", (String[]) ((ArrayList) C1748520vUd.LJ(CollectionsKt___CollectionsKt.toMutableList((Collection) list))).toArray(new String[0]));
                relationPanelData.getExtra().putString("text_content", String.valueOf(this.k.getText()));
                callback.run(relationPanelData);
            }
            this.a.finish();
            return;
        }
        ShareSendEmojiPanel shareSendEmojiPanel = this.n;
        if (shareSendEmojiPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareSendEmojiPanel");
            shareSendEmojiPanel = null;
        }
        shareSendEmojiPanel.logSendEmoji(this.a, CollectionsKt___CollectionsKt.toMutableList((Collection) list), this.k.getText());
        new C2348771Gq8(this.a, new InterfaceC2348781Gq9() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate$sendMsgImpl$2
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                boolean z3;
                String string;
                IMContact iMContact;
                Serializable serializable;
                Message message;
                Bundle extras2;
                Bundle extras3;
                List<? extends IIMContact> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                List<SharePackage> list2 = this.f;
                if (list2 != null && !list2.isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                String string2 = null;
                if (z3) {
                    String string3 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    RelationSelectShareDelegate relationSelectShareDelegate = this;
                    relationSelectShareDelegate.LJI(relationSelectShareDelegate.e, string3, mutableList2);
                    RelationSelectShareDelegate relationSelectShareDelegate2 = this;
                    relationSelectShareDelegate2.r.LIZ(relationSelectShareDelegate2.e);
                    Editable text = this.k.getText();
                    if (text != null) {
                        string = text.toString();
                    } else {
                        string = null;
                    }
                    RelationSelectShareDelegate relationSelectShareDelegate3 = this;
                    if (C1845760y1T.LJFF(mutableList2, string, relationSelectShareDelegate3.e, relationSelectShareDelegate3.g, null, relationSelectShareDelegate3.j)) {
                        Callback<RelationPanelData> callback2 = this.b;
                        if (callback2 != null) {
                            RelationPanelData relationPanelData2 = new RelationPanelData();
                            List<IMContact> list3 = list;
                            RelationSelectShareDelegate relationSelectShareDelegate4 = this;
                            relationPanelData2.setShareStatus(1);
                            relationPanelData2.getExtra();
                            Bundle extra = relationPanelData2.getExtra();
                            List<IMContact> contactList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3);
                            Intrinsics.checkNotNullParameter(contactList, "contactList");
                            ArrayList arrayList = new ArrayList();
                            for (IMContact iMContact2 : contactList) {
                                if (iMContact2 instanceof IMConversation) {
                                    arrayList.add(((IMConversation) iMContact2).getConversationId());
                                }
                            }
                            extra.putStringArray("conversation_ids", (String[]) arrayList.toArray(new String[0]));
                            relationPanelData2.getExtra().putStringArray("selected_users", (String[]) ((ArrayList) C1748520vUd.LJIIIIZZ(CollectionsKt___CollectionsKt.toMutableList((Collection) list3))).toArray(new String[0]));
                            relationPanelData2.getExtra().putString("text_content", String.valueOf(relationSelectShareDelegate4.k.getText()));
                            relationPanelData2.getExtra().putSerializable("selected_contact", CollectionsKt___CollectionsKt.toHashSet(list3));
                            callback2.run(relationPanelData2);
                        }
                        KeyboardUtils.dismissKeyboard(this.k);
                        SharePackage sharePackage3 = this.e;
                        if (sharePackage3 != null && (extras3 = sharePackage3.getExtras()) != null && !extras3.getBoolean("hideToast", false)) {
                            UIUtils.displayToast(this.a, C0FEA.LIZ(R.string.__res_0x7f114964));
                        }
                        if (z && (!list.isEmpty())) {
                            iMContact = list.get(0);
                        } else {
                            iMContact = null;
                        }
                        if (!this.LIZJ(iMContact)) {
                            this.a.finish();
                        }
                        RelationSelectShareDelegate relationSelectShareDelegate5 = this;
                        SharePackage sharePackage4 = relationSelectShareDelegate5.e;
                        if (sharePackage4 != null && sharePackage4.isFeedLiveShare()) {
                            PlatformAbility.LIZIZ.getFeedLiveShare().LJIILLIIL(relationSelectShareDelegate5.e, mutableList2);
                        }
                        SharePackage sharePackage5 = this.e;
                        if (sharePackage5 != null && (extras2 = sharePackage5.getExtras()) != null) {
                            serializable = extras2.getSerializable("share_cur_message");
                        } else {
                            serializable = null;
                        }
                        if (serializable instanceof Message) {
                            message = (Message) serializable;
                        } else {
                            message = null;
                        }
                        C571090MLg.LJI(message, "enterprise_forward_company_message", null, null, 12);
                        return;
                    }
                    return;
                }
                SendMsgProgressDialog sendMsgProgressDialog = new SendMsgProgressDialog(this.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(sendMsgProgressDialog);
                Ref.IntRef intRef = new Ref.IntRef();
                Editable text2 = this.k.getText();
                if (text2 != null) {
                    string2 = text2.toString();
                }
                final RelationSelectShareDelegate relationSelectShareDelegate6 = this;
                C1845760y1T.LIZJ(new Callback() { // from class: X.0y1J
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) {
                        RelationSelectShareDelegate relationSelectShareDelegate7 = relationSelectShareDelegate6;
                        SharePackage sharePackage6 = relationSelectShareDelegate7.e;
                        LinkedHashSet<IMContact> linkedHashSet = relationSelectShareDelegate7.p;
                        Intrinsics.checkNotNull(linkedHashSet);
                        relationSelectShareDelegate7.LJI(sharePackage6, (String) obj, CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet));
                    }
                }, relationSelectShareDelegate6.j, string2, mutableList2, relationSelectShareDelegate6.f, false).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS259S0300000_36(intRef, sendMsgProgressDialog, this, 11), 65), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(415), 65), new AActionS417S0200000_36(sendMsgProgressDialog, this, 0));
            }
        }).sendMsg();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x013e A[PHI: r3
      0x013e: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:59:0x013b, B:48:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.sharer.ui.SharePackage r11, java.lang.String r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate.LJI(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RelationSelectShareDelegate(androidx.fragment.app.FragmentActivity r15, X.C1842670xwU r16, android.view.ViewGroup r17, android.view.ViewGroup r18, com.ss.android.ugc.aweme.sharer.ui.SharePackage r19, java.util.List r20, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r21, java.util.LinkedHashSet r22, boolean r23, android.os.Bundle r24, com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout r25, com.ss.android.ugc.aweme.sharer.ui.ITipParams r26) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate.<init>(androidx.fragment.app.FragmentActivity, X.0xwU, android.view.ViewGroup, android.view.ViewGroup, com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.util.List, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, java.util.LinkedHashSet, boolean, android.os.Bundle, com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout, com.ss.android.ugc.aweme.sharer.ui.ITipParams):void");
    }
}
