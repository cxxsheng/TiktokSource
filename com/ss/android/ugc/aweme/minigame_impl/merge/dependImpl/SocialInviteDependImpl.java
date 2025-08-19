package com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl;

import X.InterfaceC20604815dD;
import X.InterfaceC2250911Cwg;
import X.InterfaceC2251061Cwv;
import X.InterfaceC2251081Cwx;
import X.InterfaceC2251131Cx2;
import X.InterfaceC2251141Cx3;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.MiniInviteSimpleUser;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.SocialInviteDependImpl;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialInviteDependImpl implements ISocialInviteDepend {
    public final HashMap<String, Boolean> LIZ = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend
    public final void dismissInvitePanel() {
        BdpLogger.i("SocialInvite", "dismissInvitePanel: ");
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            familiarInviteService.dismissInvitePanel();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend
    public final void inviteFriend(final Map<String, Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        BdpLogger.i("SocialInvite", "inviteFriend: ");
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.SocialInviteDependImpl.inviteFriend.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Observable<InviteFriendResp> observableInviteFriend;
                InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
                if (familiarInviteService != null && (observableInviteFriend = familiarInviteService.inviteFriend(queryMap)) != null) {
                    observableInviteFriend.subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(94), 53), new AConsumerS135S0100000_48((Function1) AFLambdaS393S0000000_35.get$arr$(45), 53));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend
    public final void onInviteResult(MiniInviteSimpleUser user, Object obj) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(obj, "obj");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInviteResult: ");
        sb.append(user.getExtraObj());
        BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d4, code lost:
    
        if (r5 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r24, java.util.Map r25, X.C2250901Cwf r26, final com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback r27) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.SocialInviteDependImpl.LIZ(android.content.Context, java.util.Map, X.1Cwf, com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback):void");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend
    public final void showInvitePanel(final Context context, final Map<String, String> gameInfo, Map<String, String> panelConfig, final OnInvitePanelCallback onInvitePanelCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        BdpLogger.i("SocialInvite", "showInvitePanel");
        final String str = gameInfo.get("appId");
        final String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = gameInfo.get("roomId");
        if (str3 != null) {
            str2 = str3;
        }
        String str4 = gameInfo.get("roomOwnerId");
        String str5 = gameInfo.get("roomSecOwnerId");
        String str6 = panelConfig.get("panelTitle");
        Boolean bool = this.LIZ.get(str);
        if (bool != null && bool.booleanValue()) {
            if (onInvitePanelCallback != null) {
                onInvitePanelCallback.onError("showing invite panel");
                return;
            }
            return;
        }
        final InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService == null) {
            if (onInvitePanelCallback != null) {
                onInvitePanelCallback.onError("show invite panel error");
                return;
            }
            return;
        }
        InvitePanelConfig invitePanelConfig = new InvitePanelConfig();
        invitePanelConfig.LJJIJIL = DIAweTypeEnum.DI_GAME_ROOM;
        invitePanelConfig.LJFF = 1;
        invitePanelConfig.LIZ = str2;
        invitePanelConfig.LIZIZ = str4;
        invitePanelConfig.LIZJ = str5;
        if (!TextUtils.isEmpty(str6)) {
            Intrinsics.checkNotNull(str6);
            Intrinsics.checkNotNullParameter(str6, "<set-?>");
            invitePanelConfig.LIZLLL = str6;
        }
        HashMap<String, String> mapLIZIZ = invitePanelConfig.LIZIZ();
        if (mapLIZIZ != null) {
            mapLIZIZ.put("mp_id", str);
            mapLIZIZ.put("room_id", str2);
            mapLIZIZ.put("invitation_type", "chat_game");
            mapLIZIZ.put("enter_method", "button");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup InvitePanelConfig,appId = ");
        sb.append(str);
        sb.append(",  roomId = ");
        sb.append(str2);
        sb.append(", panelTitle = ");
        sb.append(str6);
        BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
        invitePanelConfig.LJIILJJIL = new InterfaceC2250911Cwg() { // from class: X.1CxB
            @Override // X.InterfaceC2250911Cwg
            public final void LIZ(View view, C2250901Cwf user) {
                String string;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(user, "user");
                boolean z = true;
                Object[] objArr = new Object[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInviteClick: user.extraObj != null : ");
                if (user.LIZJ == null) {
                    z = false;
                }
                sb2.append(z);
                sb2.append(' ');
                objArr[0] = StringBuilderCache.release(sb2);
                BdpLogger.i("SocialInvite", objArr);
                SocialInviteDependImpl socialInviteDependImpl = this.LIZ;
                Context context2 = context;
                Map<String, String> map = gameInfo;
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                socialInviteDependImpl.getClass();
                SocialInviteDependImpl.LIZ(context2, map, user, onInvitePanelCallback2);
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("mp_id", str);
                map2.put("room_id", str2);
                map2.put("invitation_type", "chat_game");
                map2.put("enter_method", "button");
                String str7 = user.LIZ;
                String str8 = "";
                if (str7 == null) {
                    str7 = "";
                }
                map2.put("to_user_id", str7);
                Integer num = user.LJFF;
                if (num != null && (string = num.toString()) != null) {
                    str8 = string;
                }
                map2.put("relation_tag", str8);
                map2.put("invitation_type", "chat_game");
                familiarInviteService.LJIILIIL();
                C19454810xD.LIZ.LIZJ("invite_user", map2);
            }
        };
        final String str7 = str;
        final String str8 = str2;
        invitePanelConfig.LJIILLIIL = new InterfaceC2251061Cwv() { // from class: X.1CxC
            @Override // X.InterfaceC2251061Cwv
            public final void onDismiss() {
                BdpLogger.i("SocialInvite", "onDismiss: ");
                this.LIZ.LIZ.put(str7, Boolean.FALSE);
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    this.LIZ.getClass();
                    onInvitePanelCallback2.onClose(0);
                }
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC2251061Cwv
            public final void onShow() {
                BdpLogger.i("SocialInvite", "onShow: ");
                this.LIZ.LIZ.put(str7, Boolean.TRUE);
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onShow();
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("mp_id", str7);
                map.put("room_id", str8);
                map.put("invitation_type", "chat_game");
                familiarInviteService.LJIILIIL();
                C19454810xD.LIZ.LIZJ("show_invitation_panel", map);
            }
        };
        invitePanelConfig.LJIJ = new InterfaceC2251131Cx2() { // from class: X.1CxA
            @Override // X.InterfaceC2251131Cx2
            public final void LIZ(List<C2250901Cwf> userList) {
                String string;
                Intrinsics.checkNotNullParameter(userList, "userList");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onContactSelected, contactSize = ");
                sb2.append(((ArrayList) userList).size());
                sb2.append(' ');
                BdpLogger.i("SocialInvite", StringBuilderCache.release(sb2));
                SocialInviteDependImpl socialInviteDependImpl = this.LIZ;
                Context context2 = context;
                Map<String, String> map = gameInfo;
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                String str9 = str;
                String str10 = str2;
                InterfaceC2251081Cwx interfaceC2251081Cwx = familiarInviteService;
                for (C2250901Cwf c2250901Cwf : userList) {
                    socialInviteDependImpl.getClass();
                    SocialInviteDependImpl.LIZ(context2, map, c2250901Cwf, onInvitePanelCallback2);
                    HashMap<String, String> map2 = new HashMap<>();
                    map2.put("mp_id", str9);
                    map2.put("room_id", str10);
                    map2.put("invitation_type", "chat_game");
                    map2.put("enter_method", "more");
                    String str11 = c2250901Cwf.LIZ;
                    String str12 = "";
                    if (str11 == null) {
                        str11 = "";
                    }
                    map2.put("to_user_id", str11);
                    Integer num = c2250901Cwf.LJFF;
                    if (num != null && (string = num.toString()) != null) {
                        str12 = string;
                    }
                    map2.put("relation_tag", str12);
                    map2.put("invitation_type", "chat_game");
                    interfaceC2251081Cwx.LJIILIIL();
                    C19454810xD.LIZ.LIZJ("invite_user", map2);
                }
            }
        };
        invitePanelConfig.LJJJJJL = new InterfaceC20604815dD() { // from class: X.1CxD
            @Override // X.InterfaceC20604815dD
            public final void LIZ(C2250901Cwf c2250901Cwf) {
                String str9;
                Integer num;
                String string;
                HashMap<String, String> map = new HashMap<>();
                map.put("mp_id", str);
                map.put("room_id", str2);
                String str10 = "";
                if (c2250901Cwf == null || (str9 = c2250901Cwf.LIZ) == null) {
                    str9 = "";
                }
                map.put("to_user_id", str9);
                if (c2250901Cwf != null && (num = c2250901Cwf.LJFF) != null && (string = num.toString()) != null) {
                    str10 = string;
                }
                map.put("relation_tag", str10);
                map.put("invitation_type", "chat_game");
                familiarInviteService.LJIILIIL();
                C19454810xD.LIZ.LIZJ("show_invitation_user", map);
            }
        };
        invitePanelConfig.LJIJI = new InterfaceC2251141Cx3() { // from class: X.1CxE
            @Override // X.InterfaceC2251141Cx3
            public final void LIZ(Integer num, String str9, boolean z) {
                OnInvitePanelCallback onInvitePanelCallback2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showInvitePanel onResp = ");
                sb2.append(z);
                sb2.append(" ,errCode = ");
                sb2.append(num);
                sb2.append(",  errMsg = ");
                sb2.append(str9);
                BdpLogger.i("SocialInvite", StringBuilderCache.release(sb2));
                if (!z && (onInvitePanelCallback2 = onInvitePanelCallback) != null) {
                    onInvitePanelCallback2.onError(str9);
                }
            }
        };
        familiarInviteService.LJIILL(invitePanelConfig, context);
    }
}
