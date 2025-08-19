package com.bytedance.android.shopping.store.mall.follows.basic;

import X.C0NJ8;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class BaseFollowStoreSearchPresenter<T extends BaseFollowStoreViewModel> extends QFragmentPresenter {
    public final Class<T> a;
    public final boolean b;
    public final Lazy c;

    public Map<String, Object> LLJJL() {
        return MapsKt__MapsKt.emptyMap();
    }

    public final T LLJL() {
        return (T) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String strLJIIJ;
        final ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.gzj).view();
        if (!this.b) {
            viewGroup.setVisibility(8);
            return;
        }
        C0NJ8 c0nj8Bl1 = LLJL().bl1();
        if (c0nj8Bl1 != null && (strLJIIJ = c0nj8Bl1.LJIIJ()) != null && !StringsKt__StringsKt.isBlank(strLJIIJ)) {
            viewGroup.setVisibility(0);
            final ECLynxCard eCLynxCard = new ECLynxCard();
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, strLJIIJ, viewGroup);
            builder.timeoutThreshold(2000L);
            builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0MzQ
                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRealSuccess() {
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onDestroy() {
                    IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onFirstScreen() {
                    IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadStart() {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRuntimeReady() {
                    IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadSuccess() {
                    ECLynxCard.LJII(eCLynxCard, true, "", "", true, false, false, 0, false, ReportExperiment.MASK_REPORT);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void createViewDuration(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onCreateKitViewEnd(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onPreCreateView(boolean z) {
                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onReceivedError(LynxServiceError lynxServiceError) {
                    IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetup(Map<String, ? extends Object> map) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void useCache(String str) {
                    IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTransDataTime(long j, long j2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
                    viewGroup.setVisibility(8);
                }
            });
            builder.sceneID(LLJL().j);
            builder.ecGlobalProps(LLJJL());
            eCLynxCard.load(builder.build());
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFollowStoreSearchPresenter(Fragment f, Class<T> vmClazz, boolean z) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.a = vmClazz;
        this.b = z;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 478));
    }
}
