package com.ss.videoarch.strategy.featureCenter.featureType;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.videoarch.strategy.IAppInfoBundle;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.BaseTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.HistoryTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.SessionCacheInfos;
import com.ss.videoarch.strategy.strategy.smartStrategy.PredictShortTimeLeave;
import com.ss.videoarch.strategy.strategy.smartStrategy.TopNHostStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TypePlayFeaturesCollector extends BaseTypeFeaturesCollector {
    public static volatile TypePlayFeaturesCollector sInstance;
    public final Map<String, SessionCacheInfos> mSessionInfoMap = new LinkedHashMap<String, SessionCacheInfos>() { // from class: com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, SessionCacheInfos> entry) {
            if (size() > 20) {
                return true;
            }
            return false;
        }
    };
    public String mLastSessionId = "";
    public JSONObject mDownloadSpeedInfo = new JSONObject();
    public JSONObject mCurCallerInfo = null;
    public ReentrantLock mLock = new ReentrantLock();
    public final int VIDEO = 0;
    public final int AUDIO = 1;
    public final String KEY_FEATURES_BUNDLE = "bundle";
    public ReentrantReadWriteLock mReadWriteLock = new ReentrantReadWriteLock(false);
    public JSONArray mTimerSerialFeaturesList = new JSONArray();
    public JSONObject mHistoryFirstStartTime = new JSONObject();
    public JSONObject mHistoryDuration = null;

    public void setPlaySessionInfo(JSONObject jSONObject) {
    }

    public static TypePlayFeaturesCollector inst() {
        if (sInstance == null) {
            synchronized (TypePlayFeaturesCollector.class) {
                if (sInstance == null) {
                    sInstance = new TypePlayFeaturesCollector();
                }
            }
        }
        return sInstance;
    }

    public TypePlayFeaturesCollector() {
        this.mTypeKey = "TypePlayFeature";
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null) {
            featureConfigInfo.mFeatureTypeName = "TypePlayFeature";
        }
        this.mTimerSerialFeaturesList.put("PLAY-VideoBuffer").put("PLAY-AudioBuffer");
    }

    public void getTimerSerialInfo() {
        for (Map.Entry<String, IAppInfoBundle> entry : LiveStrategyManager.inst().mListenerMap.entrySet()) {
            String key = entry.getKey();
            IAppInfoBundle value = entry.getValue();
            if (value != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    value.getAppInfoForKey("bundle", new JSONObject().put("featuresBundleList", this.mTimerSerialFeaturesList).put("featuresData", jSONObject));
                    jSONObject.put("PLAY-SessionID", key);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypePlayFeaturesCollector", "getTimerSerialInfo", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                setTimerSerialInfo(jSONObject);
            }
        }
    }

    public void setCurCallerInfo(JSONObject jSONObject) {
        this.mLock.lock();
        this.mCurCallerInfo = jSONObject;
        this.mLock.unlock();
    }

    public long harmonicMean(List<Long> list) {
        if (list == null || list.isEmpty()) {
            return 0L;
        }
        Iterator<Long> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            if (jLongValue != 0) {
                j += 1 / jLongValue;
            }
        }
        if (j <= 0) {
            return 0L;
        }
        return list.size() / j;
    }

    public void setTimerSerialInfo(JSONObject jSONObject) {
        SessionCacheInfos sessionCacheInfos;
        long jOptLong;
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("PLAY-SessionID", "");
                if (strOptString.length() == 0) {
                    return;
                }
                synchronized (this.mSessionInfoMap) {
                    if (this.mSessionInfoMap.containsKey(strOptString)) {
                        sessionCacheInfos = this.mSessionInfoMap.get(strOptString);
                    } else {
                        sessionCacheInfos = new SessionCacheInfos();
                        sessionCacheInfos.mSessionId = strOptString;
                    }
                }
                sessionCacheInfos.isValid = true;
                long jOptLong2 = -1;
                if (jSONObject.has("PLAY-VideoBuffer")) {
                    jOptLong = jSONObject.optLong("PLAY-VideoBuffer");
                } else {
                    jOptLong = -1;
                }
                if (jSONObject.has("PLAY-AudioBuffer")) {
                    jOptLong2 = jSONObject.optLong("PLAY-AudioBuffer");
                }
                sessionCacheInfos.mVideoBuffer = jOptLong;
                sessionCacheInfos.mAudioBuffer = jOptLong2;
                sessionCacheInfos.mVideoBufferList.add(Long.valueOf(jOptLong));
                if (sessionCacheInfos.mVideoBufferList.size() > 200) {
                    sessionCacheInfos.mVideoBufferList.remove();
                }
                sessionCacheInfos.mAudioBufferList.add(Long.valueOf(jOptLong2));
                if (sessionCacheInfos.mAudioBufferList.size() > 200) {
                    sessionCacheInfos.mAudioBufferList.remove();
                }
                synchronized (this.mSessionInfoMap) {
                    this.mSessionInfoMap.put(strOptString, sessionCacheInfos);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypePlayFeaturesCollector", "setTimerSerialInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r7.equals("stream_session_vv_id") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r7.equals("is_preview") == false) goto L6;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T getCallerInfo(java.lang.String r7, T r8) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.lock()
            org.json.JSONObject r0 = r6.mCurCallerInfo
            if (r0 == 0) goto L1c
            r7.getClass()
            int r0 = r7.hashCode()
            java.lang.String r4 = "is_preview"
            java.lang.String r5 = "neptuneName"
            java.lang.String r3 = "stream_session_vv_id"
            java.lang.String r2 = "enter_from"
            switch(r0) {
                case -818786127: goto L8e;
                case 855771538: goto L6b;
                case 970568508: goto L29;
                case 1182125491: goto L22;
                default: goto L1c;
            }
        L1c:
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.unlock()
            return r8
        L22:
            boolean r0 = r7.equals(r4)
            if (r0 != 0) goto L4b
            goto L1c
        L29:
            boolean r0 = r7.equals(r5)
            if (r0 == 0) goto L1c
            java.lang.Class r1 = r8.getClass()
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r1 != r0) goto L4b
            org.json.JSONObject r0 = r6.mCurCallerInfo
            boolean r0 = r0.has(r5)
            if (r0 == 0) goto L4b
            org.json.JSONObject r0 = r6.mCurCallerInfo
            java.lang.String r1 = r0.optString(r5)
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.unlock()
            return r1
        L4b:
            java.lang.Class r1 = r8.getClass()
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            if (r1 != r0) goto L72
            org.json.JSONObject r0 = r6.mCurCallerInfo
            boolean r0 = r0.has(r4)
            if (r0 == 0) goto L72
            org.json.JSONObject r0 = r6.mCurCallerInfo
            int r1 = r0.optInt(r4)
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.unlock()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
        L6b:
            boolean r0 = r7.equals(r3)
            if (r0 != 0) goto L72
            goto L1c
        L72:
            java.lang.Class r1 = r8.getClass()
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r1 != r0) goto L95
            org.json.JSONObject r0 = r6.mCurCallerInfo
            boolean r0 = r0.has(r3)
            if (r0 == 0) goto L95
            org.json.JSONObject r0 = r6.mCurCallerInfo
            java.lang.String r1 = r0.optString(r3)
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.unlock()
            return r1
        L8e:
            boolean r0 = r7.equals(r2)
            if (r0 != 0) goto L95
            goto L1c
        L95:
            java.lang.Class r1 = r8.getClass()
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r1 != r0) goto L1c
            org.json.JSONObject r0 = r6.mCurCallerInfo
            boolean r0 = r0.has(r2)
            if (r0 == 0) goto L1c
            org.json.JSONObject r0 = r6.mCurCallerInfo
            java.lang.String r1 = r0.optString(r2)
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.unlock()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector.getCallerInfo(java.lang.String, java.lang.Object):java.lang.Object");
    }

    public void setEventCallBackInfo(int i, JSONObject jSONObject) throws JSONException {
        SessionCacheInfos sessionCacheInfos;
        String strOptString = jSONObject.optString("PLAY-SessionID", "");
        if (strOptString.length() == 0) {
            return;
        }
        synchronized (this.mSessionInfoMap) {
            if (!this.mSessionInfoMap.containsKey(strOptString)) {
                sessionCacheInfos = new SessionCacheInfos();
                sessionCacheInfos.mSessionId = strOptString;
            } else {
                sessionCacheInfos = this.mSessionInfoMap.get(strOptString);
            }
        }
        switch (i) {
            case 60:
                sessionCacheInfos.isValid = true;
                sessionCacheInfos.mStartTs = System.currentTimeMillis();
                break;
            case 61:
                sessionCacheInfos.isValid = true;
                sessionCacheInfos.mFirstFrameVideoBuffer = jSONObject.optInt("PLAY-FirstFrameVideoBuffer");
                sessionCacheInfos.mFirstFrameAudioBuffer = jSONObject.optInt("PLAY-FirstFrameAudioBuffer");
                sessionCacheInfos.mFirstFrameDownloadSpeed = jSONObject.optInt("PLAY-FirstFrameDownloadSpeed");
                sessionCacheInfos.mProtocol = jSONObject.optString("PLAY-Protocol");
                sessionCacheInfos.mFirstFrame = jSONObject.optInt("PLAY-FirstFrame");
                sessionCacheInfos.mSuccess = jSONObject.optInt("PLAY-Success");
                sessionCacheInfos.m302 = jSONObject.optInt("PLAY-302");
                sessionCacheInfos.mConnectCost = jSONObject.optInt("PLAY-ConnectCost");
                sessionCacheInfos.mEnterMethod = jSONObject.optString("PLAY-EnterMethod");
                sessionCacheInfos.mEnterAction = jSONObject.optString("PLAY-EnterAction");
                sessionCacheInfos.mStreamSuffix = jSONObject.optString("PLAY-StreamSuffix");
                sessionCacheInfos.mNeptuneName = jSONObject.optString("PLAY-NeptuneName");
                sessionCacheInfos.mIsPreview = jSONObject.optInt("PLAY-IsPreview");
                sessionCacheInfos.mFPS = (float) jSONObject.optDouble("PLAY-FPS");
                sessionCacheInfos.mBufferDataSeconds = jSONObject.optInt("PLAY-BufferDataSeconds");
                sessionCacheInfos.mDoubleBufferDataSeconds = jSONObject.optInt("PLAY-BufferDataSeconds");
                break;
            case BaseNotice.CREATOR /* 62 */:
                sessionCacheInfos.isValid = true;
                String strOptString2 = jSONObject.optString("event_key");
                if (strOptString2.equals("stall")) {
                    long jOptLong = jSONObject.optLong("PLAY-StallTime");
                    sessionCacheInfos.mStallTime = jOptLong;
                    sessionCacheInfos.mStallTotalTime += jOptLong;
                    sessionCacheInfos.mStallTotalCount++;
                    sessionCacheInfos.mStallSeries.add(Long.valueOf(jOptLong));
                    int i2 = sessionCacheInfos.mDoubleBufferDataSeconds;
                    if (i2 > 0 && i2 < 1500) {
                        sessionCacheInfos.mDoubleBufferDataSeconds = i2 * 2;
                    }
                    if (sessionCacheInfos.mStallSeries.size() > 200) {
                        sessionCacheInfos.mStallSeries.remove();
                        break;
                    }
                } else if (strOptString2.equals("render_stall")) {
                    int iOptInt = jSONObject.optInt("PLAY-StallType");
                    sessionCacheInfos.mStallType = iOptInt;
                    long jOptLong2 = jSONObject.optLong("PLAY-StallTime");
                    if (iOptInt == 0) {
                        sessionCacheInfos.mRenderVideoSeries.add(Long.valueOf(jOptLong2));
                        if (sessionCacheInfos.mRenderVideoSeries.size() > 200) {
                            sessionCacheInfos.mRenderVideoSeries.remove();
                            break;
                        }
                    } else if (iOptInt == 1) {
                        sessionCacheInfos.mRenderAudioSeries.add(Long.valueOf(jOptLong2));
                        if (sessionCacheInfos.mRenderAudioSeries.size() > 200) {
                            sessionCacheInfos.mRenderAudioSeries.remove();
                            break;
                        }
                    }
                }
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                sessionCacheInfos.isValid = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - sessionCacheInfos.mStartTs;
                sessionCacheInfos.mEndTs = System.currentTimeMillis();
                LiveStrategyManager.inst().mLastEndTS = jCurrentTimeMillis;
                sessionCacheInfos.mDuration = jCurrentTimeMillis - sessionCacheInfos.mStartTs;
                PredictShortTimeLeave.inst().saveData(j);
                if (this.mHistoryDuration != null) {
                    int i3 = 9;
                    do {
                        try {
                            this.mHistoryDuration.put(String.valueOf(i3), this.mHistoryDuration.optLong(String.valueOf(i3 - 1), -1L));
                            i3--;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypePlayFeaturesCollector", "setEventCallBackInfo", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } while (i3 > 0);
                    this.mHistoryDuration.put(String.valueOf(0), j);
                }
                this.mLastSessionId = strOptString;
                String strOptString3 = jSONObject.optString("domain");
                sessionCacheInfos.mRetryTotalCount = jSONObject.optInt("retryTotalCount");
                sessionCacheInfos.mDomain = strOptString3;
                sessionCacheInfos.mStopTimestamp = System.currentTimeMillis();
                int netWorkType = getNetWorkType(jSONObject.optString("nqeInfo"));
                long jOptLong3 = jSONObject.optLong("firstFrameDownloadSpeed");
                if (LSSettings.inst().mPersistenceConfigInfo.mEnable == 1 && LSSettings.inst().mPersistenceConfigInfo.mHisTableEnable == 1) {
                    sessionCacheInfos.mPlayTime = jSONObject.optLong("playTime");
                    sessionCacheInfos.mNetwork = String.valueOf(netWorkType);
                    sessionCacheInfos.mDownloadSpeed = jOptLong3;
                    sessionCacheInfos.mUpdate = BaseTableOperate.getCurrentTimeFormat();
                    HistoryTableOperate.mSessionCacheInfosMap.put(strOptString, sessionCacheInfos);
                    if (HistoryTableOperate.mSessionCacheInfosMap.size() == LSSettings.inst().mPersistenceConfigInfo.mHisTableUpdateLimit) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Map.Entry<String, SessionCacheInfos>> it = HistoryTableOperate.mSessionCacheInfosMap.entrySet().iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().getValue());
                        }
                        HistoryTableOperate.replaceAllRecord(arrayList);
                        HistoryTableOperate.clearCacheData();
                        TopNHostStrategy.inst().clearMDBHostCacheInfos();
                    } else {
                        HistoryTableOperate.addSPData(sessionCacheInfos);
                        TopNHostStrategy.inst().addDomainUsedCount(strOptString3, 1);
                    }
                }
                if (LSSettings.inst().mEnableDataWarehouse == 1 && LSSettings.inst().mEnableMgrTopN == 1) {
                    TopNHostStrategy.inst().addDomainUsedCount(strOptString3, 1);
                }
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableBandWidthAvg == 1) {
                    JSONObject jSONObject2 = this.mDownloadSpeedInfo;
                    if (jSONObject2 != null && jSONObject2.has(String.valueOf(netWorkType))) {
                        jOptLong3 = (this.mDownloadSpeedInfo.optLong(String.valueOf(netWorkType)) + jOptLong3) / 2;
                    }
                } else {
                    JSONObject jSONObject3 = this.mDownloadSpeedInfo;
                    if (jSONObject3 != null && jSONObject3.has(String.valueOf(netWorkType)) && this.mDownloadSpeedInfo.optLong(String.valueOf(netWorkType)) >= jOptLong3) {
                        return;
                    }
                }
                try {
                    JSONObject jSONObject4 = this.mDownloadSpeedInfo;
                    if (jSONObject4 != null) {
                        jSONObject4.put(String.valueOf(netWorkType), jOptLong3);
                        break;
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.vid8.str.featureCenter.featureType.TypePlayFeaturesCollector", "setEventCallBackInfo", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    break;
                }
                break;
            default:
                if (sessionCacheInfos != null) {
                    if (!sessionCacheInfos.isValid) {
                        synchronized (this.mSessionInfoMap) {
                            this.mSessionInfoMap.remove(strOptString);
                        }
                        break;
                    }
                } else {
                    return;
                }
                break;
        }
        if (sessionCacheInfos.isValid) {
            synchronized (this.mSessionInfoMap) {
                this.mSessionInfoMap.put(strOptString, sessionCacheInfos);
            }
        }
    }

    @Override // com.ss.videoarch.strategy.featureCenter.featureType.BaseTypeFeaturesCollector
    public JSONObject fillInputRTFeatures(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = this.mCurCallerInfo;
        if (jSONObject3 != null) {
            String strOptString = jSONObject3.optString("stream_session_vv_id", "");
            if (strOptString.length() != 0) {
                try {
                    JSONObject jSONObjectPut = new JSONObject().put("featuresBundleList", jSONArray).put("featuresData", jSONObject);
                    IAppInfoBundle iAppInfoBundle = LiveStrategyManager.inst().mListenerMap.get(strOptString);
                    if (iAppInfoBundle != null) {
                        iAppInfoBundle.getAppInfoForKey("bundle", jSONObjectPut);
                        return jSONObject;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypePlayFeaturesCollector", "fillInputRTFeatures", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b9 A[Catch: Exception -> 0x02be, TRY_LEAVE, TryCatch #10 {Exception -> 0x02be, blocks: (B:148:0x0298, B:150:0x02aa, B:152:0x02b0, B:153:0x02b9), top: B:266:0x0298, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ef A[Catch: Exception -> 0x02f4, TRY_LEAVE, TryCatch #7 {Exception -> 0x02f4, blocks: (B:162:0x02e2, B:163:0x02ef), top: B:260:0x02e2, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x031d A[Catch: JSONException -> 0x049a, TryCatch #4 {JSONException -> 0x049a, blocks: (B:171:0x0316, B:173:0x031d, B:174:0x032c, B:176:0x0332, B:179:0x0346, B:165:0x02f5, B:194:0x03a2, B:186:0x0373, B:72:0x0156, B:83:0x019b, B:82:0x0196, B:103:0x01e8, B:124:0x023b, B:79:0x017a, B:65:0x012e, B:67:0x0136, B:69:0x0143, B:70:0x0150, B:162:0x02e2, B:163:0x02ef, B:183:0x0360, B:184:0x036b, B:100:0x01d3, B:101:0x01e0, B:177:0x0340, B:191:0x038f, B:192:0x039c), top: B:256:0x0316, inners: #2, #6, #7, #8, #17, #19, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x036b A[Catch: Exception -> 0x0372, TRY_LEAVE, TryCatch #8 {Exception -> 0x0372, blocks: (B:183:0x0360, B:184:0x036b), top: B:262:0x0360, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039c A[Catch: Exception -> 0x03a1, TRY_LEAVE, TryCatch #22 {Exception -> 0x03a1, blocks: (B:191:0x038f, B:192:0x039c), top: B:286:0x038f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x041c A[Catch: Exception -> 0x0428, all -> 0x0444, LOOP:2: B:212:0x041a->B:213:0x041c, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0444, blocks: (B:206:0x0408, B:215:0x0429, B:213:0x041c), top: B:248:0x0408 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0360 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x045a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x038f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
    @Override // com.ss.videoarch.strategy.featureCenter.featureType.BaseTypeFeaturesCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject fillInputFeatures(org.json.JSONObject r25, org.json.JSONArray r26, java.lang.String r27, java.lang.String r28, org.json.JSONObject r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector.fillInputFeatures(org.json.JSONObject, org.json.JSONArray, java.lang.String, java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }
}
