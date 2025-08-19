package kotlin.jvm.internal;

import X.C1735880vAF;
import X.C1854550yFe;
import X.InterfaceC1722600uop;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.InputSilentBarUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS32S1110000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S1110000_34 aLambdaS32S1110000_34) {
        JSONObject jSONObject;
        Function0 function0 = (Function0) aLambdaS32S1110000_34.l1;
        if (function0 != null) {
            jSONObject = (JSONObject) function0.invoke();
        } else {
            jSONObject = null;
        }
        C1735880vAF.LIZIZ(aLambdaS32S1110000_34.s0, jSONObject, aLambdaS32S1110000_34.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S1110000_34 aLambdaS32S1110000_34) {
        InputSilentBarUI inputSilentBarUI = (InputSilentBarUI) aLambdaS32S1110000_34.l1;
        if (inputSilentBarUI.inputSilentLayout != null) {
            inputSilentBarUI.setSilentLayoutVisibility(aLambdaS32S1110000_34.z2, aLambdaS32S1110000_34.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S1110000_34 aLambdaS32S1110000_34) {
        String str;
        String str2;
        String str3 = aLambdaS32S1110000_34.s0;
        if (str3 == null) {
            str = "chat";
            str3 = "top";
        } else {
            str = str3;
        }
        GroupAVCallServiceLogic groupAVCallServiceLogic = (GroupAVCallServiceLogic) aLambdaS32S1110000_34.l1;
        boolean z = aLambdaS32S1110000_34.z2;
        groupAVCallServiceLogic.getClass();
        InterfaceC1722600uop interfaceC1722600uop = groupAVCallServiceLogic.g;
        if (interfaceC1722600uop != null) {
            interfaceC1722600uop.LJ(str, str3, z);
        }
        if (aLambdaS32S1110000_34.z2) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = "audio";
        }
        C1854550yFe.LLIIJI(str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S1110000_34(Function0 function0, Function0<? extends JSONObject> function02, String str, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = function0;
        this.s0 = function02;
        this.z2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S1110000_34(String str, GroupAVCallServiceLogic groupAVCallServiceLogic, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = groupAVCallServiceLogic;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S1110000_34(InputSilentBarUI inputSilentBarUI, boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inputSilentBarUI;
        this.z2 = z;
        this.s0 = str;
    }
}
