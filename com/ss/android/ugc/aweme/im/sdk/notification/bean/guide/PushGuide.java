package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C20306314Qw;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class PushGuide {
    public double LIZ;
    public String LIZIZ = "Default";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";

    public abstract boolean LIZJ();

    public void LJ() {
    }

    public abstract String LJFF();

    public abstract String LJI();

    public abstract List<String> LJII();

    public abstract String LJIIIIZZ();

    public static final class NoticeGuideShowInfo implements Serializable {

        @SerializedName("exit_count")
        public long exitCount;

        @SerializedName("last_show_time_in_day")
        public long lastShowTimeInDay;

        @SerializedName("last_show_time")
        public long lastShowTimeS;

        @SerializedName("show_times")
        public int showTimes;

        public final long getExitCount() {
            return this.exitCount;
        }

        public final long getLastShowTimeInDay() {
            return this.lastShowTimeInDay;
        }

        public final long getLastShowTimeS() {
            return this.lastShowTimeS;
        }

        public final int getShowTimes() {
            return this.showTimes;
        }

        public final void setExitCount(long j) {
            this.exitCount = j;
        }

        public final void setLastShowTimeInDay(long j) {
            this.lastShowTimeInDay = j;
        }

        public final void setLastShowTimeS(long j) {
            this.lastShowTimeS = j;
        }

        public final void setShowTimes(int i) {
            this.showTimes = i;
        }
    }

    public String LJIIJ() {
        return this.LIZIZ;
    }

    public String LJIIJJI() {
        return this.LIZLLL;
    }

    public static long LJIILIIL() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public String LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        sb.append('_');
        sb.append(LJFF());
        return StringBuilderCache.release(sb);
    }

    public void LJIILLIIL() {
        NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
        long jLJIILIIL = LJIILIIL();
        noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
        noticeGuideShowInfoLJIIL.setLastShowTimeInDay(Math.max(noticeGuideShowInfoLJIIL.getLastShowTimeInDay(), jLJIILIIL));
        Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
    }

    public final NoticeGuideShowInfo LJIIL() {
        NoticeGuideShowInfo noticeGuideShowInfo;
        String string = Keva.getRepo("open_push_guide_repo_name").getString(LJIIIZ(), "");
        try {
            noticeGuideShowInfo = (NoticeGuideShowInfo) new Gson().fromJson(string, NoticeGuideShowInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.pus42", "gsto1pusgui", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("jsonInfo ");
            sb.append(string);
            sb.append(' ');
            sb.append(e);
            C559630LqQ.LJFF(StringBuilderCache.release(sb), true, true, false, 8);
        }
        if (noticeGuideShowInfo == null) {
            NoticeGuideShowInfo noticeGuideShowInfo2 = new NoticeGuideShowInfo();
            noticeGuideShowInfo2.setShowTimes(0);
            noticeGuideShowInfo2.setLastShowTimeInDay(0L);
            noticeGuideShowInfo2.setLastShowTimeS(0L);
            return noticeGuideShowInfo2;
        }
        return noticeGuideShowInfo;
    }

    public final boolean LIZLLL() {
        if (ImPushGuideUnificationExp.LIZIZ().getDisplay_day() == 0) {
            return true;
        }
        NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
        long jLJIILIIL = LJIILIIL();
        if (noticeGuideShowInfoLJIIL.getExitCount() >= 3) {
            if (noticeGuideShowInfoLJIIL.getShowTimes() >= ImPushGuideUnificationExp.LIZIZ().getDisplay_day()) {
                long lastShowTimeInDay = (jLJIILIIL - noticeGuideShowInfoLJIIL.getLastShowTimeInDay()) / 86400000;
                if (lastShowTimeInDay < ImPushGuideUnificationExp.LIZIZ().getExit_long_day() + 1) {
                    IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("30tuichang shouldShowInCurrentTab dDay ");
                    sb.append(lastShowTimeInDay);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return false;
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.AUTH_GUIDE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tuichang 30days restart ");
                sb2.append(lastShowTimeInDay);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                noticeGuideShowInfoLJIIL.setLastShowTimeInDay(0L);
                noticeGuideShowInfoLJIIL.setShowTimes(0);
                Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
            }
            return true;
        }
        if (noticeGuideShowInfoLJIIL.getShowTimes() >= ImPushGuideUnificationExp.LIZIZ().getDisplay_day()) {
            long lastShowTimeInDay2 = (jLJIILIIL - noticeGuideShowInfoLJIIL.getLastShowTimeInDay()) / 86400000;
            if (lastShowTimeInDay2 < ImPushGuideUnificationExp.LIZIZ().getExit_short_day() + 1) {
                IMModuleTag iMModuleTag3 = IMModuleTag.AUTH_GUIDE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("7tuichang dDay ");
                sb3.append(lastShowTimeInDay2);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return false;
            }
            IMModuleTag iMModuleTag4 = IMModuleTag.AUTH_GUIDE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tuichang 7days restart ");
            sb4.append(lastShowTimeInDay2);
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            noticeGuideShowInfoLJIIL.setExitCount(noticeGuideShowInfoLJIIL.getExitCount() + 1);
            noticeGuideShowInfoLJIIL.setShowTimes(0);
            noticeGuideShowInfoLJIIL.setLastShowTimeInDay(0L);
            Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
            return true;
        }
        IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "notuichang ", null);
        return true;
    }

    public void LJIILL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public void LJIIZILJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return LIZIZ(enterFrom);
    }

    public boolean LIZIZ(String enterFrom) {
        User curUser;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PushGuideManager.LIZ.getClass();
        if (!LIZJ()) {
            return false;
        }
        for (String str : LJII()) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            if (str == null) {
                str = "";
            }
            pushGuideManager.getClass();
            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
            if (pushGuideLJIIJ != null) {
                if (LJIILJJIL(LJIILIIL(), pushGuideLJIIJ.LJIIL())) {
                    return false;
                }
            }
        }
        NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
        long jLJIILIIL = LJIILIIL();
        if (noticeGuideShowInfoLJIIL.getShowTimes() >= C20306314Qw.LIZ().LIZ() || LJIILJJIL(jLJIILIIL, noticeGuideShowInfoLJIIL) || (jLJIILIIL - noticeGuideShowInfoLJIIL.getLastShowTimeInDay()) / 86400000 < C20306314Qw.LIZ().LIZIZ() + 1 || (curUser = PlatformAbility.LIZIZ.getAccount().getCurUser()) == null || curUser.getFriendCount() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIILJJIL(long j, NoticeGuideShowInfo guideShowInfo) {
        Intrinsics.checkNotNullParameter(guideShowInfo, "guideShowInfo");
        if (guideShowInfo.getLastShowTimeInDay() == j) {
            return true;
        }
        return false;
    }
}
