package kotlin.jvm.internal;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS19S2000000_5 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S2000000_5 aLambdaS19S2000000_5, Object obj) {
        String currentFunctionType;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("video_id", aLambdaS19S2000000_5.s1);
        sendEvent.put("user_type", aLambdaS19S2000000_5.s0);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            sendEvent.put("function_type2", functionType2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S2000000_5 aLambdaS19S2000000_5, Object obj) {
        String currentFunctionType;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("video_id", aLambdaS19S2000000_5.s1);
        sendEvent.put("user_type", aLambdaS19S2000000_5.s0);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            sendEvent.put("function_type2", functionType2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S2000000_5 aLambdaS19S2000000_5, Object obj) {
        String currentFunctionType;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        String str = aLambdaS19S2000000_5.s1;
        if (str == null) {
            str = "";
        }
        sendEvent.put("video_id", str);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            sendEvent.put("function_type2", functionType2);
        }
        sendEvent.put("send_user_type", aLambdaS19S2000000_5.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2000000_5(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
