package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter;

import X.AbstractC591140N0j;
import X.C0N1J;
import X.C0NIQ;
import X.C588370Mvg;
import X.C589700Mxp;
import X.C590460Mz3;
import X.C592350N5a;
import X.C592500N5p;
import X.C594480NDf;
import X.InterfaceC589270Mx8;
import Y.AConsumerS101S0100000_14;
import Y.AObserverS244S0100000_14;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MultiTabAnchorPendantPresenter extends AbstractC591140N0j implements C0N1J, InterfaceC589270Mx8 {
    public ECLynxCard d;
    public AnchorPendantManager e;

    @Override // X.InterfaceC589270Mx8
    public final AnchorPendantManager c3() {
        return this.e;
    }

    @Override // X.AbstractC591140N0j, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        AnchorPendantManager anchorPendantManager = this.e;
        if (anchorPendantManager != null) {
            anchorPendantManager.LJIIIZ();
        }
        ECLynxCard eCLynxCard = this.d;
        if (eCLynxCard != null) {
            eCLynxCard.release();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabAnchorPendantPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ViewGroup viewGroup;
        C592500N5p c592500N5p = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        Intrinsics.checkNotNullParameter(c592500N5p, "<set-?>");
        this.a = c592500N5p;
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC589270Mx8.class, this);
        FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.wcn).viewNullable();
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                this.e = new AnchorPendantManager(viewGroup, frameLayout, this, LLJLIL().c, null);
            }
        }
        LLJLIL().r.observe(getFragment(), new AObserverS244S0100000_14(this, 5));
        this.c = LLJLIL().s.share().subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 558), 117));
    }

    @Override // X.C0N1J
    public final ECLynxCard Hp(ViewGroup viewGroup, String schema, String str, Map map, ViewGroup.LayoutParams layoutParams, IECLynxCardLifeCycle iECLynxCardLifeCycle, Map map2) {
        List<? extends Object> listEmptyList;
        C590460Mz3 c590460Mz3;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ECLynxCard eCLynxCard = this.d;
        if (eCLynxCard != null) {
            eCLynxCard.release();
        }
        ECLynxCard eCLynxCard2 = new ECLynxCard();
        this.d = eCLynxCard2;
        String str2 = null;
        if (iECLynxCardLifeCycle == null) {
            iECLynxCardLifeCycle = new C590460Mz3(str2, 3);
        }
        if ((iECLynxCardLifeCycle instanceof C590460Mz3) && (c590460Mz3 = (C590460Mz3) iECLynxCardLifeCycle) != null) {
            c590460Mz3.a = this.d;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, getFragment().getLifecycle(), viewGroup, schema);
        if (str == null) {
            str = "";
        }
        builder.initData(str);
        builder.pageName(LLJL());
        builder.pageLifecycle(getFragment().getLifecycle());
        builder.timeoutThreshold(this.b);
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LLJLIL().i);
        linkedHashMap.put("real_open_time", Long.valueOf(LLJLIL().f));
        linkedHashMap.put("statusBarHeight", Integer.valueOf(UIUtils.getStatusBarHeight(context2)));
        NativeMallGeckoHelper.LIZ.getClass();
        linkedHashMap.put("gecko_env_online", Integer.valueOf(NativeMallGeckoHelper.LJFF() ? 1 : 0));
        builder.ecGlobalProps(linkedHashMap);
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL == null || (listEmptyList = iECNativeHomeServiceLJIILJJIL.LJIILIIL(LLJL(), schema)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        builder.addConsumerBehavior(listEmptyList);
        C0NIQ c0niq = C0NIQ.LIZ;
        boolean zLIZLLL = C594480NDf.LIZLLL();
        c0niq.getClass();
        builder.rootGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appTheme", C0NIQ.LJFF(zLIZLLL))));
        builder.LJIJI = C589700Mxp.LJII();
        builder.LIZ(LLJLILLLLZIIL());
        builder.ecLayoutParams(layoutParams);
        builder.lifecycle(iECLynxCardLifeCycle);
        builder.setLoadStrategy(C588370Mvg.LIZ(C588370Mvg.LIZ, LLJLIL().e, 0, 6));
        builder.ecBridgeMap(LLJJL(eCLynxCard2));
        builder.sceneID(LLJLIL().e);
        ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(LLJL(), LLJLIL().e));
        if (map != null) {
            builder.appendInitData(map);
        }
        eCLynxCard2.load(builder.build());
        return eCLynxCard2;
    }
}
