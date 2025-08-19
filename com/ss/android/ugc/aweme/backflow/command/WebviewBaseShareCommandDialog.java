package com.ss.android.ugc.aweme.backflow.command;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1440650nU4;
import X.C1865307Ce;
import X.C19512111Fk;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friend_video_share.spi.FriendVideoShareDefaultServiceImpl;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.friend_video_share.IFriendVideoShareService;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class WebviewBaseShareCommandDialog extends Dialog implements View.OnClickListener, WeakHandler.IHandler {
    public static WebviewShareApi mApi;
    public final String POP_UP;
    public final String WEBCAST_LYNX_VIEW;
    public WeakHandler handler;
    public boolean isNeedQueryUser;
    public boolean isOutAppShareDirect;
    public Context mContext;
    public String mCoverUrl;
    public String mDes;
    public Schema mSchema;
    public String type;
    public User user;

    public interface WebviewShareApi {
        @GET
        ListenableFuture<String> getWebviewShareInfo(@Url String str);
    }

    public void com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private String getEnterFrom() {
        String str = this.type;
        str.getClass();
        String str2 = "pic";
        if (!str.equals("pic")) {
            str2 = "link";
            if (!str.equals("link")) {
                return "token";
            }
        }
        return str2;
    }

    private boolean needQueryUser() {
        IIMService iIMServiceLJIILLIIL;
        if (this.mSchema != null && this.isOutAppShareDirect && (iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && !iIMServiceLJIILLIIL.getContactService().LJJJJJL(this.mSchema.getShareUserId(), this.mSchema.getSecUid())) {
            return true;
        }
        return false;
    }

    public void goToSchema() {
        try {
            if (interceptGoToSchema(this.mSchema).booleanValue()) {
                return;
            }
            Schema schema = this.mSchema;
            if (schema != null) {
                schema.toString();
            }
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            C1440650nU4 c1440650nU4 = new C1440650nU4(getNewSchemaIfNeed(this.mSchema.getSchema()));
            c1440650nU4.LIZLLL("from_uid", this.mSchema.getShareUserId());
            c1440650nU4.LIZIZ("hide_more", 0);
            c1440650nU4.LIZLLL("previous_page", "token");
            intent.setData(Uri.parse(c1440650nU4.LJ()));
            intent.putExtra("from_token", this.type);
            intent.putExtra("token_request_id", this.mSchema.getRid());
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.web16", "gotsc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(WebviewBaseShareCommandDialog webviewBaseShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(webviewBaseShareCommandDialog, false);
        }
        webviewBaseShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(WebviewBaseShareCommandDialog webviewBaseShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(webviewBaseShareCommandDialog, true);
        }
        webviewBaseShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(WebviewBaseShareCommandDialog webviewBaseShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(webviewBaseShareCommandDialog, false);
        }
        webviewBaseShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog__onStop$___twin___();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof User) {
                this.user = (User) obj;
            }
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public void setDesc(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mDes = str;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static Map<String, String> getWebviewShareInfo(String str) {
        if (mApi == null) {
            mApi = (WebviewShareApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(WebviewShareApi.class);
        }
        try {
            return getHtmlMeta(mApi.getWebviewShareInfo(str).get());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.web16", "gwebshi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void setSchema(Schema schema) {
        this.mSchema = schema;
        boolean zNeedQueryUser = needQueryUser();
        this.isNeedQueryUser = zNeedQueryUser;
        if (zNeedQueryUser) {
            WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(weakHandler, "WebviewBaseShareCommandDialog_setSchema_handler");
            WeakHandler weakHandler2 = weakHandler;
            this.handler = weakHandler2;
            C19512111Fk.LIZIZ.queryProfileWithId(weakHandler2, this.mSchema.getShareUserId(), 0);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_WebviewBaseShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public static Map<String, String> getHtmlMeta(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("<meta name=\"aweme:(.+?)\" content=\"(.*?)\">").matcher(str);
                while (matcher.find()) {
                    if (!TextUtils.isEmpty(matcher.group(1)) && !TextUtils.isEmpty(matcher.group(2))) {
                        map.put(matcher.group(1), matcher.group(2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.web16", "ghtmmet1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return map;
    }

    private String getNewSchemaIfNeed(String str) {
        Uri uri;
        List<String> queryParameters;
        if (!TextUtils.isEmpty(str) && (queryParameters = (uri = Uri.parse(str)).getQueryParameters("url")) != null && queryParameters.size() != 0) {
            Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
            for (String str2 : uri.getQueryParameterNames()) {
                if (TextUtils.equals("url", str2)) {
                    builderClearQuery.appendQueryParameter("url", getNewUrlIfNeed(uri.getQueryParameter(str2)));
                } else {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            return builderClearQuery.build().toString();
        }
        return str;
    }

    private String getNewUrlIfNeed(String str) throws UnsupportedEncodingException {
        String string;
        String strDecode;
        Uri uri;
        List<String> queryParameters;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            strDecode = URLDecoder.decode(str, "UTF-8");
            uri = Uri.parse(strDecode);
            queryParameters = uri.getQueryParameters("source");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.web16", "gneurifnee", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            string = null;
        }
        if (queryParameters != null && queryParameters.contains("groupbuy")) {
            Uri.Builder builderClearQuery = Uri.parse(strDecode).buildUpon().clearQuery();
            for (String str2 : uri.getQueryParameterNames()) {
                if (TextUtils.equals("enter_from", str2)) {
                    builderClearQuery.appendQueryParameter("enter_from", getEnterFrom());
                } else {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            string = builderClearQuery.build().toString();
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            return str;
        }
        return strDecode;
    }

    private Boolean interceptGoToSchema(Schema schema) {
        IFriendVideoShareService iFriendVideoShareServiceLIZ;
        Activity previousActivity;
        Uri uri = Uri.parse(schema.getSchema());
        if ("webcast_lynxview".equals(uri.getHost()) && "popup".equals(uri.getQueryParameter("type")) && (previousActivity = ActivityStack.getPreviousActivity()) != null) {
            return Boolean.valueOf(ShareProxyService.shareService().handleLiveSchema(previousActivity, uri));
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFriendVideoShareService.class, false);
        if (serviceFromMap != null) {
            iFriendVideoShareServiceLIZ = (IFriendVideoShareService) serviceFromMap;
        } else {
            iFriendVideoShareServiceLIZ = FriendVideoShareDefaultServiceImpl.LIZ();
        }
        if (iFriendVideoShareServiceLIZ != null && iFriendVideoShareServiceLIZ.isFriendVideoShareFeedSchema(schema.getSchema())) {
            SmartRouter.buildRoute(getContext(), schema.getSchema()).open();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public void setCoverUrl(String str, String str2) {
        this.mCoverUrl = str;
        this.mDes = str2;
    }

    public WebviewBaseShareCommandDialog(Context context, String str) {
        super(context, R.style.__res_0x7f120946);
        this.WEBCAST_LYNX_VIEW = "webcast_lynxview";
        this.POP_UP = "popup";
        this.type = str;
        this.mContext = context;
    }

    public static void checkAndSetShareInfo(WebviewBaseShareCommandDialog webviewBaseShareCommandDialog, Map<String, String> map) {
        if (webviewBaseShareCommandDialog != null && map != null && map.size() > 0) {
            webviewBaseShareCommandDialog.setCoverUrl(map.get("image"), map.get(MiPushMessage.KEY_DESC));
        }
    }
}
