package kotlin.jvm.internal;

import X.AbstractC21243617y3;
import X.C0ZZ2;
import X.C21243417y1;
import X.C902420ZLp;
import X.C947730af2;
import X.C947810afA;
import X.C947890afI;
import X.C947920afL;
import X.C948680agZ;
import X.C948730age;
import X.C948740agf;
import X.C948920agx;
import X.C948980ah3;
import X.C949120ahH;
import X.C957060au5;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.live.base.model.user.ConsumerCentreInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.impl.FeatureService;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.ModifierValue_TextAlign;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.ss.android.ugc.aweme.feed.settings.ECInstantAnchorAddressInfoOpt;
import com.ss.android.ugc.aweme.feed.settings.ECInstantAnchorMockEcomAddress;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS135S0110000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(boolean z, C947730af2 c947730af2, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c947730af2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0110000_22(boolean z, boolean z2, Function0<? extends ArrayList<C947810afA>> function0) {
        super(0);
        this.$t = function0;
        this.z1 = z;
        this.l0 = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS135S0110000_22.l0).getPlayerContext().f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setEnableSr(aLambdaS135S0110000_22.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS135S0110000_22.l0).getPlayerContext().f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setIsPrePlay(aLambdaS135S0110000_22.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        ToastUtil.centerToast("历史回顾已隐藏，仅自己可见");
        C948730age c948730age = (C948730age) aLambdaS135S0110000_22.l0;
        if (c948730age != null) {
            c948730age.LJI.invoke(new ALambdaS32S0010000_22(aLambdaS135S0110000_22.z1, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        C948730age c948730age = (C948730age) aLambdaS135S0110000_22.l0;
        if (c948730age != null) {
            c948730age.LJI.invoke(new ALambdaS32S0010000_22(aLambdaS135S0110000_22.z1, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIJ(new ALambdaS853S0100000_22((C948740agf) aLambdaS135S0110000_22.l0, 48), aLambdaS135S0110000_22.z1));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIJ(new ALambdaS853S0100000_22((C947730af2) aLambdaS135S0110000_22.l0, 68), aLambdaS135S0110000_22.z1));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        String schema;
        ConsumerCentreInfo consumerCentreInfo;
        NewProfileUser newProfileUser = (NewProfileUser) aLambdaS135S0110000_22.l0;
        if (newProfileUser != null && (consumerCentreInfo = newProfileUser.getConsumerCentreInfo()) != null) {
            schema = consumerCentreInfo.getSchema();
        } else {
            schema = null;
        }
        boolean z = true;
        if (StringUtils.isEmpty(schema) || !C957060au5.LIZ() || aLambdaS135S0110000_22.z1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(((C21243417y1) ((AbstractC21243617y3) aLambdaS135S0110000_22.l0)).LIZJ)), TuplesKt.to("end_type", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(aLambdaS135S0110000_22.z1), "run_out"), "close")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        boolean z;
        if (!aLambdaS135S0110000_22.z1) {
            return Boolean.FALSE;
        }
        Function0 function0 = (Function0) aLambdaS135S0110000_22.l0;
        if (function0 != null) {
            if (C948920agx.LJ((ArrayList) function0.invoke()) > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer;
        ArrayList<C948680agZ> paidLive;
        boolean z = false;
        if (aLambdaS135S0110000_22.z1 && ((hTSLivePaidLiveContainer = (HTSLivePaidLiveContainer) ((Function0) aLambdaS135S0110000_22.l0).invoke()) == null || (paidLive = hTSLivePaidLiveContainer.getPaidLive()) == null || paidLive.size() == 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        boolean z;
        if (aLambdaS135S0110000_22.z1 && ((TabItemKey) ((Function0) aLambdaS135S0110000_22.l0).invoke()).getValue() == TabItemKey.History.getValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Feature service init,  initLiveConfig.featureInitOpt: ");
        sb.append(aLambdaS135S0110000_22.z1);
        sb.append(", liveFeatureConfig.initType: ");
        sb.append(((FeatureService) aLambdaS135S0110000_22.l0).liveFeatureConfig.getInitType());
        sb.append(", duration in ");
        sb.append(System.currentTimeMillis() - ((FeatureService) aLambdaS135S0110000_22.l0).startTime);
        sb.append(" ms");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        String schema;
        ConsumerCentreInfo consumerCentreInfo;
        NewProfileUser newProfileUser = (NewProfileUser) aLambdaS135S0110000_22.l0;
        if (newProfileUser != null && (consumerCentreInfo = newProfileUser.getConsumerCentreInfo()) != null) {
            schema = consumerCentreInfo.getSchema();
        } else {
            schema = null;
        }
        boolean z = true;
        if ((!StringUtils.isEmpty(schema) && C957060au5.LIZ()) || aLambdaS135S0110000_22.z1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS135S0110000_22 aLambdaS135S0110000_22) throws JSONException {
        JSONObject jSONObject;
        AddressResult address$default;
        if (((Boolean) ECInstantAnchorAddressInfoOpt.LIZ.getValue()).booleanValue()) {
            if (aLambdaS135S0110000_22.z1) {
                ((Boolean) ECInstantAnchorMockEcomAddress.LIZ.getValue()).booleanValue();
            } else {
                IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, null, null, 0, 7, null)) != null) {
                    jSONObject = address$default.toJSONObject(true, null, null);
                } else {
                    jSONObject = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addressInfo:");
                sb.append(jSONObject);
                ALogger.i("ECInstantAnchorAddressInfoOpt", StringBuilderCache.release(sb));
                if (jSONObject != null) {
                    ((JSONObject) aLambdaS135S0110000_22.l0).put("ecom_address", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(60));
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJIIJ(ModifierValue_TextAlign.Center);
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS135S0110000_22.l0, (Function0<Boolean>) 159))));
        c949120ahHInvoke.LJIIIZ(new ALambdaS63S0010000_22(aLambdaS135S0110000_22.z1, 8));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS135S0110000_22 aLambdaS135S0110000_22) {
        C902420ZLp c902420ZLp;
        float f;
        LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS135S0110000_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstFrame(), isFirstFrame: ");
        sb.append(aLambdaS135S0110000_22.z1);
        C902420ZLp c902420ZLp2 = null;
        LivePlayerClient.log$default(livePlayerClient, StringBuilderCache.release(sb), null, false, 2, null);
        ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS135S0110000_22.l0).getPlayerContext().f2671m;
        if (iTTLivePlayer != null) {
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) aLambdaS135S0110000_22.l0;
            iTTLivePlayer.Q(livePlayerClient2.getPlayerContext().r);
            LiveRequest liveRequest = livePlayerClient2.getPlayerContext().i;
            if (liveRequest != null) {
                f = liveRequest.LJIIJJI;
            } else {
                f = 2.0f;
            }
            iTTLivePlayer.e0(f);
        }
        PlayerEventHub playerEventHub = ((LivePlayerClient) aLambdaS135S0110000_22.l0).getPlayerContext().f;
        boolean z = aLambdaS135S0110000_22.z1;
        LivePlayerClient livePlayerClient3 = (LivePlayerClient) aLambdaS135S0110000_22.l0;
        if (z) {
            C0ZZ2.LIZ(livePlayerClient3.hashCode(), "client-firstframe");
            playerEventHub.LIZJ.LIZ(Boolean.TRUE, "LivePlayerClient onFirstFrame()");
            if (livePlayerClient3.getRenderView() instanceof SurfaceRenderView) {
                livePlayerClient3.setHasFirstFrameCacheForSurfaceView(true);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFirstFrame playerContext.vrEffectInfo:");
            LiveRequest liveRequest2 = livePlayerClient3.getPlayerContext().i;
            if (liveRequest2 != null) {
                c902420ZLp2 = liveRequest2.LJJII;
            }
            sb2.append(c902420ZLp2);
            sb2.append(" applyVrEffect?");
            C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb2));
            LiveRequest liveRequest3 = livePlayerClient3.getPlayerContext().i;
            if (liveRequest3 != null && (c902420ZLp = liveRequest3.LJJII) != null) {
                livePlayerClient3.applyVrEffect(c902420ZLp, false);
            }
        }
        playerEventHub.LJIILJJIL.LIZ(Boolean.TRUE, "LivePlayerClient onFirstFrame()");
        ((LivePlayerClient) aLambdaS135S0110000_22.l0).getStateMachine().LJ(Event.Prepare.FirstFrame.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(AbstractC21243617y3 abstractC21243617y3, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC21243617y3;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0110000_22(Function0 function0, Function0<Boolean> function02, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = function0;
        this.z1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(NewProfileUser newProfileUser, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = newProfileUser;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(LivePlayerClient livePlayerClient, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePlayerClient;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(C948730age c948730age, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c948730age;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(boolean z, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(boolean z, FeatureService featureService, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = featureService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0110000_22(boolean z, C948740agf c948740agf, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c948740agf;
    }
}
