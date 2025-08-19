package com.ss.android.ugc.aweme.watchlater.ui.panel;

import X.C1177804cP;
import X.C1501105nS;
import X.C1987907jm;
import X.C565010Lz6;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;

/* loaded from: classes23.dex */
public final class WatchLaterVideoRecHeaderCard extends AbsCard {
    public final FragmentActivity d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 487));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 486));

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d12cb;
    }

    public WatchLaterVideoRecHeaderCard(FragmentActivity fragmentActivity) {
        this.d = fragmentActivity;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        C565010Lz6 c565010Lz6;
        if (c2Model instanceof C565010Lz6) {
            c565010Lz6 = (C565010Lz6) c2Model;
        } else {
            c565010Lz6 = null;
        }
        if (c565010Lz6 == null || c565010Lz6.c != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        DuxTextView duxTextView;
        View view;
        View view2;
        List<Aweme> listEmptyList;
        WatchLaterRecommendVM watchLaterRecommendVM;
        MutableLiveData<List<Aweme>> mutableLiveData;
        if ((c2Model instanceof C565010Lz6) && c2Model != null) {
            if (c2ItemViewHolder != null) {
                duxTextView = (DuxTextView) c2ItemViewHolder.getView(R.id.kod);
                view = c2ItemViewHolder.getView(R.id.t1i);
                view2 = c2ItemViewHolder.getView(R.id.cjk);
            } else {
                duxTextView = null;
                view = null;
                view2 = null;
            }
            C1501105nS.LIZJ(duxTextView, 12.0f, 0.0f, 6);
            C1501105nS.LIZ(view2, 16, null, 1.15f, 1.3f);
            WatchLaterRecommendVM watchLaterRecommendVM2 = (WatchLaterRecommendVM) this.e.getValue();
            if (watchLaterRecommendVM2 == null || (listEmptyList = watchLaterRecommendVM2.Zk1()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                if (duxTextView != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                }
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
            } else {
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
                if (duxTextView != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                }
                boolean zIsPersonalRecommendOn = ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn();
                if (!C1987907jm.LIZIZ && !zIsPersonalRecommendOn) {
                    if (duxTextView != null) {
                        duxTextView.setText("推荐可以添加至稍后再看的视频");
                    }
                } else if (duxTextView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(listEmptyList.size());
                    sb.append("条未看完视频，可添加至稍后再看");
                    duxTextView.setText(StringBuilderCache.release(sb));
                }
            }
            C2Feed c2Feed = getC2Feed();
            if (c2Feed != null && (watchLaterRecommendVM = (WatchLaterRecommendVM) this.e.getValue()) != null && (mutableLiveData = watchLaterRecommendVM.d) != null) {
                mutableLiveData.observe(c2Feed, new C1177804cP(new ALambdaS475S0200000_2(view, duxTextView, 64)));
            }
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4396));
            }
        }
    }
}
