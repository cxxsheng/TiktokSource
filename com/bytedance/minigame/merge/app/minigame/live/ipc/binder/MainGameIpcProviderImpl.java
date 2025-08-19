package com.bytedance.minigame.merge.app.minigame.live.ipc.binder;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class MainGameIpcProviderImpl implements MainGameIpcProvider {
    public GLiveHostServerManager mHostServerManager = new GLiveHostServerManager();

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider
    public void canStartLive(final IpcBaseCallback<Integer> ipcBaseCallback) {
        if (ipcBaseCallback != null) {
            BdpPool.execute(BdpTask.TaskType.LOGIC, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProviderImpl.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MainGameIpcProviderImpl.this.mHostServerManager.canStartLive(ipcBaseCallback);
                }
            });
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider
    public void initHostEnv(final IpcBaseCallback<Bundle> ipcBaseCallback) {
        if (ipcBaseCallback != null) {
            BdpPool.execute(BdpTask.TaskType.LOGIC, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProviderImpl.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MainGameIpcProviderImpl.this.mHostServerManager.initHostEnv(ipcBaseCallback);
                }
            });
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider
    public void startLiving(final Bundle bundle, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.LOGIC, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProviderImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String string;
                String string2;
                String string3;
                String string4;
                boolean z;
                ILivePushStream.PushParams pushParamsFromJson;
                Bundle bundle2 = bundle;
                if (bundle2 == null) {
                    string = null;
                } else {
                    string = bundle2.getString("live_title");
                }
                Bundle bundle3 = bundle;
                if (bundle3 == null) {
                    string2 = null;
                } else {
                    string2 = bundle3.getString("live_cover");
                }
                Bundle bundle4 = bundle;
                if (bundle4 == null) {
                    string3 = null;
                } else {
                    string3 = bundle4.getString("live_app_id");
                }
                Bundle bundle5 = bundle;
                if (bundle5 == null) {
                    string4 = null;
                } else {
                    string4 = bundle5.getString("live_app_name");
                }
                Bundle bundle6 = bundle;
                if (bundle6 != null && bundle6.getBoolean("live_agreement")) {
                    z = true;
                } else {
                    z = false;
                }
                Bundle bundle7 = bundle;
                if (bundle7 != null && (pushParamsFromJson = ILivePushStream.PushParams.fromJson(bundle7.getString("live_push_params"))) != null && string != null && string3 != null && string4 != null) {
                    IpcBaseCallback<Bundle> ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        MainGameIpcProviderImpl.this.mHostServerManager.startLive(string, string2, string3, string4, z, pushParamsFromJson, ipcBaseCallback2);
                        return;
                    }
                    return;
                }
                AppBrandLogger.e("MainGameIpcProviderImpl", "action startLiving return false: args error");
                Bundle bundle8 = new Bundle();
                bundle8.putInt("live_action_code", -255);
                IpcBaseCallback ipcBaseCallback3 = ipcBaseCallback;
                if (ipcBaseCallback3 == null) {
                    return;
                }
                ipcBaseCallback3.onResponse(100, null, bundle8);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider
    public void jumpToGame(final String str, final String str2, final String str3, final String str4, final String str5, final boolean z, final String str6, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.LOGIC, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProviderImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Bundle bundle = new Bundle();
                bundle.putString("app_info_app_form_id", str);
                bundle.putString("app_info_app_to_id", str2);
                bundle.putString("app_info_start_page", str3);
                bundle.putString("app_info_query", str4);
                bundle.putString("app_info_version_type", str5);
                bundle.putBoolean("app_info_is_game", z);
                String str7 = str6;
                if (str7 != null) {
                    bundle.putString("app_info_original_entrance", str7);
                }
                boolean zJump2Game = MainGameIpcProviderImpl.this.mHostServerManager.jump2Game(bundle);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action jumpToGame return succeed=");
                sb.append(zJump2Game);
                String strRelease = StringBuilderCache.release(sb);
                int i = 0;
                AppBrandLogger.i("MainGameIpcProviderImpl", strRelease);
                Bundle bundle2 = new Bundle();
                if (!zJump2Game) {
                    i = -255;
                }
                bundle2.putInt("live_action_code", i);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, bundle2);
                }
            }
        });
    }
}
