package com.bytedance.scx.engine.sc.ipc;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.Surface;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.scx.core.CreateSCEngineData;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import org.json.JSONObject;

@RemoteInterface(implementClass = SCXRenderProcessIpcProviderImpl.class)
/* loaded from: classes35.dex */
public interface SCXRenderProcessIpcProvider extends IpcInterface {
    void attachNPTHUserData(String str, JSONObject jSONObject);

    void bindSurface(Surface surface, int i, int i2);

    void createUnityEnv(String str, CreateSCEngineData createSCEngineData, String str2);

    void getPerfData(@Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void nativeReportKeyboardConfigChanged();

    void nativeSoftInputLostFocus();

    void onOrientationChanged();

    @SyncIpc
    boolean onTouchEvent(MotionEvent motionEvent);

    void pause();

    void pauseRecording();

    void preloadGame(CreateSCEngineData createSCEngineData);

    void releaseRecorder();

    void reportSoftInputArea(Rect rect);

    void reportSoftInputIsVisible(boolean z);

    void reportSoftInputSelection(int i, int i2);

    void reportSoftInputStr(String str, int i, boolean z);

    void resume();

    void resumeRecording();

    void sendMsgToGame(JSONObject jSONObject, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void setAudioEnable(boolean z);

    void snapshot(String str, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void start(CreateSCEngineData createSCEngineData);

    void startRecording(boolean z, String str, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void stop();

    void stopRecording();

    void useFakeSurface();

    void useRealSurface();
}
