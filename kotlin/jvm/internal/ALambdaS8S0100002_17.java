package kotlin.jvm.internal;

import X.C0S11;
import X.C712410RqG;
import X.InterfaceC734820SlJ;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.editSticker.text.VETextStickerPerformer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS8S0100002_17 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public float f2;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0100002_17 aLambdaS8S0100002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF((BaseSticker) aLambdaS8S0100002_17.l0, aLambdaS8S0100002_17.f1, aLambdaS8S0100002_17.f2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0100002_17 aLambdaS8S0100002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ((BaseSticker) aLambdaS8S0100002_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0100002_17 aLambdaS8S0100002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF((BaseSticker) aLambdaS8S0100002_17.l0, aLambdaS8S0100002_17.f1, aLambdaS8S0100002_17.f2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S0100002_17 aLambdaS8S0100002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ((BaseSticker) aLambdaS8S0100002_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S0100002_17 aLambdaS8S0100002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ((BaseSticker) aLambdaS8S0100002_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0100002_17 aLambdaS8S0100002_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        if (((VETextStickerPerformer) aLambdaS8S0100002_17.l0).LIZLLL != null) {
            C0S11 c0s11LJII = editorPro.LJII();
            String str = ((VETextStickerPerformer) aLambdaS8S0100002_17.l0).LIZLLL;
            Intrinsics.checkNotNull(str);
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(str);
            if (baseStickerParamsLJIJI != null) {
                float f = aLambdaS8S0100002_17.f1;
                float f2 = aLambdaS8S0100002_17.f2;
                baseStickerParamsLJIJI.LJFF = f;
                baseStickerParamsLJIJI.LJI = f2;
                editorPro.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0100002_17(VETextStickerPerformer vETextStickerPerformer, float f, float f2, int i) {
        super(1);
        this.$t = i;
        this.l0 = vETextStickerPerformer;
        this.f1 = f;
        this.f2 = f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0100002_17(BaseSticker baseSticker, float f, float f2, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseSticker;
        this.f1 = f;
        this.f2 = f2;
    }
}
