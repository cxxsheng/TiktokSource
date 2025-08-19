package com.ss.android.ugc.aweme.poi.bridge.helper;

import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper$saveImageInfoById$1", f = "PoiCommentImgKevaHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PoiCommentImgKevaHelper$saveImageInfoById$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ AVPublishInfo $publishInfo;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentImgKevaHelper$saveImageInfoById$1(String str, AVPublishInfo aVPublishInfo, Continuation<? super PoiCommentImgKevaHelper$saveImageInfoById$1> continuation) {
        super(2, continuation);
        this.$creationId = str;
        this.$publishInfo = aVPublishInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PoiCommentImgKevaHelper$saveImageInfoById$1 poiCommentImgKevaHelper$saveImageInfoById$1 = new PoiCommentImgKevaHelper$saveImageInfoById$1(this.$creationId, this.$publishInfo, continuation);
        poiCommentImgKevaHelper$saveImageInfoById$1.L$0 = obj;
        return poiCommentImgKevaHelper$saveImageInfoById$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job jobLaunch$default;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Lazy lazy = PoiCommentImgKevaHelper.LIZ;
            List<Job> listRemove = PoiCommentImgKevaHelper.LIZIZ.remove(this.$creationId);
            if (listRemove != null) {
                for (Job job : listRemove) {
                    if (job.isActive()) {
                        job.cancel(new CancellationException("cancel to execute lasted job"));
                    }
                }
            }
            Map<String, List<Job>> map = PoiCommentImgKevaHelper.LIZIZ;
            String str = this.$creationId;
            List<Job> arrayList = (List) ((LinkedHashMap) map).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            String str2 = this.$creationId;
            AVPublishInfo aVPublishInfo = this.$publishInfo;
            if (PoiContentSetting.LIZ.enableTransferImgKeva()) {
                Lazy lazy2 = PoiCommentImgKevaHelper.LIZ;
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PoiCommentImgKevaHelper$launchSaveImageInfo$1(aVPublishInfo, str2, null), 3, null);
            } else {
                Lazy lazy3 = PoiCommentImgKevaHelper.LIZ;
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PoiCommentImgKevaHelper$launchSaveImageInfoOld$1(str2, aVPublishInfo, null), 3, null);
            }
            jobLaunch$default.invokeOnCompletion(new ALambdaS137S1100000_12(str2, jobLaunch$default, 64));
            arrayList.add(jobLaunch$default);
            map.put(str, arrayList);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
