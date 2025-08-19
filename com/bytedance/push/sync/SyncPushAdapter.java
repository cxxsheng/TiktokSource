package com.bytedance.push.sync;

import X.C0HAY;
import X.C0HZ3;
import X.C0HZS;
import X.C451930Hh6;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.push.sync.SyncPushAdapter;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;

/* loaded from: classes3.dex */
public class SyncPushAdapter implements C0HZS {
    public static int SYNC_PUSH = -1;

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        return true;
    }

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getSyncPush() {
        if (SYNC_PUSH == -1) {
            SYNC_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(SyncPushAdapter.class.getName());
        }
        return SYNC_PUSH;
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        C451930Hh6.LIZ(context).getClass();
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sync.SyncSDK") != null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.sy.SyncPush", "isPushAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        C451930Hh6 c451930Hh6LIZ = C451930Hh6.LIZ(context);
        c451930Hh6LIZ.getClass();
        try {
            c451930Hh6LIZ.LIZ.remove();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.sy.SyncPush", "unregisterPush", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        long j;
        final C451930Hh6 c451930Hh6LIZ = C451930Hh6.LIZ(context);
        c451930Hh6LIZ.getClass();
        try {
            if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsBoe) {
                j = 878;
            } else {
                j = 21;
            }
            SyncBiz.Builder builder = new SyncBiz.Builder(j);
            builder.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0Hh5
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    C451930Hh6.LIZ(c451930Hh6LIZ.LIZIZ).getClass();
                    try {
                        InterfaceC440940HAr interfaceC440940HArLJIJ = C0HZ3.LJIJ();
                        PushMsgHandler pushMsgHandler = (PushMsgHandler) interfaceC440940HArLJIJ;
                        pushMsgHandler.LIZLLL(SyncPushAdapter.getSyncPush(), new String(data.data), null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.sy.SyncPush", "odu", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            c451930Hh6LIZ.LIZ = SyncSDK.registerBusiness(builder.build());
            C0HZ3.LJIIZILJ().LJIILL(getSyncPush());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.sy.SyncPush", "registerPush", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZ3.LJIIZILJ().LJIJ(getSyncPush(), -1, GeckoXAdapter.INVALID_BUCKET_ID, Log.getStackTraceString(th));
        }
    }
}
