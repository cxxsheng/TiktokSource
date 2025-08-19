package com.bytedance.ug.sdk.luckydog.tokenunion;

import X.C2126108Em;
import X.C461020Hvl;
import X.C461090Hvs;
import X.C461140Hvx;
import X.C461160Hvz;
import X.C461170Hw0;
import X.C461200Hw3;
import X.C461210Hw4;
import X.C461220Hw5;
import X.C461330HwG;
import X.C461390HwM;
import X.C461400HwN;
import X.C461420HwP;
import X.C461430HwQ;
import X.C461440HwR;
import X.C461460HwT;
import X.C461510HwY;
import X.C461520HwZ;
import X.C461530Hwa;
import X.C461540Hwb;
import X.C461590Hwg;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenUnionDepend;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionCompatibleHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.interceptor.TokenUnionInterceptor;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.model.TokenUnionConfig;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimerTask;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TokenUnionSDK {
    public static volatile boolean LIZ;

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        RetrofitUtils.addInterceptor(new TokenUnionInterceptor());
    }

    public static void onAccountBindUpdate() {
        TokenUnionManager tokenUnionManager = TokenUnionManager.getInstance();
        tokenUnionManager.getClass();
        C461510HwY.LIZIZ("TokenUnionManager", "onAccountBindUpdate() on call;");
        TokenUnionHelper.getInstance().LIZIZ();
        tokenUnionManager.LJIIIIZZ();
    }

    public static void notifyFocusEvent() {
        List<String> clipBoardText;
        C461160Hvz c461160Hvz = C461090Hvs.LIZ;
        if (!c461160Hvz.LIZJ) {
            C461510HwY.LIZIZ("DataUnionConfigManager", "setHasFocus() on call");
            c461160Hvz.LIZJ = true;
            if (c461160Hvz.LIZLLL != null) {
                ITokenUnionDepend iTokenUnionDepend = TokenUnionConfigManager.getInstance().LIZ;
                if (iTokenUnionDepend != null) {
                    clipBoardText = iTokenUnionDepend.getClipBoardText();
                } else {
                    clipBoardText = null;
                }
                C461510HwY.LIZIZ("DataUnionConfigManager", "setHasFocus(); 获取到剪切板，且callback开始回调；");
                ((C461140Hvx) c461160Hvz.LIZLLL).LIZ(clipBoardText);
                c461160Hvz.LIZLLL = null;
            }
        }
    }

    public static Map<String, String> getAccountAllData() {
        TokenUnionHelper tokenUnionHelper = TokenUnionHelper.getInstance();
        tokenUnionHelper.getClass();
        HashMap map = new HashMap();
        map.put("act_token", TokenUnionManager.getInstance().getDeviceTokenLocal());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = tokenUnionHelper.LIZJ;
        if (!TextUtils.isEmpty(tokenUnionHelper.LIZJ)) {
            try {
                JSONObject jSONObject = new JSONObject(tokenUnionHelper.LIZJ);
                jSONObject.put("act_token", TokenUnionManager.getInstance().getDeviceTokenLocal());
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.h.TokenUnionHelper", "getAccountAllData", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZ("TokenUnionHelper", th.getLocalizedMessage());
            }
        }
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = tokenUnionHelper.LIZJ;
        }
        map.put("act_common", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return map;
    }

    public static void syncTokenToClipboard() {
        String strLIZLLL = TokenUnionManager.getInstance().LIZLLL();
        if (!TextUtils.isEmpty(strLIZLLL)) {
            C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTokenToClipboard() on call; mInit = ");
            sb.append(c461210Hw4.LIZIZ);
            C461510HwY.LIZIZ("DataUnionManager", StringBuilderCache.release(sb));
            if (c461210Hw4.LIZIZ) {
                Set hashSet = C461090Hvs.LIZ.LIZIZ;
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                if (hashSet.contains(DataUnionStrategy.UNION_CLIPBOARD)) {
                    C461200Hw3.LIZ.getClass();
                    C461510HwY.LIZIZ("DataUnionHelper", "setTokenToClipboard()");
                    Context context = c461210Hw4.LIZ;
                    if (context != null) {
                        String strLIZIZ = C461170Hw0.LIZ(context).LIZIZ(strLIZLLL);
                        if (TextUtils.isEmpty(strLIZIZ)) {
                            C461510HwY.LIZIZ("DataUnionHelper", "setTokenToClipboard() value = null; return");
                            return;
                        }
                        String upperCase = strLIZLLL.toUpperCase();
                        String str = new String(C461020Hvl.LIZIZ(strLIZIZ));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(upperCase);
                        sb2.append(str);
                        sb2.append(upperCase);
                        String strRelease = StringBuilderCache.release(sb2);
                        ITokenUnionDepend iTokenUnionDepend = TokenUnionConfigManager.getInstance().LIZ;
                        if (iTokenUnionDepend == null) {
                            return;
                        }
                        iTokenUnionDepend.setClipBoardText("", strRelease, true);
                    }
                }
            }
        }
    }

    public static void putCommonParams(Map<String, String> map) {
        C461400HwN.LIZJ(map);
        if (!C461400HwN.LIZIZ(map)) {
            C461510HwY.LIZ("NetworkManager", "tryPutCommonParams() 通参存在空");
            C461430HwQ.LIZ("putCommon", "", map);
        }
    }

    public static String getActHash(String str) {
        List<C461440HwR> activityInfoList;
        TokenUnionHelper tokenUnionHelper = TokenUnionHelper.getInstance();
        tokenUnionHelper.getClass();
        if (TextUtils.isEmpty(str) || (activityInfoList = tokenUnionHelper.getActivityInfoList()) == null || activityInfoList.size() <= 0) {
            return "";
        }
        for (C461440HwR c461440HwR : activityInfoList) {
            if (c461440HwR != null && str.equals(c461440HwR.LIZ)) {
                return c461440HwR.LIZIZ;
            }
        }
        return "";
    }

    public static void onAccountRefresh(boolean z) {
        TokenUnionManager tokenUnionManager = TokenUnionManager.getInstance();
        tokenUnionManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountRefresh() on call; isLogin = ");
        sb.append(z);
        C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb));
        TokenUnionHelper.getInstance().LIZIZ();
        tokenUnionManager.LJIIIIZZ();
    }

    public static boolean checkNeedInterceptUrl(String str) {
        String path;
        if (!TokenUnionManager.getInstance().LIZ || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            path = Uri.parse(str).getPath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.n.net20", "checkNeedInterceptUrl", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("NetworkUtil", th.getLocalizedMessage());
            path = null;
        }
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        if ("/luckycat/activity/apply_token/".equals(path)) {
            C461510HwY.LIZIZ("NetworkUtil", "checkNeedIntercept() path is apply_token return 不拦截");
            return false;
        }
        int iLIZJ = C461390HwM.LIZJ(str);
        if (iLIZJ == 0) {
            return false;
        }
        if (iLIZJ != 1 && !C461390HwM.LIZLLL(path)) {
            return false;
        }
        return true;
    }

    public static void addTokenInitListener(ITokenInitListener iTokenInitListener) {
        C461420HwP c461420HwP = C461540Hwb.LIZ;
        synchronized (c461420HwP) {
            C461510HwY.LIZIZ("TokenUnionStatusManager", "addTokenInitListener() on call");
            if (iTokenInitListener == null) {
                C461510HwY.LIZ("TokenUnionStatusManager", "addTokenInitListener() listener is null; return 为空返回");
                return;
            }
            if (c461420HwP.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addTokenInitListener() 回调onTokenSuccess(), listener.name = ");
                sb.append(iTokenInitListener.getClass().getName());
                C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb));
                iTokenInitListener.onTokenSuccess(c461420HwP.LIZIZ);
            }
            if (c461420HwP.LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addTokenInitListener() 回调onCommonPramsFirstSuccess(), listener.name = ");
                sb2.append(iTokenInitListener.getClass().getName());
                C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb2));
                iTokenInitListener.onCommonPramsFirstSuccess();
            }
            if (c461420HwP.LIZLLL) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("addTokenInitListener() 回调onUpdateCommonPrams(), listener.name = ");
                sb3.append(iTokenInitListener.getClass().getName());
                C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb3));
                iTokenInitListener.onUpdateCommonPrams();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("addTokenInitListener() 加入监听列表 listener.name = ");
            sb4.append(iTokenInitListener.getClass().getName());
            C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb4));
            if (!c461420HwP.LJ.contains(iTokenInitListener)) {
                c461420HwP.LJ.add(iTokenInitListener);
            }
        }
    }

    public static void onAppSettingsUpdate(final JSONObject jSONObject) {
        boolean z;
        final TokenUnionManager tokenUnionManager = TokenUnionManager.getInstance();
        synchronized (tokenUnionManager) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAppSettingsUpdate is called; mInit = ");
            sb.append(tokenUnionManager.LIZ);
            sb.append(" appSettings == null ? ");
            if (jSONObject == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb));
            if (jSONObject != null) {
                if (C2126108Em.LIZ()) {
                    TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0HwS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            JSONObject jSONObjectLIZ = C461330HwG.LIZ(jSONObject);
                            C461540Hwb.LIZ.LIZ(jSONObjectLIZ, jSONObjectLIZ.optBoolean("enable_apply_token", false));
                        }
                    });
                } else {
                    JSONObject jSONObjectLIZ = C461330HwG.LIZ(jSONObject);
                    C461540Hwb.LIZ.LIZ(jSONObjectLIZ, jSONObjectLIZ.optBoolean("enable_apply_token", false));
                }
                if (jSONObject.has("sdk_key_LuckyDog")) {
                    if (!tokenUnionManager.LIZ) {
                        tokenUnionManager.LJIIIIZZ = jSONObject;
                        C461510HwY.LIZIZ("TokenUnionManager", "onAppSettingsUpdate() 没有初始化,pending整个appSettings，返回");
                        return;
                    }
                    final TokenUnionConfigManager tokenUnionConfigManager = TokenUnionConfigManager.getInstance();
                    if (!tokenUnionConfigManager.LIZJ) {
                        C461510HwY.LIZIZ("TokenUnionConfigManager", "onAppSettingsUpdate() 没有初始化，return");
                    } else {
                        C461510HwY.LIZIZ("TokenUnionConfigManager", "onAppSettingsUpdate() on call;");
                        if (C2126108Em.LIZ()) {
                            tokenUnionConfigManager.LIZIZ(new Runnable() { // from class: X.0HwV
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    tokenUnionConfigManager.LJIIIIZZ(jSONObject);
                                }
                            });
                        } else {
                            tokenUnionConfigManager.LJIIIIZZ(jSONObject);
                        }
                    }
                    if (!tokenUnionManager.LIZIZ) {
                        tokenUnionManager.LJIIIIZZ = jSONObject;
                        C461510HwY.LIZIZ("TokenUnionManager", "onAppSettingsUpdate() mInitDeviceId 没有初始化，返回");
                        return;
                    } else {
                        if (C2126108Em.LIZ()) {
                            TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0HwW
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    tokenUnionManager.LIZIZ(jSONObject);
                                }
                            });
                        } else {
                            tokenUnionManager.LIZIZ(jSONObject);
                        }
                        return;
                    }
                }
            }
            C461510HwY.LIZIZ("TokenUnionManager", "onAppSettingsUpdate() 不包含dog的配置，return");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0HwO, java.util.TimerTask] */
    public static void init(Context context, TokenUnionConfig tokenUnionConfig) {
        String deviceId;
        final TokenUnionManager tokenUnionManager = TokenUnionManager.getInstance();
        if (tokenUnionConfig != null) {
            tokenUnionManager.getClass();
        }
        if (!tokenUnionManager.LIZ) {
            if (tokenUnionConfig == null) {
                C461510HwY.LIZIZ("TokenUnionManager", "init() config is null, return;");
                return;
            }
            tokenUnionManager.LJII = context;
            final TokenUnionConfigManager tokenUnionConfigManager = TokenUnionConfigManager.getInstance();
            final JSONObject jSONObject = tokenUnionManager.LJIIIIZZ;
            if (!tokenUnionConfigManager.LIZJ) {
                tokenUnionConfigManager.LIZJ = true;
                tokenUnionConfigManager.LIZ = tokenUnionConfig.LIZ;
                tokenUnionConfigManager.LIZIZ = tokenUnionConfig.LIZIZ;
                tokenUnionConfigManager.LIZLLL = tokenUnionConfig.LIZLLL;
                tokenUnionConfigManager.LJ = tokenUnionConfig.LIZJ;
                tokenUnionConfigManager.LJFF = tokenUnionConfig.LJ;
                tokenUnionConfigManager.LJIIJ = tokenUnionConfig.LJFF;
                TokenUnionCompatibleHelper tokenUnionCompatibleHelper = TokenUnionCompatibleHelper.getInstance();
                synchronized (tokenUnionCompatibleHelper) {
                    if (!tokenUnionCompatibleHelper.LIZ) {
                        tokenUnionCompatibleHelper.LIZ = true;
                        tokenUnionCompatibleHelper.LJFF = context;
                        tokenUnionCompatibleHelper.LIZIZ = C461590Hwg.LIZ().LIZIZ("compat_act_token_key");
                        if (!TextUtils.isEmpty(tokenUnionCompatibleHelper.LIZIZ)) {
                            tokenUnionCompatibleHelper.LIZJ = C461170Hw0.LIZ(tokenUnionCompatibleHelper.LJFF).LIZIZ(tokenUnionCompatibleHelper.LIZIZ);
                        }
                        tokenUnionCompatibleHelper.LIZLLL = C461590Hwg.LIZ().LIZIZ("compat_act_base");
                        tokenUnionCompatibleHelper.LJ = C461590Hwg.LIZ().LIZIZ("compat_act_data");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init() finish; mActTokenKey = ");
                        sb.append(tokenUnionCompatibleHelper.LIZIZ);
                        sb.append(", mActToken = ");
                        sb.append(tokenUnionCompatibleHelper.LIZJ);
                        sb.append(", mActBase = ");
                        sb.append(tokenUnionCompatibleHelper.LIZLLL);
                        sb.append(", mActData = ");
                        sb.append(tokenUnionCompatibleHelper.LJ);
                        C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb));
                    }
                }
                if (C2126108Em.LIZ()) {
                    tokenUnionConfigManager.LIZIZ(new Runnable() { // from class: X.0HwU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            tokenUnionConfigManager.LIZ(jSONObject);
                        }
                    });
                } else {
                    tokenUnionConfigManager.LIZ(jSONObject);
                }
            }
            C461510HwY.LIZIZ("TokenUnionManager", "init() start");
            tokenUnionManager.LIZ = true;
            ITokenUnionDepend iTokenUnionDepend = TokenUnionConfigManager.getInstance().LIZ;
            if (iTokenUnionDepend != null) {
                deviceId = iTokenUnionDepend.getDeviceId();
            } else {
                deviceId = "";
            }
            if (!TextUtils.isEmpty(deviceId)) {
                if (C2126108Em.LIZ()) {
                    TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0HwX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            tokenUnionManager.LJI();
                        }
                    });
                    return;
                } else {
                    tokenUnionManager.LJI();
                    return;
                }
            }
            C461460HwT c461460HwT = C461530Hwa.LIZ;
            C461520HwZ c461520HwZ = new C461520HwZ(tokenUnionManager);
            c461460HwT.LIZ = new PthreadTimer("TokenUnionSDK_ConfigUpdateManager");
            c461460HwT.LIZJ = c461520HwZ;
            ?? r1 = new TransmitTimerTask() { // from class: X.0HwO
                public CallbackRunnable _d_p;
                public final /* synthetic */ C461460HwT b = C461530Hwa.LIZ;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    String deviceId2;
                    ITokenUnionDepend iTokenUnionDepend2 = TokenUnionConfigManager.getInstance().LIZ;
                    if (iTokenUnionDepend2 != null) {
                        deviceId2 = iTokenUnionDepend2.getDeviceId();
                    } else {
                        deviceId2 = "";
                    }
                    if (TextUtils.isEmpty(deviceId2)) {
                        return;
                    }
                    TokenUnionConfigManager.getInstance().LJ(3, "ConfigUpdateManager", "ConfigUpdateManager onConfigUpdate");
                    InterfaceC461560Hwd interfaceC461560Hwd = this.b.LIZJ;
                    if (interfaceC461560Hwd != null) {
                        ((C461520HwZ) interfaceC461560Hwd).LIZ.LJI();
                    }
                    C461460HwT c461460HwT2 = this.b;
                    PthreadTimer pthreadTimer = c461460HwT2.LIZ;
                    if (pthreadTimer != null) {
                        pthreadTimer.cancel();
                        c461460HwT2.LIZ = null;
                    }
                    C461410HwO c461410HwO = c461460HwT2.LIZIZ;
                    if (c461410HwO != null) {
                        c461410HwO.cancel();
                        c461460HwT2.LIZIZ = null;
                    }
                }
            };
            c461460HwT.LIZIZ = r1;
            c461460HwT.LIZ.schedule((TimerTask) r1, 0L, 100L);
        }
    }
}
