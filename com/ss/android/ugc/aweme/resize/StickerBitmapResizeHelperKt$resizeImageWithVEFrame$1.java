package com.ss.android.ugc.aweme.resize;

import X.C384080Eux;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1", f = "StickerBitmapResizeHelper.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<VEFrame> $frameList;
    public final /* synthetic */ List<MediaData> $mediaList;
    public final /* synthetic */ C384080Eux $params;
    public final /* synthetic */ Function2<ImageResizeState, List<? extends VEFrame>, Unit> $resultAction;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1(C384080Eux c384080Eux, List<MediaData> list, Function2<? super ImageResizeState, ? super List<? extends VEFrame>, Unit> function2, List<VEFrame> list2, Continuation<? super StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1> continuation) {
        super(2, continuation);
        this.$params = c384080Eux;
        this.$mediaList = list;
        this.$resultAction = function2;
        this.$frameList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1 stickerBitmapResizeHelperKt$resizeImageWithVEFrame$1 = new StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1(this.$params, this.$mediaList, this.$resultAction, this.$frameList, continuation);
        stickerBitmapResizeHelperKt$resizeImageWithVEFrame$1.L$0 = obj;
        return stickerBitmapResizeHelperKt$resizeImageWithVEFrame$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Function2<ImageResizeState, List<? extends VEFrame>, Unit> function2;
        List<VEFrame> list;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        try {
            if (i != 0) {
                if (i == 1) {
                    Object obj2 = this.L$1;
                    function2 = (Function2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = obj2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                C384080Eux c384080Eux = this.$params;
                List<MediaData> list2 = this.$mediaList;
                function2 = this.$resultAction;
                List<VEFrame> list3 = this.$frameList;
                C384080Eux c384080EuxLIZ = EffectImageResizeUtilsKt.LIZ(c384080Eux);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1$1$deferred$1$1((MediaData) it.next(), c384080EuxLIZ, list3, null), 2, null));
                }
                this.L$0 = function2;
                this.L$1 = list3;
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                list = list3;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list4 = (List) obj;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it2 = list4.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((Bitmap) it2.next()) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                        break;
                    }
                }
            }
            if (z2) {
                function2.invoke(ImageResizeState.COMPLETE, list);
            } else {
                function2.invoke(ImageResizeState.ERROR, list);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.res23.StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Function2<ImageResizeState, List<? extends VEFrame>, Unit> function22 = this.$resultAction;
        List<VEFrame> list5 = this.$frameList;
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            function22.invoke(ImageResizeState.ERROR, list5);
        }
        return Unit.INSTANCE;
    }
}
