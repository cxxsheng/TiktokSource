package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0SN4;
import X.C0SNI;
import X.C692300Qyv;
import X.C730180Sdp;
import X.InterfaceC383470Ety;
import X.InterfaceC744940T3x;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedMobEventService;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponentV2;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.track.TrackPanel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface ADVEditorLegacyApi extends InterfaceC383470Ety, ViewModelStoreOwner {
    String Be1();

    AdvancedMobEventService Fy();

    C692300Qyv NY0();

    C692300Qyv Sf1();

    void TB0(TrackPanel trackPanel);

    void dF0(QuitFrom quitFrom);

    NLEEditorContext f40();

    InterfaceC744940T3x getEditModel();

    void ja1();

    boolean kk0();

    C692300Qyv mC();

    void nu(FrameLayout frameLayout, C730180Sdp c730180Sdp);

    int o81();

    void pC0(C0SNI c0sni);

    void pX();

    void qP0(C0SN4 c0sn4);

    String to();

    void wA(ADVEditorBottomBarComponentV2 aDVEditorBottomBarComponentV2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class QuitFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ QuitFrom[] $VALUES;
        public static final QuitFrom CANCEL;
        public static final QuitFrom RESHOOT;
        public static final QuitFrom SAVE;

        public static EnumEntries<QuitFrom> getEntries() {
            return $ENTRIES;
        }

        public static QuitFrom[] values() {
            return (QuitFrom[]) $VALUES.clone();
        }

        static {
            QuitFrom quitFrom = new QuitFrom("SAVE", 0);
            SAVE = quitFrom;
            QuitFrom quitFrom2 = new QuitFrom("CANCEL", 1);
            CANCEL = quitFrom2;
            QuitFrom quitFrom3 = new QuitFrom("RESHOOT", 2);
            RESHOOT = quitFrom3;
            QuitFrom[] quitFromArr = {quitFrom, quitFrom2, quitFrom3};
            $VALUES = quitFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(quitFromArr);
        }

        public static QuitFrom valueOf(String str) {
            return (QuitFrom) Enum.valueOf(QuitFrom.class, str);
        }

        public QuitFrom(String str, int i) {
        }
    }
}
