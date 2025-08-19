package com.ss.android.ugc.aweme.movie.view;

import X.AbstractC1023460cdB;
import X.C0G2A;
import X.C1331510ke2;
import X.C1331750keQ;
import X.InterfaceC1477705jg;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MovieDetailAwemeListProvider implements DetailAwemeListFragment.DetailAwemeListProvider {
    public WeakReference<FragmentActivity> activity;
    public final Integer mvType;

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

    public final WeakReference<FragmentActivity> getActivity() {
        return this.activity;
    }

    public final void setActivity(WeakReference<FragmentActivity> weakReference) {
        this.activity = weakReference;
    }

    public MovieDetailAwemeListProvider(Integer num) {
        this.mvType = num;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new C0G2A(this.mvType));
        return baseListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ param, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        param.LIZ = "from_detail_activity";
        param.LIZIZ = "movie_id";
        Integer num = this.mvType;
        String str2 = "mv_page";
        if ((num == null || num.intValue() != 14) && ((str = aweme.getUploadMiscInfoStruct().mvThemeId) == null || str.length() == 0 || SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 3}).contains(Integer.valueOf(aweme.getUploadMiscInfoStruct().mvType)))) {
            str2 = "jianying_mv_page";
        }
        param.LIZJ = str2;
        return param;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331510ke2 onCreateDetailAwemeViewHolder(final View view, final String str, final InterfaceC1477705jg interfaceC1477705jg) {
        return new C1331510ke2(view, str, interfaceC1477705jg) { // from class: X.0kdy
            @Override // X.C1331510ke2
            public final boolean s2() {
                return C331101Ac.LIZ;
            }

            @Override // X.C1331510ke2
            public final void r2(int i, Aweme aweme, boolean z) {
                super.r2(i, aweme, z);
                if (aweme.getOriginAuthor() != null) {
                    this.f3210m.setVisibility(0);
                    if (!TextUtils.isEmpty(aweme.getLabelOriginAuthorText())) {
                        this.f3210m.setText(aweme.getLabelOriginAuthorText());
                    }
                    this.k.setVisibility(4);
                    return;
                }
                if (aweme.getMusicStarter() != null || aweme.getOriginAuthor() != null || !TextUtils.equals(this.j, "challenge") || aweme.getIsTop() != 1) {
                    return;
                }
                if (aweme.getTextTopLabels() != null && aweme.getTextTopLabels().size() > 0) {
                    this.l.setVisibility(0);
                    this.k.setVisibility(8);
                    u2(this.l, aweme.getTextTopLabels().get(0));
                } else {
                    this.l.setVisibility(8);
                    this.k.setVisibility(0);
                }
            }
        };
    }
}
