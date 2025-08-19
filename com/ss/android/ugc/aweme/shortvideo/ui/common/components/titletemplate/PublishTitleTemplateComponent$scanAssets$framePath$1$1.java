package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class PublishTitleTemplateComponent$scanAssets$framePath$1$1 extends FunctionReferenceImpl implements Function1<InfiniPackData, List<? extends InfiniClipOriginalData>> {
    public static final PublishTitleTemplateComponent$scanAssets$framePath$1$1 INSTANCE = new PublishTitleTemplateComponent$scanAssets$framePath$1$1();

    public PublishTitleTemplateComponent$scanAssets$framePath$1$1() {
        super(1, InfiniPackData.class, "getOriginDataList", "getOriginDataList()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<InfiniClipOriginalData> invoke(InfiniPackData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.getOriginDataList();
    }
}
