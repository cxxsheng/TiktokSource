package com.minigame.merge.miniapp.feedwidget;

import X.C0IZ9;
import X.C0JRY;
import X.C472780IZd;
import X.C473260IaP;
import X.C476420IfV;
import X.C482310Ip0;
import X.C484460IsT;
import X.C484470IsU;
import X.InterfaceC486690Iw4;
import android.app.Application;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsTargetUserRequester;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AwemeFeedWidgetServiceImpl extends AwemeFeedWidgetService {
    public static final C484470IsU Companion = new Object() { // from class: X.0IsU
    };
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public long f;
    public String g;
    public final Lazy h;
    public String i;
    public SharedPreferences j;
    public String k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8302m;
    public long mStartTime;
    public final String mTAG;
    public volatile boolean n;
    public final C484460IsT o;
    public boolean onForeground;

    public final InterfaceC486690Iw4 getMListener() {
        return this.o;
    }

    public final boolean getMNeedGuidance() {
        return this.n;
    }

    public final JSONObject getMShrinkSettings() {
        return (JSONObject) this.l.getValue();
    }

    public final SharedPreferences getMFeedShowAirGuideSp() {
        SharedPreferences sharedPreferences = this.j;
        if (sharedPreferences == null) {
            if (0 == 0 || sharedPreferences == null) {
                Application applicationContext = getAppContext().getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feed_show_air_guide_sp_");
                String str = this.i;
                if (str == null || str == null) {
                    str = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
                    this.i = str;
                }
                sb.append(str);
                SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(applicationContext, StringBuilderCache.release(sb));
                this.j = sharedPreferencesLIZIZ;
                return sharedPreferencesLIZIZ;
            }
            return sharedPreferences;
        }
        return sharedPreferences;
    }

    public final String getMFeedShrinkImagePath() {
        File ctxCacheDir;
        String str = this.k;
        if (str == null) {
            JSONObject mShrinkSettings = getMShrinkSettings();
            if (mShrinkSettings != null && mShrinkSettings.optBoolean("use_new_thumbnail")) {
                ctxCacheDir = MglStorageUtils.getCtxCacheDir(getAppContext().getApplicationContext(), "mgl-feed-shrink-animation-img-v2");
            } else {
                ctxCacheDir = MglStorageUtils.getCtxCacheDir(getAppContext().getApplicationContext(), "mgl-feed-shrink-animation-img");
            }
            if (!ctxCacheDir.exists()) {
                ctxCacheDir.mkdirs();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ctxCacheDir.getPath());
            sb.append(File.separator);
            sb.append(getAppContext().getAppInfo().getAppId());
            String strRelease = StringBuilderCache.release(sb);
            this.k = strRelease;
            return strRelease;
        }
        return str;
    }

    public final void tryShowEntranceBubble() {
        SharedPreferences mFeedShowAirGuideSp = getMFeedShowAirGuideSp();
        if (mFeedShowAirGuideSp != null && mFeedShowAirGuideSp.getBoolean("key_has_show_home_page_entrace_buubble", false)) {
            return;
        }
        IDouyinInfoInterface iDouyinInfoInterface = (IDouyinInfoInterface) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IDouyinInfoInterface.class);
        BdpLogger.d(this.mTAG, "tryShowEntranceBubble");
        iDouyinInfoInterface.tryShowEntranceBubble(getAppContext().getAppInfo().getAppId(), getAppContext().getAppInfo().getLaunchFrom(), new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.tryShowEntranceBubble.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                SharedPreferences.Editor editorEdit;
                SharedPreferences.Editor editorPutBoolean;
                String str3 = AwemeFeedWidgetServiceImpl.this.mTAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showBubble code:");
                sb.append(str2);
                BdpLogger.d(str3, StringBuilderCache.release(sb));
                if (i == 0) {
                    try {
                        SharedPreferences mFeedShowAirGuideSp2 = AwemeFeedWidgetServiceImpl.this.getMFeedShowAirGuideSp();
                        if (mFeedShowAirGuideSp2 != null && (editorEdit = mFeedShowAirGuideSp2.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("key_has_show_home_page_entrace_buubble", true)) != null) {
                            editorPutBoolean.apply();
                        }
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee16.AwemeFeedWidgetServiceImpl$tryShowEntranceBubble$1", "ores1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public final boolean checkoutSettings() {
        JSONObject jSONObjectLIZIZ;
        int i;
        SharedPreferences mFeedShowAirGuideSp;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_FEED_SIDEBAR_COMPONENT_CONFIG.toString())) == null || !jSONObjectLIZIZ.optBoolean("open", false)) {
            return false;
        }
        int iOptInt = jSONObjectLIZIZ.optInt("strategy", 0);
        this.a = iOptInt;
        if (iOptInt == FeedShowAirRule.DEFAULT.getRule()) {
            return false;
        }
        int iOptInt2 = jSONObjectLIZIZ.optInt("limit_count", -1);
        this.b = iOptInt2;
        if (iOptInt2 == -1) {
            return false;
        }
        if (iOptInt2 > 0) {
            this.d = Calendar.getInstance(TimeZone.getDefault()).get(6);
            SharedPreferences mFeedShowAirGuideSp2 = getMFeedShowAirGuideSp();
            if (mFeedShowAirGuideSp2 != null) {
                i = mFeedShowAirGuideSp2.getInt(String.valueOf(this.d), 0);
            } else {
                i = 0;
            }
            this.c = i;
            if (i == 0 && (mFeedShowAirGuideSp = getMFeedShowAirGuideSp()) != null && (editorEdit = mFeedShowAirGuideSp.edit()) != null && (editorClear = editorEdit.clear()) != null) {
                editorClear.apply();
            }
            if (this.c >= this.b) {
                return false;
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectLIZIZ.optJSONArray("launch_from");
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (Intrinsics.areEqual(jSONArrayOptJSONArray.opt(i2), schemeInfo.getLaunchFrom())) {
                this.mStartTime = SystemClock.elapsedRealtime();
                this.e = jSONObjectLIZIZ.optInt("ad_count", 0);
                this.f = jSONObjectLIZIZ.optLong("play_game_duration", 20L);
                String strOptString = jSONObjectLIZIZ.optString("component_text", "找到玩过的小游戏");
                Intrinsics.checkNotNullExpressionValue(strOptString, "settings.optString(\"component_text\", \"找到玩过的小游戏\")");
                this.g = strOptString;
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService
    public void firstPaintShow() {
        if (((Boolean) this.h.getValue()).booleanValue()) {
            int i = this.a;
            if (i == FeedShowAirRule.TARGET_USER_AND_AD_AND_EXIT_GAME.getRule()) {
                BdpPool.postLogic(0L, new Runnable() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl$getServerData$1
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r4v0, types: [X.0IfV, com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsTargetUserRequester] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        HashMap map = new HashMap();
                        String appId = HostAppInfoUtil.getInstance().getAppId();
                        Intrinsics.checkNotNullExpressionValue(appId, "hostApp.appId");
                        map.put("aid", appId);
                        String appId2 = this.a.getAppContext().getAppInfo().getAppId();
                        if (appId2 == null) {
                            return;
                        }
                        map.put("mp_id", appId2);
                        ?? r4 = new AbsTargetUserRequester(this.a.getAppContext()) { // from class: X.0IfV
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(appContext);
                                Intrinsics.checkNotNullParameter(appContext, "appContext");
                            }
                        };
                        Chain<Object> chainCreate = Chain.Companion.create();
                        chainCreate.runOnIO();
                        Chain<N> map2 = chainCreate.map(new ALambdaS587S0200000_11((C476420IfV) r4, (C476420IfV) map, (HashMap<String, String>) 161));
                        map2.onLifecycle(r4.appContext);
                        map2.map(new ALambdaS948S0100000_11(this.a, 365)).start(null);
                    }
                });
            } else if (i == FeedShowAirRule.TARGET_USER_AND_AD_AND_PLAY_AND_EXIT_GAME.getRule()) {
                long j = this.f;
                if (j > 15) {
                    BdpPool.postLogic(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl$getServerData$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r4v0, types: [X.0IfV, com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsTargetUserRequester] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            HashMap map = new HashMap();
                            String appId = HostAppInfoUtil.getInstance().getAppId();
                            Intrinsics.checkNotNullExpressionValue(appId, "hostApp.appId");
                            map.put("aid", appId);
                            String appId2 = this.a.getAppContext().getAppInfo().getAppId();
                            if (appId2 == null) {
                                return;
                            }
                            map.put("mp_id", appId2);
                            ?? r4 = new AbsTargetUserRequester(this.a.getAppContext()) { // from class: X.0IfV
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(appContext);
                                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                                }
                            };
                            Chain<Object> chainCreate = Chain.Companion.create();
                            chainCreate.runOnIO();
                            Chain<N> map2 = chainCreate.map(new ALambdaS587S0200000_11((C476420IfV) r4, (C476420IfV) map, (HashMap<String, String>) 161));
                            map2.onLifecycle(r4.appContext);
                            map2.map(new ALambdaS948S0100000_11(this.a, 365)).start(null);
                        }
                    });
                } else if (j > 10) {
                    BdpPool.postLogic(5000L, new Runnable() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl$getServerData$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r4v0, types: [X.0IfV, com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsTargetUserRequester] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            HashMap map = new HashMap();
                            String appId = HostAppInfoUtil.getInstance().getAppId();
                            Intrinsics.checkNotNullExpressionValue(appId, "hostApp.appId");
                            map.put("aid", appId);
                            String appId2 = this.a.getAppContext().getAppInfo().getAppId();
                            if (appId2 == null) {
                                return;
                            }
                            map.put("mp_id", appId2);
                            ?? r4 = new AbsTargetUserRequester(this.a.getAppContext()) { // from class: X.0IfV
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(appContext);
                                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                                }
                            };
                            Chain<Object> chainCreate = Chain.Companion.create();
                            chainCreate.runOnIO();
                            Chain<N> map2 = chainCreate.map(new ALambdaS587S0200000_11((C476420IfV) r4, (C476420IfV) map, (HashMap<String, String>) 161));
                            map2.onLifecycle(r4.appContext);
                            map2.map(new ALambdaS948S0100000_11(this.a, 365)).start(null);
                        }
                    });
                } else {
                    BdpPool.postLogic(0L, new Runnable() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl$getServerData$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r4v0, types: [X.0IfV, com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsTargetUserRequester] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            HashMap map = new HashMap();
                            String appId = HostAppInfoUtil.getInstance().getAppId();
                            Intrinsics.checkNotNullExpressionValue(appId, "hostApp.appId");
                            map.put("aid", appId);
                            String appId2 = this.a.getAppContext().getAppInfo().getAppId();
                            if (appId2 == null) {
                                return;
                            }
                            map.put("mp_id", appId2);
                            ?? r4 = new AbsTargetUserRequester(this.a.getAppContext()) { // from class: X.0IfV
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(appContext);
                                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                                }
                            };
                            Chain<Object> chainCreate = Chain.Companion.create();
                            chainCreate.runOnIO();
                            Chain<N> map2 = chainCreate.map(new ALambdaS587S0200000_11((C476420IfV) r4, (C476420IfV) map, (HashMap<String, String>) 161));
                            map2.onLifecycle(r4.appContext);
                            map2.map(new ALambdaS948S0100000_11(this.a, 365)).start(null);
                        }
                    });
                }
            }
        }
        JSONObject mShrinkSettings = getMShrinkSettings();
        if (mShrinkSettings != null && mShrinkSettings.optBoolean("use_new_thumbnail")) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 389));
        }
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.o);
    }

    public final void tryToShowAirWidget() {
        int i;
        int i2;
        SharedPreferences.Editor editorEdit;
        if (!((Boolean) this.h.getValue()).booleanValue()) {
            return;
        }
        int i3 = this.b;
        if (i3 > 0 && this.c >= i3) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartTime;
        int showVideoAdCount = ((AdContextService) getAppContext().getService(AdContextService.class)).getShowVideoAdCount();
        boolean z = this.n;
        if (showVideoAdCount > 1) {
            i = 1;
        } else {
            i = 0;
        }
        if (jElapsedRealtime > 20000) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        BdpAppContext appContext = getAppContext();
        int i4 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_sidebar_deformation_qualification_exit_request_result", appContext, null, null);
        c473260IaP.LIZ.kv("is_qualified", Integer.valueOf(z ? 1 : 0));
        c473260IaP.LIZ.kv("is_2ad", Integer.valueOf(i));
        c473260IaP.LIZ.kv("is_20s", Integer.valueOf(i2));
        c473260IaP.LIZ.kv("ad_count", Integer.valueOf(showVideoAdCount));
        c473260IaP.LIZ.kv("duration", Long.valueOf(jElapsedRealtime));
        c473260IaP.LIZ();
        int i5 = this.a;
        if (i5 == FeedShowAirRule.DEFAULT.getRule()) {
            showAirGuideWidget(z ? 1 : 0, i, i2, showVideoAdCount, jElapsedRealtime);
        } else if (i5 == FeedShowAirRule.TARGET_USER_AND_AD_AND_EXIT_GAME.getRule()) {
            if (showVideoAdCount < this.e && !this.n) {
                return;
            } else {
                showAirGuideWidget(z ? 1 : 0, i, i2, showVideoAdCount, jElapsedRealtime);
            }
        } else if (i5 == FeedShowAirRule.TARGET_USER_AND_AD_AND_PLAY_AND_EXIT_GAME.getRule()) {
            if (jElapsedRealtime < this.f * 1000) {
                return;
            }
            if (showVideoAdCount < this.e && !this.n) {
                return;
            } else {
                showAirGuideWidget(z ? 1 : 0, i, i2, showVideoAdCount, jElapsedRealtime);
            }
        } else if (i5 == FeedShowAirRule.EXIT_GAME.getRule()) {
            showAirGuideWidget(z ? 1 : 0, i, i2, showVideoAdCount, jElapsedRealtime);
        } else if (i5 == FeedShowAirRule.PLAY_AND_EXIT_GAME.getRule()) {
            if (jElapsedRealtime < this.f * 1000) {
                return;
            } else {
                showAirGuideWidget(z ? 1 : 0, i, i2, showVideoAdCount, jElapsedRealtime);
            }
        }
        if (this.b > 0) {
            this.c++;
            SharedPreferences mFeedShowAirGuideSp = getMFeedShowAirGuideSp();
            if (mFeedShowAirGuideSp != null && (editorEdit = mFeedShowAirGuideSp.edit()) != null) {
                editorEdit.putInt(String.valueOf(this.d), this.c);
                editorEdit.apply();
            }
        }
    }

    public final void setMNeedGuidance(boolean z) {
        this.n = z;
    }

    public final void showShrinkAnimation(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            return;
        }
        ((IDouyinInfoInterface) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IDouyinInfoInterface.class)).tryShowEntranceGuideAnim(getAppContext().getAppInfo().getAppId(), filePath, new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.showShrinkAnimation.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 0) {
                    BdpAppContext appContext = AwemeFeedWidgetServiceImpl.this.getAppContext();
                    int i2 = C482310Ip0.LIZIZ;
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_exit_homepage_lottie_show", appContext, null, null);
                    c473260IaPLIZ.LIZ.kv("mp_id", appContext.getAppInfo().getAppId());
                    c473260IaPLIZ.LIZ.kv("mp_name", appContext.getAppInfo().getAppName());
                    c473260IaPLIZ.LIZ.kv("launch_from", appContext.getAppInfo().getLaunchFrom());
                    c473260IaPLIZ.LIZ.kv("location", appContext.getAppInfo().getLocation());
                    c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, appContext.getAppInfo().getScene());
                    c473260IaPLIZ.LIZ();
                    return;
                }
                if (i == 1 || i == 2) {
                    return;
                }
                AwemeFeedWidgetServiceImpl.this.tryToShowAirWidget();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0IsT] */
    public AwemeFeedWidgetServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mTAG = "FeedShowAirGuideServiceImpl";
        this.b = -1;
        this.g = "找到玩过的小游戏";
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 387));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(331));
        this.f8302m = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 388));
        this.onForeground = true;
        this.o = new InterfaceC486690Iw4() { // from class: X.0IsT
            @Override // X.InterfaceC486690Iw4
            public final void onBackgroundOverLimitTime() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onBackground() {
                this.LIZ.onForeground = false;
            }

            @Override // X.InterfaceC486690Iw4
            public final void onForeground() {
                AwemeFeedWidgetServiceImpl awemeFeedWidgetServiceImpl = this.LIZ;
                awemeFeedWidgetServiceImpl.onForeground = true;
                awemeFeedWidgetServiceImpl.mStartTime = SystemClock.elapsedRealtime();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void exitGame(android.app.Activity r4, android.graphics.Bitmap r5) {
        /*
            r3 = this;
            boolean r0 = r3.onForeground
            if (r0 != 0) goto L5
            return
        L5:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.getAppContext()
            java.lang.Class<com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService> r0 = com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService r0 = (com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService) r0
            boolean r0 = r0.hasUpdateRecentlyUsedRecord()
            if (r0 != 0) goto L18
            return
        L18:
            if (r4 == 0) goto L3a
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r3.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r2 = r0.getSchemeInfo()
            if (r2 == 0) goto L36
            org.json.JSONObject r1 = r3.getMShrinkSettings()
            if (r1 == 0) goto L41
            java.lang.String r0 = "enable"
            boolean r0 = r1.optBoolean(r0)
            if (r0 != 0) goto L41
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L3d
        L3a:
            r3.tryToShowAirWidget()
        L3d:
            r3.tryShowEntranceBubble()
            return
        L41:
            kotlin.Lazy r0 = r3.f8302m
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = r2.getLaunchFrom()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L57
            r3.tryToShowAirWidget()
            goto L36
        L57:
            kotlin.jvm.internal.ALambdaS285S0300000_11 r1 = new kotlin.jvm.internal.ALambdaS285S0300000_11
            r0 = 32
            r1.<init>(r3, r5, r4, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r1)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.exitGame(android.app.Activity, android.graphics.Bitmap):void");
    }

    public final void prepareShrinkAnimationImage(Bitmap bitmap, File file) {
        FileOutputStream fileOutputStream;
        if (getMFeedShrinkImagePath() != null) {
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream2 != null) {
                    }
                    throw th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.fee16.awe27", "pre2shraniim", "java/lang/Exception", ProfileManager.VERSION);
                    String str = this.mTAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepareShrinkAnimationImage close OutputStream error:");
                    sb.append(e.getMessage());
                    BdpLogger.e(str, StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee16.awe27", "pre2shraniim", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = this.mTAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepareShrinkAnimationImage compress error:");
                sb2.append(e.getMessage());
                BdpLogger.e(str2, StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception e4) {
                        e = e4;
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee16.awe27", "pre2shraniim", "java/lang/Exception", ProfileManager.VERSION);
                        String str3 = this.mTAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("prepareShrinkAnimationImage close OutputStream error:");
                        sb3.append(e.getMessage());
                        BdpLogger.e(str3, StringBuilderCache.release(sb3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.mi.me.m.fee16.awe27", "pre2shraniim", "java/lang/Exception", ProfileManager.VERSION);
                    String str4 = this.mTAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("prepareShrinkAnimationImage close OutputStream error:");
                    sb4.append(e5.getMessage());
                    BdpLogger.e(str4, StringBuilderCache.release(sb4));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
        }
    }

    public final void showAirGuideWidget(final int i, final int i2, final int i3, final int i4, final long j) {
        ((IDouyinInfoInterface) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IDouyinInfoInterface.class)).tryShowEntranceCaption(this.g, new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.showAirGuideWidget.1
            /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(int r25, java.lang.String r26, java.lang.String r27) {
                /*
                    r24 = this;
                    r6 = r27
                    r0 = r24
                    if (r6 == 0) goto L83
                    com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl r5 = com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.this
                    int r9 = r2
                    int r10 = r3
                    int r11 = r4
                    int r12 = r5
                    long r13 = r6
                    r15 = 0
                    r1 = 1
                    r4 = r25
                    if (r4 != 0) goto L21
                    com.bytedance.bdp.appbase.context.BdpAppContext r8 = r5.getAppContext()     // Catch: java.lang.NumberFormatException -> L51
                    r3 = 1
                    X.C482310Ip0.LJJJJ(r8, r9, r10, r11, r12, r13, r15)     // Catch: java.lang.NumberFormatException -> L4f
                    goto L7f
                L21:
                    r3 = 1
                    java.lang.String r7 = r5.mTAG     // Catch: java.lang.NumberFormatException -> L4f
                    java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.NumberFormatException -> L4f
                    java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.NumberFormatException -> L4f
                    java.lang.String r1 = "code:"
                    r8.append(r1)     // Catch: java.lang.NumberFormatException -> L4f
                    r8.append(r4)     // Catch: java.lang.NumberFormatException -> L4f
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r8)     // Catch: java.lang.NumberFormatException -> L4f
                    r2[r15] = r1     // Catch: java.lang.NumberFormatException -> L4f
                    com.bytedance.bdp.appbase.base.log.BdpLogger.e(r7, r2)     // Catch: java.lang.NumberFormatException -> L4f
                    com.bytedance.bdp.appbase.context.BdpAppContext r16 = r5.getAppContext()     // Catch: java.lang.NumberFormatException -> L4f
                    r17 = r9
                    r18 = r10
                    r19 = r11
                    r20 = r12
                    r21 = r13
                    r23 = r4
                    X.C482310Ip0.LJJJJ(r16, r17, r18, r19, r20, r21, r23)     // Catch: java.lang.NumberFormatException -> L4f
                    goto L7f
                L4f:
                    r8 = move-exception
                    goto L53
                L51:
                    r8 = move-exception
                    r3 = 1
                L53:
                    java.lang.String r7 = "java/lang/NumberFormatException"
                    java.lang.String r4 = "1"
                    java.lang.String r2 = "c.mi.me.m.fee16.AwemeFeedWidgetServiceImpl$showAirGuideWidget$1"
                    java.lang.String r1 = "ores1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r2, r1, r7, r4)
                    java.lang.String r4 = r5.mTAG
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r1 = "NumberFormatException:"
                    r2.append(r1)
                    r2.append(r6)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    r3[r15] = r1
                    com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r3)
                    com.bytedance.bdp.appbase.context.BdpAppContext r8 = r5.getAppContext()
                    r15 = -1
                    X.C482310Ip0.LJJJJ(r8, r9, r10, r11, r12, r13, r15)
                L7f:
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE
                    if (r1 != 0) goto L97
                L83:
                    com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl r1 = com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.this
                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r1.getAppContext()
                    int r2 = r2
                    int r3 = r3
                    int r4 = r4
                    int r5 = r5
                    long r6 = r6
                    r8 = -1
                    X.C482310Ip0.LJJJJ(r1, r2, r3, r4, r5, r6, r8)
                L97:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl.AnonymousClass1.onResponse(int, java.lang.String, java.lang.String):void");
            }
        });
        BdpAppContext appContext = getAppContext();
        int i5 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_sidebar_deformation_component_trigger", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("is_qualified", Integer.valueOf(i));
        c473260IaPLIZ.LIZ.kv("is_2ad", Integer.valueOf(i2));
        c473260IaPLIZ.LIZ.kv("is_20s", Integer.valueOf(i3));
        c473260IaPLIZ.LIZ.kv("ad_count", Integer.valueOf(i4));
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
        c473260IaPLIZ.LIZ();
    }
}
