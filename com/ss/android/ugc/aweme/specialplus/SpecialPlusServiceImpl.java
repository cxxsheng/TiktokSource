package com.ss.android.ugc.aweme.specialplus;

import X.C01I1;
import X.C0HJ8;
import X.C2308701FIj;
import X.C2317371Fga;
import X.C428970GlA;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SpecialPlusServiceImpl implements ISpecialPlusService {
    public static final Lazy<SpecialPlusServiceImpl> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(462));
    public SpecialPlusConfig LIZIZ;
    public final C428970GlA LIZ = new C428970GlA();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(457));

    public final void LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = C01I1.LIZ();
        }
    }

    public final boolean LIZ() {
        if (((ISpecialPlusServiceV2) this.LIZJ.getValue()).enableSpecialPlusV2() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final List<String> getSpecialPlusEffectList() {
        SpecialPlusLabels labels;
        String[] effectIds;
        List<String> listAsList;
        LIZIZ();
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig == null || (labels = specialPlusConfig.getLabels()) == null || (effectIds = labels.getEffectIds()) == null || (listAsList = ArraysKt___ArraysJvmKt.asList(effectIds)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listAsList;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final String getSpecialPlusOpenUrl() {
        String string = this.LIZ.LIZ.getString("special_plus_open_url", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final boolean isSpecialPlusTipsShowed() {
        int version;
        LIZIZ();
        C428970GlA c428970GlA = this.LIZ;
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig != null) {
            version = specialPlusConfig.getVersion();
        } else {
            version = 0;
        }
        if (version != c428970GlA.LIZ.getInt("special_plus_tips_showed_version", 0)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final void setSpecialPlusClicked() {
        int version;
        LIZIZ();
        C428970GlA c428970GlA = this.LIZ;
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig != null) {
            version = specialPlusConfig.getVersion();
        } else {
            version = 0;
        }
        c428970GlA.LIZ.storeInt("special_plus_config_version", version);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final void setSpecialPlusTipsShowed() {
        int version;
        LIZIZ();
        C428970GlA c428970GlA = this.LIZ;
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig != null) {
            version = specialPlusConfig.getVersion();
        } else {
            version = 0;
        }
        c428970GlA.LIZ.storeInt("special_plus_tips_showed_version", version);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final String getSpecialPlusTips() {
        SpecialPlusTips tips;
        String tryTip;
        LIZIZ();
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig != null && (tips = specialPlusConfig.getTips()) != null && (tryTip = tips.getTryTip()) != null) {
            if (!TextUtils.isEmpty(tryTip) && tryTip.length() > 16) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = tryTip.substring(0, 16);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                return StringBuilderCache.release(sb);
            }
            return tryTip;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final boolean isNeedShowSpecialPlusDirect() {
        if (LIZ() || C2317371Fga.LJIJI.isTeenModeOn()) {
            return false;
        }
        LIZIZ();
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig == null) {
            return false;
        }
        C428970GlA c428970GlA = this.LIZ;
        if (c428970GlA.LIZ.getInt("special_plus_showed_config_version", 0) != specialPlusConfig.getVersion()) {
            return false;
        }
        return shouldShowSpecialPlus();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final void setSpecialPlusShowed() {
        int version;
        String openUrl;
        SpecialPlusUrls urls;
        LIZIZ();
        C428970GlA c428970GlA = this.LIZ;
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig != null) {
            version = specialPlusConfig.getVersion();
        } else {
            version = 0;
        }
        c428970GlA.LIZ.storeInt("special_plus_showed_config_version", version);
        C428970GlA c428970GlA2 = this.LIZ;
        SpecialPlusConfig specialPlusConfig2 = this.LIZIZ;
        if (specialPlusConfig2 == null || (urls = specialPlusConfig2.getUrls()) == null || (openUrl = urls.getOpenUrl()) == null) {
            openUrl = "";
        }
        c428970GlA2.getClass();
        c428970GlA2.LIZ.storeString("special_plus_open_url", openUrl);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final boolean couldShowSpecialPlus() {
        SpecialPlusConfig specialPlusConfig;
        SpecialPlusTimePeriod[] validTime;
        if (LIZ()) {
            return false;
        }
        LIZIZ();
        SpecialPlusConfig specialPlusConfig2 = this.LIZIZ;
        if (specialPlusConfig2 != null && specialPlusConfig2.getVersion() != this.LIZ.LIZ.getInt("special_plus_config_version", -1) && (specialPlusConfig = this.LIZIZ) != null && (validTime = specialPlusConfig.getValidTime()) != null && validTime.length != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (SpecialPlusTimePeriod specialPlusTimePeriod : validTime) {
                if (jCurrentTimeMillis >= specialPlusTimePeriod.getStart() && jCurrentTimeMillis <= specialPlusTimePeriod.getEnd()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final boolean shouldShowSpecialPlus() throws NoSuchAlgorithmException, IOException {
        SpecialPlusTimePeriod[] validTime;
        String unzipPath;
        if (LIZ() || C2317371Fga.LJIJI.isTeenModeOn()) {
            return false;
        }
        LIZIZ();
        SpecialPlusConfig specialPlusConfig = this.LIZIZ;
        if (specialPlusConfig == null || specialPlusConfig.getVersion() == this.LIZ.LIZ.getInt("special_plus_config_version", -1)) {
            return false;
        }
        SpecialPlusConfig specialPlusConfig2 = this.LIZIZ;
        String md5 = null;
        if (specialPlusConfig2 != null && (validTime = specialPlusConfig2.getValidTime()) != null && validTime.length != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (SpecialPlusTimePeriod specialPlusTimePeriod : validTime) {
                if (jCurrentTimeMillis >= specialPlusTimePeriod.getStart() && jCurrentTimeMillis <= specialPlusTimePeriod.getEnd()) {
                    String str = C2308701FIj.LIZ;
                    SpecialPlusConfig specialPlusConfigLIZ = C01I1.LIZ();
                    if (specialPlusConfigLIZ == null) {
                        return false;
                    }
                    String str2 = C2308701FIj.LIZIZ;
                    if (!FileUtils.LIZJ(str2)) {
                        return false;
                    }
                    String strLIZ = C0HJ8.LIZ(new File(str2), null);
                    SpecialPlusMedia plusIcon = specialPlusConfigLIZ.getPlusIcon();
                    if (plusIcon != null) {
                        md5 = plusIcon.getMd5();
                    }
                    if (TextUtils.isEmpty(md5) || !TextUtils.equals(strLIZ, md5)) {
                        return false;
                    }
                    C428970GlA c428970GlA = C2308701FIj.LIZJ;
                    Effect effectLIZ = c428970GlA.LIZ();
                    if (effectLIZ == null || (unzipPath = effectLIZ.getUnzipPath()) == null) {
                        unzipPath = "";
                    }
                    if (!FileUtils.LIZJ(unzipPath) || c428970GlA.LIZ.getInt("special_plus_effect_version", 0) != specialPlusConfigLIZ.getVersion()) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public final void downloadEffect(Context context, String stickerId, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(iFetchEffectListener, "iFetchEffectListener");
        C2308701FIj.LIZ(context, stickerId, iFetchEffectListener);
    }
}
