package kotlin.jvm.internal;

import X.AbstractC1625090sHY;
import X.C07YS;
import X.C07YY;
import X.C1595730rWC;
import X.C1596150rWs;
import X.C1597100rYP;
import X.C1621630sBy;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1625800sIh;
import X.InterfaceC1589480rM7;
import X.InterfaceC1594240rTn;
import X.InterfaceC1595920rWV;
import X.InterfaceC1607660rpR;
import X.InterfaceC1607680rpT;
import X.InterfaceC1607690rpU;
import X.InterfaceC1607700rpV;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625680sIV;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.messagewindow.framework.process.card.InterceptShowPs;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardPortraitInputDialog;
import com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader.LiveImageResourceLoader;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS38S0500000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0500000_32 aLambdaS38S0500000_32, Object obj) {
        InterfaceC1607700rpV interfaceC1607700rpV = (InterfaceC1607700rpV) aLambdaS38S0500000_32.l3;
        if (interfaceC1607700rpV != null) {
            interfaceC1607700rpV.LJI();
        }
        InterfaceC1607660rpR interfaceC1607660rpR = (InterfaceC1607660rpR) aLambdaS38S0500000_32.l1;
        if (interfaceC1607660rpR != null) {
            interfaceC1607660rpR.LJFF(((VSMsgBoardPortraitInputDialog) aLambdaS38S0500000_32.l4).skinSelection);
        }
        InterfaceC1607690rpU interfaceC1607690rpU = (InterfaceC1607690rpU) aLambdaS38S0500000_32.l0;
        if (interfaceC1607690rpU != null) {
            interfaceC1607690rpU.LJIIIZ(((VSMsgBoardPortraitInputDialog) aLambdaS38S0500000_32.l4).skinSelection);
        }
        InterfaceC1607680rpT interfaceC1607680rpT = (InterfaceC1607680rpT) aLambdaS38S0500000_32.l2;
        if (interfaceC1607680rpT != null) {
            interfaceC1607680rpT.LJIIIIZZ(((VSMsgBoardPortraitInputDialog) aLambdaS38S0500000_32.l4).skinSelection);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0500000_32 aLambdaS38S0500000_32, Object obj) {
        Bitmap bitmapCopy = ((Bitmap) obj).copy(Bitmap.Config.ARGB_8888, false);
        if (bitmapCopy != null) {
            if (C1597100rYP.LIZ((InterfaceC1594240rTn) aLambdaS38S0500000_32.l2)) {
                ((LiveImageResourceLoader) aLambdaS38S0500000_32.l4).LIZJ(bitmapCopy, (C1596150rWs) aLambdaS38S0500000_32.l3, (InterfaceC1589480rM7) aLambdaS38S0500000_32.l1);
            }
            ((InterfaceC1595920rWV) aLambdaS38S0500000_32.l0).LIZ(new BitmapDrawable(C1621630sBy.LJIJI(), bitmapCopy));
        } else {
            ((InterfaceC1595920rWV) aLambdaS38S0500000_32.l0).LIZIZ("bitmap is null", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0500000_32 aLambdaS38S0500000_32, Object obj) {
        Object second;
        Throwable tr = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((InterceptShowPs) aLambdaS38S0500000_32.l4).LJ.name());
        sb.append(" process error");
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1623900sFd interfaceC1623900sFd = (InterfaceC1623900sFd) aLambdaS38S0500000_32.l1;
        InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) aLambdaS38S0500000_32.l0;
        C1625800sIh c1625800sIh = (C1625800sIh) aLambdaS38S0500000_32.l3;
        if (interfaceC1623900sFd != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZJ(strRelease);
            Pair pair = TuplesKt.to("showStrategy", interfaceC1625680sIV);
            int i = 0;
            Pair[] pairArr = {pair, TuplesKt.to("cardId", c1625800sIh.LIZIZ.b)};
            do {
                Pair pair2 = pairArr[i];
                if (pair2 != null && (second = pair2.getSecond()) != null) {
                    cardAlogParamsBuilder.LIZ(second, (String) pair2.getFirst());
                }
                i++;
            } while (i < 2);
            Intrinsics.checkNotNull(tr);
            Intrinsics.checkNotNullParameter(tr, "tr");
            cardAlogParamsBuilder.LIZ = tr;
            interfaceC1623900sFd.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("intercept_show_ps_error");
        c07yyLIZIZ.LIZJ = 1000L;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        Disposable disposable = ((InterceptShowPs) aLambdaS38S0500000_32.l4).LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1623880sFb interfaceC1623880sFb = (InterfaceC1623880sFb) aLambdaS38S0500000_32.l2;
        if (interfaceC1623880sFb != null) {
            interfaceC1623880sFb.LLJI(((C1625800sIh) aLambdaS38S0500000_32.l3).LIZIZ);
        }
        InterceptShowPs interceptShowPs = (InterceptShowPs) aLambdaS38S0500000_32.l4;
        interceptShowPs.LJFF(new ALambdaS114S1200000_32((InterfaceC1625680sIV) aLambdaS38S0500000_32.l0, interceptShowPs, strRelease, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0500000_32 aLambdaS38S0500000_32, Object obj) {
        Bitmap bitmapCopy = ((Bitmap) obj).copy(Bitmap.Config.ARGB_8888, false);
        if (bitmapCopy != null) {
            if (C1597100rYP.LIZ((InterfaceC1594240rTn) aLambdaS38S0500000_32.l2)) {
                ((LiveImageResourceLoader) aLambdaS38S0500000_32.l4).LIZJ(bitmapCopy, (C1596150rWs) aLambdaS38S0500000_32.l3, (InterfaceC1589480rM7) aLambdaS38S0500000_32.l1);
            }
            ((InterfaceC1595920rWV) aLambdaS38S0500000_32.l0).LIZ(new BitmapDrawable(C1621630sBy.LJIJI(), bitmapCopy));
        } else {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(((C1596150rWs) aLambdaS38S0500000_32.l3).LIZIZ.intValue());
            if (drawableLJIIJJI != null) {
                C1595730rWC c1595730rWC = C1595730rWC.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download success,use defaultBitmap:");
                sb.append(((C1596150rWs) aLambdaS38S0500000_32.l3).LIZIZ);
                c1595730rWC.LIZIZ(StringBuilderCache.release(sb), null);
                ((InterfaceC1595920rWV) aLambdaS38S0500000_32.l0).LIZ(drawableLJIIJJI);
            } else {
                C1595730rWC c1595730rWC2 = C1595730rWC.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download success,defaultBitmap error:");
                sb2.append(((C1596150rWs) aLambdaS38S0500000_32.l3).LIZIZ);
                c1595730rWC2.LIZIZ(StringBuilderCache.release(sb2), null);
                ((InterfaceC1595920rWV) aLambdaS38S0500000_32.l0).LIZIZ("bitmap is null", null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0500000_32(InterfaceC1607700rpV interfaceC1607700rpV, InterfaceC1607660rpR interfaceC1607660rpR, VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog, InterfaceC1607690rpU interfaceC1607690rpU, InterfaceC1607680rpT interfaceC1607680rpT, int i) {
        super(1);
        this.$t = i;
        this.l3 = interfaceC1607700rpV;
        this.l1 = interfaceC1607660rpR;
        this.l4 = vSMsgBoardPortraitInputDialog;
        this.l0 = interfaceC1607690rpU;
        this.l2 = interfaceC1607680rpT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0500000_32(InterfaceC1594240rTn interfaceC1594240rTn, LiveImageResourceLoader liveImageResourceLoader, C1596150rWs c1596150rWs, InterfaceC1589480rM7 interfaceC1589480rM7, InterfaceC1595920rWV interfaceC1595920rWV, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC1594240rTn;
        this.l4 = liveImageResourceLoader;
        this.l3 = c1596150rWs;
        this.l1 = interfaceC1589480rM7;
        this.l0 = interfaceC1595920rWV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S0500000_32(InterceptShowPs interceptShowPs, InterceptShowPs interceptShowPs2, InterfaceC1623900sFd interfaceC1623900sFd, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFb, C1625800sIh c1625800sIh, InterfaceC1625680sIV interfaceC1625680sIV) {
        super(1);
        this.$t = interfaceC1625680sIV;
        this.l4 = interceptShowPs;
        this.l1 = interceptShowPs2;
        this.l2 = interfaceC1623900sFd;
        this.l3 = interfaceC1623880sFb;
        this.l0 = c1625800sIh;
    }
}
