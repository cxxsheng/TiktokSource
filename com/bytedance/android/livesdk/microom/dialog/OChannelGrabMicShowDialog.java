package com.bytedance.android.livesdk.microom.dialog;

import X.C0XNL;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1653706Su;
import X.C1863607Bn;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.AuthenticationInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.model.OChannelGrabMicShowMessage;
import com.bytedance.android.livesdk.microom.api.GrabOnOffStatus;
import com.bytedance.android.livesdk.microom.api.MicOfficialChannelApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.GregorianCalendar;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OChannelGrabMicShowDialog extends AppCompatDialog {
    public static final C1653706Su Companion = new Object() { // from class: X.06Su
    };
    public static final String TAG = "OChannelGrabMicShowDialog";
    public OChannelGrabMicShowMessage nowOChannelGrabMicShowMessage;
    public final CompositeDisposable subscriptions;
    public GrabOnOffStatus switchStatus;

    public final CompositeDisposable getSubscriptions() {
        return this.subscriptions;
    }

    private final void init() {
        ImageView imageView = (ImageView) findViewById(R.id.qyo);
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        initClickListener();
    }

    private final void initClickListener() {
        View viewFindViewById = findViewById(R.id.qyh);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS41S0100000_3(this, 203));
        }
        View viewFindViewById2 = findViewById(R.id.qyg);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.microom.dialog.OChannelGrabMicShowDialog.initClickListener.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    long j;
                    String simpleName;
                    anonymousClass2.getClass();
                    MicOfficialChannelApi micOfficialChannelApi = (MicOfficialChannelApi) LiveClient.get().getService(MicOfficialChannelApi.class);
                    OChannelGrabMicShowMessage oChannelGrabMicShowMessage = OChannelGrabMicShowDialog.this.nowOChannelGrabMicShowMessage;
                    if (oChannelGrabMicShowMessage != null) {
                        j = oChannelGrabMicShowMessage.b;
                    } else {
                        j = 0;
                    }
                    OChannelGrabMicShowDialog.this.getSubscriptions().add(micOfficialChannelApi.getGrabMicShowRequest(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(OChannelGrabMicShowDialog.this, 818), 527), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(502), 527)));
                    OChannelGrabMicShowDialog.this.modifyGrabMicSwitchStatus();
                    C1863607Bn.LIZIZ(OChannelGrabMicShowDialog.this.nowOChannelGrabMicShowMessage, "yes");
                    OChannelGrabMicShowDialog.this.dismiss();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.mic1.di.OChannelGrabMicShowDialog$initClickListener$2", "com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.qyr);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS41S0100000_3(this, 204));
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Map<String, String> mapLIZ;
        INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        refreshDialog();
        OChannelGrabMicShowMessage oChannelGrabMicShowMessage = this.nowOChannelGrabMicShowMessage;
        if (oChannelGrabMicShowMessage != null) {
            mapLIZ = C1863607Bn.LIZ(oChannelGrabMicShowMessage);
        } else {
            mapLIZ = null;
        }
        C2359291HGy.LIZLLL().sendLog("carousel_grasp_microphone_show", mapLIZ, Room.class);
    }

    public final void modifyGrabMicSwitchStatus() {
        String idStr;
        User user;
        Map<String, String> mapLIZ;
        if (this.switchStatus == GrabOnOffStatus.CLOSE_ON_OFF) {
            OChannelGrabMicShowMessage oChannelGrabMicShowMessage = this.nowOChannelGrabMicShowMessage;
            if (oChannelGrabMicShowMessage != null) {
                mapLIZ = C1863607Bn.LIZ(oChannelGrabMicShowMessage);
            } else {
                mapLIZ = null;
            }
            C2359291HGy.LIZLLL().sendLog("carousel_grasp_microphone_not_prompt_select", mapLIZ, Room.class);
        }
        MicOfficialChannelApi micOfficialChannelApi = (MicOfficialChannelApi) LiveClient.get().getService(MicOfficialChannelApi.class);
        long status = this.switchStatus.getStatus();
        OChannelGrabMicShowMessage oChannelGrabMicShowMessage2 = this.nowOChannelGrabMicShowMessage;
        if (oChannelGrabMicShowMessage2 == null || (user = oChannelGrabMicShowMessage2.f) == null || (idStr = user.getIdStr()) == null) {
            idStr = "0";
        }
        this.subscriptions.add(micOfficialChannelApi.modifyGrabMicSwitchRequest(status, idStr).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 819), 527), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(503), 527)));
    }

    private final void refreshDialog() {
        ImageModel imageModel;
        AuthenticationInfo authenticationInfo;
        AuthenticationInfo authenticationInfo2;
        ImageModel avatarThumb;
        String nickName;
        this.switchStatus = GrabOnOffStatus.OPEN_ON_OFF;
        View viewFindViewById = findViewById(R.id.qyr);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863f9));
        }
        OChannelGrabMicShowMessage oChannelGrabMicShowMessage = this.nowOChannelGrabMicShowMessage;
        if (oChannelGrabMicShowMessage != null) {
            TextView textView = (TextView) findViewById(R.id.qyq);
            if (textView != null) {
                User user = oChannelGrabMicShowMessage.f;
                if (user == null || (nickName = user.getNickName()) == null) {
                    nickName = "未命名";
                }
                textView.setText(nickName);
            }
            ImageView imageView = (ImageView) findViewById(R.id.qye);
            ImageModel imageModel2 = null;
            if (imageView != null) {
                User user2 = oChannelGrabMicShowMessage.f;
                if (user2 != null) {
                    avatarThumb = user2.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                LiveImageUtils.LJJ(imageView, avatarThumb, -1, -1, R.drawable.__res_0x7f086c48);
            }
            TextView textView2 = (TextView) findViewById(R.id.qyp);
            if (textView2 != null) {
                textView2.setText(oChannelGrabMicShowMessage.c);
            }
            User user3 = oChannelGrabMicShowMessage.f;
            if (user3 != null && (authenticationInfo2 = user3.mAuthenticationInfo) != null) {
                imageModel = authenticationInfo2.authenticationBadge;
            } else {
                imageModel = null;
            }
            if (imageModel != null) {
                ImageView imageView2 = (ImageView) findViewById(R.id.qyo);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    User user4 = oChannelGrabMicShowMessage.f;
                    if (user4 != null && (authenticationInfo = user4.mAuthenticationInfo) != null) {
                        imageModel2 = authenticationInfo.authenticationBadge;
                    }
                    ImageUtil.LJ(imageView2, imageModel2, 0);
                    return;
                }
                return;
            }
            ImageView imageView3 = (ImageView) findViewById(R.id.qyo);
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(4);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setOChannelGrabMicShowMessage(OChannelGrabMicShowMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.nowOChannelGrabMicShowMessage = msg;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    private final String timeAddZero(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    private final String transTimeStampToString(long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j * 1000);
        int i = gregorianCalendar.get(11);
        int i2 = gregorianCalendar.get(12);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timeAddZero(i));
        sb.append(':');
        sb.append(timeAddZero(i2));
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3fca);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        Window window2 = getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.width = -1;
        }
        init();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_microom_dialog_OChannelGrabMicShowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String grabMicResultText(long r5) {
        /*
            r4 = this;
            com.bytedance.android.livesdk.message.model.OChannelGrabMicShowMessage r3 = r4.nowOChannelGrabMicShowMessage
            if (r3 == 0) goto L33
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r3.g
            if (r0 != 0) goto Le
            java.lang.String r0 = "未命名"
        Le:
            r2.append(r0)
            java.lang.String r0 = "表演"
            r2.append(r0)
            long r0 = r3.d
            java.lang.String r0 = r4.transTimeStampToString(r0)
            r2.append(r0)
            r0 = 45
            r2.append(r0)
            long r0 = r3.e
            java.lang.String r0 = r4.transTimeStampToString(r0)
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r3 != 0) goto L35
        L33:
            java.lang.String r3 = ""
        L35:
            r1 = 1
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L51
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "恭喜!"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "抢麦成功"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "遗憾，"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "抢麦失败"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.microom.dialog.OChannelGrabMicShowDialog.grabMicResultText(long):java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OChannelGrabMicShowDialog(Context context, CompositeDisposable subscriptions) {
        super(context, R.style.__res_0x7f120c2b);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
        this.subscriptions = subscriptions;
        this.switchStatus = GrabOnOffStatus.OPEN_ON_OFF;
    }
}
