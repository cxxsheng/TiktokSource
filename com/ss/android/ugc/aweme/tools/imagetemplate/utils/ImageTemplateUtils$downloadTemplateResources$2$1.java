package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import X.C0LBQ;
import X.C0U52;
import X.C2325508x8;
import X.C515570K3s;
import X.C544310LGg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.imagetemplate.ResourceItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$downloadTemplateResources$2$1", f = "ImageTemplateUtils.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImageTemplateUtils$downloadTemplateResources$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $cont;
    public final /* synthetic */ boolean $isBuildIn;
    public final /* synthetic */ ResourceManager $mResourceManager;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ C0U52 $template;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageTemplateUtils$downloadTemplateResources$2$1(boolean z, C0U52 c0u52, ResourceManager resourceManager, long j, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super ImageTemplateUtils$downloadTemplateResources$2$1> continuation) {
        super(2, continuation);
        this.$isBuildIn = z;
        this.$template = c0u52;
        this.$mResourceManager = resourceManager;
        this.$startTime = j;
        this.$cont = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageTemplateUtils$downloadTemplateResources$2$1(this.$isBuildIn, this.$template, this.$mResourceManager, this.$startTime, this.$cont, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        C515570K3s c515570K3sLIZ;
        List<ResourceItem> listLIZ;
        boolean z;
        boolean z2;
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
                    C0LBQ c0lbq = (C0LBQ) C2325508x8.LIZIZ().fromJson(this.$template.LIZIZ(), C0LBQ.class);
                    if (c0lbq != null && (c515570K3sLIZ = c0lbq.LIZ()) != null && (listLIZ = c515570K3sLIZ.LIZ()) != null) {
                        boolean z3 = this.$isBuildIn;
                        for (ResourceItem resourceItem : listLIZ) {
                            if (resourceItem.isBuildin() == i && resourceItem.getType() != null && resourceItem.getId() != null && !CollectionsKt___CollectionsKt.contains(hashSet, resourceItem.getId())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("current resource id = ");
                                sb.append(resourceItem.getId());
                                sb.append(", embed = ");
                                sb.append(resourceItem.getEmbed());
                                sb.append(", isBuildIn = ");
                                if (z3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                StringBuilderCache.release(sb);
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
                                String id = resourceItem.getId();
                                Intrinsics.checkNotNull(id);
                                hashSet.add(id);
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
                    ResourceManager resourceManager = this.$mResourceManager;
                    this.label = 1;
                    obj = resourceManager.LIZ(resourceVector, arrayList, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                ImageTemplateUtils imageTemplateUtils2 = ImageTemplateUtils.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[loadTemplateResource:downloadTemplateResources] end ======> mediaId = ");
                sb2.append(this.$template.LIZLLL());
                sb2.append(", cost = ");
                sb2.append(jCurrentTimeMillis);
                sb2.append(", isBuildIn = ");
                sb2.append(this.$isBuildIn);
                String strRelease = StringBuilderCache.release(sb2);
                imageTemplateUtils2.getClass();
                ImageTemplateUtils.LJI(strRelease);
                if (!this.$isBuildIn) {
                    ImageTemplateUtils.LIZIZ.getClass();
                }
                String strValueOf = String.valueOf(this.$template.LIZLLL());
                if (zBooleanValue) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                MobHelper.LJIILL(jCurrentTimeMillis, strValueOf, this.$mResourceManager.LIZ, z2, this.$isBuildIn);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.ImageTemplateUtils$downloadTemplateResources$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C544310LGg c544310LGg = C544310LGg.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[loadTemplateResource: downloadTemplateResources] failed, due to ");
                sb3.append(e.getMessage());
                sb3.append(", isBuildIn = ");
                sb3.append(this.$isBuildIn);
                c544310LGg.LJIILJJIL(StringBuilderCache.release(sb3));
                if (this.$cont.isActive()) {
                }
            }
            if (this.$cont.isActive()) {
                CancellableContinuation<Unit> cancellableContinuation = this.$cont;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (this.$cont.isActive()) {
                CancellableContinuation<Unit> cancellableContinuation2 = this.$cont;
                Unit unit2 = Unit.INSTANCE;
                Result.m1866constructorimpl(unit2);
                cancellableContinuation2.resumeWith(unit2);
            }
            throw th;
        }
    }
}
