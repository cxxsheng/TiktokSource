package com.tt.miniapp.container;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapphost.process.HostProcessBridge;

/* loaded from: classes4.dex */
public class HostSnapShotManager {
    public volatile boolean isEnableSnapshot;
    public Context mContext;
    public View mHomeView;
    public SnapShotCallback mSnapShotCallback;
    public Runnable mUpdateSnapshotRunnable;

    public interface SnapShotCallback {
        void snapShotReady(boolean z);
    }

    public void clearSwipeBackground() {
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.container.HostSnapShotManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                View view = HostSnapShotManager.this.mHomeView;
                if (view != null) {
                    view.setBackground(null);
                    SnapShotCallback snapShotCallback = HostSnapShotManager.this.mSnapShotCallback;
                    if (snapShotCallback != null) {
                        snapShotCallback.snapShotReady(false);
                    }
                }
            }
        });
    }

    public void setEnableSnapshot(boolean z) {
        this.isEnableSnapshot = z;
    }

    public void setHomeView(View view) {
        this.mHomeView = view;
    }

    public boolean updateSnapShotView(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (this.mHomeView == null || !this.isEnableSnapshot) {
            return false;
        }
        BdpLogger.i("HostSnapShotManager", "updateSnapShotView getSnapshot");
        HostProcessBridge.getSnapshot(appId, new IpcBaseCallback<String>() { // from class: com.tt.miniapp.container.HostSnapShotManager.2
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 100) {
                    BdpLogger.i("HostSnapShotManager", "updateSnapShotView result", str2);
                    HostSnapShotManager hostSnapShotManager = HostSnapShotManager.this;
                    hostSnapShotManager.receiveSnapshotFilePath(hostSnapShotManager.mContext, str2);
                } else {
                    if (i != 104) {
                        return;
                    }
                    BdpLogger.i("HostSnapShotManager", "updateSnapShotView HostProcessNotExist clearSwipeBackground");
                    HostSnapShotManager.this.clearSwipeBackground();
                }
            }
        });
        return true;
    }

    public HostSnapShotManager(Context context, SnapShotCallback snapShotCallback) {
        this.mContext = context;
        this.mSnapShotCallback = snapShotCallback;
    }

    public void receiveSnapshotFilePath(Context context, final String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("HostSnapShotManager", "getSnapshot callback callbackData:", str);
        }
        BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.container.HostSnapShotManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                final BitmapDrawable snapshotDrawableFromFile;
                try {
                    BdpPool.cancelRunnable(HostSnapShotManager.this.mUpdateSnapshotRunnable);
                    if (TextUtils.isEmpty(str)) {
                        snapshotDrawableFromFile = null;
                    } else {
                        snapshotDrawableFromFile = SnapshotManager.getSnapshotDrawableFromFile(ResUtils.getResources(), str);
                    }
                    HostSnapShotManager.this.mUpdateSnapshotRunnable = new Runnable() { // from class: com.tt.miniapp.container.HostSnapShotManager.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (HostSnapShotManager.this.mHomeView != null) {
                                BitmapDrawable bitmapDrawable = snapshotDrawableFromFile;
                                boolean z = false;
                                if (bitmapDrawable != null && (bitmapDrawable.getIntrinsicWidth() < HostSnapShotManager.this.mHomeView.getWidth() || snapshotDrawableFromFile.getIntrinsicHeight() < HostSnapShotManager.this.mHomeView.getHeight())) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("snapshotDrawable=[");
                                    sb.append(snapshotDrawableFromFile.getIntrinsicWidth());
                                    sb.append(" x ");
                                    sb.append(snapshotDrawableFromFile.getIntrinsicHeight());
                                    sb.append("], mHomeView size=[");
                                    sb.append(HostSnapShotManager.this.mHomeView.getWidth());
                                    sb.append(" x ");
                                    sb.append(HostSnapShotManager.this.mHomeView.getHeight());
                                    sb.append("]");
                                    BdpLogger.w("HostSnapShotManager", "snapshotDrawable.size not equals mHomeView.size", StringBuilderCache.release(sb));
                                    try {
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(HostSnapShotManager.this.mHomeView.getWidth(), HostSnapShotManager.this.mHomeView.getHeight(), Bitmap.Config.RGB_565);
                                        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(snapshotDrawableFromFile.getBitmap(), 0.0f, HostSnapShotManager.this.mHomeView.getHeight() - snapshotDrawableFromFile.getIntrinsicHeight(), (Paint) null);
                                        HostSnapShotManager.this.mHomeView.setBackground(new BitmapDrawable(ResUtils.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                                        SnapShotCallback snapShotCallback = HostSnapShotManager.this.mSnapShotCallback;
                                        if (snapShotCallback != null) {
                                            snapShotCallback.snapShotReady(true);
                                            return;
                                        }
                                        return;
                                    } catch (IllegalArgumentException e) {
                                        CatcherTrace.reportThrowable(e, "c.tt.m.con.HostSnapShotManager$3$1", "ru", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                                        BdpLogger.e("HostSnapShotManager", "create new Bitmap catch IllegalArgumentException", e);
                                        HostSnapShotManager.this.mHomeView.setBackground(snapshotDrawableFromFile);
                                        SnapShotCallback snapShotCallback2 = HostSnapShotManager.this.mSnapShotCallback;
                                        if (snapShotCallback2 != null) {
                                            snapShotCallback2.snapShotReady(true);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                SnapShotCallback snapShotCallback3 = HostSnapShotManager.this.mSnapShotCallback;
                                if (snapShotCallback3 != null) {
                                    if (snapshotDrawableFromFile != null) {
                                        z = true;
                                    }
                                    snapShotCallback3.snapShotReady(z);
                                }
                                HostSnapShotManager.this.mHomeView.setBackground(snapshotDrawableFromFile);
                            }
                        }
                    };
                    BdpPool.postMain(HostSnapShotManager.this.mUpdateSnapshotRunnable);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.con.HostSnapShotManager$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("HostSnapShotManager", "setSnapshotAsBackground", e);
                }
            }
        });
    }
}
