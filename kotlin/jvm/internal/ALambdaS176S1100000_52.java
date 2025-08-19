package kotlin.jvm.internal;

import X.C0RJL;
import X.C1F6D;
import X.C2377451HvI;
import X.C2377481HvL;
import X.C359601Lb;
import X.C941030aUE;
import X.C958790aws;
import android.view.View;
import com.bytedance.android.ad.sdk.impl.ADALogDepend;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.presenter.BlockWordFlowPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.salamander.anniex.SLEventType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI;
import com.ss.android.ugc.aweme.sticker.text.DefaultTextStickerInputMobListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS176S1100000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        String splitMsg = (String) obj;
        Intrinsics.checkNotNullParameter(splitMsg, "splitMsg");
        ALog.LogInstance logInstance = (ALog.LogInstance) ((ADALogDepend) aLambdaS176S1100000_52.l1).LIZ.getValue();
        if (logInstance != null) {
            logInstance.d(aLambdaS176S1100000_52.s0, splitMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        String splitMsg = (String) obj;
        Intrinsics.checkNotNullParameter(splitMsg, "splitMsg");
        ALog.LogInstance logInstance = (ALog.LogInstance) ((ADALogDepend) aLambdaS176S1100000_52.l1).LIZ.getValue();
        if (logInstance != null) {
            logInstance.e(aLambdaS176S1100000_52.s0, splitMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS176S1100000_52.l1);
        creativeMobEvent.appendParam("tab_name", aLambdaS176S1100000_52.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseIncentiveInviteCellUI baseIncentiveInviteCellUI = (BaseIncentiveInviteCellUI) aLambdaS176S1100000_52.l1;
        String str = aLambdaS176S1100000_52.s0;
        if (str == null) {
            str = "";
        }
        baseIncentiveInviteCellUI.onSubTitleClick(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseIncentiveInviteCellUI baseIncentiveInviteCellUI = (BaseIncentiveInviteCellUI) aLambdaS176S1100000_52.l1;
        String str = aLambdaS176S1100000_52.s0;
        if (str == null) {
            str = "";
        }
        baseIncentiveInviteCellUI.onSubTitleClick(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        String splitMsg = (String) obj;
        Intrinsics.checkNotNullParameter(splitMsg, "splitMsg");
        ALog.LogInstance logInstance = (ALog.LogInstance) ((ADALogDepend) aLambdaS176S1100000_52.l1).LIZ.getValue();
        if (logInstance != null) {
            logInstance.i(aLambdaS176S1100000_52.s0, splitMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        String splitMsg = (String) obj;
        Intrinsics.checkNotNullParameter(splitMsg, "splitMsg");
        ALog.LogInstance logInstance = (ALog.LogInstance) ((ADALogDepend) aLambdaS176S1100000_52.l1).LIZ.getValue();
        if (logInstance != null) {
            logInstance.LIZJ(aLambdaS176S1100000_52.s0, splitMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        String splitMsg = (String) obj;
        Intrinsics.checkNotNullParameter(splitMsg, "splitMsg");
        ALog.LogInstance logInstance = (ALog.LogInstance) ((ADALogDepend) aLambdaS176S1100000_52.l1).LIZ.getValue();
        if (logInstance != null) {
            logInstance.w(aLambdaS176S1100000_52.s0, splitMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS176S1100000_52.l1);
        creativeMobEvent.appendParam("to_status", aLambdaS176S1100000_52.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS176S1100000_52.l1);
        creativeMobEvent.appendParam("tab_name", aLambdaS176S1100000_52.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS176S1100000_52.l1);
        creativeMobEvent.appendParam("tab_name", aLambdaS176S1100000_52.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS176S1100000_52.l1;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        eventMapBuilderLIZ.appendParam("to_status", aLambdaS176S1100000_52.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS176S1100000_52.l1;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS176S1100000_52.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS176S1100000_52.l1;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS176S1100000_52.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS176S1100000_52.l1;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        eventMapBuilderLIZ.appendParam("paragraph_style", aLambdaS176S1100000_52.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        Integer numLIZ;
        C359601Lb c359601Lb = (C359601Lb) ((C941030aUE) obj).data;
        if (c359601Lb != null && (numLIZ = c359601Lb.LIZ()) != null) {
            String str = aLambdaS176S1100000_52.s0;
            BlockWordFlowPresenter blockWordFlowPresenter = (BlockWordFlowPresenter) aLambdaS176S1100000_52.l1;
            int iIntValue = numLIZ.intValue();
            C958790aws c958790aws = new C958790aws(iIntValue, str);
            blockWordFlowPresenter.LJFF.put(Integer.valueOf(iIntValue), c958790aws);
            blockWordFlowPresenter.LIZ.LIZLLL(c958790aws);
            blockWordFlowPresenter.LIZ.LIZ(blockWordFlowPresenter.LJFF.size(), blockWordFlowPresenter.LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS176S1100000_52 aLambdaS176S1100000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        if (!C2377451HvI.LIZIZ()) {
            SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS176S1100000_52.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collectPerformanceFromJSSDK: performanceAndE2ESwitch is disabled. session_id:");
            sb.append(((SLAnnieXMonitor) aLambdaS176S1100000_52.l1).LIZ.LJ);
            String strRelease = StringBuilderCache.release(sb);
            sLAnnieXMonitor.getClass();
            SLAnnieXMonitor.LJIIIIZZ(strRelease);
            return null;
        }
        if (!C2377451HvI.LIZ(SLEventType.PERFORMANCE, ((SLAnnieXMonitor) aLambdaS176S1100000_52.l1).LIZLLL)) {
            SLAnnieXMonitor sLAnnieXMonitor2 = (SLAnnieXMonitor) aLambdaS176S1100000_52.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("collectPerformanceFromJSSDK: monitor is disabled. session_id:");
            sb2.append(((SLAnnieXMonitor) aLambdaS176S1100000_52.l1).LIZ.LJ);
            String strRelease2 = StringBuilderCache.release(sb2);
            sLAnnieXMonitor2.getClass();
            SLAnnieXMonitor.LJIIIIZZ(strRelease2);
            return null;
        }
        JSONObject jSONObjectLJ = C1F6D.LJ(aLambdaS176S1100000_52.s0);
        C2377481HvL c2377481HvL = new C2377481HvL();
        JSONObject jSONObjectLJII = C1F6D.LJII(jSONObjectLJ, "metrics");
        if (jSONObjectLJII != null) {
            c2377481HvL.LIZ = C1F6D.LIZIZ(jSONObjectLJII);
        }
        c2377481HvL.LIZIZ = C1F6D.LJII(jSONObjectLJ, "timing");
        c2377481HvL.LIZJ = C1F6D.LJII(jSONObjectLJ, "navigation_timing");
        ((SLAnnieXMonitor) aLambdaS176S1100000_52.l1).LJIIJJI(c2377481HvL);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S1100000_52(String str, BlockWordFlowPresenter blockWordFlowPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = blockWordFlowPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS176S1100000_52(BaseIncentiveInviteCellUI baseIncentiveInviteCellUI, BaseIncentiveInviteCellUI<S> baseIncentiveInviteCellUI2, String str) {
        super(1);
        this.$t = str;
        this.l1 = baseIncentiveInviteCellUI;
        this.s0 = baseIncentiveInviteCellUI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S1100000_52(ECommerceTrackData eCommerceTrackData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCommerceTrackData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S1100000_52(ADALogDepend aDALogDepend, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aDALogDepend;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S1100000_52(SLAnnieXMonitor sLAnnieXMonitor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = sLAnnieXMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S1100000_52(DefaultTextStickerInputMobListener defaultTextStickerInputMobListener, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultTextStickerInputMobListener;
        this.s0 = str;
    }
}
