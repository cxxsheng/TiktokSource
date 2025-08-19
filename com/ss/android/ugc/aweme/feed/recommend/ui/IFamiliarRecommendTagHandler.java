package com.ss.android.ugc.aweme.feed.recommend.ui;

import X.C1D39;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes44.dex */
public interface IFamiliarRecommendTagHandler {
    void LIZ();

    void LIZIZ(Object obj);

    void LIZJ(C1D39 c1d39);

    boolean LIZLLL(Aweme aweme, String str, String str2, String str3, String str4);

    BindResult LJ(Aweme aweme, String str, String str2);

    void LJFF(Aweme aweme, String str, String str2);

    void LJI(Aweme aweme, String str, String str2, String str3);

    void LJII();

    void LJIIIIZZ(Aweme aweme, Boolean bool, String str, boolean z);

    void LJIIIZ();

    void onPageSelected();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class BindResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BindResult[] $VALUES;
        public static final BindResult NONE;
        public static final BindResult RECOMMEND_GUIDE_TAG;
        public static final BindResult RECOMMEND_TAG;

        public static EnumEntries<BindResult> getEntries() {
            return $ENTRIES;
        }

        public static BindResult[] values() {
            return (BindResult[]) $VALUES.clone();
        }

        static {
            BindResult bindResult = new BindResult("NONE", 0);
            NONE = bindResult;
            BindResult bindResult2 = new BindResult("RECOMMEND_TAG", 1);
            RECOMMEND_TAG = bindResult2;
            BindResult bindResult3 = new BindResult("RECOMMEND_GUIDE_TAG", 2);
            RECOMMEND_GUIDE_TAG = bindResult3;
            BindResult[] bindResultArr = {bindResult, bindResult2, bindResult3};
            $VALUES = bindResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bindResultArr);
        }

        public static BindResult valueOf(String str) {
            return (BindResult) Enum.valueOf(BindResult.class, str);
        }

        public BindResult(String str, int i) {
        }
    }
}
