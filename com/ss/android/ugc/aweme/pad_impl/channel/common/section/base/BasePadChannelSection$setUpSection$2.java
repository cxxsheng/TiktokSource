package com.ss.android.ugc.aweme.pad_impl.channel.common.section.base;

import X.C10CE;
import X.C19243410Ab;
import X.C19243510Ac;
import X.C19243710Ae;
import X.C19244510Am;
import X.C19244910Aq;
import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection$setUpSection$2", f = "BasePadChannelSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class BasePadChannelSection$setUpSection$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C19244910Aq $section;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BasePadChannelSection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePadChannelSection$setUpSection$2(BasePadChannelSection basePadChannelSection, C19244910Aq c19244910Aq, Continuation<? super BasePadChannelSection$setUpSection$2> continuation) {
        super(2, continuation);
        this.this$0 = basePadChannelSection;
        this.$section = c19244910Aq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BasePadChannelSection$setUpSection$2 basePadChannelSection$setUpSection$2 = new BasePadChannelSection$setUpSection$2(this.this$0, this.$section, continuation);
        basePadChannelSection$setUpSection$2.L$0 = obj;
        return basePadChannelSection$setUpSection$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection$setUpSection$2$3", f = "BasePadChannelSection.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection$setUpSection$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C19244910Aq $section;
        public int label;
        public final /* synthetic */ BasePadChannelSection this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(BasePadChannelSection basePadChannelSection, C19244910Aq c19244910Aq, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = basePadChannelSection;
            this.$section = c19244910Aq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$section, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float fLJ;
            C19243710Ae c19243710AeLIZLLL;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                BasePadChannelSection basePadChannelSection = this.this$0;
                Context context = basePadChannelSection.getContext();
                C19243410Ab c19243410AbLJI = this.$section.LJI();
                if (c19243410AbLJI != null && (c19243710AeLIZLLL = c19243410AbLJI.LIZLLL()) != null) {
                    fLJ = c19243710AeLIZLLL.LJ();
                } else {
                    fLJ = 0.0f;
                }
                basePadChannelSection.setTopPadding((int) UIUtils.dip2Px(context, fLJ));
                BasePadChannelSection basePadChannelSection2 = this.this$0;
                this.label = 1;
                if (basePadChannelSection2.LIZLLL(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            this.this$0.setMCardSizeFormula(this.$section.LIZLLL());
            BasePadChannelSection basePadChannelSection = this.this$0;
            C10CE c10ce = C10CE.LIZ;
            int iLJIIJ = this.$section.LJIIJ();
            c10ce.getClass();
            basePadChannelSection.setMInteractType(C10CE.LJII(iLJIIJ));
            this.this$0.setMSectionType(C10CE.LJIIIIZZ(this.$section.LJIIJJI()));
            if (CollectionsKt___CollectionsKt.contains(BasePadChannelSection.A, this.$section.LJIIIZ())) {
                this.this$0.setMSectionType(PadChannelSectionType.HISTORY);
            }
            C19244510Am c19244510AmLJIIIIZZ = this.$section.LJIIIIZZ();
            BasePadChannelSection basePadChannelSection2 = this.this$0;
            if (c19244510AmLJIIIIZZ != null) {
                strLIZ = C19243510Ac.LIZ(c19244510AmLJIIIIZZ);
            } else {
                strLIZ = "";
            }
            basePadChannelSection2.setMSectionName(strLIZ);
            String strLJ = this.this$0.LJ();
            if (strLJ != null) {
                this.this$0.setMSectionName(strLJ);
            }
            this.this$0.setUpCardGridInfo(this.$section);
            if (c19244510AmLJIIIIZZ != null || this.this$0.getNewHeaderInfo() != null) {
                BasePadChannelSection basePadChannelSection3 = this.this$0;
                basePadChannelSection3.o = this.$section.LIZJ();
                basePadChannelSection3.h = c19244510AmLJIIIIZZ;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.this$0, this.$section, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
