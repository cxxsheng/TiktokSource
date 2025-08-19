package com.ss.android.ugc.aweme.discover.presenter;

import X.C1163620gHF;
import X.C1167080gMp;
import X.C1167340gNF;
import X.C1167380gNJ;
import X.C1167880gO7;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1168440gP1;
import X.C1168460gP3;
import X.C1170830gSs;
import X.C1170960gT5;
import X.C1260110ims;
import X.C1894850zIe;
import Y.AContinuationS0S6120000_12;
import bolts.Task;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.api.absettings.SuggestWordsCountSettings;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.life.api.GuessSearchConfig;
import com.ss.android.ugc.aweme.search.life.api.LifeMallConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchAdvanceNetRequestPresenter {
    public static boolean LJIIIIZZ;
    public static C1894850zIe LJIIJ;
    public static final NextLiveData<C1167880gO7> LIZ = new NextLiveData<>();
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static long LIZLLL = -1;
    public static long LJ = -1;
    public static long LJFF = -1;
    public static long LJI = -1;
    public static boolean LJII = true;
    public static long LJIIIZ = -1;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType GUESS_WORDS;
        public static final ResultType HISTORY_WORD_WITH_LIVE;

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType resultType = new ResultType("GUESS_WORDS", 0);
            GUESS_WORDS = resultType;
            ResultType resultType2 = new ResultType("HISTORY_WORD_WITH_LIVE", 1);
            HISTORY_WORD_WITH_LIVE = resultType2;
            ResultType[] resultTypeArr = {resultType, resultType2};
            $VALUES = resultTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public ResultType(String str, int i) {
        }
    }

    public static Integer LIZIZ(SearchEnterParam searchEnterParam) {
        int iLIZ;
        GuessSearchConfig guessSearchConfig;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if (C1168140gOX.LJII(searchEnterParam)) {
            return null;
        }
        if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
            LifeMallConfig lifeMallConfigLIZ = SearchLifeService.LJIIJ().LIZ().LIZ(searchEnterParam);
            if (lifeMallConfigLIZ != null && (guessSearchConfig = lifeMallConfigLIZ.getGuessSearchConfig()) != null) {
                iLIZ = guessSearchConfig.getCount();
            } else {
                iLIZ = SuggestWordsCountSettings.LIZ();
            }
            return Integer.valueOf(iLIZ);
        }
        return Integer.valueOf(SuggestWordsCountSettings.LIZ());
    }

    public static String LIZ(SearchEnterParam searchEnterParam, String str) {
        GuessSearchConfig guessSearchConfig;
        String businessTd;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1903788584) {
                if (iHashCode != -269212176) {
                    if (iHashCode == 1653205778 && str.equals("homepage_hangout_feed")) {
                        return "90390";
                    }
                } else if (str.equals("homepage_life_feed")) {
                    return "90391";
                }
            } else if (str.equals("homepage_mall_feed")) {
                return "90392";
            }
        }
        if (C1168140gOX.LJIIIIZZ(searchEnterParam.getSearchStyle())) {
            return "30122";
        }
        if (Intrinsics.areEqual(str, "homepage_hangout")) {
            return "30075";
        }
        if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
            LifeMallConfig lifeMallConfigLIZ = SearchLifeService.LJIIJ().LIZ().LIZ(searchEnterParam);
            if (lifeMallConfigLIZ != null && (guessSearchConfig = lifeMallConfigLIZ.getGuessSearchConfig()) != null && (businessTd = guessSearchConfig.getBusinessTd()) != null) {
                return businessTd;
            }
            return "";
        }
        if (Intrinsics.areEqual(str, "homepage_fresh_video_detail")) {
            return "90147";
        }
        return C1163620gHF.LIZ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r2.equals("homepage_mall_feed") == false) goto L8;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LIZJ(com.ss.android.ugc.aweme.search.model.SearchEnterParam r13, boolean r14) {
        /*
            java.lang.String r0 = "enterParam"
            r12 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory r5 = com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsHistory.LIZJ
            if (r5 == 0) goto L6a
            r3 = -1
            r4 = 1
            java.lang.String r0 = r12.getEnterSearchFrom()
            if (r0 == 0) goto L25
            java.lang.String r2 = r12.getEnterSearchFrom()
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case -1903788584: goto L81;
                case -269212176: goto L8a;
                case 1653205778: goto L95;
                default: goto L25;
            }
        L25:
            com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager r6 = com.ss.android.ugc.aweme.discover.model.SearchHistoryManager.LJ(r12)
        L29:
            if (r6 == 0) goto L6a
            java.util.List r11 = r5.LIZ()
            if (r11 != 0) goto L36
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        L36:
            java.lang.String r7 = ""
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r13 = r14
            if (r13 == 0) goto L6b
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.search.settings.SearchMiddleDualLinesSettings.LIZ
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            r0 = 3
            if (r2 == r0) goto L6b
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L58:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r10 = 0
            r14 = 0
            org.json.JSONArray r2 = X.C1167210gN2.LIZJ(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter$getHistorySearchQuery$1$1$1 r0 = new com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter$getHistorySearchQuery$1$1$1
            r0.<init>()
            X.C0Z1B.LIZ(r2, r0)
        L6a:
            return r1
        L6b:
            X.0Yy2 r2 = X.C895580Yy1.LIZ
            int r0 = r2.LIZ()
            if (r0 == r3) goto L7e
            boolean r0 = X.C1168140gOX.LJIIJJI(r12)
            if (r0 == 0) goto L7e
            int r0 = r2.LIZ()
            goto L58
        L7e:
            r0 = 10
            goto L58
        L81:
            java.lang.String r0 = "homepage_mall_feed"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6a
            goto L25
        L8a:
            java.lang.String r0 = "homepage_life_feed"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager r6 = com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager.INSTANCE
            goto L29
        L95:
            java.lang.String r0 = "homepage_hangout_feed"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.discover.model.ExperienceSearchHistoryManager r6 = com.ss.android.ugc.aweme.discover.model.ExperienceSearchHistoryManager.INSTANCE
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZJ(com.ss.android.ugc.aweme.search.model.SearchEnterParam, boolean):org.json.JSONArray");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(com.ss.android.ugc.aweme.search.model.SearchEnterParam r12, com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZLLL(com.ss.android.ugc.aweme.search.model.SearchEnterParam, com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel):java.lang.String");
    }

    public static boolean LJ(final SearchEnterParam searchEnterParam, final SearchIntermediateViewModel searchIntermediateViewModel, final boolean z, final String scene) throws JSONException, IllegalArgumentException {
        final boolean zLJIIJJI;
        GuessSearchConfig guessSearchConfig;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String str = "";
        final String pd = null;
        if (!C1168060gOP.LIZIZ(searchEnterParam).LJIJJLI(searchEnterParam)) {
            if (z) {
                String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                C1168440gP1.LIZLLL = null;
                ISearchGuessTouchPrefetchHelper.Companion companion = ISearchGuessTouchPrefetchHelper.Companion;
                if (enterSearchFrom != null) {
                    str = enterSearchFrom;
                }
                companion.sendGsTouchPrefetchMob("fail", str, null, scene);
            }
            return false;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        LIZIZ = System.currentTimeMillis();
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1167380gNJ c1167380gNJ = C1168440gP1.LIZJ;
        if (c1167380gNJ != null) {
            c1167380gNJ.LIZJ = System.currentTimeMillis();
        } else {
            C1167340gNF c1167340gNF = C1168440gP1.LIZLLL;
            if (c1167340gNF != null) {
                c1167340gNF.LIZ = System.currentTimeMillis();
            }
        }
        LJ = -1L;
        LJIIIZ = -1L;
        if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
            LJIIIIZZ = true;
        }
        LIZJ = System.currentTimeMillis();
        final String enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
        final String strLIZ = LIZ(searchEnterParam, enterSearchFrom2);
        final String groupId = searchEnterParam.getGroupId();
        if (Intrinsics.areEqual(enterSearchFrom2, "poi_page")) {
            groupId = searchEnterParam.getPoiId();
        }
        final String videoPhWord = searchEnterParam.getVideoPhWord();
        if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
            LifeMallConfig lifeMallConfigLIZ = SearchLifeService.LJIIJ().LIZ().LIZ(searchEnterParam);
            if (lifeMallConfigLIZ != null && (guessSearchConfig = lifeMallConfigLIZ.getGuessSearchConfig()) != null) {
                pd = guessSearchConfig.getPd();
            }
        } else {
            pd = Intrinsics.areEqual(enterSearchFrom2, "homepage_fresh_video_detail") ? "aweme_general" : "";
        }
        final Integer numLIZIZ = LIZIZ(searchEnterParam);
        final String enterFromSecond = searchEnterParam.getEnterFromSecond();
        if (!C1167080gMp.LIZLLL) {
            zLJIIJJI = false;
        } else {
            if (Intrinsics.areEqual(C1167080gMp.LIZ.LIZLLL(), "all")) {
                zLJIIJJI = true;
            } else {
                zLJIIJJI = C1168140gOX.LJIIJJI(searchEnterParam);
                if (zLJIIJJI) {
                }
            }
            String str2 = C1170830gSs.LIZ;
            C1170830gSs.LIZ(C1167080gMp.LIZ.LIZIZ(), "gs");
        }
        final C1894850zIe c1894850zIe = new C1894850zIe();
        LJIIJ = c1894850zIe;
        if (z && C1167080gMp.LIZ.LIZ() == 1) {
            String strLIZLLL = LIZLLL(searchEnterParam, searchIntermediateViewModel);
            LIZLLL = System.currentTimeMillis();
            LJFF(z, strLIZ, groupId, videoPhWord, numLIZIZ, pd, enterSearchFrom2, enterFromSecond, strLIZLLL).continueWith(new AContinuationS0S6120000_12(numLIZIZ, scene, enterSearchFrom2, strLIZ, groupId, videoPhWord, enterFromSecond, z, zLJIIJJI, 0), Task.UI_THREAD_EXECUTOR, c1894850zIe.LIZ());
            return true;
        }
        Task.callInBackground(new Callable() { // from class: X.0gNI
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
                String strLIZLLL2 = SearchAdvanceNetRequestPresenter.LIZLLL(searchEnterParam, searchIntermediateViewModel);
                SearchAdvanceNetRequestPresenter.LIZLLL = System.currentTimeMillis();
                Task taskLJFF = SearchAdvanceNetRequestPresenter.LJFF(z, strLIZ, groupId, videoPhWord, numLIZIZ, pd, enterSearchFrom2, enterFromSecond, strLIZLLL2);
                boolean z2 = z;
                String str3 = scene;
                boolean z3 = zLJIIJJI;
                return taskLJFF.continueWith(new AContinuationS0S6120000_12(numLIZIZ, str3, enterSearchFrom2, strLIZ, groupId, videoPhWord, enterFromSecond, z2, z3, 1), Task.UI_THREAD_EXECUTOR, c1894850zIe.LIZ());
            }
        }, c1894850zIe.LIZ());
        return true;
    }

    public static final Task LJFF(boolean z, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7) {
        return ((SuggestWordsApi) C1260110ims.LIZIZ.create(SuggestWordsApi.class)).getSuggestWordsWithRawString(str, str2, str3, num, str7, "", str4, z ? 1 : 0, str5, str6);
    }

    public static final void LJI(boolean z, String str, boolean z2, String str2, String str3, String str4, String str5, Integer num, String str6, Task<String> task) {
        int i;
        LJ = System.currentTimeMillis();
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1167380gNJ c1167380gNJ = C1168440gP1.LIZJ;
        if (c1167380gNJ != null) {
            c1167380gNJ.LIZLLL = System.currentTimeMillis();
        } else {
            C1167340gNF c1167340gNF = C1168440gP1.LIZLLL;
            if (c1167340gNF != null) {
                c1167340gNF.LIZIZ = System.currentTimeMillis();
            }
        }
        if (task.isFaulted()) {
            LIZ.setValue(new C1167880gO7(0, null, null, null, false, null, 62));
            C1170960gT5.LIZIZ("intermediate", null, task.getError());
        } else {
            String result = task.getResult();
            NextLiveData<C1167880gO7> nextLiveData = LIZ;
            if (result != null) {
                i = 1;
            } else {
                i = 0;
            }
            C1167880gO7 c1167880gO7 = new C1167880gO7(i, result, null, null, z, str, 12);
            if (z) {
                HashMap map = new HashMap();
                map.put("enter_from", str2);
                map.put("business_id", str3);
                map.put("from_group_id", str4);
                map.put("query", str5);
                map.put("count", String.valueOf(num));
                map.put("enter_from_second", str6);
                c1167880gO7.LJII = map;
            }
            nextLiveData.setValue(c1167880gO7);
        }
        if (z2) {
            C1170830gSs.LJ("gs");
        }
    }
}
