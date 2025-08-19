package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo;

import X.AbstractC2204171B8i;
import X.C1685650trE;
import X.C1685680trH;
import X.C1685970trk;
import X.C1688390tve;
import X.InterfaceC1687100ttZ;
import X.InterfaceC1688400tvf;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheCardPlayExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PlayableCardLoadingSettings;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover.LazyMoveCoverToQuickPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.CancelLongPressPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.GestureDispatchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.LongPressPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.ScrollToMidPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.SingleClickPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.loading.LoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.multiSpeed.MultiSpeedPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.multiSpeed.OPlayerMultiSpeedPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.ShowIfPlayPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.SwitchStylePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.WeakenStyleDispatchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.danmaku.DanmakuSwitchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape.LandscapePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape.LandscapeSwitchIconPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.mute.MuteSwitchUiPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.mute.OPlayerMutePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.OPlayerBridgePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.seekbar.OPlayerSeekbarPresenter;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* loaded from: classes28.dex */
public final class PlayerContainerSection extends C2Section {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 661));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(535));

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new WeakenStyleDispatchPresenter(), new ScrollToMidPresenter()});
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1685650trE.class);
        Integer numValueOf = Integer.valueOf(R.id.tk0);
        return MapsKt__MapsKt.mapOf(TuplesKt.to(orCreateKotlinClass, numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1685970trk.class), numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        final List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        final Function1 function1 = (Function1) this.j.getValue();
        final InterfaceC1687100ttZ interfaceC1687100ttZ = (InterfaceC1687100ttZ) this.i.getValue();
        List<C2Section> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C2Section(listEmptyList, function1) { // from class: X.0tqu
            public final int i;
            public final List<C1685430tqs> j;
            public final Function1<C1683830toI, Unit> k;
            public final Lazy l;

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                ArrayList arrayList = new ArrayList();
                if (((C0LRO) CacheCardPlayExperiment.LIZIZ.getValue()).LIZ() && CacheSetting.LIZ().LJI()) {
                    arrayList.add(new LazyOPlayerBridgePresenter(new C1685390tqo(this.i, DPlayerScene.ML_VIDEO_CHANNEL, this.k)));
                } else {
                    arrayList.add(new OPlayerBridgePresenter(new C1685390tqo(this.i, DPlayerScene.ML_VIDEO_CHANNEL, this.k)));
                }
                arrayList.add(new PlayVideoPresenter());
                arrayList.add(new C944110aZC());
                arrayList.add(new OPlayerMultiSpeedPresenter());
                arrayList.add(new OPlayerMutePresenter());
                arrayList.add(new OPlayerSeekbarPresenter());
                arrayList.addAll(this.j);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1685430tqs c1685430tqs = (C1685430tqs) it.next();
                    QUIManager uiManager = (QUIManager) this.l.getValue();
                    c1685430tqs.getClass();
                    Intrinsics.checkNotNullParameter(uiManager, "uiManager");
                    c1685430tqs.a = uiManager;
                }
                return arrayList;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                int i = this.i;
                c1688390tve.getClass();
                return new C1687450tu8(i);
            }

            {
                Intrinsics.checkNotNullParameter(listEmptyList, "presenters");
                Intrinsics.checkNotNullParameter(function1, "dClientConfig");
                this.i = R.id.tk0;
                this.j = listEmptyList;
                this.k = function1;
                this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(538));
            }
        }, new C2Section(interfaceC1687100ttZ) { // from class: X.0trG
            public final InterfaceC1687100ttZ i;

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new C2Section[]{new C1687090ttY(this.i), new C1686500tsb()});
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                ArrayList arrayList = new ArrayList();
                if (((C0LRO) CacheCardPlayExperiment.LIZIZ.getValue()).LIZ() && CacheSetting.LIZ().LJI()) {
                    arrayList.add(new LazyMoveCoverToQuickPresenter());
                    return arrayList;
                }
                arrayList.add(new AbstractC2204171B8i() { // from class: X.0Lkm
                    @Override // X.AbstractC2204171B8i
                    public final void onCardViewCreated(View itemView) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        super.onCardViewCreated(itemView);
                        View rootView = getRootView();
                        if (rootView != null) {
                            ViewParent parent = rootView.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, rootView);
                            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sm_);
                            if (viewGroup != null) {
                                viewGroup.addView(rootView);
                            }
                        }
                    }
                });
                return arrayList;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687090ttY.class), Integer.valueOf(R.id.fc0)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1686500tsb.class), Integer.valueOf(R.id.fcl)));
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1687100ttZ, "coverConfig");
                this.i = interfaceC1687100ttZ;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688400tvf.LIZIZ.getClass();
                return new C1687450tu8(R.id.fa8);
            }
        }, new C2Section() { // from class: X.0trC
            public final ViewGroup.MarginLayoutParams i;

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsKt.mutableListOf(new SwitchStylePresenter(), new AbstractC2204171B8i() { // from class: X.0MBz
                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        super.onBindData(aweme);
                        View rootView = getRootView();
                        if (rootView != null) {
                            C1BG0.LIZIZ(rootView);
                        }
                    }
                }, new ShowIfPlayPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                List<C2Section> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1685510tr0(this.i) { // from class: X.0tr4
                    @Override // X.AbstractC1685510tr0
                    public final int LJJIJIIJI() {
                        return R.drawable.__res_0x7f0848d1;
                    }

                    @Override // X.AbstractC1685510tr0
                    public final int LJJIJIIJIL() {
                        return R.id.j9a;
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                    public final List<AbstractC2204171B8i> LJIILIIL() {
                        return CollectionsKt__CollectionsJVMKt.listOf(new DanmakuSwitchPresenter());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                    }
                }, new AbstractC1685510tr0(this.i) { // from class: X.0tqx
                    @Override // X.AbstractC1685510tr0
                    public final int LJJIJIIJI() {
                        return R.drawable.__res_0x7f0848e3;
                    }

                    @Override // X.AbstractC1685510tr0
                    public final int LJJIJIIJIL() {
                        return R.id.m_5;
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                    public final List<AbstractC2204171B8i> LJIILIIL() {
                        return CollectionsKt__CollectionsJVMKt.listOf(new MuteSwitchUiPresenter());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                    }
                });
                if (!C1688500tvp.LIZJ()) {
                    final ViewGroup.MarginLayoutParams marginLayoutParams = this.i;
                    listMutableListOf2.add(new AbstractC1685510tr0(marginLayoutParams) { // from class: X.0trD
                        public final int j;

                        @Override // X.AbstractC1685510tr0
                        public final int LJJIJIIJI() {
                            return R.drawable.__res_0x7f0814b3;
                        }

                        @Override // X.AbstractC1685510tr0
                        public final int LJJIJIIJIL() {
                            return this.j;
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                        public final List<AbstractC2204171B8i> LJIILIIL() {
                            List<AbstractC2204171B8i> listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(new LandscapePresenter());
                            if (C1B5F.LIZIZ()) {
                                listMutableListOf3.add(new LandscapeSwitchIconPresenter());
                            }
                            return listMutableListOf3;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(marginLayoutParams);
                            Intrinsics.checkNotNullParameter(marginLayoutParams, "config");
                            this.j = R.id.m76;
                        }
                    });
                }
                return listMutableListOf2;
            }

            {
                float f = 24;
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (JXHomePageC2UIExp.LIZIZ() != null) {
                    float f2 = 22;
                    marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float f3 = 8;
                    marginLayoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    float f4 = 8;
                    marginLayoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                this.i = marginLayoutParams;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688400tvf.LIZIZ.getClass();
                return new C1687450tu8(R.id.zrg);
            }
        }, new C2Section() { // from class: X.0trE
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new MultiSpeedPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d25fb);
            }
        }, new C2Section() { // from class: X.0trk
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new GestureDispatchPresenter(), new LongPressPresenter(), new SingleClickPresenter(), new CancelLongPressPresenter()});
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688400tvf.LIZIZ.getClass();
                return new C1687450tu8(R.id.tk0);
            }
        });
        C1685680trH.LIZ(new C2Section() { // from class: X.0trF
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new LoadingPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d25fa);
            }
        }, listMutableListOf, ((Boolean) PlayableCardLoadingSettings.LIZ.getValue()).booleanValue());
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d2603);
    }
}
