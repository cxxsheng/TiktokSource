package com.ss.android.ugc.aweme.wechattask;

import X.C08CG;
import X.C1129850fOm;
import X.C19921012qD;
import X.C1GPD;
import X.C1GPT;
import X.C1GPW;
import X.C21630519eG;
import X.C21631219eN;
import X.C779860Ubl;
import Y.ACallableS142S0200000_51;
import Y.ACallableS437S0100000_51;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.circle.CircleManager;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster.api.PolarisRequest;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS103S1000000_4;
import kotlin.jvm.internal.ALambdaS2S1000100_4;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS9S1000100_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class DyliteGoldWechatTaskServiceImpl implements IGoldWechatTaskService {
    public static final C1GPD Companion = new Object() { // from class: X.1GPD
    };
    public boolean afterSetTaskInfo;
    public String lastTryShowEntranceAid;
    public boolean openTaskTestLog;
    public final QLiveData<C21630519eG> taskLive = new QLiveData<>();
    public final WeChatTaskRulesManager rulesManager = new WeChatTaskRulesManager();

    public boolean getTaskTestRemindOpen() {
        return this.openTaskTestLog;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public QLiveData<C21630519eG> taskLiveDate() {
        return this.taskLive;
    }

    public QUIModule provideWechatGoldButton() {
        return new WechatTaskBottomModule();
    }

    public void testClear() {
        C19921012qD.LIZ().clear();
    }

    private final void initObserve() {
        C08CG.LIZ(new ALambdaS882S0100000_51(this, 370));
    }

    public DyliteGoldWechatTaskServiceImpl() {
        initObserve();
        Lazy lazy = CircleManager.LIZ;
        CircleManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public int getExistRemainSecond() {
        Integer numLJI;
        C1GPW c1gpw = this.rulesManager.LJ;
        if (c1gpw != null && (numLJI = c1gpw.LJI()) != null) {
            return numLJI.intValue();
        }
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public boolean noTaskBottomInfoAfterInit() {
        Integer numLJFF;
        boolean z = false;
        if (!this.afterSetTaskInfo) {
            return false;
        }
        if (!this.rulesManager.LIZ()) {
            return true;
        }
        C1GPW c1gpw = this.rulesManager.LJ;
        if (c1gpw != null && (numLJFF = c1gpw.LJFF()) != null && numLJFF.intValue() == 2) {
            z = true;
        }
        return !z;
    }

    public void openTaskTestRemind(boolean z) {
        this.openTaskTestLog = z;
        Lazy lazy = CircleManager.LIZ;
        CircleManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void logRemindForTest(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (this.openTaskTestLog) {
            C08CG.LIZ(new ALambdaS103S1000000_4(str, 8));
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void newAidBind(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        weChatTaskRulesManager.getClass();
        if (!TextUtils.isEmpty(aid)) {
            Task.callInBackground(new ACallableS437S0100000_51(weChatTaskRulesManager, 17));
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void setShareTaskInfo(C1GPW c1gpw) {
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        weChatTaskRulesManager.LJ = c1gpw;
        Task.callInBackground(new ACallableS142S0200000_51(weChatTaskRulesManager, c1gpw, 1));
        this.afterSetTaskInfo = true;
    }

    public boolean needPanelMask(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!this.rulesManager.LIZ()) {
            return false;
        }
        String string = bundle.getString("dylite_share_form_event_type");
        this.rulesManager.getClass();
        return Intrinsics.areEqual("homepage_hot", string);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void otherBusinessShareTaskStart(Aweme aweme) {
        String aid;
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        weChatTaskRulesManager.getClass();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid) && !weChatTaskRulesManager.LIZLLL.contains(aid)) {
            weChatTaskRulesManager.LIZLLL.add(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void feedProgressAsyncChange(Aweme aweme, float f) {
        Integer numLJFF;
        float fIntValue;
        Integer numLJ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        weChatTaskRulesManager.getClass();
        C1GPW c1gpw = weChatTaskRulesManager.LJ;
        if (c1gpw != null && (numLJFF = c1gpw.LJFF()) != null && numLJFF.intValue() == 2) {
            C1GPW c1gpw2 = weChatTaskRulesManager.LJ;
            if (c1gpw2 != null && (numLJ = c1gpw2.LJ()) != null) {
                fIntValue = numLJ.intValue();
            } else {
                fIntValue = 60.0f;
            }
            if (f > fIntValue && !Intrinsics.areEqual(weChatTaskRulesManager.LIZ, aweme.getAid())) {
                weChatTaskRulesManager.LIZ = aweme.getAid();
                weChatTaskRulesManager.LJ(2, aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void actualShowCoin(String aid, int i) {
        String str;
        String strLIZ;
        String strLJIIIIZZ;
        String strLJII;
        Intrinsics.checkNotNullParameter(aid, "aid");
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        weChatTaskRulesManager.getClass();
        if (!TextUtils.isEmpty(aid)) {
            if (i == 2) {
                str = "feed";
            } else {
                str = "panel";
            }
            C1GPW c1gpw = weChatTaskRulesManager.LJ;
            String str2 = "";
            if (c1gpw == null || (strLIZ = c1gpw.LIZ()) == null) {
                strLIZ = "";
            }
            C1GPW c1gpw2 = weChatTaskRulesManager.LJ;
            if (c1gpw2 != null && (strLJII = c1gpw2.LJII()) != null) {
                str2 = strLJII;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("activity_name", strLIZ);
            eventMapBuilderNewBuilder.appendParam("share_scene", str2);
            eventMapBuilderNewBuilder.appendParam("share_from", str);
            eventMapBuilderNewBuilder.appendParam("channel_type", "0");
            eventMapBuilderNewBuilder.appendParam("item_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.wechattask.WechatEventHelper", "com.ss.android.ugc.aweme.wechattask.WechatEventHelper", "sharePanelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            if (!weChatTaskRulesManager.LIZIZ.containsKey(aid)) {
                Task.callInBackground(new ACallableS437S0100000_51(weChatTaskRulesManager, 16));
            }
            weChatTaskRulesManager.LIZIZ.put(aid, Integer.valueOf(i));
            C21631219eN.LIZIZ.taskLiveDate().setValue(new C21630519eG(aid, i, 1));
            INativeGoldTaskManager iNativeGoldTaskManagerLIZ = DowngradeNativeGoldTaskManagerImpl.LIZ();
            if (iNativeGoldTaskManagerLIZ != null) {
                C1GPW c1gpw3 = weChatTaskRulesManager.LJ;
                if (c1gpw3 == null || (strLJIIIIZZ = c1gpw3.LJIIIIZZ()) == null) {
                    strLJIIIIZZ = "gold_wechat_task_key";
                }
                iNativeGoldTaskManagerLIZ.setTaskDoing(aid, strLJIIIIZZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void commandParse(String str, String str2) {
        if (!Intrinsics.areEqual(str, "aweme_lite_feed_fission")) {
            return;
        }
        try {
            Intrinsics.checkNotNull(str2);
            String inviteToken = new JSONObject(new JSONObject(str2).get("carrier_dep_info").toString()).get("invite_token").toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.isEmpty(inviteToken)) {
                PolarisRequest polarisRequest = C1129850fOm.LIZ;
                Intrinsics.checkNotNullParameter(inviteToken, "inviteToken");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("invite_token", inviteToken);
                jsonObject.addProperty("invite_from", "aweme_lite_feed_fission");
                C1129850fOm.LIZ.ackInvite(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS9S1000100_25("/luckycat/activity/i/api/v1/i/invite/ack_invite/", jCurrentTimeMillis, 2), 50), new AConsumerS138S0100000_51((Function1) new ALambdaS2S1000100_4("/luckycat/activity/i/api/v1/i/invite/ack_invite/", jCurrentTimeMillis, 0), 50));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wec.dyl2", "com5pa", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("command parse e:");
            sb.append(th);
            C779860Ubl.LIZIZ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb));
        }
    }

    public final void bindWechatTask(View view, C21630519eG c21630519eG, String str) {
        Integer numValueOf;
        boolean z;
        if (c21630519eG != null) {
            if (c21630519eG.LIZJ == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                UIUtils.setViewVisibility(view, 8);
                return;
            } else if (c21630519eG != null && c21630519eG.LIZJ == 2 && Intrinsics.areEqual(str, c21630519eG.LIZ)) {
                UIUtils.setViewVisibility(view, 8);
                return;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            String str2 = null;
            if (c21630519eG != null) {
                str2 = c21630519eG.LIZ;
            }
            if (Intrinsics.areEqual(str, str2) && c21630519eG != null && c21630519eG.LIZJ != 1 && (numValueOf = Integer.valueOf(c21630519eG.LIZIZ)) != null && numValueOf.intValue() == 1) {
                UIUtils.setViewVisibility(view, 0);
                if (str == null) {
                    str = "";
                }
                actualShowCoin(str, 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0005, B:8:0x0020, B:16:0x0031, B:18:0x0037, B:19:0x0043, B:6:0x0018), top: B:24:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void maskStateChange(final android.view.View r6, android.os.Bundle r7, androidx.lifecycle.LifecycleOwner r8) {
        /*
            r5 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "dylite_share_aid_bundle_mark"
            java.lang.String r3 = r7.getString(r0)     // Catch: java.lang.Throwable -> L4d
            com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager r2 = r5.rulesManager     // Catch: java.lang.Throwable -> L4d
            r2.getClass()     // Catch: java.lang.Throwable -> L4d
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L4d
            r1 = 0
            if (r0 == 0) goto L18
            goto L24
        L18:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r2.LIZIZ     // Catch: java.lang.Throwable -> L4d
            boolean r0 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L25
        L20:
            com.bytedance.common.utility.UIUtils.setViewVisibility(r6, r1)     // Catch: java.lang.Throwable -> L4d
            goto L28
        L24:
            r0 = 0
        L25:
            r1 = 8
            goto L20
        L28:
            if (r0 == 0) goto L35
            if (r3 != 0) goto L2d
            goto L2f
        L2d:
            r1 = r3
            goto L31
        L2f:
            java.lang.String r1 = ""
        L31:
            r0 = 1
            r5.actualShowCoin(r1, r0)     // Catch: java.lang.Throwable -> L4d
        L35:
            if (r8 == 0) goto L43
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData r1 = r5.taskLiveDate()     // Catch: java.lang.Throwable -> L4d
            X.1GPC r0 = new X.1GPC     // Catch: java.lang.Throwable -> L4d
            r0.<init>()     // Catch: java.lang.Throwable -> L4d
            r1.observe(r8, r0)     // Catch: java.lang.Throwable -> L4d
        L43:
            Y.ACallableS28S1100000_51 r1 = new Y.ACallableS28S1100000_51     // Catch: java.lang.Throwable -> L4d
            r0 = 5
            r1.<init>(r5, r3, r0)     // Catch: java.lang.Throwable -> L4d
            bolts.Task.callInBackground(r1)     // Catch: java.lang.Throwable -> L4d
            return
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.wec.dyl2"
            java.lang.String r2 = "massta1cha"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "maskStateChange e:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DyliteGoldWechatTaskServiceImpl"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wechattask.DyliteGoldWechatTaskServiceImpl.maskStateChange(android.view.View, android.os.Bundle, androidx.lifecycle.LifecycleOwner):void");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public void onWechatBottomClick(Context context, Aweme aweme, String eventType) {
        String str;
        String json;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AwemeLiteStruct liteInfo = aweme.getLiteInfo();
        String str2 = "";
        if (liteInfo == null || (awemeLiteFeedFissionStruct = liteInfo.feedFission) == null || (str = awemeLiteFeedFissionStruct.inviteToken) == null) {
            str = "";
        }
        linkedHashMap.put("invite_token", str);
        try {
            json = GsonUtil.toJson(linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wec.dyl2", "owecbotcl", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
        if (shareServiceLIZIZ != null) {
            Intrinsics.checkNotNull(json);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("force_command_message_share_scene", "aweme_lite_feed_fission");
            shareServiceLIZIZ.shareToWechat(aweme, context, "aweme_lite_feed_fission", eventType, "", json, linkedHashMap2, new ALambdaS882S0100000_51(aweme, 371), AFLambdaS349S0000000_51.get$arr$(231));
        }
        C1GPT c1gpt = this.rulesManager.LJFF;
        c1gpt.LIZ = 0;
        c1gpt.LIZIZ = 0;
        c1gpt.LIZJ = 0L;
        c1gpt.LIZLLL = false;
        Keva kevaLIZ = C19921012qD.LIZ();
        kevaLIZ.erase("invalid_show_times_wechat_map");
        kevaLIZ.erase("invalid_show_times_wechat_number");
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        String aid = aweme.getAid();
        if (aid != null) {
            str2 = aid;
        }
        weChatTaskRulesManager.LIZJ(2, str2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public boolean onWechatPanelIconClick(Context context, Aweme aweme, String eventType) {
        String str;
        String json;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null || !Intrinsics.areEqual("homepage_hot", eventType)) {
            return false;
        }
        WeChatTaskRulesManager weChatTaskRulesManager = this.rulesManager;
        String aid = aweme.getAid();
        weChatTaskRulesManager.getClass();
        if (TextUtils.isEmpty(aid) || !weChatTaskRulesManager.LIZIZ.containsKey(aid)) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AwemeLiteStruct liteInfo = aweme.getLiteInfo();
        String str2 = "";
        if (liteInfo == null || (awemeLiteFeedFissionStruct = liteInfo.feedFission) == null || (str = awemeLiteFeedFissionStruct.inviteToken) == null) {
            str = "";
        }
        linkedHashMap.put("invite_token", str);
        try {
            json = GsonUtil.toJson(linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wec.dyl2", "owecpaniccl", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
        if (shareServiceLIZIZ != null) {
            Intrinsics.checkNotNull(json);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("force_command_message_share_scene", "aweme_lite_feed_fission");
            shareServiceLIZIZ.shareToWechat(aweme, context, "aweme_lite_feed_fission", eventType, "click_share_button", json, linkedHashMap2, new ALambdaS882S0100000_51(aweme, 372), AFLambdaS349S0000000_51.get$arr$(232));
        }
        C1GPT c1gpt = this.rulesManager.LJFF;
        c1gpt.LIZ = 0;
        c1gpt.LIZIZ = 0;
        c1gpt.LIZJ = 0L;
        c1gpt.LIZLLL = false;
        Keva kevaLIZ = C19921012qD.LIZ();
        kevaLIZ.erase("invalid_show_times_wechat_map");
        kevaLIZ.erase("invalid_show_times_wechat_number");
        WeChatTaskRulesManager weChatTaskRulesManager2 = this.rulesManager;
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            str2 = aid2;
        }
        weChatTaskRulesManager2.LIZJ(1, str2);
        return true;
    }
}
