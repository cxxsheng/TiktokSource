package com.ss.android.ugc.aweme.tools.imagetemplate.provider;

import X.C544310LGg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.imagetemplate.ResourceItem;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateDataItem;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.NLEImageCloudResType;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$downloadTemplateResources$2$1", f = "ExternalImageTemplateService.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ExternalImageTemplateService$downloadTemplateResources$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $cont;
    public final /* synthetic */ boolean $isBuildIn;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ TemplateDataItem $templateItem;
    public int label;
    public final /* synthetic */ ExternalImageTemplateService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExternalImageTemplateService$downloadTemplateResources$2$1(boolean z, TemplateDataItem templateDataItem, ExternalImageTemplateService externalImageTemplateService, long j, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super ExternalImageTemplateService$downloadTemplateResources$2$1> continuation) {
        super(2, continuation);
        this.$isBuildIn = z;
        this.$templateItem = templateDataItem;
        this.this$0 = externalImageTemplateService;
        this.$startTime = j;
        this.$cont = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExternalImageTemplateService$downloadTemplateResources$2$1(this.$isBuildIn, this.$templateItem, this.this$0, this.$startTime, this.$cont, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            try {
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    ResourceVector resourceVector = new ResourceVector();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    if (this.$isBuildIn) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    List<ResourceItem> list = this.$templateItem.getList();
                    if (list != null) {
                        for (ResourceItem resourceItem : list) {
                            if (resourceItem.isBuildin() == i && resourceItem.getType() != null && resourceItem.getId() != null) {
                                String id = resourceItem.getId();
                                Intrinsics.checkNotNull(id);
                                if (!hashSet.contains(id)) {
                                    Resource resource = new Resource();
                                    Integer type = resourceItem.getType();
                                    NLEImageCloudResType nLEImageCloudResType = NLEImageCloudResType.NLEImageCloudResImuse;
                                    int uniqueId = nLEImageCloudResType.getUniqueId();
                                    if (type != null && type.intValue() == uniqueId) {
                                        resource.LJ(resourceItem.getEmbed());
                                        resource.LJFF(resourceItem.getEmbed());
                                    } else {
                                        resource.LJ(resourceItem.getId());
                                        resource.LJFF(resourceItem.getId());
                                    }
                                    String id2 = resourceItem.getId();
                                    Intrinsics.checkNotNull(id2);
                                    hashSet.add(id2);
                                    ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                                    Integer type2 = resourceItem.getType();
                                    Intrinsics.checkNotNull(type2);
                                    int iIntValue = type2.intValue();
                                    imageTemplateUtils.getClass();
                                    if (iIntValue != 1) {
                                        if (iIntValue != 2) {
                                            if (iIntValue != 3) {
                                                if (iIntValue != 4) {
                                                    nLEImageCloudResType = NLEImageCloudResType.NLEImageCloudResLoki;
                                                } else {
                                                    nLEImageCloudResType = NLEImageCloudResType.NLEImageCloudResFont;
                                                }
                                            }
                                        } else {
                                            nLEImageCloudResType = NLEImageCloudResType.NLEImageCloudResHeycan;
                                        }
                                    } else {
                                        nLEImageCloudResType = NLEImageCloudResType.NLEImageCloudResLoki;
                                    }
                                    arrayList.add(nLEImageCloudResType);
                                    resourceVector.LIZ(resource);
                                }
                            }
                        }
                    }
                    ResourceManager resourceManagerLIZIZ = this.this$0.LIZIZ();
                    this.label = 1;
                    obj = resourceManagerLIZIZ.LIZ(resourceVector, arrayList, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                C544310LGg c544310LGg = C544310LGg.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[loadTemplateResource:downloadTemplateResources] end ======> templateID = ");
                sb.append(this.$templateItem.getTemplateID());
                sb.append(", cost = ");
                sb.append(jCurrentTimeMillis);
                sb.append(", isBuildIn = ");
                sb.append(this.$isBuildIn);
                c544310LGg.LJIILIIL(StringBuilderCache.release(sb));
                String templateID = this.$templateItem.getTemplateID();
                if (templateID == null) {
                    templateID = "";
                }
                if (zBooleanValue) {
                    z = true;
                } else {
                    z = false;
                }
                MobHelper.LJIILL(jCurrentTimeMillis, templateID, this.this$0.LIZIZ().LIZ, z, this.$isBuildIn);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.pro4.ExternalImageTemplateService$downloadTemplateResources$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C544310LGg c544310LGg2 = C544310LGg.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[loadTemplateResource: downloadTemplateResources] failed, due to ");
                sb2.append(e.getMessage());
                sb2.append(", cost = ");
                sb2.append(System.currentTimeMillis() - this.$startTime);
                sb2.append(", isBuildIn = ");
                sb2.append(this.$isBuildIn);
                c544310LGg2.LJIILL(StringBuilderCache.release(sb2));
            }
            return Unit.INSTANCE;
        } finally {
            CancellableContinuation<Unit> cancellableContinuation = this.$cont;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuation.resumeWith(unit);
        }
    }
}
