package com.minigame.merge.miniapp.game.social.room;

import X.C0JJX;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.TimeMeter;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS22S1500000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InvitePanelServiceImpl extends InvitePanelService {
    public static final C0JJX Companion = new Object() { // from class: X.0JJX
    };
    public boolean isShowing;
    public final TimeMeter timeMeter;

    @Override // com.minigame.merge.miniapp.game.social.room.InvitePanelService
    public boolean isInvitePanelShowing() {
        return this.isShowing;
    }

    @Override // com.minigame.merge.miniapp.game.social.room.InvitePanelService
    public boolean checkSupportInvitePanel() {
        if (BdpManager.getInst().getService(BdpAwemeService.class) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvitePanelServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.timeMeter = new TimeMeter();
    }

    @Override // com.minigame.merge.miniapp.game.social.room.InvitePanelService
    public void showInvitePanel(String roomId, JSONObject jSONObject, JSONObject jSONObject2, OnInvitePanelCallback onInvitePanelCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.isShowing = true;
        this.timeMeter.start();
        IAppInfo appInfo = getAppContext().getAppInfo();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("channel", "");
        ShareInfoModel shareInfoModel = ShareInfoModel.parse(getAppContext(), jSONObject3);
        if (shareInfoModel == null) {
            if (onInvitePanelCallback != null) {
                onInvitePanelCallback.onError("ShareInfoModel invalid");
                return;
            }
            return;
        }
        new ShareRequester(getAppContext()).LJIIIZ(shareInfoModel).map(new ALambdaS22S1500000_11(this, roomId, jSONObject, jSONObject2, appInfo, onInvitePanelCallback, 1)).start(null);
    }

    public final void doShowInvitePanel(final String str, JSONObject jSONObject, JSONObject jSONObject2, String str2, final OnInvitePanelCallback onInvitePanelCallback) {
        IAppInfo appInfo = getAppContext().getAppInfo();
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = new HashMap<>();
        map.put("appId", appInfo.getAppId());
        map.put("appName", appInfo.getAppName());
        map.put("shareIcon", str2);
        map.put("roomId", str);
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo == null) {
            return;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.protocol("sslocal");
        builder.host(SchemaInfo.Host.MICROGAME);
        String appId = appInfo.getAppId();
        Intrinsics.checkNotNull(appId);
        builder.appId(appId);
        builder.versionType(schemeInfo.getVersionType());
        if (jSONObject != null) {
            builder.query(jSONObject);
        }
        if (schemeInfo.getMeta() != null) {
            JSONObject meta = schemeInfo.getMeta();
            Intrinsics.checkNotNull(meta);
            builder.meta(meta);
        }
        if (schemeInfo.getToken() != null) {
            String token = schemeInfo.getToken();
            Intrinsics.checkNotNull(token);
            builder.token(token);
        }
        builder.scene("024001");
        builder.bdpLogLaunchFrom("chat");
        builder.bdpLogBizLocation("chat_game_card");
        builder.bdpLogLocation("chat_game_card");
        SchemaInfo schemaInfoBuild = builder.build();
        builder.scene("026015");
        builder.bdpLogLaunchFrom("calling");
        builder.bdpLogBizLocation("calling_message");
        builder.bdpLogLocation("calling_message");
        SchemaInfo schemaInfoBuild2 = builder.build();
        builder.scene("026003");
        builder.bdpLogLaunchFrom("push");
        builder.bdpLogBizLocation("push");
        builder.bdpLogLocation("push");
        builder.customField("gd_label", "chat_game");
        SchemaInfo schemaInfoBuild3 = builder.build();
        if (schemaInfoBuild != null) {
            map.put("msg_schema", schemaInfoBuild.toSchema());
        }
        if (schemaInfoBuild2 != null) {
            map.put("calling_schema", schemaInfoBuild2.toSchema());
        }
        if (schemaInfoBuild3 != null) {
            map.put("push_schema", schemaInfoBuild3.toSchema());
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            this.isShowing = false;
            if (onInvitePanelCallback != null) {
                onInvitePanelCallback.onError("internal error");
                return;
            }
            return;
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).showInvitePanel(currentActivity, map, map2, new OnInvitePanelCallback() { // from class: X.0JJW
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
            public final void onInviteClick() {
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
            public final void onShow() {
                final BdpAppContext appContext = this.LIZ.getAppContext();
                final String str3 = str;
                int i = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new Runnable() { // from class: X.0IpB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_invite_page_show", appContext, null, null);
                        c473260IaPLIZ.LIZ.kv("room_id", str3);
                        c473260IaPLIZ.LIZ();
                    }
                }, ThreadPools.backGround(), true);
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onShow();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
            public final void onError(String str3) {
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onError(str3);
                }
                this.LIZ.isShowing = false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
            public final void onInviteFail(String str3) {
                BdpAppContext appContext = this.LIZ.getAppContext();
                String str4 = str;
                int i = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new RunnableC482430IpC(appContext, str4), ThreadPools.backGround(), true);
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onInviteFail(str3);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
            public final void onInviteSuccess(JSONObject jSONObject3) {
                BdpAppContext appContext = this.LIZ.getAppContext();
                String str3 = str;
                int i = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new RunnableC482430IpC(appContext, str3), ThreadPools.backGround(), true);
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onInviteSuccess(jSONObject3);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
            public final void onClose(int i) {
                final BdpAppContext appContext = this.LIZ.getAppContext();
                final String str3 = str;
                final long jStop = this.LIZ.timeMeter.stop();
                int i2 = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new Runnable() { // from class: X.0Ile
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_invite_page_exit", appContext, null, null);
                        c473260IaPLIZ.LIZ.kv("room_id", str3);
                        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(jStop));
                        c473260IaPLIZ.LIZ();
                    }
                }, ThreadPools.backGround(), true);
                OnInvitePanelCallback onInvitePanelCallback2 = onInvitePanelCallback;
                if (onInvitePanelCallback2 != null) {
                    onInvitePanelCallback2.onClose(i);
                }
                this.LIZ.isShowing = false;
            }
        });
    }
}
