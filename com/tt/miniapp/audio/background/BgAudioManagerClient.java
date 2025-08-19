package com.tt.miniapp.audio.background;

import X.C1794010wg0;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.util.ProcessUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BgAudioManagerClient {
    public static final String API_CALLBACK_ERRMSG = "errMsg";
    public static final String API_CALLBACK_ERRSTACK = "errStack";
    public static final String API_CALLBACK_EXCEPTION = "exception";
    public final BdpAppContext mAppContext;
    public BgAudioModel mCacheAudioModel;
    public final String mShareMode;
    public Queue<AudioRunnable> mTaskQueue = new LinkedList();
    public volatile int mAudioId = -1;

    public interface AudioRunnable {
        void run();
    }

    public interface IBindCallback {
        void onBind(int i);
    }

    public interface TaskListener {
        void onDevelopFail(String str, Throwable th);

        void onFail(String str, Throwable th);

        void onSuccess();
    }

    public boolean bgAudioNeedKeepAliveCommand() {
        if (this.mAudioId < 0) {
            return false;
        }
        try {
            return bgAudioNeedKeepAliveCommand(this.mAudioId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga", "bgauneekeealicom5", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BgAudioManagerClient", Log.getStackTraceString(e));
            return false;
        }
    }

    public BgAudioState getAudioState() {
        BgAudioState bgAudioState = new BgAudioState();
        if (this.mAudioId == -1) {
            bgAudioState.paused = true;
            return bgAudioState;
        }
        try {
            return BgAudioState.parseFromJSONStr(getAudioStateCommand(this.mAudioId));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga", "gausta1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BgAudioManagerClient", Log.getStackTraceString(e));
            return bgAudioState;
        }
    }

    private void bindRemoteService() {
        boolean z;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BgAudioManagerClient", "bindRemoteService");
        }
        try {
            BgAudioCallExtra bgAudioCallExtra = new BgAudioCallExtra();
            IAppInfo appInfo = this.mAppContext.getAppInfo();
            if (appInfo != null) {
                bgAudioCallExtra.callAppId = appInfo.getAppId();
                if (appInfo.getType() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                bgAudioCallExtra.isGame = z;
                bgAudioCallExtra.callProcessName = ProcessUtils.getCurProcessName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
            }
            this.mAudioId = obtainManagerCommand(this.mAudioId, bgAudioCallExtra.toJSONStr());
            InnerHostProcessBridge.registerBgAudioPlayState(this.mAudioId, new IpcBaseCallback<String>() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.7
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, String str2) {
                    if (i == 100) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("BgAudioManagerClient", "bindRemoteService onIpcCallback callbackData:", str2);
                        }
                        if (!TextUtils.isEmpty(str2) && str2 != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(str2);
                                String strOptString = jSONObject.optString("playState");
                                HashMap map = new HashMap();
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObject.opt(next));
                                }
                                BgAudioManagerClient.this.sendBgAudioState(strOptString, map);
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.BgAudioManagerClient$7", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("BgAudioManagerClient", e);
                                return;
                            }
                        }
                        return;
                    }
                    if (i == 104) {
                        BdpLogger.i("BgAudioManagerClient", "onIpcConnectError");
                        BgAudioManagerClient.this.mAudioId = -1;
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga", "birem1ser", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BgAudioManagerClient", "bindRemoteService", e);
        }
        while (!this.mTaskQueue.isEmpty()) {
            AudioRunnable audioRunnablePoll = this.mTaskQueue.poll();
            if (audioRunnablePoll != null) {
                audioRunnablePoll.run();
            }
        }
    }

    public void setAudioId(int i) {
        this.mAudioId = i;
    }

    private boolean bgAudioNeedKeepAliveCommand(int i) {
        return InnerHostProcessBridge.bgAudioNeedKeepAliveCommand(i);
    }

    private void sendRequest(AudioRunnable audioRunnable) {
        sendRequest(audioRunnable, false);
    }

    public void pause(final TaskListener taskListener) {
        sendRequest(new AudioRunnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.2
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.AudioRunnable
            public void run() {
                try {
                    BgAudioManagerClient bgAudioManagerClient = BgAudioManagerClient.this;
                    bgAudioManagerClient.sendBgCommand(bgAudioManagerClient.mAudioId, BgAudioCommand.PAUSE);
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.BgAudioManagerClient$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BgAudioManagerClient", Log.getStackTraceString(e));
                    TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                    }
                }
            }
        });
    }

    public void play(final TaskListener taskListener) {
        sendRequest(new AudioRunnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.1
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.AudioRunnable
            public void run() {
                try {
                    BgAudioManagerClient bgAudioManagerClient = BgAudioManagerClient.this;
                    bgAudioManagerClient.sendBgCommand(bgAudioManagerClient.mAudioId, BgAudioCommand.PLAY);
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.BgAudioManagerClient$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BgAudioManagerClient", Log.getStackTraceString(e));
                    TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                    }
                }
            }
        });
    }

    public void stop(final TaskListener taskListener) {
        sendRequest(new AudioRunnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.3
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.AudioRunnable
            public void run() {
                try {
                    BgAudioManagerClient bgAudioManagerClient = BgAudioManagerClient.this;
                    bgAudioManagerClient.sendBgCommand(bgAudioManagerClient.mAudioId, BgAudioCommand.STOP);
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.BgAudioManagerClient$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BgAudioManagerClient", Log.getStackTraceString(e));
                    TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                    }
                }
            }
        });
    }

    public void obtainManager(final IBindCallback iBindCallback) {
        if (this.mAudioId >= 0) {
            iBindCallback.onBind(this.mAudioId);
        } else {
            this.mTaskQueue.offer(new AudioRunnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.6
                @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.AudioRunnable
                public void run() {
                    iBindCallback.onBind(BgAudioManagerClient.this.mAudioId);
                }
            });
            bindRemoteService();
        }
    }

    private String getAudioStateCommand(int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BgAudioManagerClient", "audioId:", Integer.valueOf(i), "getAudioStateCommand");
        }
        return InnerHostProcessBridge.getAudioStateCommand(i);
    }

    public void sendBgCommand(int i, BgAudioCommand bgAudioCommand) {
        sendBgCommand(i, bgAudioCommand, null);
    }

    public void seek(final int i, final TaskListener taskListener) {
        sendRequest(new AudioRunnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.4
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.AudioRunnable
            public void run() {
                try {
                    BgAudioManagerClient bgAudioManagerClient = BgAudioManagerClient.this;
                    int i2 = bgAudioManagerClient.mAudioId;
                    BgAudioCommand bgAudioCommand = BgAudioCommand.SEEK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("");
                    bgAudioManagerClient.sendBgCommand(i2, bgAudioCommand, StringBuilderCache.release(sb));
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.BgAudioManagerClient$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                    TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                    }
                }
            }
        });
    }

    public BgAudioManagerClient(BdpAppContext bdpAppContext, String str) {
        this.mAppContext = bdpAppContext;
        this.mShareMode = str;
    }

    private void sendRequest(AudioRunnable audioRunnable, boolean z) {
        BgAudioModel bgAudioModel;
        if (!z && this.mAudioId == -1 && (bgAudioModel = this.mCacheAudioModel) != null) {
            setAudioModel(bgAudioModel, null);
        }
        audioRunnable.run();
    }

    private int obtainManagerCommand(int i, String str) {
        BdpLogger.i("BgAudioManagerClient", "audioId:", Integer.valueOf(i), "obtainManagerCommand, commondInfo:", str);
        return InnerHostProcessBridge.obtainManagerCommand(i, str);
    }

    public void sendBgAudioErrorState(int i, String str) {
        C1794010wg0 c1794010wg0 = new C1794010wg0();
        c1794010wg0.LIZ.put("state", "error");
        c1794010wg0.LIZ.put("errCode", Integer.valueOf(i));
        c1794010wg0.LIZ.put(API_CALLBACK_ERRMSG, str);
        ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.create(((CpApiService) this.mAppContext.getService(CpApiService.class)).getApiRuntime(), "onBgAudioStateChange", new BdpCpApiInvokeParam(c1794010wg0.LIZ)).build());
    }

    public void sendBgAudioState(String str, Map<String, Object> map) {
        C1794010wg0 c1794010wg0 = new C1794010wg0();
        c1794010wg0.LIZ.put("state", str);
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if ("errCode".equals(entry.getKey()) && (entry.getValue() instanceof Integer)) {
                    c1794010wg0.LIZ.put("errCode", Integer.valueOf(((Integer) entry.getValue()).intValue()));
                } else if (API_CALLBACK_ERRMSG.equals(entry.getKey()) && (entry.getValue() instanceof String)) {
                    c1794010wg0.LIZ.put(API_CALLBACK_ERRMSG, entry.getValue());
                }
            }
        }
        ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.create(((CpApiService) this.mAppContext.getService(CpApiService.class)).getApiRuntime(), "onBgAudioStateChange", new BdpCpApiInvokeParam(c1794010wg0.LIZ)).build());
    }

    public void setAudioModel(final BgAudioModel bgAudioModel, final TaskListener taskListener) {
        String str;
        if (bgAudioModel != null && (str = bgAudioModel.src) != null) {
            boolean zStartsWith = str.startsWith("http");
            if (!TextUtils.isEmpty(bgAudioModel.xToutiaoVideoModel)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BgAudioManagerClient", "it is video model");
                }
            } else if (zStartsWith) {
                ExtendOperateResult<UrlPermissionError> extendOperateResultCheckUrlPermission = ((PermissionService) this.mAppContext.getService(PermissionService.class)).checkUrlPermission("request", bgAudioModel.src, null);
                if (!extendOperateResultCheckUrlPermission.isSuccess()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("BgAudioManagerClient", "src is not valid domain");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audio set fail, src is not valid domain, src == ");
                    sb.append(bgAudioModel.src);
                    sb.append(", audioId == ");
                    sb.append(this.mAudioId);
                    String strRelease = StringBuilderCache.release(sb);
                    if (taskListener != null) {
                        taskListener.onDevelopFail(strRelease, new Exception());
                    }
                    if (extendOperateResultCheckUrlPermission.getFailType() == UrlPermissionError.PROTOCOL_ERROR) {
                        sendBgAudioErrorState(-1, "internal error: src protocol is invalid", 91, "F");
                        return;
                    } else {
                        sendBgAudioErrorState(-1, "internal error: src domain is invalid", 91, "F");
                        return;
                    }
                }
            } else if (!((PathService) this.mAppContext.getService(PathService.class)).isReadable(new File(bgAudioModel.src))) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BgAudioManagerClient", "src is not valid domain");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("audio set fail, src is not valid domain, src == ");
                sb2.append(bgAudioModel.src);
                sb2.append(", audioId == ");
                sb2.append(this.mAudioId);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (taskListener != null) {
                    taskListener.onDevelopFail(strRelease2, new Exception());
                }
                sendBgAudioErrorState(-1, "internal error: src is invalid", 91, "F");
                return;
            }
        }
        this.mCacheAudioModel = bgAudioModel;
        if (this.mAudioId == -1) {
            bindRemoteService();
        }
        sendRequest(new AudioRunnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerClient.5
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.AudioRunnable
            public void run() {
                try {
                    BgAudioManagerClient bgAudioManagerClient = BgAudioManagerClient.this;
                    bgAudioManagerClient.sendBgCommand(bgAudioManagerClient.mAudioId, BgAudioCommand.SET_AUDIO_MODEL, bgAudioModel.toJSONStr());
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.BgAudioManagerClient$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BgAudioManagerClient", Log.getStackTraceString(e));
                    TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                    }
                }
            }
        }, true);
    }

    public void sendBgCommand(int i, BgAudioCommand bgAudioCommand, String str) {
        InnerHostProcessBridge.senBgCommand(i, bgAudioCommand, str);
        BdpLogger.i("BgAudioManagerClient", "audioId:", Integer.valueOf(i), "commondType:", bgAudioCommand.getCommand(), "commondInfo:", str);
    }

    public void sendBgAudioErrorState(int i, String str, int i2, String str2) {
        C1794010wg0 c1794010wg0 = new C1794010wg0();
        c1794010wg0.LIZ.put("state", "error");
        c1794010wg0.LIZ.put("errCode", Integer.valueOf(i));
        c1794010wg0.LIZ.put(API_CALLBACK_ERRMSG, str);
        c1794010wg0.LIZ.put("errorCode", Integer.valueOf(i2));
        c1794010wg0.LIZ.put("errorType", str2);
        ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.create(((CpApiService) this.mAppContext.getService(CpApiService.class)).getApiRuntime(), "onBgAudioStateChange", new BdpCpApiInvokeParam(c1794010wg0.LIZ)).build());
    }
}
