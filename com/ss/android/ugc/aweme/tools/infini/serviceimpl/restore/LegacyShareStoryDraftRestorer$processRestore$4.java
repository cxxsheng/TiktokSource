package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class LegacyShareStoryDraftRestorer$processRestore$4 extends FunctionReferenceImpl implements Function1<List<? extends InfiniPackData>, Unit> {
    public LegacyShareStoryDraftRestorer$processRestore$4(Object obj) {
        super(1, obj, InfiniProjectData.class, "syncPackData", "syncPackData(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends InfiniPackData> list) {
        invoke2((List<InfiniPackData>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<InfiniPackData> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniProjectData) this.receiver).syncPackData(p0);
    }
}
