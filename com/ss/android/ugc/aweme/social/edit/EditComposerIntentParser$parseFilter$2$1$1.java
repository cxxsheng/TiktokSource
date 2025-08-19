package com.ss.android.ugc.aweme.social.edit;

import X.C0SYF;
import X.C2268221DjV;
import X.C732130Sgy;
import X.InterfaceC1368210lbE;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.filter.FilterConfig;
import io.reactivex.disposables.CompositeDisposable;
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
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseFilter$2$1$1", f = "EditComposerIntentParser.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditComposerIntentParser$parseFilter$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ EditComposerFilterParser $filterParser;
    public int label;
    public final /* synthetic */ EditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerIntentParser$parseFilter$2$1$1(EditComposerFilterParser editComposerFilterParser, EditComposerIntentParser editComposerIntentParser, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super EditComposerIntentParser$parseFilter$2$1$1> continuation) {
        super(2, continuation);
        this.$filterParser = editComposerFilterParser;
        this.this$0 = editComposerIntentParser;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerIntentParser$parseFilter$2$1$1(this.$filterParser, this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String shootWay;
        FilterModel filterModel;
        Float fBoxFloat;
        String creationId;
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
            EditComposerFilterParser editComposerFilterParser = this.$filterParser;
            Context context = this.this$0.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            EditComposerIntentParser editComposerIntentParser = this.this$0;
            CompositeDisposable compositeDisposable = editComposerIntentParser.LIZJ;
            BizDataCompat bizDataCompat = editComposerIntentParser.LJIIIIZZ;
            if (bizDataCompat != null) {
                shootWay = bizDataCompat.getShootWay();
            } else {
                shootWay = null;
            }
            this.label = 1;
            objLIZ = editComposerFilterParser.LIZ(activity, compositeDisposable, shootWay, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FilterBean filterBean = (FilterBean) objLIZ;
        if (filterBean != null) {
            EditComposerIntentParser editComposerIntentParser2 = this.this$0;
            InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
            float fFloatValue = 1.0f;
            if (CreationModelRefactor.LIZ()) {
                int iLJII = C0SYF.LJII(filterBean, interfaceC1368210lbELJI.LJIIL());
                String strValueOf = String.valueOf(filterBean.getId());
                String enName = filterBean.getEnName();
                String resId = filterBean.getResId();
                FilterConfig filterConfig = editComposerIntentParser2.LJII.getFilterConfig();
                if (filterConfig != null && (filterIntensity = filterConfig.getFilterIntensity()) != null) {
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
                FilterConfig filterConfig2 = editComposerIntentParser2.LJII.getFilterConfig();
                if (filterConfig2 == null || (fBoxFloat = filterConfig2.getFilterIntensity()) == null) {
                    fBoxFloat = Boxing.boxFloat(1.0f);
                }
                filterModel.setFilterIntensity(fBoxFloat);
            }
            EditComposerBasicInfo basicInfo = editComposerIntentParser2.LJII.getBasicInfo();
            if (basicInfo == null || (creationId = basicInfo.getCreationId()) == null) {
                creationId = "";
            }
            C732130Sgy.LIZ(filterModel, creationId);
        }
        CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        cancellableContinuation.resumeWith(unit);
        return unit;
    }
}
