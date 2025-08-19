package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C183300gO;
import X.C534640KrD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishViewModel$getMediaLocation$2", f = "PoiPublishViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PoiPublishViewModel$getMediaLocation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ List<String> $filePaths;
    public final /* synthetic */ ExtensionMisc $misc;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishViewModel$getMediaLocation$2(List<String> list, ExtensionMisc extensionMisc, Continuation<? super PoiPublishViewModel$getMediaLocation$2> continuation) {
        super(2, continuation);
        this.$filePaths = list;
        this.$misc = extensionMisc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishViewModel$getMediaLocation$2(this.$filePaths, this.$misc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        double d;
        Double dBoxDouble;
        double d2;
        Double dBoxDouble2;
        Double dBoxDouble3;
        Double dBoxDouble4;
        double[] dArrMg;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> list = this.$filePaths;
            ExtensionMisc extensionMisc = this.$misc;
            try {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    IPublishService.IPublishDataContainer publishDataContainer = extensionMisc.getPublishDataContainer();
                    if (publishDataContainer != null) {
                        dArrMg = publishDataContainer.mg(str);
                    } else {
                        dArrMg = null;
                    }
                    arrayList.add(dArrMg);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    double[] dArr = (double[]) next;
                    if (dArr == null || dArr.length < 2 || dArr[0] <= 0.0d || dArr[1] <= 0.0d) {
                        z = false;
                    }
                    if (z) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    double[] dArrLIZ = (double[]) it2.next();
                    if (C183300gO.LIZ()) {
                        if (dArrLIZ == null) {
                            dBoxDouble3 = null;
                        } else {
                            dBoxDouble3 = Boxing.boxDouble(dArrLIZ[1]);
                        }
                        Intrinsics.checkNotNull(dBoxDouble3);
                        double dDoubleValue = dBoxDouble3.doubleValue();
                        if (dArrLIZ != null) {
                            dBoxDouble4 = Boxing.boxDouble(dArrLIZ[0]);
                        } else {
                            dBoxDouble4 = null;
                        }
                        Intrinsics.checkNotNull(dBoxDouble4);
                        dArrLIZ = C534640KrD.LIZ(dDoubleValue, dBoxDouble4.doubleValue());
                    }
                    NumberFormat numberInstance = NumberFormat.getNumberInstance();
                    numberInstance.setMaximumFractionDigits(6);
                    numberInstance.setMinimumFractionDigits(6);
                    if (C183300gO.LIZ()) {
                        if (dArrLIZ != null) {
                            d = dArrLIZ[0];
                            dBoxDouble = Boxing.boxDouble(d);
                        }
                        dBoxDouble = null;
                    } else {
                        if (dArrLIZ != null) {
                            d = dArrLIZ[1];
                            dBoxDouble = Boxing.boxDouble(d);
                        }
                        dBoxDouble = null;
                    }
                    if (C183300gO.LIZ()) {
                        if (dArrLIZ != null) {
                            d2 = dArrLIZ[1];
                            dBoxDouble2 = Boxing.boxDouble(d2);
                        }
                        dBoxDouble2 = null;
                    } else {
                        if (dArrLIZ != null) {
                            d2 = dArrLIZ[0];
                            dBoxDouble2 = Boxing.boxDouble(d2);
                        }
                        dBoxDouble2 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    String str2 = numberInstance.format(dBoxDouble);
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    sb.append(Double.parseDouble(str2));
                    sb.append(',');
                    String str3 = numberInstance.format(dBoxDouble2);
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    sb.append(Double.parseDouble(str3));
                    arrayList3.add(StringBuilderCache.release(sb));
                }
                objCreateFailure = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, ";", null, null, 0, null, null, 62, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.pu.PoiPublishViewModel$getMediaLocation$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return null;
            }
            return objCreateFailure;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
