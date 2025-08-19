package com.bytedance.android.monitorV2.event;

import X.C1GWM;
import X.C1GWS;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.executor.HybridMonitorSingleExecutor;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.listener.IHybridEventListener;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class HybridEvent {
    public String LIZ;
    public final Lazy LIZIZ;
    public String LIZJ;
    public final State LIZLLL;
    public final Map<String, Object> LJ;
    public NativeCommon LJFF;
    public JSONObject LJI;
    public ContainerBase LJII;
    public final TransferTarget LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Map<String, Object> LJIILIIL;
    public final C1GWS LJIILJJIL;

    public enum EventPhase {
        EVENT_CREATE,
        EVENT_TERMINATED,
        SAMPLE_THROW,
        EVENT_UPLOAD,
        EVENT_UPDATED
    }

    public enum TerminateType {
        SWITCH_OFF,
        PARAM_EXCEPTION,
        CATCH_EXCEPTION,
        EVENT_REPEATED,
        INVALID_CASE,
        HOST_VIEW_DESTROYED,
        BLOCK_LIST
    }

    /* loaded from: classes33.dex */
    public enum TransferTarget {
        Slardar,
        Tea,
        Both
    }

    public static final class State {
        public EventPhase LIZ;
        public TerminateType LIZIZ;

        public final EventPhase getEventPhase() {
            return this.LIZ;
        }

        public final TerminateType getTerminateType() {
            return this.LIZIZ;
        }
    }

    public final String getEventType() {
        return this.LIZ;
    }

    public final Map<String, Object> getExtra() {
        return this.LJIILIIL;
    }

    public final NativeCommon getNativeBase() {
        return this.LJFF;
    }

    public final State getState() {
        return this.LIZLLL;
    }

    public final TransferTarget getTransferTarget() {
        return this.LJIIIIZZ;
    }

    public final UUID getEventId() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-eventId>(...)");
        return (UUID) value;
    }

    public final void LIZIZ() {
        if (!Switches.eventStream.isEnabled()) {
            return;
        }
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS882S0100000_51(this, 146));
    }

    public final void LIZJ() {
        if (!Switches.eventStream.isEnabled()) {
            return;
        }
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS882S0100000_51(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    public final void LIZLLL() {
        if (!Switches.eventStream.isEnabled()) {
            return;
        }
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS882S0100000_51(this, 149));
    }

    public final void LJ() {
        if (!Switches.eventStream.isEnabled()) {
            return;
        }
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS882S0100000_51(this, 150));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridEvent(eventType='");
        sb.append(this.LIZ);
        sb.append("', eventId=");
        sb.append(getEventId());
        sb.append(", state=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LIZ() {
        /*
            r4 = this;
            com.bytedance.android.monitorV2.entity.ContainerBase r0 = r4.LJII
            if (r0 == 0) goto L43
            org.json.JSONObject r1 = r0.toJsonObject()
        L8:
            java.lang.String r0 = "schema"
            java.lang.String r3 = com.bytedance.android.monitorV2.util.JsonUtils.safeOptStr(r1, r0)
            boolean r0 = r4 instanceof com.bytedance.android.monitorV2.event.CommonEvent
            if (r0 == 0) goto L26
            com.bytedance.android.monitorV2.entity.NativeCommon r0 = r4.LJFF
            java.lang.String r2 = r0.url
            if (r2 == 0) goto L40
        L18:
            r0 = 2
            java.lang.String[] r1 = new java.lang.String[r0]
            r0 = 0
            r1[r0] = r2
            r0 = 1
            r1[r0] = r3
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r1)
            return r0
        L26:
            boolean r0 = r4 instanceof com.bytedance.android.monitorV2.event.CustomEvent
            if (r0 == 0) goto L40
            r1 = r4
            com.bytedance.android.monitorV2.event.CustomEvent r1 = (com.bytedance.android.monitorV2.event.CustomEvent) r1
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L40
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r2 = r0.getUrl()
            goto L18
        L40:
            java.lang.String r2 = ""
            goto L18
        L43:
            r1 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.event.HybridEvent.LIZ():java.util.List");
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJJI = str;
    }

    public final void LJII(NativeCommon nativeCommon) {
        Intrinsics.checkNotNullParameter(nativeCommon, "<set-?>");
        this.LJFF = nativeCommon;
    }

    public final void onEventTerminated(TerminateType msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZLLL.LIZIZ = msg;
        if (!Switches.eventStream.isEnabled()) {
            return;
        }
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS882S0100000_51(this, 148));
    }

    public HybridEvent(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(14));
        this.LIZLLL = new State();
        this.LJ = new LinkedHashMap();
        this.LJFF = new NativeCommon();
        this.LJIIIIZZ = TransferTarget.Slardar;
        String DEFAULT = BidInfo.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.LJIIJJI = DEFAULT;
        this.LJIIL = "default_bid";
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        this.LJIILJJIL = new C1GWS();
    }

    public final void LJFF(String key, Object obj) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (this.LJIILIIL == null) {
                this.LJIILIIL = new LinkedHashMap();
            }
            Map<String, Object> map = this.LJIILIIL;
            Intrinsics.checkNotNull(map);
            map.put(key, obj);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ev.hyb47", "puex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionUtil.handleException(thM1869exceptionOrNullimpl);
        }
    }

    public final void LJIIIIZZ(boolean z, TerminateType reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Event terminated, type = ");
            sb.append(reason.name());
            MonitorLog.w("HBMonitorSDK_V2", StringBuilderCache.release(sb));
            onEventTerminated(reason);
        }
    }
}
