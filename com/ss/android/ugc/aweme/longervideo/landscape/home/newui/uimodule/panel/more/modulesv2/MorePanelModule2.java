package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C2296808sV;
import X.C793202wZ;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.AddWatchLaterModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.DisLikeModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.LandscapeCacheVideoModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.ReportModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class MorePanelModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MorePanelModule2";
    }

    public MorePanelModule2() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new QPresenter(fragment) { // from class: X.08sU
            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                if (C2302808tT.LIZ(((LandscapeFeedItem) qModel).getAweme())) {
                    getQuery().find(R.id.i_n).visible();
                    getQuery().find(R.id.rkf).visible();
                    return;
                }
                getQuery().find(R.id.i_n).gone();
                getQuery().find(R.id.rkf).gone();
                View viewViewNullable = getQuery().find(R.id.rkc).viewNullable();
                if (viewViewNullable == null) {
                    return;
                }
                IMExtKt.LJIILL(viewViewNullable, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DisLikeModule());
        arrayList.add(new ReportModule());
        if (C2296808sV.LIZ) {
            arrayList.add(new AddWatchLaterModule());
        }
        if (C793202wZ.LIZ) {
            arrayList.add(new LandscapeCacheVideoModule());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        arrayList.add(new MorePanelCommonItemModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d231e, viewGroup, false);
        if (!iLargeFontModeServiceLIZ.isLargeFontMode() && !iLargeFontModeServiceLIZ.isElderModeEnable()) {
            f = 315.0f;
        } else {
            f = 345.0f;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i_n);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
