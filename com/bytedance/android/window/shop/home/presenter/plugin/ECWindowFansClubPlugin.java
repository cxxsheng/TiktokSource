package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C612140Nsv;
import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.ktextension.SharedPrefExtKt;
import com.bytedance.android.ec.window.base.shop.ECWindowBubblePrompt;
import com.bytedance.android.ec.window.base.shop.WindowFansClubBubbleConfig;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowFansClubPlugin extends ECWindowJsbPlugin {
    public static final List<String> i = CollectionsKt__CollectionsJVMKt.listOf("redpacket_batch_id");
    public final Activity b;
    public final ECWindowViewModel c;
    public final Function1<Boolean, Unit> d;
    public final View e;
    public final Lazy f;
    public boolean g;
    public long h;

    public final void LJIIIIZZ() {
        if (this.g) {
            return;
        }
        this.d.invoke(Boolean.TRUE);
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C612140Nsv[]{new C612140Nsv("ecom.coupon.component_close", new ECWindowFansClubPlugin$createJsbActions$1(this)), new C612140Nsv("ecom.window.redpacket_open", new ECWindowFansClubPlugin$createJsbActions$2(this))});
    }

    public final void LJII() {
        String fansClubUrl;
        if (System.currentTimeMillis() - this.h < PageSessionHandleDelay.DEFAULT) {
            return;
        }
        this.h = System.currentTimeMillis();
        if (((SharedPrefHelper) this.f.getValue()).LJ("window_join_fans_club_prompt_shown", false)) {
            LJIIIIZZ();
            return;
        }
        SharedPreferences sharedPreferences = ((SharedPrefHelper) this.f.getValue()).LIZ;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharePreferences(...)");
        SharedPrefExtKt.edit(sharedPreferences, AFLambdaS368S0000000_14.get$arr$(218));
        WindowFansClubBubbleConfig windowFansClubBubbleConfig = new WindowFansClubBubbleConfig("#FF393B44", "#FFFFFFFF", "加购物粉丝团领红包", null, null, null, null);
        ECWindowBubblePrompt eCWindowBubblePrompt = new ECWindowBubblePrompt(this.b);
        WindowFansClubInfo fansClubInfo = this.c.i.getFansClubInfo();
        if (fansClubInfo != null) {
            fansClubUrl = fansClubInfo.getFansClubUrl();
        } else {
            fansClubUrl = null;
        }
        eCWindowBubblePrompt.LIZJ(fansClubUrl, windowFansClubBubbleConfig, this.e, new ALambdaS845S0100000_14(this, 680));
        eCWindowBubblePrompt.LIZIZ(this.e);
    }

    public ECWindowFansClubPlugin(FragmentActivity activity, ECWindowViewModel viewModel, Function1 viewVisibilitySwitch, View target) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(viewVisibilitySwitch, "viewVisibilitySwitch");
        Intrinsics.checkNotNullParameter(target, "target");
        this.b = activity;
        this.c = viewModel;
        this.d = viewVisibilitySwitch;
        this.e = target;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 679));
    }
}
