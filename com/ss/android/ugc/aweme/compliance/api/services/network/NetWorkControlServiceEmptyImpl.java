package com.ss.android.ugc.aweme.compliance.api.services.network;

import X.C894903Uy;
import X.InterfaceC1291470jbS;
import android.content.Context;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetWorkControlServiceEmptyImpl implements INetWorkControlService {
    @Override // com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService
    public final void LIZIZ(Map<String, String> params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService
    public final LegoRequest LIZ() {
        return new LegoRequest() { // from class: com.ss.android.ugc.aweme.compliance.api.services.network.NetWorkControlServiceEmptyImpl$getFetchComplianceSettingRequest$1
            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoRequest.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoRequest.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoRequest.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return ResourceType.REMOTE_IO;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoRequest.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest
            public final void request(Context context, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ void run(Context context) {
                LegoRequest.CC.$default$run(this, context);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest
            public final RequestType type() {
                return RequestType.IDLE;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService
    public final InterfaceC1291470jbS LIZJ() {
        return new InterfaceC1291470jbS() { // from class: com.ss.android.ugc.aweme.compliance.api.services.network.NetWorkControlServiceEmptyImpl$getComplianceSettingsHandler$1
            @Override // X.InterfaceC1291470jbS
            public final void LJI(MutableRequest request, NetworkChain chain) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(chain, "chain");
            }

            @Override // X.InterfaceC1292220jcf
            public final String LJIIIIZZ() {
                return C894903Uy.LIZ(this);
            }
        };
    }
}
