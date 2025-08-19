package com.bytedance.minigame.merge.appbase.media.chooser.view;

import X.C0XNL;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.image.AlbumMode;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.media.BdpChooseMediaCallback;
import com.bytedance.minigame.merge.appbase.media.BdpMediaService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ChooseMediaMenuDialog extends WindowAdapterDialog {
    public final Activity activity;
    public final BdpAppContext appContext;
    public final BdpChooseMediaCallback chooseMediaCallback;
    public boolean mCancelCallBack;
    public TextView mTakeFromAlbum;
    public TextView mTakePhotoTv;
    public TextView mTakeVideoTv;
    public final int maxDuration;
    public final AlbumMode mode;
    public final String permissionToken;
    public final int pickMediaType;
    public final int selectMaxCount;

    public interface InnerPermissionCallBack {
        void onGranted();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        configDialogStyle();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        BdpChooseMediaCallback bdpChooseMediaCallback;
        super.dismiss();
        if (this.mCancelCallBack && (bdpChooseMediaCallback = this.chooseMediaCallback) != null) {
            bdpChooseMediaCallback.onCancel();
        }
    }

    public void setOnClickTakePhotoListener() {
        TextView textView = this.mTakePhotoTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2__onClick$___twin___(View view) {
                    ChooseMediaMenuDialog chooseMediaMenuDialog = ChooseMediaMenuDialog.this;
                    ChooseMediaMenuDialog.takePhoto(chooseMediaMenuDialog.activity, chooseMediaMenuDialog.appContext, chooseMediaMenuDialog.permissionToken, chooseMediaMenuDialog.chooseMediaCallback);
                    ChooseMediaMenuDialog.this.dismiss(false);
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                        com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    anonymousClass2.com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.ChooseMediaMenuDialog$2", "com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public void setOnClickTakeVideoListener() {
        TextView textView = this.mTakeVideoTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3__onClick$___twin___(View view) {
                    ChooseMediaMenuDialog chooseMediaMenuDialog = ChooseMediaMenuDialog.this;
                    ChooseMediaMenuDialog.takeVideo(chooseMediaMenuDialog.activity, chooseMediaMenuDialog.appContext, chooseMediaMenuDialog.permissionToken, chooseMediaMenuDialog.maxDuration, chooseMediaMenuDialog.chooseMediaCallback);
                    ChooseMediaMenuDialog.this.dismiss(false);
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                        com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    anonymousClass3.com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.ChooseMediaMenuDialog$3", "com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    private void configDialogStyle() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(this.activity);
            window.setAttributes(attributes);
        }
    }

    public void setOnClickTakeFromAlbumListener() {
        final BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder();
        builder.setSelectMaxCount(this.selectMaxCount);
        builder.setPickMediaType(this.pickMediaType);
        builder.setAlbumMode(this.mode);
        TextView textView = this.mTakeFromAlbum;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4__onClick$___twin___(View view) {
                    ChooseMediaMenuDialog chooseMediaMenuDialog = ChooseMediaMenuDialog.this;
                    ChooseMediaMenuDialog.takeFromAlbum(chooseMediaMenuDialog.activity, chooseMediaMenuDialog.appContext, chooseMediaMenuDialog.permissionToken, builder.build(), ChooseMediaMenuDialog.this.chooseMediaCallback);
                    ChooseMediaMenuDialog.this.dismiss(false);
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                        com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                    String simpleName;
                    anonymousClass4.com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.ChooseMediaMenuDialog$4", "com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public void dismiss(boolean z) {
        this.mCancelCallBack = z;
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(WindowAdapterDialog windowAdapterDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(windowAdapterDialog);
        }
        super.onStart();
    }

    private void initDialog(Context context) {
        setContentView(LayoutInflater.from(context).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0589, (ViewGroup) null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(com.ss.android.ugc.aweme.R.id.buf), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1__onClick$___twin___(View view) {
                ChooseMediaMenuDialog.this.dismiss(true);
            }

            public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.ChooseMediaMenuDialog$1", "com_bytedance_minigame_merge_appbase_media_chooser_view_ChooseMediaMenuDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.mTakePhotoTv = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.brk);
        this.mTakeVideoTv = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.brl);
        TextView textView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.brj);
        this.mTakeFromAlbum = textView;
        switch (this.pickMediaType) {
            case 100:
                this.mTakeVideoTv.setVisibility(8);
                setOnClickTakePhotoListener();
                setOnClickTakeFromAlbumListener();
                break;
            case 101:
                setOnClickTakePhotoListener();
                setOnClickTakeVideoListener();
                setOnClickTakeFromAlbumListener();
                break;
            case 102:
                this.mTakePhotoTv.setVisibility(8);
                setOnClickTakeVideoListener();
                setOnClickTakeFromAlbumListener();
                break;
            case 103:
                textView.setVisibility(8);
                setOnClickTakePhotoListener();
                setOnClickTakeVideoListener();
                break;
        }
    }

    public static void takePhoto(final Activity activity, BdpAppContext bdpAppContext, String str, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        requestPermission(bdpAppContext, MiniGamePermissions.CAMERA, str, bdpChooseMediaCallback, new InnerPermissionCallBack() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.5
            @Override // com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.InnerPermissionCallBack
            public void onGranted() {
                ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openImageCapture(activity, bdpChooseMediaCallback);
            }
        });
    }

    public static void takeFromAlbum(final Activity activity, BdpAppContext bdpAppContext, String str, final BdpAlbumConfig bdpAlbumConfig, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        requestPermission(bdpAppContext, MiniGamePermissions.ALBUM, str, bdpChooseMediaCallback, new InnerPermissionCallBack() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.7
            @Override // com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.InnerPermissionCallBack
            public void onGranted() {
                ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).startMediaPickActivity(activity, bdpAlbumConfig, bdpChooseMediaCallback);
            }
        });
    }

    public static void takeVideo(final Activity activity, BdpAppContext bdpAppContext, String str, final int i, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        requestPermission(bdpAppContext, MiniGamePermissions.CAMERA, str, bdpChooseMediaCallback, new InnerPermissionCallBack() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.6
            @Override // com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.InnerPermissionCallBack
            public void onGranted() {
                ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openVideoCapture(activity, i, bdpChooseMediaCallback);
            }
        });
    }

    public static void requestPermission(BdpAppContext bdpAppContext, BdpPermission bdpPermission, String str, final BdpChooseMediaCallback bdpChooseMediaCallback, final InnerPermissionCallBack innerPermissionCallBack) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(bdpPermission);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setAutoSystemAuth(true);
        new AppPermissionSerialRequester(bdpAppContext, new AppPermissionRequest(linkedList, builder.build()), true, str).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog.8
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                innerPermissionCallBack.onGranted();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                bdpChooseMediaCallback.onFail(16, "");
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                bdpChooseMediaCallback.onFail(-1, extendDataFetchResult.getErrMsg());
            }
        });
    }

    public ChooseMediaMenuDialog(Activity activity, BdpAppContext bdpAppContext, int i, int i2, int i3, String str, AlbumMode albumMode, BdpChooseMediaCallback bdpChooseMediaCallback) {
        super(activity, com.ss.android.ugc.aweme.R.style.__res_0x7f1202e0);
        this.mCancelCallBack = true;
        this.activity = activity;
        this.pickMediaType = i;
        this.selectMaxCount = i2;
        this.permissionToken = str;
        this.appContext = bdpAppContext;
        this.maxDuration = i3;
        this.chooseMediaCallback = bdpChooseMediaCallback;
        if (albumMode != null) {
            this.mode = albumMode;
        } else {
            this.mode = AlbumMode.CHOICE_COMPRESS;
        }
        initDialog(activity);
    }
}
