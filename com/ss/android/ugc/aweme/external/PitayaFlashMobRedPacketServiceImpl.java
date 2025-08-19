package com.ss.android.ugc.aweme.external;

import X.C1G59;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketAction;
import com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PitayaFlashMobRedPacketServiceImpl implements IPitayaFlashMobRedPacketService {
    public static final Lazy<PitayaFlashMobRedPacketServiceImpl> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(126));
    public final MutableLiveData<String> LIZ = new MutableLiveData<>();
    public final List<IPitayaFlashMobRedPacketAction> LIZIZ = new ArrayList();
    public final List<IPitayaFlashMobRedPacketAction> LIZJ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final LiveData<String> getReceivedRedPacketAction() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void removeDeleteActionList() {
        ((ArrayList) this.LIZIZ).clear();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void removePrivacyActionList() {
        ((ArrayList) this.LIZJ).clear();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final boolean isWeakNetConnectionType() {
        if (TTNetInit.getEffectiveConnectionType() <= 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void registerDeleteActionCallback(IPitayaFlashMobRedPacketAction deleteAction) {
        Intrinsics.checkNotNullParameter(deleteAction, "deleteAction");
        ((ArrayList) this.LIZIZ).add(deleteAction);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void registerPrivacyActionCallback(IPitayaFlashMobRedPacketAction privacyAction) {
        Intrinsics.checkNotNullParameter(privacyAction, "privacyAction");
        ((ArrayList) this.LIZJ).add(privacyAction);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void setReceivedRedPacketAction(String str) {
        if (str == null) {
            return;
        }
        ToolsLogBusiness.PitayaFlashMob pitayaFlashMob = ToolsLogBusiness.PitayaFlashMob.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId:");
        sb.append(str);
        C1G59.LJIILJJIL(pitayaFlashMob, "XPitayaFlashMobRedPacketMethod setReceivedRedPacketAction", StringBuilderCache.release(sb));
        this.LIZ.postValue(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void handleDeleteActionCallBack(String awemeId, int i, String scene) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator<IPitayaFlashMobRedPacketAction> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onResult(awemeId, i, scene);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void handlePrivacyActionCallBack(String awemeId, int i, String scene) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator<IPitayaFlashMobRedPacketAction> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onResult(awemeId, i, scene);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public final void mobPitayaRedPacketJsbEvent(final boolean z, final int i, final String scene, final Integer num) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("pitaya_quick_flash_red_envelope_dap_dialog", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.external.PitayaFlashMobRedPacketServiceImpl.mobPitayaRedPacketJsbEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("action_type", i);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }
}
