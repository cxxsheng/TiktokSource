package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder;

import X.C502440JgN;
import X.C725000SPf;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ADVEditorBottomFilterConfigProvider implements IADVEditorBottomBarConfigProvider {
    public static final C725000SPf LIZ = new C725000SPf(BottomBarLocalPosition.FILTER.getConfigName(), 1, new ArrayList());
    public static volatile ADVEditorBottomFilterConfigProvider LIZIZ;

    public static ADVEditorBottomFilterConfigProvider LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ADVEditorBottomFilterConfigProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ADVEditorBottomFilterConfigProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final List<C725000SPf> LIZIZ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt__CollectionsJVMKt.listOf(LIZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.IADVEditorBottomBarConfigProvider
    public final boolean LIZJ(C502440JgN context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CreationReviewerExtKt.p(context.LIZIZ);
    }
}
