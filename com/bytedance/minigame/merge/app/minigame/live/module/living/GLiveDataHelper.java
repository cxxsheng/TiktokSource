package com.bytedance.minigame.merge.app.minigame.live.module.living;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveConst;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCClient;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.AudienceEntity;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.MessageEntity;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.SpecialActEntity;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIContainer;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveDataHelper implements ISocketDataHandler, NetStateManager.NetStateChangeListener {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public JSONObject mAdMsgCfg;
    public String mAudienceCnt;
    public final List<AudienceEntity> mAudienceFollowList;
    public final List<AudienceEntity> mAudienceList;
    public long mAudienceNum;
    public final Gson mGJson;
    public volatile boolean mHasWifiMsg;
    public final IPCClient mIPCClient;
    public final List<MessageEntity> mMessageList;
    public long mMessageSum;
    public final LinkedBlockingQueue<MessageEntity> mNoticeMessageList;
    public String mPraiseCnt;
    public long mPraiseNum;
    public JSONObject mSpecialMsgCfg;
    public MessageEntity mWifiMsg;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onClientConnected(String pid) {
        Intrinsics.checkNotNullParameter(pid, "pid");
    }

    public final String getAudienceCount() {
        return this.mAudienceCnt;
    }

    public final List<AudienceEntity> getAudienceList() {
        return this.mAudienceList;
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final String getMAudienceCnt$minigame_ext_live_stream_release() {
        return this.mAudienceCnt;
    }

    public final long getMAudienceNum$minigame_ext_live_stream_release() {
        return this.mAudienceNum;
    }

    public final IPCClient getMIPCClient$minigame_ext_live_stream_release() {
        return this.mIPCClient;
    }

    public final String getMPraiseCnt$minigame_ext_live_stream_release() {
        return this.mPraiseCnt;
    }

    public final List<MessageEntity> getMessageList() {
        return this.mMessageList;
    }

    public final long getMessageSum() {
        return this.mMessageSum;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final MessageEntity getTopNoticeMessage() {
        MessageEntity messageEntityPoll = this.mNoticeMessageList.poll();
        if (messageEntityPoll != null && messageEntityPoll.getType() == -99) {
            this.mHasWifiMsg = false;
        }
        return messageEntityPoll;
    }

    private final void addBlockActionMsg() {
        String adCfgContent = getAdCfgContent("actor");
        if (adCfgContent != null && !TextUtils.isEmpty(adCfgContent)) {
            onReceivedMessage(new MessageEntity(adCfgContent, -98, 0, ""));
        } else {
            BdpLogger.w("GLive.client.m.living.data", "addAdActionMsg EMPTY content");
        }
    }

    private final void addNonBlockActionMsg() {
        String specialCfgContent = getSpecialCfgContent("actor");
        if (specialCfgContent != null && !TextUtils.isEmpty(specialCfgContent)) {
            onReceivedMessage(new MessageEntity(specialCfgContent, -97, 0, ""));
        } else {
            BdpLogger.w("GLive.client.m.living.data", "addSpecialActionMsg EMPTY content");
        }
    }

    public final void onLiveStarted() {
        NetStateManager.getInst().registerNetStateChangeReceiver(this);
        if (Intrinsics.areEqual(NetUtil.getNewNetType(this.ctx.getApplicationContext()), "wifi")) {
            return;
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 324));
    }

    public final void onLiveStopped() {
        NetStateManager.getInst().unregisterNetStateChangeReceiver(this);
        this.mIPCClient.disconnectServer();
        this.mAudienceCnt = "0";
        this.mAudienceNum = 0L;
        this.mPraiseCnt = "0";
        this.mPraiseNum = 0L;
        this.mAudienceList.clear();
        this.mMessageList.clear();
        this.mMessageSum = TimeMeter.currentMillis();
        this.mNoticeMessageList.clear();
    }

    public final void addNotWifiMsg() {
        if (this.mHasWifiMsg) {
            return;
        }
        MessageEntity messageEntity = this.mWifiMsg;
        if (messageEntity == null) {
            String string = this.ctx.getApplicationContext().getString(R.string.__res_0x7f1158d4);
            Intrinsics.checkNotNullExpressionValue(string, "ctx.applicationContext.g…oapp_g_live_tip_not_wifi)");
            String string2 = this.ctx.getApplicationContext().getString(R.string.__res_0x7f1158d1);
            Intrinsics.checkNotNullExpressionValue(string2, "ctx.applicationContext.g…oapp_g_live_tip_btn_know)");
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(16436757), 0, string.length(), 17);
            messageEntity = new MessageEntity(GLiveUIUtil.INSTANCE.toHtml(spannableString), -99, 0, string2);
            this.mWifiMsg = messageEntity;
        }
        this.mHasWifiMsg = onReceivedMessage(messageEntity);
    }

    public final void setMAudienceNum$minigame_ext_live_stream_release(long j) {
        this.mAudienceNum = j;
    }

    public final void setMAudienceCnt$minigame_ext_live_stream_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mAudienceCnt = str;
    }

    public final void setMPraiseCnt$minigame_ext_live_stream_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mPraiseCnt = str;
    }

    public final void clickMessage(MessageEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (entity.getType() == -99) {
            return;
        }
        this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_click_message", GsonProtectorUtils.toJson(this.mGJson, entity)));
    }

    public final void followAudience(AudienceEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.mAudienceFollowList.add(entity);
        this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_follow_audience", entity.getUid()));
    }

    public final boolean isFollowed(AudienceEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (entity.getFollowStatus() == 1 || entity.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public boolean onDataReceived(DataPacket dataPacket) {
        if (dataPacket == null || dataPacket.type != 3) {
            return false;
        }
        return onMethod(IPCUtils.decodeMethodFrame(dataPacket.data));
    }

    @Override // com.tt.miniapp.manager.NetStateManager.NetStateChangeListener
    public void onNetStateChange(NetStateManager.NetworkType newNetworkType) {
        Intrinsics.checkNotNullParameter(newNetworkType, "newNetworkType");
        if (newNetworkType.isAvailable() && !newNetworkType.isWifi()) {
            addNotWifiMsg();
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onRemoteConnectionClosed(String pid) {
        Intrinsics.checkNotNullParameter(pid, "pid");
        AppBrandLogger.e("GLive.client.m.living.data", "onRemoteConnectionClosed: stopLive");
        this.service.stopLive("negative_end");
    }

    private final void onFollowed(String str) {
        int size = this.mAudienceFollowList.size();
        AudienceEntity audienceEntity = null;
        int i = 0;
        while (true) {
            if (i < size) {
                audienceEntity = this.mAudienceFollowList.get(i);
                if (audienceEntity != null && TextUtils.equals(str, audienceEntity.getUid())) {
                    audienceEntity.setFollowStatus(1);
                    break;
                }
                i++;
            } else if (audienceEntity == null) {
                return;
            }
        }
        this.mAudienceFollowList.remove(audienceEntity);
        this.service.getMUIHelper$minigame_ext_live_stream_release().notifyUpdateAudienceList();
    }

    public final void onForeground(int i) {
        int i2 = 2;
        if (i != 1 && i != 2) {
            this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_process_state_changed", 4));
            return;
        }
        IPCClient iPCClient = this.mIPCClient;
        Gson gson = this.mGJson;
        if (i != 1) {
            i2 = 3;
        }
        iPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act", GsonProtectorUtils.toJson(gson, new SpecialActEntity(i2, 0))));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getAdCfgContent(java.lang.String r4) {
        /*
            r3 = this;
            org.json.JSONObject r0 = r3.mAdMsgCfg
            if (r0 != 0) goto L40
            com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl r0 = r3.service
            com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper r2 = r0.getMCfgHelper$minigame_ext_live_stream_release()
            com.minigame.merge.miniapp.settings.keys.GameSettings$BdpGameLiveConfig r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.BdpGameLiveConfig.MSG_ACT_AD
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "MSG_ACT_AD.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            org.json.JSONObject r0 = r2.getJson(r1)
            r3.mAdMsgCfg = r0
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.optString(r4)
        L21:
            if (r1 != 0) goto L45
        L23:
            java.lang.String r0 = "viewer"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L45
            com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl r0 = r3.service
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Application r1 = r0.getApplicationContext()
            r0 = 2131843237(0x7f1158a5, float:1.9319833E38)
            java.lang.String r0 = com.bytedance.bdp.bdpbase.util.UIUtils.getString(r1, r0)
            return r0
        L3e:
            r1 = 0
            goto L23
        L40:
            java.lang.String r1 = r0.optString(r4)
            goto L21
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveDataHelper.getAdCfgContent(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getSpecialCfgContent(java.lang.String r4) {
        /*
            r3 = this;
            org.json.JSONObject r0 = r3.mSpecialMsgCfg
            if (r0 != 0) goto L40
            com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl r0 = r3.service
            com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper r2 = r0.getMCfgHelper$minigame_ext_live_stream_release()
            com.minigame.merge.miniapp.settings.keys.GameSettings$BdpGameLiveConfig r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.BdpGameLiveConfig.MSG_ACT_SPECIAL
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "MSG_ACT_SPECIAL.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            org.json.JSONObject r0 = r2.getJson(r1)
            r3.mSpecialMsgCfg = r0
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.optString(r4)
        L21:
            if (r1 != 0) goto L45
        L23:
            java.lang.String r0 = "viewer"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L45
            com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl r0 = r3.service
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Application r1 = r0.getApplicationContext()
            r0 = 2131843239(0x7f1158a7, float:1.9319837E38)
            java.lang.String r0 = com.bytedance.bdp.bdpbase.util.UIUtils.getString(r1, r0)
            return r0
        L3e:
            r1 = 0
            goto L23
        L40:
            java.lang.String r1 = r0.optString(r4)
            goto L21
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveDataHelper.getSpecialCfgContent(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onAudienceList(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudienceList: ");
        sb.append(jSONObject);
        AppBrandLogger.d("GLive.client.m.living.data", StringBuilderCache.release(sb));
        this.mAudienceList.clear();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ranks");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object objFromJson = GsonProtectorUtils.fromJson(this.mGJson, jSONArrayOptJSONArray.get(i).toString(), (Class<Object>) AudienceEntity.class);
                if (objFromJson != null) {
                    this.mAudienceList.add(objFromJson);
                }
            }
        }
        this.service.getMUIHelper$minigame_ext_live_stream_release().notifyUpdateAudienceList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onReceivedMessageList(JSONArray jSONArray) {
        GLiveUIContainer mUIContainer$minigame_ext_live_stream_release;
        List<MessageEntity> mMessageList = this.mMessageList;
        Intrinsics.checkNotNullExpressionValue(mMessageList, "mMessageList");
        synchronized (mMessageList) {
            LinkedList linkedList = new LinkedList(this.mMessageList);
            this.mMessageList.clear();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    this.mMessageList.add(this.mGJson.fromJson(String.valueOf(jSONObjectOptJSONObject), MessageEntity.class));
                    this.mMessageSum = TimeMeter.currentMillis();
                }
            }
            if (!linkedList.isEmpty()) {
                this.mMessageList.addAll(linkedList);
            }
        }
        if (this.service.isLiving() && this.service.getMUIHelper$minigame_ext_live_stream_release().getMNeedUpdateUI$minigame_ext_live_stream_release() && (mUIContainer$minigame_ext_live_stream_release = this.service.getMUIHelper$minigame_ext_live_stream_release().getMUIContainer$minigame_ext_live_stream_release()) != null) {
            mUIContainer$minigame_ext_live_stream_release.notifyNormalMsgUpdated(0L, true);
        }
    }

    public final void onBackground(int i) {
        if (i != 1) {
            if (i != 2) {
                this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_process_state_changed", 2));
                return;
            } else {
                this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act", GsonProtectorUtils.toJson(this.mGJson, new SpecialActEntity(3, 1, getSpecialCfgContent("viewer")))));
                addBlockActionMsg();
                return;
            }
        }
        this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act", GsonProtectorUtils.toJson(this.mGJson, new SpecialActEntity(2, 1, getAdCfgContent("viewer")))));
        addBlockActionMsg();
    }

    public final void onPayStateChanged(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPayStateChanged:");
        sb.append(state);
        BdpLogger.d("GLive.client.m.living.data", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(state, "start")) {
            this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act", GsonProtectorUtils.toJson(this.mGJson, new SpecialActEntity(1, 1, getSpecialCfgContent("viewer")))));
            addNonBlockActionMsg();
        } else {
            this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act", GsonProtectorUtils.toJson(this.mGJson, new SpecialActEntity(1, 0))));
        }
    }

    private final boolean onReceivedMessage(MessageEntity messageEntity) {
        boolean zAdd;
        GLiveUIContainer mUIContainer$minigame_ext_live_stream_release;
        if (TextUtils.isEmpty(GLiveUIUtil.INSTANCE.trimTrailingWhitespace(messageEntity.getContent()))) {
            return false;
        }
        if (!TextUtils.isEmpty(messageEntity.getButton())) {
            if (!this.mNoticeMessageList.offer(messageEntity)) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceived Notice Message: ");
            sb.append(this.mNoticeMessageList.size());
            AppBrandLogger.d("GLive.client.m.living.data", StringBuilderCache.release(sb));
            GLiveUIContainer mUIContainer$minigame_ext_live_stream_release2 = this.service.getMUIHelper$minigame_ext_live_stream_release().getMUIContainer$minigame_ext_live_stream_release();
            if (mUIContainer$minigame_ext_live_stream_release2 != null) {
                mUIContainer$minigame_ext_live_stream_release2.notifyInteractMsgUpdated();
            }
            return true;
        }
        List<MessageEntity> mMessageList = this.mMessageList;
        Intrinsics.checkNotNullExpressionValue(mMessageList, "mMessageList");
        synchronized (mMessageList) {
            if (this.mMessageList.size() + 1 >= 200) {
                int i = 0;
                do {
                    this.mMessageList.remove(0);
                    i++;
                } while (i < 70);
            }
            zAdd = this.mMessageList.add(messageEntity);
            this.mMessageSum = TimeMeter.currentMillis();
        }
        if (zAdd && this.service.isLiving() && this.service.getMUIHelper$minigame_ext_live_stream_release().getMNeedUpdateUI$minigame_ext_live_stream_release() && (mUIContainer$minigame_ext_live_stream_release = this.service.getMUIHelper$minigame_ext_live_stream_release().getMUIContainer$minigame_ext_live_stream_release()) != null) {
            mUIContainer$minigame_ext_live_stream_release.notifyNormalMsgUpdated(-1L, false);
        }
        return zAdd;
    }

    public final void onJumping2Game(IAppInfo iAppInfo) {
        String str;
        String str2;
        MetaInfo metaInfo;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJumping2Game:");
        String strBuildLiveTitle = null;
        if (iAppInfo != null && (metaInfo = iAppInfo.getMetaInfo()) != null) {
            str = metaInfo.appId;
        } else {
            str = null;
        }
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("GLive.client.m.living.data", objArr);
        if (iAppInfo != null) {
            JSONObject jSONObject = new JSONObject();
            MetaInfo metaInfo2 = iAppInfo.getMetaInfo();
            if (metaInfo2 != null) {
                str2 = metaInfo2.appId;
            } else {
                str2 = null;
            }
            JSONObject jSONObjectPut = jSONObject.put(Constants.APP_ID, str2);
            GLiveStreamHelper mStreamHelper$minigame_ext_live_stream_release = this.service.getMStreamHelper$minigame_ext_live_stream_release();
            if (mStreamHelper$minigame_ext_live_stream_release != null) {
                strBuildLiveTitle = mStreamHelper$minigame_ext_live_stream_release.buildLiveTitle(iAppInfo.getMetaInfo());
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put(MiPushMessage.KEY_TITLE, strBuildLiveTitle);
            GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = this.service.getMCfgHelper$minigame_ext_live_stream_release();
            String string = GameSettings.BdpGameLiveConfig.MSG_ACT_JUMP_VIEWER.toString();
            Intrinsics.checkNotNullExpressionValue(string, "MSG_ACT_JUMP_VIEWER.toString()");
            String string2 = this.ctx.getApplicationContext().getString(R.string.__res_0x7f1158a6);
            Intrinsics.checkNotNullExpressionValue(string2, "ctx.applicationContext.g…p_g_live_act_jump_viewer)");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2.put("tip", mCfgHelper$minigame_ext_live_stream_release.getString(string, string2)));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject()\n           …              .toString()");
            this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act_jump_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            return;
        }
        this.mIPCClient.sendMethodPacket(IPCUtils.buildMethodPacket("method_special_act_jump_ended", GsonProtectorUtils.toJson(this.mGJson, new SpecialActEntity(4, 0))));
    }

    private final boolean onMethod(JSONObject jSONObject) {
        Object objDecodeMethodParams;
        String string;
        String str;
        MetaInfo metaInfo;
        String str2;
        String str3;
        if (jSONObject == null) {
            return false;
        }
        String strDecodeMethodName = IPCUtils.decodeMethodName(jSONObject);
        if (Intrinsics.areEqual("method_live_status_changed", strDecodeMethodName)) {
            if (Intrinsics.areEqual(Boolean.FALSE, IPCUtils.decodeMethodParams(jSONObject))) {
                AppBrandLogger.e("GLive.client.m.living.data", "LiveRoom Status Changed: offline");
                this.service.stopLive("negative_end");
            }
            return true;
        }
        if (Intrinsics.areEqual("method_on_audience_cnt_changed", strDecodeMethodName)) {
            String str4 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class);
            if (!TextUtils.isEmpty(str4)) {
                AppBrandLogger.d("GLive.client.m.living.data", "onAudienceCountChanged:", String.valueOf(str4));
                JSONObject json = new SandboxJsonObject(str4).toJson();
                String str5 = json.optString("cnt_str", "0");
                long jOptLong = json.optLong("cnt_num", 0L);
                Intrinsics.checkNotNullExpressionValue(str5, "str");
                onAudienceCntChanged(str5, jOptLong);
            }
            return true;
        }
        if (Intrinsics.areEqual("method_on_praise_cnt_changed", strDecodeMethodName)) {
            String str6 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class);
            if (!TextUtils.isEmpty(str6)) {
                AppBrandLogger.d("GLive.client.m.living.data", "onPraiseCountChanged:", String.valueOf(str6));
                JSONObject json2 = new SandboxJsonObject(str6).toJson();
                String str7 = json2.optString("cnt_str", "0");
                long jOptLong2 = json2.optLong("cnt_num", 0L);
                Intrinsics.checkNotNullExpressionValue(str7, "str");
                onPraiseCntChanged(str7, jOptLong2);
            }
            return true;
        }
        if (Intrinsics.areEqual("method_fetch_audience_result", strDecodeMethodName)) {
            String str8 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class);
            if (str8 != null && !TextUtils.isEmpty(str8)) {
                AppBrandLogger.d("GLive.client.m.living.data", "fetchAudienceResult:", str8);
                onAudienceList(new JSONObject(str8));
            }
            return true;
        }
        if (Intrinsics.areEqual("method_fetch_live_data_result", strDecodeMethodName)) {
            String str9 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class);
            if (str9 != null && !TextUtils.isEmpty(str9)) {
                AppBrandLogger.d("GLive.client.m.living.data", "fetchLiveDataResult:", str9);
                this.service.getMGuideQuitHelper$minigame_ext_live_stream_release().onLiveDataFetched(new JSONObject(str9));
            }
            return true;
        }
        if (Intrinsics.areEqual("method_follow_audience_result", strDecodeMethodName) && (str3 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class)) != null) {
            onFollowed(str3);
        }
        if (Intrinsics.areEqual("method_init_message", strDecodeMethodName) && (str2 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class)) != null) {
            onReceivedMessageList(new JSONArray(str2));
        }
        if (Intrinsics.areEqual("method_on_received_message", strDecodeMethodName)) {
            String str10 = (String) IPCUtils.decodeMethodParamsAs(jSONObject, String.class);
            if (str10 != null) {
                AppBrandLogger.d("GLive.client.m.living.data", "onReceived Live Message:", str10);
                MessageEntity messageEntity = (MessageEntity) GsonProtectorUtils.fromJson(this.mGJson, str10, MessageEntity.class);
                if (messageEntity != null) {
                    onReceivedMessage(messageEntity);
                }
            }
            return true;
        }
        if (Intrinsics.areEqual("method_special_acted_jump", strDecodeMethodName) && (objDecodeMethodParams = IPCUtils.decodeMethodParams(jSONObject)) != null && (string = objDecodeMethodParams.toString()) != null) {
            String extra = ((SpecialActEntity) GsonProtectorUtils.fromJson(this.mGJson, string, SpecialActEntity.class)).getExtra();
            IAppInfo mJumping2Game$minigame_ext_live_stream_release = this.service.getMJumping2Game$minigame_ext_live_stream_release();
            if (mJumping2Game$minigame_ext_live_stream_release != null && (metaInfo = mJumping2Game$minigame_ext_live_stream_release.getMetaInfo()) != null) {
                str = metaInfo.appId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(extra, str)) {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 325));
            }
        }
        return false;
    }

    private final void onAudienceCntChanged(String str, long j) {
        GLiveUIBar mUIBar$minigame_ext_live_stream_release;
        this.mAudienceCnt = str;
        this.mAudienceNum = j;
        GLiveUIContainer mUIContainer$minigame_ext_live_stream_release = this.service.getMUIHelper$minigame_ext_live_stream_release().getMUIContainer$minigame_ext_live_stream_release();
        if (mUIContainer$minigame_ext_live_stream_release != null && (mUIBar$minigame_ext_live_stream_release = mUIContainer$minigame_ext_live_stream_release.getMUIBar$minigame_ext_live_stream_release()) != null) {
            mUIBar$minigame_ext_live_stream_release.updateAudienceNum(str);
        }
    }

    private final void onPraiseCntChanged(String str, long j) {
        GLiveUIBar mUIBar$minigame_ext_live_stream_release;
        this.mPraiseCnt = str;
        this.mPraiseNum = j;
        GLiveUIContainer mUIContainer$minigame_ext_live_stream_release = this.service.getMUIHelper$minigame_ext_live_stream_release().getMUIContainer$minigame_ext_live_stream_release();
        if (mUIContainer$minigame_ext_live_stream_release != null && (mUIBar$minigame_ext_live_stream_release = mUIContainer$minigame_ext_live_stream_release.getMUIBar$minigame_ext_live_stream_release()) != null) {
            mUIBar$minigame_ext_live_stream_release.updatePraiseNum(str);
        }
    }

    public GLiveDataHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        IPCClient iPCClient = new IPCClient(IBdpLiveConst.INSTANCE.getLOCAL_SOCKET_PORT());
        iPCClient.registerHandler(this);
        this.mIPCClient = iPCClient;
        this.mGJson = new Gson();
        this.mAudienceCnt = "0";
        this.mPraiseCnt = "0";
        this.mAudienceList = Collections.synchronizedList(new ArrayList());
        this.mAudienceFollowList = Collections.synchronizedList(new ArrayList());
        this.mMessageList = Collections.synchronizedList(new ArrayList());
        this.mMessageSum = TimeMeter.currentMillis();
        this.mNoticeMessageList = new LinkedBlockingQueue<>();
    }
}
