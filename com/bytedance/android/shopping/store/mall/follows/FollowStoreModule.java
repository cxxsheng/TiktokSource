package com.bytedance.android.shopping.store.mall.follows;

import X.C0NJ7;
import X.C0NKF;
import X.C0NKO;
import X.C596120NJn;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreSearchPresenter;
import com.bytedance.android.shopping.store.mall.follows.presenter.FollowStorePresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class FollowStoreModule extends QUIModule {
    public final Fragment a;
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FollowStoreModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new FollowStorePresenter(this.a));
        final Fragment fragment = this.a;
        qGroupPresenter.add(new C0NKO<C0NKF>(fragment) { // from class: X.0NJj
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C0NKF.class, fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        });
        final Fragment fragment2 = this.a;
        qGroupPresenter.add(new BaseFollowStoreSearchPresenter<C0NKF>(fragment2) { // from class: X.0NJC
            @Override // com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreSearchPresenter
            public final Map<String, Object> LLJJL() {
                Object objCreateFailure;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("btm_ab", ((LinkedHashMap) LLJL().k).get("btm_key"));
                linkedHashMap.put("skin", ((LinkedHashMap) LLJL().k).get("skin_info"));
                linkedHashMap.put("theme", ((LinkedHashMap) LLJL().k).get("app_theme"));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("previous_page", ((LinkedHashMap) LLJL().k).get("previous_page"));
                    objCreateFailure = jSONObject.put("ecom_scene_id", ((LinkedHashMap) LLJL().k).get("ecom_scene_id"));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.pre.fol49", "buini1d", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                JSONObject jSONObject2 = new JSONObject();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = jSONObject2;
                }
                linkedHashMap.put("log_extra", objCreateFailure);
                return linkedHashMap;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2, C0NKF.class, true);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }
        });
        final Fragment fragment3 = this.a;
        qGroupPresenter.add(new C0NJ7<C0NKF>(fragment3) { // from class: X.0NJA
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C0NKF.class, fragment3);
                Intrinsics.checkNotNullParameter(fragment3, "fragment");
            }
        });
        final Fragment fragment4 = this.a;
        qGroupPresenter.add(new C596120NJn<C0NKF>(fragment4) { // from class: X.0NJk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C0NKF.class, fragment4);
                Intrinsics.checkNotNullParameter(fragment4, "fragment");
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowStoreModule(Fragment fragment, View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = fragment;
        this.b = rootView;
    }
}
