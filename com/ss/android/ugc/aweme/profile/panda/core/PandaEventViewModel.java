package com.ss.android.ugc.aweme.profile.panda.core;

import X.C107A;
import X.C10VF;
import X.C19289910Ry;
import X.C348801Gx;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PandaEventViewModel extends ViewModel {
    public final MutableLiveData<PageVisibleChangedEvent> a = new MutableLiveData<>();
    public final MutableLiveData<C19289910Ry> b = new MutableLiveData<>();
    public final MutableLiveData<C10VF> c = new MutableLiveData<>();
    public final MutableLiveData<C107A> d = new MutableLiveData<>();
    public final MutableLiveData<C107A> e = new MutableLiveData<>();
    public final MutableLiveData<C348801Gx> f = new MutableLiveData<>();
    public final MutableLiveData<BreakPointUpdate> g = new MutableLiveData<>();
    public final MutableLiveData<ProfileLoadFailedType> h = new MutableLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PageVisibleChangedEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PageVisibleChangedEvent[] $VALUES;
        public static final PageVisibleChangedEvent hide_by_page;
        public static final PageVisibleChangedEvent hide_by_swip;
        public static final PageVisibleChangedEvent show_by_page;
        public static final PageVisibleChangedEvent show_by_swip;
        public final boolean isVisible;
        public final int pageChangeBySwipOrPage;

        public static EnumEntries<PageVisibleChangedEvent> getEntries() {
            return $ENTRIES;
        }

        public final boolean isVisible() {
            return this.isVisible;
        }

        public static PageVisibleChangedEvent[] values() {
            return (PageVisibleChangedEvent[]) $VALUES.clone();
        }

        static {
            PageVisibleChangedEvent pageVisibleChangedEvent = new PageVisibleChangedEvent("show_by_swip", 0, true, 0);
            show_by_swip = pageVisibleChangedEvent;
            PageVisibleChangedEvent pageVisibleChangedEvent2 = new PageVisibleChangedEvent("hide_by_swip", 1, false, 0);
            hide_by_swip = pageVisibleChangedEvent2;
            PageVisibleChangedEvent pageVisibleChangedEvent3 = new PageVisibleChangedEvent("show_by_page", 2, true, 1);
            show_by_page = pageVisibleChangedEvent3;
            PageVisibleChangedEvent pageVisibleChangedEvent4 = new PageVisibleChangedEvent("hide_by_page", 3, false, 1);
            hide_by_page = pageVisibleChangedEvent4;
            PageVisibleChangedEvent[] pageVisibleChangedEventArr = {pageVisibleChangedEvent, pageVisibleChangedEvent2, pageVisibleChangedEvent3, pageVisibleChangedEvent4};
            $VALUES = pageVisibleChangedEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageVisibleChangedEventArr);
        }

        public static PageVisibleChangedEvent valueOf(String str) {
            return (PageVisibleChangedEvent) Enum.valueOf(PageVisibleChangedEvent.class, str);
        }

        public PageVisibleChangedEvent(String str, int i, boolean z, int i2) {
            this.isVisible = z;
            this.pageChangeBySwipOrPage = i2;
        }
    }

    public final void Yk1(C10VF landingEvent) {
        Intrinsics.checkNotNullParameter(landingEvent, "landingEvent");
        this.c.setValue(landingEvent);
    }
}
