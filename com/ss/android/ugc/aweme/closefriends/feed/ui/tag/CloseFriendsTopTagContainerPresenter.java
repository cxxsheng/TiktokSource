package com.ss.android.ugc.aweme.closefriends.feed.ui.tag;

import X.C0ULF;
import X.C1FAW;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentTopAdaptionStyle;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class CloseFriendsTopTagContainerPresenter<T> {
    public final View LIZ;
    public final Map<Companion.MomentTagType, C1FAW<T>> LIZIZ;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class MomentTagType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ MomentTagType[] $VALUES;
            public static final MomentTagType MOMENT_PUBLISH_TIME_TAG;
            public static final MomentTagType MOMENT_SCOPE_TAG;
            public static final MomentTagType MOMENT_SOURCE_TAG;
            public static final MomentTagType MOMENT_TYPE_TAG;
            public final int priority;

            public static EnumEntries<MomentTagType> getEntries() {
                return $ENTRIES;
            }

            public final int getPriority() {
                return this.priority;
            }

            public static MomentTagType[] values() {
                return (MomentTagType[]) $VALUES.clone();
            }

            static {
                MomentTagType momentTagType = new MomentTagType("MOMENT_TYPE_TAG", 0, 10000);
                MOMENT_TYPE_TAG = momentTagType;
                MomentTagType momentTagType2 = new MomentTagType("MOMENT_SCOPE_TAG", 1, 20000);
                MOMENT_SCOPE_TAG = momentTagType2;
                MomentTagType momentTagType3 = new MomentTagType("MOMENT_SOURCE_TAG", 2, 40000);
                MOMENT_SOURCE_TAG = momentTagType3;
                MomentTagType momentTagType4 = new MomentTagType("MOMENT_PUBLISH_TIME_TAG", 3, 10000);
                MOMENT_PUBLISH_TIME_TAG = momentTagType4;
                MomentTagType[] momentTagTypeArr = {momentTagType, momentTagType2, momentTagType3, momentTagType4};
                $VALUES = momentTagTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(momentTagTypeArr);
            }

            public static MomentTagType valueOf(String str) {
                return (MomentTagType) Enum.valueOf(MomentTagType.class, str);
            }

            public MomentTagType(String str, int i, int i2) {
                this.priority = i2;
            }
        }
    }

    public abstract C1FAW<T> LIZJ(Companion.MomentTagType momentTagType, View view);

    public CloseFriendsTopTagContainerPresenter(View tagContainer) {
        C1FAW<T> c1fawLIZJ;
        C1FAW<T> c1fawLIZJ2;
        C1FAW<T> c1fawLIZJ3;
        Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
        this.LIZ = tagContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagContainer, R.id.rix);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            c1fawLIZJ = LIZJ(Companion.MomentTagType.MOMENT_TYPE_TAG, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else {
            c1fawLIZJ = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagContainer, R.id.ril);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            c1fawLIZJ2 = LIZJ(Companion.MomentTagType.MOMENT_SCOPE_TAG, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        } else {
            c1fawLIZJ2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagContainer, R.id.rip);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            c1fawLIZJ3 = LIZJ(Companion.MomentTagType.MOMENT_SOURCE_TAG, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        } else {
            c1fawLIZJ3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagContainer, R.id.rik);
        this.LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(Companion.MomentTagType.MOMENT_TYPE_TAG, c1fawLIZJ), TuplesKt.to(Companion.MomentTagType.MOMENT_SCOPE_TAG, c1fawLIZJ2), TuplesKt.to(Companion.MomentTagType.MOMENT_SOURCE_TAG, c1fawLIZJ3), TuplesKt.to(Companion.MomentTagType.MOMENT_PUBLISH_TIME_TAG, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null ? LIZJ(Companion.MomentTagType.MOMENT_PUBLISH_TIME_TAG, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) : null));
    }

    public final void LIZ(T t2) {
        Object objPrevious;
        DuxTextView duxTextView;
        Iterator<T> it = CollectionsKt___CollectionsKt.filterNotNull(this.LIZIZ.values()).iterator();
        while (it.hasNext()) {
            ((C1FAW) it.next()).LIZ(t2);
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(this.LIZIZ.values());
        ListIterator listIterator = listFilterNotNull.listIterator(listFilterNotNull.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((C1FAW) objPrevious).LJ == 0) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        C1FAW c1faw = (C1FAW) objPrevious;
        if (c1faw != null && (duxTextView = c1faw.LIZLLL) != null) {
            duxTextView.setVisibility(8);
        }
    }

    public final void LIZIZ(MomentTopAdaptionStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        for (C1FAW c1faw : CollectionsKt___CollectionsKt.filterNotNull(this.LIZIZ.values())) {
            c1faw.getClass();
            int i = C0ULF.LIZ[style.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1FAW.LIZIZ(c1faw.LIZJ, false);
                    C1FAW.LIZIZ(c1faw.LIZLLL, false);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1faw.LIZ.getContext(), R.color.__res_0x7f060097);
                    DuxTextView duxTextView = c1faw.LIZJ;
                    if (duxTextView != null) {
                        duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    DuxTextView duxTextView2 = c1faw.LIZLLL;
                    if (duxTextView2 != null) {
                        duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C1FAW.LIZIZ(c1faw.LIZJ, true);
                C1FAW.LIZIZ(c1faw.LIZLLL, true);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1faw.LIZ.getContext(), R.color.__res_0x7f060096);
                DuxTextView duxTextView3 = c1faw.LIZJ;
                if (duxTextView3 != null) {
                    duxTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                DuxTextView duxTextView4 = c1faw.LIZLLL;
                if (duxTextView4 != null) {
                    duxTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
            }
        }
    }
}
