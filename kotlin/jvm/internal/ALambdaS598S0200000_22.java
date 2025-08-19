package kotlin.jvm.internal;

import X.C0ZXV;
import X.C0ZYG;
import X.C947860afF;
import X.C947920afL;
import X.C948300afx;
import X.C948390ag6;
import X.C948400ag7;
import X.C948730age;
import X.C948920agx;
import X.C949120ahH;
import X.InterfaceC500170Jci;
import X.InterfaceC948580agP;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.dynamic.ComponentsTabTabKt;
import com.bytedance.android.dynamic.PUSH_STATUS;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.imagerecognition.util.ImageRecognitionUtil;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.PlayerStateMachine;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.ExposureEvent;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS598S0200000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS598S0200000_22(C948730age c948730age, InterfaceC948580agP interfaceC948580agP, int i) {
        super(2);
        this.$t = i;
        this.l0 = c948730age;
        this.l1 = interfaceC948580agP;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(Function0 function0, Function0<? extends TabItemKey> function02, Function1<? super C948390ag6, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(List list, List<View> list2, List<HSImageView> list3) {
        super(2);
        this.$t = list3;
        this.l1 = list;
        this.l0 = list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        HSImageView giftView = (HSImageView) obj;
        Intrinsics.checkNotNullParameter(giftView, "giftView");
        giftView.setAlpha(0.0f);
        ((List) aLambdaS598S0200000_22.l1).add(giftView);
        ((List) aLambdaS598S0200000_22.l0).add((HSImageView) obj2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(LivePlayerStateMachine livePlayerStateMachine, LivePlayerStateMachine livePlayerStateMachine2, PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released> stateDefinitionBuilder) {
        super(2);
        this.$t = stateDefinitionBuilder;
        this.l1 = livePlayerStateMachine;
        this.l0 = livePlayerStateMachine2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        C948390ag6 item = (C948390ag6) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(ComponentsTabTabKt.LIZ, new C947860afF(item, iIntValue, (Function0) aLambdaS598S0200000_22.l1, (Function1) aLambdaS598S0200000_22.l0), null);
        Intrinsics.checkNotNull(interfaceC500170JciLJIIL, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return interfaceC500170JciLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (GameDetailPreRequestUtil.LIZ) {
            GameDetailPreRequestUtil.LIZ = false;
            GameDetailPreRequestUtil.LIZIZ = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取用户画像失败 code = ");
            sb.append(iIntValue);
            sb.append(", msg = ");
            sb.append(str);
            GameDetailPreRequestUtil.LJIIIZ(StringBuilderCache.release(sb));
            ((Function1) aLambdaS598S0200000_22.l1).invoke((JSONObject) aLambdaS598S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        State.Released on = (State.Released) obj;
        Event.Prepare.RenderViewBound it = (Event.Prepare.RenderViewBound) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        State.Preparing preparing = new State.Preparing(true, false, false, false);
        PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS598S0200000_22.l0;
        ((LivePlayerStateMachine) aLambdaS598S0200000_22.l1).getClass();
        C0ZXV c0zxvLIZ = LivePlayerStateMachine.LIZ(preparing);
        stateDefinitionBuilder.getClass();
        return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing, c0zxvLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        boolean z;
        State.Released on = (State.Released) obj;
        Event.Prepare.Reset it = (Event.Prepare.Reset) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((LivePlayerStateMachine) aLambdaS598S0200000_22.l1).LIZ.g.getRenderView() != null) {
            z = true;
        } else {
            z = false;
        }
        PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS598S0200000_22.l0;
        State.Preparing preparing = new State.Preparing(z, false, false, false);
        C0ZXV c0zxv = new C0ZXV(z, false, false, false, true, false, 224);
        stateDefinitionBuilder.getClass();
        return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing, c0zxv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        boolean z;
        State.Released on = (State.Released) obj;
        Event.Prepare.PrePrepare it = (Event.Prepare.PrePrepare) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((LivePlayerStateMachine) aLambdaS598S0200000_22.l1).LIZ.g.getRenderView() != null) {
            z = true;
        } else {
            z = false;
        }
        PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS598S0200000_22.l0;
        State.Preparing preparing = new State.Preparing(z, false, false, false);
        C0ZXV c0zxv = new C0ZXV(z, false, false, false, false, false, ReportExperiment.MASK_REPORT);
        stateDefinitionBuilder.getClass();
        return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing, c0zxv);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(Function0 function0, Function0<? extends ArrayList<C948400ag7>> function02, Function0<Boolean> function03) {
        super(2);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        String str;
        String str2;
        String eventName = (String) obj;
        Map params = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj3 = params.get("status");
        C948730age c948730age = (C948730age) aLambdaS598S0200000_22.l0;
        if (c948730age != null) {
            c948730age.LJII.invoke(new ALambdaS906S0100000_22(obj3, 8));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_page", "live_dynamics");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
        Long l = (Long) obj3;
        long jLongValue = l.longValue();
        PUSH_STATUS push_status = PUSH_STATUS.PUSH_ALL;
        if (jLongValue == push_status.getValue()) {
            str = "not_set";
        } else {
            str = "set";
        }
        linkedHashMap.put("status", str);
        if (l.longValue() == push_status.getValue()) {
            str2 = "watch";
        } else {
            str2 = "cancel";
        }
        linkedHashMap.put("click_type", str2);
        UtilsReportKt.LIZIZ("livesdk_watch_express_click", linkedHashMap, (InterfaceC948580agP) aLambdaS598S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        Function0 item = (Function0) obj;
        Function0 index = (Function0) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(index, "index");
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Column.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIJJI((Function1) aLambdaS598S0200000_22.l0);
        c949120ahHInvoke.LJIIIZ(new ALambdaS853S0100000_22((Function1) aLambdaS598S0200000_22.l1, (Function1<? super Long, Unit>) 113));
        Intrinsics.checkNotNull(c949120ahHInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return c949120ahHInvoke;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        C948400ag7 item = (C948400ag7) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList = (ArrayList) ((Function0) aLambdaS598S0200000_22.l1).invoke();
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(arrayList);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        if (!((Boolean) ((Function0) aLambdaS598S0200000_22.l0).invoke()).booleanValue() && iIntValue == iLJ - 1) {
            return new C948300afx("footer", "footer");
        }
        String strLJI = item.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        return new C948300afx(strLJI, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS598S0200000_22 aLambdaS598S0200000_22, Object obj, Object obj2) {
        String strRelease;
        Map extraInfo = (Map) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        if (bitmap != null) {
            ((Function2) aLambdaS598S0200000_22.l0).invoke(bitmap, null);
        } else {
            Function2 function2 = (Function2) aLambdaS598S0200000_22.l0;
            ImageRecognitionUtil imageRecognitionUtil = ImageRecognitionUtil.LIZ;
            ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aLambdaS598S0200000_22.l1;
            imageRecognitionUtil.getClass();
            if (!iLivePlayerClient.isPlaying()) {
                strRelease = "client_not_playing";
            } else {
                Object obj3 = extraInfo.get("from");
                if ((obj3 instanceof Integer) && obj3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("client_save_frame_error_");
                    sb.append(obj3);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "unknown_error";
                }
            }
            function2.invoke(null, strRelease);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(Function1 function1, Function1<? super JSONObject, Unit> function12, JSONObject jSONObject) {
        super(2);
        this.$t = jSONObject;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(Function1 function1, Function1<? super ExposureEvent, Unit> function12, Function1<? super TapEvent, Unit> function13) {
        super(2);
        this.$t = function13;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released> stateDefinitionBuilder2, LivePlayerStateMachine livePlayerStateMachine) {
        super(2);
        this.$t = livePlayerStateMachine;
        this.l0 = stateDefinitionBuilder;
        this.l1 = stateDefinitionBuilder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS598S0200000_22(Function2 function2, Function2<? super Bitmap, ? super String, Unit> function22, ILivePlayerClient iLivePlayerClient) {
        super(2);
        this.$t = iLivePlayerClient;
        this.l0 = function2;
        this.l1 = function22;
    }
}
