package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder;

import X.C502440JgN;
import X.C725000SPf;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ADVEditorBottomEffectConfigProvider implements IADVEditorBottomBarConfigProvider {
    public static final C725000SPf LIZ = new C725000SPf(BottomBarLocalPosition.GRAPHIC_EFFECT.getConfigName(), 0, CollectionsKt__CollectionsKt.arrayListOf("back", "replace", "copy", "delete", "apply_current", "apply_all"));
    public static final C725000SPf LIZIZ = new C725000SPf(BottomBarLocalPosition.PERSONAL_EFFECT.getConfigName(), 0, CollectionsKt__CollectionsKt.arrayListOf("back", "replace", "copy", "delete", "apply_current", "apply_all"));
    public static volatile ADVEditorBottomEffectConfigProvider LIZJ;

    public static ADVEditorBottomEffectConfigProvider LIZLLL() {
        if (LIZJ == null) {
            synchronized (ADVEditorBottomEffectConfigProvider.class) {
                if (LIZJ == null) {
                    LIZJ = new ADVEditorBottomEffectConfigProvider();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final boolean LIZJ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CreationReviewerExtKt.o(context.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C725000SPf[] c725000SPfArr = (C725000SPf[]) AdvanceEditorBottomBarEffectConfig.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (C725000SPf c725000SPf : c725000SPfArr) {
            if (c725000SPf.LIZIZ() != 1) {
                arrayList.add(c725000SPf);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C725000SPf[] c725000SPfArr = (C725000SPf[]) AdvanceEditorBottomBarEffectConfig.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (C725000SPf c725000SPf : c725000SPfArr) {
            if (c725000SPf.LIZIZ() == 1) {
                arrayList.add(c725000SPf);
            }
        }
        return arrayList;
    }
}
