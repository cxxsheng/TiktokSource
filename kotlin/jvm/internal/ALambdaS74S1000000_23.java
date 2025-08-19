package kotlin.jvm.internal;

import X.C1019490cWm;
import X.C1021260cZd;
import X.C543870LEo;
import X.C968250bC8;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.kmp.live.service.model.KmpFollowPair;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ALambdaS74S1000000_23 extends Lambda implements Function1 {
    public final int $t;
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
    public ALambdaS74S1000000_23(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) throws JSONException {
        ((JSONObject) obj).put("activity_class_name", aLambdaS74S1000000_23.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((C968250bC8) obj).LIZJ, aLambdaS74S1000000_23.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1019490cWm.LIZIZ(aLambdaS74S1000000_23.s0, "preload", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1019490cWm.LIZ(aLambdaS74S1000000_23.s0, "preload", it.getMessage());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        String str;
        KmpFollowPair kmpFollowPair = (KmpFollowPair) obj;
        if (kmpFollowPair != null) {
            str = kmpFollowPair.LIZ;
        } else {
            str = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(str, aLambdaS74S1000000_23.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        return Boolean.valueOf(!TextUtils.equals(((BitRate) obj).getUrlKey(), aLambdaS74S1000000_23.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        String fromUserId;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null) {
            fromUserId = aweme.getFromUserId();
        } else {
            fromUserId = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(fromUserId, aLambdaS74S1000000_23.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        String str;
        C1021260cZd subscribe = (C1021260cZd) obj;
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        if (TextUtils.isEmpty(aLambdaS74S1000000_23.s0)) {
            str = "4";
        } else {
            str = "6";
        }
        subscribe.LJI(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS74S1000000_23 aLambdaS74S1000000_23, Object obj) {
        final Activity poiPopUpAssistActivity = (Activity) obj;
        Intrinsics.checkNotNullParameter(poiPopUpAssistActivity, "poiPopUpAssistActivity");
        String str = aLambdaS74S1000000_23.s0;
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0cUv
            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onClose(IBulletUIComponent component) {
                Intrinsics.checkNotNullParameter(component, "component");
                poiPopUpAssistActivity.finish();
            }
        });
        if (str != null) {
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletSdk.open(poiPopUpAssistActivity, uri, routerOpenConfig, "default_bid");
        }
        return Unit.INSTANCE;
    }
}
