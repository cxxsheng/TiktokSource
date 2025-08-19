package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C0QW1;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC679710Qec;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.comment.ICommentInfiniService;
import com.ss.android.ugc.aweme.services.comment.IProgressLoading;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentEditFlowResult;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.ugc.aweme.CommentEditOutData;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CommentPreviewEditFlowControl implements IFlowControlService, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final C680150QfK d;
    public IProgressLoading e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "CommentPreviewEditFlowControl";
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommentPreviewEditFlowControl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData infiniPackDataLIZ;
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IProgressLoading iProgressLoadingCreateProgressLoading = null;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.b.LJIILIIL(null, InfiniWindowsPreviewApi.class);
        if (infiniWindowsPreviewApi == null || (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) == null || (infiniPackDataLIZ = interfaceC741680SwNR5.LIZ(false)) == null) {
            return false;
        }
        boolean hasEdited = infiniPackDataLIZ.getEditedData().getHasEdited();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasEdited ");
        sb.append(hasEdited);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        if (hasEdited) {
            ICommentInfiniService iCommentInfiniService = (ICommentInfiniService) ServiceManager.get().getService(ICommentInfiniService.class);
            if (iCommentInfiniService != null) {
                iProgressLoadingCreateProgressLoading = iCommentInfiniService.createProgressLoading();
            }
            this.e = iProgressLoadingCreateProgressLoading;
            if (iProgressLoadingCreateProgressLoading != null) {
                iProgressLoadingCreateProgressLoading.show();
            }
            C0QW1.LIZ(this.a, this.b, this.c, infiniPackDataLIZ, serializable, (CreationData) this.d.getValue(this, f[0]), new ALambdaS489S0200000_16(callback, this, 363));
        } else {
            String shootWay = ((BaseShortVideoContext) this.d.getValue(this, f[0])).getEditReportModel().getShootWay();
            FlowPage flowPage = FlowPage.EDITOR;
            CommentEditOutData commentEditOutData = new CommentEditOutData();
            commentEditOutData.setHasEdited(false);
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "CommentPreviewEditFlowControl", true, 0, new CommentEditFlowResult(commentEditOutData, false), null, 64, null);
            FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
            if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(428));
                return true;
            }
        }
        return true;
    }

    public CommentPreviewEditFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
