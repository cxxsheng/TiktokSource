package com.ss.android.ugc.aweme.homepage.experiment;

import O.O;
import X.C410370FwG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public final class HomepageBottomSkinConfig {
    public final List<Integer> appIds;
    public final boolean enable;
    public final boolean enableInTeenMode;
    public final String endTime;
    public final List<String> lightImages;
    public final Long minAppVersion;
    public final List<String> nightImages;
    public final String startTime;

    private final String component4() {
        return this.startTime;
    }

    private final String component5() {
        return this.endTime;
    }

    private final Long component6() {
        return this.minAppVersion;
    }

    private final List<Integer> component7() {
        return this.appIds;
    }

    private final boolean component8() {
        return this.enableInTeenMode;
    }

    public final HomepageBottomSkinConfig copy(boolean z, List<String> list, List<String> list2, String str, String str2, Long l, List<Integer> list3, boolean z2) {
        return new HomepageBottomSkinConfig(z, list, list2, str, str2, l, list3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomepageBottomSkinConfig)) {
            return false;
        }
        HomepageBottomSkinConfig homepageBottomSkinConfig = (HomepageBottomSkinConfig) obj;
        return this.enable == homepageBottomSkinConfig.enable && Intrinsics.areEqual(this.lightImages, homepageBottomSkinConfig.lightImages) && Intrinsics.areEqual(this.nightImages, homepageBottomSkinConfig.nightImages) && Intrinsics.areEqual(this.startTime, homepageBottomSkinConfig.startTime) && Intrinsics.areEqual(this.endTime, homepageBottomSkinConfig.endTime) && Intrinsics.areEqual(this.minAppVersion, homepageBottomSkinConfig.minAppVersion) && Intrinsics.areEqual(this.appIds, homepageBottomSkinConfig.appIds) && this.enableInTeenMode == homepageBottomSkinConfig.enableInTeenMode;
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<String> list = this.lightImages;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.nightImages;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.startTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.minAppVersion;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        List<Integer> list3 = this.appIds;
        return ((iHashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.enableInTeenMode ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageBottomSkinConfig(enable=");
        sb.append(this.enable);
        sb.append(", lightImages=");
        sb.append(this.lightImages);
        sb.append(", nightImages=");
        sb.append(this.nightImages);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", minAppVersion=");
        sb.append(this.minAppVersion);
        sb.append(", appIds=");
        sb.append(this.appIds);
        sb.append(", enableInTeenMode=");
        sb.append(this.enableInTeenMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getLightImages() {
        return this.lightImages;
    }

    public final List<String> getNightImages() {
        return this.nightImages;
    }

    public HomepageBottomSkinConfig() {
        this(false, null, null, null, null, null, null, true);
    }

    private final boolean isAppIdMatch() {
        if (C410370FwG.LIZ(this.appIds)) {
            return true;
        }
        List<Integer> list = this.appIds;
        Intrinsics.checkNotNull(list);
        return list.contains(Integer.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    private final boolean isAppVersionMatch() {
        Long l = this.minAppVersion;
        if (l == null || l.longValue() > AppContextManager.INSTANCE.getUpdateVersionCode()) {
            return true;
        }
        return false;
    }

    private final boolean isTimeMatch() throws ParseException {
        long jTime2mills = time2mills(this.startTime);
        long jTime2mills2 = time2mills(this.endTime);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jTime2mills > jCurrentTimeMillis || jCurrentTimeMillis >= jTime2mills2) {
            return false;
        }
        return true;
    }

    private final boolean isImagesValid() {
        if (!C410370FwG.LIZ(this.lightImages) && isProperImageFormat(this.lightImages) && !C410370FwG.LIZ(this.nightImages) && isProperImageFormat(this.nightImages)) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        if (HomepageTabBarConfigSettings.LIZJ()) {
            log("tabbar_config skin open");
            return false;
        }
        if (!this.enable) {
            log("not enable");
            return false;
        }
        if (!isAppIdMatch()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId not match, appIds:");
            sb.append(this.appIds);
            log(StringBuilderCache.release(sb));
            return false;
        }
        if (!isAppVersionMatch()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appVersion not match, appVersion:");
            sb2.append(this.minAppVersion);
            log(StringBuilderCache.release(sb2));
            return false;
        }
        if (!isImagesValid()) {
            log("images not valid");
            return false;
        }
        if (!isTimeMatch()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("time not match, startTime:");
            sb3.append(this.startTime);
            sb3.append(", endTime:");
            sb3.append(this.endTime);
            log(StringBuilderCache.release(sb3));
            return false;
        }
        ALog.i("HomePageBottomSkin", "config isValid.");
        return true;
    }

    private final void log(String str) {
        ALog.e("HomePageBottomSkin", str);
    }

    private final boolean isProperImageFormat(List<String> list) {
        if (list != null) {
            for (String str : list) {
                if (!StringsKt__StringsJVMKt.endsWith$default(str, ".png", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, ".jpg", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("imageFormat is not allowed! url: ");
                    sb.append(str);
                    log(StringBuilderCache.release(sb));
                    return false;
                }
            }
        }
        return true;
    }

    private final long time2mills(String str) throws ParseException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long time = 0;
        if (z) {
            return 0L;
        }
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(str);
            if (date != null) {
                time = date.getTime();
                return time;
            }
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.hom62", "tim15", "java/text/ParseException", ProfileManager.VERSION);
            ALog.e("HomePageBottomSkinConfig", O.C("parse time error:", str));
        }
        return time;
    }

    public HomepageBottomSkinConfig(boolean z, List<String> list, List<String> list2, String str, String str2, Long l, List<Integer> list3, boolean z2) {
        this.enable = z;
        this.lightImages = list;
        this.nightImages = list2;
        this.startTime = str;
        this.endTime = str2;
        this.minAppVersion = l;
        this.appIds = list3;
        this.enableInTeenMode = z2;
    }
}
