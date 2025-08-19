package kotlin.jvm.internal;

import X.C2339441Gb5;
import X.C2339531GbE;
import X.C2346411GmK;
import X.C2347371Gns;
import X.C2350161GsN;
import X.InterfaceC1702306eo;
import X.InterfaceC2362161HRz;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.host.api.location.IECLocateCallback;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.livesdk.livecommerce.room.coupon.AutoApplyCoupon;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS225S1100000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS225S1100000_51.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS225S1100000_51.l1).c;
        c2350161GsN.a.setDecryptionKey(aLambdaS225S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS225S1100000_51.l1).c;
        c2350161GsN.a.setDirectURL(aLambdaS225S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS225S1100000_51.l1).c;
        c2350161GsN.a.setLocalURL(aLambdaS225S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        DuxToast.showText((Context) aLambdaS225S1100000_51.l1, aLambdaS225S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            value.e(aLambdaS225S1100000_51.s0, StackTraceUtils.getStackTraceString((Throwable) aLambdaS225S1100000_51.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        int iHashCode;
        TTVideoPlayerManager tTVideoPlayerManager = (TTVideoPlayerManager) aLambdaS225S1100000_51.l1;
        C2350161GsN c2350161GsN = tTVideoPlayerManager.c;
        String str = aLambdaS225S1100000_51.s0;
        String str2 = tTVideoPlayerManager.h;
        if (str2 != null) {
            iHashCode = str2.hashCode();
        } else {
            iHashCode = 0;
        }
        String strValueOf = String.valueOf(iHashCode);
        c2350161GsN.a.setIntOption(BalanceExecutionNormalLow.ID, 1);
        c2350161GsN.a.setIntOption(21, 1);
        c2350161GsN.a.setDirectUrlUseDataLoader(str, strValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onPrepare(ePPlayController.d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            InterfaceC2362161HRz next = it.next();
            next.onVideoCompleted(ePPlayController.d, str);
            EPVideoStateInquirer ePVideoStateInquirer = ePPlayController.d;
            if (ePVideoStateInquirer.LIZLLL.LJII) {
                next.onVideoReplay(ePVideoStateInquirer, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        ((EPPlayController) aLambdaS225S1100000_51.l1).LJIIJ();
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onVideoPause(ePPlayController.d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onVideoPlay(ePPlayController.d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onVideoRelease(ePPlayController.d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onVideoResume(ePPlayController.d, str);
        }
        ((EPPlayController) aLambdaS225S1100000_51.l1).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS225S1100000_51 aLambdaS225S1100000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS225S1100000_51.l1;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS225S1100000_51.s0;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onVideoStop(ePPlayController.d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS225S1100000_51 aLambdaS225S1100000_51) throws JSONException {
        String str;
        String str2;
        ECLocation locationFromCache;
        Set<String> setLIZ;
        AddressSDK addressSDK = AddressSDK.LIZ;
        final String str3 = aLambdaS225S1100000_51.s0;
        final Function1 function1 = (Function1) aLambdaS225S1100000_51.l1;
        C2339441Gb5 c2339441Gb5 = AddressSDK.LIZIZ;
        if (c2339441Gb5.LIZIZ.LIZIZ == null) {
            if (!Intrinsics.areEqual(AddressSDK.LJIIIIZZ, Boolean.FALSE)) {
                AddressSDK.LJFF(addressSDK, "refresh", null, false, null, 30);
            }
        } else {
            boolean zLJIILL = AddressSDK.LJIILL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start update cycle: isLocationEnabled=");
            sb.append(zLJIILL);
            final boolean z = false;
            AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
            if (!zLJIILL) {
                if (c2339441Gb5.LIZIZ.LIZ < C2339531GbE.LJIIIZ() && c2339441Gb5.LIZJ.LIZIZ == null) {
                    AddressSDK.LJFF(addressSDK, "", null, false, null, 30);
                }
            } else {
                if (!ECSettingKeys.getECOM_ADDRESS_SDK_ENABLE_LOCATE_OPT() || ((setLIZ = c2339441Gb5.LJI.LIZLLL().LIZ()) != null && CollectionsKt___CollectionsKt.contains(setLIZ, str3))) {
                    z = true;
                    str = "bpea-ecom_address_sdk_trylocate";
                    str2 = "wwac";
                } else {
                    str = "bpea-ecom_address_sdk_trylocate_only_cache";
                    str2 = "auom";
                }
                IECLocateCallback iECLocateCallback = new IECLocateCallback() { // from class: X.1Gb8
                    @Override // com.bytedance.android.ec.host.api.location.IECLocateCallback
                    public final void onFailure(Throwable reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        AddressSDK addressSDK2 = AddressSDK.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("locate fail:");
                        sb2.append(reason.getMessage());
                        sb2.append(" isCacheFirst=");
                        sb2.append(z);
                        sb2.append(" curBtm=");
                        sb2.append(str3);
                        AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                    }

                    @Override // com.bytedance.android.ec.host.api.location.IECLocateCallback
                    public final void onSuccess(ECLocation eCLocation) {
                        float fLIZ;
                        C2339441Gb5 c2339441Gb52 = AddressSDK.LIZIZ;
                        int iLIZIZ = c2339441Gb52.LJI.LIZIZ().LIZIZ();
                        ECLocation eCLocation2 = c2339441Gb52.LJIIJJI;
                        if (eCLocation != null && eCLocation2 != null) {
                            fLIZ = C2339531GbE.LIZ(eCLocation2, eCLocation);
                        } else {
                            fLIZ = 0.0f;
                        }
                        AddressSDK addressSDK2 = AddressSDK.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("locate success:distance=");
                        sb2.append(fLIZ);
                        sb2.append(" isCacheFirst=");
                        sb2.append(z);
                        sb2.append(" curBtm=");
                        sb2.append(str3);
                        AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                        if (eCLocation2 == null || fLIZ > iLIZIZ) {
                            AddressSDK.LJFF(addressSDK2, "location_change", null, false, null, 30);
                            c2339441Gb52.LJIIJJI = eCLocation;
                        }
                        if (eCLocation != null) {
                            AddressSDK.LJIIIZ = eCLocation;
                        }
                        Function1<ECLocation, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(eCLocation);
                        }
                    }
                };
                if (z) {
                    IHostLocationService iHostLocationServiceLJIIJ = AddressSDK.LJIIJ();
                    if (iHostLocationServiceLJIIJ != null) {
                        iHostLocationServiceLJIIJ.tryToLocate(str, str2, iECLocateCallback);
                    }
                } else {
                    IHostLocationService iHostLocationServiceLJIIJ2 = AddressSDK.LJIIJ();
                    if (iHostLocationServiceLJIIJ2 != null && (locationFromCache = iHostLocationServiceLJIIJ2.getLocationFromCache(str, str2)) != null) {
                        iECLocateCallback.onSuccess(locationFromCache);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS225S1100000_51 aLambdaS225S1100000_51) throws JSONException {
        String string;
        InterfaceC1702306eo<Integer> interfaceC1702306eoOl1;
        String strLIZ = EComABUtils.getShortTouchCouponLynxConfig().LIZ();
        if (strLIZ == null) {
            strLIZ = C2347371Gns.LJI;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
        AutoApplyCoupon autoApplyCoupon = (AutoApplyCoupon) aLambdaS225S1100000_51.l1;
        String str = aLambdaS225S1100000_51.s0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("roomID", autoApplyCoupon.LIZLLL.LJJJJJL());
        jSONObject.put("UID", autoApplyCoupon.LIZLLL.LJJJJI());
        jSONObject.put("secUID", autoApplyCoupon.LIZLLL.LJJJJIZL());
        C2346411GmK c2346411GmKLJIILLIIL = autoApplyCoupon.LIZLLL.LJIILLIIL();
        if (c2346411GmKLJIILLIIL == null || (interfaceC1702306eoOl1 = c2346411GmKLJIILLIIL.ol1()) == null || (string = Integer.valueOf(interfaceC1702306eoOl1.getValue().intValue()).toString()) == null) {
            string = "";
        }
        jSONObject.put("ecLiveVersion", string);
        jSONObject.put("applyCouponID", str);
        builderBuildUpon.appendQueryParameter("ec_coupon_common_state", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String string2 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "let(...)");
        ECLiveHybridUtil.LIZLLL(((AutoApplyCoupon) aLambdaS225S1100000_51.l1).LIZIZ, string2, null, false, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S1100000_51(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S1100000_51(AutoApplyCoupon autoApplyCoupon, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = autoApplyCoupon;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S1100000_51(String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S1100000_51(TTVideoPlayerManager tTVideoPlayerManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTVideoPlayerManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S1100000_51(EPPlayController ePPlayController, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = ePPlayController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S1100000_51(String str, String str2, Function1<? super ECLocation, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }
}
