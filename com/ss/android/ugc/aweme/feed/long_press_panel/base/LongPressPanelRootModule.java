package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.C1090680eNb;
import X.C1091200eOR;
import X.C1091280eOZ;
import X.C1091360eOh;
import X.C962650b36;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPP2FastSpeedConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPBlurBackgroundExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPV1BlurBackgroundExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelConfigHomepageModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelHomepageModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelMultiShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelPlaceHolderModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPBlurBackgroundModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPDynamicHeightModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPSpeedControlAbilityModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelRootModule extends QUIModule {
    public final View a;
    public final C1090680eNb b;
    public final LongPressPanelParams c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final /* bridge */ /* synthetic */ QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        LongPressPanelAbsModule longPressPanelHomepageModule;
        ArrayList arrayList = new ArrayList();
        LPPConfigModuleFactory lPPConfigModuleFactory = LPPConfigModuleFactory.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.p3b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1090680eNb pUIManager = this.b;
        LongPressPanelParams params = this.c;
        lPPConfigModuleFactory.getClass();
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        List<LPPModuleStruct> list = params.V;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("produceConfigHomepageModule enterFromWithSubScene = ");
        sb.append(params.LIZIZ());
        sb.append(", occasion = ");
        sb.append(params.j);
        sb.append(", configModule: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append("，feedContext = ");
        sb.append(params.LIZLLL());
        C1091280eOZ.LIZLLL(StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("produceConfigHomepageModule configModuleList ");
            sb2.append(list);
            C1091280eOZ.LIZLLL(StringBuilderCache.release(sb2));
            longPressPanelHomepageModule = new LongPressPanelConfigHomepageModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, pUIManager, params, CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.p3b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            longPressPanelHomepageModule = new LongPressPanelHomepageModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.b, this.c);
        }
        arrayList.add(longPressPanelHomepageModule);
        if (C962650b36.LIZIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k_c_res_0x7f0a4cb9);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            arrayList.add(new LongPressPanelMultiShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.b, this.c));
        }
        if (LPP2FastSpeedConfig.LIZ() || ((C1091360eOh) LPPFunctionConfigV2.LIZIZ.getValue()).LIZIZ()) {
            arrayList.add(new LPPSpeedControlAbilityModule(this.a, this.b, this.c));
        }
        if (this.c.H0.LIZIZ()) {
            arrayList.add(new LPPDynamicHeightModule(this.a, this.b, this.c));
        }
        if (this.c.H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK && ((C1091200eOR) LPPBlurBackgroundExp.LIZIZ.getValue()).LIZIZ() && Build.VERSION.SDK_INT >= 31 && ((this.c.H0.LIZ == LongPressPanelParams.Companion.StyleMode.StyleVersion.V1 && ((Number) LPPV1BlurBackgroundExp.LIZ.getValue()).intValue() != 0) || this.c.H0.LIZIZ())) {
            arrayList.add(new LPPBlurBackgroundModule(this.a, this.b, this.c));
        }
        arrayList.add(new LongPressPanelPlaceHolderModule(this.a, this.b, this.c));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelRootModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = root;
        this.b = pUIManager;
        this.c = params;
    }
}
