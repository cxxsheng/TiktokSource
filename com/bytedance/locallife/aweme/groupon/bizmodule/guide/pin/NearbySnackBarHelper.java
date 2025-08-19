package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C1003690c7I;
import X.C1003720c7L;
import X.C1009660cGv;
import X.C1351460lAD;
import X.C20744015zf;
import X.C895903Vi;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbySnackBarHelper;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.constants.NearbyConstants$SnackBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbySnackBarHelper {
    public static final NearbySnackBarHelper LIZ = new NearbySnackBarHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(80));
    public static int LIZJ;
    public static Aweme LIZLLL;
    public static Integer LJ;
    public static Map<String, ? extends Object> LJFF;

    public static FragmentActivity LIZ() {
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (activity instanceof IMainActivity) {
                return (FragmentActivity) activity;
            }
        }
        return null;
    }

    public static boolean LIZIZ() {
        String strCurrentSelectTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot") && !Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot_container")) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        C1009660cGv.LIZJ(this);
        EventCenter.registerJsEventSubscriber("lynx_order_pay_fulfilled", (C1003720c7L) LIZIZ.getValue());
        LIZJ = 0;
        C1003690c7I.LIZJ = null;
        LJ = null;
        LIZLLL = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCleanMode(final C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0c7B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                NearbySnackBarHelper nearbySnackBarHelper = NearbySnackBarHelper.LIZ;
                if (NearbySnackBarHelper.LIZIZ() && !event.LIZ && NearbySnackBarHelper.LIZJ == 3) {
                    C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                    Aweme aweme = NearbySnackBarHelper.LIZLLL;
                    FragmentActivity fragmentActivityLIZ = NearbySnackBarHelper.LIZ();
                    Integer num = NearbySnackBarHelper.LJ;
                    Intrinsics.checkNotNull(num);
                    int iIntValue = num.intValue();
                    NearbyConstants$SnackBar.TriggerScene triggerScene = C1003690c7I.LIZJ;
                    if (triggerScene == null || (scene = triggerScene.getScene()) == null) {
                        scene = "";
                    }
                    c2401111IsM.LLJLLL(iIntValue, fragmentActivityLIZ, aweme, "homepage_hot", scene);
                }
            }
        }, 200L);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectPoi(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            C1003690c7I.LIZ(NearbyConstants$SnackBar.TriggerScene.COLLECT_POI);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectItem(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZIZ.optString("eventName"), "awe_favorite_goods_action")) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = event.LIZIZ.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (jSONObjectOptJSONObject.optInt("action") == 1) {
            C1003690c7I.LIZ(NearbyConstants$SnackBar.TriggerScene.COLLECT_ITEM);
        }
    }
}
