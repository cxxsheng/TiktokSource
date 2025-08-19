package com.ss.android.ugc.gamora.editor.toolbar.util;

import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final /* synthetic */ class SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$1 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public final /* synthetic */ PublishData $publishData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$1(PublishData publishData) {
        super(1, Intrinsics.Kotlin.class, "checkPhoneBind", "handleClickPublish$checkPhoneBind(Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/publishdata/PublishData;Lkotlin/jvm/functions/Function0;)V", 0);
        this.$publishData = publishData;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        PublishData publishData = this.$publishData;
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            p0.invoke();
        } else {
            if (publishData instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData).getCreationData();
                p0.invoke();
                return;
            }
            throw new IllegalStateException();
        }
    }
}
