package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo;

import X.C2268221DjV;
import X.C2325508x8;
import X.C419680GQx;
import X.C419690GQy;
import X.C419700GQz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.utils.StreamUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo.RemoteRecommendPromptsRepo$defaultPrompts$2", f = "RemoteRecommendPromptsRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RemoteRecommendPromptsRepo$defaultPrompts$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C419680GQx>>, Object> {
    public int label;

    public RemoteRecommendPromptsRepo$defaultPrompts$2(Continuation<? super RemoteRecommendPromptsRepo$defaultPrompts$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteRecommendPromptsRepo$defaultPrompts$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C419680GQx>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C419680GQx>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C419680GQx>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                InputStream inputStreamOpen = C2268221DjV.LIZIZ().getAssets().open("aigc_fusion_default_recommend_prompts.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                Object objFromJson = C2325508x8.LIZIZ().fromJson(StreamUtils.readAndClose(inputStreamOpen, ""), new TypeToken<List<? extends C419690GQy>>() { // from class: X.01Rb
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                List list = (List) objFromJson;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(C419700GQz.LIZ((C419690GQy) it.next()));
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.keywords.rep3.RemoteRecommendPromptsRepo$defaultPrompts$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment.LIZLLL(e, 2, null);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
