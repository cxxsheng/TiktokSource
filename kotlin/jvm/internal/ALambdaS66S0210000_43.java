package kotlin.jvm.internal;

import X.AbstractC1411960mjn;
import X.C1649330sue;
import X.C1649880svX;
import X.C17OZ;
import X.C17PB;
import X.InterfaceC1641160shT;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Switch;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.RedEnvelopeUpdateResultModel;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.profit.redpacket.RedPacketHybridService;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel.GiftEffectConfigurationViewModelForAnchor;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ALambdaS66S0210000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0210000_43 aLambdaS66S0210000_43, Object obj) {
        InterfaceC1641160shT it = (InterfaceC1641160shT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final Context context = (Context) aLambdaS66S0210000_43.l0;
        final RedPacketHybridService redPacketHybridService = (RedPacketHybridService) aLambdaS66S0210000_43.l1;
        it.registerMethod("redEnvelopeUpdate", new BaseStatefulMethod.Provider() { // from class: com.bytedance.android.live.profit.redpacket.RedPacketHybridService$hybridCardBindBridge$1$1
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1411960mjn<C1649880svX, RedEnvelopeUpdateResultModel>(context, redPacketHybridService.a.getDataCenter(), new ALambdaS980S0100000_43(redPacketHybridService, 41), new ALambdaS927S0100000_43(redPacketHybridService, 201)) { // from class: X.0svW
                    public final Context a;
                    public final Function2<Long, Boolean, Unit> b;
                    public final Function1<Long, Unit> c;
                    public Disposable d;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onDestroy() {
                        Disposable disposable;
                        super.onDestroy();
                        Disposable disposable2 = this.d;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
                            disposable.dispose();
                        }
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                        Disposable disposable;
                        Disposable disposable2 = this.d;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
                            disposable.dispose();
                        }
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj2, CallContext p1) {
                        String strLIZIZ;
                        boolean zLIZ;
                        C1649880svX p0 = (C1649880svX) obj2;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        Intrinsics.checkNotNullParameter(p1, "p1");
                        String strLIZJ = p0.LIZJ();
                        if (strLIZJ != null) {
                            switch (strLIZJ.hashCode()) {
                                case -1335458389:
                                    if (strLIZJ.equals("delete")) {
                                        this.c.invoke(p0.LIZ());
                                        finishWithSuccess();
                                        return;
                                    }
                                    break;
                                case 3267882:
                                    if (strLIZJ.equals("join")) {
                                        C347401Gj c347401Gj = (C347401Gj) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) p0.LIZIZ(), C347401Gj.class);
                                        if (c347401Gj != null) {
                                            zLIZ = c347401Gj.LIZ();
                                        } else {
                                            zLIZ = false;
                                        }
                                        this.b.invoke(p0.LIZ(), Boolean.valueOf(zLIZ));
                                        finishWithSuccess();
                                        return;
                                    }
                                    break;
                                case 12811976:
                                    if (strLIZJ.equals("sendProps")) {
                                        C960010ayq c960010ayq = (C960010ayq) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) p0.LIZIZ(), C960010ayq.class);
                                        if (!TextUtils.isEmpty(c960010ayq.LIZIZ())) {
                                            strLIZIZ = c960010ayq.LIZIZ();
                                        } else {
                                            strLIZIZ = "redpackage";
                                        }
                                        IGiftService iGiftService = (IGiftService) ServiceManager.LJIIJ(IGiftService.class);
                                        long j = 0;
                                        Object[] objArr = 0 == true ? 1 : 0;
                                        Object[] objArr2 = 0 == true ? 1 : 0;
                                        Object[] objArr3 = 0 == true ? 1 : 0;
                                        Object[] objArr4 = 0 == true ? 1 : 0;
                                        Object[] objArr5 = 0 == true ? 1 : 0;
                                        Object[] objArr6 = 0 == true ? 1 : 0;
                                        Object[] objArr7 = 0 == true ? 1 : 0;
                                        Object[] objArr8 = 0 == true ? 1 : 0;
                                        Object[] objArr9 = 0 == true ? 1 : 0;
                                        Object[] objArr10 = 0 == true ? 1 : 0;
                                        Object[] objArr11 = 0 == true ? 1 : 0;
                                        Object[] objArr12 = 0 == true ? 1 : 0;
                                        Object[] objArr13 = 0 == true ? 1 : 0;
                                        Object[] objArr14 = 0 == true ? 1 : 0;
                                        Object[] objArr15 = 0 == true ? 1 : 0;
                                        Object[] objArr16 = 0 == true ? 1 : 0;
                                        Object[] objArr17 = 0 == true ? 1 : 0;
                                        Object[] objArr18 = 0 == true ? 1 : 0;
                                        Object[] objArr19 = 0 == true ? 1 : 0;
                                        Object[] objArr20 = 0 == true ? 1 : 0;
                                        Object[] objArr21 = 0 == true ? 1 : 0;
                                        Object[] objArr22 = 0 == true ? 1 : 0;
                                        Object[] objArr23 = 0 == true ? 1 : 0;
                                        Object[] objArr24 = 0 == true ? 1 : 0;
                                        Object[] objArr25 = 0 == true ? 1 : 0;
                                        Object[] objArr26 = 0 == true ? 1 : 0;
                                        Object[] objArr27 = 0 == true ? 1 : 0;
                                        Object[] objArr28 = 0 == true ? 1 : 0;
                                        Object[] objArr29 = 0 == true ? 1 : 0;
                                        this.d = iGiftService.sendProp(new C1645340soD(c960010ayq.LIZLLL(), SendGiftSource.RedPacketGiftGuide, null, objArr, 0, 0 == true ? 1 : 0, strLIZIZ, objArr2, objArr3, objArr4, 0 == true ? 1 : 0, objArr5, objArr6, 0 == true ? 1 : 0, objArr7, 0 == true ? 1 : 0, true, objArr8, j, objArr9, 0 == true ? 1 : 0, objArr10, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, objArr17, 0 == true ? 1 : 0, j, objArr18, objArr19, 0 == true ? 1 : 0, objArr20, objArr21, objArr22, objArr23, objArr24, objArr25, 0 == true ? 1 : 0, objArr26, objArr27, objArr28, objArr29, -65604, 262143), c960010ayq.LIZ()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 310), 135), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 311), 135));
                                        return;
                                    }
                                    break;
                                case 1682120465:
                                    if (strLIZJ.equals("openRecharge")) {
                                        C21155217jn c21155217jn = new C21155217jn(true, "red_envelope", null, 0L, false, 0, 0, null, null, null, null, "red_envelope", null, 30716);
                                        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
                                        if (fragmentActivityLIZIZ != null) {
                                            ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).showRechargeDialogFragment(fragmentActivityLIZIZ, c21155217jn, (InterfaceC21151817jF) null);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                        finishWithFailure();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(markJoined, "markJoined");
                        Intrinsics.checkNotNullParameter(markRushed, "markRushed");
                        this.a = context;
                        this.b = markJoined;
                        this.c = markRushed;
                    }
                };
            }
        });
        if (aLambdaS66S0210000_43.z2) {
            final RedPacketHybridService redPacketHybridService2 = (RedPacketHybridService) aLambdaS66S0210000_43.l1;
            it.registerMethod("close", new BaseStatelessMethod<JSONObject, Unit>() { // from class: X.17Sd
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final Unit invoke(JSONObject params, CallContext context2) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    redPacketHybridService2.LIZIZ().dismissAllowingStateLoss();
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0210000_43 aLambdaS66S0210000_43, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            GiftRoomEffectSwitchService giftRoomEffectSwitchService = ((C17PB) aLambdaS66S0210000_43.l1).LIZJ;
            if (giftRoomEffectSwitchService != null) {
                giftRoomEffectSwitchService.d = Boolean.valueOf(((Switch) aLambdaS66S0210000_43.l0).isChecked());
            }
            ((Switch) aLambdaS66S0210000_43.l0).setChecked(false);
            C1649330sue.LJJLIIIJL.setValue(null, C1649330sue.LIZ[63], Boolean.TRUE);
            C17PB c17pb = (C17PB) aLambdaS66S0210000_43.l1;
            boolean z = aLambdaS66S0210000_43.z2;
            c17pb.getClass();
            C17PB.LIZJ(z);
            C17OZ.LIZIZ(true);
        } else {
            ((Switch) aLambdaS66S0210000_43.l0).setChecked(true);
            C17OZ.LIZIZ(false);
        }
        GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor = ((C17PB) aLambdaS66S0210000_43.l1).LIZIZ;
        if (giftEffectConfigurationViewModelForAnchor != null) {
            giftEffectConfigurationViewModelForAnchor.bl1(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0210000_43(C17PB c17pb, Switch r4, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c17pb;
        this.l0 = r4;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0210000_43(boolean z, Context context, RedPacketHybridService redPacketHybridService, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = context;
        this.l1 = redPacketHybridService;
    }
}
