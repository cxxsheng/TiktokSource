package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public NewCoverTextRootComponent$sceneActions$1$10(Object obj) {
        super(2, obj, NewCoverTextRootComponent.class, "mobRecommendText", "mobRecommendText(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        InfiniPackCoverModel coverModel;
        InfiniPackCoverModel coverModel2;
        List<String> recommendTextContent;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) newCoverTextRootComponent.getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (coverModel2 = infiniPackData.getCoverModel()) != null && (recommendTextContent = coverModel2.getRecommendTextContent()) != null) {
            recommendTextContent.add(p1);
        }
        InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) newCoverTextRootComponent.getCreationData().getEditorData().getPackData());
        if (infiniPackData2 != null && (coverModel = infiniPackData2.getCoverModel()) != null) {
            coverModel.setRecommendText(true);
        }
        NoteMobUtils.LJJ(p0, p1);
    }
}
