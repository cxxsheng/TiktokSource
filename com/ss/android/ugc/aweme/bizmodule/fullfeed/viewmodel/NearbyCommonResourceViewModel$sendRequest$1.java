package com.ss.android.ugc.aweme.bizmodule.fullfeed.viewmodel;

import X.C09I5;
import X.C09I9;
import X.C1002590c5W;
import X.C2401111IsM;
import X.C547560LSt;
import X.C976770bPs;
import X.C979750bUg;
import X.C979900bUv;
import X.C979930bUy;
import X.C979950bV0;
import X.C979980bV3;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceApi;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceResponse;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.fullfeed.viewmodel.NearbyCommonResourceViewModel$sendRequest$1", f = "NearbyCommonResourceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyCommonResourceViewModel$sendRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $customParam;
    public final /* synthetic */ NearbyPageType $pageType;
    public final /* synthetic */ C979900bUv $requestParam;
    public int label;
    public final /* synthetic */ NearbyCommonResourceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyCommonResourceViewModel$sendRequest$1(NearbyCommonResourceViewModel nearbyCommonResourceViewModel, NearbyPageType nearbyPageType, C979900bUv c979900bUv, Map<String, String> map, Continuation<? super NearbyCommonResourceViewModel$sendRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyCommonResourceViewModel;
        this.$pageType = nearbyPageType;
        this.$requestParam = c979900bUv;
        this.$customParam = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyCommonResourceViewModel$sendRequest$1(this.this$0, this.$pageType, this.$requestParam, this.$customParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numValueOf;
        CommonDataStruct commonData;
        Integer loadType;
        CommonDataStruct commonData2;
        String rawExposeData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C979980bV3 c979980bV3 = this.this$0.c;
            NearbyPageType pageType = this.$pageType;
            C979900bUv requestParam = this.$requestParam;
            Map<String, String> customParam = this.$customParam;
            c979980bV3.getClass();
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            Intrinsics.checkNotNullParameter(requestParam, "requestParam");
            Intrinsics.checkNotNullParameter(customParam, "customParam");
            C979930bUy c979930bUy = requestParam.LIZJ;
            C979950bV0 c979950bV0 = requestParam.LIZLLL;
            boolean z = requestParam.LIZ;
            String str = c979930bUy.LIZ;
            int i = c979930bUy.LIZIZ;
            String str2 = c979930bUy.LIZJ;
            String str3 = c979930bUy.LIZLLL;
            int i2 = c979930bUy.LJ;
            int i3 = c979950bV0.LIZIZ;
            String strLJFF = C547560LSt.LJFF(c979950bV0.LIZJ);
            NearbyFeedStyle nearbyFeedStyleLJFF = C1002590c5W.LIZIZ(pageType).LJFF();
            if (nearbyFeedStyleLJFF != null) {
                numValueOf = Integer.valueOf(nearbyFeedStyleLJFF.ordinal());
            } else {
                numValueOf = null;
            }
            int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
            Map<String, NearbyPageType> map = C979750bUg.LIZ;
            int serverCode = pageType.getServerCode();
            boolean zZ7 = C2401111IsM.LIZIZ.z7();
            String str4 = c979950bV0.LIZLLL;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            String str6 = c979950bV0.LIZ;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = requestParam.LJ;
            if (str7 != null) {
                str5 = str7;
            }
            GsonUtil.LIZ.getClass();
            C09I5<CommonResourceResponse> c09i5LIZIZ = CommonResourceApi.LIZ.LIZIZ(new C976770bPs(str, i, str2, str3, i2, i3, strLJFF, iLIZIZ, serverCode, zZ7, z, str4, str6, str5, GsonUtil.LIZIZ(customParam), null, null, ""));
            CommonResourceDataStruct commonResourceDataStruct = new CommonResourceDataStruct(false, null, null, null, null, null, null, null, null);
            if (c09i5LIZIZ instanceof C09I9) {
                C09I9 c09i9 = (C09I9) c09i5LIZIZ;
                commonResourceDataStruct = new CommonResourceDataStruct(true, ((CommonResourceResponse) c09i9.LIZIZ).getPopupList(), ((CommonResourceResponse) c09i9.LIZIZ).getBannerList(), ((CommonResourceResponse) c09i9.LIZIZ).getTabGuide(), ((CommonResourceResponse) c09i9.LIZIZ).getPendantThroughPopUpList(), null, null, null, null);
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            List<ClickThroughDialogDataStruct> throughPopUpListData = commonResourceDataStruct.getThroughPopUpListData();
            if (throughPopUpListData != null) {
                NearbyCommonResourceViewModel nearbyCommonResourceViewModel = this.this$0;
                for (ClickThroughDialogDataStruct clickThroughDialogDataStruct : throughPopUpListData) {
                    if (clickThroughDialogDataStruct != null && (commonData = clickThroughDialogDataStruct.getCommonData()) != null && (loadType = commonData.getLoadType()) != null && loadType.intValue() == 1 && (commonData2 = clickThroughDialogDataStruct.getCommonData()) != null && (rawExposeData = commonData2.getRawExposeData()) != null) {
                        nearbyCommonResourceViewModel.a.postValue(com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(rawExposeData, NearbyPendantStruct.class));
                        booleanRef.element = true;
                    }
                }
            }
            if (!booleanRef.element) {
                this.this$0.a.postValue(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
