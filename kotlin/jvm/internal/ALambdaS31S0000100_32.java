package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.C12M5;
import X.C1578090r3k;
import X.C1582990rBe;
import X.C1611570rvk;
import X.C1628020sMH;
import X.C2582509xU;
import X.InterfaceC1578860r4z;
import X.InterfaceC1585630rFu;
import X.InterfaceC1587000rI7;
import X.InterfaceC1628030sMI;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.redpacket.RedpacketClientIconModel;
import com.bytedance.android.livesdk.gift.model.GiftsDetailResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.ChatLikeLinkedHashMap;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.GetChatOptionPanelStatusResponse;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS31S0000100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0000100_32(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.h0(aLambdaS31S0000100_32.j0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1582990rBe c1582990rBe = (C1582990rBe) response.LIZJ;
        if (c1582990rBe != null) {
            c1582990rBe.LIZLLL = aLambdaS31S0000100_32.j0;
        }
        return response;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        boolean z;
        C1611570rvk it = (C1611570rvk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ != 0 && it.LIZ >= aLambdaS31S0000100_32.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        boolean z;
        C1611570rvk it = (C1611570rvk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ != 0 && it.LIZ >= aLambdaS31S0000100_32.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<? extends IGift> list = ((GiftsDetailResponse) it.LIZJ).b;
        if (list != null) {
            long j = aLambdaS31S0000100_32.j0;
            for (IGift iGift : list) {
                if (iGift.getId() == j) {
                    return iGift;
                }
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        final RedpacketClientIconModel iconModel = (RedpacketClientIconModel) obj;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        long j = aLambdaS31S0000100_32.j0;
        iconModel.getClass();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1628020sMH c1628020sMH = new C1628020sMH();
        c1628020sMH.LIZIZ = Long.valueOf(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postDiamondCountChangeEvent count = ");
        sb.append(c1628020sMH.LIZIZ);
        ALogger.i("RedPacketIconMode", StringBuilderCache.release(sb));
        c1628020sMH.LIZ = new InterfaceC1628030sMI() { // from class: X.0sMJ
            @Override // X.InterfaceC1628030sMI
            public final void LIZ() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RevenueShortTermStateStrategyListener ");
                sb2.append(true);
                ALogger.i("RedPacketIconMode", StringBuilderCache.release(sb2));
                iconModel.showNormalState();
                ALogger.i("RedPacketIconMode", "onClickedChange showNormalState");
            }
        };
        rxBusLIZJ.LIZ(c1628020sMH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        boolean z;
        AbstractC1587520rIx it = (AbstractC1587520rIx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIZILJ().longValue() > 0 && it.LJIIZILJ().longValue() <= aLambdaS31S0000100_32.j0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        boolean z;
        AbstractC1587520rIx it = (AbstractC1587520rIx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIZILJ().longValue() > 0 && it.LJIIZILJ().longValue() <= aLambdaS31S0000100_32.j0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS31S0000100_32 aLambdaS31S0000100_32, Object obj) {
        InterfaceC1587000rI7 interfaceC1587000rI7LIZ;
        PropertyOwner<C2582509xU> propertyOwnerLIZIZ;
        PublicScreenContext publicScreenContext;
        InterfaceC1702306eo<ChatLikeLinkedHashMap> interfaceC1702306eoBl1;
        ChatLikeLinkedHashMap value;
        Map<Long, C2582509xU> map = ((GetChatOptionPanelStatusResponse) obj).b;
        if (map != null) {
            long j = aLambdaS31S0000100_32.j0;
            InterfaceC1585630rFu interfaceC1585630rFuLJI = C1578090r3k.LJI();
            if ((interfaceC1585630rFuLJI instanceof PublicScreenContext) && (publicScreenContext = (PublicScreenContext) interfaceC1585630rFuLJI) != null && (interfaceC1702306eoBl1 = publicScreenContext.bl1()) != null && (value = interfaceC1702306eoBl1.getValue()) != null) {
                value.putAll(map);
            }
            C2582509xU c2582509xU = map.get(Long.valueOf(j));
            if (c2582509xU != null && (interfaceC1587000rI7LIZ = C1578090r3k.LIZ()) != null && (propertyOwnerLIZIZ = interfaceC1587000rI7LIZ.LIZIZ()) != null) {
                propertyOwnerLIZIZ.LIZJ(c2582509xU);
            }
        }
        return Unit.INSTANCE;
    }
}
