package kotlin.jvm.internal;

import X.C1027390cjW;
import X.C1641606Od;
import android.content.Context;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.host.api.location.IECLocateCallback;
import com.bytedance.android.ec.host.api.location.IECSubmitListener;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ECAIGuideLibra;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import com.ss.android.ugc.aweme.location.AwemeLocationException;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.SubmitListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS80S2100000_42 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S2100000_42 aLambdaS80S2100000_42) throws JSONException {
        JSONObject jSONObject;
        String str;
        String str2 = aLambdaS80S2100000_42.s1;
        if (str2 == null || (jSONObject = C1027390cjW.LJ(str2)) == null) {
            jSONObject = new JSONObject();
        }
        String str3 = aLambdaS80S2100000_42.s0;
        Context context = (Context) aLambdaS80S2100000_42.l2;
        jSONObject.put("ab_param", ECAIGuideLibra.LIZ.getValue());
        jSONObject.put("biz_query_param", str3);
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(context);
        if (shoppingGuideActivityViewModelLIZ != null) {
            str = shoppingGuideActivityViewModelLIZ.a;
        } else {
            str = null;
        }
        jSONObject.putOpt("guide_ui_type", str);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S2100000_42 aLambdaS80S2100000_42) throws JSONException {
        JSONObject jSONObject;
        String str;
        String str2 = aLambdaS80S2100000_42.s1;
        if (str2 == null || (jSONObject = C1027390cjW.LJ(str2)) == null) {
            jSONObject = new JSONObject();
        }
        String str3 = aLambdaS80S2100000_42.s0;
        Context context = (Context) aLambdaS80S2100000_42.l2;
        jSONObject.put("ab_param", ECAIGuideLibra.LIZ.getValue());
        jSONObject.put("biz_query_param", str3);
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(context);
        if (shoppingGuideActivityViewModelLIZ != null) {
            str = shoppingGuideActivityViewModelLIZ.a;
        } else {
            str = null;
        }
        jSONObject.putOpt("guide_ui_type", str);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS80S2100000_42 aLambdaS80S2100000_42) {
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with(aLambdaS80S2100000_42.s1);
        tokenCertWith.auth(aLambdaS80S2100000_42.s0);
        final IECLocateCallback iECLocateCallback = (IECLocateCallback) aLambdaS80S2100000_42.l2;
        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.15Ms
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                iECLocateCallback.onFailure(new AwemeLocationException(locationException));
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                if (locationResult != null) {
                    iECLocateCallback.onSuccess(new ECLocation(locationResult.getLatitude(), locationResult.getLongitude()));
                } else {
                    iECLocateCallback.onFailure(new Throwable("result is null"));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S2100000_42 aLambdaS80S2100000_42) {
        if (ABManager.getInstance().getIntValue(true, "iesec_submit_location_listener", 31744, 1) == 1) {
            SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
            TokenCert tokenCertWith = TokenCert.Companion.with(aLambdaS80S2100000_42.s1);
            tokenCertWith.auth(aLambdaS80S2100000_42.s0);
            final IECSubmitListener iECSubmitListener = (IECSubmitListener) aLambdaS80S2100000_42.l2;
            instance.addSubmitNotificationBeforeInit(tokenCertWith, new SubmitListener() { // from class: X.15Mv
                @Override // com.ss.android.ugc.aweme.location.SubmitListener
                public final void onSubmit(LocationResult locationResult) {
                    Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                    iECSubmitListener.onSubmit(new ECLocation(locationResult.getLatitude(), locationResult.getLongitude()));
                }
            });
        } else {
            SimpleLocationHelper instance2 = SimpleLocationHelper.Companion.getINSTANCE();
            TokenCert tokenCertWith2 = TokenCert.Companion.with(aLambdaS80S2100000_42.s1);
            tokenCertWith2.auth(aLambdaS80S2100000_42.s0);
            final IECSubmitListener iECSubmitListener2 = (IECSubmitListener) aLambdaS80S2100000_42.l2;
            instance2.addSubmitNotification(tokenCertWith2, new SubmitListener() { // from class: X.15Mw
                @Override // com.ss.android.ugc.aweme.location.SubmitListener
                public final void onSubmit(LocationResult locationResult) {
                    Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                    iECSubmitListener2.onSubmit(new ECLocation(locationResult.getLatitude(), locationResult.getLongitude()));
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S2100000_42(String str, String str2, IECLocateCallback iECLocateCallback, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = iECLocateCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S2100000_42(String str, String str2, IECSubmitListener iECSubmitListener, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = iECSubmitListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S2100000_42(String str, String str2, Context context, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = context;
    }
}
