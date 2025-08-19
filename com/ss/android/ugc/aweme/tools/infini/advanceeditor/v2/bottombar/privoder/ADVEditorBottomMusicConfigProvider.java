package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder;

import X.C502440JgN;
import X.C725000SPf;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ADVEditorBottomMusicConfigProvider implements IADVEditorBottomBarConfigProvider {
    public static final C725000SPf LIZ;
    public static final C725000SPf LIZIZ;
    public static final C725000SPf LIZJ;
    public static volatile ADVEditorBottomMusicConfigProvider LIZLLL;

    public static ADVEditorBottomMusicConfigProvider LJ() {
        if (LIZLLL == null) {
            synchronized (ADVEditorBottomMusicConfigProvider.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ADVEditorBottomMusicConfigProvider();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final boolean LIZJ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public static C725000SPf[] LIZLLL() {
        if (ADVEditorSupportSoundEffect.LIZ()) {
            return (C725000SPf[]) AdvanceEditorBottomBarSoundEffectConfig.LIZIZ.getValue();
        }
        return (C725000SPf[]) AdvanceEditorBottomBarMusicConfig.LIZIZ.getValue();
    }

    static {
        BottomBarLocalPosition bottomBarLocalPosition = BottomBarLocalPosition.BACK;
        BottomBarLocalPosition bottomBarLocalPosition2 = BottomBarLocalPosition.ADD_MUSIC;
        BottomBarLocalPosition bottomBarLocalPosition3 = BottomBarLocalPosition.ADD_SOUND_EFFECT;
        LIZ = new C725000SPf("music", 1, CollectionsKt__CollectionsKt.arrayListOf(bottomBarLocalPosition.getConfigName(), bottomBarLocalPosition2.getConfigName(), bottomBarLocalPosition3.getConfigName()));
        String configName = bottomBarLocalPosition2.getConfigName();
        BottomBarLocalPosition bottomBarLocalPosition4 = BottomBarLocalPosition.VOLUME;
        BottomBarLocalPosition bottomBarLocalPosition5 = BottomBarLocalPosition.SPLIT;
        BottomBarLocalPosition bottomBarLocalPosition6 = BottomBarLocalPosition.DELETE;
        BottomBarLocalPosition bottomBarLocalPosition7 = BottomBarLocalPosition.REPLACE;
        LIZIZ = new C725000SPf(configName, 0, CollectionsKt__CollectionsKt.arrayListOf(bottomBarLocalPosition.getConfigName(), bottomBarLocalPosition4.getConfigName(), bottomBarLocalPosition5.getConfigName(), bottomBarLocalPosition6.getConfigName(), bottomBarLocalPosition7.getConfigName(), BottomBarLocalPosition.FADE.getConfigName()));
        LIZJ = new C725000SPf(bottomBarLocalPosition3.getConfigName(), 0, CollectionsKt__CollectionsKt.arrayListOf(bottomBarLocalPosition.getConfigName(), bottomBarLocalPosition4.getConfigName(), bottomBarLocalPosition5.getConfigName(), bottomBarLocalPosition6.getConfigName(), bottomBarLocalPosition7.getConfigName(), BottomBarLocalPosition.COPY.getConfigName()));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C725000SPf[] c725000SPfArrLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (C725000SPf c725000SPf : c725000SPfArrLIZLLL) {
            if (c725000SPf.LIZIZ() != 1) {
                arrayList.add(c725000SPf);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C725000SPf[] c725000SPfArrLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (C725000SPf c725000SPf : c725000SPfArrLIZLLL) {
            if (c725000SPf.LIZIZ() == 1) {
                arrayList.add(c725000SPf);
            }
        }
        return arrayList;
    }
}
