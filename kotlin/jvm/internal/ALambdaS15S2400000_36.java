package kotlin.jvm.internal;

import X.C1824490xTA;
import X.InterfaceC1819490xL6;
import com.bytedance.android.xr.utils.ICallerBusyChecker;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.im.platform.PlatformAbility;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS15S2400000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S2400000_36 aLambdaS15S2400000_36) {
        ((Function0) aLambdaS15S2400000_36.l3).invoke();
        ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom = (ICallerBusyChecker.InFormatLiveRoom) aLambdaS15S2400000_36.l5;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS15S2400000_36.l2;
        String str = aLambdaS15S2400000_36.s0;
        String str2 = aLambdaS15S2400000_36.s1;
        List list = (List) aLambdaS15S2400000_36.l4;
        inFormatLiveRoom.getClass();
        inFormatLiveRoom.LIZIZ("busy_call_double_confirm_popup_button_click", xrMediaType, str, C1824490xTA.LIZ(str2, list), null, new Pair[]{TuplesKt.to("enter_method", "click_think_again_btn"), TuplesKt.to("before_media_type", "format_live")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S2400000_36 aLambdaS15S2400000_36) {
        ((Function0) aLambdaS15S2400000_36.l3).invoke();
        ICallerBusyChecker.InLivingRoom inLivingRoom = (ICallerBusyChecker.InLivingRoom) aLambdaS15S2400000_36.l5;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS15S2400000_36.l2;
        String str = aLambdaS15S2400000_36.s0;
        String str2 = aLambdaS15S2400000_36.s1;
        List list = (List) aLambdaS15S2400000_36.l4;
        inLivingRoom.getClass();
        inLivingRoom.LIZIZ("busy_call_double_confirm_popup_button_click", xrMediaType, str, C1824490xTA.LIZ(str2, list), null, new Pair[]{TuplesKt.to("enter_method", "click_think_again_btn"), TuplesKt.to("before_media_type", "living")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S2400000_36 aLambdaS15S2400000_36) {
        ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom = (ICallerBusyChecker.InFormatLiveRoom) aLambdaS15S2400000_36.l5;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS15S2400000_36.l2;
        String str = aLambdaS15S2400000_36.s0;
        String str2 = aLambdaS15S2400000_36.s1;
        List list = (List) aLambdaS15S2400000_36.l4;
        inFormatLiveRoom.getClass();
        inFormatLiveRoom.LIZIZ("busy_call_double_confirm_popup_button_click", xrMediaType, str, C1824490xTA.LIZ(str2, list), null, new Pair[]{TuplesKt.to("enter_method", "click_call_btn"), TuplesKt.to("before_media_type", "format_live")});
        PlatformAbility.LIZIZ.getFormat().exitFormatLiveRoom((Function0) aLambdaS15S2400000_36.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S2400000_36 aLambdaS15S2400000_36) {
        ICallerBusyChecker.InLivingRoom inLivingRoom = (ICallerBusyChecker.InLivingRoom) aLambdaS15S2400000_36.l5;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS15S2400000_36.l2;
        String str = aLambdaS15S2400000_36.s0;
        String str2 = aLambdaS15S2400000_36.s1;
        List list = (List) aLambdaS15S2400000_36.l4;
        inLivingRoom.getClass();
        inLivingRoom.LIZIZ("busy_call_double_confirm_popup_button_click", xrMediaType, str, C1824490xTA.LIZ(str2, list), null, new Pair[]{TuplesKt.to("enter_method", "click_call_btn"), TuplesKt.to("before_media_type", "living")});
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getLive().inLivingRoom()) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            XrHostUtils.LIZ(true, (Function0) aLambdaS15S2400000_36.l3);
        } else if (platformAbility.getLive().floatWindowIsShowing()) {
            platformAbility.getLive().dismissFloatWindow("start call");
            ((Function0) aLambdaS15S2400000_36.l3).invoke();
        } else {
            ((Function0) aLambdaS15S2400000_36.l3).invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S2400000_36(ICallerBusyChecker.InLivingRoom inLivingRoom, ICallerBusyChecker.InLivingRoom inLivingRoom2, XrMediaType xrMediaType, String str, String str2, List<String> list, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l5 = inLivingRoom;
        this.l2 = inLivingRoom2;
        this.s0 = xrMediaType;
        this.s1 = str;
        this.l4 = str2;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S2400000_36(Function0 function0, Function0<Unit> function02, ICallerBusyChecker.InLivingRoom inLivingRoom, XrMediaType xrMediaType, String str, String str2, List<String> list) {
        super(0);
        this.$t = list;
        this.l3 = function0;
        this.l5 = function02;
        this.l2 = inLivingRoom;
        this.s0 = xrMediaType;
        this.s1 = str;
        this.l4 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S2400000_36(ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom, ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom2, XrMediaType xrMediaType, String str, String str2, List<String> list, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l5 = inFormatLiveRoom;
        this.l2 = inFormatLiveRoom2;
        this.s0 = xrMediaType;
        this.s1 = str;
        this.l4 = str2;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S2400000_36(Function0 function0, Function0<Unit> function02, ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom, XrMediaType xrMediaType, String str, String str2, List<String> list) {
        super(0);
        this.$t = list;
        this.l3 = function0;
        this.l5 = function02;
        this.l2 = inFormatLiveRoom;
        this.s0 = xrMediaType;
        this.s1 = str;
        this.l4 = str2;
    }
}
