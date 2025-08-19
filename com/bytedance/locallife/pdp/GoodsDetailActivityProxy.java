package com.bytedance.locallife.pdp;

import X.C1015650cQa;
import X.C1015820cQr;
import X.C1511800pKp;
import X.C1511810pKq;
import X.C16GP;
import X.C16MD;
import X.C16ME;
import X.C16PK;
import X.C1915930zqe;
import X.C20645915jq;
import X.C20810216Or;
import X.InterfaceC1914350zo6;
import X.InterfaceC1916590zri;
import Y.AObserverS235S0100000_1;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class GoodsDetailActivityProxy extends C20645915jq implements C16ME {
    public final Lazy b;

    @Override // X.C16ME
    public final void LLIL() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    @Override // X.C20645915jq
    public final void LJ() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            ImmersionBar.with(fragmentActivity).destroy();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailActivityProxy(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 82));
    }

    @Override // X.C20645915jq
    public final void LIZLLL(Bundle bundle) {
        Uri data;
        Uri data2;
        Uri data3;
        String queryParameter;
        String stringExtra;
        Uri data4;
        String stringExtra2;
        String queryParameter2;
        String stringExtra3;
        Uri data5;
        Uri data6;
        Uri data7;
        C1915930zqe<Boolean> c1915930zqe;
        Uri data8;
        String stringExtra4;
        Bundle extras;
        String string;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            C20810216Or c20810216Or = C20810216Or.LIZ;
            Intent intent = fragmentActivity.getIntent();
            if (intent != null) {
                data = intent.getData();
            } else {
                data = null;
            }
            InterfaceC1916590zri interfaceC1916590zriL3 = c20810216Or.LIZ(C16GP.LIZIZ(data)).L3();
            Intent intent2 = fragmentActivity.getIntent();
            if (intent2 != null) {
                data2 = intent2.getData();
            } else {
                data2 = null;
            }
            if (interfaceC1916590zriL3.LIZ(fragmentActivity, data2)) {
                fragmentActivity.finish();
                return;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            InterfaceC1914350zo6 interfaceC1914350zo6LJJJIL = HostServiceUtilsKt.LJJJIL();
            Intent intent3 = fragmentActivity.getIntent();
            if (intent3 != null) {
                data3 = intent3.getData();
            } else {
                data3 = null;
            }
            interfaceC1914350zo6LJJJIL.LIZIZ(C16GP.LIZIZ(data3), new ALambdaS888S0100000_4(booleanRef, 104));
            if (booleanRef.element) {
                ToastUtils.LIZ(fragmentActivity, "跳转商详的schema中biz_code不合法, 请联系张孝宗处理该问题", 1);
                fragmentActivity.finish();
                return;
            }
            String str = "unknown";
            if (C16PK.LIZIZ()) {
                C1015820cQr.LIZLLL(fragmentActivity, "a2552.b9338");
                Intent intent4 = fragmentActivity.getIntent();
                if (intent4 != null && (extras = intent4.getExtras()) != null && (string = extras.getString("biz_code")) != null) {
                    str = string;
                }
                C1015820cQr.LJ(fragmentActivity, str);
            } else {
                Intent intent5 = fragmentActivity.getIntent();
                if (intent5 != null && (data6 = intent5.getData()) != null) {
                    queryParameter = data6.getQueryParameter("source_btm_token");
                } else {
                    queryParameter = null;
                }
                Intent intent6 = fragmentActivity.getIntent();
                if (intent6 != null) {
                    stringExtra = intent6.getStringExtra("source_btm_token");
                } else {
                    stringExtra = null;
                }
                if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) {
                    queryParameter = stringExtra;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intent intent7 = fragmentActivity.getIntent();
                if (intent7 != null) {
                    data4 = intent7.getData();
                } else {
                    data4 = null;
                }
                String strLIZIZ = C16GP.LIZIZ(data4);
                Intent intent8 = fragmentActivity.getIntent();
                if (intent8 != null) {
                    stringExtra2 = intent8.getStringExtra("biz_code");
                } else {
                    stringExtra2 = null;
                }
                if ((strLIZIZ == null || StringsKt__StringsKt.isBlank(strLIZIZ)) && (strLIZIZ = stringExtra2) == null) {
                    strLIZIZ = "unknown";
                }
                linkedHashMap.put("biz_code", strLIZIZ);
                Intent intent9 = fragmentActivity.getIntent();
                if (intent9 != null && (data5 = intent9.getData()) != null) {
                    queryParameter2 = data5.getQueryParameter("activity_id");
                } else {
                    queryParameter2 = null;
                }
                Intent intent10 = fragmentActivity.getIntent();
                if (intent10 != null) {
                    stringExtra3 = intent10.getStringExtra("activity_id");
                } else {
                    stringExtra3 = null;
                }
                if ((queryParameter2 != null && !StringsKt__StringsKt.isBlank(queryParameter2)) || (queryParameter2 = stringExtra3) != null) {
                    str = queryParameter2;
                }
                linkedHashMap.put("life_product_id", str);
                C1015650cQa.LJIIIIZZ("a2552.b9338", queryParameter, fragmentActivity, linkedHashMap);
            }
            FrameLayout frameLayout = new FrameLayout(fragmentActivity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setId(R.id.t2k);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.locallife.pdp.GoodsDetailActivityProxy.onCreate()");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(fragmentActivity, frameLayout);
            FragmentActivity fragmentActivity2 = this.a;
            if (fragmentActivity2 != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivity2);
                immersionBarWith.autoDarkModeEnable(false);
                immersionBarWith.statusBarColor(R.color.BGReverse);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.fitsSystemWindows(true);
                immersionBarWith.init();
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (supportFragmentManager != null && supportFragmentManager.findFragmentByTag("com.bytedance.locallife.pdp.GoodsDetailPage") == null) {
                Intent intent11 = fragmentActivity.getIntent();
                long longExtra = 0;
                if (intent11 != null) {
                    longExtra = intent11.getLongExtra("launch_timestamps", 0L);
                }
                Intent intent12 = fragmentActivity.getIntent();
                if (intent12 != null) {
                    data8 = intent12.getData();
                } else {
                    data8 = null;
                }
                Intent intent13 = fragmentActivity.getIntent();
                if (intent13 != null) {
                    stringExtra4 = intent13.getStringExtra("dito_trace_session_id");
                } else {
                    stringExtra4 = null;
                }
                GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentLIZ = C1511800pKp.LIZ(new C1511810pKq(longExtra, true, false, data8, null, null, this, stringExtra4, null, 304));
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(frameLayout.getId(), goodsDetailBizContainerFragmentLIZ, "com.bytedance.locallife.pdp.GoodsDetailPage");
                fragmentTransactionBeginTransaction.commit();
            }
            C16MD c16md = (C16MD) this.b.getValue();
            if (c16md != null && (c1915930zqe = c16md.a) != null) {
                c1915930zqe.observe(fragmentActivity, new AObserverS235S0100000_1(fragmentActivity, 2));
            }
            C16MD c16md2 = (C16MD) this.b.getValue();
            if (c16md2 != null) {
                Intent intent14 = fragmentActivity.getIntent();
                if (intent14 != null) {
                    data7 = intent14.getData();
                } else {
                    data7 = null;
                }
                c16md2.b = data7;
            }
        }
    }
}
