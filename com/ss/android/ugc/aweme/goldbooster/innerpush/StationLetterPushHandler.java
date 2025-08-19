package com.ss.android.ugc.aweme.goldbooster.innerpush;

import X.C559630LqQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeLongLinkServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkMsgArgs;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkMsgExtra;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.RemoteLongLinkMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StationLetterPushHandler extends AbsBaseInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "gold_task";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ALog.i("StationLetter-StationLetterPushHandler", "showInnerPush() called;");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", String.valueOf(message.getId()));
        eventMapBuilderNewBuilder.appendParam("group_id", String.valueOf(message.getGroupId()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_inner_push_receive", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushHandler", "com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushHandler", "showInnerPush", "(Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)V", "0");
        DowngradeLongLinkServiceImpl.LIZJ().LIZ(innerMegToRemoteLongLinkMsg(message));
    }

    private final RemoteLongLinkMessage innerMegToRemoteLongLinkMsg(InnerPushMessage innerPushMessage) {
        RemoteLongLinkMessage remoteLongLinkMessage = new RemoteLongLinkMessage();
        remoteLongLinkMessage.setPushShowType(innerPushMessage.getPushShowType());
        remoteLongLinkMessage.setRid(innerPushMessage.getId());
        remoteLongLinkMessage.setGroupId(innerPushMessage.getGroupId());
        String title = innerPushMessage.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        remoteLongLinkMessage.setTitle(title);
        String text = innerPushMessage.getText();
        if (text == null) {
            text = "";
        }
        remoteLongLinkMessage.setContent(text);
        String openUrl = innerPushMessage.getOpenUrl();
        if (openUrl == null) {
            openUrl = "";
        }
        remoteLongLinkMessage.setOpenUrl(openUrl);
        String imageUrl = innerPushMessage.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        remoteLongLinkMessage.setImageUrl(imageUrl);
        String extraStr = innerPushMessage.getExtraStr();
        if (extraStr == null) {
            extraStr = "";
        }
        remoteLongLinkMessage.setExtraStr(extraStr);
        if (!TextUtils.isEmpty(innerPushMessage.getExtraStr())) {
            try {
                LongLinkMsgExtra longLinkMsgExtra = (LongLinkMsgExtra) new Gson().fromJson(innerPushMessage.getExtraStr(), LongLinkMsgExtra.class);
                longLinkMsgExtra.setMessage(innerPushMessage);
                LongLinkMsgArgs msgArgs = longLinkMsgExtra.getMsgArgs();
                if (msgArgs != null && msgArgs.getUserPsortParams() == 1) {
                    longLinkMsgExtra.setUserPsortParams(true);
                    String title2 = innerPushMessage.getTitle();
                    if (title2 == null) {
                        title2 = "";
                    }
                    longLinkMsgExtra.setTitle(title2);
                    String text2 = innerPushMessage.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    longLinkMsgExtra.setText(text2);
                    String openUrl2 = innerPushMessage.getOpenUrl();
                    if (openUrl2 == null) {
                        openUrl2 = "";
                    }
                    longLinkMsgExtra.setOpenUrl(openUrl2);
                    String imageUrl2 = innerPushMessage.getImageUrl();
                    if (imageUrl2 != null) {
                        str = imageUrl2;
                    }
                    longLinkMsgExtra.setImageUrl(str);
                }
                remoteLongLinkMessage.setMExtra(longLinkMsgExtra);
                return remoteLongLinkMessage;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.inn.sta103", "innmeg1trem1lonlinms", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse LongLinkMsgExtra fail: ");
                sb.append(th.getMessage());
                IMLog.i(StringBuilderCache.release(sb));
            }
        }
        return remoteLongLinkMessage;
    }
}
