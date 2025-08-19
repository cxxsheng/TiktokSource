package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow;

import X.AbstractC21647719h2;
import X.C0N6B;
import X.C0N6P;
import X.C0N6Q;
import X.C0N6S;
import X.C0N6T;
import X.C0N7R;
import X.C3231017a;
import X.C565630M0g;
import X.C582920Mmt;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.ability.IAbility;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallIndustryMultiTabConfigModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowContext extends C0N6S {
    public final MallFollowFragment LIZ;
    public long LIZIZ;
    public MCTFMiddleware LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public String LJFF;
    public C0N6Q LJI;
    public final MutableLiveData<MallCategoryTab> LJII;
    public final Map<Class<? extends IAbility>, IAbility> LJIIIIZZ;
    public final List<RecyclerView.OnScrollListener> LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public int LJIIJJI;
    public final C0N6P LJIIL;
    public ArrayDeque<String> LJIILIIL;
    public final Lazy LJIILJJIL;

    public final boolean LIZ() {
        C0N7R c0n7r;
        C0N6T c0n6tLIZIZ;
        MallCategoryTab value = this.LJII.getValue();
        MCTFMiddleware mCTFMiddleware = this.LIZJ;
        if (mCTFMiddleware == null || (c0n7r = mCTFMiddleware.LIZIZ) == null || (c0n6tLIZIZ = c0n7r.LIZIZ()) == null || !c0n6tLIZIZ.Vh(value)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        FragmentActivity activity;
        MallCategoryTab value;
        String tabId;
        String tabId2;
        C0N7R c0n7r;
        C0N6B c0n6bLIZJ;
        MallCategoryTab mallCategoryTabJe;
        Activity topActivity = ActivityStack.getTopActivity();
        if (AppMonitor.INSTANCE.isAppBackground() || topActivity != this.LIZ.getActivity() || (activity = this.LIZ.getActivity()) == null) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        if (!Intrinsics.areEqual(C565630M0g.LIZ(activity).j, "MALL") || (value = this.LJII.getValue()) == null || (tabId = value.getTabId()) == null || tabId.length() <= 0) {
            return false;
        }
        MCTFMiddleware mCTFMiddleware = this.LIZJ;
        if (mCTFMiddleware != null && (c0n7r = mCTFMiddleware.LIZIZ) != null && (c0n6bLIZJ = c0n7r.LIZJ()) != null && (mallCategoryTabJe = c0n6bLIZJ.je()) != null) {
            tabId2 = mallCategoryTabJe.getTabId();
        } else {
            tabId2 = null;
        }
        if (!Intrinsics.areEqual(tabId2, tabId)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MallFollowContext(final MallFollowFragment fragment) {
        new C582920Mmt(fragment) { // from class: X.0N6S
            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        };
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZLLL = string;
        this.LJFF = "homepage_bottom_tab";
        this.LJII = new MutableLiveData<>();
        new MutableLiveData();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIL = new C0N6P(null);
        this.LJIILIIL = new ArrayDeque<>();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy((MallFollowContext$mallIndustryMultiTabConfigModel$2) new Function0<MallIndustryMultiTabConfigModel>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext$mallIndustryMultiTabConfigModel$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MallIndustryMultiTabConfigModel invoke() {
                return C3231017a.LIZ();
            }
        });
    }
}
