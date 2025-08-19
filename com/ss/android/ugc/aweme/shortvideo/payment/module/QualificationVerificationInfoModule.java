package com.ss.android.ugc.aweme.shortvideo.payment.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ChargePermissonInfo;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class QualificationVerificationInfoModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "QualificationVerificationInfoModule";
    }

    public QualificationVerificationInfoModule() {
        super(R.id.iwy);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new QFragmentPresenter(fragment) { // from class: X.0ViN
                public C0TGR a;
                public C0VXX b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onBind(QModel qModel) {
                    C0TGR c0tgr;
                    Map<? extends String, ? extends String> mobDatas;
                    PaymentChargePermissionResponse paymentChargePermissionResponse;
                    HashMap<String, String> map;
                    ArrayList<ChargePermissonInfo> permissionInfos = null;
                    if ((qModel instanceof C0TGR) && (c0tgr = (C0TGR) qModel) != null) {
                        this.a = c0tgr;
                        this.b = new C0VXX(getFragment());
                        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.vp6).viewNullable();
                        if (recyclerView != null) {
                            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
                            recyclerView.setAdapter(this.b);
                            C0VXX c0vxx = this.b;
                            if (c0vxx != null) {
                                C0TGR c0tgr2 = this.a;
                                if (c0tgr2 == null || (map = c0tgr2.b) == null || (mobDatas = MapsKt__MapsKt.toMap(map)) == null) {
                                    mobDatas = MapsKt__MapsKt.emptyMap();
                                }
                                C0TGR c0tgr3 = this.a;
                                if (c0tgr3 != null && (paymentChargePermissionResponse = c0tgr3.a) != null) {
                                    permissionInfos = paymentChargePermissionResponse.getPermissionInfos();
                                }
                                Intrinsics.checkNotNullParameter(mobDatas, "mobDatas");
                                if (permissionInfos != null) {
                                    c0vxx.b.clear();
                                    c0vxx.b.addAll(permissionInfos);
                                    Map<String, String> map2 = c0vxx.c;
                                    if (map2 != null) {
                                        ((LinkedHashMap) map2).clear();
                                    }
                                    Map<String, String> map3 = c0vxx.c;
                                    if (map3 != null) {
                                        map3.putAll(mobDatas);
                                    }
                                    c0vxx.notifyDataSetChanged();
                                }
                            }
                        }
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2087, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
