package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC675770QVw;
import X.InterfaceC679710Qec;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Context;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.im.ImCompileHelper;
import com.ss.android.ugc.aweme.tools.infini.im.ui.ImMessageEditAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.ALambdaS135S0400000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS51S0500000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ImMessageEditFlowControl implements IFlowControlService, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final C680150QfK d;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMMessageEditFlowControl";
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

    public final CreationData LIZJ() {
        return (CreationData) this.d.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImMessageEditFlowControl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            ImMessageEditAction imMessageEditAction = new ImMessageEditAction();
            imMessageEditAction.LIZIZ(topActivity, new ALambdaS135S0400000_16(imMessageEditAction, this, serializable, callback, 3), new ALambdaS51S0500000_16(imMessageEditAction, topActivity, this, serializable, callback, 3));
            return true;
        }
        return true;
    }

    public final void LIZ(Serializable serializable, Function1<? super ImEditOutData, Unit> function1) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS847S0100000_16(LIZJ(), 1024));
        InfiniPackData infiniPackDataLIZ = null;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.b.LJIILIIL(null, InfiniWindowsPreviewApi.class);
        if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null) {
            infiniPackDataLIZ = interfaceC741680SwNR5.LIZ(false);
        }
        Intrinsics.checkNotNull(infiniPackDataLIZ);
        ImCompileHelper.LIZ(this.a, this.b, this.c, infiniPackDataLIZ, serializable, LIZJ(), "ImMessageEditFlowControl.CallbackTAG", infiniWindowsPreviewApi.r5(), false, new ALambdaS489S0200000_16((Function1) function1, (Function1<? super ImEditOutData, Unit>) this, (ImMessageEditFlowControl) 368));
    }

    public ImMessageEditFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    public final void LIZIZ(ImEditOutData imEditOutData, List<String> list, IFlowResultCallback iFlowResultCallback) {
        PublishNoLandingStack publishNoLandingStack;
        if (imEditOutData != null) {
            MapModeKtxKt.runOnUiThread(this, 200L, new ALambdaS107S1000000_9("已发送", 9));
            for (String str : list) {
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doSendAndFinish conv ");
                sb.append(str);
                log.d("ch.kb", StringBuilderCache.release(sb));
                imEditOutData.setConversationId(str);
                IMProxy.get().getShootPublishShare().LJIIIIZZ(imEditOutData);
                IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, LIZJ().getEditReportModel().getShootWay(), FlowPage.EDITOR, "IMMessageEditFlowControl", true, 0, new ImEditFlowResult(imEditOutData, false), null, 64, null);
                ((InterfaceC675770QVw) ServiceManager.get().getService(InterfaceC675770QVw.class)).LIZ(LIZJ(), this.a);
            }
            FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
            if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(437));
                return;
            }
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 200L, new ALambdaS107S1000000_9("处理失败，请重试", 9));
    }
}
