package com.ss.android.ugc.aweme.duet;

import X.AbstractC1023460cdB;
import X.C1331510ke2;
import X.C1331750keQ;
import X.C410000Fvf;
import X.InterfaceC1477705jg;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptAB;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class DuetDetailListProvider implements DetailAwemeListFragment.DetailAwemeListProvider {
    public final String mOriginAwemeId;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ void onJumpToDetail(Aweme aweme) {
        DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onJumpToDetail(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public boolean sendCustomRequest(BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter, int i) {
        return false;
    }

    public DuetDetailListProvider(String str) {
        this.mOriginAwemeId = str;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme) {
        if (c1331750keQ != null) {
            c1331750keQ.LIZ = "from_duet_page";
        }
        return c1331750keQ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new C410000Fvf());
        return baseListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331510ke2 onCreateDetailAwemeViewHolder(final View view, final String str, final InterfaceC1477705jg interfaceC1477705jg) {
        final String str2 = this.mOriginAwemeId;
        return new C1331510ke2(str2, view, str, interfaceC1477705jg) { // from class: X.0kdi
            public final String y;

            @Override // X.AbstractC1331410kds
            public final boolean h2() {
                return false;
            }

            @Override // X.C1331510ke2
            public final boolean s2() {
                return C331101Ac.LIZ;
            }

            @Override // X.C1331510ke2
            public final void r2(int i, Aweme aweme, boolean z) {
                String aid;
                super.r2(i, aweme, z);
                TextView ivStarter = this.n;
                Intrinsics.checkNotNullExpressionValue(ivStarter, "ivStarter");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                ViewExtentionKt.LIZIZ(ivStarter, Intrinsics.areEqual(aid, this.y));
            }

            {
                TextView textView;
                super(view, str, interfaceC1477705jg);
                this.y = str2;
                if (TrendsLargeFontAdaptAB.LIZ() && (textView = this.n) != null) {
                    float f = 8;
                    ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
                    ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
                    textView.setTextSize(12.0f);
                }
            }
        };
    }
}
