package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C08XM;
import X.C848030X8k;
import X.InterfaceC20643615jT;
import X.InterfaceC848070X8o;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfEndType;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.SourceFrom;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuConfigSaveUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(363));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(360));
    public static FontMode LIZJ;
    public static ConfigContentBean LIZLLL;
    public static Set<String> LJ;

    public static Keva LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    static {
        InterfaceC20643615jT interfaceC20643615jT = new InterfaceC20643615jT() { // from class: X.0X8j
            @Override // X.InterfaceC20643615jT
            public final void LIZ(FontMode lastFontMode, FontMode newFontMode, boolean z) {
                Intrinsics.checkNotNullParameter(lastFontMode, "lastFontMode");
                Intrinsics.checkNotNullParameter(newFontMode, "newFontMode");
                if (newFontMode == DanmakuConfigSaveUtil.LIZJ && !z) {
                    return;
                }
                DanmakuConfigSaveUtil.LIZJ = newFontMode;
                ServiceManager.get();
                Set<IDanmakuConfigInit> setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit = MonsterSingleTon.com_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit(false);
                if (setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit != null) {
                    for (final IDanmakuConfigInit iDanmakuConfigInit : setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit) {
                        if (iDanmakuConfigInit instanceof InterfaceC848070X8o) {
                            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0X8m
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ((InterfaceC848070X8o) iDanmakuConfigInit).LIZIZ();
                                }
                            });
                        }
                    }
                }
            }
        };
        LJ = SetsKt__SetsKt.emptySet();
        LIZJ = LargeFontModeService.LIZ().getFontMode();
        LargeFontModeService.LIZ().registerFontModeChangeListener(interfaceC20643615jT);
    }

    public static ConfigContentBean LIZIZ() {
        ConfigContentBean configContentBean = LIZLLL;
        if (configContentBean == null) {
            ConfEndType confEndType = (ConfEndType) LIZIZ.getValue();
            Keva kevaLIZJ = LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("danmaku_config_");
            sb.append(confEndType.getValue());
            String string = kevaLIZJ.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                configContentBean = (ConfigContentBean) JsonParseUtils.LIZJ(string, ConfigContentBean.class);
            } else {
                configContentBean = new ConfigContentBean(confEndType.getValue(), 80, 2, 3, 3, false, false, false, true, null, 2, SourceFrom.Local.getReport(), true, true, true, true, true, true, SourceFrom.Setting);
            }
            Keva keva = C08XM.LIZ;
            Intrinsics.checkNotNullExpressionValue(configContentBean, "also(...)");
            LJFF(configContentBean);
        }
        return configContentBean;
    }

    public static void LJ(ConfigContentBean configContentBean) {
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("danmaku_config_");
        sb.append(configContentBean.getConfEndType());
        kevaLIZJ.storeString(StringBuilderCache.release(sb), FormatExtensionKtKt.toJSONString(configContentBean));
    }

    public static void LJI(ConfigContentBean newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!Intrinsics.areEqual(LIZLLL, newConfig)) {
            LJ(newConfig);
            LJFF(newConfig);
        }
    }

    public static ConfEndType LIZ(String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        int iHashCode = configKey.hashCode();
        if (iHashCode != 110739) {
            if (iHashCode != 729267099) {
                if (iHashCode == 1430647483 && configKey.equals("landscape")) {
                    return ConfEndType.Portrait;
                }
            } else if (configKey.equals("portrait")) {
                return ConfEndType.Portrait;
            }
        } else if (configKey.equals("pad")) {
            return ConfEndType.PAD;
        }
        return ConfEndType.Default;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean r6) {
        /*
            r2 = 0
            if (r6 == 0) goto L2a
            java.lang.String r1 = r6.getBlockingWords()
        L7:
            com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean r0 = com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil.LIZLLL
            if (r0 == 0) goto Lf
            java.lang.String r2 = r0.getBlockingWords()
        Lf:
            boolean r0 = android.text.TextUtils.equals(r1, r2)
            if (r0 != 0) goto L69
            if (r6 == 0) goto L4f
            java.lang.String r1 = r6.getBlockingWords()
            if (r1 == 0) goto L4f
            int r0 = r1.length()
            r4 = 0
            if (r0 <= 0) goto L4f
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            goto L2c
        L2a:
            r1 = r2
            goto L7
        L2c:
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L54
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L54
            int r2 = r3.length()     // Catch: java.lang.Throwable -> L54
        L35:
            if (r4 >= r2) goto L49
            java.lang.Object r1 = r3.get(r4)     // Catch: java.lang.Throwable -> L54
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L46
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L46
            r5.add(r1)     // Catch: java.lang.Throwable -> L54
        L46:
            int r4 = r4 + 1
            goto L35
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L54
            goto L67
        L4f:
            java.util.Set r5 = kotlin.collections.SetsKt__SetsKt.emptySet()
            goto L67
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.dan.ut.dan25"
            java.lang.String r2 = "secu"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L67:
            com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil.LJ = r5
        L69:
            com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil.LIZLLL = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil.LJFF(com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean):void");
    }

    public static void LJII(ConfigContentBean configBean, String... configKeys) {
        Intrinsics.checkNotNullParameter(configBean, "configBean");
        Intrinsics.checkNotNullParameter(configKeys, "configKeys");
        ServiceManager.get();
        Set<IDanmakuConfigInit> setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit = MonsterSingleTon.com_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit(false);
        if (setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit != null) {
            for (IDanmakuConfigInit iDanmakuConfigInit : setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit) {
                if ((iDanmakuConfigInit instanceof InterfaceC848070X8o) && ArraysKt___ArraysKt.contains(configKeys, iDanmakuConfigInit.LIZ())) {
                    ((InterfaceC848070X8o) iDanmakuConfigInit).LIZJ(configBean);
                }
            }
        }
    }

    public static void LIZLLL(List data, boolean z) {
        ConfigContentBean configContentBeanCopy;
        Object objCopy;
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = data.iterator();
        while (true) {
            configContentBeanCopy = null;
            if (it.hasNext()) {
                objCopy = it.next();
                if (((ConfigContentBean) objCopy).getConfEndType() == ((ConfEndType) LIZIZ.getValue()).getValue()) {
                    break;
                }
            } else {
                objCopy = null;
                break;
            }
        }
        Iterator it2 = data.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((ConfigContentBean) next).getConfEndType() == ConfEndType.Landscape.getValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ConfigContentBean configContentBean = (ConfigContentBean) next;
        if (configContentBean != null) {
            ConfigContentBean configContentBean2 = (ConfigContentBean) objCopy;
            if (configContentBean2 != null) {
                objCopy = configContentBean2.copy(configContentBean2.confEndType, configContentBean2.opacity, configContentBean2.fontSize, configContentBean2.speed, configContentBean2.region, configContentBean2.f36switch, configContentBean2.fromDefault, configContentBean2.isMaskEnabled, configContentBean2.blockingWordsSwitch, configContentBean2.blockingWords, configContentBean.getRegion(), configContentBean2.switchFrom, configContentBean2.smartModeSwitch, configContentBean2.opacityFromDefault, configContentBean2.fontSizeFromDefault, configContentBean2.speedFromDefault, configContentBean2.regionFromDefault, configContentBean2.smartModeSwitchFromDefault, configContentBean2.sourceFrom);
            } else {
                objCopy = null;
            }
        }
        if (z) {
            ConfigContentBean configContentBean3 = (ConfigContentBean) objCopy;
            if (configContentBean3 != null) {
                configContentBean3.getSwitch();
                configContentBeanCopy = configContentBean3.copy(configContentBean3.confEndType, configContentBean3.opacity, configContentBean3.fontSize, configContentBean3.speed, configContentBean3.region, false, configContentBean3.fromDefault, configContentBean3.isMaskEnabled, configContentBean3.blockingWordsSwitch, configContentBean3.blockingWords, configContentBean3.landScapeRegion, SourceFrom.Local.getReport(), configContentBean3.smartModeSwitch, configContentBean3.opacityFromDefault, configContentBean3.fontSizeFromDefault, configContentBean3.speedFromDefault, configContentBean3.regionFromDefault, configContentBean3.smartModeSwitchFromDefault, configContentBean3.sourceFrom);
            }
            objCopy = configContentBeanCopy;
        }
        ConfigContentBean configContentBean4 = (ConfigContentBean) objCopy;
        if (configContentBean4 == null) {
            return;
        }
        if (!Intrinsics.areEqual(configContentBean4, LIZLLL)) {
            LJ(configContentBean4);
            if (LIZLLL != null) {
                LJFF(configContentBean4);
                int i = C848030X8k.LIZ[((ConfEndType) LIZIZ.getValue()).ordinal()];
                if (i != 1) {
                    if (i == 3) {
                        LJII(configContentBean4, "pad");
                    }
                } else {
                    LJII(configContentBean4, "portrait", "landscape");
                }
            } else {
                LJFF(configContentBean4);
            }
        }
        PadCommonServiceImpl.LIZJ().executeOperationInDifferentMode(AFLambdaS318S0000000_20.get$arr$(361), AFLambdaS318S0000000_20.get$arr$(362));
    }
}
