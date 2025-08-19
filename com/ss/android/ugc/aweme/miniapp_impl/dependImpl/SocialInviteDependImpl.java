package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C19454810xD;
import X.C2250901Cwf;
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
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.MiniInviteSimpleUser;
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
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class SocialInviteDependImpl implements ISocialInviteDepend {
    public final HashMap<String, Boolean> LIZ = new HashMap<>();

    public static final class a {
    }

    /* loaded from: classes50.dex */
    public static final class e {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend
    public final void dismissInvitePanel() {
        BdpLogger.i("SocialInvite", "dismissInvitePanel: ");
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            familiarInviteService.dismissInvitePanel();
        }
    }

    public static final class f implements InterfaceC2251061Cwv {
        public final /* synthetic */ String LIZIZ;
        public final /* synthetic */ OnInvitePanelCallback LIZJ;
        public final /* synthetic */ String LIZLLL;
        public final /* synthetic */ InterfaceC2251081Cwx LJ;

        @Override // X.InterfaceC2251061Cwv
        public final void onDismiss() {
            BdpLogger.i("SocialInvite", "onDismiss: ");
            SocialInviteDependImpl.this.LIZ.put(this.LIZIZ, Boolean.FALSE);
            OnInvitePanelCallback onInvitePanelCallback = this.LIZJ;
            if (onInvitePanelCallback != null) {
                SocialInviteDependImpl.this.getClass();
                onInvitePanelCallback.onClose(0);
            }
            SocialInviteDependImpl.this.getClass();
        }

        @Override // X.InterfaceC2251061Cwv
        public final void onShow() {
            BdpLogger.i("SocialInvite", "onShow: ");
            SocialInviteDependImpl.this.LIZ.put(this.LIZIZ, Boolean.TRUE);
            OnInvitePanelCallback onInvitePanelCallback = this.LIZJ;
            if (onInvitePanelCallback != null) {
                onInvitePanelCallback.onShow();
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("mp_id", this.LIZIZ);
            map.put("room_id", this.LIZLLL);
            map.put("invitation_type", "chat_game");
            this.LJ.LJIILIIL();
            C19454810xD.LIZ.LIZJ("show_invitation_panel", map);
        }

        public f(String str, OnInvitePanelCallback onInvitePanelCallback, String str2, InterfaceC2251081Cwx interfaceC2251081Cwx) {
            this.LIZIZ = str;
            this.LIZJ = onInvitePanelCallback;
            this.LIZLLL = str2;
            this.LJ = interfaceC2251081Cwx;
        }
    }

    public static final class i implements InterfaceC2251141Cx3 {
        public final /* synthetic */ OnInvitePanelCallback LIZ;

        public i(OnInvitePanelCallback onInvitePanelCallback) {
            this.LIZ = onInvitePanelCallback;
        }

        @Override // X.InterfaceC2251141Cx3
        public final void LIZ(Integer num, String str, boolean z) {
            OnInvitePanelCallback onInvitePanelCallback;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showInvitePanel onResp = ");
            sb.append(z);
            sb.append(" ,errCode = ");
            sb.append(num);
            sb.append(",  errMsg = ");
            sb.append(str);
            BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
            if (!z && (onInvitePanelCallback = this.LIZ) != null) {
                onInvitePanelCallback.onError(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend
    public final void inviteFriend(final Map<String, Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        BdpLogger.i("SocialInvite", "inviteFriend: ");
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.SocialInviteDependImpl.inviteFriend.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Observable<InviteFriendResp> observableInviteFriend;
                InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
                if (familiarInviteService != null && (observableInviteFriend = familiarInviteService.inviteFriend(queryMap)) != null) {
                    observableInviteFriend.subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(93), 50), new AConsumerS135S0100000_48((Function1) AFLambdaS393S0000000_35.get$arr$(43), 50));
                }
            }
        });
    }

    /* loaded from: classes30.dex */
    public static final class b<T> implements Callback {
        public final /* synthetic */ OnInvitePanelCallback LIZ;
        public final /* synthetic */ Ref.BooleanRef LIZIZ;
        public final /* synthetic */ Ref.BooleanRef LIZJ;

        public b(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, OnInvitePanelCallback onInvitePanelCallback) {
            this.LIZ = onInvitePanelCallback;
            this.LIZIZ = booleanRef;
            this.LIZJ = booleanRef2;
        }

        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
        public final void run(Object obj) {
            OnInvitePanelCallback onInvitePanelCallback;
            Boolean bool = (Boolean) obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInviteClick: shareSingleMsg result = ");
            sb.append(bool);
            BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
            if (bool.booleanValue()) {
                OnInvitePanelCallback onInvitePanelCallback2 = this.LIZ;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onInviteSuccess(null);
                    return;
                }
                return;
            }
            this.LIZIZ.element = true;
            if (!this.LIZJ.element || (onInvitePanelCallback = this.LIZ) == null) {
                return;
            }
            onInvitePanelCallback.onInviteFail("invite fail");
        }
    }

    public static final class h implements InterfaceC20604815dD {
        public final /* synthetic */ String LIZ;
        public final /* synthetic */ String LIZIZ;
        public final /* synthetic */ InterfaceC2251081Cwx LIZJ;

        @Override // X.InterfaceC20604815dD
        public final void LIZ(C2250901Cwf c2250901Cwf) {
            String str;
            Integer num;
            String string;
            HashMap<String, String> map = new HashMap<>();
            map.put("mp_id", this.LIZ);
            map.put("room_id", this.LIZIZ);
            String str2 = "";
            if (c2250901Cwf == null || (str = c2250901Cwf.LIZ) == null) {
                str = "";
            }
            map.put("to_user_id", str);
            if (c2250901Cwf != null && (num = c2250901Cwf.LJFF) != null && (string = num.toString()) != null) {
                str2 = string;
            }
            map.put("relation_tag", str2);
            map.put("invitation_type", "chat_game");
            this.LIZJ.LJIILIIL();
            C19454810xD.LIZ.LIZJ("show_invitation_user", map);
        }

        public h(String str, String str2, InterfaceC2251081Cwx interfaceC2251081Cwx) {
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = interfaceC2251081Cwx;
        }
    }

    public static final class g implements InterfaceC2251131Cx2 {
        public final /* synthetic */ Context LIZIZ;
        public final /* synthetic */ Map<String, String> LIZJ;
        public final /* synthetic */ OnInvitePanelCallback LIZLLL;
        public final /* synthetic */ String LJ;
        public final /* synthetic */ String LJFF;
        public final /* synthetic */ InterfaceC2251081Cwx LJI;

        @Override // X.InterfaceC2251131Cx2
        public final void LIZ(List<C2250901Cwf> userList) {
            String string;
            Intrinsics.checkNotNullParameter(userList, "userList");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onContactSelected, contactSize = ");
            sb.append(((ArrayList) userList).size());
            sb.append(' ');
            BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
            SocialInviteDependImpl socialInviteDependImpl = SocialInviteDependImpl.this;
            Context context = this.LIZIZ;
            Map<String, String> map = this.LIZJ;
            OnInvitePanelCallback onInvitePanelCallback = this.LIZLLL;
            String str = this.LJ;
            String str2 = this.LJFF;
            InterfaceC2251081Cwx interfaceC2251081Cwx = this.LJI;
            for (C2250901Cwf c2250901Cwf : userList) {
                socialInviteDependImpl.getClass();
                SocialInviteDependImpl.LIZ(context, map, c2250901Cwf, onInvitePanelCallback);
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("mp_id", str);
                map2.put("room_id", str2);
                map2.put("invitation_type", "chat_game");
                map2.put("enter_method", "more");
                String str3 = c2250901Cwf.LIZ;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                map2.put("to_user_id", str3);
                Integer num = c2250901Cwf.LJFF;
                if (num != null && (string = num.toString()) != null) {
                    str4 = string;
                }
                map2.put("relation_tag", str4);
                map2.put("invitation_type", "chat_game");
                interfaceC2251081Cwx.LJIILIIL();
                C19454810xD.LIZ.LIZJ("invite_user", map2);
            }
        }

        public g(Context context, Map<String, String> map, OnInvitePanelCallback onInvitePanelCallback, String str, String str2, InterfaceC2251081Cwx interfaceC2251081Cwx) {
            this.LIZIZ = context;
            this.LIZJ = map;
            this.LIZLLL = onInvitePanelCallback;
            this.LJ = str;
            this.LJFF = str2;
            this.LJI = interfaceC2251081Cwx;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend
    public final void onInviteResult(MiniInviteSimpleUser user, Object obj) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(obj, "obj");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInviteResult: ");
        sb.append(user.getExtraObj());
        BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
    }

    public static final class d implements InterfaceC2250911Cwg {
        public final /* synthetic */ Context LIZIZ;
        public final /* synthetic */ Map<String, String> LIZJ;
        public final /* synthetic */ OnInvitePanelCallback LIZLLL;
        public final /* synthetic */ String LJ;
        public final /* synthetic */ String LJFF;
        public final /* synthetic */ InterfaceC2251081Cwx LJI;

        @Override // X.InterfaceC2250911Cwg
        public final void LIZ(View view, C2250901Cwf user) {
            String string;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(user, "user");
            boolean z = true;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInviteClick: user.extraObj != null : ");
            if (user.LIZJ == null) {
                z = false;
            }
            sb.append(z);
            sb.append(' ');
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("SocialInvite", objArr);
            SocialInviteDependImpl socialInviteDependImpl = SocialInviteDependImpl.this;
            Context context = this.LIZIZ;
            Map<String, String> map = this.LIZJ;
            OnInvitePanelCallback onInvitePanelCallback = this.LIZLLL;
            socialInviteDependImpl.getClass();
            SocialInviteDependImpl.LIZ(context, map, user, onInvitePanelCallback);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("mp_id", this.LJ);
            map2.put("room_id", this.LJFF);
            map2.put("invitation_type", "chat_game");
            map2.put("enter_method", "button");
            String str = user.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            map2.put("to_user_id", str);
            Integer num = user.LJFF;
            if (num != null && (string = num.toString()) != null) {
                str2 = string;
            }
            map2.put("relation_tag", str2);
            map2.put("invitation_type", "chat_game");
            this.LJI.LJIILIIL();
            C19454810xD.LIZ.LIZJ("invite_user", map2);
        }

        public d(Context context, Map<String, String> map, OnInvitePanelCallback onInvitePanelCallback, String str, String str2, InterfaceC2251081Cwx interfaceC2251081Cwx) {
            this.LIZIZ = context;
            this.LIZJ = map;
            this.LIZLLL = onInvitePanelCallback;
            this.LJ = str;
            this.LJFF = str2;
            this.LJI = interfaceC2251081Cwx;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c0, code lost:
    
        if (r5 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r23, java.util.Map r24, X.C2250901Cwf r25, final com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback r26) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.SocialInviteDependImpl.LIZ(android.content.Context, java.util.Map, X.1Cwf, com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback):void");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend
    public final void showInvitePanel(Context context, Map<String, String> gameInfo, Map<String, String> panelConfig, OnInvitePanelCallback onInvitePanelCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        BdpLogger.i("SocialInvite", "showInvitePanel");
        String str = gameInfo.get("appId");
        String str2 = "";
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
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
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
        invitePanelConfig.LJIILJJIL = new d(context, gameInfo, onInvitePanelCallback, str, str2, familiarInviteService);
        invitePanelConfig.LJIILLIIL = new f(str, onInvitePanelCallback, str2, familiarInviteService);
        invitePanelConfig.LJIJ = new g(context, gameInfo, onInvitePanelCallback, str, str2, familiarInviteService);
        invitePanelConfig.LJJJJJL = new h(str, str2, familiarInviteService);
        invitePanelConfig.LJIJI = new i(onInvitePanelCallback);
        familiarInviteService.LJIILL(invitePanelConfig, context);
    }
}
