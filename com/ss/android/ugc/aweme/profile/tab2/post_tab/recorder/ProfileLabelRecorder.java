package com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder;

import X.AbstractC2261701DXp;
import X.C10HR;
import X.C1DY5;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes44.dex */
public final class ProfileLabelRecorder {
    public static final ProfileLabelRecorder LIZ = new ProfileLabelRecorder();
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static final HashMap<String, String> LIZJ = new HashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DISMISS_REASON {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DISMISS_REASON[] $VALUES;
        public static final DISMISS_REASON CLICK;
        public static final DISMISS_REASON MANUAL;
        public static final DISMISS_REASON ONLY_REPORT_BIZ;
        public static final DISMISS_REASON SHOW;

        public static EnumEntries<DISMISS_REASON> getEntries() {
            return $ENTRIES;
        }

        public static DISMISS_REASON[] values() {
            return (DISMISS_REASON[]) $VALUES.clone();
        }

        static {
            DISMISS_REASON dismiss_reason = new DISMISS_REASON("CLICK", 0);
            CLICK = dismiss_reason;
            DISMISS_REASON dismiss_reason2 = new DISMISS_REASON("SHOW", 1);
            SHOW = dismiss_reason2;
            DISMISS_REASON dismiss_reason3 = new DISMISS_REASON("MANUAL", 2);
            MANUAL = dismiss_reason3;
            DISMISS_REASON dismiss_reason4 = new DISMISS_REASON("ONLY_REPORT_BIZ", 3);
            ONLY_REPORT_BIZ = dismiss_reason4;
            DISMISS_REASON[] dismiss_reasonArr = {dismiss_reason, dismiss_reason2, dismiss_reason3, dismiss_reason4};
            $VALUES = dismiss_reasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dismiss_reasonArr);
        }

        public static DISMISS_REASON valueOf(String str) {
            return (DISMISS_REASON) Enum.valueOf(DISMISS_REASON.class, str);
        }

        public DISMISS_REASON(String str, int i) {
        }
    }

    public static boolean LIZLLL(String uid, String awemeId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append('_');
        sb.append(awemeId);
        return LIZIZ.contains(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(Aweme aweme, C1DY5 label) {
        String source;
        long jLongValue;
        String uniqueId;
        Long id;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(label, "label");
        if (label instanceof AbstractC2261701DXp) {
            CoverTopLeftCorner coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true);
            String uid = null;
            if (coverTopLeftCornerLIZIZ != null && Integer.valueOf(coverTopLeftCornerLIZIZ.getResidentType()) != null) {
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                String authorUid = aweme.getAuthorUid();
                User user = C10HR.LIZ;
                if (user != null) {
                    uid = user.getUid();
                }
                if (!Intrinsics.areEqual(authorUid, uid)) {
                    return;
                }
                CoverTopLeftCorner coverTopLeftCornerLIZIZ2 = ProfileAwemeExtKt.LIZIZ(aweme, true);
                if (coverTopLeftCornerLIZIZ2 == null || (source = coverTopLeftCornerLIZIZ2.getSource()) == null) {
                    source = "";
                }
                CoverTopLeftCorner coverTopLeftCornerLIZIZ3 = ProfileAwemeExtKt.LIZIZ(aweme, true);
                if (coverTopLeftCornerLIZIZ3 != null && (id = coverTopLeftCornerLIZIZ3.getId()) != null) {
                    jLongValue = id.longValue();
                } else {
                    jLongValue = -1;
                }
                CoverTopLeftCorner coverTopLeftCornerLIZIZ4 = ProfileAwemeExtKt.LIZIZ(aweme, true);
                if (coverTopLeftCornerLIZIZ4 != null && (uniqueId = coverTopLeftCornerLIZIZ4.getUniqueId()) != null) {
                    str = uniqueId;
                }
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(authorUid);
                    sb.append('_');
                    sb.append(aid);
                    String strRelease = StringBuilderCache.release(sb);
                    HashMap<String, String> map = LIZJ;
                    if (!map.containsKey(strRelease)) {
                        map.put(strRelease, LIZJ(jLongValue, aid, source, str));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addShowLabel, key=[");
                        sb2.append(strRelease);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                        Lazy lazy = PandaLog.LIZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.rec1.pro96", "aslab", "java/lang/Exception", ProfileManager.VERSION);
                    LIZJ.clear();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("addShowLabel, exception, uid=[");
                    sb3.append(aweme.getAuthorUid());
                    sb3.append("] , awemeId=[");
                    sb3.append(aid);
                    sb3.append("] , label=[");
                    sb3.append(label.getClass());
                    sb3.append(']');
                    PandaLog.LIZJ("PostTabLabelRecorder", StringBuilderCache.release(sb3), e);
                }
            }
        }
    }

    public static void LIZ(String uid, String awemeId, DISMISS_REASON reason) {
        String uid2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            String str = uid + '_' + awemeId;
            if (reason != DISMISS_REASON.ONLY_REPORT_BIZ) {
                LIZIZ.add(str);
            }
            User user = C10HR.LIZ;
            if (user != null) {
                uid2 = user.getUid();
            } else {
                uid2 = null;
            }
            if (Intrinsics.areEqual(uid, uid2)) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ProfileLabelRecorder$deleteLabelCache$1(uid, awemeId, null), 3, null);
            }
            Objects.toString(reason);
            Lazy lazy = PandaLog.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.rec1.pro96", "adismslab", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ.clear();
            PandaLog.LIZJ("PostTabLabelRecorder", "addDismissLabel, exception, awemeId=[" + awemeId + "] , reason=[" + reason + ']', e);
        }
    }

    public static String LIZJ(long j, String awemeId, String source, String uniqueId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LT_");
        sb.append(awemeId);
        sb.append('_');
        sb.append(source);
        sb.append('_');
        sb.append(j);
        sb.append('_');
        sb.append(uniqueId);
        return StringBuilderCache.release(sb);
    }
}
