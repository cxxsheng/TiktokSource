package com.bytedance.minigame.merge.app.minigame.live.module.prefix;

import X.C0JJ3;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveMonitorUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLivePrepareHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public final GameLiveServiceImpl service;
    public volatile C0JJ3 userInfo;

    public static final class Companion {
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final C0JJ3 getUserInfo$minigame_ext_live_stream_release() {
        return this.userInfo;
    }

    public final boolean checkUserInfo() {
        C0JJ3 hostClientUserInfo = ((UserInfoManager) this.service.getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        if (!hostClientUserInfo.LJFF || (TextUtils.isEmpty(hostClientUserInfo.LJI) && TextUtils.isEmpty(hostClientUserInfo.LJII))) {
            AppBrandLogger.e("GLive.client.m.prefix.prepare", "checkUserInfo: user not logged in");
            return false;
        }
        this.userInfo = hostClientUserInfo;
        return true;
    }

    public final void setUserInfo$minigame_ext_live_stream_release(C0JJ3 c0jj3) {
        this.userInfo = c0jj3;
    }

    public final void checkLiveWithRequestMicPermission(StartLiveCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        checkMicrophone(callback);
    }

    private final void checkMicrophone(final StartLiveCallback startLiveCallback) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("android.permission.RECORD_AUDIO");
        ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(this.service.getMActivity$minigame_ext_live_stream_release(), PrivacyTokenUtil.INSTANCE.getPermitToken("pe.mic.live"), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLivePrepareHelper.checkMicrophone.1
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onGranted() {
                GLivePrepareHelper.this.checkLiveSdk(startLiveCallback);
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onDenied(List<PermitResult> permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                startLiveCallback.onResult(-240);
            }
        });
    }

    public final void checkLiveSdk(final StartLiveCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
        GLiveIPCBridge.INSTANCE.canStartLive(new IpcBaseCallback<Integer>() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLivePrepareHelper.checkLiveSdk.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Integer num) {
                int iIntValue = -255;
                if (i == 100) {
                    if (num != null && num.intValue() == 0) {
                        GLiveMonitorUtil.INSTANCE.duration(GLivePrepareHelper.this.getService().getAppContext(), "check_live", timeMeterNewAndStart.stop());
                    }
                    StartLiveCallback startLiveCallback = callback;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    startLiveCallback.onResult(iIntValue);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkLiveSdk ipc error, message=");
                sb.append(str);
                AppBrandLogger.e("GLive.client.m.prefix.prepare", StringBuilderCache.release(sb));
                callback.onResult(-255);
            }
        });
        if (!this.service.isLiveAllowed$minigame_ext_live_stream_release()) {
            GLiveMonitorUtil.INSTANCE.event(this.service.getAppContext(), "illegal_check", null);
        }
    }

    public final void checkLiveWithMicPermission(StartLiveCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().hasPermission(this.service.getMActivity$minigame_ext_live_stream_release(), "android.permission.RECORD_AUDIO")) {
            callback.onResult(-240);
        } else {
            checkLiveSdk(callback);
        }
    }

    public GLivePrepareHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
    }
}
