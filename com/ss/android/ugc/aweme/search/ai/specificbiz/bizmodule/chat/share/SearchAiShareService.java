package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share;

import X.AbstractC1206910hP4;
import X.AbstractC1210270hUU;
import X.C1069130doq;
import X.C1086920eHX;
import X.C1087030eHi;
import X.C1087670eIk;
import X.C1091770ePM;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1205920hNT;
import X.C1207800hQV;
import X.C1210220hUP;
import X.C1210230hUQ;
import X.C1210250hUS;
import X.C1210260hUT;
import X.C898510Z6o;
import X.InterfaceC1084240eDD;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1206880hP1;
import X.InterfaceC891850Ys0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareIMChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareLinkChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareLinkParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiWebShareQrCodeParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.share.AiChatShareStateValue;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiShareService extends AbstractC1210270hUU {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final FragmentActivity LIZLLL;
    public final Function0<Fragment> LJ;
    public final Function0<InterfaceC1203340hJJ> LJFF;
    public final C1200530hEm LJI;
    public final ViewGroup LJII;
    public final Function0<Unit> LJIIIIZZ;
    public C1210260hUT LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final C1210230hUQ LJIIL;
    public final C1210250hUS LJIILIIL;

    public static final class Companion {
        public static LinkDefaultSharePackage LIZIZ() {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("web");
            return new LinkDefaultSharePackage(builder);
        }

        public static void LIZJ(FragmentActivity activity, ViewGroup root, Function0 getSelectedResult, InterfaceC1203340hJJ interfaceC1203340hJJ, final C1210220hUP config) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
            InterfaceC1206880hP1 interfaceC1206880hP1;
            AbstractC1206910hP4 abstractC1206910hP4;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(getSelectedResult, "getSelectedResult");
            Intrinsics.checkNotNullParameter(config, "config");
            final String str = config.LIZ;
            if (str == null) {
                str = "";
            }
            final String str2 = config.LIZIZ;
            final C1210230hUQ c1210230hUQ = new C1210230hUQ();
            LinkDefaultSharePackage linkDefaultSharePackageLIZIZ = LIZIZ();
            C1087030eHi c1087030eHiLIZ = C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0hUR
                @Override // X.InterfaceC1084240eDD
                public final void LIZ(Context context, SharePackage sharePackage) {
                    C1091790ePO.LIZ(sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1091790ePO.LIZJ(sharePackage, context);
                    Iterator it = ((ArrayList) c1210230hUQ.LIZ).iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    C1207800hQV.LIZJ(str, str2, config.LJ);
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                    C1091790ePO.LIZIZ(this, sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1207800hQV.LIZIZ(str, channelKey, str2, config.LJ);
                }
            }, null, 66);
            c1087030eHiLIZ.LJIIJ = false;
            C1091770ePM c1091770ePM = new C1091770ePM(activity, linkDefaultSharePackageLIZIZ, c1087030eHiLIZ);
            c1091770ePM.LJ = 66;
            c1091770ePM.LJI = AFLambdaS382S0000000_24.get$arr$(BuildConfig.VERSION_CODE);
            List channels = LIZ(activity, getSelectedResult, root, config.LIZJ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", str)), config.LJ, c1210230hUQ);
            Intrinsics.checkNotNullParameter(channels, "channels");
            Iterator it = channels.iterator();
            while (it.hasNext()) {
                c1091770ePM.LIZ((ShareChannelModel) it.next());
            }
            if (interfaceC1203340hJJ != null && (interfaceC891850Ys0LJIILIIL = interfaceC1203340hJJ.LJIILIIL()) != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.SHARE)) != null) {
                C1205920hNT c1205920hNT = new C1205920hNT();
                c1205920hNT.LIZ = AiChatShareStateValue.SELECTED;
                abstractC1206910hP4.LIZIZ(c1205920hNT);
            }
            new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS384S0000000_26.get$arr$(76));
            C1207800hQV.LIZLLL(str, str2, config.LJ);
        }

        public static List LIZ(FragmentActivity fragmentActivity, Function0 getSelectedResult, ViewGroup root, Map map, Map map2, PageFinder pageFinder, C1210230hUQ c1210230hUQ) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(getSelectedResult, "getSelectedResult");
            Intrinsics.checkNotNullParameter(root, "root");
            AiShareInfoPresenter aiShareInfoPresenter = new AiShareInfoPresenter();
            SearchAiShareLinkChannelModel searchAiShareLinkChannelModel = new SearchAiShareLinkChannelModel(getSelectedResult, aiShareInfoPresenter, new SearchAiShareLinkParams(), map);
            searchAiShareLinkChannelModel.a = fragmentActivity;
            SearchAiShareQrChannelModel searchAiShareQrChannelModel = new SearchAiShareQrChannelModel(getSelectedResult, aiShareInfoPresenter, root, new SearchAiWebShareQrCodeParams(), map, map2, pageFinder, c1210230hUQ);
            searchAiShareQrChannelModel.a = fragmentActivity;
            SearchAiShareIMChannelModel searchAiShareIMChannelModel = new SearchAiShareIMChannelModel(getSelectedResult, aiShareInfoPresenter, map);
            searchAiShareIMChannelModel.a = fragmentActivity;
            return CollectionsKt__CollectionsKt.arrayListOf(searchAiShareLinkChannelModel, searchAiShareQrChannelModel, searchAiShareIMChannelModel);
        }
    }

    public final void LIZ() {
        PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1;
        QUIManager qUIManager;
        View viewRootView;
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        C1210260hUT c1210260hUT = this.LJIIIZ;
        if (c1210260hUT != null && (qUIManager = c1210260hUT.LJII) != null && (viewRootView = qUIManager.rootView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJII, viewRootView);
        }
        Iterator it = ((ArrayList) this.LJIIL.LIZ).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        C1210260hUT c1210260hUT2 = this.LJIIIZ;
        if (c1210260hUT2 != null && (panelBuilder$buildPanel$1 = c1210260hUT2.LJIIIIZZ) != null) {
            panelBuilder$buildPanel$1.getUiManager().unbind(PanelBuilder$buildPanel$1.class);
        }
        Function0<Unit> function0 = this.LJIIIIZZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZIZ(Function0<String> getSelectedResult) {
        QUIManager qUIManager;
        View viewRootView;
        String enterFrom;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        Object next;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String enterFrom2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        Intrinsics.checkNotNullParameter(getSelectedResult, "getSelectedResult");
        this.LJIIJ = false;
        String enterFromSecond = null;
        if (this.LJIIIZ == null) {
            FragmentActivity fragmentActivity = this.LIZLLL;
            ViewGroup viewGroup = this.LJII;
            C1210250hUS sharePanelListener = this.LJIILIIL;
            C1200530hEm c1200530hEm = this.LJI;
            if (c1200530hEm != null && (c1202560hI3Yk13 = c1200530hEm.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
                enterFrom2 = enterMobParams3.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", enterFrom2));
            PageFinder pageFinder = (PageFinder) this.LJIIJJI.getValue();
            C1210230hUQ c1210230hUQ = this.LJIIL;
            LinkDefaultSharePackage linkDefaultSharePackageLIZIZ = Companion.LIZIZ();
            Intrinsics.checkNotNullParameter(sharePanelListener, "sharePanelListener");
            C1087030eHi c1087030eHiLIZ = C1087670eIk.LIZ(sharePanelListener, null, 66);
            c1087030eHiLIZ.LJIIJ = false;
            CommonSharePanel.Builder builder = new CommonSharePanel.Builder(fragmentActivity, linkDefaultSharePackageLIZIZ, c1087030eHiLIZ);
            builder.setSchemaType(66);
            builder.LIZJ(Companion.LIZ(fragmentActivity, getSelectedResult, viewGroup, null, mapMapOf, pageFinder, c1210230hUQ));
            this.LJIIIZ = new C1210260hUT(builder);
        }
        C1210260hUT c1210260hUT = this.LJIIIZ;
        if (c1210260hUT != null) {
            SharePanelModel sharePanelModelInvoke = c1210260hUT.LIZIZ.invoke(c1210260hUT.LIZJ);
            sharePanelModelInvoke.l = c1210260hUT.LIZ;
            C1086920eHX c1086920eHX = c1210260hUT.LIZJ;
            Intrinsics.checkNotNullParameter(c1086920eHX, "<set-?>");
            sharePanelModelInvoke.n = c1086920eHX;
            PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1LIZ = C1069130doq.LIZ(sharePanelModelInvoke);
            c1210260hUT.LJII.init((QUIModule) panelBuilder$buildPanel$1LIZ, (Context) c1210260hUT.LJ, true);
            View viewRootView2 = c1210260hUT.LJII.rootView();
            viewRootView2.setBackground(AppCompatResources.getDrawable(viewRootView2.getContext(), R.drawable.__res_0x7f08539f));
            sharePanelModelInvoke.g = viewRootView2;
            c1210260hUT.LJII.bind(PanelBuilder$buildPanel$1.class, sharePanelModelInvoke);
            List<QUIModule> subModules = panelBuilder$buildPanel$1LIZ.getSubModules();
            if (subModules != null) {
                Iterator<T> it = subModules.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        View view2 = ((QUIModule) next).getView();
                        if (view2 != null && view2.getId() == R.id.x5d) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                QUIModule qUIModule = (QUIModule) next;
                if (qUIModule != null && (view = qUIModule.getView()) != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = 0;
                        }
                    } else {
                        marginLayoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x5b);
                    if (textView != null) {
                        textView.setText("分享给朋友");
                    }
                }
            }
            c1210260hUT.LJIIIIZZ = panelBuilder$buildPanel$1LIZ;
        }
        C1210260hUT c1210260hUT2 = this.LJIIIZ;
        if (c1210260hUT2 != null && (qUIManager = c1210260hUT2.LJII) != null && (viewRootView = qUIManager.rootView()) != null) {
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams2.bottomToBottom = 0;
            this.LJII.addView(viewRootView, layoutParams2);
            C1200530hEm c1200530hEm2 = this.LJI;
            if (c1200530hEm2 == null || (c1202560hI3Yk12 = c1200530hEm2.Yk1()) == null || (enterMobParams2 = c1202560hI3Yk12.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
                enterFrom = "";
            }
            C1200530hEm c1200530hEm3 = this.LJI;
            if (c1200530hEm3 != null && (c1202560hI3Yk1 = c1200530hEm3.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                enterFromSecond = enterMobParams.getEnterFromSecond();
            }
            C1207800hQV.LIZLLL(enterFrom, enterFromSecond, (PageFinder) this.LJIIJJI.getValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(this.LIZLLL.getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.__res_0x7f060123));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0hUS] */
    public SearchAiShareService(FragmentActivity activity, Function0<? extends Fragment> fragmentProvider, Function0<? extends InterfaceC1203340hJJ> abilityProvider, C1200530hEm c1200530hEm, final ViewGroup root, final Function0<Unit> function0) {
        new Object(root, function0) { // from class: X.0hUU
            public static final /* synthetic */ int LIZJ = 0;
            public final ViewGroup LIZ;
            public final Function0<Unit> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(root, "root");
                this.LIZ = root;
                this.LIZIZ = function0;
            }
        };
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentProvider, "fragmentProvider");
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZLLL = activity;
        this.LJ = fragmentProvider;
        this.LJFF = abilityProvider;
        this.LJI = c1200530hEm;
        this.LJII = root;
        this.LJIIIIZZ = function0;
        this.LJIIJ = true;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 526));
        this.LJIIL = new C1210230hUQ();
        this.LJIILIIL = new InterfaceC1084240eDD() { // from class: X.0hUS
            @Override // X.InterfaceC1084240eDD
            public final void LIZ(Context context, SharePackage sharePackage) {
                C1091790ePO.LIZ(sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                String enterFrom;
                String enterFromSecond;
                C1202560hI3 c1202560hI3Yk1;
                EnterMobParams enterMobParams;
                C1202560hI3 c1202560hI3Yk12;
                EnterMobParams enterMobParams2;
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                C1091790ePO.LIZJ(sharePackage, context);
                this.LIZ.LIZ();
                C1200530hEm c1200530hEm2 = this.LIZ.LJI;
                if (c1200530hEm2 == null || (c1202560hI3Yk12 = c1200530hEm2.Yk1()) == null || (enterMobParams2 = c1202560hI3Yk12.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                C1200530hEm c1200530hEm3 = this.LIZ.LJI;
                if (c1200530hEm3 != null && (c1202560hI3Yk1 = c1200530hEm3.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                    enterFromSecond = enterMobParams.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                C1207800hQV.LIZJ(enterFrom, enterFromSecond, (PageFinder) this.LIZ.LJIIJJI.getValue());
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                C1091790ePO.LIZIZ(this, sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                String enterFrom;
                String enterFromSecond;
                C1202560hI3 c1202560hI3Yk1;
                EnterMobParams enterMobParams;
                C1202560hI3 c1202560hI3Yk12;
                EnterMobParams enterMobParams2;
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                if (z) {
                    this.LIZ.LIZ();
                }
                C1200530hEm c1200530hEm2 = this.LIZ.LJI;
                if (c1200530hEm2 == null || (c1202560hI3Yk12 = c1200530hEm2.Yk1()) == null || (enterMobParams2 = c1202560hI3Yk12.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                C1200530hEm c1200530hEm3 = this.LIZ.LJI;
                if (c1200530hEm3 != null && (c1202560hI3Yk1 = c1200530hEm3.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                    enterFromSecond = enterMobParams.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                C1207800hQV.LIZIZ(enterFrom, channelKey, enterFromSecond, (PageFinder) this.LIZ.LJIIJJI.getValue());
            }
        };
    }
}
