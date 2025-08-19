package com.ss.android.ugc.aweme.tc21.video;

import X.C0XNL;
import X.C19588611dh;
import X.C20670815nr;
import X.C20712915ue;
import X.C483580Ir3;
import X.C868800Xvv;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import X.InterfaceC20693515rW;
import Y.AConsumerS129S0100000_42;
import Y.AContinuationS687S0100000_42;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.tc21.BaseShareDialog;
import com.ss.android.ugc.aweme.tc21.api.TCSchemaCommand;
import com.ss.android.ugc.aweme.tc21.api.TCShareCommandApi;
import com.ss.android.ugc.aweme.tc21.video.ShareVideoDialog;
import com.ss.android.ugc.aweme.tc21.video.VideoUrlModel;
import com.ss.android.ugc.aweme.tc21.view.ShareVideoProgressLayout;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.HashMap;
import java.util.Random;
import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareVideoDialog extends BaseShareDialog implements View.OnClickListener, InterfaceC20176913qO {
    public String mActivityInfo;
    public CompositeDisposable mCompositeDisposable;
    public String mCurrentStatus;
    public String mDownloadVideoUrl;
    public boolean mFromFocusChanged;
    public final Lazy mHandler$delegate;
    public HashMap<String, String> mJsonMob;
    public final Lazy mPlayer$delegate;
    public PrepareData mPrepareData;
    public final Lazy mRunnable$delegate;
    public String mSaveVideoUrl;
    public String mShareFailMsg;
    public String mSharePlatform;
    public String mShareScene;
    public int mShareType;
    public VideoSurfaceHolderImpl mSurfaceHolder;
    public final Lazy mTimer$delegate;
    public VideoUrlModel mUrlModel;
    public final Lazy mVideoDownloaderWrapper$delegate;
    public ImageView playView;
    public InterfaceC20693515rW shareListener;
    public ShareVideoProgressLayout shareVideoButton;
    public DmtTextView subTitleView;
    public KeepSurfaceTextureView textureView;
    public DmtTextView titleView;
    public FrameLayout videoContentView;
    public ConstraintLayout videoRootView;

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public int getContentView() {
        return R.layout.__res_0x7f0d33b3;
    }

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public boolean isCanceledOnTouchOutside() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final void stopAutoProgress() {
        getMTimer().cancel();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    private final ISimPlayer getMPlayer() {
        return (ISimPlayer) this.mPlayer$delegate.getValue();
    }

    private final Runnable getMRunnable() {
        return (Runnable) this.mRunnable$delegate.getValue();
    }

    private final Timer getMTimer() {
        return (Timer) this.mTimer$delegate.getValue();
    }

    public final C19588611dh getMVideoDownloaderWrapper() {
        return (C19588611dh) this.mVideoDownloaderWrapper$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public void onClose() {
        C20712915ue.LIZ(this.mCurrentStatus, "close", this.mJsonMob);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceDestroyed() {
        CrashlyticsWrapper.log(4, "ShareActivity", "onSurfaceDestroyed");
    }

    private final void startAutoProgress() {
        getMTimer().schedule(new TransmitTimerTask() { // from class: X.15uf
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    final ShareVideoDialog shareVideoDialog = this.b;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.15ug
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ShareVideoProgressLayout shareVideoProgressLayout = shareVideoDialog.shareVideoButton;
                            ShareVideoProgressLayout shareVideoProgressLayout2 = null;
                            if (shareVideoProgressLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                                shareVideoProgressLayout = null;
                            }
                            int progress = shareVideoProgressLayout.getProgress();
                            if (progress <= 95) {
                                int iNextInt = new Random().nextInt(2) + 1;
                                ShareVideoProgressLayout shareVideoProgressLayout3 = shareVideoDialog.shareVideoButton;
                                if (shareVideoProgressLayout3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                                } else {
                                    shareVideoProgressLayout2 = shareVideoProgressLayout3;
                                }
                                shareVideoProgressLayout2.LIZJ(progress + iNextInt);
                            }
                        }
                    });
                } finally {
                    StackCarrier.restore(this);
                }
            }
        }, 0L, 50L);
    }

    public final void onLostWindowFocus() {
        if (getMPlayer() != null) {
            getMPlayer().pause();
        }
        CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, onActivityPause，pause");
    }

    private final void initPlayer() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.textureView;
        KeepSurfaceTextureView keepSurfaceTextureView2 = null;
        if (keepSurfaceTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
            keepSurfaceTextureView = null;
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(keepSurfaceTextureView);
        this.mSurfaceHolder = videoSurfaceHolderImplLJJIIJ;
        if (videoSurfaceHolderImplLJJIIJ != null) {
            videoSurfaceHolderImplLJJIIJ.LIZJ();
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.mSurfaceHolder;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LJ(this);
        }
        getMPlayer().setOnUIPlayListener(new C868800Xvv() { // from class: X.0Y98
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, onPausePlay");
                ImageView imageView = this.a.playView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playView");
                    imageView = null;
                }
                imageView.setVisibility(0);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, onResumePlay");
                ImageView imageView = this.a.playView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playView");
                    imageView = null;
                }
                imageView.setVisibility(8);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, onRenderFirstFrame");
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                ImageView imageView = this.a.playView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playView");
                    imageView = null;
                }
                imageView.setVisibility(8);
            }
        });
        KeepSurfaceTextureView keepSurfaceTextureView3 = this.textureView;
        if (keepSurfaceTextureView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
        } else {
            keepSurfaceTextureView2 = keepSurfaceTextureView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(keepSurfaceTextureView2, this);
    }

    private final void release() {
        getMVideoDownloaderWrapper().LIZLLL(AppContextManager.INSTANCE.getApplicationContext());
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.mSurfaceHolder;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LJII(this);
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.mSurfaceHolder;
            if (videoSurfaceHolderImpl2 != null) {
                videoSurfaceHolderImpl2.LIZLLL();
            }
        }
        getMPlayer().release();
        stopAutoProgress();
        this.mCompositeDisposable.clear();
        QmiHandler.removeCallbacksAndMessages2(getMHandler(), null);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        release();
        if (StringUtilsKt.isNonNullOrEmpty(this.mShareFailMsg)) {
            InterfaceC20693515rW interfaceC20693515rW = this.shareListener;
            if (interfaceC20693515rW != null) {
                interfaceC20693515rW.onFail(this.mShareFailMsg);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShareVideoDialog, dismiss, ");
            sb.append(this.mShareFailMsg);
            CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
            return;
        }
        InterfaceC20693515rW interfaceC20693515rW2 = this.shareListener;
        if (interfaceC20693515rW2 != null) {
            interfaceC20693515rW2.onCancel();
        }
        CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, cancel");
    }

    private final void onHasWindowFocus() {
        if (getMPlayer() != null && getMPlayer().getVideoInfoProvider() != null && getMPlayer().getVideoInfoProvider().LJJIJIIJI() != null) {
            if (getMPlayer().getVideoInfoProvider().LJJIJIIJI().LJIJ) {
                PrepareData prepareData = this.mPrepareData;
                PrepareData prepareData2 = null;
                if (prepareData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
                    prepareData = null;
                }
                prepareData.LJIJ = false;
                PrepareData prepareData3 = this.mPrepareData;
                if (prepareData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
                    prepareData3 = null;
                }
                prepareData3.LJJJLL = "share_video";
                ISimPlayer mPlayer = getMPlayer();
                PrepareData prepareData4 = this.mPrepareData;
                if (prepareData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
                } else {
                    prepareData2 = prepareData4;
                }
                mPlayer.prepare(prepareData2);
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, onActivityResume，play");
                return;
            }
            getMPlayer().resume();
            CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, onActivityResume，resume");
        }
    }

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public void initView() throws Throwable {
        super.initView();
        View viewFindViewById = findViewById(R.id.ojt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.videoRootView = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleView = (DmtTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.uwp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subTitleView = (DmtTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.videoContentView = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.x60);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.shareVideoButton = (ShareVideoProgressLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tjm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.playView = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id._0fb_res_0x7f0aac3b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.textureView = (KeepSurfaceTextureView) viewFindViewById7;
        ShareVideoProgressLayout shareVideoProgressLayout = this.shareVideoButton;
        if (shareVideoProgressLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
            shareVideoProgressLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareVideoProgressLayout, this);
    }

    public final void updateViewWhenDownloadFailed() {
        FrameLayout frameLayout = null;
        if (ShareUtilImpl.LJJJLIIL().LJIIJ()) {
            FrameLayout frameLayout2 = this.videoContentView;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoContentView");
                frameLayout2 = null;
            }
            frameLayout2.setVisibility(0);
        }
        ImageView imageView = this.playView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playView");
            imageView = null;
        }
        imageView.setVisibility(8);
        C19588611dh mVideoDownloaderWrapper = getMVideoDownloaderWrapper();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        mVideoDownloaderWrapper.LIZLLL(appContextManager.getApplicationContext());
        ShareVideoProgressLayout shareVideoProgressLayout = this.shareVideoButton;
        if (shareVideoProgressLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
            shareVideoProgressLayout = null;
        }
        BaseShareDialog.viewPressedAlpha$default(this, shareVideoProgressLayout, 0.0f, 0.0f, 6, null);
        ShareVideoProgressLayout shareVideoProgressLayout2 = this.shareVideoButton;
        if (shareVideoProgressLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
            shareVideoProgressLayout2 = null;
        }
        shareVideoProgressLayout2.LIZ();
        this.mShareFailMsg = "download_fail";
        FrameLayout frameLayout3 = this.videoContentView;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContentView");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setBackground(appContextManager.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f085985));
    }

    public final void updateViewWhenDownloadSuccess() {
        ShareVideoProgressLayout shareVideoProgressLayout = this.shareVideoButton;
        FrameLayout frameLayout = null;
        if (shareVideoProgressLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
            shareVideoProgressLayout = null;
        }
        String channelName = this.mSharePlatform;
        if (channelName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSharePlatform");
            channelName = null;
        }
        shareVideoProgressLayout.getClass();
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        shareVideoProgressLayout.e.setProgress(100);
        shareVideoProgressLayout.a.setVisibility(8);
        DmtTextView dmtTextView = shareVideoProgressLayout.b;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(appContextManager.getApplicationContext().getResources().getDrawable(C20670815nr.LIZ(channelName)), (Drawable) null, (Drawable) null, (Drawable) null);
        shareVideoProgressLayout.b.setCompoundDrawablePadding((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 4.0f));
        shareVideoProgressLayout.b.setVisibility(0);
        shareVideoProgressLayout.b.setText(shareVideoProgressLayout.getResources().getString(R.string.__res_0x7f1181da, ShareManager.inst().getShareItem(channelName).getDisplayName()));
        shareVideoProgressLayout.setClickable(true);
        shareVideoProgressLayout.setEnabled(true);
        ShareVideoProgressLayout shareVideoProgressLayout2 = this.shareVideoButton;
        if (shareVideoProgressLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
            shareVideoProgressLayout2 = null;
        }
        BaseShareDialog.viewPressedAlpha$default(this, shareVideoProgressLayout2, 0.0f, 0.0f, 6, null);
        if (ShareUtilImpl.LJJJLIIL().LJIIJ()) {
            FrameLayout frameLayout2 = this.videoContentView;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoContentView");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setVisibility(0);
            initPlayer();
        }
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShareVideoDialog, onWindowFocusChanged hasFocus，");
            sb.append(System.currentTimeMillis());
            CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
            if (QmiHandler.hasCallbacks2(getMHandler(), getMRunnable())) {
                QmiHandler.removeCallbacksAndMessages2(getMHandler(), null);
                this.mFromFocusChanged = false;
                onHasWindowFocus();
                return;
            } else {
                this.mFromFocusChanged = true;
                onHasWindowFocus();
                getMHandler().postDelayed(new Runnable() { // from class: X.15uh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.mFromFocusChanged = false;
                    }
                }, 1500L);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ShareVideoDialog, onWindowFocusChanged noFocus，");
        sb2.append(System.currentTimeMillis());
        CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb2));
        if (this.mFromFocusChanged) {
            getMHandler().postDelayed(getMRunnable(), 500L);
        } else {
            onLostWindowFocus();
        }
    }

    public void com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog__onClick$___twin___(View view) {
        ShareVideoProgressLayout shareVideoProgressLayout = this.shareVideoButton;
        PrepareData prepareData = null;
        String str = null;
        if (shareVideoProgressLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
            shareVideoProgressLayout = null;
        }
        if (Intrinsics.areEqual(view, shareVideoProgressLayout)) {
            ShareManager shareManagerInst = ShareManager.inst();
            String str2 = this.mSharePlatform;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSharePlatform");
            } else {
                str = str2;
            }
            ShareHelper.goShareChannelMainPage(shareManagerInst.getShareItem(str), getContext());
            super.dismiss();
            release();
            C20712915ue.LIZ(this.mCurrentStatus, "share_button", this.mJsonMob);
            InterfaceC20693515rW interfaceC20693515rW = this.shareListener;
            if (interfaceC20693515rW != null) {
                interfaceC20693515rW.onSuccess();
            }
            String str3 = this.mShareFailMsg;
            if (str3 != null && str3.length() != 0) {
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, click paste button");
                return;
            } else {
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, click share button");
                C20712915ue.LIZJ("ShareVideo", "0", "0", "video_dialog");
                return;
            }
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.textureView;
        if (keepSurfaceTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
            keepSurfaceTextureView = null;
        }
        if (!Intrinsics.areEqual(view, keepSurfaceTextureView)) {
            return;
        }
        if (getMPlayer().getVideoInfoProvider().LJJIJIIJI().LJIJ) {
            PrepareData prepareData2 = this.mPrepareData;
            if (prepareData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
                prepareData2 = null;
            }
            prepareData2.LJIJ = false;
            PrepareData prepareData3 = this.mPrepareData;
            if (prepareData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
                prepareData3 = null;
            }
            prepareData3.LJJJLL = "share_video";
            ISimPlayer mPlayer = getMPlayer();
            PrepareData prepareData4 = this.mPrepareData;
            if (prepareData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
            } else {
                prepareData = prepareData4;
            }
            mPlayer.prepare(prepareData);
            CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, click real play");
            return;
        }
        if (getMPlayer().getPlayState().isPlaying()) {
            getMPlayer().pause();
            CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, click pause");
        } else {
            getMPlayer().resume();
            CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, click resume");
        }
    }

    public final void saveVideo(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        try {
            String targetFilePath = downloadInfo.getTargetFilePath();
            Intrinsics.checkNotNullExpressionValue(targetFilePath, "getTargetFilePath(...)");
            String string = StringsKt__StringsKt.trim((CharSequence) targetFilePath).toString();
            String strSubstring = string.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, "/", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            this.mSaveVideoUrl = new File(C483580Ir3.LIZ(appContextManager.getApplicationContext()), strSubstring).getPath();
            FileHelper.LIZIZ(downloadInfo.getTargetFilePath(), this.mSaveVideoUrl);
            Context applicationContext = appContextManager.getApplicationContext();
            String str = this.mSaveVideoUrl;
            if (applicationContext != null && applicationContext.getApplicationContext() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext.getApplicationContext(), "share_command", 0).storeString("sp_share_video_key", str);
            }
            CrashlyticsWrapper.log(4, "ShareActivity", "saveLastDownloadVideo");
            Context applicationContext2 = appContextManager.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(this.mSaveVideoUrl);
            applicationContext2.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(StringBuilderCache.release(sb))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.vi.sha173", "savi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "ShareVideoDialog", "save video fail");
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

    public static void com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ShareVideoDialog shareVideoDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(shareVideoDialog, view);
        } else {
            OperateMonitor.onClick(view, shareVideoDialog.getClass().getName());
            com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(shareVideoDialog, view);
        }
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceAvailable(int i, int i2) {
        Surface surface;
        ISimPlayer mPlayer = getMPlayer();
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.mSurfaceHolder;
        PrepareData prepareData = null;
        if (videoSurfaceHolderImpl != null) {
            surface = videoSurfaceHolderImpl.getSurface();
        } else {
            surface = null;
        }
        mPlayer.setSurface(surface);
        String str = this.mSaveVideoUrl;
        Intrinsics.checkNotNull(str);
        PrepareData prepareData2 = new PrepareData(str);
        this.mPrepareData = prepareData2;
        prepareData2.LJIJ = true;
        PrepareData prepareData3 = this.mPrepareData;
        if (prepareData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
            prepareData3 = null;
        }
        prepareData3.LJJJLL = "share_video";
        ISimPlayer mPlayer2 = getMPlayer();
        PrepareData prepareData4 = this.mPrepareData;
        if (prepareData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrepareData");
        } else {
            prepareData = prepareData4;
        }
        mPlayer2.prepare(prepareData);
    }

    public static void com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ShareVideoDialog shareVideoDialog, View view) {
        String simpleName;
        shareVideoDialog.com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(shareVideoDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.vi.sha173", "com_ss_android_ugc_aweme_tc21_video_ShareVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideoDialog(Context context, InterfaceC20693515rW interfaceC20693515rW) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shareListener = interfaceC20693515rW;
        this.mVideoDownloaderWrapper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(331));
        this.mPlayer$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(858));
        this.mShareType = 5;
        this.mShareFailMsg = "";
        this.mTimer$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(800));
        this.mJsonMob = new HashMap<>();
        this.mCurrentStatus = "2";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.mCompositeDisposable = compositeDisposable;
        compositeDisposable.add(AppMonitor.INSTANCE.getActivityDestoryedOb().subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS494S0200000_21(context, this, 66), 101)));
        C19588611dh mVideoDownloaderWrapper = getMVideoDownloaderWrapper();
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.15ud
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                super.onCanceled(downloadInfo);
                this.a.updateViewWhenDownloadFailed();
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, video down canceled");
                C20712915ue.LIZJ("downloadVideo", GeckoXAdapter.INVALID_BUCKET_ID, "1005", "video_dialog");
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                Intrinsics.checkNotNull(downloadInfo);
                int downloadProcess = downloadInfo.getDownloadProcess();
                ShareVideoProgressLayout shareVideoProgressLayout = this.a.shareVideoButton;
                ShareVideoProgressLayout shareVideoProgressLayout2 = null;
                if (shareVideoProgressLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                    shareVideoProgressLayout = null;
                }
                if (downloadProcess > shareVideoProgressLayout.getProgress()) {
                    ShareVideoProgressLayout shareVideoProgressLayout3 = this.a.shareVideoButton;
                    if (shareVideoProgressLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                    } else {
                        shareVideoProgressLayout2 = shareVideoProgressLayout3;
                    }
                    shareVideoProgressLayout2.LIZJ(downloadInfo.getDownloadProcess());
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                this.a.getMVideoDownloaderWrapper().LIZLLL(AppContextManager.INSTANCE.getApplicationContext());
                ShareVideoDialog shareVideoDialog = this.a;
                shareVideoDialog.mCurrentStatus = ProfileManager.VERSION;
                C20712915ue.LIZIZ(ProfileManager.VERSION, shareVideoDialog.mJsonMob);
                this.a.updateViewWhenDownloadSuccess();
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, video down successed");
                this.a.saveVideo(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                this.a.updateViewWhenDownloadFailed();
                CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, video down failed");
                ShareVideoDialog shareVideoDialog = this.a;
                shareVideoDialog.mCurrentStatus = "0";
                C20712915ue.LIZIZ("0", shareVideoDialog.mJsonMob);
                C20712915ue.LIZJ("downloadVideo", GeckoXAdapter.INVALID_BUCKET_ID, "1004", "video_dialog");
            }
        };
        mVideoDownloaderWrapper.getClass();
        mVideoDownloaderWrapper.LIZIZ = absDownloadListener;
        this.mHandler$delegate = LazyKt__LazyJVMKt.lazy((ShareVideoDialog$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.tc21.video.ShareVideoDialog$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ShareVideoDialog$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.mRunnable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 594));
    }

    private final void getVideoInfo(final String str, final String str2, final String str3) {
        Task.callInBackground(new Callable() { // from class: X.15rY
            @Override // java.util.concurrent.Callable
            public final Object call() throws ExecutionException, InterruptedException {
                Lazy<TCShareCommandApi> lazy = TCSchemaCommand.LIZ;
                ShareVideoDialog shareVideoDialog = this.a;
                int i = shareVideoDialog.mShareType;
                String shareScene = shareVideoDialog.mShareScene;
                if (shareScene == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShareScene");
                    shareScene = null;
                }
                String activityInfo = this.a.mActivityInfo;
                if (activityInfo == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivityInfo");
                    activityInfo = null;
                }
                String carrierDepInfo = str;
                String secActivityInfo = str2;
                String query = str3;
                Intrinsics.checkNotNullParameter(shareScene, "shareScene");
                Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
                Intrinsics.checkNotNullParameter(carrierDepInfo, "carrierDepInfo");
                Intrinsics.checkNotNullParameter(secActivityInfo, "secActivityInfo");
                Intrinsics.checkNotNullParameter(query, "query");
                try {
                    TCShareCommandApi value = TCSchemaCommand.LIZ.getValue();
                    HashMap map = new HashMap();
                    map.put("carrier_type", String.valueOf(i));
                    map.put("share_scene", shareScene);
                    map.put("activity_info", activityInfo);
                    map.put("carrier_dep_info", carrierDepInfo);
                    map.put("sec_activity_info", secActivityInfo);
                    map.put("query", query);
                    String str4 = value.genShareInfo(map).get();
                    int iOptInt = new JSONObject(str4).optInt("status_code", -1);
                    CrashlyticsWrapper.log(4, "ShareActivity", "getVideoShareInfo, statusCode: " + iOptInt);
                    if (iOptInt == 0) {
                        return (VideoUrlModel) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str4).optJSONObject("data").optJSONObject("video_info")), VideoUrlModel.class);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.api.tcs", "gvishi", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(4, "ShareActivity", "getVideoShareInfo Exception: " + e.getMessage());
                }
                return null;
            }
        }).continueWith(new AContinuationS687S0100000_42(this, 12), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceTextureSizeChanged(i, i2);
    }

    public final void setData(String title, String subtitle, String sharePlatform, int i, String shareScene, String activityInfo, String carrierDepInfo, String secActivityInfo, String query, HashMap<String, String> jsonMob) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        Intrinsics.checkNotNullParameter(shareScene, "shareScene");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        Intrinsics.checkNotNullParameter(carrierDepInfo, "carrierDepInfo");
        Intrinsics.checkNotNullParameter(secActivityInfo, "secActivityInfo");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(jsonMob, "jsonMob");
        this.mSharePlatform = sharePlatform;
        this.mShareType = i;
        this.mShareScene = shareScene;
        this.mActivityInfo = activityInfo;
        DmtTextView dmtTextView = this.titleView;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            dmtTextView = null;
        }
        dmtTextView.setText(title);
        DmtTextView dmtTextView3 = this.subTitleView;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitleView");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setText(subtitle);
        this.mJsonMob = jsonMob;
        getVideoInfo(carrierDepInfo, secActivityInfo, query);
        startAutoProgress();
        C20712915ue.LIZIZ(this.mCurrentStatus, this.mJsonMob);
    }
}
