package kotlin.jvm.internal;

import X.AbstractC1814990xDq;
import X.C0P0B;
import X.C1814420xCv;
import X.C1817510xHu;
import X.C1818070xIo;
import X.C1819640xLL;
import X.C1824140xSb;
import X.C1824490xTA;
import X.C629750OgE;
import X.InterfaceC1813980xCD;
import com.bytedance.android.xferrari.livecore.config.CommonParams;
import com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.ICallerBusyChecker;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.AudioDeviceModule;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS44S1400000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S1400000_36 aLambdaS44S1400000_36) throws JSONException {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        Long l = (Long) aLambdaS44S1400000_36.l1;
        List<Pair<Long, String>> uidList = (List) aLambdaS44S1400000_36.l4;
        Object obj = aLambdaS44S1400000_36.l2;
        String editText = aLambdaS44S1400000_36.s0;
        Function1<? super Boolean, Unit> function1 = (Function1) aLambdaS44S1400000_36.l3;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(editText, "editText");
        C1817510xHu.LIZLLL.LJIL(l, uidList, obj, editText, function1, new Integer[0]);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S1400000_36 aLambdaS44S1400000_36) {
        ICallerBusyChecker.OnVoipCall onVoipCall = (ICallerBusyChecker.OnVoipCall) aLambdaS44S1400000_36.l4;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS44S1400000_36.l2;
        String str = aLambdaS44S1400000_36.s0;
        Conversation conversation = (Conversation) ((Ref.ObjectRef) aLambdaS44S1400000_36.l1).element;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        Pair[] pairArr = {TuplesKt.to("enter_method", "click_think_again_btn")};
        onVoipCall.getClass();
        C1824490xTA.LIZIZ("busy_call_double_confirm_popup_button_click", xrMediaType, str, conversation, xrRoomInfoLIZJ, pairArr);
        ((Function0) aLambdaS44S1400000_36.l3).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S1400000_36 aLambdaS44S1400000_36) {
        AbstractC1814990xDq abstractC1814990xDq;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        ICallerBusyChecker.OnVoipCall onVoipCall = (ICallerBusyChecker.OnVoipCall) aLambdaS44S1400000_36.l4;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS44S1400000_36.l2;
        String str = aLambdaS44S1400000_36.s0;
        Conversation conversation = (Conversation) ((Ref.ObjectRef) aLambdaS44S1400000_36.l1).element;
        XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
        Pair[] pairArr = {TuplesKt.to("enter_method", "click_call_btn")};
        onVoipCall.getClass();
        C1824490xTA.LIZIZ("busy_call_double_confirm_popup_button_click", xrMediaType, str, conversation, xrRoomInfoLIZJ2, pairArr);
        if (xrRoomInfoLIZJ != null) {
            final Function0 function0 = (Function0) aLambdaS44S1400000_36.l3;
            xrRoomInfoLIZJ.LJJJI(new InterfaceC1813980xCD() { // from class: X.0xRd
                @Override // X.InterfaceC1813980xCD
                public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                    Intrinsics.checkNotNullParameter(fromState, "fromState");
                    Intrinsics.checkNotNullParameter(toState, "toState");
                    if (toState == RoomState.END) {
                        final Function0<Unit> function02 = function0;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0JZz
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                function02.invoke();
                            }
                        });
                    }
                }

                @Override // X.InterfaceC1813980xCD
                public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                    C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
                }
            });
        }
        C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "501", "busy_cheker", 7);
        XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ3 != null && (abstractC1814990xDq = xrRoomInfoLIZJ3.LJJIIZ) != null) {
            abstractC1814990xDq.LIZIZ(c1814420xCv);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S1400000_36 aLambdaS44S1400000_36) {
        C1818070xIo c1818070xIo;
        C0P0B c0p0b;
        String string;
        String string2;
        AudioDeviceModule.AudioRenderSink audioRenderSinkLIZ;
        XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS44S1400000_36.l4;
        xrCallingCoreImpl.N = (C1818070xIo) aLambdaS44S1400000_36.l3;
        xrCallingCoreImpl.M = aLambdaS44S1400000_36.s0;
        if (xrCallingCoreImpl.f7374m == null) {
            ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).LJIJJ(aLambdaS44S1400000_36.s0, (C1818070xIo) aLambdaS44S1400000_36.l3, "startInteractOld");
            C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).f7374m;
            if (c1824140xSb != null) {
                XrCallingCoreImpl xrCallingCoreImpl2 = (XrCallingCoreImpl) aLambdaS44S1400000_36.l4;
                c1824140xSb.LIZ(xrCallingCoreImpl2.B, xrCallingCoreImpl2.R);
            }
        } else {
            C1824140xSb c1824140xSb2 = ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).f7374m;
            if (c1824140xSb2 != null && (c1818070xIo = (C1818070xIo) aLambdaS44S1400000_36.l3) != null) {
                c1824140xSb2.LIZJ = c1818070xIo;
                String str = c1818070xIo.LJI;
                if (str != null && !str.isEmpty() && (c0p0b = c1824140xSb2.LIZ) != null) {
                    c0p0b.LJFF(str);
                }
            }
            C1824140xSb c1824140xSb3 = ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).f7374m;
            if (c1824140xSb3 != null) {
                c1824140xSb3.LIZ.LJIILJJIL(aLambdaS44S1400000_36.s0);
                c1824140xSb3.LIZ.LJIIJ();
            }
            C1824140xSb c1824140xSb4 = ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).f7374m;
            if (c1824140xSb4 != null) {
                XrCallingCoreImpl xrCallingCoreImpl3 = (XrCallingCoreImpl) aLambdaS44S1400000_36.l4;
                c1824140xSb4.LIZ(xrCallingCoreImpl3.B, xrCallingCoreImpl3.R);
            }
        }
        XrCallingCoreImpl xrCallingCoreImpl4 = (XrCallingCoreImpl) aLambdaS44S1400000_36.l4;
        NeptuneCoreSettings neptuneCoreSettings = (NeptuneCoreSettings) aLambdaS44S1400000_36.l1;
        if (xrCallingCoreImpl4.s != null) {
            C1819640xLL.LIZ.getClass();
            CommonParams rtcBase = neptuneCoreSettings.getRtcBase();
            final int rtcWidth = rtcBase.getRtcWidth();
            final int rtcHeight = rtcBase.getRtcHeight();
            rtcBase.getFps();
            rtcBase.getRtcBitrate();
            new Object(rtcWidth, rtcHeight) { // from class: X.0xKQ
            };
            ((Boolean) XrHostInquireUtils.LIZIZ.getValue()).booleanValue();
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(aLambdaS44S1400000_36.s0).optJSONObject("live_rtc_engine_config");
        String strOptString = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("rtc_token");
            string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "rtc_channel_id");
            string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "rtc_user_id");
        } else {
            string = null;
            string2 = null;
        }
        XrCallingCoreImpl xrCallingCoreImpl5 = (XrCallingCoreImpl) aLambdaS44S1400000_36.l4;
        xrCallingCoreImpl5.f7373O = strOptString;
        xrCallingCoreImpl5.P = string2;
        xrCallingCoreImpl5.Q = ((C1818070xIo) aLambdaS44S1400000_36.l3).LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtcToken = ");
        sb.append(strOptString);
        sb.append(", roomId = ");
        sb.append(string);
        sb.append(", userId = ");
        sb.append(string2);
        XrCallingCoreImpl.LJJIIJZLJL(xrCallingCoreImpl5, "XrCallingCoreImpl", "joinRoom start, ", StringBuilderCache.release(sb), 17);
        Function0 function0 = (Function0) aLambdaS44S1400000_36.l2;
        if (function0 != null) {
            function0.invoke();
        }
        ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).LJJIFFI("startInteract");
        ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).getClass();
        C629750OgE c629750OgE = ((XrCallingCoreImpl) aLambdaS44S1400000_36.l4).v;
        if (c629750OgE != null && (audioRenderSinkLIZ = c629750OgE.LIZ()) != null) {
            audioRenderSinkLIZ.setAudioLoudNormParam(-12.0f);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1400000_36(ICallerBusyChecker.OnVoipCall onVoipCall, ICallerBusyChecker.OnVoipCall onVoipCall2, XrMediaType xrMediaType, String str, Ref.ObjectRef<Conversation> objectRef, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l4 = onVoipCall;
        this.l2 = onVoipCall2;
        this.s0 = xrMediaType;
        this.l1 = str;
        this.l3 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1400000_36(Long l, Long l2, List<Pair<Long, String>> list, Object obj, String str, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = l;
        this.l4 = l2;
        this.l2 = list;
        this.s0 = obj;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1400000_36(XrCallingCoreImpl xrCallingCoreImpl, XrCallingCoreImpl xrCallingCoreImpl2, C1818070xIo c1818070xIo, String str, NeptuneCoreSettings neptuneCoreSettings, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l4 = xrCallingCoreImpl;
        this.l3 = xrCallingCoreImpl2;
        this.s0 = c1818070xIo;
        this.l1 = str;
        this.l2 = neptuneCoreSettings;
    }
}
