package com.ss.android.ugc.aweme.exp;

import X.C1691750u14;
import X.C1693010u36;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AdEpisodeShowStyleDetail;
import com.ss.ugc.aweme.AdShowStrategy;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("iaa_slide_mode")
/* loaded from: classes28.dex */
public final class FeedPaymentIAASlideModeExp {

    @Group(isDefault = true, value = "默认值")
    public static final C1693010u36 LIZ = new C1693010u36();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(150));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(149));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AdShowStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdShowStyle[] $VALUES;
        public static final AdShowStyle Overlay;
        public static final AdShowStyle Slide;
        public final int value;

        public static EnumEntries<AdShowStyle> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static AdShowStyle[] values() {
            return (AdShowStyle[]) $VALUES.clone();
        }

        static {
            AdShowStyle adShowStyle = new AdShowStyle("Overlay", 0, 1);
            Overlay = adShowStyle;
            AdShowStyle adShowStyle2 = new AdShowStyle("Slide", 1, 2);
            Slide = adShowStyle2;
            AdShowStyle[] adShowStyleArr = {adShowStyle, adShowStyle2};
            $VALUES = adShowStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adShowStyleArr);
        }

        public static AdShowStyle valueOf(String str) {
            return (AdShowStyle) Enum.valueOf(AdShowStyle.class, str);
        }

        public AdShowStyle(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C1693010u36 LIZIZ() {
        return (C1693010u36) LIZIZ.getValue();
    }

    public static boolean LIZLLL(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        AdShowStrategy adShowStrategy;
        List<AdEpisodeShowStyleDetail> list;
        Object next;
        if (!LIZIZ().LIZLLL() || aweme == null || (seriesStructV2 = aweme.seriesInfo) == null || (adShowStrategy = seriesStructV2.adShowStrategy) == null || (list = adShowStrategy.adEpisodeShowStyleDetails) == null) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AdEpisodeShowStyleDetail) next).episode == aweme.getSeriesCurrentEpisode()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AdEpisodeShowStyleDetail adEpisodeShowStyleDetail = (AdEpisodeShowStyleDetail) next;
        if (adEpisodeShowStyleDetail == null || adEpisodeShowStyleDetail.adShowStyle != AdShowStyle.Slide.getValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(FragmentActivity fragmentActivity, Aweme aweme) {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        if (fragmentActivity == null || fragmentActivity.isDestroyed()) {
            return false;
        }
        C1691750u14 c1691750u14 = (C1691750u14) ViewModelProviders.of(fragmentActivity).get(C1691750u14.class);
        if (c1691750u14 != null && (mutableLiveData = c1691750u14.h) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if ((!LIZIZ().LIZJ() || LIZIZ().LIZIZ() > iIntValue) && !LIZLLL(aweme)) {
            return false;
        }
        return true;
    }
}
