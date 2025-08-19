package com.minigame.merge.miniapp.titlemenu;

import X.C472780IZd;
import X.C482310Ip0;
import X.C496360JRv;
import X.InterfaceC486690Iw4;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MoreMenuHelperService extends ContextService<BdpAppContext> {
    public InterfaceC486690Iw4 a;
    public volatile BdpAwemeService.AwemeOfficialAccountInfo b;
    public volatile FollowAwemeModel c;
    public volatile ShareInfoModel mShareInfoModel;
    public final String mTag;

    public final InterfaceC486690Iw4 getMForeBackgroundListener() {
        return this.a;
    }

    public final BdpAwemeService.AwemeOfficialAccountInfo getMInfo() {
        return this.b;
    }

    public final FollowAwemeModel getMModel() {
        return this.c;
    }

    public final void dismiss() {
        InterfaceC486690Iw4 interfaceC486690Iw4 = this.a;
        if (interfaceC486690Iw4 != null) {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LJFF(interfaceC486690Iw4);
        }
    }

    public final void preloadFollowAwemeModel() {
        if (this.b != null && this.c != null) {
            return;
        }
        BdpPool.execute(new ALambdaS842S0100000_11(this, 459));
    }

    public final void setMForeBackgroundListener(InterfaceC486690Iw4 interfaceC486690Iw4) {
        this.a = interfaceC486690Iw4;
    }

    public final void setMInfo(BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo) {
        this.b = awemeOfficialAccountInfo;
    }

    public final void setMModel(FollowAwemeModel followAwemeModel) {
        this.c = followAwemeModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreMenuHelperService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mTag = "MoreMenuHelperService";
    }

    public final void getAwemeModel(final Function1<? super FollowAwemeModel, Unit> showAwemeModel) {
        Intrinsics.checkNotNullParameter(showAwemeModel, "showAwemeModel");
        ((AwemeService) getAppContext().getService(AwemeService.class)).getFollowAwemeModel(new AwemeCallback() { // from class: X.0JLK
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
            public final void onSuccess(FollowAwemeModel awemeModel) {
                Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                this.LIZ.setMModel(awemeModel);
                showAwemeModel.invoke(awemeModel);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
            public final void onFailure(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                String str = this.LIZ.mTag;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAwemeModel error");
                sb.append(msg);
                BdpLogger.e(str, StringBuilderCache.release(sb));
                showAwemeModel.invoke(null);
            }
        });
    }

    public final boolean showOwnGame(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((MGDataManager) context.getService(MGDataManager.class)).getSetting().LJIILLIIL > 0) {
            return true;
        }
        return false;
    }

    public final boolean checkAwemeModelUnavailable(FollowAwemeModel awemeModel) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        if (!Intrinsics.areEqual(awemeModel.getUid(), "0") && !TextUtils.isEmpty(awemeModel.getSecUid()) && !TextUtils.isEmpty(awemeModel.getUid())) {
            return false;
        }
        return true;
    }

    public final void showToast(WeakReference<Dialog> weakReference) {
        Activity currentActivity;
        Dialog dialog = weakReference.get();
        if (dialog != null && dialog.isShowing() && (currentActivity = getAppContext().getCurrentActivity()) != null) {
            ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
            String string = currentActivity.getString(R.string.__res_0x7f1157f1);
            Intrinsics.checkNotNullExpressionValue(string, "activtiy.getString(R.str…ialog_friend_toast_error)");
            globalInstance.showToast(currentActivity, string, 2000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getAwemeOfficialAccountInfo(final kotlin.jvm.functions.Function1<? super com.byted.mgl.merge.service.api.aweme.BdpAwemeService.AwemeOfficialAccountInfo, kotlin.Unit> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "showAccountInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel r0 = r5.c
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r5.checkAwemeModelUnavailable(r0)
            if (r0 == 0) goto L14
            r6.invoke(r1)
            return
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L2c
        L18:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService> r0 = com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService r1 = (com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService) r1
            X.0JLJ r0 = new X.0JLJ
            r0.<init>()
            r1.getFollowAwemeModel(r0)
        L2c:
            com.byted.mgl.merge.service.api.aweme.BdpAwemeService$AwemeOfficialAccountInfo r4 = r5.b
            if (r4 == 0) goto L57
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService> r0 = com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService.class
            com.bytedance.bdp.appbase.context.service.ContextService r3 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService r3 = (com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService) r3
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r2 = r0.getUid()
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getSecUid()
            X.0JLH r0 = new X.0JLH
            r0.<init>()
            r3.checkFollowAwemeState(r2, r1, r0)
            return
        L57:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.byted.mgl.merge.service.api.aweme.BdpAwemeService> r0 = com.byted.mgl.merge.service.api.aweme.BdpAwemeService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r3 = r1.getService(r0)
            com.byted.mgl.merge.service.api.aweme.BdpAwemeService r3 = (com.byted.mgl.merge.service.api.aweme.BdpAwemeService) r3
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r2 = r0.getUid()
            com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getSecUid()
            X.0JLN r0 = new X.0JLN
            r0.<init>()
            r3.getAwemeOfficialAccountInfo(r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService.getAwemeOfficialAccountInfo(kotlin.jvm.functions.Function1):void");
    }

    public final boolean showGameCommunity(BdpAppContext context) {
        JSONObject extra;
        String appId;
        Intrinsics.checkNotNullParameter(context, "context");
        SchemaInfo schemeInfo = context.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (extra = schemeInfo.getExtra()) == null || !extra.has("role") || (appId = context.getAppInfo().getAppId()) == null) {
            return false;
        }
        String gameDetailSchema = ((IDouyinInfoInterface) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IDouyinInfoInterface.class)).getGameDetailSchema(schemeInfo.getAppId());
        if (TextUtils.isEmpty(gameDetailSchema)) {
            String str = this.mTag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGameDetailSchema error");
            sb.append(gameDetailSchema);
            BdpLogger.e(str, StringBuilderCache.release(sb));
            return false;
        }
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_GAME_DETAIL_ENTRANCE.toString());
        if (jSONObjectLIZIZ == null) {
            return false;
        }
        if (jSONObjectLIZIZ.optInt("all_display", 0) == 1) {
            return true;
        }
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectLIZIZ, "app_list");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(appId, jSONArray.optString(i, ""))) {
                    return true;
                }
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor3", "sgacom41", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e(this.mTag, "app_list json parser error");
            return false;
        }
    }

    public final void loadFriendsData(int i, Function1<? super JSONArray, Unit> showFriends) {
        Intrinsics.checkNotNullParameter(showFriends, "showFriends");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS104S0201000_11(this, (MoreMenuHelperService) i, (int) showFriends, (Function1<? super JSONArray, Unit>) 4));
    }

    public final void openAwemeUserProfileOnResume(final FollowAwemeModel awemeModel, final Function1<? super Boolean, Unit> showFollow) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        Intrinsics.checkNotNullParameter(showFollow, "showFollow");
        if (checkAwemeModelUnavailable(awemeModel)) {
            return;
        }
        ((AwemeService) getAppContext().getService(AwemeService.class)).checkFollowAwemeState(awemeModel.getUid(), awemeModel.getSecUid(), new FollowAwemeCallback(this) { // from class: X.0JLI
            public final /* synthetic */ MoreMenuHelperService LIZIZ;

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFollowAwemeResult(Boolean bool) {
                String str;
                if (bool != null) {
                    bool.booleanValue();
                    showFollow.invoke(bool);
                    if (bool.booleanValue()) {
                        str = "check";
                    } else {
                        str = "follow";
                    }
                    C482310Ip0.LJIJJ(this.LIZIZ.getAppContext(), "mp_follow_aweme_btn_show", awemeModel.getUid(), str);
                }
            }

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFailure(int i, String str) {
                String str2 = this.LIZIZ.mTag;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkFollowAwemeState: code: ");
                sb.append(i);
                sb.append(" msg: ");
                sb.append(str);
                BdpLogger.e(str2, StringBuilderCache.release(sb));
            }

            {
                this.LIZIZ = this;
            }
        });
    }

    public final void followDesignateAwemeUser(FollowAwemeModel awemeModel, final Function1<? super Boolean, Unit> showFollow) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        Intrinsics.checkNotNullParameter(showFollow, "showFollow");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).followAwemeAccountWithOutJump(awemeModel.getUid(), awemeModel.getSecUid(), 1, -1, -1, null, -1, null, new BdpAwemeService.FollowStatusListener(this) { // from class: com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService.followDesignateAwemeUser.1
            public final /* synthetic */ MoreMenuHelperService LIZIZ;

            {
                this.LIZIZ = this;
            }

            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.FollowStatusListener
            public final void onFollow(int i) {
                boolean z = true;
                if (i != 1 && i != 2) {
                    z = false;
                }
                showFollow.invoke(Boolean.valueOf(z));
                BdpPool.postMain(new ALambdaS124S0110000_11(z, this.LIZIZ, 7));
            }
        }, getAppContext().getAppInfo().getAppId());
        C482310Ip0.LJIJJ(getAppContext(), "mp_follow_aweme_btn_click", awemeModel.getUid(), "follow");
    }

    public final void openAwemeUserProfile(final FollowAwemeModel awemeModel, final Function1<? super Boolean, Unit> showFollow) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        Intrinsics.checkNotNullParameter(showFollow, "showFollow");
        AwemeService awemeService = (AwemeService) getAppContext().getService(AwemeService.class);
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        this.a = new InterfaceC486690Iw4() { // from class: com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService$registerForeBackgroundManager$1
            @Override // X.InterfaceC486690Iw4
            public final void onBackground() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onBackgroundOverLimitTime() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onForeground() {
                InterfaceC486690Iw4 mForeBackgroundListener = this.LIZ.getMForeBackgroundListener();
                if (mForeBackgroundListener != null) {
                    ((MiniAppStatusService) this.LIZ.getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LJFF(mForeBackgroundListener);
                }
                BdpPool.postMain(new ALambdaS285S0300000_11(this.LIZ, (MoreMenuHelperService) awemeModel, (FollowAwemeModel) showFollow, (Function1<? super Boolean, Unit>) 39));
            }
        };
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.a);
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.a);
        awemeService.openAwemeUserProfile(currentActivity, awemeModel.getUid(), awemeModel.getSecUid(), false, new FollowAwemeCallback() { // from class: X.0JLQ
            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFailure(int i, String str) {
            }

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFollowAwemeResult(Boolean bool) {
            }
        });
        C482310Ip0.LJIJJ(getAppContext(), "mp_follow_aweme_head_click", awemeModel.getUid(), null);
    }

    public final void sendMessage(JSONObject userJson, WeakReference<Dialog> weakReference) throws JSONException {
        Intrinsics.checkNotNullParameter(userJson, "userJson");
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        ShareInfoModel shareInfoModel = this.mShareInfoModel;
        if (shareInfoModel != null) {
            createShareInfoJson(shareInfoModel, userJson, weakReference);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ShareRequester shareRequester = new ShareRequester(getAppContext());
        ShareAppMessageEntity shareAppMessageEntity = new ShareAppMessageEntity(null, null, null, null, null, null, null, null, null, false, null);
        String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f1157f2);
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            Dialog loadingDialog = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingDialog(currentActivity, strLJIIJJI);
            if (loadingDialog != null) {
                loadingDialog.setCanceledOnTouchOutside(false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
            ShareInfoModel shareInfoModel2 = ShareInfoModel.parse(getAppContext(), shareAppMessageEntity);
            Intrinsics.checkNotNullExpressionValue(shareInfoModel2, "shareInfoModel");
            Chain<N> map = shareRequester.LJIIJ(shareInfoModel2, 6000L).map(new ALambdaS172S0400000_11(loadingDialog, (Dialog) this, (MoreMenuHelperService) weakReference, (WeakReference<Dialog>) userJson, (JSONObject) 30));
            map.postOnMain();
            map.start(null);
        }
    }

    public final void createShareInfoJson(ShareInfoModel shareInfoModel, JSONObject jSONObject, final WeakReference<Dialog> weakReference) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("token", shareInfoModel.shareToken);
            jSONObject2.put("ug_url", shareInfoModel.outerShareUrl);
            jSONObject2.put(MiPushMessage.KEY_TITLE, shareInfoModel.title);
            jSONObject2.put("image_url", shareInfoModel.imageUrl);
            jSONObject2.put("mini_image_url", shareInfoModel.miniImageUrl);
            jSONObject2.put("share_extra", shareInfoModel.shareExtra);
            jSONObject2.put(MiPushMessage.KEY_DESC, shareInfoModel.desc);
            jSONObject2.put("is_default_title", false);
            jSONObject2.put("is_default_image_url", false);
            jSONObject2.put("is_default_desc", false);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor3", "cshij", "org/json/JSONException", ProfileManager.VERSION);
            String str = this.mTag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createShareInfoJson error:");
            sb.append(e.getMessage());
            BdpLogger.e(str, StringBuilderCache.release(sb));
        }
        SendMessageDialog.Companion.sendMessage(getAppContext(), null, jSONObject2, jSONObject, "more_selected", new MessageSendCallback() { // from class: X.0JLO
            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback
            public final void onResult(int i, String str2, int i2) {
                Dialog dialog = weakReference.get();
                if (dialog != null) {
                    MoreMenuHelperService moreMenuHelperService = this;
                    WeakReference<Dialog> weakReference2 = weakReference;
                    if (dialog.isShowing()) {
                        MessageSendCallback.Companion companion = MessageSendCallback.Companion;
                        if (companion.getRESILT_SEND_SUCCEED() == i) {
                            dialog.dismiss();
                        }
                        if (companion.getRESULT_SEND_INVALID() == i) {
                            moreMenuHelperService.showToast(weakReference2);
                        }
                    }
                }
            }
        });
    }
}
