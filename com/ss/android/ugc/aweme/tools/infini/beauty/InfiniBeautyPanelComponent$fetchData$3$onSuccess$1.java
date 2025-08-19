package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1391630mD0;
import X.C1391640mD1;
import X.C698360RKt;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.ugc.aweme.creative.EditBeautyModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent$fetchData$3$onSuccess$1", f = "InfiniBeautyPanelApiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InfiniBeautyPanelComponent$fetchData$3$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C698360RKt $data;
    public final /* synthetic */ long $fetchStartTime;
    public int label;
    public final /* synthetic */ InfiniBeautyPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBeautyPanelComponent$fetchData$3$onSuccess$1(InfiniBeautyPanelComponent infiniBeautyPanelComponent, C698360RKt c698360RKt, long j, Continuation<? super InfiniBeautyPanelComponent$fetchData$3$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniBeautyPanelComponent;
        this.$data = c698360RKt;
        this.$fetchStartTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniBeautyPanelComponent$fetchData$3$onSuccess$1(this.this$0, this.$data, this.$fetchStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InfiniBeautyPanelComponent infiniBeautyPanelComponent = this.this$0;
            C698360RKt c698360RKt = this.$data;
            infiniBeautyPanelComponent.t0().LIZLLL(c698360RKt);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) C1391630mD0.LIZJ(c698360RKt)).iterator();
            while (it.hasNext()) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
                arrayList.add(c1391640mD1.LIZ.getName());
                arrayList2.add(Integer.valueOf(c1391640mD1.LJ.LJII.LIZIZ));
            }
            if (infiniBeautyPanelComponent.getCreationData().getEditBeautyModel().getEditBeautySegmentInfo() == null) {
                EditBeautyModel editBeautyModel = infiniBeautyPanelComponent.getCreationData().getEditBeautyModel();
                EditBeautifySegmentInfo editBeautifySegmentInfo = new EditBeautifySegmentInfo("", "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), "", "", "", "", "", "", false);
                editBeautifySegmentInfo.setEditBeautifyName(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
                editBeautifySegmentInfo.setEditBeautifyValue(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2));
                editBeautyModel.setEditBeautySegmentInfo(editBeautifySegmentInfo);
            } else {
                EditBeautifySegmentInfo editBeautySegmentInfo = infiniBeautyPanelComponent.getCreationData().getEditBeautyModel().getEditBeautySegmentInfo();
                if (editBeautySegmentInfo != null) {
                    editBeautySegmentInfo.setEditBeautifyName(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
                }
                EditBeautifySegmentInfo editBeautySegmentInfo2 = infiniBeautyPanelComponent.getCreationData().getEditBeautyModel().getEditBeautySegmentInfo();
                if (editBeautySegmentInfo2 != null) {
                    editBeautySegmentInfo2.setEditBeautifyValue(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2));
                }
            }
            infiniBeautyPanelComponent.t0().LIZIZ(new ALambdaS900S0100000_16(infiniBeautyPanelComponent, 1001));
            InfiniBeautyPanelComponent infiniBeautyPanelComponent2 = this.this$0;
            infiniBeautyPanelComponent2.f13188m = FetchDataState.FETCH_SUCCESS;
            InfiniBeautyMobHelper.LJI(infiniBeautyPanelComponent2.getCreationData(), System.currentTimeMillis() - this.$fetchStartTime);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
