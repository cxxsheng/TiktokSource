package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button;

import X.C1027790ckA;
import X.C1217490hg8;
import X.C14E1;
import X.C14EU;
import X.C14EV;
import X.C14EW;
import X.C14EY;
import X.C14EZ;
import X.C1681220tk5;
import X.C1AS2;
import X.C1BTA;
import X.C20273214Ed;
import X.C20273314Ee;
import X.C20273814Ej;
import X.C556270Ll0;
import X.InterfaceC1681210tk4;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC530380KkL;
import Y.ACListenerS45S0200000_33;
import Y.AObjectS92S0200000_40;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.FeedTabGuideDebugExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.homepage.feedtabguide.exp.FeedTabGuideConfigExperiment;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class FeedTabGuideBtnPresenter extends FeedBottomBtnTemplatePresenter {
    public static final /* synthetic */ int I = 0;
    public final int A;
    public C14EW B;
    public String C;
    public String D;
    public C1027790ckA E;
    public Integer F;
    public boolean G;
    public final C14EU H;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getOtherParam("tab_guide_btn_placeholder_tab") != null) {
            awemeLJJIJLIJ.removeOtherParam("tab_guide_btn_placeholder_tab");
        }
        this.F = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.G = false;
        this.B = null;
        FeedTabGuideManager feedTabGuideManager = FeedTabGuideManager.LIZ;
        C14EU listener = this.H;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) FeedTabGuideManager.LIZJ).remove(listener);
    }

    public final void LJJLIIIIJ() {
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide data ");
        sb.append(this.E);
        c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.14ET
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C14EO c14eoLIZ = C14EJ.LIZ();
                if (c14eoLIZ != null) {
                    c14eoLIZ.a.setValue(null);
                }
            }
        });
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getOtherParam("tab_guide_btn_placeholder_tab") != null) {
            awemeLJJIJLIJ.removeOtherParam("tab_guide_btn_placeholder_tab");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLL() {
        C14EZ c14ez;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onBtnShow aweme == null!");
            return;
        }
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(awemeLJJIJLIJ, this.h);
        AwemeFeedTabGuideModel.State state = null;
        if (awemeFeedTabGuideModelLIZ != null) {
            c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
        } else {
            c14ez = null;
        }
        C14EW c14ewLJI = C20273814Ej.LJI(awemeLJJIJLIJ, this.h);
        if (c14ewLJI != null && c14ewLJI.LIZIZ != null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onBtnShow");
            C14EW c14ew = this.B;
            if (c14ew != null) {
                c14ew.LIZJ = "8";
            }
            if (c14ez != null) {
                state = c14ez.LIZIZ;
            }
            AwemeFeedTabGuideModel.State state2 = AwemeFeedTabGuideModel.State.SHOWING;
            if (state != state2) {
                if (c14ez != null) {
                    c14ez.LIZ(state2);
                }
                LJJLIIIJ(true);
                return;
            }
            LJJLIIIJ(false);
            return;
        }
        C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "showBtn curButtonBaseInfo == null");
    }

    public final Map<String, String> LJJLI() {
        C1217490hg8 c1217490hg8;
        String strLIZJ;
        C14EZ c14ez;
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(LJJIJLIJ(), this.h);
        String strLIZLLL = null;
        if (awemeFeedTabGuideModelLIZ != null && (c14ez = awemeFeedTabGuideModelLIZ.LIZIZ) != null) {
            c1217490hg8 = c14ez.LIZJ;
        } else {
            c1217490hg8 = null;
        }
        if (c1217490hg8 != null) {
            strLIZJ = c1217490hg8.LIZJ();
            strLIZLLL = c1217490hg8.LIZLLL();
        } else {
            strLIZJ = null;
        }
        String str = this.C;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        linkedHashMap.put("hp_trace_id", strLIZJ);
        linkedHashMap.put("hp_button_trigger_reason", "");
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("hp_trigger_source", strLIZLLL);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("hp_trans_tab", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        Map<String, String> mapLJJLI = LJJLI();
        LJJIJLIJ();
        String str = this.C;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C1681220tk5.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1681210tk4 interfaceC1681210tk4 = (InterfaceC1681210tk4) it.next();
            String strLIZ = interfaceC1681210tk4.LIZ();
            if (strLIZ != null && strLIZ.length() != 0 && Intrinsics.areEqual(interfaceC1681210tk4.LIZ(), str)) {
                linkedHashMap.putAll(interfaceC1681210tk4.LIZLLL());
            }
        }
        mapLJJLI.putAll(linkedHashMap);
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provideShowTrackParams params ");
        sb.append(mapLJJLI);
        c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
        return mapLJJLI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.14EU] */
    public FeedTabGuideBtnPresenter(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.A = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.H = new InterfaceC530380KkL() { // from class: X.14EU
            @Override // X.InterfaceC530380KkL
            public final boolean LIZ(C1217490hg8 message) {
                C14EY c14ey;
                Intrinsics.checkNotNullParameter(message, "message");
                Aweme awemeLJJIJLIJ = this.LIZ.LJJIJLIJ();
                if (awemeLJJIJLIJ == null) {
                    C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onShowMessage aweme == null");
                    return false;
                }
                if (Intrinsics.areEqual(message.LIZ(), awemeLJJIJLIJ.getAid()) && Intrinsics.areEqual(message.LIZIZ(), this.LIZ.h)) {
                    AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(awemeLJJIJLIJ, this.LIZ.h);
                    C14EZ c14ez = null;
                    if (awemeFeedTabGuideModelLIZ != null) {
                        c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
                    }
                    C14EW c14ewLJI = C20273814Ej.LJI(awemeLJJIJLIJ, this.LIZ.h);
                    if (c14ewLJI != null && (c14ey = c14ewLJI.LIZIZ) != null) {
                        if (!Intrinsics.areEqual(this.LIZ.C, c14ey.LIZIZ) && !Intrinsics.areEqual(this.LIZ.D, c14ey.LIZ)) {
                            C1AS2 c1as2 = C1AS2.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onShowMessage verify err, curBtnTargetTabId ");
                            sb.append(this.LIZ.C);
                            sb.append(", curBtnComponentId ");
                            sb.append(this.LIZ.D);
                            sb.append(", canShowButtonBaseInfo ");
                            sb.append(c14ey);
                            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
                            return false;
                        }
                        C1AS2 c1as22 = C1AS2.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onShowMessage message ");
                        sb2.append(message);
                        sb2.append(" canShowButtonBaseInfo ");
                        sb2.append(c14ey);
                        c1as22.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb2));
                        if (c14ez != null) {
                            c14ez.LIZJ = message;
                        }
                        this.LIZ.LJJJZ(TriggerStrategy.DIRECT_SHOW);
                        return true;
                    }
                    C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onShowMessage canShowButtonBaseInfo == null");
                    return false;
                }
                C1AS2 c1as23 = C1AS2.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onShowMessage message.awemeId ");
                sb3.append(message.LIZ());
                sb3.append(", aweme.aid ");
                sb3.append(awemeLJJIJLIJ.getAid());
                sb3.append(", message.enterFrom ");
                sb3.append(message.LIZIZ());
                sb3.append(", mEventType ");
                sb3.append(this.LIZ.h);
                c1as23.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb3));
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        C14EY c14ey;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LJJJI(fragment);
        C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "observeVM");
        C14EW c14ewLJI = C20273814Ej.LJI(LJJIJLIJ(), this.h);
        if (c14ewLJI != null) {
            c14ey = c14ewLJI.LIZIZ;
        } else {
            c14ey = null;
        }
        Lazy lazy = FeedTabGuideDebugExperiment.LIZ;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.v2.observe(fragment, new AObjectS92S0200000_40(this, c14ey, 8));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJLIIL(boolean z) {
        C14EZ c14ez;
        C14EY c14ey;
        String str;
        if (z) {
            if (this.q.isShowing()) {
                C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onSelected isShowing == true");
                return;
            }
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ == null) {
                C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onSelected aweme == null!");
                return;
            }
            AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(awemeLJJIJLIJ, this.h);
            AwemeFeedTabGuideModel.State state = null;
            if (awemeFeedTabGuideModelLIZ != null) {
                c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
            } else {
                c14ez = null;
            }
            C14EW c14ewLJI = C20273814Ej.LJI(awemeLJJIJLIJ, this.h);
            if (c14ewLJI != null) {
                c14ey = c14ewLJI.LIZIZ;
            } else {
                c14ey = null;
            }
            if (c14ez != null) {
                state = c14ez.LIZIZ;
            }
            if (state != AwemeFeedTabGuideModel.State.SHOWING) {
                C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onSelected state != SHOWING");
                return;
            }
            if (c14ey == null) {
                C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onSelected canShowButtonBaseInfo == null");
                return;
            }
            String str2 = this.C;
            if (str2 != null && str2.length() != 0 && (str = this.D) != null && str.length() != 0) {
                if (Intrinsics.areEqual(this.C, c14ey.LIZIZ) && Intrinsics.areEqual(this.D, c14ey.LIZ)) {
                    C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onSelected reshow the button!");
                    LJJJZ(TriggerStrategy.DIRECT_SHOW);
                    return;
                }
                return;
            }
            C1AS2 c1as2 = C1AS2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelected targetTabId ");
            sb.append(this.C);
            sb.append(", componentId ");
            sb.append(this.D);
            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
            return;
        }
        LJJLIIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJZ(final TriggerStrategy triggerStrategy) {
        C14EZ c14ez;
        C14EY c14ey;
        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
        if (!this.G) {
            C1AS2 c1as2 = C1AS2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBtn isPrepareToShow ");
            sb.append(this.G);
            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
            return;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "showBtn aweme == null!");
            return;
        }
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(awemeLJJIJLIJ, this.h);
        AwemeFeedTabGuideModel.State state = null;
        if (awemeFeedTabGuideModelLIZ != null) {
            c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
        } else {
            c14ez = null;
        }
        C14EW c14ewLJI = C20273814Ej.LJI(awemeLJJIJLIJ, this.h);
        if (c14ewLJI != null && (c14ey = c14ewLJI.LIZIZ) != null) {
            if (c14ez != null) {
                state = c14ez.LIZIZ;
            }
            if (state == AwemeFeedTabGuideModel.State.AFTER_SHOW) {
                C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "showBtn curAwemeFeedTabGuideBtnModule state == AFTER_SHOW");
                return;
            }
            if (Intrinsics.areEqual(this.C, c14ey.LIZIZ) && Intrinsics.areEqual(this.D, c14ey.LIZ)) {
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.13uv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1AS2 c1as22 = C1AS2.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("showBtn triggerStrategy ");
                        sb2.append(triggerStrategy);
                        c1as22.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb2));
                        super/*com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter*/.LJJJZ(triggerStrategy);
                    }
                });
                return;
            }
            C1AS2 c1as22 = C1AS2.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showBtn verify err, curBtnTargetTabId ");
            sb2.append(this.C);
            sb2.append(", curBtnComponentId ");
            sb2.append(this.D);
            sb2.append(", canShowButtonBaseInfo ");
            sb2.append(c14ey);
            c1as22.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb2));
            return;
        }
        C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "showBtn curButtonBaseInfo == null");
    }

    public final void LJJLIIIJ(final boolean z) {
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        InterfaceC1791130wbM interfaceC1791130wbM;
        if (z) {
            C556270Ll0.LIZIZ(this.A, getView());
        } else {
            getView().setVisibility(0);
        }
        final C1027790ckA c1027790ckA = this.E;
        if (c1027790ckA == null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onShow data == null!!");
            return;
        }
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow data ");
        sb.append(c1027790ckA);
        c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
        if (z) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            InterfaceC1790950wb4 interfaceC1790950wb4 = null;
            if (awemeLJJIJLIJ != null) {
                commonBtnBasicInfoStructLIZ = this.q.LIZ(awemeLJJIJLIJ);
            } else {
                commonBtnBasicInfoStructLIZ = null;
            }
            C14EW c14ewLJI = C20273814Ej.LJI(LJJIJLIJ(), this.h);
            if (c14ewLJI != null && Intrinsics.areEqual(c14ewLJI.LIZIZ.LIZIZ, this.C)) {
                interfaceC1790950wb4 = c14ewLJI.LIZ;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShow first show btnData ");
            sb2.append(commonBtnBasicInfoStructLIZ);
            sb2.append(", curPizzaComponent ");
            sb2.append(interfaceC1790950wb4);
            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb2));
            if (interfaceC1790950wb4 != null && (interfaceC1791130wbM = FeedTabGuideDataManager.LIZ) != null) {
                interfaceC1791130wbM.ka(interfaceC1790950wb4);
            }
            FeedTabGuideManager.LIZLLL.LIZ(c1027790ckA);
        }
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.14EP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C14EO c14eoLIZ;
                if (z && (c14eoLIZ = C14EJ.LIZ()) != null) {
                    C1027790ckA data = c1027790ckA;
                    Intrinsics.checkNotNullParameter(data, "data");
                    c14eoLIZ.c.setValue(data);
                }
                C14EO c14eoLIZ2 = C14EJ.LIZ();
                if (c14eoLIZ2 != null) {
                    c14eoLIZ2.a.setValue(c1027790ckA);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLI(View view, C20273214Ed config) {
        InterfaceC1790950wb4 interfaceC1790950wb4;
        final String strCurrentSelectTab;
        InterfaceC1791130wbM interfaceC1791130wbM;
        C14EZ c14ez;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onBtnClick aweme == null!");
            return;
        }
        C556270Ll0.LIZ(getView(), new ALambdaS871S0100000_40(this, 118));
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(awemeLJJIJLIJ, this.h);
        String aid = null;
        if (awemeFeedTabGuideModelLIZ != null && (c14ez = awemeFeedTabGuideModelLIZ.LIZIZ) != null) {
            c14ez.LIZ(AwemeFeedTabGuideModel.State.AFTER_SHOW);
        }
        C14EW c14ew = this.B;
        if (c14ew != null) {
            c14ew.LIZJ = GeckoXAdapter.DEFAULT_BUCKET_ID;
        }
        C14EW c14ew2 = this.B;
        if (c14ew2 != null) {
            interfaceC1790950wb4 = c14ew2.LIZ;
        } else {
            interfaceC1790950wb4 = null;
        }
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBtnClick curPizzaComponent ");
        sb.append(interfaceC1790950wb4);
        c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
        if (interfaceC1790950wb4 != null && (interfaceC1791130wbM = FeedTabGuideDataManager.LIZ) != null) {
            interfaceC1791130wbM.M7(interfaceC1790950wb4);
        }
        this.q.LIZIZ();
        LJJLIIIIJ();
        final FragmentActivity activity = LJJIZ().feedItemFragment.getActivity();
        int i = config.LIZ.clickAction;
        if (i != 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onBtnClick clickActionType ");
            sb2.append(i);
            sb2.append(" return");
            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb2));
            return;
        }
        final String str = this.C;
        if (str != null && str.length() != 0) {
            String strRelease = config.LIZ.schema;
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(true);
            } else {
                strCurrentSelectTab = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onBtnClick aid ");
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                aid = awemeLJJIJLIJ2.getAid();
            }
            sb3.append(aid);
            sb3.append(" ,mEventType ");
            sb3.append(this.h);
            sb3.append(", originTabId ");
            sb3.append(strCurrentSelectTab);
            sb3.append(", targetTabId ");
            sb3.append(str);
            sb3.append(", schema ");
            sb3.append(strRelease);
            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb3));
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.14EQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C14EO c14eoLIZ;
                    C1027790ckA c1027790ckA = this.a.E;
                    if (c1027790ckA != null && (c14eoLIZ = C14EJ.LIZ()) != null) {
                        c14eoLIZ.e.setValue(c1027790ckA);
                    }
                }
            });
            if (strRelease == null || strRelease.length() == 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("aweme://land_tab?tabid=");
                sb4.append(str);
                strRelease = StringBuilderCache.release(sb4);
            }
            FeedTabGuideManager feedTabGuideManager = FeedTabGuideManager.LIZ;
            FeedTabGuideManager.LJ(FeedTabGuideManager.GuideType.BUTTON, activity, str, FeedTabGuideManager.LIZ(strRelease, FeedTabGuideManager.LIZIZ(LJJIZ()), true), new Function3<Boolean, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button.FeedTabGuideBtnPresenter$onBtnClick$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2, String str3) {
                    String str4 = str2;
                    String str5 = str3;
                    if (!bool.booleanValue()) {
                        C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "onBtnClick tabLand fail!!");
                    } else {
                        C1AS2 c1as22 = C1AS2.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onBtnClick tabLand success, build tabLandBackTask finalTabId ");
                        sb5.append(str4);
                        sb5.append(", targetTabId ");
                        sb5.append(str);
                        sb5.append(", originTabId ");
                        sb5.append(strCurrentSelectTab);
                        sb5.append(", finalSchema ");
                        sb5.append(str5);
                        c1as22.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb5));
                        if ((activity instanceof IMainActivity) && FeedTabGuideConfigExperiment.LIZ().LIZ() != null) {
                            C14E1 c14e1 = new C14E1(FeedTabGuideConfigExperiment.LIZ().LIZ());
                            if (str4 == null || str4.length() == 0 || str4 == null) {
                                str4 = str;
                            }
                            c14e1.LJ(str4, strCurrentSelectTab, str5);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        c1as2.LIZLLL("TabLandGuidePresenter", "onBtnClick targetTabId is null");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(final View view, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        C14EZ c14ez;
        C14EY c14ey;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        String aid;
        Object next;
        String str5;
        List<BtnData> list;
        Object next2;
        String str6;
        List<BtnData> list2;
        Object next3;
        final String str7;
        List<BtnData> list3;
        Object next4;
        String strReplace$default;
        List<BtnUnit> list4;
        BtnUnit btnUnit;
        final C20273214Ed c20273214EdLIZ;
        IHomeBottomTabAbility bottomTabAbility;
        String title;
        Intrinsics.checkNotNullParameter(view, "view");
        C1AS2 c1as2 = C1AS2.LIZIZ;
        c1as2.LIZLLL("TabLandGuidePresenter", "onAsyncBind");
        AwemeFeedTabGuideModel.State state = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(aweme, this.h);
            if (awemeFeedTabGuideModelLIZ != null) {
                c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
            } else {
                c14ez = null;
            }
            if (c14ez != null && c14ez.LIZIZ != AwemeFeedTabGuideModel.State.CHECKING) {
                C14EW c14ewLJI = C20273814Ej.LJI(aweme, this.h);
                if (c14ewLJI != null) {
                    c14ey = c14ewLJI.LIZIZ;
                } else {
                    c14ey = null;
                }
                if (c14ey == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAsyncBind aid ");
                    sb.append(aweme.getAid());
                    sb.append(", feedTabGuideBtnModule ");
                    sb.append(c14ez);
                    sb.append(", canShowButtonBaseInfo ");
                    sb.append(c14ey);
                    c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
                    return;
                }
                CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ = this.q.LIZ(aweme);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAsyncBind aweme ");
                sb2.append(aweme.hashCode());
                sb2.append(", aid ");
                sb2.append(aweme.getAid());
                sb2.append(", feedTabGuideModel ");
                sb2.append(awemeFeedTabGuideModelLIZ);
                sb2.append(", btnInfoStruct ");
                sb2.append(commonBtnBasicInfoStructLIZ);
                c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb2));
                if (commonBtnBasicInfoStructLIZ == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onAsyncBind aid ");
                    sb3.append(aweme.getAid());
                    sb3.append(", btnInfoStruct == null");
                    c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb3));
                    return;
                }
                Pair pairLIZ = C14EV.LIZ(commonBtnBasicInfoStructLIZ);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onAsyncBind targetTabId ");
                if (pairLIZ != null) {
                    str = (String) pairLIZ.getFirst();
                } else {
                    str = null;
                }
                sb4.append(str);
                sb4.append(", componentId ");
                if (pairLIZ != null) {
                    str2 = (String) pairLIZ.getSecond();
                } else {
                    str2 = null;
                }
                sb4.append(str2);
                sb4.append(", canShowButtonBaseInfo ");
                sb4.append(c14ey);
                c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb4));
                if (pairLIZ != null && (str3 = (String) pairLIZ.getFirst()) != null && str3.length() != 0) {
                    C1BTA c1bta = C1BTA.LIZIZ;
                    if (pairLIZ != null) {
                        str4 = (String) pairLIZ.getFirst();
                    } else {
                        str4 = null;
                    }
                    Intrinsics.checkNotNull(str4);
                    if (c1bta.LJIJJ(str4)) {
                        CharSequence charSequence = (CharSequence) pairLIZ.getSecond();
                        if (charSequence != null && charSequence.length() != 0 && Intrinsics.areEqual(pairLIZ.getFirst(), c14ey.LIZIZ) && Intrinsics.areEqual(pairLIZ.getSecond(), c14ey.LIZ)) {
                            this.C = (String) pairLIZ.getFirst();
                            this.D = (String) pairLIZ.getSecond();
                            Integer num = c14ey.LJ;
                            if (num != null && num.intValue() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!Boolean.valueOf(z).booleanValue()) {
                                num = null;
                            }
                            this.F = num;
                            Aweme awemeLJJIJLIJ = LJJIJLIJ();
                            if (awemeLJJIJLIJ != null) {
                                aid = awemeLJJIJLIJ.getAid();
                            } else {
                                aid = null;
                            }
                            String str8 = this.h;
                            String str9 = this.C;
                            this.E = new C1027790ckA(aid, str8, str9);
                            this.B = c14ewLJI;
                            if (str9 == null) {
                                str9 = "";
                            }
                            aweme.putOtherParams("tab_guide_btn_placeholder_tab", str9);
                            List<BtnData> list5 = commonBtnBasicInfoStructLIZ.btnDatas;
                            if (list5 != null) {
                                Iterator<T> it = list5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((BtnData) next).key, "component_id")) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                BtnData btnData = (BtnData) next;
                                if (btnData != null && (str5 = btnData.value) != null && (list = commonBtnBasicInfoStructLIZ.btnDatas) != null) {
                                    Iterator<T> it2 = list.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            if (Intrinsics.areEqual(((BtnData) next2).key, "target_tab_id")) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    BtnData btnData2 = (BtnData) next2;
                                    if (btnData2 != null && (str6 = btnData2.value) != null && (list2 = commonBtnBasicInfoStructLIZ.btnDatas) != null) {
                                        Iterator<T> it3 = list2.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                next3 = it3.next();
                                                if (Intrinsics.areEqual(((BtnData) next3).key, "main_title")) {
                                                    break;
                                                }
                                            } else {
                                                next3 = null;
                                                break;
                                            }
                                        }
                                        BtnData btnData3 = (BtnData) next3;
                                        if (btnData3 != null && (str7 = btnData3.value) != null && (list3 = commonBtnBasicInfoStructLIZ.btnDatas) != null) {
                                            Iterator<T> it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    next4 = it4.next();
                                                    if (Intrinsics.areEqual(((BtnData) next4).key, "sub_title")) {
                                                        break;
                                                    }
                                                } else {
                                                    next4 = null;
                                                    break;
                                                }
                                            }
                                            BtnData btnData4 = (BtnData) next4;
                                            if (btnData4 != null && (strReplace$default = btnData4.value) != null) {
                                                C1AS2 c1as22 = C1AS2.LIZIZ;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("initView componentId ");
                                                sb5.append(str5);
                                                sb5.append(", targetTabId ");
                                                sb5.append(str6);
                                                sb5.append(", mainTitle ");
                                                sb5.append(str7);
                                                sb5.append(", subTitle ");
                                                sb5.append(strReplace$default);
                                                c1as22.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb5));
                                                if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "{{tab_name}}", false, 2, (Object) null)) {
                                                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                                    if (((topTabAbility == null || (title = topTabAbility.getTitle(str6)) == null || title.length() == 0) && ((bottomTabAbility = EzHomePage.getBottomTabAbility()) == null || (title = bottomTabAbility.getTitle(str6)) == null || title.length() == 0)) || title == null || title.length() == 0) {
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("initView cannot find title for tabId ");
                                                        sb6.append(str6);
                                                        c1as22.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb6));
                                                    } else {
                                                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "{{tab_name}}", title, false, 4, (Object) null);
                                                        list4 = commonBtnBasicInfoStructLIZ.buttons;
                                                        if (list4 != null) {
                                                            final String str10 = strReplace$default;
                                                            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0ti4
                                                                public CallbackRunnable _d_p;

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    final DuxTextView duxTextView;
                                                                    final DuxTextView duxTextView2;
                                                                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                                                    final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zua);
                                                                    if (linearLayout == null || (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuc)) == null || (duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zud)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_t_res_0x7f0a852c)) == null) {
                                                                        return;
                                                                    }
                                                                    duxTextView.setText(str7);
                                                                    duxTextView2.setText(str10);
                                                                    C21620319cc c21620319cc = C21620319cc.LIZIZ;
                                                                    C1679960ti3 c1679960ti3LIZIZ = c21620319cc.LIZJ().LIZIZ();
                                                                    if (c1679960ti3LIZIZ != null) {
                                                                        float f = c1679960ti3LIZIZ.LIZ;
                                                                        duxTextView.setTextSize(1, f);
                                                                        duxTextView2.setTextSize(1, f);
                                                                        float f2 = c1679960ti3LIZIZ.LJ;
                                                                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                                                        layoutParams.height = (int) (layoutParams.height * f2);
                                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                                                                    } else if (FeedMainModuleLargeFontAdaption.LIZ()) {
                                                                        float f3 = c21620319cc.dataService().LIZIZ().LIZ;
                                                                        duxTextView.setTextSize(1, f3);
                                                                        duxTextView2.setTextSize(1, f3);
                                                                        float f4 = c21620319cc.dataService().LIZIZ().LJ;
                                                                        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                                                        layoutParams2.height = (int) (layoutParams2.height * f4);
                                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                                                                    }
                                                                    final String str11 = str10;
                                                                    linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.08HK
                                                                        @Override // android.view.View.OnLayoutChangeListener
                                                                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                                                            TextPaint paint = duxTextView2.getPaint();
                                                                            String strSubstring = str11.substring(0, Math.min(4, duxTextView2.getText().toString().length()));
                                                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                                            duxTextView.setMaxWidth((((linearLayout.getWidth() - linearLayout.getPaddingStart()) - linearLayout.getPaddingEnd()) - ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() + ViewExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) + ViewExtKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById))) - ((int) paint.measureText(strSubstring)));
                                                                            linearLayout.removeOnLayoutChangeListener(this);
                                                                        }
                                                                    });
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.getView(), new ACListenerS45S0200000_33(this, c20273214EdLIZ, 3));
                                                                    this.G = true;
                                                                }
                                                            });
                                                        }
                                                    }
                                                } else {
                                                    list4 = commonBtnBasicInfoStructLIZ.buttons;
                                                    if (list4 != null && (btnUnit = (BtnUnit) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null && (c20273214EdLIZ = C20273314Ee.LIZ(btnUnit)) != null) {
                                                        final String str102 = strReplace$default;
                                                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0ti4
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                final DuxTextView duxTextView;
                                                                final DuxTextView duxTextView2;
                                                                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                                                final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zua);
                                                                if (linearLayout == null || (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuc)) == null || (duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zud)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_t_res_0x7f0a852c)) == null) {
                                                                    return;
                                                                }
                                                                duxTextView.setText(str7);
                                                                duxTextView2.setText(str102);
                                                                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                                                                C1679960ti3 c1679960ti3LIZIZ = c21620319cc.LIZJ().LIZIZ();
                                                                if (c1679960ti3LIZIZ != null) {
                                                                    float f = c1679960ti3LIZIZ.LIZ;
                                                                    duxTextView.setTextSize(1, f);
                                                                    duxTextView2.setTextSize(1, f);
                                                                    float f2 = c1679960ti3LIZIZ.LJ;
                                                                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                                                    layoutParams.height = (int) (layoutParams.height * f2);
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                                                                } else if (FeedMainModuleLargeFontAdaption.LIZ()) {
                                                                    float f3 = c21620319cc.dataService().LIZIZ().LIZ;
                                                                    duxTextView.setTextSize(1, f3);
                                                                    duxTextView2.setTextSize(1, f3);
                                                                    float f4 = c21620319cc.dataService().LIZIZ().LJ;
                                                                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                                                    layoutParams2.height = (int) (layoutParams2.height * f4);
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                                                                }
                                                                final String str11 = str102;
                                                                linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.08HK
                                                                    @Override // android.view.View.OnLayoutChangeListener
                                                                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                                                        TextPaint paint = duxTextView2.getPaint();
                                                                        String strSubstring = str11.substring(0, Math.min(4, duxTextView2.getText().toString().length()));
                                                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                                        duxTextView.setMaxWidth((((linearLayout.getWidth() - linearLayout.getPaddingStart()) - linearLayout.getPaddingEnd()) - ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() + ViewExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) + ViewExtKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById))) - ((int) paint.measureText(strSubstring)));
                                                                        linearLayout.removeOnLayoutChangeListener(this);
                                                                    }
                                                                });
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.getView(), new ACListenerS45S0200000_33(this, c20273214EdLIZ, 3));
                                                                this.G = true;
                                                            }
                                                        });
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            FeedTabGuideManager feedTabGuideManager = FeedTabGuideManager.LIZ;
                            C14EU listener = this.H;
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            ((ArrayList) FeedTabGuideManager.LIZJ).add(listener);
                            return;
                        }
                        return;
                    }
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("onAsyncBind targetTabId ");
                sb7.append(this.C);
                sb7.append(" isTabExist = false");
                c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb7));
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("onAsyncBind aid ");
            sb8.append(aweme.getAid());
            sb8.append(", feedTabGuideBtnModule ");
            sb8.append(c14ez);
            sb8.append(", state ");
            if (c14ez != null) {
                state = c14ez.LIZIZ;
            }
            sb8.append(state);
            c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb8));
        }
    }
}
