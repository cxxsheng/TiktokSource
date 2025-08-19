package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC679710Qec;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.im.ImCompileHelper;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ImAlbumEditFlowControl implements IFlowControlService, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final C680150QfK d;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMAlbumEditFlowControl";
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
        return (CreationData) this.d.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImAlbumEditFlowControl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        InfiniPackData infiniPackDataLIZ;
        PublishNoLandingStack publishNoLandingStack;
        InterfaceC741680SwN interfaceC741680SwNR5;
        Intrinsics.checkNotNullParameter(callback, "callback");
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.b.LJIILIIL(null, InfiniWindowsPreviewApi.class);
        if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null) {
            infiniPackDataLIZ = interfaceC741680SwNR5.LIZ(false);
        } else {
            infiniPackDataLIZ = null;
        }
        Intrinsics.checkNotNull(infiniPackDataLIZ);
        boolean hasEdited = infiniPackDataLIZ.getEditedData().getHasEdited();
        InterfaceC741680SwN interfaceC741680SwNR52 = infiniWindowsPreviewApi.r5();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasEdited ");
        sb.append(hasEdited);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        if (hasEdited) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS847S0100000_16(LIZ(), 1023));
            ImCompileHelper.LIZ(this.a, this.b, this.c, infiniPackDataLIZ, serializable, LIZ(), "ImAlbumEditFlowControl.CallbackTAG", interfaceC741680SwNR52, false, new ALambdaS489S0200000_16(callback, this, 367));
            return true;
        }
        String shootWay = LIZ().getEditReportModel().getShootWay();
        FlowPage flowPage = FlowPage.EDITOR;
        ImEditOutData imEditOutData = new ImEditOutData();
        imEditOutData.setEdit(false);
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "IMAlbumEditFlowControl", true, 0, new ImEditFlowResult(imEditOutData, false), null, 64, null);
        FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(436));
        }
        ImShootEditFlowControlKt.LIZ("ImAlbumEditFlowControl.CallbackTAG");
        return true;
    }

    public ImAlbumEditFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
