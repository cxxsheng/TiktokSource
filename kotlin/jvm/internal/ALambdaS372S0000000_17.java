package kotlin.jvm.internal;

import X.C0U8H;
import X.InterfaceC383470Ety;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS372S0000000_17 extends Lambda implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS372S0000000_17(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS372S0000000_17 aLambdaS372S0000000_17, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) it;
        if (editSlideSlipBottomStickerApi.e2()) {
            editSlideSlipBottomStickerApi.C0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS372S0000000_17 aLambdaS372S0000000_17, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0U8H c0u8h = (C0U8H) it;
        if (c0u8h.e2()) {
            c0u8h.C0();
        }
        return Unit.INSTANCE;
    }
}
