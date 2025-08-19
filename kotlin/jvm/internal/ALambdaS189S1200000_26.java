package kotlin.jvm.internal;

import X.C1172810gW4;
import X.C1172860gW9;
import X.C1207810hQW;
import X.C1208070hQw;
import X.C1208080hQx;
import X.InterfaceC1175580gaX;
import X.InterfaceC1175590gaY;
import X.InterfaceC1208200hR9;
import android.content.DialogInterface;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.model.voice.VoiceSearchParams;
import com.ss.android.ugc.aweme.search.module.OperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class ALambdaS189S1200000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS189S1200000_26 aLambdaS189S1200000_26, Object obj, Object obj2) {
        String str;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        Function1 function1 = (Function1) aLambdaS189S1200000_26.l2;
        if (function1 != null) {
            if (((InterfaceC1208200hR9) aLambdaS189S1200000_26.l1).LJFF(aLambdaS189S1200000_26.s0) == OperationLikeState.LIKE) {
                str = "click_like_cancel";
            } else {
                str = "click_like";
            }
            function1.invoke(str);
        }
        ((InterfaceC1208200hR9) aLambdaS189S1200000_26.l1).LJIIJ(aLambdaS189S1200000_26.s0, OperationType.LIKE, null);
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS189S1200000_26 aLambdaS189S1200000_26, Object obj, Object obj2) {
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        Function1 function1 = (Function1) aLambdaS189S1200000_26.l2;
        if (function1 != null) {
            function1.invoke("click_publish");
        }
        ((InterfaceC1208200hR9) aLambdaS189S1200000_26.l1).LJIIJ(aLambdaS189S1200000_26.s0, OperationType.PUBLISH, new C1207810hQW("long_press_text"));
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS189S1200000_26 aLambdaS189S1200000_26, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        VoiceSearchParams voiceSearchParams = (VoiceSearchParams) aLambdaS189S1200000_26.l2;
        C1172810gW4.LJFF(voiceSearchParams.LIZIZ, voiceSearchParams.LIZLLL, voiceSearchParams.LJ, aLambdaS189S1200000_26.s0, false);
        InterfaceC1175580gaX interfaceC1175580gaX = (InterfaceC1175580gaX) aLambdaS189S1200000_26.l1;
        if (interfaceC1175580gaX != null) {
            interfaceC1175580gaX.LIZ((VoiceSearchParams) aLambdaS189S1200000_26.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS189S1200000_26 aLambdaS189S1200000_26, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        VoiceSearchParams voiceSearchParams = (VoiceSearchParams) aLambdaS189S1200000_26.l2;
        C1172860gW9.LIZIZ(voiceSearchParams.LIZIZ, voiceSearchParams.LIZLLL, voiceSearchParams.LJ, aLambdaS189S1200000_26.s0, false);
        InterfaceC1175590gaY interfaceC1175590gaY = (InterfaceC1175590gaY) aLambdaS189S1200000_26.l1;
        if (interfaceC1175590gaY != null) {
            interfaceC1175590gaY.LIZ((VoiceSearchParams) aLambdaS189S1200000_26.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1200000_26(VoiceSearchParams voiceSearchParams, String str, InterfaceC1175590gaY interfaceC1175590gaY, int i) {
        super(2);
        this.$t = i;
        this.l2 = voiceSearchParams;
        this.s0 = str;
        this.l1 = interfaceC1175590gaY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1200000_26(VoiceSearchParams voiceSearchParams, String str, InterfaceC1175580gaX interfaceC1175580gaX, int i) {
        super(2);
        this.$t = i;
        this.l2 = voiceSearchParams;
        this.s0 = str;
        this.l1 = interfaceC1175580gaX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS189S1200000_26(Function1 function1, Function1<? super String, Unit> function12, InterfaceC1208200hR9 interfaceC1208200hR9, String str) {
        super(2);
        this.$t = str;
        this.l2 = function1;
        this.l1 = function12;
        this.s0 = interfaceC1208200hR9;
    }
}
