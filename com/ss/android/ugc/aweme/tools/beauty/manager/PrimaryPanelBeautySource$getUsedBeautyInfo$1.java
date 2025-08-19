package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C0LYB;
import X.C0TM5;
import X.C0TM6;
import X.C1392750mEo;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$getUsedBeautyInfo$1", f = "PrimaryPanelBeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$getUsedBeautyInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C0TM6, Unit> $callBack;
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PrimaryPanelBeautySource$getUsedBeautyInfo$1(PrimaryPanelBeautySource primaryPanelBeautySource, Function1<? super C0TM6, Unit> function1, Continuation<? super PrimaryPanelBeautySource$getUsedBeautyInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = primaryPanelBeautySource;
        this.$callBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrimaryPanelBeautySource$getUsedBeautyInfo$1(this.this$0, this.$callBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        List<ComposerBeauty> childList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object value = this.this$0.LJJII.getValue();
            PrimaryPanelBeautySource primaryPanelBeautySource = this.this$0;
            Function1<C0TM6, Unit> function1 = this.$callBack;
            synchronized (value) {
                primaryPanelBeautySource.LJJLIIIJJIZ().LIZIZ().clear();
                for (BeautyCategory beautyCategory : primaryPanelBeautySource.LJ) {
                    String name = beautyCategory.getCategoryResponse().getName();
                    if (C0LYB.LIZ(beautyCategory)) {
                        if (!primaryPanelBeautySource.LIZ()) {
                            Iterator<T> it = beautyCategory.getBeautyList().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((ComposerBeauty) next).getAdd2Nodes()) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty = (ComposerBeauty) next;
                            if (composerBeauty != null && (childList = composerBeauty.getChildList()) != null) {
                                C0TM5 c0tm5LIZ = C1392750mEo.LIZ(name, composerBeauty.getCategoryExtra().getPrimaryPanelName(), childList);
                                if (!c0tm5LIZ.LIZLLL().isEmpty()) {
                                    primaryPanelBeautySource.LJJLIIIJJIZ().LIZIZ().add(c0tm5LIZ);
                                }
                            }
                        }
                    } else {
                        C0TM5 c0tm5LIZ2 = C1392750mEo.LIZ(name, "", beautyCategory.getBeautyList());
                        if (!c0tm5LIZ2.LIZLLL().isEmpty()) {
                            primaryPanelBeautySource.LJJLIIIJJIZ().LIZIZ().add(c0tm5LIZ2);
                        }
                    }
                }
                ((ArrayList) primaryPanelBeautySource.LJJIFFI).clear();
                ((ArrayList) primaryPanelBeautySource.LJJIFFI).addAll(primaryPanelBeautySource.LJJLIIIJJIZ().LIZIZ());
                if (function1 != null) {
                    function1.invoke(primaryPanelBeautySource.LJJLIIIJJIZ());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
