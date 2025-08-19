package kotlin.jvm.internal;

import X.C0SZZ;
import X.C712410RqG;
import X.C713840RsZ;
import X.C734790SlG;
import X.C734800SlH;
import X.InterfaceC727550SZa;
import X.InterfaceC734820SlJ;
import com.ss.android.ugc.aweme.editSticker.text.VETextStickerPerformer;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.TemplateGestureListener;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS0S0300002_17 extends Lambda implements Function1 {
    public final int $t;
    public float f3;
    public float f4;
    public Object l0;
    public Object l1;
    public Object l2;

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, X.0SlH] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0300002_17 aLambdaS0S0300002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseSticker baseSticker = (BaseSticker) aLambdaS0S0300002_17.l1;
        int i = ((C734790SlG) aLambdaS0S0300002_17.l2).d;
        T t2 = ((Ref.ObjectRef) aLambdaS0S0300002_17.l0).element;
        ?? LJIJ = it.LJIJ(baseSticker, i, ((C734800SlH) t2).LIZ, ((C734800SlH) t2).LIZIZ, aLambdaS0S0300002_17.f3, aLambdaS0S0300002_17.f4, ((C734800SlH) t2).LIZLLL);
        if (LJIJ != 0) {
            ((Ref.ObjectRef) aLambdaS0S0300002_17.l0).element = LJIJ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, X.0SlH] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0300002_17 aLambdaS0S0300002_17, Object obj) {
        InterfaceC734820SlJ it = (InterfaceC734820SlJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseSticker baseSticker = (BaseSticker) aLambdaS0S0300002_17.l1;
        int i = ((TemplateGestureListener) aLambdaS0S0300002_17.l2).d;
        T t2 = ((Ref.ObjectRef) aLambdaS0S0300002_17.l0).element;
        ?? LJIJ = it.LJIJ(baseSticker, i, ((C734800SlH) t2).LIZ, ((C734800SlH) t2).LIZIZ, aLambdaS0S0300002_17.f3, aLambdaS0S0300002_17.f4, ((C734800SlH) t2).LIZLLL);
        if (LJIJ != 0) {
            ((Ref.ObjectRef) aLambdaS0S0300002_17.l0).element = LJIJ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0300002_17 aLambdaS0S0300002_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        C713840RsZ c713840RsZ = new C713840RsZ(0);
        C0SZZ c0szz = (C0SZZ) aLambdaS0S0300002_17.l0;
        float f = aLambdaS0S0300002_17.f3;
        InterfaceC727550SZa interfaceC727550SZa = (InterfaceC727550SZa) aLambdaS0S0300002_17.l1;
        float f2 = aLambdaS0S0300002_17.f4;
        c713840RsZ.LJIIJJI = c0szz.LIZ;
        c713840RsZ.LJFF = f + ((c0szz.LIZIZ / 2) / interfaceC727550SZa.LIZIZ().getFirst().floatValue());
        c713840RsZ.LJI = f2 + ((c0szz.LIZJ / 2) / interfaceC727550SZa.LIZIZ().getSecond().floatValue());
        c713840RsZ.LJIIL = c0szz.LIZIZ / interfaceC727550SZa.LIZIZ().getFirst().floatValue();
        c713840RsZ.LJIILIIL = c0szz.LIZJ / interfaceC727550SZa.LIZIZ().getSecond().floatValue();
        ((VETextStickerPerformer) aLambdaS0S0300002_17.l2).LIZLLL = editorPro.LJII().LJJJIL(c713840RsZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0300002_17(BaseSticker baseSticker, BaseSticker baseSticker2, C734790SlG c734790SlG, Ref.ObjectRef<C734800SlH> objectRef, float f, float f2) {
        super(1);
        this.$t = f2;
        this.l1 = baseSticker;
        this.l2 = baseSticker2;
        this.l0 = c734790SlG;
        this.f3 = objectRef;
        this.f4 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0300002_17(VETextStickerPerformer vETextStickerPerformer, C0SZZ c0szz, float f, InterfaceC727550SZa interfaceC727550SZa, float f2, int i) {
        super(1);
        this.$t = i;
        this.l2 = vETextStickerPerformer;
        this.l0 = c0szz;
        this.f3 = f;
        this.l1 = interfaceC727550SZa;
        this.f4 = f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0300002_17(BaseSticker baseSticker, BaseSticker baseSticker2, TemplateGestureListener templateGestureListener, Ref.ObjectRef<C734800SlH> objectRef, float f, float f2) {
        super(1);
        this.$t = f2;
        this.l1 = baseSticker;
        this.l2 = baseSticker2;
        this.l0 = templateGestureListener;
        this.f3 = objectRef;
        this.f4 = f;
    }
}
