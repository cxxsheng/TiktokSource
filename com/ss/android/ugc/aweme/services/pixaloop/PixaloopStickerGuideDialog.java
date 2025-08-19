package com.ss.android.ugc.aweme.services.pixaloop;

import X.C0RF0;
import X.C0XNL;
import X.C1234810i84;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C13ZT;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2268221DjV;
import X.C674970QSu;
import X.C696850REy;
import X.C701270RVy;
import X.C818860VxZ;
import X.C834480Whf;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.widget.statusview.AVLoadingLayout;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class PixaloopStickerGuideDialog extends Dialog {
    public static final Companion Companion = new Companion();
    public final Effect faceStickerBean;
    public TextView hintTextView;
    public SimpleDraweeView imageView;
    public AVLoadingLayout loadingLayout;
    public Video mVideo;
    public Handler mainHandler;
    public PixaloopVideoPlayAdapter pixaloopVideoPlayAdapter;
    public final C1234810i84 stickerGuideData;
    public KeepSurfaceTextureView videoView;
    public C13ZT videoViewComponent;

    public void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initVideoListener() {
        this.pixaloopVideoPlayAdapter = new PixaloopVideoPlayAdapter() { // from class: com.ss.android.ugc.aweme.services.pixaloop.PixaloopStickerGuideDialog.initVideoListener.1
            @Override // com.ss.android.ugc.aweme.services.pixaloop.PixaloopVideoPlayAdapter, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayFailed(MediaError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                PixaloopStickerGuideDialog.this.showOrHideLoadingView(false);
                SimpleDraweeView simpleDraweeView = PixaloopStickerGuideDialog.this.imageView;
                if (simpleDraweeView != null) {
                    Intrinsics.checkNotNull(simpleDraweeView);
                    simpleDraweeView.setVisibility(0);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.pixaloop.PixaloopVideoPlayAdapter, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onRenderFirstFrame(PlayerFirstFrameEvent sourceId) {
                Intrinsics.checkNotNullParameter(sourceId, "sourceId");
                PixaloopStickerGuideDialog.this.showOrHideLoadingView(false);
                SimpleDraweeView simpleDraweeView = PixaloopStickerGuideDialog.this.imageView;
                if (simpleDraweeView != null) {
                    Intrinsics.checkNotNull(simpleDraweeView);
                    simpleDraweeView.setVisibility(8);
                }
            }
        };
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        playerRelease();
        super.dismiss();
    }

    private final boolean isValidData() {
        C1234810i84 c1234810i84 = this.stickerGuideData;
        if (c1234810i84 != null && !TextUtils.isEmpty(c1234810i84.LIZIZ())) {
            return true;
        }
        return false;
    }

    private final void initVideo() throws NumberFormatException {
        KeepSurfaceTextureView keepSurfaceTextureView = this.videoView;
        Intrinsics.checkNotNull(keepSurfaceTextureView);
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(keepSurfaceTextureView);
        C13ZT c13zt = new C13ZT();
        this.videoViewComponent = c13zt;
        Intrinsics.checkNotNull(c13zt);
        KeepSurfaceTextureView keepSurfaceTextureView2 = this.videoView;
        Intrinsics.checkNotNull(keepSurfaceTextureView2);
        c13zt.LJII(keepSurfaceTextureView2);
        C13ZT c13zt2 = this.videoViewComponent;
        Intrinsics.checkNotNull(c13zt2);
        c13zt2.c.add(this.pixaloopVideoPlayAdapter);
        ISimplifyPlayer iSimplifyPlayer = c13zt2.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.setOnUIPlayListener(c13zt2.j);
        }
        videoSurfaceHolderImplLJJIIJ.LJ(new InterfaceC20176913qO() { // from class: com.ss.android.ugc.aweme.services.pixaloop.PixaloopStickerGuideDialog.initVideo.1
            @Override // X.InterfaceC20176913qO
            public void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceDestroyed() {
                SimpleDraweeView simpleDraweeView = PixaloopStickerGuideDialog.this.imageView;
                if (simpleDraweeView != null) {
                    Intrinsics.checkNotNull(simpleDraweeView);
                    simpleDraweeView.setVisibility(0);
                }
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                onSurfaceTextureUpdated(surfaceTexture);
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        });
        playVideo();
    }

    private final void playerRelease() {
        ISimplifyPlayer iSimplifyPlayer;
        C13ZT c13zt = this.videoViewComponent;
        if (c13zt != null) {
            if (this.pixaloopVideoPlayAdapter != null) {
                Intrinsics.checkNotNull(c13zt);
                c13zt.c.remove(this.pixaloopVideoPlayAdapter);
                if (c13zt.c.isEmpty() && (iSimplifyPlayer = c13zt.a) != null) {
                    iSimplifyPlayer.setOnUIPlayListener(null);
                }
            }
            C13ZT c13zt2 = this.videoViewComponent;
            Intrinsics.checkNotNull(c13zt2);
            c13zt2.release();
        }
    }

    private final void playVideo() throws NumberFormatException {
        if (this.videoViewComponent == null || !isValidData()) {
            return;
        }
        if (this.mVideo == null) {
            this.mVideo = new Video();
            VideoUrlModel videoUrlModel = new VideoUrlModel();
            videoUrlModel.setH265(false);
            ArrayList arrayList = new ArrayList();
            C1234810i84 c1234810i84 = this.stickerGuideData;
            Intrinsics.checkNotNull(c1234810i84);
            String strLIZIZ = c1234810i84.LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ);
            arrayList.add(strLIZIZ);
            videoUrlModel.setUrlList(arrayList);
            videoUrlModel.setUrlKey(this.stickerGuideData.LIZIZ);
            videoUrlModel.setUri(this.stickerGuideData.LIZIZ);
            Video video = this.mVideo;
            Intrinsics.checkNotNull(video);
            video.setPlayAddr(videoUrlModel);
            Video video2 = this.mVideo;
            Intrinsics.checkNotNull(video2);
            video2.setSourceId(this.stickerGuideData.LIZIZ);
        }
        showOrHideLoadingView(true);
        C13ZT c13zt = this.videoViewComponent;
        Intrinsics.checkNotNull(c13zt);
        Video video3 = this.mVideo;
        Intrinsics.checkNotNull(video3);
        c13zt.LJI("pixaloop_sticker_guide_dialog", video3);
        Handler handler = this.mainHandler;
        if (handler != null) {
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.services.pixaloop.PixaloopStickerGuideDialog.playVideo.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PixaloopStickerGuideDialog.this.showOrHideLoadingView(false);
                }
            }, 5000L);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (this.faceStickerBean != null) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            C2268221DjV.LIZ().getSpService().getClass();
            C696850REy c696850REyLIZ = C0RF0.LIZ(applicationLIZIZ, "guide");
            String string = c696850REyLIZ.LIZ.getString("pixaloop_show", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(this.faceStickerBean.getEffectId());
            sb.append(',');
            String strRelease = StringBuilderCache.release(sb);
            if (c696850REyLIZ.LIZIZ == null) {
                c696850REyLIZ.LIZIZ = c696850REyLIZ.LIZ.edit();
            }
            c696850REyLIZ.LIZIZ.putString("pixaloop_show", strRelease).apply();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initView() throws NumberFormatException {
        C1234810i84 c1234810i84 = this.stickerGuideData;
        if (c1234810i84 != null && !TextUtils.isEmpty(c1234810i84.LIZ()) && (!TextUtils.isEmpty(c1234810i84.LIZIZ()))) {
            this.videoView = (KeepSurfaceTextureView) findViewById(R.id.video_view);
            this.imageView = (SimpleDraweeView) findViewById(R.id.iv_image);
            this.loadingLayout = (AVLoadingLayout) findViewById(R.id.loading_view);
            this.hintTextView = (TextView) findViewById(R.id.e5__res_0x7f0a257d);
            View viewFindViewById = findViewById(R.id._4f__res_0x7f0ac5a7);
            SimpleDraweeView simpleDraweeView = this.imageView;
            Intrinsics.checkNotNull(simpleDraweeView);
            viewFindViewById.setOutlineProvider(new C834480Whf((int) UIUtils.dip2Px(simpleDraweeView.getContext(), 4.0f)));
            viewFindViewById.setClipToOutline(true);
            findViewById(R.id.qem).setBackground(C674970QSu.LIZIZ(-1, -1, 0, (int) UIUtils.dip2Px(getContext(), 4.0f)));
            Drawable drawableLIZIZ = C674970QSu.LIZIZ(303437859, 303437859, 0, 0);
            GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(getContext().getResources()).build();
            genericDraweeHierarchyBuild.setPlaceholderImage(drawableLIZIZ);
            genericDraweeHierarchyBuild.setFailureImage(drawableLIZIZ);
            SimpleDraweeView simpleDraweeView2 = this.imageView;
            Intrinsics.checkNotNull(simpleDraweeView2);
            simpleDraweeView2.setHierarchy(genericDraweeHierarchyBuild);
            C1234810i84 c1234810i842 = this.stickerGuideData;
            if (c1234810i842 != null) {
                if (!TextUtils.isEmpty(c1234810i842.LIZ())) {
                    AVFrescoHelper.bindImage(this.imageView, this.stickerGuideData.LIZ());
                }
                if (TextUtils.isEmpty(this.stickerGuideData.LIZJ)) {
                    TextView textView = this.hintTextView;
                    Intrinsics.checkNotNull(textView);
                    textView.setVisibility(8);
                } else {
                    TextView textView2 = this.hintTextView;
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(0);
                    TextView textView3 = this.hintTextView;
                    Intrinsics.checkNotNull(textView3);
                    textView3.setText(this.stickerGuideData.LIZJ);
                }
            }
            initVideoListener();
            initVideo();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setMainHandler(Handler mainHandler) {
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        this.mainHandler = mainHandler;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PixaloopStickerGuideDialog pixaloopStickerGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(pixaloopStickerGuideDialog, false);
        }
        pixaloopStickerGuideDialog.com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PixaloopStickerGuideDialog pixaloopStickerGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(pixaloopStickerGuideDialog, true);
        }
        pixaloopStickerGuideDialog.com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PixaloopStickerGuideDialog pixaloopStickerGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(pixaloopStickerGuideDialog, false);
        }
        pixaloopStickerGuideDialog.com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public final void showOrHideLoadingView(boolean z) {
        int i;
        AVLoadingLayout aVLoadingLayout = this.loadingLayout;
        if (aVLoadingLayout != null) {
            Intrinsics.checkNotNull(aVLoadingLayout);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            aVLoadingLayout.setVisibility(i);
        }
    }

    public static final class Companion {
        public final boolean isShow(Effect effect) {
            if (effect == null || !C701270RVy.LIZJ) {
                return false;
            }
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            C2268221DjV.LIZ().getSpService().getClass();
            String string = C0RF0.LIZ(applicationLIZIZ, "guide").LIZ.getString("pixaloop_show", "");
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) effect.getEffectId(), false, 2, (Object) null)) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws NumberFormatException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d210c);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setAttributes(attributes);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(null, null, null));
        shapeDrawable.getPaint().setColor(0);
        Window window3 = getWindow();
        Intrinsics.checkNotNull(window3);
        window3.setBackgroundDrawable(shapeDrawable);
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.root_view), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.services.pixaloop.PixaloopStickerGuideDialog.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1__onClick$___twin___(View view) {
                PixaloopStickerGuideDialog.this.dismiss();
            }

            public static void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2433441 viewOnClickListenerC2433441, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2433441, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2433441.getClass().getName());
                    com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2433441, view);
                }
            }

            public static void com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2433441 viewOnClickListenerC2433441, View view) {
                String simpleName;
                viewOnClickListenerC2433441.com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2433441.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.pixaloop.PixaloopStickerGuideDialog$onCreate$1", "com_ss_android_ugc_aweme_services_pixaloop_PixaloopStickerGuideDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixaloopStickerGuideDialog(Context context, Effect effect, C1234810i84 c1234810i84) {
        super(context, R.style.__res_0x7f1204c5);
        Intrinsics.checkNotNullParameter(context, "context");
        this.faceStickerBean = effect;
        this.stickerGuideData = c1234810i84;
    }
}
