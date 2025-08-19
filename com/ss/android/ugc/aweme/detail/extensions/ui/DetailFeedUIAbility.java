package com.ss.android.ugc.aweme.detail.extensions.ui;

import X.C0LMD;
import X.C1345300l0H;
import X.C1351240l9r;
import X.C1351460lAD;
import X.C21629419e5;
import X.C546200LNn;
import X.C566280M2t;
import X.InterfaceC1659530tB6;
import X.InterfaceC21575019Ov;
import X.InterfaceC2238708j8;
import X.InterfaceC565710M0o;
import X.InterfaceC928600aAB;
import X.RunnableC566260M2r;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailFeedUIAbility implements C0LMD {
    public final FragmentActivity a;
    public final DetailFeedContext b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final QUIManager h;
    public boolean i;
    public RunnableC566260M2r j;
    public boolean k;
    public final Lazy l;

    @Override // X.C0LMD
    public final boolean LJJIJIIJI() {
        throw null;
    }

    @Override // X.C0LMD
    public final Integer LJJIJIIJIL() {
        throw null;
    }

    public final DetailUIConfig LJ() {
        return (DetailUIConfig) this.d.getValue();
    }

    public final DetailFeedUIExtension<?> LJFF() {
        return (DetailFeedUIExtension) this.c.getValue();
    }

    @Override // X.C0LMD
    public final boolean LJI() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIILJJIL;
        }
        return false;
    }

    @Override // X.C0LMD
    public final Boolean LJIL() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LIZIZ;
        }
        return null;
    }

    @Override // X.C0LMD
    public final boolean LJJ() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIIL;
        }
        return false;
    }

    @Override // X.C0LMD
    public final Integer LJJIFFI() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIILL;
        }
        return null;
    }

    @Override // X.C0LMD
    public final Boolean LJJIJIL() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LIZJ;
        }
        return null;
    }

    @Override // X.C0LMD
    public final boolean LJJIJLIJ() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIILIIL;
        }
        return true;
    }

    @Override // X.C0LMD
    public final Boolean LJJIL() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJI;
        }
        return null;
    }

    @Override // X.C0LMD
    public final Boolean LJJIZ() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LIZLLL;
        }
        return null;
    }

    @Override // X.C0LMD
    public final Boolean LJJJIL() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIIIZ;
        }
        return null;
    }

    @Override // X.C0LMD
    public final Boolean LJJJJI() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJII;
        }
        return null;
    }

    @Override // X.C0LMD
    public final String LJJJJIZL() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJ;
        }
        return null;
    }

    @Override // X.C0LMD
    public final void LJJJJJ() {
        if (LJFF() != null) {
            this.h.unbind(DetailFeedRootUIModule.class);
        }
    }

    @Override // X.C0LMD
    public final String LJJJJLI() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIIJ;
        }
        return null;
    }

    @Override // X.C0LMD
    public final Float LJJJZ() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJFF;
        }
        return null;
    }

    @Override // X.C0LMD
    public final Boolean showProfile() {
        DetailUIConfig detailUIConfigLJ = LJ();
        if (detailUIConfigLJ != null) {
            return detailUIConfigLJ.LJIIIIZZ;
        }
        return null;
    }

    @Override // X.C0LMD
    public final boolean LJIJ() {
        if (((Boolean) this.l.getValue()).booleanValue() || this.f.getValue() != null) {
            return false;
        }
        return true;
    }

    @Override // X.C0LMD
    public final boolean LJJJJL() {
        DetailUIConfig detailUIConfigLJ;
        if (((Boolean) this.l.getValue()).booleanValue()) {
            return false;
        }
        InterfaceC565710M0o interfaceC565710M0oLIZIZ = this.b.LIZIZ();
        Intrinsics.checkNotNull(interfaceC565710M0oLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIContext");
        Boolean bool = ((C566280M2t) interfaceC565710M0oLIZIZ).LJ;
        if (bool != null || ((detailUIConfigLJ = LJ()) != null && (bool = detailUIConfigLJ.LIZ) != null)) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // X.C0LMD
    public final Boolean LJJJJZI() {
        Boolean bool;
        DetailUIConfig detailUIConfigUiConfig;
        InterfaceC565710M0o interfaceC565710M0oLIZIZ = this.b.LIZIZ();
        Intrinsics.checkNotNull(interfaceC565710M0oLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIContext");
        C566280M2t c566280M2t = (C566280M2t) interfaceC565710M0oLIZIZ;
        if (c566280M2t.LJFF == null) {
            DetailFeedUIExtension<?> detailFeedUIExtensionLJFF = LJFF();
            if (detailFeedUIExtensionLJFF != null && (detailUIConfigUiConfig = detailFeedUIExtensionLJFF.uiConfig()) != null) {
                bool = detailUIConfigUiConfig.LJIIJJI;
            } else {
                bool = null;
            }
            c566280M2t.LJFF = bool;
        }
        InterfaceC565710M0o interfaceC565710M0oLIZIZ2 = this.b.LIZIZ();
        Intrinsics.checkNotNull(interfaceC565710M0oLIZIZ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIContext");
        return ((C566280M2t) interfaceC565710M0oLIZIZ2).LJFF;
    }

    /* loaded from: classes12.dex */
    public final class DetailFeedRootUIModule extends QUIModule {
        public final View a;
        public final /* synthetic */ DetailFeedUIAbility b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "DetailFeedUIAbility$DetailFeedRootUIModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<QUIModule> subModules() {
            ArrayList arrayList = new ArrayList();
            Object value = this.b.e.getValue();
            if (value != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.fyz).setVisibility(0);
                arrayList.add(value);
            }
            Object value2 = this.b.f.getValue();
            if (value2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.fyo).setVisibility(0);
                arrayList.add(value2);
            }
            Object value3 = this.b.g.getValue();
            if (value3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.fyr).setVisibility(0);
                arrayList.add(value3);
            }
            if (!(!arrayList.isEmpty())) {
                return null;
            }
            return arrayList;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetailFeedRootUIModule(DetailFeedUIAbility detailFeedUIAbility, View rootView) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            this.b = detailFeedUIAbility;
            this.a = rootView;
        }
    }

    public final void LIZJ(boolean z) {
        C1351240l9r c1351240l9r = this.b.f;
        if (c1351240l9r != null) {
            c1351240l9r.EV(z);
        }
    }

    @Override // X.C0LMD
    public final void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        DetailFeedUIExtension<?> detailFeedUIExtensionLJFF = LJFF();
        if (detailFeedUIExtensionLJFF != null) {
            detailFeedUIExtensionLJFF.initStatusView(statusView);
        }
    }

    @Override // X.C0LMD
    public final void LIZ(boolean z) {
        if (z) {
            this.h.setVisibility(DetailFeedRootUIModule.class, 4);
        } else {
            this.h.setVisibility(DetailFeedRootUIModule.class, 0);
        }
    }

    @Override // X.C0LMD
    public final void LIZLLL(boolean z) {
        Object value = this.g.getValue();
        if (value != null) {
            if (z) {
                this.h.setVisibility(value.getClass(), 4);
            } else {
                this.h.setVisibility(value.getClass(), 0);
            }
        }
    }

    @Override // X.C0LMD
    public final void LJIIZILJ(boolean z) {
        Object value = this.f.getValue();
        if (value != null) {
            if (z) {
                this.h.setVisibility(value.getClass(), 4);
            } else {
                this.h.setVisibility(value.getClass(), 0);
            }
        }
    }

    @Override // X.C0LMD
    public final boolean LJJII(final boolean z) {
        final DetailFeedUIExtension<?> detailFeedUIExtensionLJFF;
        if (!this.k && (detailFeedUIExtensionLJFF = LJFF()) != null) {
            return detailFeedUIExtensionLJFF.interceptOnBack(new InterfaceC21575019Ov() { // from class: X.0M2s
                @Override // X.InterfaceC21575019Ov
                public final void resume() {
                    this.LIZ.k = true;
                    detailFeedUIExtensionLJFF.getDetailFeedContext().LIZIZ().LIZ(z);
                }
            });
        }
        return false;
    }

    @Override // X.C0LMD
    public final void LJJIIJZLJL(boolean z) {
        Object value = this.e.getValue();
        if (value != null) {
            if (z) {
                this.h.setVisibility(value.getClass(), 4);
            } else {
                this.h.setVisibility(value.getClass(), 0);
            }
        }
    }

    @Override // X.C0LMD
    public void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.h.setVisibility(DetailFeedRootUIModule.class, 4);
        } else {
            this.h.setVisibility(DetailFeedRootUIModule.class, 0);
        }
    }

    @Override // X.C0LMD
    public final void LJIIIZ(Aweme aweme, Aweme aweme2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.i) {
            this.h.bind(DetailFeedRootUIModule.class, new DetailAwemeQModel(aweme, aweme2, this.b.LJJIL().getEventType()));
        } else {
            this.j = new RunnableC566260M2r(this, aweme, aweme2);
        }
    }

    public DetailFeedUIAbility(FragmentActivity detailActivity, DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailActivity;
        this.b = detailFeedContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(detailActivity, detailFeedContext, 11));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 184));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 183));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 181));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 182));
        this.h = new QUIManager();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 152));
    }

    @Override // X.C0LMD
    public final void LJJIIJ(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        DetailFeedUIExtension<?> detailFeedUIExtensionLJFF = LJFF();
        if (detailFeedUIExtensionLJFF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fym);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0b28, viewGroup, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setId(R.id.fym);
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIAbility.bindViewForUIExtension()");
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewGroup.LayoutParams(-1, -1));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = C1345300l0H.LIZ();
                }
            }
            QUIManager qUIManager = this.h;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            qUIManager.init(new DetailFeedRootUIModule(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), this.a, !detailFeedUIExtensionLJFF.asyncBind());
            this.i = true;
            RunnableC566260M2r runnableC566260M2r = this.j;
            if (runnableC566260M2r != null) {
                runnableC566260M2r.run();
            }
            this.j = null;
            IDetailFeedContext<?> detailFeedContext = detailFeedUIExtensionLJFF.getDetailFeedContext();
            Intrinsics.checkNotNull(detailFeedContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext");
            DetailFeedContext detailFeedContext2 = (DetailFeedContext) detailFeedContext;
            QUIManager qUiManager = this.h;
            detailFeedContext2.getClass();
            Intrinsics.checkNotNullParameter(qUiManager, "qUiManager");
            detailFeedContext2.g = qUiManager;
        }
    }

    @Override // X.C0LMD
    public final AbstractFeedAdapter LIZIZ(final Context context, final LayoutInflater inflater, final InterfaceC2238708j8<C21629419e5> listener, final InterfaceC1659530tB6 feedContext, final Fragment fragment, final View.OnTouchListener tapTouchListener, final BaseFeedPageParams baseFeedPageParams, final InterfaceC928600aAB iHandlePlay) {
        AbstractFeedAdapter abstractFeedAdapterCreateFeedPagerAdapter;
        final List<FeedTypeConfig> listBuildCommonTypeConfigList;
        final VideoViewHolderTypeConfig videoViewHolderTypeConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        DetailFeedUIExtension<?> detailFeedUIExtensionLJFF = LJFF();
        final List<QUIModule> listProvideDynamicQUIModules = null;
        if (detailFeedUIExtensionLJFF != null) {
            abstractFeedAdapterCreateFeedPagerAdapter = detailFeedUIExtensionLJFF.createFeedPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
            if (abstractFeedAdapterCreateFeedPagerAdapter != null) {
                return abstractFeedAdapterCreateFeedPagerAdapter;
            }
        } else {
            abstractFeedAdapterCreateFeedPagerAdapter = null;
        }
        DetailFeedUIExtension<?> detailFeedUIExtensionLJFF2 = LJFF();
        if (detailFeedUIExtensionLJFF2 != null) {
            listBuildCommonTypeConfigList = detailFeedUIExtensionLJFF2.buildCommonTypeConfigList();
        } else {
            listBuildCommonTypeConfigList = null;
        }
        DetailFeedUIExtension<?> detailFeedUIExtensionLJFF3 = LJFF();
        if (detailFeedUIExtensionLJFF3 != null) {
            videoViewHolderTypeConfig = detailFeedUIExtensionLJFF3.getVideoViewHolderTypeConfig();
        } else {
            videoViewHolderTypeConfig = null;
        }
        DetailFeedUIExtension<?> detailFeedUIExtensionLJFF4 = LJFF();
        if (detailFeedUIExtensionLJFF4 != null) {
            listProvideDynamicQUIModules = detailFeedUIExtensionLJFF4.provideDynamicQUIModules();
        }
        if (listBuildCommonTypeConfigList != null || videoViewHolderTypeConfig != null || listProvideDynamicQUIModules != null) {
            return new C546200LNn(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay) { // from class: com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIAbility$createFeedPagerAdapter$1
                @Override // com.ss.android.ugc.aweme.detail.DetailFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
                public final List<FeedTypeConfig> LJJJ() {
                    List<FeedTypeConfig> list = listBuildCommonTypeConfigList;
                    if (list == null) {
                        return super.LJJJ();
                    }
                    return list;
                }

                @Override // com.ss.android.ugc.aweme.detail.DetailFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
                public final VideoViewHolderTypeConfig LJJJLZIJ() {
                    VideoViewHolderTypeConfig videoViewHolderTypeConfig2 = videoViewHolderTypeConfig;
                    if (videoViewHolderTypeConfig2 == null) {
                        if (listProvideDynamicQUIModules != null) {
                            return new VideoViewHolderTypeConfig(new ALambdaS897S0100000_13(this, 117));
                        }
                        return super.LJJJLZIJ();
                    }
                    return videoViewHolderTypeConfig2;
                }
            };
        }
        return abstractFeedAdapterCreateFeedPagerAdapter;
    }
}
