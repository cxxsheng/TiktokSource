package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import android.app.Activity;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$handleAIPortraitTemplate$2", f = "PixelPlasticServiceImpl.kt", i = {}, l = {331, 340}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PixelPlasticServiceImpl$handleAIPortraitTemplate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ boolean $allNeedFaceMaterial;
    public final /* synthetic */ boolean $anyNeedFaceMaterial;
    public final /* synthetic */ CKGenericTemplateModel $ckModel;
    public final /* synthetic */ Map<String, Object> $commonParams;
    public final /* synthetic */ Map<String, Object> $featuresParams;
    public final /* synthetic */ PixelPlasticModel $model;
    public final /* synthetic */ boolean $onlyNeedPhoto;
    public final /* synthetic */ List<PixelRequireMaterial> $slots;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticServiceImpl$handleAIPortraitTemplate$2(Activity activity, List<PixelRequireMaterial> list, PixelPlasticModel pixelPlasticModel, CKGenericTemplateModel cKGenericTemplateModel, Map<String, ? extends Object> map, boolean z, boolean z2, boolean z3, Map<String, ? extends Object> map2, Continuation<? super PixelPlasticServiceImpl$handleAIPortraitTemplate$2> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$slots = list;
        this.$model = pixelPlasticModel;
        this.$ckModel = cKGenericTemplateModel;
        this.$commonParams = map;
        this.$onlyNeedPhoto = z;
        this.$anyNeedFaceMaterial = z2;
        this.$allNeedFaceMaterial = z3;
        this.$featuresParams = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelPlasticServiceImpl$handleAIPortraitTemplate$2(this.$activity, this.$slots, this.$model, this.$ckModel, this.$commonParams, this.$onlyNeedPhoto, this.$anyNeedFaceMaterial, this.$allNeedFaceMaterial, this.$featuresParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$handleAIPortraitTemplate$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
