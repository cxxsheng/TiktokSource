package com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi;

import X.AbstractC765740Tu5;
import X.C765720Tu3;
import X.C765730Tu4;
import X.InterfaceC766050Tua;
import android.app.Activity;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperience;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.PreviewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPublishMobData;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initViewConfig$3", f = "NaviScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class NaviScene$initViewConfig$3 extends SuspendLambda implements Function2<AbstractC765740Tu5, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NaviScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaviScene$initViewConfig$3(NaviScene naviScene, Continuation<? super NaviScene$initViewConfig$3> continuation) {
        super(2, continuation);
        this.this$0 = naviScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NaviScene$initViewConfig$3 naviScene$initViewConfig$3 = new NaviScene$initViewConfig$3(this.this$0, continuation);
        naviScene$initViewConfig$3.L$0 = obj;
        return naviScene$initViewConfig$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC765740Tu5 abstractC765740Tu5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC765740Tu5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CreationData creationData;
        InfiniPublishMobData publishMobData;
        InfiniCoverEditData infiniCoverEditData;
        CreationData creationData2;
        InfiniPublishMobData publishMobData2;
        InfiniCoverEditData infiniCoverEditData2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            if (Intrinsics.areEqual(obj2, C765720Tu3.LIZ)) {
                final NaviScene naviScene = this.this$0;
                final Activity activity = naviScene.getActivity();
                if (activity != null) {
                    naviScene.vw(0L);
                    final String strLIZIZ = NewCoverEditResUtils.LIZIZ(naviScene.LLJZIJLIL().LIZ);
                    naviScene.LLLII().lx().LJIILL(strLIZIZ, new InterfaceC766050Tua() { // from class: X.0Ttt
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
                        @Override // X.InterfaceC766050Tua
                        public final void LIZ(NleCoverEditExportModel nleCoverEditExportModel) {
                            AspectRatio previewRatio;
                            Intrinsics.checkNotNullParameter(nleCoverEditExportModel, "nleCoverEditExportModel");
                            NaviScene naviScene2 = naviScene;
                            naviScene2.z = nleCoverEditExportModel;
                            naviScene2.LLJJL();
                            NaviScene naviScene3 = naviScene;
                            String str = strLIZIZ;
                            Activity activity2 = activity;
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                CallResult callResult = callScope.getCallResult();
                                PreviewRatioConfig previewRatioConfig = (PreviewRatioConfig) naviScene3.LLLII().Yc().getValue();
                                if (previewRatioConfig != null) {
                                    previewRatio = previewRatioConfig.getPreviewRatio();
                                } else {
                                    previewRatio = null;
                                }
                                boolean z = previewRatio instanceof AspectRatio.Ratio3_4;
                                String text = naviScene3.LLJLLL().getPublishModel().getText();
                                if (text == null) {
                                    text = "";
                                }
                                String title = naviScene3.LLJLLL().getPublishModel().getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                C758380TiD.LJI(0, activity2, str, text, title, z);
                                callResult.value = Unit.INSTANCE;
                            }
                            callScope.getCallResult();
                        }

                        @Override // X.InterfaceC766050Tua
                        public final void onFail(int i, String message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            naviScene.LLJJL();
                        }
                    });
                }
            } else if (Intrinsics.areEqual(obj2, C765730Tu4.LIZ)) {
                this.this$0.LLLILZLLLI();
                ICoverEditData iCoverEditDataLLJLLL = this.this$0.LLJLLL();
                if ((iCoverEditDataLLJLLL instanceof InfiniCoverEditData) && (infiniCoverEditData2 = (InfiniCoverEditData) iCoverEditDataLLJLLL) != null) {
                    creationData = infiniCoverEditData2.getCreationData();
                } else {
                    creationData = null;
                }
                boolean zIsEditAwemeAfterPublishFromBottomBar = false;
                if (creationData != null && (publishMobData = creationData.getPublishMobData()) != null && publishMobData.isEditAwemeAfterPublishFromBottomBar()) {
                    NaviScene naviScene2 = this.this$0;
                    NleCoverEditExportModel nleCoverEditExportModel = naviScene2.z;
                    PreviewNleImageRender.y = true;
                    naviScene2.vw(0L);
                    if (nleCoverEditExportModel != null) {
                        ICoverEditData iCoverEditDataLLJLLL2 = naviScene2.LLJLLL();
                        if ((iCoverEditDataLLJLLL2 instanceof InfiniCoverEditData) && (infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJLLL2) != null && (creationData2 = infiniCoverEditData.getCreationData()) != null && (publishMobData2 = creationData2.getPublishMobData()) != null) {
                            zIsEditAwemeAfterPublishFromBottomBar = publishMobData2.isEditAwemeAfterPublishFromBottomBar();
                        }
                        if (CoverDiagnoseExperience.INSTANCE.enable() == 1 && zIsEditAwemeAfterPublishFromBottomBar) {
                            BuildersKt__Builders_commonKt.launch$default(naviScene2.v, null, null, new NaviScene$onPreviewCoverSave$1(naviScene2, nleCoverEditExportModel, null), 3, null);
                        }
                    }
                } else {
                    NaviScene naviScene3 = this.this$0;
                    NleCoverEditExportModel nleCoverEditExportModel2 = naviScene3.z;
                    if (nleCoverEditExportModel2 != null) {
                        naviScene3.LLLIIIIL(nleCoverEditExportModel2);
                        naviScene3.LLJLIL(false, null);
                    }
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
