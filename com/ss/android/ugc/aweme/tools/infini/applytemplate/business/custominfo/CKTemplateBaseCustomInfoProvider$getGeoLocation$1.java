package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534620KrB;
import X.C534930Krg;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.ss.android.ugc.aweme.property.EnableGenericTemplatePhotoCustomInfo;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider;
import java.util.Locale;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider$getGeoLocation$1", f = "CKTemplateBaseCustomInfoProvider.kt", i = {}, l = {130, 134, 136, 140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateBaseCustomInfoProvider$getGeoLocation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C534620KrB>, Object> {
    public final /* synthetic */ NPCustomSlotInfo $customSlotInfo;
    public int label;
    public final /* synthetic */ CKTemplateBaseCustomInfoProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateBaseCustomInfoProvider$getGeoLocation$1(CKTemplateBaseCustomInfoProvider cKTemplateBaseCustomInfoProvider, NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super CKTemplateBaseCustomInfoProvider$getGeoLocation$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateBaseCustomInfoProvider;
        this.$customSlotInfo = nPCustomSlotInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKTemplateBaseCustomInfoProvider$getGeoLocation$1(this.this$0, this.$customSlotInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C534620KrB> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ResultKt.throwOnFailure(obj);
                            return ((CKTemplateBaseCustomInfoProvider.LocationNetworkApi.LocationResponse) obj).b.getValue();
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) obj).g.getValue();
                }
                ResultKt.throwOnFailure(obj);
                return ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) obj).g.getValue();
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Deferred<Pair<double[], Boolean>> deferredLIZJ = this.this$0.LIZJ(this.$customSlotInfo);
            this.label = 1;
            obj = deferredLIZJ.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        double[] dArr = (double[]) pair.getFirst();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        if (((Boolean) EnableGenericTemplatePhotoCustomInfo.LIZ.getValue()).booleanValue()) {
            if (zBooleanValue) {
                double d = dArr[0];
                double d2 = dArr[1];
                CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LIZ.getClass();
                CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi value = CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.Companion.LIZIZ.getValue();
                C534930Krg c534930Krg = new C534930Krg(Boxing.boxDouble(d2), Boxing.boxDouble(d), null);
                this.label = 2;
                obj = value.getLocationInfo(c534930Krg, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) obj).g.getValue();
            }
            CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LIZ.getClass();
            CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi value2 = CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.Companion.LIZIZ.getValue();
            C534930Krg c534930Krg2 = new C534930Krg(null, null, CollectionsKt__CollectionsJVMKt.listOf("srv_location"));
            this.label = 3;
            obj = value2.getLocationInfo(c534930Krg2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) obj).g.getValue();
        }
        double d3 = dArr[0];
        double d4 = dArr[1];
        CKTemplateBaseCustomInfoProvider.LocationNetworkApi.LIZ.getClass();
        CKTemplateBaseCustomInfoProvider.LocationNetworkApi value3 = CKTemplateBaseCustomInfoProvider.LocationNetworkApi.Companion.LIZIZ.getValue();
        this.label = 4;
        obj = value3.getLocationInfo(d4, d3, 2, 1, Locale.CHINA.toLanguageTag(), this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return ((CKTemplateBaseCustomInfoProvider.LocationNetworkApi.LocationResponse) obj).b.getValue();
    }
}
