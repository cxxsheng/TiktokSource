package com.tt.miniapp.business.component.video;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.business.component.video.audiofocus.BDPAudioFocusManager;
import com.tt.miniapp.business.component.video.fullscreen.AnchorTransaction;
import com.tt.miniapp.business.component.video.fullscreen.BottomBarTransaction;
import com.tt.miniapp.business.component.video.fullscreen.BulletContainerTransaction;
import com.tt.miniapp.business.component.video.fullscreen.CustomTitleBarTransaction;
import com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction;
import com.tt.miniapp.business.component.video.fullscreen.LargeScreenAdapterTransaction;
import com.tt.miniapp.business.component.video.fullscreen.NavigationBarTransaction;
import com.tt.miniapp.business.component.video.fullscreen.PullRefreshTransaction;
import com.tt.miniapp.business.component.video.fullscreen.SwipeBackTransaction;
import com.tt.miniapp.business.component.video.fullscreen.TabHostTransaction;
import com.tt.miniapp.util.VideoUtils;
import com.tt.miniapphost.util.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class MediaServiceImpl extends MediaService {
    public int DEFAULT_SCREEN_DIRECTION;
    public final BdpAppContext mContext;
    public List<FullScreenTransaction> mFullScreenTransactions;
    public int mOldScreenDirection;

    private void restoreScreenOrientation() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            this.mOldScreenDirection = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        List<FullScreenTransaction> list = this.mFullScreenTransactions;
        if (list != null) {
            list.clear();
            this.mFullScreenTransactions = null;
        }
        BDPAudioFocusManager.Companion.getInstance().release(getAppContext());
    }

    /* renamed from: com.tt.miniapp.business.component.video.MediaServiceImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation;

        static {
            int[] iArr = new int[MediaService.ScreenOrientation.values().length];
            $SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation = iArr;
            try {
                iArr[MediaService.ScreenOrientation.REVERSE_PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.com3.vi.MediaServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation[MediaService.ScreenOrientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.bu.com3.vi.MediaServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation[MediaService.ScreenOrientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.bu.com3.vi.MediaServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation[MediaService.ScreenOrientation.SENSOR_PORTRAIT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.bu.com3.vi.MediaServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation[MediaService.ScreenOrientation.SENSOR_LANDSCAPE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.bu.com3.vi.MediaServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public MediaServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.DEFAULT_SCREEN_DIRECTION = -101;
        this.mOldScreenDirection = -101;
        this.mContext = bdpAppContext;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.MediaService
    public void abandonAudioFocus(BDPAudioFocusRequest bDPAudioFocusRequest) {
        if (bDPAudioFocusRequest == null) {
            return;
        }
        BDPAudioFocusManager.Companion.getInstance().abandonAudioFocus(this.mContext, bDPAudioFocusRequest);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.MediaService
    public void enterFullScreen(View view) {
        enterFullScreen(view, MediaService.ScreenOrientation.LANDSCAPE);
    }

    private void setScreenOrientation(int i) {
        Activity currentActivity = this.mContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        UIUtils.setActivityOrientation(((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig(), currentActivity, i);
    }

    private void setWindowFullScreen(boolean z) {
        Window window;
        Activity currentActivity = this.mContext.getCurrentActivity();
        if (currentActivity == null || (window = currentActivity.getWindow()) == null) {
            return;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.MediaService
    public BDPAudioFocusRequest.Result acquireAudioFocus(BDPAudioFocusRequest bDPAudioFocusRequest) {
        if (bDPAudioFocusRequest == null) {
            return BDPAudioFocusRequest.Result.FOCUS_REQUEST_FAILED;
        }
        return BDPAudioFocusManager.Companion.getInstance().requestAudioFocus(this.mContext, bDPAudioFocusRequest);
    }

    private void setScreenOrientation(MediaService.ScreenOrientation screenOrientation) {
        int i = AnonymousClass1.$SwitchMap$com$bytedance$bdp$appbase$service$protocol$media$MediaService$ScreenOrientation[screenOrientation.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            i2 = 6;
                        }
                    } else {
                        i2 = 7;
                    }
                } else {
                    i2 = 8;
                }
            } else {
                i2 = 0;
            }
        } else {
            i2 = 9;
        }
        setScreenOrientation(i2);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.MediaService
    public void exitFullScreen(View view) {
        int i = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitFullScreen targetView=");
        sb.append(view);
        BdpLogger.i("MediaService", StringBuilderCache.release(sb));
        MediaService.globalFullScreen = false;
        MediaService.keepFullScreenWhenRemoveVideo = false;
        List<FullScreenTransaction> list = this.mFullScreenTransactions;
        FullScreenTransaction fullScreenTransaction = null;
        if (list != null) {
            for (FullScreenTransaction fullScreenTransaction2 : list) {
                if (fullScreenTransaction2 instanceof LargeScreenAdapterTransaction) {
                    fullScreenTransaction = fullScreenTransaction2;
                } else {
                    fullScreenTransaction2.exitFullScreen();
                }
            }
        }
        if (view != null) {
            VideoUtils.showOrHideNaviBar(view, true);
        }
        int i2 = this.mOldScreenDirection;
        int i3 = this.DEFAULT_SCREEN_DIRECTION;
        if (i2 != i3) {
            this.mOldScreenDirection = i3;
            i = i2;
        }
        setScreenOrientation(i);
        setWindowFullScreen(false);
        if (fullScreenTransaction != null) {
            fullScreenTransaction.exitFullScreen();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.MediaService
    public void enterFullScreen(View view, MediaService.ScreenOrientation screenOrientation) {
        enterFullScreen(view, screenOrientation, false);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.MediaService
    public void enterFullScreen(View view, MediaService.ScreenOrientation screenOrientation, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFullScreen targetView=");
        sb.append(view);
        sb.append(";orientation=");
        sb.append(screenOrientation);
        sb.append(";keepFullScreen=");
        sb.append(z);
        BdpLogger.i("MediaService", StringBuilderCache.release(sb));
        MediaService.globalFullScreen = true;
        if (!MediaService.keepFullScreenWhenRemoveVideo) {
            restoreScreenOrientation();
        }
        MediaService.keepFullScreenWhenRemoveVideo = z;
        if (this.mFullScreenTransactions == null) {
            ArrayList arrayList = new ArrayList();
            this.mFullScreenTransactions = arrayList;
            arrayList.add(new BottomBarTransaction(this.mContext));
            this.mFullScreenTransactions.add(new NavigationBarTransaction(this.mContext));
            this.mFullScreenTransactions.add(new SwipeBackTransaction(this.mContext));
            this.mFullScreenTransactions.add(new AnchorTransaction(this.mContext));
            this.mFullScreenTransactions.add(new TabHostTransaction(this.mContext));
            this.mFullScreenTransactions.add(new PullRefreshTransaction(this.mContext));
            this.mFullScreenTransactions.add(new CustomTitleBarTransaction(this.mContext));
            this.mFullScreenTransactions.add(new BulletContainerTransaction(this.mContext));
            this.mFullScreenTransactions.add(new LargeScreenAdapterTransaction(this.mContext));
        }
        Iterator<FullScreenTransaction> it = this.mFullScreenTransactions.iterator();
        while (it.hasNext()) {
            it.next().enterFullScreen();
        }
        if (view != null) {
            VideoUtils.showOrHideNaviBar(view, false);
        }
        setScreenOrientation(screenOrientation);
        setWindowFullScreen(true);
    }
}
