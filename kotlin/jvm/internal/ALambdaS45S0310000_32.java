package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.C1588470rKU;
import X.C1644670sn8;
import X.C1644680sn9;
import X.C1647600srr;
import X.C2005707me;
import X.C21155217jn;
import X.InterfaceC21151817jF;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class ALambdaS45S0310000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0310000_32 aLambdaS45S0310000_32) {
        C1588470rKU.LJFF(C1588470rKU.LIZ(aLambdaS45S0310000_32.z3, (AbstractC1587520rIx) aLambdaS45S0310000_32.l1, ((TextMessageRenderViewHolder) aLambdaS45S0310000_32.l2).d), (View) aLambdaS45S0310000_32.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0310000_32 aLambdaS45S0310000_32) {
        final JSONObject jSONObject = (JSONObject) ((C1647600srr) aLambdaS45S0310000_32.l2).c.get("data_gift_send_extra", (String) new JSONObject());
        IService service = ServiceManager.getService(IRechargeService.class);
        Intrinsics.checkNotNull(service);
        Context context = (Context) ((Ref.ObjectRef) aLambdaS45S0310000_32.l0).element;
        C21155217jn c21155217jn = (C21155217jn) aLambdaS45S0310000_32.l1;
        final boolean z = aLambdaS45S0310000_32.z3;
        final C1647600srr c1647600srr = (C1647600srr) aLambdaS45S0310000_32.l2;
        ((IRechargeService) service).showRechargeDialogFragment(context, c21155217jn, new InterfaceC21151817jF() { // from class: X.0srv
            @Override // X.InterfaceC21151817jF
            public final /* synthetic */ void LIZIZ(int i, int i2, long j) {
            }

            @Override // X.InterfaceC21151817jF
            public final void LIZ() {
                InterfaceC1162704Zy<Boolean> interfaceC1162704ZyIl1;
                if (!z) {
                    return;
                }
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162704ZyIl1 = giftContextLIZIZ.Il1()) != null) {
                    interfaceC1162704ZyIl1.setValue(Boolean.TRUE);
                }
                C1647600srr c1647600srr2 = c1647600srr;
                Bundle bundle = new Bundle();
                bundle.putString("gift_show_from", "recharge_panel");
                JSONObject jSONObject2 = jSONObject;
                c1647600srr2.getClass();
                RxBus rxBusLIZJ = RxBus.LIZJ();
                LocateGiftInfo.Companion.getClass();
                rxBusLIZJ.LIZ(new WannaSendGiftEvent((IBaseUser) null, C1647710ss2.LIZIZ(0), bundle, "", 0, jSONObject2));
            }
        });
        if (aLambdaS45S0310000_32.z3) {
            C1644670sn8.LJFF(new C1644680sn9(0L, 7));
        }
        C2005707me.LIZ(300L, false, new ALambdaS863S0100000_32((C1647600srr) aLambdaS45S0310000_32.l2, 179), 6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S0310000_32(C1647600srr c1647600srr, C1647600srr c1647600srr2, Ref.ObjectRef<FragmentActivity> objectRef, C21155217jn c21155217jn, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = c1647600srr;
        this.l0 = c1647600srr2;
        this.l1 = objectRef;
        this.z3 = c21155217jn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S0310000_32(boolean z, boolean z2, AbstractC1587520rIx<?> abstractC1587520rIx, TextMessageRenderViewHolder textMessageRenderViewHolder, View view) {
        super(0);
        this.$t = view;
        this.z3 = z;
        this.l1 = z2;
        this.l2 = abstractC1587520rIx;
        this.l0 = textMessageRenderViewHolder;
    }
}
