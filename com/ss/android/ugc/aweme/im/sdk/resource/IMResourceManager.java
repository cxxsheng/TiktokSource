package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C1735130v92;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C196500iW;
import Y.AConsumerS121S0100000_34;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImRebootMigrateExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImResourceSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS59S0100100_34;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.ALambdaS9S0110100_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class IMResourceManager {
    public static final IMResourceManager LIZ = new IMResourceManager();
    public static Disposable LIZIZ;
    public static volatile boolean LIZJ;
    public static ResourceConfig LIZLLL;
    public static Pair<Long, AutoEmojiIntervene> LJ;

    public static boolean LJII() {
        List<KeywordConf> listLJJLJLI;
        ResourceConfig resourceConfig = LIZLLL;
        if (resourceConfig != null && (listLJJLJLI = resourceConfig.LJJLJLI()) != null && C1748690vUu.LIZIZ(listLJJLJLI)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ() {
        List<SpecialKeywordConf> listLJLI;
        ResourceConfig resourceConfig = LIZLLL;
        if (resourceConfig != null && (listLJLI = resourceConfig.LJLI()) != null) {
            return C1748690vUu.LIZIZ(listLJLI);
        }
        return false;
    }

    public static boolean LJIIIIZZ() {
        HitInfo hitInfoLJJLL;
        ResourceConfig resourceConfig = LIZLLL;
        String strLIZ = null;
        if (resourceConfig != null && resourceConfig.LJJLL() != null) {
            ResourceConfig resourceConfig2 = LIZLLL;
            if (resourceConfig2 != null && (hitInfoLJJLL = resourceConfig2.LJJLL()) != null) {
                strLIZ = hitInfoLJJLL.LIZ();
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZLLL() {
        ResourceConfig resourceConfig;
        ResourceConfig resourceConfig2;
        List<DEmojiConfig> listLJJZZIII;
        UrlModel urlModelLIZJ;
        List<String> urlList;
        List<DEmojiConfig> listLJJZZIII2;
        ResourceConfig resourceConfig3 = LIZLLL;
        if (resourceConfig3 != null && resourceConfig3.LJJZZIII() != null && (((resourceConfig = LIZLLL) == null || (listLJJZZIII2 = resourceConfig.LJJZZIII()) == null || !listLJJZZIII2.isEmpty()) && (resourceConfig2 = LIZLLL) != null && (listLJJZZIII = resourceConfig2.LJJZZIII()) != null)) {
            Iterator<T> it = listLJJZZIII.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DEmojiConfig dEmojiConfig = (DEmojiConfig) it.next();
                if (Intrinsics.areEqual(dEmojiConfig.LIZIZ(), "ecommerce_gift_animate_01") && (urlModelLIZJ = dEmojiConfig.LIZJ()) != null && (urlList = urlModelLIZJ.getUrlList()) != null && (!urlList.isEmpty())) {
                    List<String> urlList2 = dEmojiConfig.LIZJ().getUrlList();
                    if (urlList2 != null) {
                        return urlList2.get(0);
                    }
                }
            }
        }
        return null;
    }

    public static EmojiConfig LJFF() {
        List<EmojiConfig> listLJJZ;
        String strLIZ;
        ResourceConfig resourceConfig = LIZLLL;
        if (resourceConfig != null && resourceConfig.LJJLL() != null && resourceConfig != null && resourceConfig.LJJZ() != null && resourceConfig != null && (listLJJZ = resourceConfig.LJJZ()) != null) {
            for (EmojiConfig emojiConfig : listLJJZ) {
                String strLIZIZ = emojiConfig.LIZIZ();
                HitInfo hitInfoLJJLL = resourceConfig.LJJLL();
                if (hitInfoLJJLL != null) {
                    strLIZ = hitInfoLJJLL.LIZ();
                } else {
                    strLIZ = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(strLIZIZ, strLIZ, false, 2, null)) {
                    return emojiConfig;
                }
            }
        }
        return null;
    }

    public static DEmojiConfig LJI() {
        ResourceConfig resourceConfig;
        ResourceConfig resourceConfig2;
        List<DEmojiConfig> listLJJZZIII;
        List<DEmojiConfig> listLJJZZIII2;
        ResourceConfig resourceConfig3 = LIZLLL;
        if (resourceConfig3 != null && resourceConfig3.LJJZZIII() != null && (((resourceConfig = LIZLLL) == null || (listLJJZZIII2 = resourceConfig.LJJZZIII()) == null || !listLJJZZIII2.isEmpty()) && (resourceConfig2 = LIZLLL) != null && (listLJJZZIII = resourceConfig2.LJJZZIII()) != null)) {
            for (DEmojiConfig dEmojiConfig : listLJJZZIII) {
                if (Intrinsics.areEqual(dEmojiConfig.LIZIZ(), "animate_create_group")) {
                    return dEmojiConfig;
                }
            }
        }
        return null;
    }

    public static void LJIIJ() {
        List<SpecialKeywordConf> listLJLI;
        List<SpecialInfo> listLIZJ;
        ResourceConfig resourceConfig = LIZLLL;
        if (resourceConfig != null && (listLJLI = resourceConfig.LJLI()) != null) {
            for (SpecialKeywordConf specialKeywordConf : listLJLI) {
                if (Intrinsics.areEqual(specialKeywordConf.LIZLLL(), "enter_chat") && (listLIZJ = specialKeywordConf.LIZJ()) != null) {
                    for (SpecialInfo specialInfo : listLIZJ) {
                        ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                        MagicTextResourceDownloadManager.LIZLLL(specialInfo, new ALambdaS968S0100000_31(specialInfo, 20));
                    }
                }
            }
        }
    }

    public final AutoEmojiIntervene LIZJ() {
        Pair<Long, AutoEmojiIntervene> pair = LJ;
        if (pair == null) {
            IMKevaConfig.Companion.getClass();
            pair = new Pair<>(Long.valueOf(C1750190vXK.LIZ().getAutoEmojiInterveneFetchTime()), C1750190vXK.LIZ().getAutoEmojiIntervene());
            LJ = pair;
        }
        if (pair.getFirst().longValue() - TimeUtils.getServerTimeSecond() > ABAutoEmojiCacheSetting.LIZ().LJI()) {
            IMLog.i("fetchAutoEmojiIntervene");
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager$fetchAutoEmojiIntervene$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            getClass();
            LIZ(bDNetworkTagContextProviderAdapter, true, null, true);
            return null;
        }
        return pair.getSecond();
    }

    public static KeywordAnimate LJ(String str) {
        ResourceConfig resourceConfig;
        ResourceConfig resourceConfig2;
        List<KeywordConf> listLJJLJLI;
        ResourceConfig resourceConfig3;
        List<KeywordAnimate> listLJJLJ;
        String strLIZ;
        if (!TextUtils.isEmpty(str) && (resourceConfig = LIZLLL) != null && resourceConfig.LJJLJLI() != null && (resourceConfig2 = LIZLLL) != null && (listLJJLJLI = resourceConfig2.LJJLJLI()) != null) {
            for (KeywordConf keywordConf : listLJJLJLI) {
                try {
                    if (TextUtils.isEmpty(keywordConf.LIZIZ())) {
                        continue;
                    } else {
                        String strLIZIZ = keywordConf.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ);
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strLIZIZ).matcher(str).find() && (resourceConfig3 = LIZLLL) != null && (listLJJLJ = resourceConfig3.LJJLJ()) != null) {
                            for (KeywordAnimate keywordAnimate : listLJJLJ) {
                                String strLJIIJJI = keywordAnimate.LJIIJJI();
                                if (strLJIIJJI != null) {
                                    HitInfo hitInfoLIZ = keywordConf.LIZ();
                                    if (hitInfoLIZ != null) {
                                        strLIZ = hitInfoLIZ.LIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    if (strLJIIJJI.equals(strLIZ)) {
                                        return keywordAnimate;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.res2.imr13", "ghitkwoani8", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    public final void LJIIJJI(boolean z, AutoEmojiIntervene autoEmojiIntervene, String source) {
        boolean z2;
        AutoEmojiIntervene second;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C196500iW.LIZ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            IMLog.i("AutoEmojiCacheUtils", "not hit exp");
        } else {
            IMKevaConfig.Companion.getClass();
            AutoEmojiIntervene autoEmojiIntervene2 = C1750190vXK.LIZ().getAutoEmojiIntervene();
            if (autoEmojiIntervene != null) {
                IMLog.i("AutoEmojiCacheUtils", "tryClearCacheAndDb,  intervene not change don't trim");
                C1754270vdu.LIZIZ().LJJJJZI(autoEmojiIntervene2, autoEmojiIntervene);
            }
        }
        if ((((Number) ABAutoEmojiCacheExp.LIZ.getValue()).intValue() & 1) == 1) {
            synchronized (this) {
                long serverTimeSecond = TimeUtils.getServerTimeSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateAutoEmojiIntervene,source=");
                sb.append(source);
                sb.append(",nowTime=");
                sb.append(serverTimeSecond);
                sb.append(",isSame=");
                sb.append(z);
                IMLog.i(StringBuilderCache.release(sb));
                if (!z) {
                    LJ = new Pair<>(Long.valueOf(serverTimeSecond), autoEmojiIntervene);
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setAutoEmojiIntervene(autoEmojiIntervene);
                } else {
                    Long lValueOf = Long.valueOf(serverTimeSecond);
                    Pair<Long, AutoEmojiIntervene> pair = LJ;
                    if (pair != null) {
                        second = pair.getSecond();
                    } else {
                        second = null;
                    }
                    LJ = new Pair<>(lValueOf, second);
                }
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setAutoEmojiInterveneFetchTime(serverTimeSecond);
            }
        }
    }

    public static void LIZ(BDNetworkTagContextProviderAdapter provider, boolean z, Function0 function0, boolean z2) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(provider, "provider");
        int i = 0;
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            LIZJ = false;
            Disposable disposable2 = LIZIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            LIZLLL = null;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!z) {
            if (!LIZJ && LIZLLL == null) {
                long jLongValue = 0;
                long jAbs = Math.abs(System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("key_im_resource_config_time", 0L));
                Long lLIZ = ((C1735130v92) ImResourceSetting.LIZIZ.getValue()).LIZ();
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                }
                if (jAbs < jLongValue) {
                    IMKevaConfig.Companion.getClass();
                    LIZLLL = (ResourceConfig) C1750190vXK.LIZ().readByParcel("key_im_resource_config", ResourceConfig.class, true);
                    if (z2) {
                        C1754270vdu.LIZIZ().LJJII(LIZLLL);
                    }
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
            } else {
                if (z2) {
                    C1754270vdu.LIZIZ().LJJII(LIZLLL);
                }
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
        }
        Disposable disposable3 = LIZIZ;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable = LIZIZ) != null) {
            disposable.dispose();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((Number) ImRebootMigrateExperiment.LIZ.getValue()).intValue() == 1) {
            i = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchResourceInfo migrateRebootEvent ");
        sb.append(i);
        IMLog.i("IMResourceManager", StringBuilderCache.release(sb));
        CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
        LIZIZ = CommonNetApiUtil.LIZ.getResourceInfo((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second, i).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS9S0110100_34(jCurrentTimeMillis, z2, function0, 1), 106), new AConsumerS121S0100000_34(new ALambdaS59S0100100_34(jCurrentTimeMillis, (long) function0, (Function0<Unit>) 8), 106));
    }
}
