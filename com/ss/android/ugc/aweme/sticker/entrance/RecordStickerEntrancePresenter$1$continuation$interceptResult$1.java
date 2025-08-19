package com.ss.android.ugc.aweme.sticker.entrance;

import X.C0RHL;
import X.C0RHT;
import X.C0RHU;
import android.view.View;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordStickerEntrancePresenter$1$continuation$interceptResult$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ List<C0RHU> $interceptors;
    public final /* synthetic */ View $it;
    public final /* synthetic */ C0RHT $recommendStickerApiComponent;
    public final /* synthetic */ C0RHL $stickerApiComponent;
    public final /* synthetic */ RecordStickerEntrancePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerEntrancePresenter$1$continuation$interceptResult$1(List<C0RHU> list, RecordStickerEntrancePresenter recordStickerEntrancePresenter, View view, C0RHL c0rhl, C0RHT c0rht) {
        super(0, Intrinsics.Kotlin.class, "continuation", "onClick$continuation(Ljava/util/List;Lcom/ss/android/ugc/aweme/sticker/entrance/RecordStickerEntrancePresenter;Landroid/view/View;Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;Lcom/ss/android/ugc/gamora/recorder/sticker/recommendsticker/RecommendStickerApiComponent;)V", 0);
        this.$interceptors = list;
        this.this$0 = recordStickerEntrancePresenter;
        this.$it = view;
        this.$stickerApiComponent = c0rhl;
        this.$recommendStickerApiComponent = c0rht;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        RecordStickerEntrancePresenter.AnonymousClass1.LIZIZ(this.$interceptors, this.this$0, this.$it, this.$stickerApiComponent, this.$recommendStickerApiComponent);
    }
}
