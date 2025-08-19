package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C0GUJ;
import X.C0TMK;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC417850GJw;
import X.InterfaceC679710Qec;
import X.InterfaceC680210QfQ;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.IMSocialEffectReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.infini.im.ImNetWorkApi;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ImShootEditFlowControl implements IFlowControlService, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final String d;
    public final C680150QfK e;
    public final C680160QfL f;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMShootEditFlowControl";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    public final CreationData LIZ() {
        return (CreationData) this.e.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImShootEditFlowControl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImShootEditFlowControl.class, "imAIGCApi", "getImAIGCApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/IMAIGCTransferToAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LIZIZ(String str) {
        CreativeMonitorExperiment.LIZIZ(4, this.d, str);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0181  */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean processFlow(java.io.Serializable r27, final com.ss.android.ugc.aweme.services.composer.IFlowResultCallback r28) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.flow.ImShootEditFlowControl.processFlow(java.io.Serializable, com.ss.android.ugc.aweme.services.composer.IFlowResultCallback):boolean");
    }

    public ImShootEditFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        IMSocialEffectReportModel imRecordSocialEffectModel;
        Integer duetRole;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.d = "ImShootEditFlowControl";
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC417850GJw.class);
        if (((Number) ImVideoPublishExperimentWrapper.LIZIZ.getValue()).intValue() != 0) {
            InfiniIMShareModel imShareModel = LIZ().getImShareModel();
            imShareModel = imShareModel == null ? C0TMK.LIZ(LIZ()) : imShareModel;
            EditReportModel editReportModel = LIZ().getEditReportModel();
            if (editReportModel != null) {
                imRecordSocialEffectModel = editReportModel.getImRecordSocialEffectModel();
            } else {
                imRecordSocialEffectModel = null;
            }
            String strLIZ = C0GUJ.LIZ(LIZ());
            if (!TextUtils.isEmpty(strLIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im_media setEffectInfo imSocialEffectModel ");
                sb.append(imRecordSocialEffectModel);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("im_media setEffectInfo duetRole ");
                if (imRecordSocialEffectModel != null) {
                    duetRole = imRecordSocialEffectModel.getDuetRole();
                } else {
                    duetRole = null;
                }
                sb2.append(duetRole);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("im_media stickerId ");
                sb3.append(strLIZ);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb3));
                if (imShareModel != null && imShareModel.isSocialEffect() && imRecordSocialEffectModel != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("im_media doReport start stickerId ");
                    sb4.append(strLIZ);
                    CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb4));
                    String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
                    ((ImNetWorkApi) CreativeNetworkFactory.LIZ(strLIZIZ, ImNetWorkApi.class, 2105, null)).reportSocialEffectPlayed(strLIZ == null ? "" : strLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.02NU
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(BaseResponse baseResponse) {
                            boolean z;
                            BaseResponse response = baseResponse;
                            Intrinsics.checkNotNullParameter(response, "response");
                            if (response.status_code == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("im_media doReport isSuc ");
                            sb5.append(z);
                            CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb5));
                        }
                    });
                    return;
                }
                CreativeMonitorExperiment.LIZIZ(4, null, "im_media doReport no need to report");
            }
        }
    }
}
