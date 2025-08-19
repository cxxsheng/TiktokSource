package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import android.app.Activity;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2", f = "PixelPlasticServiceImpl.kt", i = {0, 0, 1}, l = {390, 395}, m = "invokeSuspend", n = {"coverDeferred", "loadingController", "loadingController"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes2.dex */
public final class PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ AiPortraitModelStruct $aiPortraitModel;
    public final /* synthetic */ CKGenericTemplateModel $ckModel;
    public final /* synthetic */ Map<String, Object> $commonParams;
    public final /* synthetic */ PixelPlasticModel $model;
    public final /* synthetic */ List<PixelRequireMaterial> $slots;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2(Activity activity, PixelPlasticModel pixelPlasticModel, List<PixelRequireMaterial> list, CKGenericTemplateModel cKGenericTemplateModel, AiPortraitModelStruct aiPortraitModelStruct, Map<String, ? extends Object> map, Continuation<? super PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$model = pixelPlasticModel;
        this.$slots = list;
        this.$ckModel = cKGenericTemplateModel;
        this.$aiPortraitModel = aiPortraitModelStruct;
        this.$commonParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2 pixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2 = new PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2(this.$activity, this.$model, this.$slots, this.$ckModel, this.$aiPortraitModel, this.$commonParams, continuation);
        pixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2.L$0 = obj;
        return pixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x008f, B:24:0x0092, B:26:0x00a2, B:30:0x00ab, B:33:0x00ba), top: B:41:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba A[Catch: all -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x008f, B:24:0x0092, B:26:0x00a2, B:30:0x00ab, B:33:0x00ba), top: B:41:0x008f }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
