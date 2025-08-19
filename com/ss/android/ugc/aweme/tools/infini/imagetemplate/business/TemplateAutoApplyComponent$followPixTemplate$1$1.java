package com.ss.android.ugc.aweme.tools.infini.imagetemplate.business;

import X.C0U6E;
import X.InterfaceC741680SwN;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.infini.effect.control.AIGCTask;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.TemplateAutoApplyComponent$followPixTemplate$1$1", f = "TemplateAutoApplyComponent.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateAutoApplyComponent$followPixTemplate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CKGenericTemplateModel $it;
    public int label;
    public final /* synthetic */ C0U6E this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateAutoApplyComponent$followPixTemplate$1$1(C0U6E c0u6e, CKGenericTemplateModel cKGenericTemplateModel, Continuation<? super TemplateAutoApplyComponent$followPixTemplate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c0u6e;
        this.$it = cKGenericTemplateModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateAutoApplyComponent$followPixTemplate$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolBoxBoolean;
        String draftDirFilePath;
        boolean z;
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
            if (CreationReviewerExtKt.G(this.this$0.getCreationData())) {
                List<PixelRequireMaterial> listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(this.$it, false);
                if (listLIZJ != null) {
                    if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
                        z = false;
                        boolBoxBoolean = Boxing.boxBoolean(z);
                    } else {
                        Iterator<T> it = listLIZJ.iterator();
                        while (it.hasNext()) {
                            AigcSlotParams aigc = ((PixelRequireMaterial) it.next()).getAigc();
                            if (aigc != null && aigc.getDetectType() == 1) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        boolBoxBoolean = Boxing.boxBoolean(z);
                    }
                } else {
                    boolBoxBoolean = null;
                }
                if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
                    InterfaceC741680SwN interfaceC741680SwN = this.this$0.f;
                    if (interfaceC741680SwN == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("workingPack");
                        interfaceC741680SwN = null;
                    }
                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(interfaceC741680SwN.getData().getOriginDataList(), 0);
                    if (infiniClipOriginalData != null) {
                        draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                    } else {
                        draftDirFilePath = null;
                    }
                    AIGCTask aIGCTask = new AIGCTask(this.this$0);
                    this.label = 1;
                    obj = aIGCTask.LIZLLL(null, draftDirFilePath, true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0.s0(this.$it);
                }
            } else {
                this.this$0.s0(this.$it);
            }
            return Unit.INSTANCE;
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.s0(this.$it);
        }
        return Unit.INSTANCE;
    }
}
