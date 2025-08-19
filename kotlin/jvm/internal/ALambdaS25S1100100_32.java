package kotlin.jvm.internal;

import X.C0AY7;
import X.C1576910r1q;
import X.C1578240r3z;
import X.C1578830r4w;
import X.C1578850r4y;
import X.C1584160rDX;
import X.C1635710sYg;
import X.C1636640saB;
import X.C1640310sg6;
import X.C1649360suh;
import X.C2474309g2;
import X.C2553709sq;
import X.InterfaceC1162204Zt;
import X.InterfaceC1576830r1i;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import android.os.SystemClock;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.vip.IEmoji;
import com.bytedance.android.live.profit.vip.IInfoResponse;
import com.bytedance.android.live.profit.vip.IMainEmoji;
import com.bytedance.android.live.profit.vip.IMainInfoResponse;
import com.bytedance.android.live.profit.vip.VipRepository;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class ALambdaS25S1100100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S1100100_32 aLambdaS25S1100100_32, Object obj) {
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        Throwable th = (Throwable) obj;
        C1578850r4y.LIZJ(aLambdaS25S1100100_32.j2, "", 0L, aLambdaS25S1100100_32.s0, th);
        C1578240r3z.LJ("room_channel_comment", th.getMessage(), th);
        Boolean bool = C1578830r4w.LIZ;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(((ChatChannelGreetingManager) aLambdaS25S1100100_32.l1).c);
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(aLambdaS25S1100100_32.j2);
        } else {
            interfaceC1579180r5VPB = null;
        }
        C1578830r4w.LIZ(interfaceC1579180r5VPB, "IMEmoji", th, ((ChatChannelGreetingManager) aLambdaS25S1100100_32.l1).o);
        ((ChatChannelGreetingManager) aLambdaS25S1100100_32.l1).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S1100100_32 aLambdaS25S1100100_32, Object obj) {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        ((LiveInteractiveAnnieXHelper) aLambdaS25S1100100_32.l1).LJIILIIL("H5_roomStatusChange", json);
        if (((LiveInteractiveAnnieXHelper) aLambdaS25S1100100_32.l1).g != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(((LiveInteractiveAnnieXHelper) aLambdaS25S1100100_32.l1).hashCode());
            sb.append("]notify vs play event, type: ");
            sb.append(aLambdaS25S1100100_32.s0);
            sb.append(", time point: ");
            long j = 60;
            sb.append(aLambdaS25S1100100_32.j2 / j);
            sb.append(':');
            sb.append(aLambdaS25S1100100_32.j2 % j);
            C1636640saB.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(((LiveInteractiveAnnieXHelper) aLambdaS25S1100100_32.l1).hashCode());
            sb2.append("]notify vs play event, data: ");
            sb2.append(json);
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S1100100_32 aLambdaS25S1100100_32, Object obj) {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        ((LiveInteractiveHelper) aLambdaS25S1100100_32.l1).LJIILIIL("H5_roomStatusChange", json);
        if (((LiveInteractiveHelper) aLambdaS25S1100100_32.l1).g != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(((LiveInteractiveHelper) aLambdaS25S1100100_32.l1).hashCode());
            sb.append("]notify vs play event, type: ");
            sb.append(aLambdaS25S1100100_32.s0);
            sb.append(", time point: ");
            long j = 60;
            sb.append(aLambdaS25S1100100_32.j2 / j);
            sb.append(':');
            sb.append(aLambdaS25S1100100_32.j2 % j);
            C1636640saB.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(((LiveInteractiveHelper) aLambdaS25S1100100_32.l1).hashCode());
            sb2.append("]notify vs play event, data: ");
            sb2.append(json);
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S1100100_32 aLambdaS25S1100100_32, Object obj) {
        boolean z;
        boolean z2;
        int i;
        long j;
        int i2;
        C1576910r1q c1576910r1qXl;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIb1;
        long canDelTime;
        IInfoResponse iInfoResponse = (IInfoResponse) obj;
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS25S1100100_32.j2;
        VipRepository vipRepository = (VipRepository) aLambdaS25S1100100_32.l1;
        String userId = vipRepository.j;
        String str = vipRepository.i;
        Intrinsics.checkNotNullExpressionValue(str, "access$getAnchorId$p(...)");
        long j2 = ((VipRepository) aLambdaS25S1100100_32.l1).h;
        String source = aLambdaS25S1100100_32.s0;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(Long.valueOf(jUptimeMillis));
        JSONObject jSONObjectLJIIJJI = C1640310sg6.LJIIJJI(Long.valueOf(j2), str);
        C1640310sg6.LJIJI("source", source, jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_subscribe_info_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response emoji status: ");
        sb.append(iInfoResponse.getEmojiStatus());
        ALogger.d("VipRepository", StringBuilderCache.release(sb));
        VipRepository vipRepository2 = (VipRepository) aLambdaS25S1100100_32.l1;
        IMainInfoResponse iMainInfoResponse = (IMainInfoResponse) iInfoResponse.castTo(IMainInfoResponse.class);
        String str2 = aLambdaS25S1100100_32.s0;
        vipRepository2.getClass();
        List<IEmoji> emojiList = iMainInfoResponse.getEmojiList();
        if (emojiList == null) {
            emojiList = new ArrayList<>();
        }
        if (((int) iMainInfoResponse.getEmojiStatus()) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!vipRepository2.d.Cs() && !vipRepository2.d.PX0()) {
            z2 = false;
        } else {
            z2 = true;
        }
        Iterator<IEmoji> it = emojiList.iterator();
        while (it.hasNext()) {
            it.next().setLock(z);
        }
        if (iMainInfoResponse.isMember() && Intrinsics.areEqual("emoji", str2) && !emojiList.isEmpty()) {
            InterfaceC1576830r1i interfaceC1576830r1iLIZIZ = C1635710sYg.LIZ(vipRepository2.a).LIZIZ();
            if (interfaceC1576830r1iLIZIZ != null && (c1576910r1qXl = interfaceC1576830r1iLIZIZ.Xl()) != null) {
                List<Long> list = c1576910r1qXl.LIZ;
                HashMap map = new HashMap();
                Iterator<Long> it2 = list.iterator();
                while (it2.hasNext()) {
                    map.put(Long.valueOf(it2.next().longValue()), Boolean.TRUE);
                }
                boolean z3 = false;
                for (IEmoji iEmoji : emojiList) {
                    Intrinsics.checkNotNullParameter(iEmoji, "<this>");
                    IMainEmoji iMainEmoji = (IMainEmoji) iEmoji.castToOrNull(IMainEmoji.class);
                    if (iMainEmoji != null) {
                        canDelTime = iMainEmoji.getCanDelTime();
                    } else {
                        canDelTime = 0;
                    }
                    if (canDelTime + 518400 >= System.currentTimeMillis() / 1000 && !map.containsKey(Long.valueOf(iEmoji.getId()))) {
                        iEmoji.setNew(true);
                        z3 = true;
                    }
                }
                InterfaceC1576830r1i interfaceC1576830r1iLIZIZ2 = C1635710sYg.LIZ(vipRepository2.a).LIZIZ();
                if (interfaceC1576830r1iLIZIZ2 != null && (interfaceC1162204ZtIb1 = interfaceC1576830r1iLIZIZ2.Ib1()) != null) {
                    interfaceC1162204ZtIb1.setValue(Boolean.valueOf(z3));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<IEmoji> it3 = emojiList.iterator();
                while (it3.hasNext()) {
                    arrayList.add(Long.valueOf(it3.next().getId()));
                }
                InterfaceC1576830r1i interfaceC1576830r1iLIZIZ3 = C1635710sYg.LIZ(vipRepository2.a).LIZIZ();
                if (interfaceC1576830r1iLIZIZ3 != null) {
                    interfaceC1576830r1iLIZIZ3.DP0(new C1576910r1q(arrayList, 2));
                }
            }
        }
        PropertyOwner<C1584160rDX> propertyOwner = vipRepository2.k;
        int emojiStatus = (int) iMainInfoResponse.getEmojiStatus();
        boolean zIsMember = iMainInfoResponse.isMember();
        int memberType = iMainInfoResponse.getMemberType();
        boolean entrance = iMainInfoResponse.getEntrance();
        boolean entranceTab = iMainInfoResponse.getEntranceTab();
        C0AY7 emojiTabInfo = iMainInfoResponse.getEmojiTabInfo();
        C2553709sq userData = iMainInfoResponse.getUserData();
        if (userData != null) {
            i = userData.b;
        } else {
            i = 0;
        }
        C2553709sq userData2 = iMainInfoResponse.getUserData();
        if (userData2 != null) {
            j = userData2.a;
        } else {
            j = 0;
        }
        C2474309g2 anchorData = iMainInfoResponse.getAnchorData();
        if (anchorData != null) {
            i2 = anchorData.a;
        } else {
            i2 = 0;
        }
        propertyOwner.LIZJ(new C1584160rDX(emojiList, emojiStatus, zIsMember, memberType, entrance, entranceTab, emojiTabInfo, z2, i, j, i2, 512));
        if (vipRepository2.b.isAnchor()) {
            ((Map) C1649360suh.LIZJ.getValue(null, C1649360suh.LIZ[1])).put(vipRepository2.i, Boolean.valueOf(iMainInfoResponse.getEntrance()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1100100_32(LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveInteractiveAnnieXHelper;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1100100_32(LiveInteractiveHelper liveInteractiveHelper, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveInteractiveHelper;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1100100_32(long j, VipRepository vipRepository, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = vipRepository;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1100100_32(long j, String str, ChatChannelGreetingManager chatChannelGreetingManager, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = chatChannelGreetingManager;
    }
}
