package com.ss.android.ugc.aweme.socialnotice.count;

import X.C205139158s;
import X.C205160159n;
import X.C2243141Ck9;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCountClearBadCaseOpt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeCountClearManager {
    public static List<Integer> LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(698));
    public static boolean LIZJ;

    public static Keva LIZIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("notice_latest_time", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static String LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        sb.append("_c_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        sb.append("_l_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        sb.append("_m_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void LJ(Integer num) {
        if (num != null) {
            num.intValue();
            num.intValue();
            long j = LIZIZ().getLong(LIZJ(num.intValue()), 0L);
            if (j > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recordGroupUnreadClear: ");
                sb.append(num);
                sb.append(", ");
                sb.append(j);
                C2243141Ck9.LIZIZ(StringBuilderCache.release(sb));
                Long lValueOf = Long.valueOf(j);
                num.intValue();
                if (lValueOf != null) {
                    lValueOf.longValue();
                    LIZIZ().storeLong(LIZ(num.intValue()), lValueOf.longValue());
                }
                num.intValue();
                LIZIZ().storeLong(LIZLLL(num.intValue()), System.currentTimeMillis() / 1000);
            }
        }
    }

    public static void LJFF(NoticeList noticeList) {
        List<NoticeCount> items;
        long jLongValue;
        long j;
        long j2;
        if (!NoticeCountClearBadCaseOpt.LIZ()) {
            return;
        }
        List<Integer> checkCountGroups = noticeList.getCheckCountGroups();
        if (checkCountGroups != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : checkCountGroups) {
                if (C205139158s.LIZIZ.LJIIZILJ(((Number) obj).intValue())) {
                    arrayList.add(obj);
                }
            }
            LIZ = arrayList;
        }
        List<Integer> list = LIZ;
        if (list != null && (items = noticeList.getItems()) != null) {
            for (NoticeCount noticeCount : items) {
                if (((ArrayList) list).contains(Integer.valueOf(noticeCount.getGroup()))) {
                    Long latestTime = noticeCount.getLatestTime();
                    long jLongValue2 = 0;
                    if (latestTime != null && latestTime.longValue() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("try update group ");
                        sb.append(noticeCount.getGroup());
                        sb.append(", latestTime: ");
                        sb.append(noticeCount.getLatestTime());
                        C2243141Ck9.LIZIZ(StringBuilderCache.release(sb));
                        Long latestTime2 = noticeCount.getLatestTime();
                        if (latestTime2 != null) {
                            jLongValue = latestTime2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Integer numValueOf = Integer.valueOf(noticeCount.getGroup());
                        if (numValueOf != null) {
                            numValueOf.intValue();
                            j = LIZIZ().getLong(LIZ(numValueOf.intValue()), 0L);
                        } else {
                            j = 0;
                        }
                        if (jLongValue <= j) {
                            if (noticeCount.getCount() > 0) {
                                int group = noticeCount.getGroup();
                                int count = noticeCount.getCount();
                                Long latestTime3 = noticeCount.getLatestTime();
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("group", group);
                                eventMapBuilderNewBuilder.appendParam("count", count);
                                eventMapBuilderNewBuilder.appendParam("latest_time", latestTime3);
                                eventMapBuilderNewBuilder.appendParam("is_high_fan_style", String.valueOf(C205160159n.LIZLLL()));
                                Integer numValueOf2 = Integer.valueOf(group);
                                if (numValueOf2 != null) {
                                    numValueOf2.intValue();
                                    j2 = LIZIZ().getLong(LIZLLL(numValueOf2.intValue()), 0L);
                                } else {
                                    j2 = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("mark_read_time", j2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("interaction_notice_count_disaster_recovery", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager", "com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager", "mobClearedNoticeCountInconsistency", "(IILjava/lang/Long;)V", "0");
                                noticeCount.setCount(0);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("clear latestTime ");
                                sb2.append(noticeCount.getLatestTime());
                                sb2.append(" by clear Time ");
                                Integer numValueOf3 = Integer.valueOf(noticeCount.getGroup());
                                if (numValueOf3 != null) {
                                    numValueOf3.intValue();
                                    jLongValue2 = LIZIZ().getLong(LIZ(numValueOf3.intValue()), 0L);
                                }
                                sb2.append(jLongValue2);
                                C2243141Ck9.LIZIZ(StringBuilderCache.release(sb2));
                            }
                        } else if (noticeCount.getCount() > 0) {
                            Integer numValueOf4 = Integer.valueOf(noticeCount.getGroup());
                            Long latestTime4 = noticeCount.getLatestTime();
                            if (latestTime4 != null) {
                                jLongValue2 = latestTime4.longValue();
                            }
                            Long lValueOf = Long.valueOf(jLongValue2);
                            if (numValueOf4 != null) {
                                numValueOf4.intValue();
                                if (lValueOf != null) {
                                    lValueOf.longValue();
                                    LIZIZ().storeLong(LIZJ(numValueOf4.intValue()), lValueOf.longValue());
                                }
                            }
                        }
                    } else {
                        Integer numValueOf5 = Integer.valueOf(noticeCount.getGroup());
                        if (numValueOf5 != null) {
                            numValueOf5.intValue();
                            LIZIZ().erase(LIZJ(numValueOf5.intValue()));
                            LIZIZ().erase(LIZ(numValueOf5.intValue()));
                            LIZIZ().erase(LIZLLL(numValueOf5.intValue()));
                        }
                    }
                }
            }
        }
        if (!LIZJ) {
            LIZJ = true;
            AccountProxyService.userService().addUserChangeListener((IAccountUserService.IAccountUserChangeListener) LIZIZ.getValue());
        }
    }
}
