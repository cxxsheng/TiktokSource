package com.bytedance.minigame.merge.cpapi.impl.handler.share;

import X.C0IZ9;
import X.C0XNL;
import X.C1805840wz5;
import X.C473260IaP;
import X.C482310Ip0;
import X.C496360JRv;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.ShareMessageModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class SendMessageDialog extends DialogFragment implements View.OnClickListener {
    public static final int MESSAGE_COUNT_ZORE = 0;
    public static WeakReference<SendMessageDialog> dialogRef;
    public RoundedImageView avatar;
    public final BdpAppContext bdpAppContext;
    public final Function2<Integer, String, Unit> callback;
    public TextView cancel;
    public ImageView close;
    public TextView desc;
    public EditText edit;
    public final String from;
    public TextView name;
    public View root;
    public TextView send;
    public final JSONObject shareInfoObj;
    public final SendMessageDialog$textWatcher$1 textWatcher;
    public final JSONObject userObj;
    public static final Companion Companion = new Companion();
    public static final int MESSAGE_COUNT_ONE = 1;
    public static final int MESSAGE_COUNT_TWO = 2;
    public static final String IS_FRIEND = "is_friend";
    public static final String MESSAGE = "message";
    public static final String DEFAULT_TEXT_MESSAGE = "default_message";

    @JvmStatic
    public static final void realSendMessage(BdpAppContext bdpAppContext, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, String str2, MessageSendCallback messageSendCallback) throws JSONException {
        Companion.realSendMessage(bdpAppContext, jSONObject, jSONObject2, jSONObject3, str, str2, messageSendCallback);
    }

    @JvmStatic
    public static final void sendMessage(BdpAppContext bdpAppContext, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, MessageSendCallback messageSendCallback) {
        Companion.sendMessage(bdpAppContext, jSONObject, jSONObject2, jSONObject3, str, messageSendCallback);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void gotoProfile() {
        BdpLogger.d("SendMessageDialog", "send message dialog click avatar");
    }

    private final void cancelSendMessage() {
        BdpAppContext bdpAppContext = this.bdpAppContext;
        String str = this.from;
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_message_check_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("click_type", "cancel");
        c473260IaP.LIZ.kv("function_from", str);
        c473260IaP.LIZ();
        dismissAllowingStateLoss();
        this.callback.invoke(1, null);
    }

    private final void confirmSendMessage() {
        Editable text;
        BdpAppContext bdpAppContext = this.bdpAppContext;
        String str = this.from;
        int i = C482310Ip0.LIZIZ;
        String string = null;
        C473260IaP c473260IaP = new C473260IaP("mp_message_check_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("click_type", "send");
        c473260IaP.LIZ.kv("function_from", str);
        c473260IaP.LIZ();
        EditText editText = this.edit;
        if (editText != null && (text = editText.getText()) != null) {
            string = text.toString();
        }
        dismissAllowingStateLoss();
        this.callback.invoke(2, string);
    }

    public final void show() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = this.bdpAppContext.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            show(fragmentActivity.getSupportFragmentManager(), "send_message_dialog");
            BdpAppContext bdpAppContext = this.bdpAppContext;
            String str = this.from;
            int i = C482310Ip0.LIZIZ;
            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_message_check_show", bdpAppContext, null, null);
            c473260IaPLIZ.LIZ.kv("function_from", str);
            c473260IaPLIZ.LIZ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.callback.invoke(1, null);
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        EditText editText = this.edit;
        if (editText != null) {
            editText.removeTextChangedListener(this.textWatcher);
        }
        super.onDismiss(dialog);
    }

    public static final class Companion {
        private final boolean checkShareInfo(JSONObject jSONObject) {
            String strOptString;
            String strOptString2 = null;
            if (jSONObject != null) {
                strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE);
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString(MiPushMessage.KEY_DESC);
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        private final boolean checkUserinfo(JSONObject jSONObject) {
            if (!TextUtils.isEmpty(jSONObject.optString("name")) && !TextUtils.isEmpty(jSONObject.optString("avatar_url")) && !TextUtils.isEmpty(jSONObject.optString("sec_uid"))) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final void sendMessage(final BdpAppContext bdpAppContext, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final String from, final MessageSendCallback messageSendCallback) {
            SendMessageDialog sendMessageDialog;
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            Intrinsics.checkNotNullParameter(from, "from");
            if (bdpAppContext.getCurrentActivity() == null) {
                if (messageSendCallback != null) {
                    messageSendCallback.onResult(MessageSendCallback.Companion.getRESULT_SEND_FAIL(), "host error!", 10402);
                    return;
                }
                return;
            }
            if (jSONObject2 == null) {
                if (messageSendCallback != null) {
                    messageSendCallback.onResult(MessageSendCallback.Companion.getRESULT_SEND_INVALID(), "share info error", 20000);
                    return;
                }
                return;
            }
            if (!checkShareInfo(jSONObject2)) {
                if (messageSendCallback != null) {
                    messageSendCallback.onResult(MessageSendCallback.Companion.getRESULT_SEND_INVALID(), "share info entity error", 20000);
                    return;
                }
                return;
            }
            if (jSONObject3 == null) {
                if (messageSendCallback != null) {
                    messageSendCallback.onResult(MessageSendCallback.Companion.getRESULT_SEND_INVALID(), "game user info entity error", 20000);
                }
            } else {
                if (!checkUserinfo(jSONObject3)) {
                    if (messageSendCallback != null) {
                        messageSendCallback.onResult(MessageSendCallback.Companion.getRESULT_SEND_INVALID(), "game user info params error", 20000);
                        return;
                    }
                    return;
                }
                WeakReference<SendMessageDialog> weakReference = SendMessageDialog.dialogRef;
                if (weakReference != null && (sendMessageDialog = weakReference.get()) != null) {
                    sendMessageDialog.dismissAllowingStateLoss();
                }
                SendMessageDialog sendMessageDialog2 = new SendMessageDialog(bdpAppContext, jSONObject3, jSONObject2, from, new Function2<Integer, String, Unit>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog$Companion$sendMessage$dialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) throws JSONException {
                        int iIntValue = num.intValue();
                        String str2 = str;
                        SendMessageDialog.dialogRef = null;
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("sendMessage: ");
                                sb.append(str2);
                                sb.append(" + type: ");
                                sb.append(iIntValue);
                                BdpLogger.i("SendMessageDialog", StringBuilderCache.release(sb));
                                return Unit.INSTANCE;
                            }
                            SendMessageDialog.Companion.realSendMessage(bdpAppContext, jSONObject, jSONObject3, jSONObject2, str2, from, messageSendCallback);
                            return Unit.INSTANCE;
                        }
                        MessageSendCallback messageSendCallback2 = messageSendCallback;
                        if (messageSendCallback2 == null) {
                            return null;
                        }
                        messageSendCallback2.onResult(MessageSendCallback.Companion.getRESULT_SEND_CANCEL(), "user click cancel", 10502);
                        return Unit.INSTANCE;
                    }
                });
                SendMessageDialog.dialogRef = new WeakReference<>(sendMessageDialog2);
                sendMessageDialog2.show();
            }
        }

        @JvmStatic
        public final void realSendMessage(BdpAppContext bdpAppContext, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, String str2, MessageSendCallback messageSendCallback) throws JSONException {
            BdpShareBaseInfo.ShareExtraInfo shareExtraInfo;
            BdpShareBaseInfo.ShareExtraInfo shareExtraInfo2;
            SchemaInfo schemeInfo;
            String str3 = SendMessageDialog.IS_FRIEND;
            boolean zOptBoolean = jSONObject2.optBoolean(str3);
            final SendMessageDialog$Companion$realSendMessage$callbackInner$1 sendMessageDialog$Companion$realSendMessage$callbackInner$1 = new SendMessageDialog$Companion$realSendMessage$callbackInner$1(bdpAppContext, str2, zOptBoolean, messageSendCallback);
            ShareInfoModel shareInfoModel = new ShareInfoModel(bdpAppContext);
            shareInfoModel.shareExtra = new C1805840wz5(bdpAppContext, new JSONObject());
            ShareInfoModel.updateShareInfo(bdpAppContext, shareInfoModel, ShareMessageModel.DataModel.Companion.parseModel(jSONObject3));
            shareInfoModel.innerChannel = "send_message";
            shareInfoModel.shareType = "chat_share_message_direct";
            BdpShareBaseInfo.ShareAppInfo shareAppInfo = shareInfoModel.shareAppInfo;
            IAppInfo appInfo = shareInfoModel.getAppInfo();
            String schema = null;
            if (appInfo != null && (schemeInfo = appInfo.getSchemeInfo()) != null) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
                if (jSONObject != null) {
                    builder.query(jSONObject);
                }
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    schema = schemaInfoBuild.toSchema();
                }
            }
            shareAppInfo.schema = schema;
            BdpShareBaseInfo.ShareExtraInfo shareExtraInfo3 = shareInfoModel.shareExtra;
            if (shareExtraInfo3 != null) {
                shareExtraInfo3.updateData(str3, Boolean.valueOf(zOptBoolean));
            }
            if (!zOptBoolean && (shareExtraInfo2 = shareInfoModel.shareExtra) != null) {
                String str4 = SendMessageDialog.DEFAULT_TEXT_MESSAGE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 12304);
                sb.append(jSONObject3.optString(MiPushMessage.KEY_TITLE));
                sb.append((char) 12305);
                sb.append(jSONObject3.optString(MiPushMessage.KEY_DESC));
                sb.append(' ');
                sb.append(jSONObject3.optString("ug_url"));
                shareExtraInfo2.updateData(str4, StringBuilderCache.release(sb));
            }
            if (!TextUtils.isEmpty(str) && (shareExtraInfo = shareInfoModel.shareExtra) != null) {
                shareExtraInfo.updateData(SendMessageDialog.MESSAGE, str);
            }
            BdpShareBaseInfo.ShareExtraInfo shareExtraInfo4 = shareInfoModel.shareExtra;
            if (shareExtraInfo4 != null) {
                shareExtraInfo4.updateData("sec_uid", jSONObject2.optString("sec_uid"));
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                shareInfoModel.queryString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            BdpShareService bdpShareService = (BdpShareService) BdpManager.getInst().getService(BdpShareService.class);
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            bdpShareService.share(currentActivity, shareInfoModel, new BdpShareCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog$Companion$realSendMessage$1
                @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
                public void onProcess(BdpShareCallback.ProcessResult processResult) {
                    Intrinsics.checkNotNullParameter(processResult, "processResult");
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
                public void onPublishResponseFinish(boolean z, String str5, boolean z2, String str6, boolean z3, String str7) {
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
                public void onCancel(String str5) {
                    SendMessageDialog$Companion$realSendMessage$callbackInner$1 sendMessageDialog$Companion$realSendMessage$callbackInner$12 = sendMessageDialog$Companion$realSendMessage$callbackInner$1;
                    int result_send_cancel = MessageSendCallback.Companion.getRESULT_SEND_CANCEL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cancel ");
                    sb2.append(str5);
                    sendMessageDialog$Companion$realSendMessage$callbackInner$12.onResult(result_send_cancel, StringBuilderCache.release(sb2), 10502);
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
                public void onFail(String str5, JSONArray jSONArray) {
                    sendMessageDialog$Companion$realSendMessage$callbackInner$1.onResult(MessageSendCallback.Companion.getRESULT_SEND_FAIL(), str5, 10402);
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
                public void onSuccess(String str5, JSONArray jSONArray) {
                    sendMessageDialog$Companion$realSendMessage$callbackInner$1.onResult(MessageSendCallback.Companion.getRESILT_SEND_SUCCEED(), str5, 0);
                }
            });
        }
    }

    public void com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog__onClick$___twin___(View view) {
        EditText editText;
        if (!Intrinsics.areEqual(view, this.avatar) && !Intrinsics.areEqual(view, this.name)) {
            if (Intrinsics.areEqual(view, this.cancel)) {
                cancelSendMessage();
                return;
            }
            if (Intrinsics.areEqual(view, this.send)) {
                confirmSendMessage();
                return;
            } else {
                if (!Intrinsics.areEqual(view, this.close) || (editText = this.edit) == null) {
                    return;
                }
                editText.setText("");
                return;
            }
        }
        gotoProfile();
    }

    public static void com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SendMessageDialog sendMessageDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(sendMessageDialog, view);
        } else {
            OperateMonitor.onClick(view, sendMessageDialog.getClass().getName());
            com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(sendMessageDialog, view);
        }
    }

    public static void com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SendMessageDialog sendMessageDialog, View view) {
        String simpleName;
        sendMessageDialog.com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(sendMessageDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.sha.SendMessageDialog", "com_bytedance_minigame_merge_cpapi_impl_handler_share_SendMessageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.root = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvr);
        this.avatar = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvs);
        this.name = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvt);
        this.desc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvo);
        this.edit = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvp);
        this.cancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvl);
        this.send = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvm);
        this.close = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvq);
        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Activity currentActivity = this.bdpAppContext.getCurrentActivity();
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.userObj.optString("avatar_url"));
        bdpLoadImageOptions.asCycleImage(true);
        bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f084807);
        bdpLoadImageOptions.error(R.drawable.__res_0x7f084807);
        bdpLoadImageOptions.into(this.avatar);
        bdpImageService.loadImage(currentActivity, bdpLoadImageOptions);
        TextView textView = this.name;
        String string2 = null;
        if (textView != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f115833, this.userObj.optString("name"));
            } else {
                string = null;
            }
            textView.setText(string);
        }
        TextView textView2 = this.desc;
        if (textView2 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                string2 = context2.getString(R.string.__res_0x7f115832, this.shareInfoObj.optString(MiPushMessage.KEY_DESC));
            }
            textView2.setText(string2);
        }
        BdpImageService bdpImageService2 = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Context context3 = getContext();
        BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(this.userObj.optString("avatar_url"));
        bdpLoadImageOptions2.asCycleImage(true);
        bdpLoadImageOptions2.placeholder(R.drawable.__res_0x7f084807);
        bdpLoadImageOptions2.error(R.drawable.__res_0x7f084807);
        bdpLoadImageOptions2.into(this.avatar);
        bdpImageService2.loadImage(context3, bdpLoadImageOptions2);
        EditText editText = this.edit;
        if (editText != null) {
            editText.addTextChangedListener(this.textWatcher);
        }
        getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(4.0f);
        EditText editText2 = this.edit;
        if (editText2 != null) {
            editText2.setPadding(iLIZIZ, 0, iLIZIZ, 0);
        }
        final ImageView imageView = this.close;
        getContext();
        final int iLIZIZ2 = (int) C496360JRv.LIZIZ(4.0f);
        TimonTransmit.android_view_View_post((View) imageView.getParent(), new Runnable() { // from class: X.0Lwp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                imageView.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(imageView, rect);
                rect.top -= iLIZIZ2;
                rect.bottom += iLIZIZ2;
                rect.left -= iLIZIZ2;
                rect.right += iLIZIZ2;
                TouchDelegate touchDelegate = new TouchDelegate(rect, imageView);
                if (View.class.isInstance(imageView.getParent())) {
                    ((View) imageView.getParent()).setTouchDelegate(touchDelegate);
                }
            }
        });
        ImageView imageView2 = this.close;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
        RoundedImageView roundedImageView = this.avatar;
        if (roundedImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedImageView, this);
        }
        TextView textView3 = this.name;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        }
        TextView textView4 = this.cancel;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, this);
        }
        TextView textView5 = this.send;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d24a2, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog$textWatcher$1] */
    public SendMessageDialog(BdpAppContext bdpAppContext, JSONObject userObj, JSONObject shareInfoObj, String from, Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(userObj, "userObj");
        Intrinsics.checkNotNullParameter(shareInfoObj, "shareInfoObj");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.bdpAppContext = bdpAppContext;
        this.userObj = userObj;
        this.shareInfoObj = shareInfoObj;
        this.from = from;
        this.callback = callback;
        this.textWatcher = new TextWatcher() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int i4;
                ImageView imageView = this.this$0.close;
                if (TextUtils.isEmpty(charSequence)) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                C496360JRv.LJIJJ(imageView, i4);
            }
        };
    }
}
