package com.bytedance.sdk.openadsdk.playable;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class PlayablePlugin {
    public final String JS_EVENT_SEND_LYNX_CHECK_PING;
    public final String JS_EVENT_SEND_PERMISSION_CALLBACK;
    public final String REPORT_EVENT_ANALYZE_SUMMARY;
    public final String REPORT_EVENT_GLOBAL_VIEWABLE;
    public final String REPORT_EVENT_PERMISSION_DIALOG_CANCEL;
    public final String REPORT_EVENT_PERMISSION_DIALOG_SETTING;
    public final String REPORT_EVENT_SCREEN_BLANK;
    public String aweme_id;
    public String card_session;
    public int card_viewable_false;
    public int card_viewable_true;
    public CrashMonitor crashMonitor;
    public float density;
    public boolean firstLoadJS;
    public boolean firstLoadVideo;
    public boolean isCheckHardware;
    public boolean isDebug;
    public long load_main_scenc_duration;
    public ActionProxy mActionProxy;
    public JSONObject mAdInfo;
    public String mAppName;
    public String mAppVersion;
    public Runnable mCheckJSRunnable;
    public Runnable mCheckLynxJSRunnable;
    public Runnable mContainerRunnable;
    public long mContainerTimeOut;
    public Context mContext;
    public long mCustomerClickEnd;
    public JSONObject mCustomerClickParams;
    public Runnable mCustomerClickRunnable;
    public long mCustomerClickStart;
    public String mDeviceId;
    public boolean mFirstInvisible;
    public String mFullUrl;
    public String mGeckoChannel;
    public String mGeckoKey;
    public boolean mGlobalCheckJS;
    public boolean mGlobalTimeOutSwitch;
    public final Handler mHandler;
    public boolean mHasClear;
    public long mHtmlLoadFinishTime;
    public long mHtmlLoadStartTime;
    public int mHtmlResRequestHitLocalTimes;
    public int mHtmlResRequestTimes;
    public Set<String> mIgnorePlayableBridge;
    public String mInnerAppName;
    public int mIsCrashOrFinish;
    public boolean mIsMute;
    public boolean mIsPlayableFinish;
    public boolean mIsPreRender;
    public boolean mIsPreload;
    public int mIsReplayCount;
    public JsEventProxy mJsEventProxy;
    public long mLastViewableTrueTime;
    public ViewTreeObserver.OnGlobalLayoutListener mLayoutListener;
    public int mLoadStatus;
    public String mLynxUrl;
    public String mLynxVersion;
    public View mLynxView;
    public String mMiniGameLiteID;
    public String mMiniGameLiteSchema;
    public Map<String, String> mMoreAppInfo;
    public boolean mOnlyOnceFaild;
    public long mPageShowTime;
    public boolean mPlayableClick;
    public String mPlayableCurrentSection;
    public int mPlayableEnterFrom;
    public String mPlayableFullUrl;
    public PlayableJsBridge mPlayableJsBridge;
    public int mPlayableSequence;
    public JSONObject mPlayableStyle;
    public long mRenderDuration;
    public Runnable mSDKRunnable;
    public long mSDKTimeOut;
    public SceneType mSceneType;
    public boolean mScreenBlank;
    public int mScreenHeight;
    public int mScreenWidth;
    public String mSessionId;
    public int mStuckTimeOut;
    public String mTag;
    public final Handler mTimerHandler;
    public int mType;
    public String mUrl;
    public long mUserPlayDuration;
    public int mViewHeight;
    public WeakReference<View> mViewRef;
    public JSONObject mViewSize;
    public int mViewWidth;
    public boolean mViewable;
    public int mVisibleHeight;
    public int mVisibleMarginLeft;
    public int mVisibleMarginTop;
    public int mVisibleWidth;
    public WebView mWebView;
    public int mWebViewHeight;
    public int mWebViewMarginLeft;
    public int mWebViewMarginTop;
    public int mWebViewWidth;
    public String network_type;
    public int playable_background_type;
    public int playable_left;
    public List<JSONObject> pointList;
    public int retry_count;
    public float safeAreaBottomHeight;
    public float safeAreaTopHeight;
    public long startCrashCheckTime;
    public long user_perception_start;
    public String video_session;

    public enum SceneType {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    /* renamed from: com_bytedance_sdk_openadsdk_playable_PlayablePlugin_-135049066_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m632xf8a0efa3(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-135049066);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    /* renamed from: com_bytedance_sdk_openadsdk_playable_PlayablePlugin_-146938506_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m633xc844a981(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-146938506);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public void enterEndScene() {
        this.mIsPlayableFinish = true;
    }

    public String loadJS() {
        return "function playable_callJS(){return \"Android调用了JS的callJS方法\";}";
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public PlayablePlugin sendCameraResult() {
        return this;
    }

    public ActionProxy getActionProxy() {
        return this.mActionProxy;
    }

    public JSONObject getAdInfo() {
        return this.mAdInfo;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public Context getContext() {
        return this.mContext;
    }

    public CrashMonitor getCrashMonitor() {
        return this.crashMonitor;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getInnerAppName() {
        return this.mInnerAppName;
    }

    public boolean getIsMute() {
        return this.mIsMute;
    }

    public boolean getIsPlayableFinish() {
        return this.mIsPlayableFinish;
    }

    public String getMiniGameLiteID() {
        return this.mMiniGameLiteID;
    }

    public String getMiniGameLiteSchema() {
        return this.mMiniGameLiteSchema;
    }

    public Map<String, String> getMoreAppInfo() {
        return this.mMoreAppInfo;
    }

    public String getPlayableCurrentSection() {
        return this.mPlayableCurrentSection;
    }

    public int getPlayableSequence() {
        return this.mPlayableSequence;
    }

    public JSONObject getPlayableStyle() {
        return this.mPlayableStyle;
    }

    public int getReplayCount() {
        return this.mIsReplayCount;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public String getSessionId() {
        return this.mSessionId;
    }

    public boolean getViewable() {
        return this.mViewable;
    }

    public int getWebLoadStatus() {
        return this.mLoadStatus;
    }

    public PlayablePlugin(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, SceneType sceneType, boolean z) {
        this.JS_EVENT_SEND_LYNX_CHECK_PING = "playable_stuck_check_ping";
        this.JS_EVENT_SEND_PERMISSION_CALLBACK = "playable_apply_media_permission_callback";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayablePlugin_<init>_mHandler");
        this.mHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PlayablePlugin_<init>_mTimerHandler");
        this.mTimerHandler = transmitHandler2;
        this.firstLoadJS = true;
        this.isCheckHardware = true;
        this.firstLoadVideo = true;
        this.REPORT_EVENT_GLOBAL_VIEWABLE = "PL_sdk_playable_global_viewable";
        this.REPORT_EVENT_SCREEN_BLANK = "PL_sdk_page_screen_blank";
        this.REPORT_EVENT_ANALYZE_SUMMARY = "PL_sdk_playable_destroy_analyze_summary";
        this.REPORT_EVENT_PERMISSION_DIALOG_CANCEL = "PL_sdk_playable_hardware_dialog_cancel";
        this.REPORT_EVENT_PERMISSION_DIALOG_SETTING = "PL_sdk_playable_hardware_dialog_setting";
        this.mIgnorePlayableBridge = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.mSessionId = null;
        this.mTag = "embeded_ad";
        this.mGlobalTimeOutSwitch = true;
        this.mOnlyOnceFaild = true;
        this.mGlobalCheckJS = true;
        this.mScreenBlank = false;
        this.mLynxVersion = "";
        this.mContainerTimeOut = 10L;
        this.mSDKTimeOut = 10L;
        this.mStuckTimeOut = 700;
        this.mUserPlayDuration = 0L;
        this.mRenderDuration = 0L;
        this.mLastViewableTrueTime = -1L;
        this.mPageShowTime = -1L;
        this.mHtmlLoadStartTime = -1L;
        this.mHtmlLoadFinishTime = -1L;
        this.user_perception_start = -1L;
        this.startCrashCheckTime = -1L;
        this.load_main_scenc_duration = -1L;
        this.card_session = "";
        this.video_session = "";
        this.network_type = "";
        this.aweme_id = "";
        this.mHtmlResRequestTimes = 0;
        this.mHtmlResRequestHitLocalTimes = 0;
        this.mIsPreload = false;
        this.mIsReplayCount = 0;
        this.mIsCrashOrFinish = -1;
        this.retry_count = 0;
        this.mPlayableEnterFrom = 0;
        this.mPlayableSequence = 0;
        this.mPlayableCurrentSection = null;
        this.mIsPlayableFinish = false;
        this.playable_left = 0;
        this.playable_background_type = 0;
        this.card_viewable_true = 0;
        this.card_viewable_false = 0;
        this.mCustomerClickStart = 0L;
        this.mCustomerClickEnd = 0L;
        this.mType = -2;
        this.mLoadStatus = 0;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mViewSize = new JSONObject();
        this.mMoreAppInfo = new HashMap();
        this.mAdInfo = new JSONObject();
        this.mPlayableFullUrl = "";
        this.safeAreaTopHeight = 0.0f;
        this.safeAreaBottomHeight = 0.0f;
        this.mFirstInvisible = false;
        this.isDebug = false;
        this.mHasClear = false;
        this.pointList = new ArrayList();
        this.mLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = PlayablePlugin.this.mViewRef.get();
                    if (view == null) {
                        return;
                    }
                    PlayablePlugin.this.resetViewDataJsonByView(view);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.mType = 0;
        this.mSceneType = sceneType;
        this.mWebView = webView;
        PlayableWebSettings.set(webView);
        if (!z) {
            setViewForScreenSize(webView);
        }
        init(context, jsEventProxy, actionProxy);
    }

    public Set<String> getJsbFunctions() {
        return this.mPlayableJsBridge.getFunctions();
    }

    public void longPressPanel() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.longPressPanel();
        }
    }

    public void playableTransformModuleHighlight() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableTransformModuleHighlight();
        }
    }

    public void realPlayStart() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableRealPlayStart();
        }
    }

    public void sendReward() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onSendReward();
        }
    }

    public void playFinish() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playablePlayFinish();
        }
        this.mIsCrashOrFinish = 2;
    }

    public void reportRenderStart() {
        this.mRenderDuration = System.currentTimeMillis();
        reportEvent("PL_sdk_render_start", null);
    }

    public String getNetType() {
        ActionProxy actionProxy;
        if (TextUtils.isEmpty(this.network_type) && (actionProxy = this.mActionProxy) != null) {
            this.network_type = actionProxy.getNetType().toString();
        }
        return this.network_type;
    }

    public JSONObject getViewSize() {
        if (this.mViewSize.isNull("width")) {
            View view = this.mViewRef.get();
            if (view == null) {
                return this.mViewSize;
            }
            resetViewDataJsonByView(view);
        }
        return this.mViewSize;
    }

    public long getViewableDuration() {
        if (this.mViewable) {
            return this.mUserPlayDuration + (System.currentTimeMillis() - this.mLastViewableTrueTime);
        }
        return this.mUserPlayDuration;
    }

    public void resetSize() {
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.density = 0.0f;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mWebViewMarginTop = 0;
        this.mWebViewMarginLeft = 0;
        this.mWebViewWidth = 0;
        this.mWebViewHeight = 0;
        this.mVisibleMarginTop = 0;
        this.mVisibleMarginLeft = 0;
        this.mVisibleWidth = 0;
        this.mVisibleHeight = 0;
    }

    public PlayablePlugin sendViewPortChange() {
        try {
            sendJsEvent("viewport_change", getViewport());
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "sendViewPortChange", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "sendViewPortChange error", th);
            return this;
        }
    }

    public void transfromModuleChangeColor() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            if (this.mSceneType == SceneType.FEED_AWEME) {
                int i = this.mIsCrashOrFinish;
                if (i != 0 && i != 1) {
                    actionProxy.playableTransformModuleChangeColor();
                    return;
                }
                return;
            }
            actionProxy.playableTransformModuleChangeColor();
        }
    }

    public void transfromModuleShow() {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            if (this.mSceneType == SceneType.FEED_AWEME) {
                int i = this.mIsCrashOrFinish;
                if (i != 0 && i != 1) {
                    actionProxy.playableTransformModuleShow();
                    return;
                }
                return;
            }
            actionProxy.playableTransformModuleShow();
        }
    }

    public void updateLynJSCheck() {
        CrashMonitor crashMonitor;
        this.mCustomerClickEnd = System.currentTimeMillis();
        int i = this.mType;
        if ((i == 1 || i == 2) && (crashMonitor = this.crashMonitor) != null) {
            crashMonitor.updateTimer(System.currentTimeMillis());
        }
    }

    private void H5orLynxCrashMonitor() {
        Runnable runnable;
        this.crashMonitor.updateTimer(System.currentTimeMillis());
        Handler handler = this.mTimerHandler;
        if (handler != null) {
            int i = this.mType;
            if (i == 0) {
                Runnable runnable2 = this.mCheckJSRunnable;
                if (runnable2 != null) {
                    handler.post(runnable2);
                }
            } else if ((i == 1 || i == 2) && (runnable = this.mCheckLynxJSRunnable) != null) {
                handler.post(runnable);
            }
            this.crashMonitor.monitorPageCrashed(LivePhotoEditExperiments.DEFAULT);
        }
    }

    private void initCheckRunnable() {
        this.crashMonitor = new CrashMonitor(this, this.mStuckTimeOut);
        this.mContainerRunnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PlayablePlugin playablePlugin = PlayablePlugin.this;
                if (playablePlugin.mOnlyOnceFaild) {
                    playablePlugin.mOnlyOnceFaild = false;
                    QmiHandler.removeCallbacks2(playablePlugin.mHandler, playablePlugin.mSDKRunnable);
                    PlayablePlugin.this.reportGlobalFaild(2, "容器加载超时");
                }
            }
        };
        this.mSDKRunnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PlayablePlugin playablePlugin = PlayablePlugin.this;
                if (playablePlugin.mOnlyOnceFaild) {
                    playablePlugin.mOnlyOnceFaild = false;
                    QmiHandler.removeCallbacks2(playablePlugin.mHandler, playablePlugin.mContainerRunnable);
                    PlayablePlugin.this.reportGlobalFaild(3, "JSSDK加载超时");
                }
            }
        };
        this.mCheckJSRunnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" ====定时任务=== ");
                sb.append(System.currentTimeMillis());
                PlayableLog.d("mCheckJSRunnable", StringBuilderCache.release(sb));
                WebView webView = PlayablePlugin.this.mWebView;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.4.1
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str) {
                            CrashMonitor crashMonitor = PlayablePlugin.this.crashMonitor;
                            if (crashMonitor != null) {
                                crashMonitor.updateTimer(System.currentTimeMillis());
                            }
                        }
                    });
                }
                Handler handler = PlayablePlugin.this.mTimerHandler;
                if (handler != null) {
                    handler.postDelayed(this, 500L);
                }
            }
        };
        this.mCheckLynxJSRunnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" ====Lynx检测定时任务=== ");
                sb.append(System.currentTimeMillis());
                PlayableLog.d("mCheckJSRunnable", StringBuilderCache.release(sb));
                PlayablePlugin.this.sendJsEvent("playable_stuck_check_ping", new JSONObject());
                Handler handler = PlayablePlugin.this.mTimerHandler;
                if (handler != null) {
                    handler.postDelayed(this, 500L);
                }
            }
        };
        this.mCustomerClickRunnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PlayablePlugin playablePlugin = PlayablePlugin.this;
                long j = playablePlugin.mCustomerClickEnd;
                if (j > 0) {
                    if (j - playablePlugin.mCustomerClickStart <= playablePlugin.mStuckTimeOut) {
                        playablePlugin.startCrashCheck();
                        PlayablePlugin playablePlugin2 = PlayablePlugin.this;
                        playablePlugin2.mCustomerClickStart = 0L;
                        playablePlugin2.mCustomerClickEnd = 0L;
                        return;
                    }
                    playablePlugin.reportPageStuck(1, "点击热区卡死");
                    return;
                }
                playablePlugin.reportPageStuck(1, "点击热区卡死");
            }
        };
    }

    private boolean isPlayableUrl() {
        String str = this.mUrl;
        if (str != null) {
            if (str.contains("/union-fe/playable/") || this.mUrl.contains("/union-fe-sg/playable/") || this.mUrl.contains("/union-fe-i18n/playable/")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Intent dispatchTakePictureIntent() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File fileCreateImageFile = PlayableHub.createImageFile();
        if (fileCreateImageFile == null) {
            return null;
        }
        Context context = this.mContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mContext.getPackageName());
        sb.append(".playable.fileProvider");
        intent.putExtra("output", FileProvider.getUriForFile(context, StringBuilderCache.release(sb), fileCreateImageFile));
        return intent;
    }

    public JSONObject getCameraPermission() {
        try {
            boolean zCheckCameraPermission = PlayableHub.checkCameraPermission(this.mContext, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zCheckCameraPermission);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "getCameraPermission", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public Set<String> getJsbFunctionsWithIgnore() {
        Set<String> functions = this.mPlayableJsBridge.getFunctions();
        Set<String> set = this.mIgnorePlayableBridge;
        if (set != null && set.size() > 0) {
            HashSet hashSet = new HashSet();
            for (String str : functions) {
                if (!this.mIgnorePlayableBridge.contains(str)) {
                    hashSet.add(str);
                }
            }
            return hashSet;
        }
        return functions;
    }

    public JSONObject getPlayableClickStatus() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.mPlayableClick);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "getPlayableClickStatus", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public JSONObject getRecordAudioPermission() {
        try {
            boolean zCheckCameraPermission = PlayableHub.checkCameraPermission(this.mContext, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zCheckCameraPermission);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "getRecordAudioPermission", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void onDestroy() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_leave_count", this.card_viewable_false);
            jSONObject.put("playable_back_count", this.card_viewable_true);
            long j = this.load_main_scenc_duration;
            if (j <= 0) {
                jSONObject.put("playable_last_render_duration", 0);
            } else {
                jSONObject.put("playable_last_render_duration", j);
            }
            reportEvent("PL_sdk_playable_destroy_analyze_summary", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "odes", "org/json/JSONException", ProfileManager.VERSION);
        }
        resetAll();
    }

    public void pickError() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append("");
        sendPickPhoto(1, false, StringBuilderCache.release(sb), null, 4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "选择资源不支持,请重新选择", 0));
    }

    public void playableSendReplay() {
        this.mIsReplayCount++;
        this.mIsPlayableFinish = false;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_replay_count", this.mIsReplayCount);
            sendJsEvent("playable_send_replay", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "playableSendReplay", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "playableSendReplay error", th);
        }
        startCrashCheck();
    }

    public void reportRenderFinish() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.mRenderDuration <= 0) {
                jSONObject.put("playable_render_duration", 0);
            } else {
                jSONObject.put("playable_render_duration", System.currentTimeMillis() - this.mRenderDuration);
                this.mRenderDuration = 0L;
            }
            reportEvent("PL_sdk_render_finish", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportRenderFinish", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void stopCrashCheck() {
        try {
            CrashMonitor crashMonitor = this.crashMonitor;
            if (crashMonitor != null) {
                crashMonitor.cancel();
            }
            Handler handler = this.mTimerHandler;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "stopCrashCheck", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.d("Playable_CrashMonitor", "暂停卡顿检测发生crash -- " + th);
        }
    }

    public void userPerceptionStart() throws JSONException {
        this.user_perception_start = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_user_first_wait", this.firstLoadVideo);
            reportEvent("PL_sdk_user_perception_start", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "userPerceptionStart", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.firstLoadVideo) {
            this.firstLoadVideo = false;
        }
    }

    private void spendCid() {
        String str;
        if (this.mAdInfo == null || (str = this.mUrl) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.mAdInfo.optString("cid");
        if (!TextUtils.isEmpty(strOptString)) {
            String host = Uri.parse(this.mUrl).getHost();
            if (TextUtils.isEmpty(host)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mUrl);
                sb.append("/cid_");
                sb.append(strOptString);
                this.mUrl = StringBuilderCache.release(sb);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(host);
            sb2.append("/cid_");
            sb2.append(strOptString);
            this.mUrl = this.mUrl.replace(host, StringBuilderCache.release(sb2));
        }
    }

    public void firstFrameShow() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.user_perception_start <= 0) {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.user_perception_start);
            }
            if (this.mHtmlLoadStartTime <= 0) {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.mHtmlLoadStartTime);
            }
            reportEvent("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "firstFrameShow", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public JSONObject getExternalStorage() {
        boolean zCheckCameraPermission;
        boolean zCheckCameraPermission2;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                zCheckCameraPermission = PlayableHub.checkCameraPermission(this.mContext, "android.permission.READ_MEDIA_IMAGES");
                zCheckCameraPermission2 = true;
            } else {
                zCheckCameraPermission = PlayableHub.checkCameraPermission(this.mContext, "android.permission.READ_EXTERNAL_STORAGE");
                zCheckCameraPermission2 = PlayableHub.checkCameraPermission(this.mContext, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zCheckCameraPermission);
            jSONObject.put("isHasWrite", zCheckCameraPermission2);
            if (!zCheckCameraPermission || !zCheckCameraPermission2) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "getExternalStorage", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject getViewport() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.density);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.mScreenWidth);
            jSONObject2.put("height", this.mScreenHeight);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.mWebViewMarginLeft);
            jSONObject3.put("y", this.mWebViewMarginTop);
            jSONObject3.put("width", this.mWebViewWidth);
            jSONObject3.put("height", this.mWebViewHeight);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.mVisibleMarginLeft);
            jSONObject4.put("y", this.mVisibleMarginTop);
            jSONObject4.put("width", this.mVisibleWidth);
            jSONObject4.put("height", this.mVisibleHeight);
            jSONObject.put("visible", jSONObject4);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "getViewport", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "getViewport error", th);
            return jSONObject;
        }
    }

    public void jsLoadFinish() throws JSONException {
        QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSDKRunnable);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.mHtmlLoadStartTime <= 0) {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.mHtmlLoadStartTime);
            }
            reportEvent("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "jsLoadFinish", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.jssdkLoadFinish();
        }
    }

    public void loadMainScene() throws JSONException {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableLoadMainScene(true);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.user_perception_start <= 0) {
                jSONObject.put("playable_material_interactable_duration", 0L);
            } else {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.user_perception_start);
            }
            if (this.mHtmlLoadStartTime <= 0) {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.mHtmlLoadStartTime;
                this.load_main_scenc_duration = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            }
            reportEvent("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "loadMainScene", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public JSONObject playableInfo() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.mSceneType.ordinal());
            jSONObject.put("safe_area_top_height", this.safeAreaTopHeight);
            jSONObject.put("safe_area_bottom_height", this.safeAreaBottomHeight);
            jSONObject.put("playable_enter_from", this.mPlayableEnterFrom);
            jSONObject.put("playable_retry_count", this.retry_count);
            jSONObject.put("playable_card_session", this.card_session);
            jSONObject.put("playable_video_session", this.video_session);
            jSONObject.put("playable_network_type", getNetType());
            jSONObject.put("aweme_id", this.aweme_id);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "playableInfo", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public void resetAll() {
        clear();
        this.mSessionId = UUID.randomUUID().toString();
        this.mTag = "embeded_ad";
        this.mGlobalTimeOutSwitch = true;
        this.mOnlyOnceFaild = true;
        this.firstLoadJS = true;
        this.mUserPlayDuration = 0L;
        this.mRenderDuration = 0L;
        this.mLastViewableTrueTime = -1L;
        this.mPageShowTime = -1L;
        this.mViewable = false;
        this.mHtmlLoadStartTime = -1L;
        this.mHtmlLoadFinishTime = -1L;
        this.load_main_scenc_duration = -1L;
        this.user_perception_start = -1L;
        this.mHtmlResRequestTimes = 0;
        this.mHtmlResRequestHitLocalTimes = 0;
        this.mFullUrl = null;
        this.mLynxUrl = null;
        this.mHasClear = false;
        this.mIsReplayCount = 0;
        this.mIsPreload = false;
        this.mIsCrashOrFinish = -1;
        this.retry_count = 0;
        this.mCustomerClickStart = 0L;
        this.mCustomerClickEnd = 0L;
        this.mPlayableSequence = 0;
        this.mPlayableCurrentSection = null;
        this.mIsPlayableFinish = false;
        this.mFirstInvisible = false;
    }

    public void startCrashCheck() {
        if (!this.mGlobalCheckJS) {
            return;
        }
        this.startCrashCheckTime = System.currentTimeMillis();
        if (this.mSceneType == SceneType.FEED_AWEME) {
            if (this.mViewable && this.mLoadStatus == 3) {
                CrashMonitor crashMonitor = this.crashMonitor;
                if (crashMonitor != null && crashMonitor.isShutdown()) {
                    H5orLynxCrashMonitor();
                    return;
                } else {
                    if (this.crashMonitor != null) {
                        return;
                    }
                    this.crashMonitor = new CrashMonitor(this, this.mStuckTimeOut);
                    H5orLynxCrashMonitor();
                    return;
                }
            }
            return;
        }
        if (!this.mViewable || this.mLoadStatus != 2) {
            return;
        }
        CrashMonitor crashMonitor2 = this.crashMonitor;
        if (crashMonitor2 != null && crashMonitor2.isShutdown()) {
            H5orLynxCrashMonitor();
        } else {
            if (this.crashMonitor != null) {
                return;
            }
            this.crashMonitor = new CrashMonitor(this, this.mStuckTimeOut);
            H5orLynxCrashMonitor();
        }
    }

    public void clear() {
        if (this.mHasClear) {
            return;
        }
        this.mHasClear = true;
        this.mRenderDuration = 0L;
        this.isCheckHardware = true;
        resetSize();
        try {
            View view = this.mViewRef.get();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this.mLayoutListener);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "cle", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            this.mPlayableJsBridge.onDestroy();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.pla5.PlayablePlugin", "cle", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            CrashMonitor crashMonitor = this.crashMonitor;
            if (crashMonitor != null) {
                crashMonitor.cancel();
                this.crashMonitor = null;
            }
            Handler handler = this.mTimerHandler;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.sd.openadsdk.pla5.PlayablePlugin", "cle", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("发生crash -- ");
            sb.append(th3);
            PlayableLog.d("Playable_CrashMonitor", StringBuilderCache.release(sb));
        }
        try {
            if (!TextUtils.isEmpty(this.mUrl)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.mHtmlResRequestTimes);
                jSONObject.put("playable_hit_times", this.mHtmlResRequestHitLocalTimes);
                int i = this.mHtmlResRequestTimes;
                if (i <= 0) {
                    jSONObject.put("playable_hit_ratio", 0);
                } else {
                    jSONObject.put("playable_hit_ratio", this.mHtmlResRequestHitLocalTimes / (i * 1.0d));
                }
                reportEvent("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.sd.openadsdk.pla5.PlayablePlugin", "cle", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            if (!TextUtils.isEmpty(this.mUrl)) {
                if (this.mLastViewableTrueTime != -1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastViewableTrueTime;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("playable show time +");
                    sb2.append(jCurrentTimeMillis);
                    PlayableLog.d("PlayablePlugin", StringBuilderCache.release(sb2));
                    this.mUserPlayDuration += jCurrentTimeMillis;
                    this.mLastViewableTrueTime = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.mUserPlayDuration);
                reportEvent("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.sd.openadsdk.pla5.PlayablePlugin", "cle", "java/lang/Throwable", ProfileManager.VERSION);
        }
        QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSDKRunnable);
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
    }

    public PlayablePlugin checkScreenBlank(boolean z) {
        this.mScreenBlank = z;
        return this;
    }

    public PlayablePlugin setAdInfo(JSONObject jSONObject) {
        this.mAdInfo = jSONObject;
        return this;
    }

    public PlayablePlugin setAppName(String str) {
        this.mAppName = str;
        return this;
    }

    public PlayablePlugin setAppVersion(String str) {
        this.mAppVersion = str;
        return this;
    }

    public void setAwemeID(String str) {
        this.aweme_id = str;
    }

    public PlayablePlugin setBackgroundType(int i) {
        this.playable_background_type = i;
        return this;
    }

    public void setCardSession(String str) {
        this.card_session = str;
    }

    public PlayablePlugin setDensity(float f) {
        this.density = f;
        return this;
    }

    public PlayablePlugin setDeviceId(String str) {
        this.mDeviceId = str;
        return this;
    }

    public PlayablePlugin setEnterFrom(int i) {
        this.mPlayableEnterFrom = i;
        return this;
    }

    public PlayablePlugin setGeckoChannel(String str) {
        this.mGeckoChannel = str;
        return this;
    }

    public PlayablePlugin setGeckoKey(String str) {
        this.mGeckoKey = str;
        return this;
    }

    public PlayablePlugin setGlobalCheckJS(boolean z) {
        this.mGlobalCheckJS = z;
        return this;
    }

    public PlayablePlugin setInnerAppName(String str) {
        this.mInnerAppName = str;
        return this;
    }

    public PlayablePlugin setIsDebug(boolean z) {
        this.isDebug = z;
        return this;
    }

    public PlayablePlugin setIsPreRender(boolean z) {
        this.mIsPreRender = z;
        return this;
    }

    public PlayablePlugin setLynxVersion(String str) {
        this.mLynxVersion = str;
        return this;
    }

    public PlayablePlugin setMGLID(String str) {
        this.mMiniGameLiteID = str;
        return this;
    }

    public PlayablePlugin setMGLSchema(String str) {
        this.mMiniGameLiteSchema = str;
        return this;
    }

    public PlayablePlugin setRetryCount(int i) {
        this.retry_count = i;
        return this;
    }

    public PlayablePlugin setSceneType(SceneType sceneType) {
        this.mSceneType = sceneType;
        return this;
    }

    public PlayablePlugin setScreenHeight(int i) {
        this.mScreenHeight = i;
        return this;
    }

    public PlayablePlugin setScreenWidth(int i) {
        this.mScreenWidth = i;
        return this;
    }

    public PlayablePlugin setTag(String str) {
        this.mTag = str;
        return this;
    }

    public PlayablePlugin setType(int i) {
        this.mType = i;
        return this;
    }

    public void setVideoSession(String str) {
        this.video_session = str;
    }

    public PlayablePlugin setVisibleHeight(int i) {
        this.mVisibleHeight = i;
        return this;
    }

    public PlayablePlugin setVisibleMarginLeft(int i) {
        this.mVisibleMarginLeft = i;
        return this;
    }

    public PlayablePlugin setVisibleMarginTop(int i) {
        this.mVisibleMarginTop = i;
        return this;
    }

    public PlayablePlugin setVisibleWidth(int i) {
        this.mVisibleWidth = i;
        return this;
    }

    public PlayablePlugin setWebViewHeight(int i) {
        this.mWebViewHeight = i;
        return this;
    }

    public PlayablePlugin setWebViewMarginLeft(int i) {
        this.mWebViewMarginLeft = i;
        return this;
    }

    public PlayablePlugin setWebViewMarginTop(int i) {
        this.mWebViewMarginTop = i;
        return this;
    }

    public PlayablePlugin setWebViewWidth(int i) {
        this.mWebViewWidth = i;
        return this;
    }

    public void onUserClose(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onUserClose(jSONObject);
        }
    }

    public void onUserOpenAdLandPageLinks(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onUserOpenAdLandPageLinks(jSONObject);
        }
    }

    public void onUserReportAd(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onUserReportAd(jSONObject);
        }
    }

    public void playableAlphaPlayerPlay(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableAlphaPlayerPlay(jSONObject);
        }
    }

    public void playableSendClickEvent(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableSendClickEvent(jSONObject);
        }
    }

    public void setLynxView(View view) {
        this.mLynxView = view;
        setViewForScreenSize(view);
    }

    public void setScrollRect(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableScrollRect(jSONObject);
        }
    }

    public void setWebView(WebView webView) {
        this.mWebView = webView;
        setViewForScreenSize(webView);
    }

    public void casePageStuck(JSONObject jSONObject) {
        String strOptString = "素材直接调用端上异常兜底蒙层";
        if (jSONObject != null) {
            strOptString = jSONObject.optString("error_msg", "素材直接调用端上异常兜底蒙层");
        }
        reportPageStuck(2, strOptString);
    }

    public void onOpenCamera(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onOpenCamera(dispatchTakePictureIntent());
        }
    }

    public void reportResRequest(String str) {
        this.mHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PlayablePlugin.this.mHtmlResRequestTimes++;
            }
        });
    }

    public void reportResRequestHitLocal(String str) {
        this.mHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PlayablePlugin.this.mHtmlResRequestHitLocalTimes++;
            }
        });
    }

    public PlayablePlugin setContainerTime(long j) {
        if (j <= 0) {
            this.mContainerTimeOut = 10L;
            return this;
        }
        this.mContainerTimeOut = j;
        return this;
    }

    public PlayablePlugin setJSTime(long j) {
        if (j <= 0) {
            this.mSDKTimeOut = 10L;
            return this;
        }
        this.mSDKTimeOut = j;
        return this;
    }

    public PlayablePlugin setStuckTimeOut(int i) {
        this.mStuckTimeOut = i;
        CrashMonitor crashMonitor = this.crashMonitor;
        if (crashMonitor != null) {
            crashMonitor.setStuckTime(i);
        }
        return this;
    }

    public void enterSection(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.mPlayableCurrentSection = jSONObject.optString("section");
        }
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableEnterSection(jSONObject);
        }
    }

    public void permissionDialogCancel(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_hardware_type", i);
            reportEvent("PL_sdk_playable_hardware_dialog_cancel", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "permissionDialogCancel", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public void permissionDialogSetting(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_hardware_type", i);
            reportEvent("PL_sdk_playable_hardware_dialog_setting", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "permissionDialogSetting", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public void changeReplyCount(int i) {
        this.mIsReplayCount = i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_replay_count", this.mIsReplayCount);
            sendJsEvent("playable_send_replay", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "changeReplyCount", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "playableSendReplay error", th);
        }
    }

    public Intent dispatchTakeMedioIntent(int i) {
        Intent intent = new Intent("android.intent.action.PICK");
        if (i == 0) {
            intent.setType("*/*");
            return intent;
        }
        if (i == 1) {
            intent.setType("image/*");
            return intent;
        }
        if (i == 2) {
            intent.setType("video/mp4");
            return intent;
        }
        intent.setType("*/*");
        return intent;
    }

    public void downloadBase64(JSONObject jSONObject) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null && !actionProxy.onDownloadMedia(jSONObject) && jSONObject != null) {
            String strOptString = jSONObject.optString("resource_base64");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            int iOptInt = jSONObject.optInt("resource_type", -1);
            String strOptString2 = jSONObject.optString("resource_name", "playable_media");
            if (iOptInt == 1) {
                saveBase64ToBitmap(strOptString2, strOptString);
            } else {
                if (iOptInt != 2) {
                    return;
                }
                saveBase64ToVideo(strOptString2, strOptString);
            }
        }
    }

    public void loadRenderResult(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.optBoolean("success", true)) {
                this.mLoadStatus = 3;
                startCrashCheck();
                return;
            }
            this.mLoadStatus = -2;
            ActionProxy actionProxy = this.mActionProxy;
            if (actionProxy != null) {
                actionProxy.playableLoadMainScene(false);
            }
            if (!this.mOnlyOnceFaild) {
                return;
            }
            this.mOnlyOnceFaild = false;
            QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
            QmiHandler.removeCallbacks2(this.mHandler, this.mSDKRunnable);
            reportGlobalFaild(4, "素材渲染失败");
        }
    }

    public void onPickPhoto(JSONObject jSONObject) {
        int iOptInt = 0;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("resource_type", 0);
            PlayableHub.video_time_min = jSONObject.optInt("video_min_duration", 1);
            PlayableHub.video_time_max = jSONObject.optInt("video_max_duration", 20);
            PlayableHub.video_size = Math.min(jSONObject.optLong("video_max_size", 15360L), 15360L);
        }
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onPickPhoto(dispatchTakeMedioIntent(iOptInt));
        }
    }

    public JSONObject playablePermissionDeclare(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    return getExternalStorage();
                }
                return jSONObject2;
            }
            return getCameraPermission();
        }
        return getRecordAudioPermission();
    }

    public void preventTouchEvent(JSONObject jSONObject) {
        if (this.mActionProxy != null) {
            try {
                this.mActionProxy.onPreventTouchEvent(jSONObject.optBoolean("isPrevent", false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "preventTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void setContainerGlobalViewable(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_global_viewable", z);
            reportEvent("PL_sdk_playable_global_viewable", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setContainerGlobalViewable", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (z) {
            this.card_viewable_true++;
        } else {
            this.card_viewable_false++;
        }
    }

    public PlayablePlugin setIsMute(boolean z) {
        this.mIsMute = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.mIsMute);
            sendJsEvent("volumeChange", jSONObject);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setIsMute", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setIsMute error", th);
            return this;
        }
    }

    public PlayablePlugin setPlayableClick(boolean z) {
        this.mPlayableClick = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.mPlayableClick);
            sendJsEvent("change_playable_click", jSONObject);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setPlayableClick", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setPlayableClick error", th);
            return this;
        }
    }

    public PlayablePlugin setPlayableStyle(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.mPlayableStyle = jSONObject;
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setPlayableStyle", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setPlayableStyle error", th);
            return this;
        }
    }

    public void setViewForScreenSize(View view) {
        if (view == null) {
            return;
        }
        try {
            this.mViewRef = new WeakReference<>(view);
            resetViewDataJsonByView(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this.mLayoutListener);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setViewForScreenSize", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    private boolean isPlayableUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void clickArea(JSONObject jSONObject) {
        this.mCustomerClickParams = jSONObject;
        this.mPlayableSequence++;
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.playableClickArea(jSONObject);
        }
        stopCrashCheck();
        QmiHandler.removeCallbacks2(this.mHandler, this.mCustomerClickRunnable);
        if (!this.mGlobalCheckJS) {
            return;
        }
        this.startCrashCheckTime = System.currentTimeMillis();
        this.mCustomerClickStart = System.currentTimeMillis();
        this.mCustomerClickEnd = 0L;
        int i = this.mType;
        if (i == 0) {
            WebView webView = this.mWebView;
            if (webView != null) {
                webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.7
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(String str) {
                        PlayablePlugin.this.mCustomerClickEnd = System.currentTimeMillis();
                    }
                });
            }
        } else if (i == 1 || i == 2) {
            sendJsEvent("playable_stuck_check_ping", new JSONObject());
        }
        this.mHandler.postDelayed(this.mCustomerClickRunnable, this.mStuckTimeOut);
    }

    public JSONObject playablePermissionEnable(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "playablePermissionEnable", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    jSONObject2.put("result", PlayableHub.checkPhoto(this.mContext));
                    return jSONObject2;
                }
                return jSONObject2;
            }
            jSONObject2.put("result", PlayableHub.checkPermission(this.mContext, "android.permission.CAMERA"));
            return jSONObject2;
        }
        jSONObject2.put("result", PlayableHub.checkPermission(this.mContext, "android.permission.RECORD_AUDIO"));
        return jSONObject2;
    }

    public void reportUrlLoadFinish(String str) {
        WebView webView;
        long j;
        this.mLoadStatus = 2;
        this.mFullUrl = str;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mHtmlLoadFinishTime = jCurrentTimeMillis;
            long j2 = this.mHtmlLoadStartTime;
            if (j2 != -1) {
                j = jCurrentTimeMillis - j2;
            } else {
                j = 0;
            }
            jSONObject.put("playable_html_load_start_duration", j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportUrlLoadFinish", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "reportUrlLoadFinish error", th);
        }
        reportEvent("PL_sdk_html_load_finish", jSONObject);
        QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
        try {
            if (this.mType == 0) {
                if (this.firstLoadJS && (webView = this.mWebView) != null) {
                    this.firstLoadJS = false;
                    webView.evaluateJavascript(loadJS(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.8
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("加载注入js=");
                            sb.append(str2);
                            PlayableLog.d("Playable_CrashMonitor", StringBuilderCache.release(sb));
                        }
                    });
                }
                startCrashCheck();
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportUrlLoadFinish", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public void resetViewDataJsonByView(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.mViewWidth == view.getWidth() && this.mViewHeight == view.getHeight()) {
                return;
            }
            this.mViewWidth = view.getWidth();
            this.mViewHeight = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.mViewWidth);
            jSONObject.put("height", this.mViewHeight);
            sendJsEvent("resize", jSONObject);
            this.mViewSize = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "resetViewDataJsonByView", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public boolean pickImage(String str) {
        boolean z = true;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_display_name= ?", new String[]{str}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                int iM633xc844a981 = m633xc844a981(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                int iM633xc844a9812 = m633xc844a981(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_display_name");
                int iM633xc844a9813 = m633xc844a981(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_size");
                int iM633xc844a9814 = m633xc844a981(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "mime_type");
                if (iM633xc844a981 != -1 && iM633xc844a9812 != -1 && iM633xc844a9813 != -1 && iM633xc844a9814 != -1) {
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iM633xc844a981);
                    String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iM633xc844a9812);
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iM633xc844a9813);
                    String string3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iM633xc844a9814);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("资源类型：");
                    sb.append(string3);
                    sb.append(" 资源的大小：");
                    sb.append(j);
                    sb.append(" 资源名字：");
                    sb.append(string2);
                    sb.append(" 资源路径：");
                    sb.append(string);
                    PlayableLog.d("PickPhotoResult", StringBuilderCache.release(sb));
                    PlayableHub.currentPhotoPath = string;
                    String pic2Base64 = PlayableHub.setPic2Base64();
                    if (TextUtils.isEmpty(pic2Base64)) {
                        sendPickPhoto(1, false, string2, null, 4);
                    } else {
                        z = true;
                        sendPickPhoto(1, true, string2, pic2Base64, 0);
                    }
                } else {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return false;
                }
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        }
        return z;
    }

    public PlayablePlugin setUrl(String str) {
        int iIndexOf;
        String strDecode;
        this.mPlayableFullUrl = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                String host = uri.getHost();
                if ("webview".equalsIgnoreCase(host) || (host != null && host.contains("webview"))) {
                    setType(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        if (iIndexOf2 != -1) {
                            str = strDecode.substring(0, iIndexOf2);
                        } else {
                            str = strDecode;
                        }
                    }
                } else if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.mType == -1) {
                        setType(2);
                    } else {
                        setType(1);
                    }
                }
            } else {
                setType(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "seur", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.mUrl = str;
        return this;
    }

    public boolean pickVideo(String str) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null, "_display_name= ?", new String[]{str}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                int iM632xf8a0efa3 = m632xf8a0efa3(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                int iM632xf8a0efa32 = m632xf8a0efa3(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_display_name");
                int iM632xf8a0efa33 = m632xf8a0efa3(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_size");
                int iM632xf8a0efa34 = m632xf8a0efa3(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "mime_type");
                int iM632xf8a0efa35 = m632xf8a0efa3(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "duration");
                if (iM632xf8a0efa3 != -1 && iM632xf8a0efa32 != -1 && iM632xf8a0efa33 != -1 && iM632xf8a0efa34 != -1 && iM632xf8a0efa35 != -1) {
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iM632xf8a0efa3);
                    String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iM632xf8a0efa32);
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iM632xf8a0efa33);
                    String string3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iM632xf8a0efa34);
                    long j2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iM632xf8a0efa35);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("资源类型：");
                    sb.append(string3);
                    sb.append(" 资源的大小：");
                    sb.append(j);
                    sb.append(" 资源名字：");
                    sb.append(string2);
                    sb.append(" 视频时长：");
                    sb.append(j2);
                    sb.append(" 资源路径：");
                    sb.append(string);
                    PlayableLog.d("PickPhotoResult", StringBuilderCache.release(sb));
                    if (string3.equals("video/mp4")) {
                        if (j / 1024 > PlayableHub.video_size) {
                            sendPickPhoto(2, false, string2, null, 1);
                        } else if (j2 < PlayableHub.video_time_min * 1000) {
                            sendPickPhoto(2, false, string2, null, 3);
                        } else if (j2 > PlayableHub.video_time_max * 1000) {
                            sendPickPhoto(2, false, string2, null, 2);
                        } else {
                            String video2Base64 = PlayableHub.setVideo2Base64(this.mContext, string);
                            if (TextUtils.isEmpty(video2Base64)) {
                                sendPickPhoto(2, false, string2, null, 4);
                            } else {
                                sendPickPhoto(2, true, string2, video2Base64, 0);
                            }
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "目前只支持MP4格式视频", 0));
                    }
                } else {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return false;
                }
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        }
        return true;
    }

    public void reportUrlLoadStart(String str) {
        int i;
        int i2;
        long j;
        this.mLoadStatus = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mHtmlLoadStartTime = jCurrentTimeMillis;
            long j2 = this.mPageShowTime;
            if (j2 != -1) {
                j = jCurrentTimeMillis - j2;
            } else {
                j = 0;
            }
            jSONObject.put("playable_page_show_duration", j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportUrlLoadStart", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        reportEvent("PL_sdk_html_load_start", jSONObject);
        if (this.mGlobalTimeOutSwitch && ((i = this.mType) == 0 || i == 1 || i == 2)) {
            this.mHandler.postDelayed(this.mContainerRunnable, this.mContainerTimeOut * 1000);
            if (isPlayableUrl(this.mUrl) || (i2 = this.mType) == 1 || i2 == 2) {
                this.mHandler.postDelayed(this.mSDKRunnable, this.mSDKTimeOut * 1000);
            }
            this.mGlobalTimeOutSwitch = false;
        }
        if (this.isCheckHardware) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (!PlayableHub.checkHardware(this.mContext, PlayableHub.HARDWARE_MICROPHONE)) {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                } else {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append(ProfileManager.VERSION);
                    if (PlayableHub.checkPermission(this.mContext, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append(ProfileManager.VERSION);
                    } else {
                        stringBuffer3.append("0");
                    }
                }
                if (PlayableHub.checkHardware(this.mContext, PlayableHub.HARDWARE_COMPASS)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append(ProfileManager.VERSION);
                    stringBuffer3.append(ProfileManager.VERSION);
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (PlayableHub.checkHardware(this.mContext, PlayableHub.HARDWARE_ACCELEROMETER)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append(ProfileManager.VERSION);
                    stringBuffer3.append(ProfileManager.VERSION);
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (PlayableHub.checkHardware(this.mContext, PlayableHub.HARDWARE_GYROSCOPE)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append(ProfileManager.VERSION);
                    stringBuffer3.append(ProfileManager.VERSION);
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (PlayableHub.checkHardware(this.mContext, PlayableHub.HARDWARE_CAMERA)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append(ProfileManager.VERSION);
                    if (PlayableHub.checkPermission(this.mContext, "android.permission.CAMERA")) {
                        stringBuffer3.append(ProfileManager.VERSION);
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (PlayableHub.checkHardware(this.mContext, PlayableHub.HARDWARE_PHOTO)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append(ProfileManager.VERSION);
                    if (PlayableHub.checkPhoto(this.mContext)) {
                        stringBuffer3.append(ProfileManager.VERSION);
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                reportEvent("PL_sdk_hardware_detect", jSONObject2);
                this.isCheckHardware = false;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportUrlLoadStart", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public PlayablePlugin setViewable(boolean z) throws JSONException {
        String str;
        int i;
        int i2;
        if (this.mViewable == z) {
            return this;
        }
        this.mViewable = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.mViewable) {
                jSONObject.put("playable_background_show_type", this.playable_background_type);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setViewable", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.mViewable) {
            str = "PL_sdk_viewable_true";
        } else {
            str = "PL_sdk_viewable_false";
        }
        reportEvent(str, jSONObject);
        if (this.mPageShowTime == -1 && this.mViewable) {
            this.mPageShowTime = System.currentTimeMillis();
            reportEvent("PL_sdk_page_show", null);
            ActionProxy actionProxy = this.mActionProxy;
            if (actionProxy != null && (((i2 = this.mType) == 0 || i2 == 1 || i2 == 2) && this.mScreenBlank)) {
                actionProxy.startScreenBlank(0);
            }
        }
        if (this.mPageShowTime != -1 && !this.mViewable && !this.mFirstInvisible) {
            this.mFirstInvisible = true;
            ActionProxy actionProxy2 = this.mActionProxy;
            if (actionProxy2 != null && (((i = this.mType) == 0 || i == 1 || i == 2) && this.mScreenBlank)) {
                actionProxy2.startScreenBlank(1);
            }
        }
        if (this.mViewable) {
            this.mLastViewableTrueTime = System.currentTimeMillis();
        } else if (this.mLastViewableTrueTime != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastViewableTrueTime;
            PlayableLog.d("PlayablePlugin", "playable show time +" + jCurrentTimeMillis);
            this.mUserPlayDuration = this.mUserPlayDuration + jCurrentTimeMillis;
            this.mLastViewableTrueTime = -1L;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("viewStatus", this.mViewable);
            sendJsEvent("viewableChange", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setViewable", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setViewable error", th);
        }
        if (this.mViewable) {
            startCrashCheck();
            return this;
        }
        stopCrashCheck();
        return this;
    }

    private void callBackRenderResult(int i, String str) {
        ActionProxy actionProxy = this.mActionProxy;
        if (actionProxy != null) {
            actionProxy.onPlayableLoadFaild(i, str);
        }
    }

    public PlayablePlugin addMoreAppInfo(String str, String str2) {
        this.mMoreAppInfo.put(str, str2);
        return this;
    }

    public PlayablePlugin setMGLID_Schema(String str, String str2) {
        this.mMiniGameLiteID = str;
        this.mMiniGameLiteSchema = str2;
        return this;
    }

    public PlayablePlugin setSafeArea(float f, float f2) {
        this.safeAreaTopHeight = f;
        this.safeAreaBottomHeight = f2;
        return this;
    }

    public void reportPlayableEvent(String str, JSONObject jSONObject) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        reportJSSDKEvent(str, jSONObject);
    }

    private String produceMGLUrl(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.mUrl = str3;
        return str3;
    }

    public void applyPermissionCallback(int i, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            jSONObject.put("result", z);
            sendJsEvent("playable_apply_media_permission_callback", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "applyPermissionCallback", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public void onMiniGameLiteLoadError(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "onMiniGameLiteLoadError", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "onMiniGameLiteLoadError error", th);
        }
        reportEvent("PL_sdk_html_load_error", jSONObject);
    }

    public void onWebReceivedHttpError(String str, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", "url load error");
            jSONObject.put("playable_fail_url", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "onWebReceivedHttpError", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "onWebReceivedHttpError error", th);
        }
        reportEvent("PL_sdk_html_load_error", jSONObject);
    }

    public void pageScreenBlank(int i, float f) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mHtmlLoadFinishTime;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_screen_blank_duration", jCurrentTimeMillis);
            jSONObject.put("playable_valid_area_rate", f);
            jSONObject.put("playable_screen_blank_type", i);
            reportEvent("PL_sdk_page_screen_blank", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "pageScreenBlank", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public void reportGlobalFaild(int i, String str) {
        stopCrashCheck();
        callBackRenderResult(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportGlobalFaild", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "reportRenderFatal error", th);
        }
        reportEvent("PL_sdk_global_faild", jSONObject);
    }

    public void reportRenderError(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportRenderError", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "reportRenderError error", th);
        }
        reportEvent("PL_sdk_render_error", jSONObject);
    }

    public void reportRenderFatal(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportRenderFatal", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "reportRenderFatal error", th);
        }
        reportEvent("PL_sdk_render_faild", jSONObject);
    }

    public void saveBase64ToBitmap(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "照片保存失败", 0));
            return;
        }
        Bitmap bitmapBase64ToBitmap = PlayableHub.base64ToBitmap(str2);
        if (bitmapBase64ToBitmap != null) {
            MediaStore.Images.Media.insertImage(this.mContext.getContentResolver(), bitmapBase64ToBitmap, str, "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "照片已保存到相册", 0));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "照片保存失败", 0));
        }
    }

    public void sendJsEvent(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (PlayableLog.canShowLog()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CALL JS [");
            sb.append(str);
            sb.append("] ");
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            PlayableLog.d("PlayablePlugin", StringBuilderCache.release(sb));
        }
        JsEventProxy jsEventProxy = this.mJsEventProxy;
        if (jsEventProxy != null) {
            jsEventProxy.send(str, jSONObject);
        }
    }

    private String produceLynxUrl(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.mLynxUrl) && !TextUtils.isEmpty(this.mPlayableFullUrl)) {
            Uri uri = Uri.parse(this.mPlayableFullUrl);
            String host = uri.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            } else {
                queryParameter = "";
                queryParameter2 = "";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.mLynxUrl = builderAppendQueryParameter.toString();
        }
        return this.mLynxUrl;
    }

    public JSONObject invoke(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        if (PlayableLog.canShowLog()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayablePlugin JSB-REQ [");
            sb.append(str);
            sb.append("] ");
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            PlayableLog.d("PlayablePlugin", StringBuilderCache.release(sb));
        }
        JSONObject jSONObjectInvoke = this.mPlayableJsBridge.invoke(str, jSONObject);
        if (PlayableLog.canShowLog()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlayablePlugin JSB-RSP [");
            sb2.append(str);
            sb2.append("] time:");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append(" ");
            if (jSONObjectInvoke != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectInvoke);
            }
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            PlayableLog.d("PlayablePlugin", StringBuilderCache.release(sb2));
        }
        return jSONObjectInvoke;
    }

    public void reportPageStuck(int i, String str) {
        PlayableLog.d("Playable_CrashMonitor", "-- 检测到页面卡顿 需要上报 卡顿类型：" + i);
        this.mIsCrashOrFinish = i;
        if (this.mCustomerClickParams == null) {
            this.mCustomerClickParams = new JSONObject();
        }
        try {
            this.mCustomerClickParams.put("playable_stuck_type", i);
            this.mCustomerClickParams.put("playable_stuck_reason", str);
            if (this.startCrashCheckTime > 0) {
                this.mCustomerClickParams.put("playable_stuck_duration", System.currentTimeMillis() - this.startCrashCheckTime);
            } else {
                this.mCustomerClickParams.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportPageStuck", "java/lang/Throwable", ProfileManager.VERSION);
        }
        reportEvent("PL_sdk_page_stuck", this.mCustomerClickParams);
        stopCrashCheck();
        if (this.mActionProxy != null) {
            if (i == 2) {
                this.mCustomerClickParams = new JSONObject();
            }
            this.mActionProxy.onPlayableStuck(this.mCustomerClickParams);
        }
    }

    public void saveBase64ToVideo(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "视频保存失败", 0));
            return;
        }
        File fileBase64ToVideo = PlayableHub.base64ToVideo(str, str2);
        if (fileBase64ToVideo != null && fileBase64ToVideo.exists()) {
            Uri uriFromFile = Uri.fromFile(fileBase64ToVideo);
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(uriFromFile);
            this.mContext.sendBroadcast(intent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "视频已保存到相册", 0));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "视频保存失败", 0));
    }

    public void sendOpenCameraResult(int i, Intent intent) {
        if (i != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("");
            sendImageCapture(false, StringBuilderCache.release(sb), null);
            return;
        }
        String pic2Base64 = PlayableHub.setPic2Base64();
        if (!TextUtils.isEmpty(pic2Base64)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append("");
            sendImageCapture(true, StringBuilderCache.release(sb2), pic2Base64);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(System.currentTimeMillis());
        sb3.append("");
        sendImageCapture(false, StringBuilderCache.release(sb3), null);
    }

    private void reportJSSDKEvent(String str, JSONObject jSONObject) throws JSONException {
        try {
            int i = this.mType;
            if (i != 0) {
                if (i != 3 && i != 4) {
                    if (i == 1 || i == 2) {
                        jSONObject.put("playable_url", produceLynxUrl(this.mGeckoKey, this.mGeckoChannel));
                    }
                } else {
                    jSONObject.put("playable_url", produceMGLUrl(this.mMiniGameLiteID, this.mMiniGameLiteSchema));
                }
            } else {
                if (this.mSceneType != SceneType.LAND_PAGE && !isPlayableUrl(this.mUrl)) {
                    spendCid();
                }
                jSONObject.put("playable_url", this.mUrl);
            }
            jSONObject.put("playable_render_type", this.mType);
            if (this.mActionProxy != null) {
                if (this.mType == 0 && (this.mSceneType != SceneType.LAND_PAGE || isPlayableUrl(this.mUrl))) {
                    PlayableLog.d("PlayablePlugin", "reportJSSDKEvent by ActionProxy");
                    this.mActionProxy.onReportEventV1(jSONObject);
                } else if (this.mType != 0) {
                    PlayableLog.d("PlayablePlugin", "reportJSSDKEvent by ActionProxy");
                    this.mActionProxy.onReportEventV1(jSONObject);
                } else {
                    PlayableLog.d("PlayablePlugin", "reportJSSDKEvent error no not playable url");
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "reportJSSDKEvent", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public PlayablePlugin setViewable(boolean z, int i) {
        String str;
        int i2;
        int i3;
        if (this.mViewable == z) {
            return this;
        }
        this.mViewable = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.mViewable) {
                jSONObject.put("playable_left", i);
                jSONObject.put("playable_background_show_type", this.playable_background_type);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setViewable", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.mViewable) {
            str = "PL_sdk_viewable_true";
        } else {
            str = "PL_sdk_viewable_false";
        }
        reportEvent(str, jSONObject);
        if (this.mPageShowTime == -1 && this.mViewable) {
            this.mPageShowTime = System.currentTimeMillis();
            reportEvent("PL_sdk_page_show", null);
            ActionProxy actionProxy = this.mActionProxy;
            if (actionProxy != null && (((i3 = this.mType) == 0 || i3 == 1 || i3 == 2) && this.mScreenBlank)) {
                actionProxy.startScreenBlank(0);
            }
        }
        if (this.mPageShowTime != -1 && !this.mViewable && !this.mFirstInvisible) {
            this.mFirstInvisible = true;
            ActionProxy actionProxy2 = this.mActionProxy;
            if (actionProxy2 != null && (((i2 = this.mType) == 0 || i2 == 1 || i2 == 2) && this.mScreenBlank)) {
                actionProxy2.startScreenBlank(1);
            }
        }
        if (this.mViewable) {
            this.mLastViewableTrueTime = System.currentTimeMillis();
        } else if (this.mLastViewableTrueTime != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastViewableTrueTime;
            PlayableLog.d("PlayablePlugin", "playable show time +" + jCurrentTimeMillis);
            this.mUserPlayDuration = this.mUserPlayDuration + jCurrentTimeMillis;
            this.mLastViewableTrueTime = -1L;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("viewStatus", this.mViewable);
            sendJsEvent("viewableChange", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "setViewable", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setViewable error", th);
        }
        if (this.mViewable) {
            startCrashCheck();
            return this;
        }
        stopCrashCheck();
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendPickPhotoResult(int r12, android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.sendPickPhotoResult(int, android.content.Intent):void");
    }

    public void reportEvent(String str, JSONObject jSONObject) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.mIsPreload && this.mHtmlResRequestHitLocalTimes > 0) {
                this.mIsPreload = true;
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.mViewable);
            jSONObject.put("playable_session_id", this.mSessionId);
            int i = this.mType;
            if (i != 0) {
                if (i != 3 && i != 4) {
                    if (i == 1 || i == 2) {
                        jSONObject.put("playable_url", produceLynxUrl(this.mGeckoKey, this.mGeckoChannel));
                    }
                } else {
                    jSONObject.put("playable_url", produceMGLUrl(this.mMiniGameLiteID, this.mMiniGameLiteSchema));
                }
            } else {
                if (this.mSceneType != SceneType.LAND_PAGE && !isPlayableUrl(this.mUrl)) {
                    spendCid();
                }
                jSONObject.put("playable_url", this.mUrl);
            }
            jSONObject.put("playable_full_url", this.mPlayableFullUrl);
            jSONObject.put("playable_replay_count", this.mIsReplayCount);
            jSONObject.put("playable_is_prerender", this.mIsPreRender);
            jSONObject.put("playable_is_preload", this.mIsPreload);
            jSONObject.put("playable_render_type", this.mType);
            jSONObject.put("playable_scenes_type", this.mSceneType.ordinal());
            String str3 = "";
            if (TextUtils.isEmpty(this.mGeckoKey)) {
                str2 = "";
            } else {
                str2 = this.mGeckoKey;
            }
            jSONObject.put("playable_gecko_key", str2);
            if (!TextUtils.isEmpty(this.mGeckoChannel)) {
                str3 = this.mGeckoChannel;
            }
            jSONObject.put("playable_gecko_channel", str3);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.mMiniGameLiteID);
            jSONObject.put("playable_minigamelite_schema", this.mMiniGameLiteSchema);
            jSONObject.put("playable_is_debug", this.isDebug);
            jSONObject.put("playable_retry_count", this.retry_count);
            jSONObject.put("playable_enter_from", this.mPlayableEnterFrom);
            jSONObject.put("playable_sequence", this.mPlayableSequence);
            jSONObject.put("playable_current_section", this.mPlayableCurrentSection);
            jSONObject.put("is_playable_finish", this.mIsPlayableFinish);
            jSONObject.put("playable_card_session", this.card_session);
            jSONObject.put("playable_video_session", this.video_session);
            jSONObject.put("playable_network_type", getNetType());
            jSONObject.put("playable_lynx_version", this.mLynxVersion);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put("tag", this.mTag);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", ProfileManager.VERSION);
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.mAdInfo.opt("cid"));
            jSONObject2.put("log_extra", this.mAdInfo.opt("log_extra"));
            int i2 = this.mType;
            if (i2 != -1 && i2 != -2) {
                if (this.mActionProxy != null) {
                    List<JSONObject> list = this.pointList;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.pointList.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject("ad_extra_data");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.mType);
                                jSONObjectOptJSONObject.put("playable_url", this.mUrl);
                            }
                            this.mActionProxy.onReportEventV1(jSONObjectOptJSONObject);
                        }
                        this.pointList.clear();
                    }
                    if (this.mType == 0 && (this.mSceneType != SceneType.LAND_PAGE || isPlayableUrl(this.mUrl))) {
                        PlayableLog.d("PlayablePlugin", "reportEvent by ActionProxy");
                        this.mActionProxy.onReportEventV1(jSONObject);
                        return;
                    } else if (this.mType != 0) {
                        PlayableLog.d("PlayablePlugin", "reportEvent by ActionProxy");
                        this.mActionProxy.onReportEventV1(jSONObject);
                        return;
                    } else {
                        PlayableLog.d("PlayablePlugin", "reportEvent error no not playable url");
                        return;
                    }
                }
                PlayableLog.d("PlayablePlugin", "reportEvent error no impl");
                return;
            }
            if (this.pointList == null) {
                this.pointList = new ArrayList();
            }
            this.pointList.add(jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "re", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "reportEvent error", th);
        }
    }

    public static PlayablePlugin createWithRifle(Context context, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        if (context != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, jsEventProxy, actionProxy);
        }
        return null;
    }

    private void init(Context context, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        this.mSessionId = UUID.randomUUID().toString();
        this.mContext = context;
        this.mActionProxy = actionProxy;
        this.mJsEventProxy = jsEventProxy;
        SensorHub.setActionProxy(actionProxy);
        this.mPlayableJsBridge = new PlayableJsBridge(this);
        initCheckRunnable();
    }

    public void sendImageCapture(boolean z, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resource_name", str);
            jSONObject.put("resource_type", 1);
            jSONObject.put("resource_enable", z);
            if (!z) {
                jSONObject.put("resource_base64", "");
            } else {
                jSONObject.put("resource_base64", str2);
            }
            sendJsEvent("playable_send_camera", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "sendImageCapture", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setIsMute error", th);
        }
    }

    public void onLynxReceivedError(int i, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            if (i >= 100 && i < 200) {
                jSONObject.put("playable_fatal_error", true);
            } else {
                jSONObject.put("playable_fatal_error", false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "onLynxReceivedError", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "onLynxReceivedError error", th);
        }
        reportEvent("PL_sdk_html_load_error", jSONObject);
        if (i >= 100 && i < 200 && this.mOnlyOnceFaild) {
            this.mOnlyOnceFaild = false;
            QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
            QmiHandler.removeCallbacks2(this.mHandler, this.mSDKRunnable);
            reportGlobalFaild(1, "容器加载失败");
        }
    }

    public void onWebReceivedError(int i, String str, String str2) {
        this.mLoadStatus = -1;
        this.mFullUrl = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "onWebReceivedError", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "onWebReceivedError error", th);
        }
        reportEvent("PL_sdk_html_load_error", jSONObject);
        if (this.mOnlyOnceFaild) {
            this.mOnlyOnceFaild = false;
            QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
            QmiHandler.removeCallbacks2(this.mHandler, this.mSDKRunnable);
            reportGlobalFaild(1, "容器加载失败");
        }
    }

    public void onWebReceivedHttpError(boolean z, String str, int i) {
        if (z) {
            this.mLoadStatus = -1;
            this.mFullUrl = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "onWebReceivedHttpError", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            reportEvent("PL_sdk_html_load_error", jSONObject);
            if (this.mOnlyOnceFaild) {
                this.mOnlyOnceFaild = false;
                QmiHandler.removeCallbacks2(this.mHandler, this.mContainerRunnable);
                QmiHandler.removeCallbacks2(this.mHandler, this.mSDKRunnable);
                reportGlobalFaild(1, "容器加载失败");
            }
        }
    }

    public static PlayablePlugin createWith(WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        if (webView != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(webView.getContext().getApplicationContext(), webView, jsEventProxy, actionProxy, SceneType.LAND_PAGE);
        }
        return null;
    }

    public PlayablePlugin(Context context, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        this.JS_EVENT_SEND_LYNX_CHECK_PING = "playable_stuck_check_ping";
        this.JS_EVENT_SEND_PERMISSION_CALLBACK = "playable_apply_media_permission_callback";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayablePlugin_<init>_mHandler");
        this.mHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PlayablePlugin_<init>_mTimerHandler");
        this.mTimerHandler = transmitHandler2;
        this.firstLoadJS = true;
        this.isCheckHardware = true;
        this.firstLoadVideo = true;
        this.REPORT_EVENT_GLOBAL_VIEWABLE = "PL_sdk_playable_global_viewable";
        this.REPORT_EVENT_SCREEN_BLANK = "PL_sdk_page_screen_blank";
        this.REPORT_EVENT_ANALYZE_SUMMARY = "PL_sdk_playable_destroy_analyze_summary";
        this.REPORT_EVENT_PERMISSION_DIALOG_CANCEL = "PL_sdk_playable_hardware_dialog_cancel";
        this.REPORT_EVENT_PERMISSION_DIALOG_SETTING = "PL_sdk_playable_hardware_dialog_setting";
        this.mIgnorePlayableBridge = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.mSessionId = null;
        this.mTag = "embeded_ad";
        this.mGlobalTimeOutSwitch = true;
        this.mOnlyOnceFaild = true;
        this.mGlobalCheckJS = true;
        this.mScreenBlank = false;
        this.mLynxVersion = "";
        this.mContainerTimeOut = 10L;
        this.mSDKTimeOut = 10L;
        this.mStuckTimeOut = 700;
        this.mUserPlayDuration = 0L;
        this.mRenderDuration = 0L;
        this.mLastViewableTrueTime = -1L;
        this.mPageShowTime = -1L;
        this.mHtmlLoadStartTime = -1L;
        this.mHtmlLoadFinishTime = -1L;
        this.user_perception_start = -1L;
        this.startCrashCheckTime = -1L;
        this.load_main_scenc_duration = -1L;
        this.card_session = "";
        this.video_session = "";
        this.network_type = "";
        this.aweme_id = "";
        this.mHtmlResRequestTimes = 0;
        this.mHtmlResRequestHitLocalTimes = 0;
        this.mIsPreload = false;
        this.mIsReplayCount = 0;
        this.mIsCrashOrFinish = -1;
        this.retry_count = 0;
        this.mPlayableEnterFrom = 0;
        this.mPlayableSequence = 0;
        this.mPlayableCurrentSection = null;
        this.mIsPlayableFinish = false;
        this.playable_left = 0;
        this.playable_background_type = 0;
        this.card_viewable_true = 0;
        this.card_viewable_false = 0;
        this.mCustomerClickStart = 0L;
        this.mCustomerClickEnd = 0L;
        this.mType = -2;
        this.mLoadStatus = 0;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mViewSize = new JSONObject();
        this.mMoreAppInfo = new HashMap();
        this.mAdInfo = new JSONObject();
        this.mPlayableFullUrl = "";
        this.safeAreaTopHeight = 0.0f;
        this.safeAreaBottomHeight = 0.0f;
        this.mFirstInvisible = false;
        this.isDebug = false;
        this.mHasClear = false;
        this.pointList = new ArrayList();
        this.mLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = PlayablePlugin.this.mViewRef.get();
                    if (view == null) {
                        return;
                    }
                    PlayablePlugin.this.resetViewDataJsonByView(view);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.mType = -1;
        this.mSceneType = SceneType.LAND_PAGE;
        init(context, jsEventProxy, actionProxy);
    }

    public static PlayablePlugin createWithMiniGameLite(Context context, int i, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        if (context != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, i, jsEventProxy, actionProxy);
        }
        return null;
    }

    public static PlayablePlugin createWithRifle(Context context, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set) {
        if (context != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, jsEventProxy, actionProxy, set);
        }
        return null;
    }

    public void sendFeedPositionChange(float f, float f2, float f3, float f4) {
        try {
            JSONObject jSONObject = new JSONObject();
            double d = f2;
            jSONObject.put("x", d);
            double d2 = f;
            jSONObject.put("y", d2);
            JSONObject jSONObject2 = new JSONObject();
            double d3 = f4;
            jSONObject2.put("x", d3);
            jSONObject2.put("y", d2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", d);
            double d4 = f3;
            jSONObject3.put("y", d4);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", d3);
            jSONObject4.put("y", d4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("leftTopScale", jSONObject);
            jSONObject5.put("rightTopScale", jSONObject2);
            jSONObject5.put("leftBottomScale", jSONObject3);
            jSONObject5.put("rightBottomScale", jSONObject4);
            sendJsEvent("feed_position_change", jSONObject5);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "sendFeedPositionChange", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "sendFeedPositionChange error", th);
        }
    }

    public PlayablePlugin(Context context, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set) {
        this.JS_EVENT_SEND_LYNX_CHECK_PING = "playable_stuck_check_ping";
        this.JS_EVENT_SEND_PERMISSION_CALLBACK = "playable_apply_media_permission_callback";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayablePlugin_<init>_mHandler");
        this.mHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PlayablePlugin_<init>_mTimerHandler");
        this.mTimerHandler = transmitHandler2;
        this.firstLoadJS = true;
        this.isCheckHardware = true;
        this.firstLoadVideo = true;
        this.REPORT_EVENT_GLOBAL_VIEWABLE = "PL_sdk_playable_global_viewable";
        this.REPORT_EVENT_SCREEN_BLANK = "PL_sdk_page_screen_blank";
        this.REPORT_EVENT_ANALYZE_SUMMARY = "PL_sdk_playable_destroy_analyze_summary";
        this.REPORT_EVENT_PERMISSION_DIALOG_CANCEL = "PL_sdk_playable_hardware_dialog_cancel";
        this.REPORT_EVENT_PERMISSION_DIALOG_SETTING = "PL_sdk_playable_hardware_dialog_setting";
        this.mIgnorePlayableBridge = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.mSessionId = null;
        this.mTag = "embeded_ad";
        this.mGlobalTimeOutSwitch = true;
        this.mOnlyOnceFaild = true;
        this.mGlobalCheckJS = true;
        this.mScreenBlank = false;
        this.mLynxVersion = "";
        this.mContainerTimeOut = 10L;
        this.mSDKTimeOut = 10L;
        this.mStuckTimeOut = 700;
        this.mUserPlayDuration = 0L;
        this.mRenderDuration = 0L;
        this.mLastViewableTrueTime = -1L;
        this.mPageShowTime = -1L;
        this.mHtmlLoadStartTime = -1L;
        this.mHtmlLoadFinishTime = -1L;
        this.user_perception_start = -1L;
        this.startCrashCheckTime = -1L;
        this.load_main_scenc_duration = -1L;
        this.card_session = "";
        this.video_session = "";
        this.network_type = "";
        this.aweme_id = "";
        this.mHtmlResRequestTimes = 0;
        this.mHtmlResRequestHitLocalTimes = 0;
        this.mIsPreload = false;
        this.mIsReplayCount = 0;
        this.mIsCrashOrFinish = -1;
        this.retry_count = 0;
        this.mPlayableEnterFrom = 0;
        this.mPlayableSequence = 0;
        this.mPlayableCurrentSection = null;
        this.mIsPlayableFinish = false;
        this.playable_left = 0;
        this.playable_background_type = 0;
        this.card_viewable_true = 0;
        this.card_viewable_false = 0;
        this.mCustomerClickStart = 0L;
        this.mCustomerClickEnd = 0L;
        this.mType = -2;
        this.mLoadStatus = 0;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mViewSize = new JSONObject();
        this.mMoreAppInfo = new HashMap();
        this.mAdInfo = new JSONObject();
        this.mPlayableFullUrl = "";
        this.safeAreaTopHeight = 0.0f;
        this.safeAreaBottomHeight = 0.0f;
        this.mFirstInvisible = false;
        this.isDebug = false;
        this.mHasClear = false;
        this.pointList = new ArrayList();
        this.mLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = PlayablePlugin.this.mViewRef.get();
                    if (view == null) {
                        return;
                    }
                    PlayablePlugin.this.resetViewDataJsonByView(view);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.mIgnorePlayableBridge = set;
        this.mType = -1;
        this.mSceneType = SceneType.LAND_PAGE;
        init(context, jsEventProxy, actionProxy);
    }

    public static PlayablePlugin createWith(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        if (webView != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, webView, jsEventProxy, actionProxy, SceneType.LAND_PAGE);
        }
        return null;
    }

    public PlayablePlugin(Context context, int i, JsEventProxy jsEventProxy, ActionProxy actionProxy) {
        this.JS_EVENT_SEND_LYNX_CHECK_PING = "playable_stuck_check_ping";
        this.JS_EVENT_SEND_PERMISSION_CALLBACK = "playable_apply_media_permission_callback";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayablePlugin_<init>_mHandler");
        this.mHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PlayablePlugin_<init>_mTimerHandler");
        this.mTimerHandler = transmitHandler2;
        this.firstLoadJS = true;
        this.isCheckHardware = true;
        this.firstLoadVideo = true;
        this.REPORT_EVENT_GLOBAL_VIEWABLE = "PL_sdk_playable_global_viewable";
        this.REPORT_EVENT_SCREEN_BLANK = "PL_sdk_page_screen_blank";
        this.REPORT_EVENT_ANALYZE_SUMMARY = "PL_sdk_playable_destroy_analyze_summary";
        this.REPORT_EVENT_PERMISSION_DIALOG_CANCEL = "PL_sdk_playable_hardware_dialog_cancel";
        this.REPORT_EVENT_PERMISSION_DIALOG_SETTING = "PL_sdk_playable_hardware_dialog_setting";
        this.mIgnorePlayableBridge = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.mSessionId = null;
        this.mTag = "embeded_ad";
        this.mGlobalTimeOutSwitch = true;
        this.mOnlyOnceFaild = true;
        this.mGlobalCheckJS = true;
        this.mScreenBlank = false;
        this.mLynxVersion = "";
        this.mContainerTimeOut = 10L;
        this.mSDKTimeOut = 10L;
        this.mStuckTimeOut = 700;
        this.mUserPlayDuration = 0L;
        this.mRenderDuration = 0L;
        this.mLastViewableTrueTime = -1L;
        this.mPageShowTime = -1L;
        this.mHtmlLoadStartTime = -1L;
        this.mHtmlLoadFinishTime = -1L;
        this.user_perception_start = -1L;
        this.startCrashCheckTime = -1L;
        this.load_main_scenc_duration = -1L;
        this.card_session = "";
        this.video_session = "";
        this.network_type = "";
        this.aweme_id = "";
        this.mHtmlResRequestTimes = 0;
        this.mHtmlResRequestHitLocalTimes = 0;
        this.mIsPreload = false;
        this.mIsReplayCount = 0;
        this.mIsCrashOrFinish = -1;
        this.retry_count = 0;
        this.mPlayableEnterFrom = 0;
        this.mPlayableSequence = 0;
        this.mPlayableCurrentSection = null;
        this.mIsPlayableFinish = false;
        this.playable_left = 0;
        this.playable_background_type = 0;
        this.card_viewable_true = 0;
        this.card_viewable_false = 0;
        this.mCustomerClickStart = 0L;
        this.mCustomerClickEnd = 0L;
        this.mType = -2;
        this.mLoadStatus = 0;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mViewSize = new JSONObject();
        this.mMoreAppInfo = new HashMap();
        this.mAdInfo = new JSONObject();
        this.mPlayableFullUrl = "";
        this.safeAreaTopHeight = 0.0f;
        this.safeAreaBottomHeight = 0.0f;
        this.mFirstInvisible = false;
        this.isDebug = false;
        this.mHasClear = false;
        this.pointList = new ArrayList();
        this.mLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = PlayablePlugin.this.mViewRef.get();
                    if (view == null) {
                        return;
                    }
                    PlayablePlugin.this.resetViewDataJsonByView(view);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.mType = i;
        this.mSceneType = SceneType.LAND_PAGE;
        init(context, jsEventProxy, actionProxy);
    }

    public static PlayablePlugin createWith(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set) {
        if (webView != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, webView, jsEventProxy, actionProxy, set);
        }
        return null;
    }

    public static PlayablePlugin createWith(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, SceneType sceneType) {
        if (webView != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, webView, jsEventProxy, actionProxy, sceneType);
        }
        return null;
    }

    public PlayablePlugin(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set) {
        this(context, webView, jsEventProxy, actionProxy, SceneType.LAND_PAGE);
        this.mIgnorePlayableBridge = set;
    }

    public void sendPickPhoto(int i, boolean z, String str, String str2, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resource_name", str);
            jSONObject.put("resource_type", i);
            jSONObject.put("resource_enable", z);
            if (!z) {
                jSONObject.put("resource_base64", "");
                jSONObject.put("resource_code", i2);
            } else {
                jSONObject.put("resource_base64", str2);
            }
            sendJsEvent("playable_send_pick_photo", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin", "sendPickPhoto", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayablePlugin", "setIsMute error", th);
        }
    }

    public PlayablePlugin(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, SceneType sceneType) {
        this.JS_EVENT_SEND_LYNX_CHECK_PING = "playable_stuck_check_ping";
        this.JS_EVENT_SEND_PERMISSION_CALLBACK = "playable_apply_media_permission_callback";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayablePlugin_<init>_mHandler");
        this.mHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PlayablePlugin_<init>_mTimerHandler");
        this.mTimerHandler = transmitHandler2;
        this.firstLoadJS = true;
        this.isCheckHardware = true;
        this.firstLoadVideo = true;
        this.REPORT_EVENT_GLOBAL_VIEWABLE = "PL_sdk_playable_global_viewable";
        this.REPORT_EVENT_SCREEN_BLANK = "PL_sdk_page_screen_blank";
        this.REPORT_EVENT_ANALYZE_SUMMARY = "PL_sdk_playable_destroy_analyze_summary";
        this.REPORT_EVENT_PERMISSION_DIALOG_CANCEL = "PL_sdk_playable_hardware_dialog_cancel";
        this.REPORT_EVENT_PERMISSION_DIALOG_SETTING = "PL_sdk_playable_hardware_dialog_setting";
        this.mIgnorePlayableBridge = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.mSessionId = null;
        this.mTag = "embeded_ad";
        this.mGlobalTimeOutSwitch = true;
        this.mOnlyOnceFaild = true;
        this.mGlobalCheckJS = true;
        this.mScreenBlank = false;
        this.mLynxVersion = "";
        this.mContainerTimeOut = 10L;
        this.mSDKTimeOut = 10L;
        this.mStuckTimeOut = 700;
        this.mUserPlayDuration = 0L;
        this.mRenderDuration = 0L;
        this.mLastViewableTrueTime = -1L;
        this.mPageShowTime = -1L;
        this.mHtmlLoadStartTime = -1L;
        this.mHtmlLoadFinishTime = -1L;
        this.user_perception_start = -1L;
        this.startCrashCheckTime = -1L;
        this.load_main_scenc_duration = -1L;
        this.card_session = "";
        this.video_session = "";
        this.network_type = "";
        this.aweme_id = "";
        this.mHtmlResRequestTimes = 0;
        this.mHtmlResRequestHitLocalTimes = 0;
        this.mIsPreload = false;
        this.mIsReplayCount = 0;
        this.mIsCrashOrFinish = -1;
        this.retry_count = 0;
        this.mPlayableEnterFrom = 0;
        this.mPlayableSequence = 0;
        this.mPlayableCurrentSection = null;
        this.mIsPlayableFinish = false;
        this.playable_left = 0;
        this.playable_background_type = 0;
        this.card_viewable_true = 0;
        this.card_viewable_false = 0;
        this.mCustomerClickStart = 0L;
        this.mCustomerClickEnd = 0L;
        this.mType = -2;
        this.mLoadStatus = 0;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mViewSize = new JSONObject();
        this.mMoreAppInfo = new HashMap();
        this.mAdInfo = new JSONObject();
        this.mPlayableFullUrl = "";
        this.safeAreaTopHeight = 0.0f;
        this.safeAreaBottomHeight = 0.0f;
        this.mFirstInvisible = false;
        this.isDebug = false;
        this.mHasClear = false;
        this.pointList = new ArrayList();
        this.mLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayablePlugin.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = PlayablePlugin.this.mViewRef.get();
                    if (view == null) {
                        return;
                    }
                    PlayablePlugin.this.resetViewDataJsonByView(view);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayablePlugin$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.mType = 0;
        this.mSceneType = sceneType;
        this.mWebView = webView;
        PlayableWebSettings.set(webView);
        setViewForScreenSize(webView);
        init(context, jsEventProxy, actionProxy);
    }

    public PlayablePlugin(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set, SceneType sceneType) {
        this(context, webView, jsEventProxy, actionProxy, sceneType);
        this.mIgnorePlayableBridge = set;
    }

    public static PlayablePlugin createWith(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set, SceneType sceneType) {
        if (webView != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, webView, jsEventProxy, actionProxy, set, sceneType);
        }
        return null;
    }

    public PlayablePlugin(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set, SceneType sceneType, boolean z) {
        this(context, webView, jsEventProxy, actionProxy, sceneType, z);
        this.mIgnorePlayableBridge = set;
    }

    public static PlayablePlugin createWith(Context context, WebView webView, JsEventProxy jsEventProxy, ActionProxy actionProxy, Set<String> set, SceneType sceneType, boolean z) {
        if (webView != null && jsEventProxy != null && actionProxy != null) {
            return new PlayablePlugin(context, webView, jsEventProxy, actionProxy, set, sceneType, z);
        }
        return null;
    }
}
