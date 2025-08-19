package com.ss.android.ugc.aweme.bizmodule.diamond.cache;

import X.C1002310c54;
import X.C1002490c5M;
import X.C1006140cBF;
import X.C547560LSt;
import X.C972830bJW;
import X.C989900bl3;
import X.C990220blZ;
import X.C990350blm;
import X.C993240bqR;
import X.C993380bqf;
import X.C993390bqg;
import X.C995620buH;
import Y.ACallableS14S1100000_23;
import Y.AContinuationS657S0100000_1;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.helper.DiamondDebugToast;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS105S1200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyDiamondCacheManager {
    public static final C972830bJW<NearbyDiamondCacheManager> LJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(150));
    public final NearbyPageType LIZ;
    public final Lazy LIZIZ;
    public final Map<String, DiamondCache> LIZJ;
    public boolean LIZLLL;

    public final void LJ(CacheScene... cacheScene) {
        Intrinsics.checkNotNullParameter(cacheScene, "cacheScene");
        this.LIZLLL = false;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyDiamondCacheManager$markCacheDirty$1(cacheScene, this, null), 2, null);
    }

    public NearbyDiamondCacheManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(330));
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = true;
    }

    public final DiamondCache LIZJ(String str) {
        boolean z;
        String string = ((Keva) this.LIZIZ.getValue()).getString(str, "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (DiamondCache) GsonHolder.LIZIZ().getGson().fromJson(string, DiamondCache.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.ca.nea65", "gca", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return null;
        }
    }

    public final void LJFF(C990350blm params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C993380bqf c993380bqf = new C993380bqf();
        c993380bqf.LIZIZ(params.LIZ);
        c993380bqf.LIZJ(params.LIZJ);
        String string = c993380bqf.toString();
        if (((LinkedHashMap) this.LIZJ).get(string) != null) {
            return;
        }
        try {
            Task.callInBackground(new ACallableS14S1100000_23(this, string, 2)).continueWith(new AContinuationS657S0100000_1(new ALambdaS105S1200000_23(this, string, params, 2), 0), Task.UI_THREAD_EXECUTOR);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.ca.nea65", "preneaset1as", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache LIZ(com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene r7, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r8) {
        /*
            boolean r6 = X.C990220blZ.LIZ()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r5 = r0.getCurUserId()
            java.lang.String r4 = X.C1006140cBF.LIZJ()
            com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache r3 = new com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache
            r0 = 0
            r3.<init>(r0, r0, r0)
            X.0bqf r2 = new X.0bqf
            r2.<init>()
            r2.LIZIZ(r7)
            boolean r0 = X.C994800bsx.LIZ(r8)
            if (r0 != 0) goto L83
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyDiamondPreloadConfig.LIZLLL
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            com.ss.android.ugc.aweme.bizmodule.diamond.api.ExtraInfoStruct r0 = r8.getExtraInfo()
            if (r0 == 0) goto L81
            java.util.List r0 = r0.getCardList()
        L36:
            boolean r0 = X.C994800bsx.LIZIZ(r1, r0)
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy r0 = com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy.STRICT
        L3e:
            r2.LIZJ(r0)
            r3.setCacheGroup(r2)
            X.0bqg r2 = new X.0bqg
            r2.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            r2.LJFF(r0)
            r2.LJI(r4)
            r2.LJ(r5)
            r2.LJII(r6)
            r3.setCacheKeys(r2)
            com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r1 = new com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse
            r1.<init>()
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r8.logPb
            r1.logPb = r0
            java.lang.String r0 = r8.diamondDsl
            r1.diamondDsl = r0
            int r0 = r8.diamondTheme
            r1.diamondTheme = r0
            com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r8.skylightBackgroundUrl
            r1.skylightBackgroundUrl = r0
            com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r8.skylightBackgroundLightUrl
            r1.skylightBackgroundLightUrl = r0
            java.lang.String r0 = r8.diamondGlobalConfig
            r1.diamondGlobalConfig = r0
            com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams r0 = r8.globalReportParams
            r1.globalReportParams = r0
            r3.setCacheValue(r1)
            return r3
        L81:
            r0 = 0
            goto L36
        L83:
            com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy r0 = com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy.NORMAL
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager.LIZ(com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse):com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache");
    }

    public final boolean LIZIZ(CacheScene scene, NearbySettingResponse cacheData) {
        CacheStrategy cacheStrategyLIZ;
        LogPbBean logPbBean;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        if (C547560LSt.LIZLLL(Boolean.valueOf(cacheData.isCache), false)) {
            Lazy lazy = DiamondDebugToast.LIZ;
        }
        if (C1006140cBF.LJIIIZ() != null) {
            Lazy lazy2 = DiamondDebugToast.LIZ;
        }
        if (C1006140cBF.LIZ() == null) {
            Lazy lazy3 = DiamondDebugToast.LIZ;
        }
        if (cacheData.isPartialRefresh()) {
            Lazy lazy4 = DiamondDebugToast.LIZ;
        }
        if (C989900bl3.LJIILJJIL(this.LIZ)) {
            Lazy lazy5 = DiamondDebugToast.LIZ;
        }
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice()) {
            Lazy lazy6 = DiamondDebugToast.LIZ;
        }
        if (C547560LSt.LIZLLL(Boolean.valueOf(cacheData.isCache), false) || C1006140cBF.LJIIIZ() != null || C1006140cBF.LIZ() == null || cacheData.isPartialRefresh() || iFoldCommonServiceDelegate.isFoldDevice() || C989900bl3.LJIILJJIL(this.LIZ)) {
            return false;
        }
        DiamondCache diamondCacheLIZ = LIZ(scene, cacheData);
        C993380bqf cacheGroup = diamondCacheLIZ.getCacheGroup();
        String imprId = null;
        if (cacheGroup != null) {
            cacheStrategyLIZ = cacheGroup.LIZ();
        } else {
            cacheStrategyLIZ = null;
        }
        if (cacheStrategyLIZ == CacheStrategy.STRICT) {
            DiamondCache diamondCacheLIZ2 = LIZ(scene, cacheData);
            C993380bqf cacheGroup2 = diamondCacheLIZ2.getCacheGroup();
            if (cacheGroup2 != null) {
                cacheGroup2.LIZJ(CacheStrategy.NORMAL);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyDiamondCacheManager$cache$1(diamondCacheLIZ2, this, null), 2, null);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyDiamondCacheManager$cache$1(diamondCacheLIZ, this, null), 2, null);
        if (C995620buH.LJ()) {
            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
            NLynxShotScene nLynxShotScene = NLynxShotScene.DIAMOND;
            NearbySettingResponse cacheValue = diamondCacheLIZ.getCacheValue();
            if (cacheValue != null && (logPbBean = cacheValue.logPb) != null) {
                imprId = logPbBean.getImprId();
            }
            NLynxShotHelper.LIZ(nLynxShotScene, imprId);
        }
        this.LIZLLL = true;
        return true;
    }

    public final NearbySettingResponse LIZLLL(C990350blm params, DiamondCache diamondCache) {
        String str;
        Long lValueOf;
        String strLIZJ;
        NearbyHalfScreenStruct halfScreen;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.LIZLLL) {
            return null;
        }
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.LIZ);
        if (nearbyUndertakePerfOptManagerLIZ != null && nearbyUndertakePerfOptManagerLIZ.LJIIIZ()) {
            return null;
        }
        params.getClass();
        C993380bqf c993380bqf = new C993380bqf();
        c993380bqf.LIZIZ(params.LIZ);
        c993380bqf.LIZJ(params.LIZJ);
        DiamondCache diamondCacheLIZJ = (DiamondCache) ((LinkedHashMap) this.LIZJ).get(c993380bqf.toString());
        if (diamondCacheLIZJ == null) {
            if (diamondCache == null) {
                diamondCacheLIZJ = LIZJ(c993380bqf.toString());
            } else {
                diamondCacheLIZJ = diamondCache;
            }
        }
        String str2 = "0";
        if (diamondCache == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (diamondCacheLIZJ != null) {
            this.LIZJ.put(c993380bqf.toString(), diamondCacheLIZJ);
            C993390bqg cacheKeys = diamondCacheLIZJ.getCacheKeys();
            long jLIZJ = C547560LSt.LIZJ(0L, Long.valueOf(params.LIZIZ));
            C993390bqg cacheKeys2 = diamondCacheLIZJ.getCacheKeys();
            if (cacheKeys2 != null) {
                lValueOf = Long.valueOf(cacheKeys2.LIZIZ());
            } else {
                lValueOf = null;
            }
            if (System.currentTimeMillis() > jLIZJ + C547560LSt.LIZJ(0L, lValueOf)) {
                Lazy lazy = DiamondDebugToast.LIZ;
                C993240bqR.LIZ("expire", params.LIZJ, this.LIZ, "0");
                return null;
            }
            String strLIZJ2 = C1006140cBF.LIZJ();
            if (cacheKeys != null) {
                strLIZJ = cacheKeys.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!TextUtils.equals(strLIZJ2, strLIZJ)) {
                Lazy lazy2 = DiamondDebugToast.LIZ;
                C993240bqR.LIZ("for city code change", params.LIZJ, this.LIZ, "0");
                return null;
            }
            if (cacheKeys != null && cacheKeys.LIZLLL() == C990220blZ.LIZ()) {
                if (!TextUtils.equals(AccountProxyService.userService().getCurUserId(), cacheKeys.LIZ())) {
                    Lazy lazy3 = DiamondDebugToast.LIZ;
                    C993240bqR.LIZ("for user changed", params.LIZJ, this.LIZ, "0");
                    return null;
                }
                NearbySettingResponse cacheValue = diamondCacheLIZJ.getCacheValue();
                if (cacheValue != null) {
                    cacheValue.isCache = true;
                }
                Lazy lazy4 = DiamondDebugToast.LIZ;
                CacheStrategy cacheStrategy = params.LIZJ;
                NearbyPageType pageType = this.LIZ;
                Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("result", ProfileManager.VERSION);
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "");
                    jSONObject.put("page_type", pageType.getServerCode());
                    if (cacheStrategy != CacheStrategy.STRICT) {
                        str2 = ProfileManager.VERSION;
                    }
                    jSONObject.put("cache_strategy", str2);
                    jSONObject.put("cache_mode", str);
                    NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(pageType);
                    if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                        Integer style = halfScreen.getStyle();
                        String id = halfScreen.getId();
                        jSONObject.put("has_half_screen", ProfileManager.VERSION);
                        jSONObject.put("style", style);
                        jSONObject.put("attach_view_id", id);
                    }
                    C1002310c54.LIZLLL("diamond_use_cache", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.ca.mob.dia18", "gcaset1su", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return diamondCacheLIZJ.getCacheValue();
            }
            Lazy lazy5 = DiamondDebugToast.LIZ;
            C993240bqR.LIZ("for location permission change", params.LIZJ, this.LIZ, "0");
            return null;
        }
        C993240bqR.LIZ("no cache", params.LIZJ, this.LIZ, str);
        return null;
    }
}
