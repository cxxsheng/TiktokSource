package com.bytedance.android.window.shop.home.module;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.window.base.repository.vo.WindowAuthorReputationVO;
import com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes7.dex */
public final class ECWindowHeadInfoModule extends ECWindowBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowHeadInfoModule";
    }

    public ECWindowHeadInfoModule() {
        super(R.id.g3w);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInfoPresenterBase() { // from class: X.0Nos
            public final int x = -1;
            public final int y = 654301398;

            @Override // com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase
            public final int k0() {
                return this.y;
            }

            @Override // com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase
            public final int m0() {
                return this.x;
            }

            @Override // com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase
            public final void q0() {
                if (V()) {
                    Function3<? super String, ? super Boolean, ? super String, Unit> function3 = a0().P;
                    if (function3 != null) {
                        function3.invoke("live_cell_head", Boolean.FALSE, null);
                    }
                    s0("store_experience_score_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "1031")));
                    return;
                }
                p0();
                s0("store_experience_score_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "1032")));
            }

            @Override // com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                super.onBind(qModel);
                a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 317), false);
            }

            public final void s0(String str, Map<String, String> map) {
                C609660Nov c609660Nov;
                boolean z;
                String str2;
                String str3;
                String string;
                String str4;
                WindowAuthorReputationVO windowAuthorReputationVO;
                Double score;
                C610290Npw c610290Npw;
                C609660Nov c609660Nov2;
                List<C2246508kO> list;
                C0NP7 value = a0().k.getValue();
                String string2 = null;
                if (value != null) {
                    c609660Nov = value.LIZJ;
                } else {
                    c609660Nov = null;
                }
                C0NP7 value2 = a0().k.getValue();
                if (value2 != null && (c609660Nov2 = value2.LIZJ) != null && c609660Nov2.LJIJJ && c609660Nov != null && (list = c609660Nov.LJIIZILJ) != null && !list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (c609660Nov != null && c609660Nov.LJI != null) {
                    str2 = "101";
                } else {
                    str2 = "102";
                }
                ECWindowViewModel eCWindowViewModelA0 = a0();
                Pair<String, String>[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("store_type", "window");
                if (c609660Nov != null && (c610290Npw = c609660Nov.LJIJ) != null) {
                    str3 = c610290Npw.LIZ;
                } else {
                    str3 = null;
                }
                pairArr[1] = TuplesKt.to("fans_cnt", str3);
                Integer followStatus = a0().i.getFollowStatus();
                if (followStatus != null) {
                    string = followStatus.toString();
                } else {
                    string = null;
                }
                pairArr[2] = TuplesKt.to("follow_status", string);
                pairArr[3] = TuplesKt.to("author_id", a0().i.getAuthorId());
                pairArr[4] = TuplesKt.to("entrance_info", a0().K);
                if (c609660Nov != null && (windowAuthorReputationVO = c609660Nov.LJ) != null && (score = windowAuthorReputationVO.getScore()) != null) {
                    string2 = score.toString();
                }
                pairArr[5] = TuplesKt.to("experience_score", string2);
                if (z) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                pairArr[6] = TuplesKt.to("is_fans_comment", str4);
                pairArr[7] = TuplesKt.to("background_picture_type", str2);
                eCWindowViewModelA0.doEventAction("store_experience_score_click", map, pairArr);
            }
        };
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e54, null);
    }
}
