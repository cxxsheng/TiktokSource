package com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment;

import X.AbstractC1331620keD;
import X.C0G26;
import X.C1331510ke2;
import X.C1331750keQ;
import X.InterfaceC1477705jg;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CoverLabelModel;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class VideoCutDetailListProvider extends DetailAwemeListFragment.MultiTypeDetailAwemeListProvider {
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public int getDetailAwemeViewType(int i, Aweme aweme) {
        return 0;
    }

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
    public boolean sendCustomRequest(BaseListPresenter baseListPresenter, int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme) {
        c1331750keQ.LIZ = "from_video_cut_detail";
        c1331750keQ.LIZIZ = "movie_id";
        c1331750keQ.LIZJ = "jianying_mv_page";
        return c1331750keQ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter baseListPresenter = new BaseListPresenter();
        baseListPresenter.bindModel(new C0G26());
        return baseListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public AbstractC1331620keD onCreateDetailAwemeViewHolder(ViewGroup viewGroup, int i, final String str, final InterfaceC1477705jg interfaceC1477705jg) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0b00, viewGroup, false);
        return new C1331510ke2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, interfaceC1477705jg) { // from class: X.0ke0
            @Override // X.C1331510ke2
            public final boolean s2() {
                return C331101Ac.LIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, interfaceC1477705jg);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                Intrinsics.checkNotNullParameter(str, "eventLabel");
                Intrinsics.checkNotNullParameter(interfaceC1477705jg, "awemeClickListener");
            }

            @Override // X.C1331510ke2
            public final void r2(int i2, Aweme aweme, boolean z) {
                super.r2(i2, aweme, z);
                this.w.setVisibility(0);
                this.w.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f081721));
                if (aweme != null) {
                    if (C0G0D.LIZLLL(aweme.isTemplateAuthorSelf)) {
                        this.n.setVisibility(0);
                        this.n.setText(ResUtilKt.getString(R.string.__res_0x7f112eda));
                        return;
                    }
                    if (aweme.getCoverLabels() == null) {
                        return;
                    }
                    List<CoverLabelModel> coverLabels = aweme.getCoverLabels();
                    Intrinsics.checkNotNull(coverLabels);
                    if (coverLabels.size() <= 0) {
                        return;
                    }
                    List<CoverLabelModel> coverLabels2 = aweme.getCoverLabels();
                    Intrinsics.checkNotNull(coverLabels2);
                    if (coverLabels2.get(0).getLabelType() != 1) {
                        return;
                    }
                    TextView textView = this.o;
                    List<CoverLabelModel> coverLabels3 = aweme.getCoverLabels();
                    Intrinsics.checkNotNull(coverLabels3);
                    textView.setText(coverLabels3.get(0).getLabelText());
                    this.o.setVisibility(0);
                }
            }
        };
    }
}
