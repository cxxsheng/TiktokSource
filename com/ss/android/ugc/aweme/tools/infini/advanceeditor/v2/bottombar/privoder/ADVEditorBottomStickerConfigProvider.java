package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder;

import X.C502440JgN;
import X.C725000SPf;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ADVEditorBottomStickerConfigProvider implements IADVEditorBottomBarConfigProvider {
    public static volatile ADVEditorBottomStickerConfigProvider LIZ;

    public static ADVEditorBottomStickerConfigProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (ADVEditorBottomStickerConfigProvider.class) {
                if (LIZ == null) {
                    LIZ = new ADVEditorBottomStickerConfigProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final boolean LIZJ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C725000SPf[] c725000SPfArr = (C725000SPf[]) AdvanceEditorBottomBarStickerConfig.LIZIZ.getValue();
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
        C725000SPf[] c725000SPfArr = (C725000SPf[]) AdvanceEditorBottomBarStickerConfig.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (C725000SPf c725000SPf : c725000SPfArr) {
            if (c725000SPf.LIZIZ() == 1) {
                arrayList.add(c725000SPf);
            }
        }
        return arrayList;
    }
}
