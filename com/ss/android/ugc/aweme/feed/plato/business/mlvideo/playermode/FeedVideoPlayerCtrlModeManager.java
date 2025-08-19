package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode;

import X.C2229908hi;
import X.C2230008hj;
import X.C2230108hk;
import X.C23591096c;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedVideoPlayerCtrlModeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(416));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExitPlayerCtrlModeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExitPlayerCtrlModeType[] $VALUES;
        public static final ExitPlayerCtrlModeType AUTO;
        public static final ExitPlayerCtrlModeType CLICK_PAUSE;
        public static final ExitPlayerCtrlModeType FROM_USER;
        public static final ExitPlayerCtrlModeType OTHER;
        public static final ExitPlayerCtrlModeType VIDEO_FINISH;
        public final String type;

        public static EnumEntries<ExitPlayerCtrlModeType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static ExitPlayerCtrlModeType[] values() {
            return (ExitPlayerCtrlModeType[]) $VALUES.clone();
        }

        static {
            ExitPlayerCtrlModeType exitPlayerCtrlModeType = new ExitPlayerCtrlModeType("FROM_USER", 0, "other");
            FROM_USER = exitPlayerCtrlModeType;
            ExitPlayerCtrlModeType exitPlayerCtrlModeType2 = new ExitPlayerCtrlModeType("AUTO", 1, "auto");
            AUTO = exitPlayerCtrlModeType2;
            ExitPlayerCtrlModeType exitPlayerCtrlModeType3 = new ExitPlayerCtrlModeType("VIDEO_FINISH", 2, "video_finish");
            VIDEO_FINISH = exitPlayerCtrlModeType3;
            ExitPlayerCtrlModeType exitPlayerCtrlModeType4 = new ExitPlayerCtrlModeType("CLICK_PAUSE", 3, "pause");
            CLICK_PAUSE = exitPlayerCtrlModeType4;
            ExitPlayerCtrlModeType exitPlayerCtrlModeType5 = new ExitPlayerCtrlModeType("OTHER", 4, "other");
            OTHER = exitPlayerCtrlModeType5;
            ExitPlayerCtrlModeType[] exitPlayerCtrlModeTypeArr = {exitPlayerCtrlModeType, exitPlayerCtrlModeType2, exitPlayerCtrlModeType3, exitPlayerCtrlModeType4, exitPlayerCtrlModeType5};
            $VALUES = exitPlayerCtrlModeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exitPlayerCtrlModeTypeArr);
        }

        public static ExitPlayerCtrlModeType valueOf(String str) {
            return (ExitPlayerCtrlModeType) Enum.valueOf(ExitPlayerCtrlModeType.class, str);
        }

        public ExitPlayerCtrlModeType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (FeedVideoPlayerCtrlModeConfig.LIZ().LJFF() == 1 && FeedVideoPlayerCtrlSettingsConfig.LIZ() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(InterfaceC1659530tB6 interfaceC1659530tB6) {
        if (LJFF(interfaceC1659530tB6) || interfaceC1659530tB6 == null) {
            return false;
        }
        return LIZJ(interfaceC1659530tB6.getFragmentP(), interfaceC1659530tB6.getFeedParamP().getEventType());
    }

    @JvmStatic
    public static final boolean LJI(String str) {
        List<String> listLIZIZ = FeedVideoPlayerCtrlModeConfig.LIZ().LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        return !CollectionsKt___CollectionsKt.contains(listLIZIZ, str);
    }

    @JvmStatic
    public static final boolean LJFF(InterfaceC1659530tB6 interfaceC1659530tB6) {
        Aweme currentItem;
        FeedParam feedParamP;
        String eventType;
        if (interfaceC1659530tB6 == null || (currentItem = interfaceC1659530tB6.feedDataContext().getCurrentItem()) == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            return false;
        }
        return LJ(currentItem, eventType);
    }

    @JvmStatic
    public static final boolean LIZJ(Fragment fragment, String str) {
        if (LJI(str) || fragment == null || str == null || !CleanModeService.INSTANCE.isCleanModeOn(fragment, str)) {
            return false;
        }
        CleanModeCommand lastCommand = CleanModeExecutor.INSTANCE.getLastCommand(fragment, str);
        if (!C23591096c.LIZ(lastCommand) || lastCommand == null || !lastCommand.LIZ) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZIZ(ExitPlayerCtrlModeType type, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(type, "type");
        if (LJFF(feedContext)) {
            return;
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        boolean zIsCleanModeOn = cleanModeService.isCleanModeOn(feedContext.getFragmentP(), feedContext.getFeedParamP().getEventType());
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "feed_player_mode");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZ();
        cleanModeCommand.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.igb), Integer.valueOf(R.id.duo)}));
        C2230008hj c2230008hjLIZ = C2229908hi.LIZ(feedContext.getFragmentP());
        if (zIsCleanModeOn) {
            C2230108hk.LIZ(type, feedContext);
            C2230108hk.LIZIZ(feedContext);
            cleanModeService.toggleCleanMode(feedContext.getFragmentP(), feedContext.getFeedParamP().getEventType(), cleanModeCommand.LJ());
            return;
        }
        if (type == ExitPlayerCtrlModeType.FROM_USER) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", feedContext.getFeedParamP().getEventType());
            Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
            if (currentItem != null) {
                linkedHashMap.put("group_id", currentItem.getAid());
                linkedHashMap.put("author_id", currentItem.getAuthorUid());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_pause_mode", linkedHashMap, "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager", "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager", "mobEnter", "(Lcom/ss/android/ugc/aweme/feed/plato/business/mlvideo/playermode/FeedVideoPlayerCtrlModeManager$ExitPlayerCtrlModeType;Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;)V", "0");
        }
        c2230008hjLIZ.c = System.currentTimeMillis();
        if (feedContext.feedPlayerContext().LJIJJLI(feedContext.feedDataContext().getCurrentItem())) {
            c2230008hjLIZ.d = System.currentTimeMillis();
        }
        cleanModeService.toggleCleanMode(feedContext.getFragmentP(), feedContext.getFeedParamP().getEventType(), cleanModeCommand);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJ(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            X.0uAl r0 = X.C1697760uAl.LIZIZ
            boolean r0 = r0.LJIILIIL(r7)
            r2 = 1
            if (r0 != 0) goto L10
            boolean r0 = X.C1693090u3E.LJII(r7)
            if (r0 == 0) goto L10
            return r2
        L10:
            X.0u5X r1 = X.C1694520u5X.LIZIZ
            boolean r0 = r1.LJIIJJI(r7)
            r6 = 0
            if (r0 == 0) goto L2f
            boolean r0 = r1.LJI(r7)
            if (r0 != 0) goto L2f
            X.0u0f r1 = X.C1691500u0f.LIZIZ
            boolean r0 = r1.LJIILIIL(r7)
            if (r0 == 0) goto L2e
            boolean r0 = r1.LJIIIZ(r7)
            if (r0 == 0) goto L2e
            r2 = 0
        L2e:
            return r2
        L2f:
            X.0u0f r1 = X.C1691500u0f.LIZIZ
            boolean r0 = r1.LJIILIIL(r7)
            if (r0 == 0) goto L3e
            boolean r0 = r1.LJIIIZ(r7)
            if (r0 != 0) goto L3e
            return r2
        L3e:
            X.0u2G r1 = X.C1692490u2G.LIZIZ
            boolean r0 = r1.LJIIIZ(r7)
            if (r0 == 0) goto L4d
            boolean r0 = r1.LJIIIIZZ(r7)
            if (r0 != 0) goto L4d
            return r2
        L4d:
            if (r7 == 0) goto L5c
            boolean r0 = X.C1693080u3D.LJIIJ(r7)
            if (r0 != r2) goto L5c
            boolean r0 = X.C1693090u3E.LIZLLL(r7)
            if (r0 != 0) goto L5c
            return r2
        L5c:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L6b
            boolean r0 = X.C1693080u3D.LIZLLL(r7)
            if (r0 == 0) goto L6b
            return r2
        L6b:
            X.096e r5 = com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig.LIZ()
            if (r7 == 0) goto Lf9
            int r4 = r7.getAwemeType()
            r0 = 5
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
            r0 = 68
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3[r6] = r0
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3[r2] = r0
            r0 = 101(0x65, float:1.42E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 2
            r3[r0] = r1
            r0 = 12
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 3
            r3[r0] = r1
            r0 = 122(0x7a, float:1.71E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 4
            r3[r0] = r1
            java.util.Set r1 = kotlin.collections.SetsKt__SetsKt.setOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Ldf
            boolean r0 = r7.isLive()
            if (r0 != 0) goto Ldf
            boolean r0 = r7.isStory()
            if (r0 != 0) goto Ldf
            boolean r0 = r7.isFamiliarGroup()
            if (r0 != 0) goto Ldf
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            boolean r0 = r0.LJIIL(r7)
            if (r0 != 0) goto Ldf
            java.util.List r1 = r5.LJ()
            if (r1 != 0) goto Ld5
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        Ld5:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lf9
        Ldf:
            r1 = 1
        Le0:
            int r0 = r5.LIZ()
            if (r0 != r2) goto Lef
            if (r7 == 0) goto Lef
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt.LIZ(r7)
            if (r0 != r2) goto Lef
            r1 = 1
        Lef:
            boolean r0 = LJI(r8)
            if (r1 != 0) goto Lf8
            if (r0 != 0) goto Lf8
            r2 = 0
        Lf8:
            return r2
        Lf9:
            r1 = 0
            goto Le0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }
}
