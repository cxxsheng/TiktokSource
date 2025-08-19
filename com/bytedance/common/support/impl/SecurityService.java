package com.bytedance.common.support.impl;

import O.O;
import X.C0HTK;
import X.C0HZA;
import android.app.ActivityManager;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.ISecurityService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SecurityService extends BaseJson implements ISecurityService, IBinder.DeathRecipient {
    public final String TAG = "SecurityService";
    public String mCurProcess;
    public boolean mNeedKillAllIfMainProcessDied;
    public List<String> mNotAllowAliveProcessList;

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() throws JSONException {
        String str;
        C0HZA.LIZIZ("SecurityService", "on  main process died");
        List<String> list = this.mNotAllowAliveProcessList;
        if (list != null && (str = this.mCurProcess) != null) {
            if (list.contains(str)) {
                JSONObject jSONObject = new JSONObject();
                add(jSONObject, "cur_process", this.mCurProcess);
                if (this.mNeedKillAllIfMainProcessDied) {
                    C0HZA.LIZIZ("SecurityService", "mNeedKillAllIfMainProcessDied is true, kill all");
                    add(jSONObject, "kill_all", true);
                    PushLog.onEventV3(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, "bdpush_self_kill", jSONObject);
                    PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
                    C0HZA.LIZ("kill all");
                    List<ActivityManager.RunningAppProcessInfo> listLJIILLIIL = ToolUtils.LJIILLIIL();
                    if (listLJIILLIIL != null) {
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listLJIILLIIL) {
                            if (runningAppProcessInfo.pid != Process.myPid()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(runningAppProcessInfo.pid);
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mCurProcess);
                sb.append(" is in notAllowAliveProcessList, kill self");
                C0HZA.LIZIZ("SecurityService", StringBuilderCache.release(sb));
                PushLog.onEventV3(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, "bdpush_self_kill", jSONObject);
                ToolUtils.LJJIJ();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.mCurProcess);
            sb2.append(" is not in notAllowAliveProcessList, do nothing");
            C0HZA.LIZIZ("SecurityService", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" mNotAllowAliveProcessList or mCurProcess is null, mCurProcess is ");
        sb3.append(this.mCurProcess);
        C0HZA.LJ("SecurityService", StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.common.support.service.ISecurityService
    public void onHoldMainProcessBinder(IBinder iBinder) throws JSONException, RemoteException {
        C0HZA.LIZIZ("SecurityService", "on hold main process binder");
        try {
            if (this.mNotAllowAliveProcessList == null) {
                PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, PushOnlineSettings.class);
                String strLJJLIIIJLJLI = pushOnlineSettings.LJJLIIIJLJLI();
                if (TextUtils.isEmpty(strLJJLIIIJLJLI)) {
                    return;
                }
                this.mNotAllowAliveProcessList = Arrays.asList(strLJJLIIIJLJLI.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
                this.mNeedKillAllIfMainProcessDied = pushOnlineSettings.LJIIL();
            }
            if (this.mCurProcess == null) {
                this.mCurProcess = ToolUtils.LJIIJ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication);
            }
            if (this.mNotAllowAliveProcessList.contains(this.mCurProcess)) {
                new StringBuilder();
                C0HZA.LIZIZ("SecurityService", O.C(this.mCurProcess, " is in notAllowAliveProcessList, monitor main process died"));
                iBinder.linkToDeath(this, 0);
            } else {
                new StringBuilder();
                C0HZA.LIZIZ("SecurityService", O.C(this.mCurProcess, " is not in notAllowAliveProcessList, not monitor main process died"));
            }
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.sup.im.SecurityService", "onHoldMainProcessBinder", "android/os/RemoteException", ProfileManager.VERSION);
            C0HZA.LJFF("SecurityService", "linkToDeath RemoteException ", e);
            binderDied();
        }
    }
}
