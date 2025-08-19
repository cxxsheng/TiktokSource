package com.ss.android.ugc.aweme.poi.dcard;

import X.C1010540cIL;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011200cJP;
import X.C1011420cJl;
import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DCard {
    public final Activity LIZ;
    public final C1011150cJK LIZIZ;
    public final List<C1011420cJl> LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HideReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HideReason[] $VALUES;
        public static final HideReason PAGE_PAUSE;
        public static final HideReason PAGE_UNSELECT;
        public final String tag;

        public static EnumEntries<HideReason> getEntries() {
            return $ENTRIES;
        }

        public final String getTag() {
            return this.tag;
        }

        public static HideReason[] values() {
            return (HideReason[]) $VALUES.clone();
        }

        static {
            HideReason hideReason = new HideReason("PAGE_UNSELECT", 0, "page_unselect");
            PAGE_UNSELECT = hideReason;
            HideReason hideReason2 = new HideReason("PAGE_PAUSE", 1, "page_pause");
            PAGE_PAUSE = hideReason2;
            HideReason[] hideReasonArr = {hideReason, hideReason2};
            $VALUES = hideReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hideReasonArr);
        }

        public static HideReason valueOf(String str) {
            return (HideReason) Enum.valueOf(HideReason.class, str);
        }

        public HideReason(String str, int i, String str2) {
            this.tag = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShowReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShowReason[] $VALUES;
        public static final ShowReason PAGE_RESUME;
        public static final ShowReason PAGE_SELECT;
        public final String tag;

        public static EnumEntries<ShowReason> getEntries() {
            return $ENTRIES;
        }

        public final String getTag() {
            return this.tag;
        }

        public static ShowReason[] values() {
            return (ShowReason[]) $VALUES.clone();
        }

        static {
            ShowReason showReason = new ShowReason("PAGE_SELECT", 0, "page_select");
            PAGE_SELECT = showReason;
            ShowReason showReason2 = new ShowReason("PAGE_RESUME", 1, "page_resume");
            PAGE_RESUME = showReason2;
            ShowReason[] showReasonArr = {showReason, showReason2};
            $VALUES = showReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(showReasonArr);
        }

        public static ShowReason valueOf(String str) {
            return (ShowReason) Enum.valueOf(ShowReason.class, str);
        }

        public ShowReason(String str, int i, String str2) {
            this.tag = str2;
        }
    }

    public final void LIZ() {
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((C1011420cJl) it.next()).LIZ();
        }
        this.LIZJ.clear();
    }

    public final void LIZLLL(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((C1011420cJl) it.next()).LJ(params);
        }
    }

    public final void LIZIZ(HideReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL) {
            this.LIZLLL = false;
            Iterator<C1011420cJl> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(reason);
            }
        }
    }

    public final void LIZJ(ShowReason reason, Integer num) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            Iterator<C1011420cJl> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZLLL(reason, num);
            }
        }
    }

    public DCard(Activity context, C1011150cJK config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = config;
        this.LIZJ = new CopyOnWriteArrayList();
        LIZ();
        ArrayList arrayList = new ArrayList();
        for (C1011200cJP layerConfig : config.LIZIZ) {
            Activity context2 = this.LIZ;
            C1011150cJK cardConfig = this.LIZIZ;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
            Intrinsics.checkNotNullParameter(layerConfig, "layerConfig");
            int i = C1010540cIL.LIZ[layerConfig.LIZ().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (layerConfig instanceof C1011190cJO) {
                        arrayList.add(new DCardLynxLayer(context2, cardConfig, (C1011190cJO) layerConfig));
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        ((CopyOnWriteArrayList) this.LIZJ).addAll(arrayList);
    }
}
