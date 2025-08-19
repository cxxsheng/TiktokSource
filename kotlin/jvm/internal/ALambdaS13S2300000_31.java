package kotlin.jvm.internal;

import X.C1556020qU9;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.bridge.ActivityHelperKt;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.InputStream;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS13S2300000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S2300000_31 aLambdaS13S2300000_31, Object obj) {
        C1556020qU9 fill = (C1556020qU9) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.LIZ(aLambdaS13S2300000_31.s1);
        fill.LIZIZ = (Fragment) aLambdaS13S2300000_31.l3;
        fill.LIZJ = (Aweme) aLambdaS13S2300000_31.l2;
        if (AdDataBaseUtilsImpl.LIZ().LJIIIIZZ(aLambdaS13S2300000_31.s0)) {
            fill.LJI = 8;
        }
        int i = ((Ref.IntRef) aLambdaS13S2300000_31.l4).element;
        if (i > 0) {
            fill.LJFF = i;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S2300000_31 aLambdaS13S2300000_31, Object obj) throws JSONException {
        String name;
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("btm", aLambdaS13S2300000_31.s0);
        jSONObject.put("jsb_name", "routePage");
        jSONObject.put("route_type", aLambdaS13S2300000_31.s1);
        String pageUrl = HybridContainerContextManager.INSTANCE.getPageUrl(((XCoreBridgeMethod) aLambdaS13S2300000_31.l3).getContextProviderFactory());
        if (pageUrl != null) {
            jSONObject.put("url", pageUrl);
        }
        Activity activity = ActivityHelperKt.getActivity((View) ((Ref.ObjectRef) aLambdaS13S2300000_31.l4).element);
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        jSONObject.put("activity_name", name);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S2300000_31 aLambdaS13S2300000_31, Object obj) {
        byte[] bytes;
        BulletRLContext resourceContext;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS13S2300000_31.s0, ((BulletCardView) aLambdaS13S2300000_31.l4).getSessionId())) {
            InputStream inputStreamProvideInputStream = it.provideInputStream();
            if (inputStreamProvideInputStream != null && (bytes = ByteStreamsKt.readBytes(inputStreamProvideInputStream)) != null) {
                BulletContext bulletContext = ((BulletCardView) aLambdaS13S2300000_31.l4).getBulletContext();
                if (bulletContext != null && (resourceContext = bulletContext.getResourceContext()) != null) {
                    resourceContext.setResFrom(it.getStatisticFrom());
                }
                ((BulletCardView) aLambdaS13S2300000_31.l4).renderSSRHydrate(bytes, aLambdaS13S2300000_31.s1, (Map<String, ? extends Object>) aLambdaS13S2300000_31.l2);
            } else {
                IBulletLifeCycle iBulletLifeCycle = (IBulletLifeCycle) aLambdaS13S2300000_31.l3;
                if (iBulletLifeCycle != null) {
                    Uri uri = Uri.parse(aLambdaS13S2300000_31.s1);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
                    iBulletLifeCycle.onLoadFail(uri, new Throwable("byte array is null"));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S2300000_31(String str, String str2, BulletCardView bulletCardView, IBulletLifeCycle iBulletLifeCycle, String str3, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l4 = str2;
        this.l3 = bulletCardView;
        this.s1 = iBulletLifeCycle;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S2300000_31(String str, Fragment fragment, Aweme aweme, String str2, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l3 = fragment;
        this.l2 = aweme;
        this.s0 = str2;
        this.l4 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S2300000_31(Ref.ObjectRef objectRef, String str, String str2, XCoreBridgeMethod xCoreBridgeMethod, XBridgeMethod.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l4 = objectRef;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = xCoreBridgeMethod;
        this.l2 = callback;
    }
}
