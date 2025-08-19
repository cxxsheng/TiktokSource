package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import X.C0T2H;
import X.C0T2M;
import X.C0T2O;
import Y.ACListenerS30S0200000_17;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SimplePager {
    public final List<C0T2M> LIZ;
    public final C0T2O LIZIZ;
    public C0T2M LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SelectPageFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelectPageFrom[] $VALUES;
        public static final SelectPageFrom INIT;
        public static final SelectPageFrom KEYBOARD_SHOW;
        public static final SelectPageFrom OTHERS;
        public static final SelectPageFrom TAB_CLICK;

        public static EnumEntries<SelectPageFrom> getEntries() {
            return $ENTRIES;
        }

        public static SelectPageFrom[] values() {
            return (SelectPageFrom[]) $VALUES.clone();
        }

        static {
            SelectPageFrom selectPageFrom = new SelectPageFrom("INIT", 0);
            INIT = selectPageFrom;
            SelectPageFrom selectPageFrom2 = new SelectPageFrom("TAB_CLICK", 1);
            TAB_CLICK = selectPageFrom2;
            SelectPageFrom selectPageFrom3 = new SelectPageFrom("KEYBOARD_SHOW", 2);
            KEYBOARD_SHOW = selectPageFrom3;
            SelectPageFrom selectPageFrom4 = new SelectPageFrom("OTHERS", 3);
            OTHERS = selectPageFrom4;
            SelectPageFrom[] selectPageFromArr = {selectPageFrom, selectPageFrom2, selectPageFrom3, selectPageFrom4};
            $VALUES = selectPageFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selectPageFromArr);
        }

        public static SelectPageFrom valueOf(String str) {
            return (SelectPageFrom) Enum.valueOf(SelectPageFrom.class, str);
        }

        public SelectPageFrom(String str, int i) {
        }
    }

    public SimplePager(List pages, C0T2H pageModifier) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(pageModifier, "pageModifier");
        this.LIZ = pages;
        this.LIZIZ = pageModifier;
        this.LIZJ = (C0T2M) pages.get(0);
        Iterator it = pages.iterator();
        while (it.hasNext()) {
            C0T2M c0t2m = (C0T2M) it.next();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0t2m.LIZIZ, new ACListenerS30S0200000_17(this, c0t2m, 14));
            if (Intrinsics.areEqual(c0t2m, this.LIZJ)) {
                SelectPageFrom selectPageFrom = SelectPageFrom.INIT;
                this.LIZJ = c0t2m;
                this.LIZIZ.LIZIZ(selectPageFrom, c0t2m);
            } else {
                this.LIZIZ.LIZ(c0t2m);
            }
        }
    }

    public final void LIZ(SelectPageFrom from, String tag) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (from == SelectPageFrom.TAB_CLICK && Intrinsics.areEqual(this.LIZJ.LIZ, tag)) {
            return;
        }
        for (C0T2M c0t2m : this.LIZ) {
            if (Intrinsics.areEqual(c0t2m.LIZ, tag)) {
                this.LIZJ = c0t2m;
                this.LIZIZ.LIZIZ(from, c0t2m);
            } else {
                this.LIZIZ.LIZ(c0t2m);
            }
        }
    }
}
