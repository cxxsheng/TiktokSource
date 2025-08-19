package com.ss.android.ugc.aweme.tools.infini.effect.control;

import O.O;
import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C2268221DjV;
import X.C731830SgU;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class AIGCTask extends AbstractC753930Tb2 {
    public final LifecycleOwner a;
    public final Lazy b;
    public Job c;
    public boolean d;

    public AIGCTask(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(779));
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = true;
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        super.LIZ(cause, callback);
        return false;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        String template_id;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        C731830SgU.LIZJ.LJIIJ("3-- apply template:  run AIGCTask");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof GenericTemplate) {
                if (next != null) {
                    GenericTemplate genericTemplate = (GenericTemplate) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof CreationData) {
                            if (next2 != null) {
                                CreationData creationData = (CreationData) next2;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof NPApplyTarget) {
                                        if (next3 != null) {
                                            NPApplyTarget nPApplyTarget = (NPApplyTarget) next3;
                                            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                                            Intrinsics.checkNotNull(genericTemplateModel);
                                            List<PixelRequireMaterial> listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(genericTemplateModel, true);
                                            if (listLIZJ != null && !listLIZJ.isEmpty() && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
                                                Iterator<T> it4 = listLIZJ.iterator();
                                                while (it4.hasNext()) {
                                                    if (((PixelRequireMaterial) it4.next()).isAigc()) {
                                                        this.c = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AIGCTask$run$2(nPApplyTarget, listLIZJ, genericTemplate, creationData, this, nodeCallback, null), 3, null);
                                                        return;
                                                    }
                                                }
                                            }
                                            C731830SgU c731830SgU = C731830SgU.LIZJ;
                                            CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                                            if (genericTemplateModel2 != null) {
                                                template_id = genericTemplateModel2.getTemplate_id();
                                            } else {
                                                template_id = null;
                                            }
                                            c731830SgU.LJIIJ(O.C("3-- apply template:  ", template_id, " no aigc slot，skip aigc"));
                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.creationkit.jni.NPApplyTarget");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.template.GenericTemplate");
    }

    public final Object LIZLLL(AigcSlotParams aigcSlotParams, String str, boolean z, Continuation<? super Boolean> continuation) {
        Integer numBoxInt;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("3-- apply template detectFace :  detectType = ");
        if (aigcSlotParams != null) {
            numBoxInt = Boxing.boxInt(aigcSlotParams.getDetectType());
        } else {
            numBoxInt = null;
        }
        sb.append(numBoxInt);
        sb.append(" imagePath = ");
        sb.append(str);
        sb.append(' ');
        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        if ((aigcSlotParams != null && aigcSlotParams.getDetectType() == 1) || z) {
            if (str != null && str.length() != 0) {
                C2268221DjV.LIZ().LJJJI().LIZIZ().LIZJ(this.a, str, new ALambdaS80S0110000_9((Continuation) safeContinuation, (Continuation<? super Boolean>) z, true));
            } else {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                Result.m1866constructorimpl(boolBoxBoolean);
                safeContinuation.resumeWith(boolBoxBoolean);
            }
        } else {
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
            Result.m1866constructorimpl(boolBoxBoolean2);
            safeContinuation.resumeWith(boolBoxBoolean2);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
