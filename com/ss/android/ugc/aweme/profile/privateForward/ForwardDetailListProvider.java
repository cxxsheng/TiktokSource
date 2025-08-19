package com.ss.android.ugc.aweme.profile.privateForward;

import X.AbstractC1023460cdB;
import X.AbstractC1331620keD;
import X.C1331510ke2;
import X.C1331750keQ;
import X.C410010Fvg;
import X.InterfaceC1477705jg;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Arrays;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ForwardDetailListProvider extends DetailAwemeListFragment.MultiTypeDetailAwemeListProvider {
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ void onJumpToDetail(Aweme aweme) {
        DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onJumpToDetail(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public boolean sendCustomRequest(BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter, int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme) {
        if (c1331750keQ != null) {
            c1331750keQ.LIZ = "forward_merge_page";
        }
        return c1331750keQ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new C410010Fvg());
        return baseListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public AbstractC1331620keD onCreateDetailAwemeViewHolder(ViewGroup viewGroup, int i, final String str, final InterfaceC1477705jg interfaceC1477705jg) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b10, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1331510ke2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, interfaceC1477705jg) { // from class: X.0YcM
            public final DmtTextView y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, interfaceC1477705jg);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n_l_res_0x7f0a5fb1);
            }

            @Override // X.C1331510ke2, X.AbstractC1331620keD
            public final void p2(int i2, Aweme aweme, boolean z) {
                long createTime;
                r2(i2, aweme, z);
                if (aweme != null) {
                    createTime = aweme.getCreateTime();
                } else {
                    createTime = 0;
                }
                Calendar calendar = Calendar.getInstance();
                String strValueOf = String.valueOf(calendar.get(1));
                calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(createTime));
                String strValueOf2 = String.valueOf(calendar.get(1));
                DmtTextView dmtTextView = this.y;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                }
                if (Intrinsics.areEqual(strValueOf, strValueOf2)) {
                    DmtTextView dmtTextView2 = this.y;
                    if (dmtTextView2 != null) {
                        String string = this.itemView.getContext().getString(R.string.__res_0x7f116d4b);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str2 = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(calendar.get(2) + 1), String.valueOf(calendar.get(5))}, 2));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        dmtTextView2.setText(str2);
                        return;
                    }
                    return;
                }
                DmtTextView dmtTextView3 = this.y;
                if (dmtTextView3 == null) {
                    return;
                }
                String string2 = this.itemView.getContext().getString(R.string.__res_0x7f116cbc);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str3 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(calendar.get(1)), String.valueOf(calendar.get(2) + 1), String.valueOf(calendar.get(5))}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                dmtTextView3.setText(str3);
            }
        };
    }
}
