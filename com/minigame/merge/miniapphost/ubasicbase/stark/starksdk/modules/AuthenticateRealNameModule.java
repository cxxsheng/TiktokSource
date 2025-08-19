package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.AuthenticateRealNameModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AuthenticateRealNameModule implements IBridgeModule {
    public static final Pair<Integer, String> LIZIZ = new Pair<>(92, "empty aid or appId");
    public static final Pair<Integer, String> LIZJ = new Pair<>(21100, "no user login");
    public static final Pair<Integer, String> LIZLLL = new Pair<>(21101, "user reject");
    public static final Pair<Integer, String> LJ;
    public static final Pair<Integer, String> LJFF;
    public static final Pair<Integer, String> LJI;
    public static final Pair<Integer, String> LJII;
    public static final Pair<Integer, String> LJIIIIZZ;
    public final BdpAppContext LIZ;

    public final BdpAppContext getMAppContext() {
        return this.LIZ;
    }

    static {
        new Pair(21102, "no user tap action");
        LJ = new Pair<>(21103, "user already verified");
        LJFF = new Pair<>(21110, "network error");
        LJI = new Pair<>(21111, "real name auth service fail %s");
        LJII = new Pair<>(21112, "real name auth data invalid");
        LJIIIIZZ = new Pair<>(21120, "internal error");
    }

    public AuthenticateRealNameModule(BdpAppContext mAppContext) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.LIZ = mAppContext;
    }

    @UNBridgeMethod
    public final void authenticateRealName(@UNBridgeParam final UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0wn5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String userId;
                String aid = HostAppInfoUtil.getInstance().getAppId();
                String appId = this.a.getMAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                if (aid != null && aid.length() != 0 && appId.length() != 0) {
                    HostAppUserInfo hostAppUserInfo = ((HostInfoService) this.a.getMAppContext().getService(HostInfoService.class)).getHostAppUserInfo();
                    String sessionId = ((PlatformService) this.a.getMAppContext().getService(PlatformService.class)).getPlatformSession(appId);
                    if (hostAppUserInfo.isLogin() && (userId = hostAppUserInfo.getUserId()) != null && userId.length() != 0 && sessionId != null && sessionId.length() != 0) {
                        AuthenticateRealNameModule authenticateRealNameModule = this.a;
                        Intrinsics.checkNotNullExpressionValue(aid, "aid");
                        Intrinsics.checkNotNullExpressionValue(sessionId, "sessionId");
                        if (authenticateRealNameModule.isInValidVerified(aid, appId, sessionId, context)) {
                            return;
                        }
                        ContextService service = this.a.getMAppContext().getService(GameHealthService.class);
                        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr");
                        final UNBridgeContext uNBridgeContext = context;
                        ((AntiAddictionMgr) service).applyVerifyGuide("api", new InterfaceC1797940wmL() { // from class: X.0wn6
                            @Override // X.InterfaceC1797940wmL
                            public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                                String strRelease;
                                BdpLogger.d("AuthenticateModule", "API apply VerifyGuide Failed", Integer.valueOf(i));
                                if (i != 0) {
                                    if (i != 2) {
                                        if (jSONObject != null && jSONObject.has("__error__")) {
                                            int iOptInt = jSONObject.optInt("__error__");
                                            if (6 == iOptInt) {
                                                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                                                Pair<Integer, String> pair = AuthenticateRealNameModule.LJFF;
                                                uNBridgeContext2.callBackFailed(pair.getFirst().intValue(), pair.getSecond());
                                                return;
                                            } else if (50010 == iOptInt) {
                                                UNBridgeContext uNBridgeContext3 = uNBridgeContext;
                                                Pair<Integer, String> pair2 = AuthenticateRealNameModule.LJ;
                                                uNBridgeContext3.callBackFailed(pair2.getFirst().intValue(), pair2.getSecond());
                                                return;
                                            } else {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append('(');
                                                sb.append(iOptInt);
                                                sb.append(')');
                                                strRelease = StringBuilderCache.release(sb);
                                            }
                                        } else {
                                            strRelease = "";
                                        }
                                        UNBridgeContext uNBridgeContext4 = uNBridgeContext;
                                        Pair<Integer, String> pair3 = AuthenticateRealNameModule.LJI;
                                        int iIntValue = pair3.getFirst().intValue();
                                        String str = String.format(pair3.getSecond(), Arrays.copyOf(new Object[]{strRelease}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                        uNBridgeContext4.callBackFailed(iIntValue, str);
                                        return;
                                    }
                                    UNBridgeContext uNBridgeContext5 = uNBridgeContext;
                                    Pair<Integer, String> pair4 = AuthenticateRealNameModule.LIZLLL;
                                    uNBridgeContext5.callBackFailed(pair4.getFirst().intValue(), pair4.getSecond());
                                    return;
                                }
                                HashMap map = new HashMap();
                                map.put("state", "success");
                                uNBridgeContext.callBackResult(map);
                            }
                        });
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isLogin = ");
                    sb.append(hostAppUserInfo.isLogin());
                    sb.append(", userid = ");
                    sb.append(hostAppUserInfo.getUserId());
                    sb.append(", sessionid = ");
                    sb.append(sessionId);
                    BdpLogger.d("AuthenticateModule", StringBuilderCache.release(sb));
                    UNBridgeContext uNBridgeContext2 = context;
                    Pair<Integer, String> pair = AuthenticateRealNameModule.LIZJ;
                    uNBridgeContext2.callBackFailed(pair.getFirst().intValue(), pair.getSecond());
                    return;
                }
                UNBridgeContext uNBridgeContext3 = context;
                Pair<Integer, String> pair2 = AuthenticateRealNameModule.LIZIZ;
                uNBridgeContext3.callBackFailed(pair2.getFirst().intValue(), pair2.getSecond());
            }
        });
    }

    public final boolean isInValidVerified(String str, String str2, String str3, UNBridgeContext uNBridgeContext) {
        GameHealthService gameHealthService = (GameHealthService) this.LIZ.getService(GameHealthService.class);
        if (gameHealthService.isShipRealNameAuth()) {
            return true;
        }
        Boolean isUserVerifiedFromCache = gameHealthService.getIsUserVerifiedFromCache();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, isUserVerifiedFromCache)) {
            Pair<Integer, String> pair = LJ;
            uNBridgeContext.callBackFailed(pair.getFirst().intValue(), pair.getSecond());
            return true;
        }
        if (Intrinsics.areEqual(Boolean.FALSE, isUserVerifiedFromCache)) {
            return false;
        }
        JSONObject jSONObjectRequestIsUserVerified = ((GameHealthService) this.LIZ.getService(GameHealthService.class)).requestIsUserVerified(str, str2, str3);
        if (jSONObjectRequestIsUserVerified == null) {
            Pair<Integer, String> pair2 = LJIIIIZZ;
            uNBridgeContext.callBackFailed(pair2.getFirst().intValue(), pair2.getSecond());
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authenticate  result = ");
        sb.append(jSONObjectRequestIsUserVerified);
        sb.append(' ');
        BdpLogger.d("AuthenticateModule", StringBuilderCache.release(sb));
        if (jSONObjectRequestIsUserVerified.has("__error__")) {
            if (3 == jSONObjectRequestIsUserVerified.optInt("__error__")) {
                Pair<Integer, String> pair3 = LJFF;
                uNBridgeContext.callBackFailed(pair3.getFirst().intValue(), pair3.getSecond());
                return true;
            }
            Pair<Integer, String> pair4 = LJIIIIZZ;
            uNBridgeContext.callBackFailed(pair4.getFirst().intValue(), pair4.getSecond());
            return true;
        }
        int iOptInt = jSONObjectRequestIsUserVerified.optInt("errcode");
        JSONObject jSONObjectOptJSONObject = jSONObjectRequestIsUserVerified.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("isVerified")) {
            if (iOptInt != 0) {
                Pair<Integer, String> pair5 = LJI;
                int iIntValue = pair5.getFirst().intValue();
                String second = pair5.getSecond();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('(');
                sb2.append(iOptInt);
                sb2.append(')');
                String str4 = String.format(second, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                uNBridgeContext.callBackFailed(iIntValue, str4);
                return true;
            }
            if (!Intrinsics.areEqual(bool, Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("isVerified")))) {
                return false;
            }
            Pair<Integer, String> pair6 = LJ;
            uNBridgeContext.callBackFailed(pair6.getFirst().intValue(), pair6.getSecond());
            return true;
        }
        Pair<Integer, String> pair7 = LJII;
        uNBridgeContext.callBackFailed(pair7.getFirst().intValue(), pair7.getSecond());
        return true;
    }
}
