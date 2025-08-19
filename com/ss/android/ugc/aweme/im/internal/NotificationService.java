package com.ss.android.ugc.aweme.im.internal;

import X.C0HDD;
import X.C15FO;
import X.C15FY;
import X.C15H2;
import X.C15HL;
import X.C1740710vI2;
import X.C20536515Hk;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.AbTestOpenPushPopupWindow;
import com.ss.android.ugc.aweme.im.compatible.LegacyPushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestCloseFriendOpenPush;
import com.ss.android.ugc.aweme.im.sdk.abtest.CloseFriendPushDialogExitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideLocalSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRemindFriendOpenPushSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShowFriendRemindOpenPushExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.OpenPushPopupWindowSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.TabPushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextPushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerFrequencyControl;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class NotificationService implements INotificationService {
    public static volatile NotificationService LIZ;

    public static NotificationService LJI() {
        if (LIZ == null) {
            synchronized (NotificationService.class) {
                if (LIZ == null) {
                    LIZ = new NotificationService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.INotificationService
    public final void LIZJ() {
        LegacyPushGuideManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.INotificationService
    public final void LIZ() {
        String incentiveType;
        BannerStruct bannerStruct;
        Integer num;
        String str;
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        PushGuide pushGuide = PushGuideManager.LIZIZ;
        String str2 = "share_video";
        Integer num2 = 1;
        if (pushGuide != null) {
            boolean zLIZJ = C0HDD.LIZJ(C1740710vI2.LIZJ());
            if (pushGuide instanceof C15FY) {
                num = num2;
            } else {
                num = null;
            }
            if (pushGuide instanceof C15FO) {
                str = "share_video";
            } else if (StringsKt__StringsKt.contains$default((CharSequence) pushGuide.LIZJ, (CharSequence) "back_to_message_tab_from_chat", false, 2, (Object) null)) {
                str = "exit_chat";
            } else {
                str = null;
            }
            if (zLIZJ) {
                PushGuideManager.LJIILJJIL(pushGuideManager, PushGuideManager.LIZIZ, "open", num, null, str, null, null, 104);
            }
            PushGuideManager.LIZIZ = null;
            PushGuideManager.LJIILLIIL();
        }
        PushGuide pushGuide2 = PushGuideManager.LIZIZ;
        if (pushGuide2 != null) {
            boolean zLIZJ2 = C0HDD.LIZJ(C1740710vI2.LIZJ());
            if (!(pushGuide2 instanceof C15FY)) {
                num2 = null;
            }
            if (!(pushGuide2 instanceof C15FO)) {
                if (StringsKt__StringsKt.contains$default((CharSequence) pushGuide2.LIZJ, (CharSequence) "back_to_message_tab_from_chat", false, 2, (Object) null)) {
                    str2 = "exit_chat";
                } else {
                    str2 = null;
                }
            }
            if (zLIZJ2) {
                C20536515Hk c20536515HkLIZ = PushGuideManager.LJI.LIZ();
                if (c20536515HkLIZ != null && (bannerStruct = c20536515HkLIZ.LJ) != null) {
                    incentiveType = bannerStruct.getIncentiveType();
                } else {
                    incentiveType = null;
                }
                PushGuideManager.LJIILJJIL(pushGuideManager, PushGuideManager.LIZIZ, "open", num2, null, str2, incentiveType, null, 72);
            }
            PushGuideManager.LIZIZ = null;
            PushGuideManager.LJIILLIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.INotificationService
    public final PushGuide LIZIZ(final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "homepage_familiar")) {
            return new PushGuide() { // from class: X.15H3
                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final String LJFF() {
                    return "homepage_familiar";
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final String LJI() {
                    return "homepage_familiar";
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final String LJIIIIZZ() {
                    return "modal_view";
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final boolean LIZJ() {
                    return ImPushGuideExperiment.LIZ(4);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final void LJ() {
                    if (ImPushGuideUnificationExp.LIZ()) {
                        IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "homepage_familiar pingkong is cleared", null);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final void LJIILLIIL() {
                    if (ImPushGuideUnificationExp.LIZ()) {
                        super.LJIILLIIL();
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final List<String> LJII() {
                    if (ImPushGuideUnificationExp.LIZ()) {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_message_tab_center_dialog", "enter_message_tab_banner", "after_share", "homepage_familiar"});
                    }
                    return CollectionsKt__CollectionsJVMKt.listOf(C15H2.LJFF);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final boolean LIZ(String enterFrom2) {
                    Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                    C15HG.LIZJ("enter_friend_tab");
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    User curUser = platformAbility.getAccount().getCurUser();
                    if (curUser != null) {
                        curUser.getFriendCount();
                    }
                    if (LIZIZ(enterFrom2) && platformAbility.getUg().LJIJI()) {
                        return true;
                    }
                    return false;
                }
            };
        }
        if (!Intrinsics.areEqual(enterFrom, C15H2.LJFF) && !Intrinsics.areEqual(enterFrom, C15H2.LJI)) {
            if (Intrinsics.areEqual(enterFrom, "message_detail")) {
                return new PushGuide() { // from class: X.15FW
                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJFF() {
                        return "message_detail";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJI() {
                        return "message";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIIZZ() {
                        return "banner";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final List<String> LJII() {
                        return CollectionsKt__CollectionsJVMKt.listOf(null);
                    }
                };
            }
            if (Intrinsics.areEqual(enterFrom, "text_notice")) {
                return new PushGuide() { // from class: X.15HI
                    public static final String LJFF;

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJFF() {
                        return "text_notice";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJI() {
                        return "chat";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIIZZ() {
                        return LJFF;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final List<String> LJII() {
                        return CollectionsKt__CollectionsJVMKt.listOf("message_detail");
                    }

                    static {
                        String str;
                        if ((ImReplyFriendsPushExp.LIZ & 2) != 0) {
                            str = "banner";
                        } else {
                            str = "text";
                        }
                        LJFF = str;
                    }

                    {
                        this.LIZLLL = "first_send_message";
                        this.LIZIZ = "all";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJ() {
                        IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "text_notice pingkong is cleared", null);
                        Keva.getRepo("open_push_guide_repo_name").erase(LJIIIZ());
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJIILLIIL() {
                        PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                        long jLJIILIIL = PushGuide.LJIILIIL();
                        if (noticeGuideShowInfoLJIIL.getLastShowTimeInDay() == 0) {
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeInDay(jLJIILIIL);
                            IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "set last time showInfo.lastShowTimeInDay", null);
                        } else if (noticeGuideShowInfoLJIIL.getLastShowTimeInDay() != jLJIILIIL) {
                            IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("two timestaps are not same day ");
                            sb.append(noticeGuideShowInfoLJIIL.getShowTimes());
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeInDay(jLJIILIIL);
                        } else {
                            IMModuleTag iMModuleTag2 = IMModuleTag.AUTH_GUIDE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("two timestaps are same day ");
                            sb2.append(noticeGuideShowInfoLJIIL.getShowTimes());
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        }
                        Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZIZ(String enterFrom2) {
                        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                        PushGuideManager.LIZ.getClass();
                        if (!PushGuideManager.LJIIL("text_notice") && !PushGuideManager.LJIIL("message_detail") && !PushGuideManager.LJIIL("message_detail_banner")) {
                            if (LJIIL().getLastShowTimeInDay() + (((C785380Ukf) TextPushGuideSettings.LIZIZ.getValue()).LIZ() * 3600000) <= System.currentTimeMillis()) {
                                if (ImPushGuideUnificationSetting.LIZ().LIZLLL() == 1) {
                                    PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(enterFrom2);
                                    if (pushGuideLJIIJ != null) {
                                        if (PushGuide.LJIILJJIL(PushGuide.LJIILIIL(), pushGuideLJIIJ.LJIIL())) {
                                            IMLog.i("ImLog_[AUTH_GUIDE] text_notice isShowToday");
                                            return false;
                                        }
                                    }
                                    if (ImPushGuideUnificationExp.LIZIZ().getDisplay_day() != 0) {
                                        return LIZLLL();
                                    }
                                }
                                return true;
                            }
                            IMLog.i("PushGuideManager", "!canShow because last time too later");
                            return false;
                        }
                        IMLog.i("PushGuideManager", "!canShowInThisStart");
                        return false;
                    }
                };
            }
            if (Intrinsics.areEqual(enterFrom, "message_tab_banner")) {
                return new C15HL();
            }
            if (Intrinsics.areEqual(enterFrom, "enter_message_tab_banner")) {
                return new PushGuide() { // from class: X.15HH
                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJFF() {
                        return "enter_message_tab_banner";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJI() {
                        return "message";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIIZZ() {
                        return "banner";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZJ() {
                        return true;
                    }

                    {
                        this.LIZLLL = "enter_message_tab_banner";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJ() {
                        IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "enter_message_tab_banner pingkong is cleared", null);
                        Keva.getRepo("open_push_guide_repo_name").erase(LJIIIZ());
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final List<String> LJII() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_message_tab_center_dialog", "after_share", "homepage_familiar"});
                        }
                        return CollectionsKt__CollectionsJVMKt.listOf(null);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJIILLIIL() {
                        PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                        long jLJIILIIL = PushGuide.LJIILIIL();
                        if (noticeGuideShowInfoLJIIL.getLastShowTimeInDay() == 0) {
                            IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("set last time ");
                            sb.append(jLJIILIIL);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeInDay(jLJIILIIL);
                        } else if (noticeGuideShowInfoLJIIL.getLastShowTimeInDay() != jLJIILIIL) {
                            IMModuleTag iMModuleTag2 = IMModuleTag.AUTH_GUIDE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("two timestaps are not same day ");
                            sb2.append(noticeGuideShowInfoLJIIL.getShowTimes());
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeInDay(jLJIILIIL);
                        } else {
                            IMModuleTag iMModuleTag3 = IMModuleTag.AUTH_GUIDE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("two timestaps are same day ");
                            sb3.append(noticeGuideShowInfoLJIIL.getShowTimes());
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                        }
                        Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZ(String enterFrom2) {
                        String str;
                        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                        PushGuideManager.LIZ.getClass();
                        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
                        if (curUser == null || curUser.getFriendCount() <= 0) {
                            return false;
                        }
                        if (ImPushGuideUnificationSetting.LIZ().LIZ() == 1) {
                            for (String str2 : LJII()) {
                                PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                                if (str2 == null) {
                                    str = "";
                                } else {
                                    str = str2;
                                }
                                pushGuideManager.getClass();
                                PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
                                if (pushGuideLJIIJ != null) {
                                    if (PushGuide.LJIILJJIL(PushGuide.LJIILIIL(), pushGuideLJIIJ.LJIIL())) {
                                        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("enter_message_tab_banner isShowToday ");
                                        sb.append(str2);
                                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                        return false;
                                    }
                                }
                            }
                            if (ImPushGuideUnificationExp.LIZIZ().getDisplay_day() != 0) {
                                return LIZLLL();
                            }
                            return PushBannerFrequencyControl.LIZ();
                        }
                        return PushBannerFrequencyControl.LIZ();
                    }
                };
            }
            if (Intrinsics.areEqual(enterFrom, "enter_message_tab_center_dialog")) {
                return new PushGuide() { // from class: X.15FQ
                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJFF() {
                        return "enter_message_tab_center_dialog";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJI() {
                        return "message";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIIZZ() {
                        return "dialog";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZJ() {
                        return AbTestOpenPushPopupWindow.LIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJ() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "enter_message_tab_center_dialog pingkong is cleared", null);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJIILLIIL() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            super.LJIILLIIL();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final List<String> LJII() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"after_share", "enter_message_tab_banner", "homepage_familiar", "enter_message_tab_center_dialog"});
                        }
                        return CollectionsKt__CollectionsJVMKt.listOf(null);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZ(String enterFrom2) {
                        String str;
                        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                        if (!AbTestOpenPushPopupWindow.LIZ()) {
                            return false;
                        }
                        PushGuide.NoticeGuideShowInfo guideShowInfo = LJIIL();
                        long jLJIILIIL = PushGuide.LJIILIIL();
                        long jLIZ = ((C787700UoP) OpenPushPopupWindowSetting.LIZIZ.getValue()).LIZ();
                        Intrinsics.checkNotNullParameter(guideShowInfo, "guideShowInfo");
                        long j = 60;
                        if (guideShowInfo.getLastShowTimeInDay() + (jLIZ * 24 * j * j * 1000) > jLJIILIIL || !ArraysKt___ArraysKt.contains(OpenPushPopupWindowSetting.LIZ(), Integer.valueOf(C1738750vEs.LIZ()))) {
                            return false;
                        }
                        for (String str2 : LJII()) {
                            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                            if (str2 == null) {
                                str = "";
                            } else {
                                str = str2;
                            }
                            pushGuideManager.getClass();
                            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
                            if (pushGuideLJIIJ != null) {
                                if (PushGuide.LJIILJJIL(PushGuide.LJIILIIL(), pushGuideLJIIJ.LJIIL())) {
                                    IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("enter_message_tab_center_dialog isShowToday ");
                                    sb.append(str2);
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                };
            }
            if (Intrinsics.areEqual(enterFrom, "message_detail_banner")) {
                return new PushGuide() { // from class: X.15HJ
                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJFF() {
                        return "message_detail_banner";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJI() {
                        return "chat";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIIZZ() {
                        return "banner";
                    }

                    {
                        this.LIZLLL = "message_detail_banner";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final List<String> LJII() {
                        return CollectionsKt__CollectionsJVMKt.listOf(null);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIZ() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                        sb.append('_');
                        sb.append("open_push_guide_repo_message_detail_v2_key_new");
                        return StringBuilderCache.release(sb);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJIILLIIL() {
                        PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                        noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                        if (noticeGuideShowInfoLJIIL.getShowTimes() > TabPushGuideSettings.LIZ().LIZLLL()) {
                            noticeGuideShowInfoLJIIL.setShowTimes(1);
                        }
                        noticeGuideShowInfoLJIIL.setLastShowTimeInDay(System.currentTimeMillis());
                        Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZ(String enterFrom2) {
                        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                        PushGuideManager.LIZ.getClass();
                        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
                        if (curUser == null || curUser.getFriendCount() <= 0) {
                            return false;
                        }
                        if (LJIIL().getShowTimes() < TabPushGuideSettings.LIZ().LIZLLL() || r2.getLastShowTimeInDay() + (TabPushGuideSettings.LIZ().LIZIZ() * 86400000) <= System.currentTimeMillis()) {
                            return true;
                        }
                        IMLog iMLog = IMLog.LIZ;
                        return false;
                    }
                };
            }
            if (!Intrinsics.areEqual(enterFrom, "personal_homepage") && !Intrinsics.areEqual(enterFrom, "message")) {
                if (Intrinsics.areEqual(enterFrom, "after_live_follow")) {
                    return new PushGuide() { // from class: X.15FS
                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZ(String enterFrom2) {
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZJ() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJFF() {
                            return "after_live_follow";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJI() {
                            return "live_follow";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIIIZZ() {
                            return "modal_view";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final List<String> LJII() {
                            return CollectionsKt__CollectionsJVMKt.listOf(null);
                        }
                    };
                }
                if (Intrinsics.areEqual(enterFrom, "push_remind_dialog")) {
                    return new PushGuide() { // from class: X.15HN
                        public final C1919260zw1 LJFF;
                        public final long LJI;
                        public final long LJII;

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJFF() {
                            return "push_remind_dialog";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJI() {
                            return "chat";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIIIZZ() {
                            return "dialog";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZJ() {
                            return ImShowFriendRemindOpenPushExperiment.LIZ();
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final List<String> LJII() {
                            return CollectionsKt__CollectionsJVMKt.listOf("");
                        }

                        {
                            C1919260zw1 c1919260zw1LIZIZ = ((C1919250zw0) ImRemindFriendOpenPushSetting.LIZIZ.getValue()).LIZIZ();
                            this.LJFF = c1919260zw1LIZIZ;
                            this.LJI = (long) (c1919260zw1LIZIZ.LIZJ() * 3600000);
                            this.LJII = (long) (c1919260zw1LIZIZ.LIZIZ() * 86400000);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJ() {
                            String json;
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            noticeGuideShowInfoLJIIL.setShowTimes(0);
                            try {
                                json = new Gson().toJson(noticeGuideShowInfoLJIIL);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.be.gu.pus16", "clestim1", "java/lang/Throwable", ProfileManager.VERSION);
                                C559630LqQ.LJI(th, false, false, 14);
                            }
                            if (json == null) {
                                json = "";
                            }
                            Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), json);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJIILLIIL() {
                            String json;
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeInDay(System.currentTimeMillis());
                            try {
                                json = new Gson().toJson(noticeGuideShowInfoLJIIL);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.be.gu.pus16", "sespusgutista8", "java/lang/Throwable", ProfileManager.VERSION);
                                C559630LqQ.LJI(th, false, false, 14);
                            }
                            if (json == null) {
                                json = "";
                            }
                            Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), json);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZ(String enterFrom2) {
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            PushGuideManager.LIZ.getClass();
                            if (!ImShowFriendRemindOpenPushExperiment.LIZ()) {
                                return false;
                            }
                            if (PushGuideManager.LJIIL("push_remind_dialog")) {
                                IMLog.i("!canShowInThisStart");
                                return false;
                            }
                            if (LJIIL().getLastShowTimeInDay() + this.LJI <= System.currentTimeMillis()) {
                                PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                                if (noticeGuideShowInfoLJIIL.getShowTimes() >= this.LJFF.LIZ()) {
                                    if (noticeGuideShowInfoLJIIL.getLastShowTimeInDay() + this.LJII <= System.currentTimeMillis()) {
                                        LJ();
                                    } else {
                                        IMLog.i("!canShowInValidDays because last time too later");
                                        return false;
                                    }
                                }
                                return true;
                            }
                            IMLog.i("!canShowInValidHours because last time too later");
                            return false;
                        }
                    };
                }
                if (Intrinsics.areEqual(enterFrom, "im_continues_chat_open_push_guide")) {
                    return new PushGuide() { // from class: X.15HK
                        public static final /* synthetic */ int LJFF = 0;

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJFF() {
                            return "im_continues_chat_open_push_guide";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJI() {
                            return "im_continues_chat_open_push";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIIIZZ() {
                            return "dialog";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final List<String> LJII() {
                            return CollectionsKt__CollectionsJVMKt.listOf("");
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZJ() {
                            if (!((C1994407kp) IMContinuesChatPushGuideExp.LIZIZ.getValue()).LIZ() || ((C1748360vUN) IMContinuesChatPushGuideLocalSetting.LIZIZ.getValue()).LIZ()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJIILLIIL() {
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeS(System.currentTimeMillis() / 1000);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("open_push_guide_repo_name", 1).storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
                            C14UL.LIZJ(PushGuideScene.CHAT);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZ(String enterFrom2) {
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            if (!LIZJ()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("im_continues_chat_open_push");
                                sb.append(' ');
                                sb.append("im_continues_chat_open_push_guide");
                                sb.append(" skip by exp");
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return false;
                            }
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            PushGuideManager.LIZ.getClass();
                            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("im_continues_chat_open_push_guide");
                            if (pushGuideLJIIJ != null) {
                                PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL2 = pushGuideLJIIJ.LJIIL();
                                if (((System.currentTimeMillis() / 1000) - noticeGuideShowInfoLJIIL2.getLastShowTimeS()) / 86400 >= ((C1919270zw2) IMContinuesChatPushGuideSetting.LIZIZ.getValue()).LIZ()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("im_continues_chat_open_push");
                                    sb2.append(" ImContinuesChatOpenTipModel resetShowTimesIfOverExpYDays");
                                    IMLog.LIZ(StringBuilderCache.release(sb2));
                                    noticeGuideShowInfoLJIIL2.setShowTimes(0);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("open_push_guide_repo_name", 1).storeString(pushGuideLJIIJ.LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL2));
                                }
                            }
                            double dCurrentTimeMillis = ((System.currentTimeMillis() / 1000) - noticeGuideShowInfoLJIIL.getLastShowTimeS()) / 3600;
                            Lazy lazy = IMContinuesChatPushGuideSetting.LIZIZ;
                            if (dCurrentTimeMillis < ((C1919270zw2) lazy.getValue()).LIZLLL()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("im_continues_chat_open_push");
                                sb3.append(' ');
                                sb3.append("im_continues_chat_open_push_guide");
                                sb3.append(" skip by show in xhours");
                                IMLog.LIZJ(StringBuilderCache.release(sb3));
                                return false;
                            }
                            if (noticeGuideShowInfoLJIIL.getShowTimes() >= ((C1919270zw2) lazy.getValue()).LIZIZ()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("im_continues_chat_open_push");
                                sb4.append(' ');
                                sb4.append("im_continues_chat_open_push_guide");
                                sb4.append(" skip showtime is too much");
                                IMLog.LIZJ(StringBuilderCache.release(sb4));
                                return false;
                            }
                            if (!C0HDD.LIZJ(C1740710vI2.LIZJ())) {
                                return true;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("im_continues_chat_open_push");
                            sb5.append(' ');
                            sb5.append("im_continues_chat_open_push_guide");
                            sb5.append(" skip by Notification has enable");
                            IMLog.LIZJ(StringBuilderCache.release(sb5));
                            return false;
                        }
                    };
                }
                if (Intrinsics.areEqual(enterFrom, "chat")) {
                    return new PushGuide() { // from class: X.15FU
                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZ(String enterFrom2) {
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZJ() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJFF() {
                            return "chat";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJI() {
                            return "chat";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIIIZZ() {
                            return "modal_view";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final List<String> LJII() {
                            return CollectionsKt__CollectionsJVMKt.listOf("chat");
                        }
                    };
                }
                if (Intrinsics.areEqual(enterFrom, "reply_fiends_push_guide")) {
                    return new PushGuide() { // from class: X.0vXG
                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZJ() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJFF() {
                            return "reply_fiends_push_guide";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJI() {
                            return "reply_fiends_push_guide";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIIIZZ() {
                            return "reply_fiends_push_guide";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final List<String> LJII() {
                            return CollectionsKt__CollectionsJVMKt.listOf("");
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZ(String enterFrom2) {
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            long lastShowTimeS = LJIIL().getLastShowTimeS();
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                            C1750190vXK c1750190vXK = IMKevaConfig.Companion;
                            c1750190vXK.getClass();
                            long replyFriendsChatOpenPushGuideShowTime = jCurrentTimeMillis2 - C1750190vXK.LIZ().getReplyFriendsChatOpenPushGuideShowTime();
                            int i = ImReplyFriendsPushExp.LIZ;
                            if (replyFriendsChatOpenPushGuideShowTime > ((C1747370vSm) ImReplyFriendsPushSetting.LIZIZ.getValue()).LIZLLL()) {
                                c1750190vXK.getClass();
                                C1750190vXK.LIZ().setReplyFriendsChatOpenPushGuideExitCount(0L);
                                C1750190vXK.LIZ().setReplyFriendsChatOpenPushGuideShowTime(0L);
                                C15HO.LIZ(0L);
                            }
                            if (C1750190vXK.LIZ().getReplyFriendsChatOpenPushGuideExitCount() >= ((C1747370vSm) r8.getValue()).LIZJ()) {
                                IMLog iMLog = IMLog.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("reply_fiends_push_guide is exit, count is ");
                                sb.append(C1750190vXK.LIZ().getReplyFriendsChatOpenPushGuideExitCount());
                                String text = StringBuilderCache.release(sb);
                                Intrinsics.checkNotNullParameter(iMLog, "<this>");
                                Intrinsics.checkNotNullParameter(text, "text");
                                return false;
                            }
                            if (jCurrentTimeMillis - lastShowTimeS < ((C1747370vSm) r8.getValue()).LJ()) {
                                IMLog iMLog2 = IMLog.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("reply_fiends_push_guide request time fail, last fail time is ");
                                sb2.append(lastShowTimeS);
                                String text2 = StringBuilderCache.release(sb2);
                                Intrinsics.checkNotNullParameter(iMLog2, "<this>");
                                Intrinsics.checkNotNullParameter(text2, "text");
                                return false;
                            }
                            return true;
                        }
                    };
                }
                if (Intrinsics.areEqual(enterFrom, "chat_from_close_friend")) {
                    return new PushGuide() { // from class: X.15HM
                        public String LJFF = "moment_push_open_remind";
                        public String LJI = "only_friend";

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJFF() {
                            return "chat_from_close_friend";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJI() {
                            return "chat";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIIIZZ() {
                            return "modal_view";
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIJ() {
                            return this.LJI;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final String LJIIJJI() {
                            return this.LJFF;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final List<String> LJII() {
                            return CollectionsKt__CollectionsJVMKt.listOf("chat_from_close_friend");
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJ() {
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            noticeGuideShowInfoLJIIL.setShowTimes(0);
                            LJIJ(noticeGuideShowInfoLJIIL);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZJ() {
                            if (((Number) AbTestCloseFriendOpenPush.LIZ.getValue()).intValue() != 0) {
                                return true;
                            }
                            return false;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJIILLIIL() {
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
                            noticeGuideShowInfoLJIIL.setLastShowTimeS(System.currentTimeMillis() / 1000);
                            LJIJ(noticeGuideShowInfoLJIIL);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJIILL(String str) {
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            this.LJI = str;
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final void LJIIZILJ(String str) {
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            this.LJFF = str;
                        }

                        public final void LJIJ(PushGuide.NoticeGuideShowInfo noticeGuideShowInfo) {
                            String json;
                            try {
                                json = new Gson().toJson(noticeGuideShowInfo);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.be.gu.clo55", "sto1si", "java/lang/Throwable", ProfileManager.VERSION);
                                C559630LqQ.LJI(th, false, false, 14);
                            }
                            if (json == null) {
                                json = "";
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("open_push_guide_repo_name", 1).storeString(LJIIIZ(), json);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                        public final boolean LIZ(String enterFrom2) {
                            int iIntValue;
                            int iIntValue2;
                            int iIntValue3;
                            Integer numLIZIZ;
                            Integer numLIZIZ2;
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            if (!LIZJ()) {
                                return false;
                            }
                            PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
                            int showTimes = noticeGuideShowInfoLJIIL.getShowTimes();
                            Integer numLIZ = CloseFriendPushDialogExitSetting.LIZ().LIZ();
                            if (numLIZ != null) {
                                iIntValue = numLIZ.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (showTimes >= iIntValue) {
                                long jCurrentTimeMillis = ((System.currentTimeMillis() / 1000) - noticeGuideShowInfoLJIIL.getLastShowTimeS()) / 86400;
                                C15HQ c15hqLIZ = CloseFriendPushDialogExitSetting.LIZ();
                                if (c15hqLIZ != null && (numLIZIZ2 = c15hqLIZ.LIZIZ()) != null) {
                                    iIntValue2 = numLIZIZ2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                if (jCurrentTimeMillis >= iIntValue2) {
                                    noticeGuideShowInfoLJIIL.setShowTimes(0);
                                    LJIJ(noticeGuideShowInfoLJIIL);
                                }
                                C15HQ c15hqLIZ2 = CloseFriendPushDialogExitSetting.LIZ();
                                if (c15hqLIZ2 != null && (numLIZIZ = c15hqLIZ2.LIZIZ()) != null) {
                                    iIntValue3 = numLIZIZ.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                if (jCurrentTimeMillis < iIntValue3) {
                                    return false;
                                }
                            }
                            return true;
                        }
                    };
                }
                if (!StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "after_share", false, 2, (Object) null)) {
                    return null;
                }
                return new PushGuide(enterFrom) { // from class: X.15FO
                    public final String LJFF;

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJFF() {
                        return "after_share";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJIIIIZZ() {
                        return "modal_view";
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final String LJI() {
                        return StringsKt__StringsKt.removeSuffix(this.LJFF, (CharSequence) "after_share");
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJIILLIIL() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            super.LJIILLIIL();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final void LJ() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "after_share pingkong is cleared", null);
                            PushGuideManager.LIZ.getClass();
                            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("enter_message_tab_banner");
                            if (pushGuideLJIIJ != null) {
                                pushGuideLJIIJ.LJ();
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final List<String> LJII() {
                        if (ImPushGuideUnificationExp.LIZ()) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_message_tab_center_dialog", "enter_message_tab_banner", "homepage_familiar", "after_share"});
                        }
                        return CollectionsKt__CollectionsJVMKt.listOf("after_share");
                    }

                    {
                        Intrinsics.checkNotNullParameter(enterFrom, "mobEnterFrom");
                        this.LJFF = enterFrom;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                    public final boolean LIZ(String enterFrom2) {
                        String str;
                        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                        PushGuideManager.LIZ.getClass();
                        for (String str2 : LJII()) {
                            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                            if (str2 == null) {
                                str = "";
                            } else {
                                str = str2;
                            }
                            pushGuideManager.getClass();
                            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
                            if (pushGuideLJIIJ != null) {
                                if (PushGuide.LJIILJJIL(PushGuide.LJIILIIL(), pushGuideLJIIJ.LJIIL())) {
                                    IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("after_share isShowToday ");
                                    sb.append(str2);
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                };
            }
            return new PushGuide(enterFrom) { // from class: X.15FY
                public final String LJFF;

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final boolean LIZJ() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final String LJIIIIZZ() {
                    return "bottom_banner";
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final String LJFF() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final String LJI() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
                public final List<String> LJII() {
                    return CollectionsKt__CollectionsJVMKt.listOf("personal_homepage");
                }

                {
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    this.LJFF = enterFrom;
                    this.LIZIZ = "only_friend";
                }
            };
        }
        return new C15H2();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.INotificationService
    public final boolean LJ(boolean z, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!sessionInfo.isEnterpriseChat()) {
            if (!sessionInfo.isSingleChat() && !sessionInfo.isGroupChat()) {
                return false;
            }
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            PushGuideScene pushGuideScene = PushGuideScene.DEFAULT;
            pushGuideManager.getClass();
            return PushGuideManager.LIZLLL("text_notice", true, pushGuideScene, z);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.INotificationService
    public final void LJFF(double d, String str) {
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
        if (pushGuideLJIIJ != null) {
            if (!PushGuideManager.LJIIL(pushGuideLJIIJ.LJFF())) {
                pushGuideLJIIJ.LJIILLIIL();
                PushGuideManager.LJIJJ(pushGuideLJIIJ.LJFF());
            }
            pushGuideLJIIJ.LIZ = d;
            if (str == null) {
                str = "";
            }
            pushGuideLJIIJ.LJ = str;
            PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJ, "show", null, null, null, null, null, 124);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.INotificationService
    public final void LIZLLL(Context context, LifecycleOwner lifecycleOwner, double d, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LIZ = d;
            String str3 = "";
            if (str == null) {
                str = "";
            }
            pushGuideLJIIJ.LIZJ = str;
            if (str2 != null) {
                str3 = str2;
            }
            pushGuideLJIIJ.LJ = str3;
        } else {
            pushGuideLJIIJ = null;
        }
        PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJ, "click", null, null, null, null, null, 124);
        PushGuideManager.LJIILIIL(pushGuideLJIIJ, context);
        PushGuideManager.LJIILL(pushGuideLJIIJ, context, lifecycleOwner);
    }
}
