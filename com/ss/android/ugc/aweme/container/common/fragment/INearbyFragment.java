package com.ss.android.ugc.aweme.container.common.fragment;

import X.C994460bsP;
import X.C995390btu;
import X.InterfaceC202384140t;
import X.InterfaceC989490bkO;
import X.InterfaceC994470bsQ;
import X.InterfaceC994480bsR;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public interface INearbyFragment extends InterfaceC994470bsQ, InterfaceC202384140t, LazyFragmentPagerAdapter.Laziable, InterfaceC989490bkO, InterfaceC994480bsR {
    void onChangeCityEvent(C995390btu c995390btu);

    void onNearbyTabRefreshEvent(C994460bsP c994460bsP);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Origin {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Origin[] $VALUES;
        public static final Origin ON_NEARBY_PAUSE;
        public static final Origin ON_RESUME_STOP;
        public static final Origin ON_SHOW_HIDE;

        public static EnumEntries<Origin> getEntries() {
            return $ENTRIES;
        }

        public static Origin[] values() {
            return (Origin[]) $VALUES.clone();
        }

        static {
            Origin origin = new Origin("ON_NEARBY_PAUSE", 0);
            ON_NEARBY_PAUSE = origin;
            Origin origin2 = new Origin("ON_RESUME_STOP", 1);
            ON_RESUME_STOP = origin2;
            Origin origin3 = new Origin("ON_SHOW_HIDE", 2);
            ON_SHOW_HIDE = origin3;
            Origin[] originArr = {origin, origin2, origin3};
            $VALUES = originArr;
            $ENTRIES = EnumEntriesKt.enumEntries(originArr);
        }

        public static Origin valueOf(String str) {
            return (Origin) Enum.valueOf(Origin.class, str);
        }

        public Origin(String str, int i) {
        }
    }
}
