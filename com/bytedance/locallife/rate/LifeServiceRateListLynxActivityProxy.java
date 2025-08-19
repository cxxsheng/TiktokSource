package com.bytedance.locallife.rate;

import X.C1490340omD;
import X.C20645915jq;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.screenshot.ScreenShotHelper;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LifeServiceRateListLynxActivityProxy extends C20645915jq {
    public PoiBundle b;
    public Long c;
    public String d;
    public final Lazy e;

    @Override // X.C20645915jq
    public final void LJ() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            ImmersionBar.with(fragmentActivity).destroy();
        }
        String[] strArr = ScreenShotHelper.LIZ;
        ScreenShotHelper.LJ((C1490340omD) this.e.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeServiceRateListLynxActivityProxy(FragmentActivity activityRef) {
        super(activityRef);
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 32));
    }

    @Override // X.C20645915jq
    public final void LIZLLL(Bundle bundle) {
        Serializable serializableExtra;
        PoiBundle poiBundle;
        Long lValueOf;
        long jElapsedRealtime;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(fragmentActivity, R.layout.__res_0x7f0d2d3e);
        }
        Intent intentLIZ = LIZ();
        String stringExtra = null;
        if (intentLIZ != null) {
            serializableExtra = intentLIZ.getSerializableExtra("poi_bundle");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof PoiBundle) {
            poiBundle = (PoiBundle) serializableExtra;
        } else {
            poiBundle = null;
        }
        this.b = poiBundle;
        Intent intentLIZ2 = LIZ();
        if (intentLIZ2 != null) {
            lValueOf = Long.valueOf(intentLIZ2.getLongExtra("activity_create_timestamp", SystemClock.elapsedRealtime()));
        } else {
            lValueOf = null;
        }
        this.c = lValueOf;
        Intent intentLIZ3 = LIZ();
        if (intentLIZ3 != null) {
            stringExtra = intentLIZ3.getStringExtra("life_service_rate_list_router_url");
        }
        this.d = stringExtra;
        FragmentManager fragmentManagerLIZIZ = LIZIZ();
        if (fragmentManagerLIZIZ == null || fragmentManagerLIZIZ.findFragmentByTag("LIFE_SERVICE_RATE_LIST_LYNX_FRAGMENT") == null) {
            Bundle bundle2 = new Bundle();
            Long l = this.c;
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            bundle2.putLong("activity_create_timestamp", jElapsedRealtime);
            bundle2.putString("life_service_rate_list_router_url", this.d);
            bundle2.putSerializable("poi_bundle", this.b);
            LifeServiceRateListLynxFragment.Companion.getClass();
            LifeServiceRateListLynxFragment lifeServiceRateListLynxFragment = new LifeServiceRateListLynxFragment();
            lifeServiceRateListLynxFragment.setArguments(bundle2);
            FragmentManager fragmentManagerLIZIZ2 = LIZIZ();
            if (fragmentManagerLIZIZ2 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManagerLIZIZ2.beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id._3qu_res_0x7f0ac104, lifeServiceRateListLynxFragment, "LIFE_SERVICE_RATE_LIST_LYNX_FRAGMENT");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        FragmentActivity fragmentActivity2 = this.a;
        if (fragmentActivity2 != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivity2);
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
        String[] strArr = ScreenShotHelper.LIZ;
        ScreenShotHelper.LIZ((C1490340omD) this.e.getValue());
    }
}
