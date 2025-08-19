package kotlin.jvm.internal;

import X.C07UR;
import X.C15976067f;
import X.C1678306aw;
import X.C1912607Uj;
import X.C941030aUE;
import X.InterfaceC1916807Vz;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.SubscribeAuthenticationAbility;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS13S1101000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1101000_3 aLambdaS13S1101000_3, Object obj) {
        C1678306aw it = (C1678306aw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS13S1101000_3.s0;
        HashMap mapLIZ = ReplayCommentStatisticLog.LIZ((DataCenter) aLambdaS13S1101000_3.l1);
        mapLIZ.put("vs_icon_is_grey", String.valueOf(aLambdaS13S1101000_3.i2));
        it.LIZ(str, mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1101000_3 aLambdaS13S1101000_3, Object obj) {
        Long l = (Long) obj;
        RoomCenterDialog roomCenterDialog = ((C15976067f) aLambdaS13S1101000_3.l1).c;
        if (roomCenterDialog != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS13S1101000_3.s0);
            sb.append('(');
            long j = aLambdaS13S1101000_3.i2;
            Intrinsics.checkNotNull(l);
            sb.append((j - l.longValue()) - 1);
            sb.append("s)");
            roomCenterDialog.updateCenterButton(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS13S1101000_3 aLambdaS13S1101000_3, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        T t2 = c941030aUE.data;
        if (t2 != 0) {
            InterfaceC1916807Vz interfaceC1916807Vz = ((SubscribeAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
            if (interfaceC1916807Vz != null) {
                interfaceC1916807Vz.LIZ((PaidLivePingV2Response) t2);
            }
            SubscribeAuthenticationAbility subscribeAuthenticationAbility = (SubscribeAuthenticationAbility) aLambdaS13S1101000_3.l1;
            PaidLivePingV2Response paidLivePingV2Response = (PaidLivePingV2Response) c941030aUE.data;
            if (paidLivePingV2Response != null) {
                paidLivePingV2Response.LIZ(aLambdaS13S1101000_3.s0);
            } else {
                paidLivePingV2Response = null;
            }
            subscribeAuthenticationAbility.LJFF(paidLivePingV2Response);
        } else {
            InterfaceC1916807Vz interfaceC1916807Vz2 = ((SubscribeAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
            if (interfaceC1916807Vz2 != null) {
                interfaceC1916807Vz2.onError(new RuntimeException("null data"));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S1101000_3 aLambdaS13S1101000_3, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        T t2 = c941030aUE.data;
        if (t2 != 0) {
            InterfaceC1916807Vz interfaceC1916807Vz = ((PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
            if (interfaceC1916807Vz != null) {
                interfaceC1916807Vz.LIZ((PaidLivePingV2Response) t2);
            }
            PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1;
            PaidLivePingV2Response paidLivePingV2Response = (PaidLivePingV2Response) c941030aUE.data;
            if (paidLivePingV2Response != null) {
                paidLivePingV2Response.LIZ(aLambdaS13S1101000_3.s0);
            } else {
                paidLivePingV2Response = null;
            }
            paidRoomAuthenticationAbility.LJFF(paidLivePingV2Response);
        } else {
            InterfaceC1916807Vz interfaceC1916807Vz2 = ((PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
            if (interfaceC1916807Vz2 != null) {
                interfaceC1916807Vz2.onError(new RuntimeException("null data"));
            }
        }
        ((PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1).e = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S1101000_3 aLambdaS13S1101000_3, Object obj) {
        C07UR c07ur;
        Throwable th = (Throwable) obj;
        if (!(th instanceof NetworkNotAvailabeException) && (c07ur = ((PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1).c.LIZ) != null) {
            C07UR.LIZJ(c07ur, new C1912607Uj(aLambdaS13S1101000_3.s0, null));
        }
        InterfaceC1916807Vz interfaceC1916807Vz = ((PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
        if (interfaceC1916807Vz != null) {
            Intrinsics.checkNotNull(th);
            interfaceC1916807Vz.onError(th);
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) aLambdaS13S1101000_3.l1;
        paidRoomAuthenticationAbility.e = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping error! type : ");
        sb.append(aLambdaS13S1101000_3.i2);
        sb.append(" , ");
        sb.append(th.getMessage());
        paidRoomAuthenticationAbility.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S1101000_3 aLambdaS13S1101000_3, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        T t2 = c941030aUE.data;
        if (t2 != 0) {
            InterfaceC1916807Vz interfaceC1916807Vz = ((PrivilegeAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
            if (interfaceC1916807Vz != null) {
                interfaceC1916807Vz.LIZ((PaidLivePingV2Response) t2);
            }
            PrivilegeAuthenticationAbility privilegeAuthenticationAbility = (PrivilegeAuthenticationAbility) aLambdaS13S1101000_3.l1;
            PaidLivePingV2Response paidLivePingV2Response = (PaidLivePingV2Response) c941030aUE.data;
            if (paidLivePingV2Response != null) {
                paidLivePingV2Response.LIZ(aLambdaS13S1101000_3.s0);
                paidLivePingV2Response.i = privilegeAuthenticationAbility.a.getSceneEnum().getPaidLiveTypeInt();
            } else {
                paidLivePingV2Response = null;
            }
            privilegeAuthenticationAbility.LJFF(paidLivePingV2Response);
        } else {
            InterfaceC1916807Vz interfaceC1916807Vz2 = ((PrivilegeAuthenticationAbility) aLambdaS13S1101000_3.l1).d;
            if (interfaceC1916807Vz2 != null) {
                interfaceC1916807Vz2.onError(new RuntimeException("null data"));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1101000_3(PaidRoomAuthenticationAbility paidRoomAuthenticationAbility, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = paidRoomAuthenticationAbility;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1101000_3(SubscribeAuthenticationAbility subscribeAuthenticationAbility, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = subscribeAuthenticationAbility;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1101000_3(C15976067f c15976067f, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c15976067f;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1101000_3(PaidRoomAuthenticationAbility paidRoomAuthenticationAbility, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = paidRoomAuthenticationAbility;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1101000_3(String str, DataCenter dataCenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = dataCenter;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1101000_3(PrivilegeAuthenticationAbility privilegeAuthenticationAbility, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = privilegeAuthenticationAbility;
        this.i2 = i;
        this.s0 = str;
    }
}
