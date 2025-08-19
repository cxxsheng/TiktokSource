package com.ss.android.ugc.aweme.social.modelparser;

import X.C0L7Y;
import X.C0SYF;
import X.C2268221DjV;
import X.C732130Sgy;
import X.InterfaceC1368210lbE;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.filter.FilterConfig;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseFilter$2$1$1", f = "EditComposerModelParser.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditComposerModelParser$parseFilter$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ FilterParser $filterParser;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerModelParser$parseFilter$2$1$1(FilterParser filterParser, EditComposerModelParser editComposerModelParser, Continuation<? super Unit> continuation, Continuation<? super EditComposerModelParser$parseFilter$2$1$1> continuation2) {
        super(2, continuation2);
        this.$filterParser = filterParser;
        this.this$0 = editComposerModelParser;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$parseFilter$2$1$1(this.$filterParser, this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FilterModel filterModel;
        Float fBoxFloat;
        FilterConfig filterConfigLIZ;
        FilterConfig filterConfigLIZ2;
        Float filterIntensity;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objLIZ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            FilterParser filterParser = this.$filterParser;
            Context context = this.this$0.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            this.label = 1;
            objLIZ = filterParser.LIZ((Activity) context, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FilterBean filterBean = (FilterBean) objLIZ;
        if (filterBean != null) {
            EditComposerModelParser editComposerModelParser = this.this$0;
            InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
            float fFloatValue = 1.0f;
            if (CreationModelRefactor.LIZ()) {
                int iLJII = C0SYF.LJII(filterBean, interfaceC1368210lbELJI.LJIIL());
                String strValueOf = String.valueOf(filterBean.getId());
                String enName = filterBean.getEnName();
                String resId = filterBean.getResId();
                C0L7Y c0l7y = editComposerModelParser.LIZIZ.LJIILLIIL;
                if (c0l7y != null && (filterConfigLIZ2 = c0l7y.LIZ()) != null && (filterIntensity = filterConfigLIZ2.getFilterIntensity()) != null) {
                    fFloatValue = filterIntensity.floatValue();
                }
                filterModel = new FilterModel(strValueOf, Boxing.boxBoolean(true), Boxing.boxFloat(fFloatValue), null, iLJII, resId, enName, null, null);
            } else {
                filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
                filterModel.setFilter(C0SYF.LJII(filterBean, interfaceC1368210lbELJI.LJIIL()));
                filterModel.setEditFilterId(String.valueOf(filterBean.getId()));
                String enName2 = filterBean.getEnName();
                if (enName2 != null) {
                    filterModel.setEditFilterLabel(enName2);
                }
                filterModel.setSelectedFilterResId(filterBean.getResId());
                if (filterModel.getEditFilterId() == null) {
                    z = false;
                }
                filterModel.setEditedWithLightingFilter(Boxing.boxBoolean(z));
                C0L7Y c0l7y2 = editComposerModelParser.LIZIZ.LJIILLIIL;
                if (c0l7y2 == null || (filterConfigLIZ = c0l7y2.LIZ()) == null || (fBoxFloat = filterConfigLIZ.getFilterIntensity()) == null) {
                    fBoxFloat = Boxing.boxFloat(1.0f);
                }
                filterModel.setFilterIntensity(fBoxFloat);
            }
            String str = editComposerModelParser.LIZIZ.LIZ;
            if (str == null) {
                str = "";
            }
            C732130Sgy.LIZ(filterModel, str);
        }
        Continuation<Unit> continuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return unit;
    }
}
