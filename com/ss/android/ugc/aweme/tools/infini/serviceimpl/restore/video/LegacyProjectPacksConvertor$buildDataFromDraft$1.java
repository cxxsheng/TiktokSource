package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class LegacyProjectPacksConvertor$buildDataFromDraft$1 extends FunctionReferenceImpl implements Function1<List<? extends InfiniClipOriginalData>, Unit> {
    public LegacyProjectPacksConvertor$buildDataFromDraft$1(Object obj) {
        super(1, obj, InfiniPackData.class, "replaceOriginDataList", "replaceOriginDataList(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends InfiniClipOriginalData> list) {
        invoke2((List<InfiniClipOriginalData>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<InfiniClipOriginalData> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniPackData) this.receiver).replaceOriginDataList(p0);
    }
}
