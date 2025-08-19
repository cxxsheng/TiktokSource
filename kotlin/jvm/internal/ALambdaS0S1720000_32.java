package kotlin.jvm.internal;

import X.C1626720sKB;
import X.C1626780sKH;
import X.C1988407jr;
import X.C1GEZ;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget;
import com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo;
import com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS0S1720000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public boolean z8;
    public boolean z9;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1720000_32 aLambdaS0S1720000_32, Object obj) {
        int size;
        List<C1GEZ> list;
        ((List) aLambdaS0S1720000_32.l3).add(new C1GEZ(((IEffectUtilImageInfo) aLambdaS0S1720000_32.l1).getPlaceholderKey(), 1, 0, 0, null, null, 0, ((Bitmap) obj).copy(Bitmap.Config.ARGB_8888, true), 752));
        int size2 = ((List) aLambdaS0S1720000_32.l3).size();
        int size3 = ((List) aLambdaS0S1720000_32.l2).size();
        List<IEffectUtilTextInfo> list2 = ((C1626720sKB) aLambdaS0S1720000_32.l5).j;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (size2 == size3 + size) {
            PrizeNoticeMessage prizeNoticeMessage = ((C1626720sKB) aLambdaS0S1720000_32.l5).h;
            if (prizeNoticeMessage != null && (list = prizeNoticeMessage.maskSrcList) != null) {
                ((List) aLambdaS0S1720000_32.l3).addAll(list);
            }
            C1626780sKH c1626780sKH = (C1626780sKH) aLambdaS0S1720000_32.l4;
            Context context = ((CeremonyPrizeNoticeWidget) aLambdaS0S1720000_32.l7).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            FrameLayout frameLayout = (FrameLayout) aLambdaS0S1720000_32.l6;
            String str = aLambdaS0S1720000_32.s0;
            boolean z = aLambdaS0S1720000_32.z9;
            List<C1GEZ> list3 = (List) aLambdaS0S1720000_32.l3;
            boolean z2 = aLambdaS0S1720000_32.z8;
            C1626720sKB c1626720sKB = (C1626720sKB) aLambdaS0S1720000_32.l5;
            c1626780sKH.LIZJ(context, frameLayout, str, z, list3, z2, c1626720sKB.a, c1626720sKB.LIZIZ());
            RxBus.LIZJ().LIZ(new C1988407jr(((C1626720sKB) aLambdaS0S1720000_32.l5).a));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1720000_32 aLambdaS0S1720000_32, Object obj) {
        int size;
        List<C1GEZ> list;
        List list2 = (List) aLambdaS0S1720000_32.l3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((IEffectUtilImageInfo) aLambdaS0S1720000_32.l1).getPlaceholderKey());
        sb.append("fail");
        list2.add(new C1GEZ(StringBuilderCache.release(sb), 0, 0, 0, "default", null, 0, null, 992));
        int size2 = ((List) aLambdaS0S1720000_32.l3).size();
        int size3 = ((List) aLambdaS0S1720000_32.l2).size();
        List<IEffectUtilTextInfo> list3 = ((C1626720sKB) aLambdaS0S1720000_32.l5).j;
        if (list3 != null) {
            size = list3.size();
        } else {
            size = 0;
        }
        if (size2 == size3 + size) {
            PrizeNoticeMessage prizeNoticeMessage = ((C1626720sKB) aLambdaS0S1720000_32.l5).h;
            if (prizeNoticeMessage != null && (list = prizeNoticeMessage.maskSrcList) != null) {
                ((List) aLambdaS0S1720000_32.l3).addAll(list);
            }
            C1626780sKH c1626780sKH = (C1626780sKH) aLambdaS0S1720000_32.l4;
            Context context = ((CeremonyPrizeNoticeWidget) aLambdaS0S1720000_32.l7).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            FrameLayout frameLayout = (FrameLayout) aLambdaS0S1720000_32.l6;
            String str = aLambdaS0S1720000_32.s0;
            boolean z = aLambdaS0S1720000_32.z9;
            List<C1GEZ> list4 = (List) aLambdaS0S1720000_32.l3;
            boolean z2 = aLambdaS0S1720000_32.z8;
            C1626720sKB c1626720sKB = (C1626720sKB) aLambdaS0S1720000_32.l5;
            c1626780sKH.LIZJ(context, frameLayout, str, z, list4, z2, c1626720sKB.a, c1626720sKB.LIZIZ());
            RxBus.LIZJ().LIZ(new C1988407jr(((C1626720sKB) aLambdaS0S1720000_32.l5).a));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1720000_32(List list, List<C1GEZ> list2, IEffectUtilImageInfo iEffectUtilImageInfo, List<? extends IEffectUtilImageInfo> list3, C1626720sKB c1626720sKB, C1626780sKH c1626780sKH, CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget, FrameLayout frameLayout, String str, boolean z, boolean z2) {
        super(1);
        this.$t = z2 ? 1 : 0;
        this.l3 = list;
        this.l1 = list2;
        this.l2 = iEffectUtilImageInfo;
        this.l5 = list3;
        this.l4 = c1626720sKB;
        this.l7 = c1626780sKH;
        this.l6 = ceremonyPrizeNoticeWidget;
        this.s0 = frameLayout;
        this.z9 = str;
        this.z8 = z;
    }
}
