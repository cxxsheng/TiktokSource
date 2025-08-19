package com.bytedance.minigame.merge.app.minigame.business.social.share.record;

import O.O;
import X.C1783090wOO;
import X.C1803860wvt;
import X.InterfaceC1793510wfC;
import X.InterfaceC1793710wfW;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.GetElapseTimeCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.PauseCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.ResumeCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.TrimCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.util.ClipUtils;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.GameRecordVideoService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class RecordService extends ContextService<BdpAppContext> {
    public int mStartRecordCount;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public RecordService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void pause(PauseCallback pauseCallback) {
        ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).toggleRecordState(true);
        pauseCallback.onSucceed();
    }

    public void resume(ResumeCallback resumeCallback) {
        ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).toggleRecordState(false);
        resumeCallback.onSucceed();
    }

    public void stop(final StopCallback stopCallback) {
        ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).stopRecord(new GameRecordImpl.IRecord() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService.2
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.IRecord
            public void startResult(StartCallback.CallbackType callbackType, String str) {
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.IRecord
            public void throwException(Throwable th) {
                stopCallback.onException(th);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.IRecord
            public void stopResult(StopCallback.CallbackType callbackType, String str) throws IllegalArgumentException {
                if (callbackType == StopCallback.CallbackType.SUCCESS) {
                    try {
                        stopCallback.onSucceed(((PathService) RecordService.this.getAppContext().getService(PathService.class)).toSchemePath(str), C1783090wOO.LIZIZ(str));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.RecordService$2", "stopResult", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("RecordService", e);
                        stopCallback.onException(e);
                    }
                } else {
                    stopCallback.onFailed(callbackType, null);
                }
                if (!((PreEditManager) RecordService.this.getAppContext().getService(PreEditManager.class)).isTargetUser()) {
                    return;
                }
                ((PreEditManager) RecordService.this.getAppContext().getService(PreEditManager.class)).resetPreEditFile(str);
                if (!((PreEditManager) RecordService.this.getAppContext().getService(PreEditManager.class)).isVideoTooLong(str)) {
                    try {
                        ((PreEditManager) RecordService.this.getAppContext().getService(PreEditManager.class)).preEdit(str, new JSONArray("[[0,-1]]"), new InterfaceC1793510wfC() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService.2.1
                            @Override // X.InterfaceC1793510wfC
                            public void onFail(int i, String str2) {
                            }

                            @Override // X.InterfaceC1793510wfC
                            public void onProgress(float f) {
                            }

                            @Override // X.InterfaceC1793510wfC
                            public void onSuccess(String str2, long j) {
                            }
                        });
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.bu.so.sha.rec.RecordService$2", "stopResult", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.e("RecordService", e2);
                    }
                }
            }
        });
    }

    public void getElapseTime(GetElapseTimeCallback getElapseTimeCallback) {
        try {
            getElapseTimeCallback.onSucceed(((GameRecordManager) getAppContext().getService(GameRecordManager.class)).getRecordDuration());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.RecordService", "getElapseTime", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("RecordService", e);
            getElapseTimeCallback.onException(e);
        }
    }

    public void clipDirectly(final String str, JSONArray jSONArray, final TrimCallback trimCallback) {
        int length = jSONArray.length();
        final ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i);
            int iOptInt = jSONArrayOptJSONArray.optInt(0);
            int iOptInt2 = jSONArrayOptJSONArray.optInt(1);
            ClipUtils.ClipParams clipParams = new ClipUtils.ClipParams();
            clipParams.startTime = iOptInt / 1000.0f;
            clipParams.endTime = iOptInt2 / 1000.0f;
            arrayList.add(clipParams);
        }
        C1803860wvt c1803860wvt = new C1803860wvt(new InterfaceC1793710wfW<String>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService.4
            @Override // X.InterfaceC1793710wfW
            public String fun() {
                try {
                    String strClip = ClipUtils.clip(str, ((GameRecordVideoService) RecordService.this.getAppContext().getService(GameRecordVideoService.class)).getMergeVideoFilePath(), arrayList);
                    trimCallback.onSucceed(((PathService) RecordService.this.getAppContext().getService(PathService.class)).toSchemePath(strClip), Integer.valueOf(C1783090wOO.LIZIZ(strClip)));
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.RecordService$4", "fun", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("RecordService", "clip video error:", e);
                    trimCallback.onException(e);
                    return null;
                }
            }
        });
        c1803860wvt.LIZ = ThreadPools.longIO();
        c1803860wvt.LIZ(null);
    }

    public void start(JSONObject jSONObject, final StartCallback startCallback, RecordStateCallback recordStateCallback) {
        boolean z;
        if (getAppContext().getCurrentActivity() == null) {
            startCallback.onFailed(StartCallback.CallbackType.INTERNAL_ERROR, "activity is null");
            return;
        }
        try {
            long jOptLong = jSONObject.optLong("recordable");
            if (jOptLong <= 0) {
                startCallback.onFailed(StartCallback.CallbackType.ILLEGAL_RECORDABLE_PARAM, null);
                return;
            }
            if (1 == jSONObject.optInt("isMarkOpen", 1)) {
                z = true;
            } else {
                z = false;
            }
            ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).startRecord(new GameRecordImpl.IRecord() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService.1
                @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.IRecord
                public void stopResult(StopCallback.CallbackType callbackType, String str) {
                }

                @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.IRecord
                public void throwException(Throwable th) {
                    startCallback.onException(th);
                }

                @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.IRecord
                public void startResult(StartCallback.CallbackType callbackType, String str) {
                    if (callbackType == StartCallback.CallbackType.SUCCESS) {
                        startCallback.onSucceed();
                    } else {
                        startCallback.onFailed(callbackType, null);
                    }
                    if (((PreEditManager) RecordService.this.getAppContext().getService(PreEditManager.class)).isTargetUser()) {
                        ((PreEditManager) RecordService.this.getAppContext().getService(PreEditManager.class)).stopPreEditTask();
                    }
                }
            }, jOptLong, jSONObject.optInt("frameRate", 29), new MarkArgEntity(z, jSONObject.optInt("locLeft", -1), jSONObject.optInt("locTop", -1)), jSONObject.optString("videoFileName"), recordStateCallback);
            this.mStartRecordCount++;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.RecordService", "st", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("RecordService", e);
            startCallback.onException(e);
        }
    }

    public void trim(String str, JSONObject jSONObject, final TrimCallback trimCallback) throws JSONException, IllegalArgumentException {
        final String realPath;
        final JSONArray jSONArrayOptJSONArray;
        if ("clipVideoForRecorder".equals(str)) {
            String strOptString = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if (TextUtils.isEmpty(strOptString)) {
                trimCallback.onFailed(TrimCallback.CallbackType.ILLEGAL_VIDEO_PATH_PARAM, null);
                return;
            } else {
                realPath = ((PathService) getAppContext().getService(PathService.class)).toRealPath(strOptString);
                jSONArrayOptJSONArray = jSONObject.optJSONArray("ranges");
            }
        } else {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("trimParam");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() >= 1) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0);
                String strOptString2 = jSONObjectOptJSONObject.optString("videoPath");
                if (TextUtils.isEmpty(strOptString2)) {
                    trimCallback.onFailed(TrimCallback.CallbackType.ILLEGAL_VIDEO_PATH_PARAM, null);
                    return;
                } else {
                    realPath = ((PathService) getAppContext().getService(PathService.class)).toRealPath(strOptString2);
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("range");
                }
            } else {
                trimCallback.onFailed(TrimCallback.CallbackType.ILLEGAL_TRIM_PARAM, null);
                return;
            }
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 1) {
            if (((PreEditManager) getAppContext().getService(PreEditManager.class)).isTargetUser() && !((PreEditManager) getAppContext().getService(PreEditManager.class)).isVideoTooLong(realPath)) {
                AppBrandLogger.d("RecordService", O.C("meet condition,execute vesdk clip. srcPath = ", realPath));
                ((PreEditManager) getAppContext().getService(PreEditManager.class)).preEdit(realPath, jSONArrayOptJSONArray, new InterfaceC1793510wfC() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService.3
                    @Override // X.InterfaceC1793510wfC
                    public void onProgress(float f) {
                    }

                    @Override // X.InterfaceC1793510wfC
                    public void onSuccess(String str2, long j) {
                    }

                    @Override // X.InterfaceC1793510wfC
                    public void onFail(int i, String str2) {
                        RecordService.this.clipDirectly(realPath, jSONArrayOptJSONArray, trimCallback);
                    }
                });
                if (((PreEditManager) getAppContext().getService(PreEditManager.class)).isVideoEditing(realPath)) {
                    trimCallback.onSucceed(((PathService) getAppContext().getService(PathService.class)).toSchemePath(((PreEditManager) getAppContext().getService(PreEditManager.class)).getCurOutVideo()), null);
                    return;
                } else {
                    clipDirectly(realPath, jSONArrayOptJSONArray, trimCallback);
                    return;
                }
            }
            clipDirectly(realPath, jSONArrayOptJSONArray, trimCallback);
            return;
        }
        trimCallback.onFailed(TrimCallback.CallbackType.ILLEGAL_RANGE_PARAM, null);
    }
}
