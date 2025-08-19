package com.ss.android.ugc.aweme.wechattask;

import X.C1114080ezL;
import X.C1139710feg;
import X.C1280290jJQ;
import X.C19921012qD;
import X.C1GPT;
import X.C1GPW;
import X.C1GPX;
import X.C21630519eG;
import X.C21631219eN;
import X.C779860Ubl;
import Y.AConsumerS138S0100000_51;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster.api.TaskNativeRequest;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1000100_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class WeChatTaskRulesManager {
    public String LIZ;
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public final ConcurrentHashSet<String> LIZJ = new ConcurrentHashSet<>();
    public final ConcurrentHashSet<String> LIZLLL;
    public C1GPW LJ;
    public final C1GPT LJFF;

    public WeChatTaskRulesManager() {
        new ConcurrentHashSet();
        this.LIZLLL = new ConcurrentHashSet<>();
        this.LJFF = new C1GPT();
    }

    public final boolean LIZ() {
        C1GPW c1gpw = this.LJ;
        if (c1gpw == null || !Intrinsics.areEqual(c1gpw.LJIIJ(), Boolean.TRUE)) {
            return false;
        }
        C1GPW c1gpw2 = this.LJ;
        if (c1gpw2 != null && Intrinsics.areEqual(c1gpw2.LJIIIZ(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL() {
        final String str;
        String str2;
        Keva kevaLIZ = C19921012qD.LIZ();
        String str3 = "";
        Pair pair = new Pair(kevaLIZ.getString("need_award_invite_code", ""), new Pair(kevaLIZ.getString("need_award_invite_aweme_id", ""), kevaLIZ.getString("need_award_video_author_uid", "")));
        String str4 = (String) pair.getFirst();
        Pair pair2 = (Pair) pair.getSecond();
        String str5 = null;
        if (pair2 != null) {
            str = (String) pair2.getFirst();
        } else {
            str = null;
        }
        Pair pair3 = (Pair) pair.getSecond();
        if (pair3 != null) {
            str5 = (String) pair3.getSecond();
        }
        final String string = C19921012qD.LIZ().getString("need_award_video_share_position", "");
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str)) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String str6 = "/aweme/ug/lite/luckyapi/v1/awemelite/feed_fission/invite_done/";
            TaskNativeRequest taskNativeRequest = C1280290jJQ.LIZ;
            if (str4 == null) {
                str4 = "";
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (str5 != null) {
                str3 = str5;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("invite_token", str4);
            jsonObject.addProperty("aweme_id", str2);
            jsonObject.addProperty("video_author_uid", str3);
            C1280290jJQ.LIZ.feedFissionInviteDone(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C1139710feg<C1GPX>, Unit>() { // from class: com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager$tryAwardShare$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:107:0x0214  */
                /* JADX WARN: Removed duplicated region for block: B:12:0x004c A[PHI: r14
                  0x004c: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:11:0x004a, B:9:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[PHI: r14
                  0x0052: PHI (r14v2 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:11:0x004a, B:13:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[PHI: r12
                  0x0063: PHI (r12v6 java.lang.String) = (r12v0 java.lang.String), (r12v7 java.lang.String) binds: [B:22:0x0061, B:20:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[PHI: r12
                  0x0069: PHI (r12v5 java.lang.String) = (r12v0 java.lang.String), (r12v6 java.lang.String) binds: [B:22:0x0061, B:24:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0116  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x0145  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x014c  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1139710feg<X.C1GPX> r23) {
                    /*
                        Method dump skipped, instructions count: 634
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager$tryAwardShare$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 51), new AConsumerS138S0100000_51((Function1) new ALambdaS2S1000100_4("/aweme/ug/lite/luckyapi/v1/awemelite/feed_fission/invite_done/", jCurrentTimeMillis, 1), 51));
        }
    }

    public static void LIZIZ(String str) {
        C779860Ubl.LIZJ("WeChatTaskRulesManager", str);
        C21631219eN.LIZIZ.logRemindForTest(str);
    }

    public final void LIZJ(int i, String aid) {
        String str;
        String strLIZ;
        String strLJII;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (i == 2) {
            str = "feed";
        } else {
            str = "panel";
        }
        C1GPW c1gpw = this.LJ;
        String str2 = "";
        if (c1gpw == null || (strLIZ = c1gpw.LIZ()) == null) {
            strLIZ = "";
        }
        C1GPW c1gpw2 = this.LJ;
        if (c1gpw2 != null && (strLJII = c1gpw2.LJII()) != null) {
            str2 = strLJII;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", strLIZ);
        eventMapBuilderNewBuilder.appendParam("share_scene", str2);
        eventMapBuilderNewBuilder.appendParam("share_from", str);
        eventMapBuilderNewBuilder.appendParam("form", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("platform", "wechat");
        eventMapBuilderNewBuilder.appendParam("channel_type", "0");
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.wechattask.WechatEventHelper", "com.ss.android.ugc.aweme.wechattask.WechatEventHelper", "sharePanelClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJ(int i, Aweme aweme) {
        boolean z;
        boolean z2;
        User author;
        String str;
        int iIntValue;
        int iIntValue2;
        Integer numLJFF;
        Integer numLIZIZ;
        String strLJIIIIZZ;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        Boolean boolLJIIJ;
        String str2 = "";
        if (aweme != null) {
            if (!TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                z = false;
            } else {
                z = true;
            }
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
            if (iLJIIIZ != 0 && iLJIIIZ != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            Boolean boolValueOf = null;
            Boolean boolLJIIIZ = null;
            String strLJIIIIZZ2 = null;
            Integer numLIZIZ2 = null;
            if (!z2 || aweme.getAid() == null || (((author = aweme.getAuthor()) != null && author.isGovMediaVip()) || PrivacyPermissionService.LIZIZ.LIZ(aweme) || z || !AccountProxyService.userService().isLogin() || (aweme.getLiteInfo() != null && aweme.getLiteInfo().musicCoverButton != null))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aid=");
                sb.append(aweme.getAid());
                sb.append(",isAd=");
                sb.append(true ^ z2);
                sb.append(",isGov=");
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    boolValueOf = Boolean.valueOf(author2.isGovMediaVip());
                }
                sb.append(boolValueOf);
                sb.append(",private=");
                sb.append(PrivacyPermissionService.LIZIZ.LIZ(aweme));
                sb.append(",simple=");
                sb.append(z);
                sb.append(",login=");
                sb.append(AccountProxyService.userService().isLogin());
                LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            C1GPW c1gpw = this.LJ;
            if (c1gpw == null) {
                LIZIZ("rulesInfo is null");
                return;
            }
            if (!LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rulesInfo isOpen:");
                C1GPW c1gpw2 = this.LJ;
                if (c1gpw2 != null) {
                    boolLJIIJ = c1gpw2.LJIIJ();
                } else {
                    boolLJIIJ = null;
                }
                sb2.append(boolLJIIJ);
                sb2.append(" isExit:");
                C1GPW c1gpw3 = this.LJ;
                if (c1gpw3 != null) {
                    boolLJIIIZ = c1gpw3.LJIIIZ();
                }
                sb2.append(boolLJIIIZ);
                LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
            Integer numLJFF2 = c1gpw.LJFF();
            if (numLJFF2 != null && numLJFF2.intValue() == i) {
                AwemeLiteStruct liteInfo = aweme.getLiteInfo();
                if (liteInfo != null && (awemeLiteFeedFissionStruct = liteInfo.feedFission) != null) {
                    str = awemeLiteFeedFissionStruct.inviteToken;
                } else {
                    str = null;
                }
                if (!(!TextUtils.isEmpty(str))) {
                    LIZIZ("视频没有被后台圈中");
                    return;
                }
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                if (!TextUtils.isEmpty(aid)) {
                    Set<String> stringSet = C19921012qD.LIZ().getStringSet("has_coin_showed_aweme_wechat", new LinkedHashSet());
                    if (stringSet == null) {
                        stringSet = new LinkedHashSet<>();
                    }
                    if (stringSet.contains(aid)) {
                        LIZIZ("视频已经有发放师傅奖励");
                        return;
                    }
                }
                if (!ShareServiceImpl.LIZIZ().canShareVideoToWechat(aweme)) {
                    LIZIZ("canShareVideoToWechat false");
                    return;
                }
                INativeGoldTaskManager iNativeGoldTaskManagerLIZ = DowngradeNativeGoldTaskManagerImpl.LIZ();
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                String taskDoing = iNativeGoldTaskManagerLIZ.getTaskDoing(aid2);
                if (!TextUtils.isEmpty(taskDoing)) {
                    C1GPW c1gpw4 = this.LJ;
                    if (c1gpw4 != null) {
                        strLJIIIIZZ = c1gpw4.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    if (!Intrinsics.areEqual(taskDoing, strLJIIIIZZ)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("aid doingTask:");
                        sb3.append(taskDoing);
                        sb3.append(" but this task is ");
                        C1GPW c1gpw5 = this.LJ;
                        if (c1gpw5 != null) {
                            strLJIIIIZZ2 = c1gpw5.LJIIIIZZ();
                        }
                        sb3.append(strLJIIIIZZ2);
                        LIZIZ(StringBuilderCache.release(sb3));
                        return;
                    }
                }
                ConcurrentHashSet<String> concurrentHashSet = this.LIZJ;
                String aid3 = aweme.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                if (concurrentHashSet.contains(aid3)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("awemeid=");
                    sb4.append(aweme.getAid());
                    sb4.append(",tryingShowEntranceAids contains");
                    LIZIZ(StringBuilderCache.release(sb4));
                    return;
                }
                if (!this.LJFF.LIZ(c1gpw)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("awemeid=");
                    sb5.append(aweme.getAid());
                    sb5.append(",can't show by ineffectiveDisplayTimes");
                    LIZIZ(StringBuilderCache.release(sb5));
                    return;
                }
                ConcurrentHashSet<String> concurrentHashSet2 = this.LIZLLL;
                String aid4 = aweme.getAid();
                if (aid4 == null) {
                    aid4 = "";
                }
                if (concurrentHashSet2.contains(aid4)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("awemeid=");
                    sb6.append(aweme.getAid());
                    sb6.append(",can't show by other business use");
                    LIZIZ(StringBuilderCache.release(sb6));
                    return;
                }
                long jLIZ = C1114080ezL.LIZ() - C19921012qD.LIZ().getLong("invalid_show_time", 0L);
                C1GPW c1gpw6 = this.LJ;
                if (c1gpw6 != null && (numLIZIZ = c1gpw6.LIZIZ()) != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                if (jLIZ < iIntValue * 60 * 1000) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("awemeid=");
                    sb7.append(aweme.getAid());
                    sb7.append(",can't show latest show just diff");
                    sb7.append(jLIZ);
                    sb7.append(", needMin:");
                    C1GPW c1gpw7 = this.LJ;
                    if (c1gpw7 != null) {
                        numLIZIZ2 = c1gpw7.LIZIZ();
                    }
                    sb7.append(numLIZIZ2);
                    LIZIZ(StringBuilderCache.release(sb7));
                    return;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("awemeid=");
                sb8.append(aweme.getAid());
                sb8.append(",canShowCoin");
                C779860Ubl.LIZJ("WeChatTaskRulesManager", StringBuilderCache.release(sb8));
                String aid5 = aweme.getAid();
                if (aid5 != null) {
                    str2 = aid5;
                }
                if (this.LIZJ.contains(str2)) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("awemeid=");
                    sb9.append(str2);
                    sb9.append(",tryShowEntrance contains");
                    C779860Ubl.LIZJ("WeChatTaskRulesManager", StringBuilderCache.release(sb9));
                    return;
                }
                this.LIZJ.add(str2);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("awemeid=");
                sb10.append(str2);
                sb10.append(",canShowCoin");
                C779860Ubl.LIZJ("WeChatTaskRulesManager", StringBuilderCache.release(sb10));
                C21631219eN c21631219eN = C21631219eN.LIZIZ;
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("awemeid=");
                sb11.append(str2);
                sb11.append(",canShowCoin positionType:");
                sb11.append(i);
                c21631219eN.logRemindForTest(StringBuilderCache.release(sb11));
                QLiveData<C21630519eG> qLiveDataTaskLiveDate = c21631219eN.taskLiveDate();
                C1GPW c1gpw8 = this.LJ;
                if (c1gpw8 != null && (numLJFF = c1gpw8.LJFF()) != null) {
                    iIntValue2 = numLJFF.intValue();
                } else {
                    iIntValue2 = -1;
                }
                qLiveDataTaskLiveDate.postValue(new C21630519eG(str2, iIntValue2, 0));
                return;
            }
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("should show in position:");
            sb12.append(c1gpw.LJFF());
            sb12.append(" not position:");
            sb12.append(i);
            C779860Ubl.LIZJ("WeChatTaskRulesManager", StringBuilderCache.release(sb12));
        }
    }
}
