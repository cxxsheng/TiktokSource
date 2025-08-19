package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C2317371Fga;
import X.C545170LJo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPPreprocessCustomInfoCallback;
import com.bytedance.creationkit.jni.NPCustomInfoResource;
import com.bytedance.creationkit.jni.NPCustomRequestInfo;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.TemplateInfoServerFormatTypeList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2", f = "OptimizeApplyGenericTemplateActionWithProcess.kt", i = {0, 0, 1, 1}, l = {940, 942}, m = "invokeSuspend", n = {"$this$launch", "serverFormat", "$this$launch", "localFormat"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<NPCustomSlotInfo> $customInfos;
    public final /* synthetic */ INPPreprocessCustomInfoCallback $requestCallback;
    public final /* synthetic */ NPCustomRequestInfo $requestInfo;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2(ArrayList<NPCustomSlotInfo> arrayList, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, NPCustomRequestInfo nPCustomRequestInfo, OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1, Continuation<? super OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2> continuation) {
        super(2, continuation);
        this.$customInfos = arrayList;
        this.$requestCallback = iNPPreprocessCustomInfoCallback;
        this.$requestInfo = nPCustomRequestInfo;
        this.this$0 = optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2 optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2 = new OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2(this.$customInfos, this.$requestCallback, this.$requestInfo, this.this$0, continuation);
        optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2.L$0 = obj;
        return optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$1", f = "OptimizeApplyGenericTemplateActionWithProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<NPCustomSlotInfo> $customInfos;
        public final /* synthetic */ List<NPCustomInfoResource> $resources;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(ArrayList<NPCustomSlotInfo> arrayList, List<? extends NPCustomInfoResource> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$customInfos = arrayList;
            this.$resources = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$customInfos, this.$resources, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String infoTag;
            NPCustomSlotInfo next;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = new StringBuilder("【requestCustomInfoResults】size = ");
                sb.append(this.$customInfos.size());
                sb.append(" \n customInfos.infoTag = ");
                ArrayList<NPCustomSlotInfo> arrayList = this.$customInfos;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<NPCustomSlotInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().getInfoTag());
                }
                sb.append(arrayList2);
                C545170LJo.LIZ(sb.toString());
                StringBuilder sb2 = new StringBuilder("【requestCustomInfoResults】 requestCallback size = ");
                sb2.append(this.$resources.size());
                sb2.append(" \n resources = ");
                List<NPCustomInfoResource> list = this.$resources;
                ArrayList<NPCustomSlotInfo> arrayList3 = this.$customInfos;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (NPCustomInfoResource nPCustomInfoResource : list) {
                    String stringValue = nPCustomInfoResource.getStringValue();
                    Iterator<NPCustomSlotInfo> it2 = arrayList3.iterator();
                    while (true) {
                        infoTag = null;
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(next.getCacheKey(), nPCustomInfoResource.getKeyID())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NPCustomSlotInfo nPCustomSlotInfo = next;
                    if (nPCustomSlotInfo != null) {
                        infoTag = nPCustomSlotInfo.getInfoTag();
                    }
                    arrayList4.add(TuplesKt.to(stringValue, infoTag));
                }
                sb2.append(arrayList4);
                sb2.append(' ');
                C545170LJo.LIZ(sb2.toString());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final boolean LIZ(OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1, NPCustomSlotInfo nPCustomSlotInfo) {
        Object objCreateFailure;
        try {
            String asString = ((JsonObject) C2317371Fga.LIZIZ.fromJson(nPCustomSlotInfo.getInfoTag(), JsonObject.class)).get("type").getAsString();
            ((CKTemplateServerFormatInfoHandler) optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1.LIZJ.getValue()).getClass();
            objCreateFailure = Boolean.valueOf(ArraysKt___ArraysKt.toList((String[]) TemplateInfoServerFormatTypeList.LIZIZ.getValue()).contains(asString));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.sli9.app30.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2", "invokeSuspend$isServerFormat", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
