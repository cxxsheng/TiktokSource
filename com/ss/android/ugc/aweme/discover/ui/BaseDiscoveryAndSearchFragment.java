package com.ss.android.ugc.aweme.discover.ui;

import X.AbstractC1167660gNl;
import X.C0YIN;
import X.C0Z8Z;
import X.C0Z90;
import X.C0ZDI;
import X.C1162890gG4;
import X.C1163010gGG;
import X.C1163210gGa;
import X.C1163250gGe;
import X.C1163610gHE;
import X.C1163810gHY;
import X.C1164230gIE;
import X.C1164240gIF;
import X.C1164300gIL;
import X.C1164320gIN;
import X.C1164360gIR;
import X.C1164410gIW;
import X.C1164430gIY;
import X.C1164510gIg;
import X.C1164640gIt;
import X.C1165900gKv;
import X.C1166270gLW;
import X.C1166280gLX;
import X.C1166810gMO;
import X.C1166910gMY;
import X.C1167060gMn;
import X.C1167680gNn;
import X.C1167710gNq;
import X.C1167760gNv;
import X.C1167820gO1;
import X.C1168140gOX;
import X.C1181120gjT;
import X.C1195900h7J;
import X.C1209850hTo;
import X.C1IQT;
import X.C1IUN;
import X.C3263018g;
import X.C331701Ai;
import X.C389301Wm;
import X.C389401Wn;
import X.C546101xo;
import X.C788130Up6;
import X.C817760Vvn;
import X.C886340Yj7;
import X.C900880ZFr;
import X.InterfaceC1164380gIT;
import X.InterfaceC1165640gKV;
import X.InterpolatorC291820BPd;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS159S0100000_21;
import Y.AObjectS164S0100000_26;
import Y.AObjectS505S0100000_26;
import Y.AObserverS256S0100000_26;
import Y.ARunnableS362S0100000_26;
import Y.ATListenerS632S0100000_26;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchBarBorder;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleV2Config;
import com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMiddlePageInfo;
import com.ss.android.ugc.aweme.discover.model.SearchStateData;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.StayEnterSearchViewModel;
import com.ss.android.ugc.aweme.discover.model.input.KeyWordInputStatus;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hint.SearchHintPresenter;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.abtest.experiment.LifeChannelGoldTaskExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchExperienceOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardStartupOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.EnterSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchBarClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchMiddlePageClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class BaseDiscoveryAndSearchFragment extends AmeBaseFragment implements Observer<C886340Yj7<TypeWords>>, InterfaceC1164380gIT, InterfaceC1165640gKV {
    public static final /* synthetic */ int R = 0;
    public SearchIntermediateViewModel A;
    public C1163250gGe B;
    public C0Z90 C;
    public SearchStateData D;
    public SearchHintPresenter E;
    public C900880ZFr F;
    public SearchComponentContext I;
    public String L;
    public Long M;
    public View c;
    public ViewGroup d;
    public View e;
    public EditText f;
    public ImageButton g;
    public FrameLayout h;
    public ViewGroup j;
    public FrameLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f9480m;
    public FrameLayout n;
    public FrameLayout o;
    public SearchIntermediateView p;
    public ImageView q;
    public ImageButton r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f9481t;
    public SearchStateViewModel u;
    public C1164240gIF v;
    public C1163210gGa w;
    public AbstractC1167660gNl x;
    public StayEnterSearchViewModel y;
    public C1163610gHE z;
    public final boolean G = C0Z8Z.LIZ();
    public final KeyWordInputStatus H = new KeyWordInputStatus();

    /* renamed from: J, reason: collision with root package name */
    public int f9478J = -1;
    public String K = C817760Vvn.LJFF(R.string.__res_0x7f1178a7);
    public boolean N = true;

    /* renamed from: O, reason: collision with root package name */
    public SuggestViewModel f9479O = null;
    public int P = 0;
    public int Q = 0;

    public abstract void AV(String str);

    public boolean BV() {
        return true;
    }

    public boolean CV() {
        return true;
    }

    public abstract String FV();

    public abstract String IV();

    public abstract void JV();

    public abstract String KV();

    public abstract String MV();

    public abstract String NV();

    public abstract String OV();

    public abstract Integer PV();

    public abstract String RV();

    public abstract String SV();

    public abstract String UV();

    public abstract void WV(boolean z);

    public abstract void XV();

    public abstract void YV(Long l, String str);

    public abstract void cW();

    public void gW() {
    }

    public abstract String getAuthorId();

    public abstract String getEnterFrom();

    public abstract String getEnterFromSecond();

    public abstract int getLayout();

    public abstract String getPreviousPage();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/BaseDiscoveryAndSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDiscoveryAndSearchFragment";
    }

    public abstract boolean handleTouchEvent(MotionEvent motionEvent);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public abstract void jW();

    public abstract void kW(String str);

    public abstract void lW(SearchResultParam searchResultParam);

    public abstract void mW();

    public void rW(String str, SearchResultParam searchResultParam) {
    }

    public void sW(String str, SearchResultParam searchResultParam) {
    }

    public void tW(String str, SearchResultParam searchResultParam) {
    }

    public boolean uW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.C.c, null);
    }

    public static String GV() {
        String commentPanelIsOpened;
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ == null || (commentPanelIsOpened = searchEnterParamLLIIIILZ.getCommentPanelIsOpened()) == null) {
            return "";
        }
        return commentPanelIsOpened;
    }

    public final String HV() {
        int currentState = getCurrentState();
        if (currentState == 2) {
            return "search_result_page";
        }
        if (currentState == 3) {
            SearchIntermediateView searchIntermediateView = this.p;
            if (searchIntermediateView != null && searchIntermediateView.LIZJ()) {
                return "sug";
            }
            return "search_middle_page";
        }
        return "";
    }

    public void dW() {
        if (!SearchKeyboardStartupOptExperiment.getConfig().getEnableSoftInputMode()) {
            getActivity().getWindow().setSoftInputMode(50);
        }
    }

    public final int getCurrentState() {
        Integer value = this.u.searchState.getValue();
        if (value == null) {
            JV();
            return 2;
        }
        return value.intValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1163210gGa c1163210gGa = this.w;
        if (c1163210gGa != null) {
            ((LinkedHashMap) c1163210gGa.b).clear();
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C1163210gGa.class, c1163210gGa);
        }
        AbstractC1167660gNl abstractC1167660gNl = this.x;
        if (abstractC1167660gNl != null) {
            abstractC1167660gNl.unBind();
        }
    }

    public final void vV() {
        Lazy lazy = SearchInputStyleAB.LIZ;
        if (!SearchInputStyleAB.LJ(getEnterFrom())) {
            return;
        }
        TextView textView = this.l;
        SearchBarBorder searchBarBorder = SearchInputStyleConfig.LIZ;
        textView.setBackground(SearchInputStyleConfig.LIZIZ(getEnterFrom(), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fW() {
        /*
            r3 = this;
            android.widget.FrameLayout r0 = r3.k
            if (r0 == 0) goto L3e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L3e
            com.ss.android.ugc.aweme.search.mob.visualsearch.SearchScanShowMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.visualsearch.SearchScanShowMobEvent
            r2.<init>()
            java.lang.String r0 = r3.getEnterFrom()
            r2.LJJIJIIJI(r0)
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r3.A
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r3.A
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            if (r1 != 0) goto L3f
            java.lang.String r0 = "visual_general_search_result"
        L38:
            r2.LJJJLZIJ(r0)
            r2.post()
        L3e:
            return
        L3f:
            r0 = 1
            if (r1 == r0) goto L4b
            r0 = 2
            if (r1 != r0) goto L48
            java.lang.String r0 = "sug"
            goto L38
        L48:
            java.lang.String r0 = ""
            goto L38
        L4b:
            java.lang.String r0 = "middle_page"
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment.fW():void");
    }

    public void eW() {
        FrameLayout frameLayout;
        if (this.G) {
            this.F = (C900880ZFr) ViewModelProviders.of(getActivity()).get(C900880ZFr.class);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f9480m, new ACListenerS63S0100000_26(this, 9));
        ARunnableS362S0100000_26 aRunnableS362S0100000_26 = new ARunnableS362S0100000_26(this, 5);
        if (C1163010gGG.LIZ(getActivity()) && (frameLayout = this.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS63S0100000_26(aRunnableS362S0100000_26, 10));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS63S0100000_26(aRunnableS362S0100000_26, 11));
        final C1164240gIF c1164240gIF = this.v;
        EditText editText = this.f;
        c1164240gIF.getClass();
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0gID
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    C1164240gIF c1164240gIF2 = c1164240gIF;
                    String string = editable.toString();
                    c1164240gIF2.getClass();
                    if (TextUtils.isEmpty(string)) {
                        c1164240gIF2.LIZJ = true;
                        return;
                    }
                    if (!c1164240gIF2.LIZJ) {
                        return;
                    }
                    if (TextUtils.isEmpty(c1164240gIF2.LIZIZ)) {
                        ((ArrayList) c1164240gIF2.LIZ).add(string);
                        c1164240gIF2.LIZIZ = string;
                        return;
                    }
                    int length = c1164240gIF2.LIZIZ.length();
                    int length2 = string.length();
                    if (length == length2) {
                        return;
                    }
                    if (length > length2) {
                        c1164240gIF2.LIZJ = false;
                        c1164240gIF2.LIZIZ = null;
                        ((ArrayList) c1164240gIF2.LIZ).clear();
                    } else if (!string.startsWith(c1164240gIF2.LIZIZ)) {
                        c1164240gIF2.LIZJ = false;
                        c1164240gIF2.LIZIZ = null;
                        ((ArrayList) c1164240gIF2.LIZ).clear();
                    } else {
                        ((ArrayList) c1164240gIF2.LIZ).add(string.substring(length));
                        c1164240gIF2.LIZIZ = string;
                    }
                }
            });
        }
        this.f.addTextChangedListener(new TextWatcher() { // from class: X.0gH1
            public String a = "";
            public int b;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = this.c;
                String string = editable.toString();
                baseDiscoveryAndSearchFragment.getClass();
                String textWord = BaseDiscoveryAndSearchFragment.VV(string);
                BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment2 = this.c;
                String str = this.a;
                EditText editText2 = baseDiscoveryAndSearchFragment2.f;
                if (editText2 instanceof SearchEditText) {
                    baseDiscoveryAndSearchFragment2.H.LJFF(str, textWord, ((SearchEditText) editText2).l);
                    ((SearchEditText) baseDiscoveryAndSearchFragment2.f).setPastedAction(false);
                }
                this.c.hW(textWord);
                this.c.getClass();
                BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment3 = this.c;
                if (baseDiscoveryAndSearchFragment3.G) {
                    C900880ZFr c900880ZFr = baseDiscoveryAndSearchFragment3.F;
                    c900880ZFr.getClass();
                    Intrinsics.checkNotNullParameter(textWord, "textWord");
                    C900880ZFr.Yk1(c900880ZFr, textWord, 4);
                }
                BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment4 = this.c;
                String str2 = this.a;
                String string2 = editable.toString();
                baseDiscoveryAndSearchFragment4.getClass();
                SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
                if (searchEnterParamLLIIIILZ != null && C1167910gOA.LIZ(searchEnterParamLLIIIILZ)) {
                    EditText editText3 = baseDiscoveryAndSearchFragment4.f;
                    if (editText3 instanceof SearchEditText) {
                        if (!((SearchEditText) editText3).getSetTextAction()) {
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(string2)) {
                                BaseDiscoveryAndSearchFragment.pW("sug");
                                C1166950gMc.LJFF = true;
                            } else if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(string2)) {
                                BaseDiscoveryAndSearchFragment.pW("page");
                            }
                        }
                        ((SearchEditText) baseDiscoveryAndSearchFragment4.f).setSetTextAction(false);
                    }
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.a = charSequence.toString();
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.length() == 0 && this.b != 0) {
                    this.c.jW();
                }
                this.b = charSequence.length();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, new ATListenerS632S0100000_26(this, 2));
        ViewCompat.setAccessibilityDelegate(this.f, new AccessibilityDelegateCompat() { // from class: X.0hE7
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setRoleDescription("搜索栏");
                if (view instanceof EditText) {
                    EditText editText2 = (EditText) view;
                    if (!TextUtils.isEmpty(editText2.getText())) {
                        accessibilityNodeInfoCompat.setHintText("");
                        accessibilityNodeInfoCompat.setText(editText2.getText());
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1 && C1199890hDk.LIZIZ()) {
                    this.a.XV();
                    EditText editText2 = this.a.f;
                    editText2.setSelection(editText2.length());
                }
                if (accessibilityEvent.getEventType() == 8192 && this.a.f.getText().toString().equals("")) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        this.a.f.setAccessibilityPaneTitle("搜索内容已清空");
                    } else {
                        this.a.f.announceForAccessibility("搜索内容已清空");
                    }
                }
            }
        });
        this.f.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05JW
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (!NoDoubleClickUtils.isDoubleClick(textView) && i == 3) {
                    String strVV = BaseDiscoveryAndSearchFragment.VV(this.a.f.getText().toString());
                    this.a.oW(strVV, true);
                    this.a.YV(0L, strVV);
                }
                return true;
            }
        });
        if (!C1163010gGG.LIZJ(getActivity())) {
            if (BV()) {
                this.k.setVisibility(0);
                this.k.setEnabled(true);
            } else {
                this.k.setVisibility(8);
                this.k.setEnabled(false);
            }
        }
    }

    public final void zW() {
        if (this.k != null && this.g != null && this.f != null && getContext() != null) {
            if (this.P == 0) {
                this.P = (int) UIUtils.dip2Px(getContext(), 32.5f);
            }
            int iDip2Px = this.P;
            if (this.k.getVisibility() == 0 && this.g.getVisibility() == 0) {
                if (this.Q == 0) {
                    this.Q = (int) UIUtils.dip2Px(getContext(), 61.5f);
                }
                iDip2Px = this.Q;
            }
            if ((!BV()) && this.k.getVisibility() == 8 && this.g.getVisibility() == 8) {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 3.0f);
            }
            EditText editText = this.f;
            editText.setPadding(editText.getPaddingLeft(), this.f.getPaddingTop(), iDip2Px, this.f.getPaddingBottom());
        }
    }

    public static void EV(View view) {
        if (SearchStartupPerfOptExperiment.LIZJ) {
            int iLIZ = SearchTools.LIZ(44.0f);
            C0YIN.LIZJ(view, iLIZ, iLIZ, true);
        } else {
            int iLIZ2 = SearchTools.LIZ(C1IQT.LIZIZ.getFloat("search_input_touch_size", 44.0f));
            C0YIN.LIZJ(view, iLIZ2, iLIZ2, true);
        }
    }

    public static String VV(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("\u200b")) {
            return str.replace("\u200b", "").trim();
        }
        return str;
    }

    @Override // X.InterfaceC1164380gIT
    public void dQ(SearchResultParam searchResultParam) {
        if (getCurrentState() == 3 && !TextUtils.isEmpty(searchResultParam.getKeyword())) {
            lW(searchResultParam);
        }
    }

    public static void pW(String str) {
        String enterSearchFrom;
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            enterSearchFrom = searchEnterParamLLIIIILZ.getEnterSearchFrom();
        } else {
            enterSearchFrom = "";
        }
        EnterSearchMobEvent enterSearchMobEvent = new EnterSearchMobEvent();
        enterSearchMobEvent.LJJIJIIJI(enterSearchFrom);
        enterSearchMobEvent.LIZLLL("enter_type", str);
        enterSearchMobEvent.LIZLLL("current_page", "middle_page");
        enterSearchMobEvent.LJLJL(searchEnterParamLLIIIILZ);
        enterSearchMobEvent.post();
    }

    @Subscribe
    public void onSearchSugCompletionEvent(C1164320gIN c1164320gIN) {
        String str;
        if (isActive() && c1164320gIN != null && (str = c1164320gIN.LIZ) != null && str.length() != 0) {
            this.f.setText(str);
            this.f.setSelection(str.length());
            kW("click_sug_completion");
        }
    }

    public void setCurrentState(int i) {
        this.u.searchState.setValue(Integer.valueOf(i));
        this.D.Yk1().setValue(Integer.valueOf(i));
        if (i == 3) {
            this.o.setVisibility(4);
        } else {
            this.o.setVisibility(0);
        }
    }

    public final void wW(boolean z) {
        if (this.k == null) {
            return;
        }
        if (z && BV()) {
            if (this.k.getVisibility() != 0) {
                this.k.setVisibility(0);
                this.k.setEnabled(true);
                zW();
                return;
            }
            return;
        }
        if (this.k.getVisibility() == 8) {
            return;
        }
        this.k.setVisibility(8);
        this.k.setEnabled(false);
        zW();
    }

    public String TV(C1166810gMO c1166810gMO) {
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1162890gG4.LIZJ(context)) {
            String strLIZIZ = C1162890gG4.LIZIZ(context);
            SearchMiddlePageInfo.Companion.getClass();
            if (Intrinsics.areEqual(strLIZIZ, SearchMiddlePageInfo.POI_TAB_SCENE)) {
                return C1164410gIW.LIZ(c1166810gMO, UV());
            }
        }
        if (TextUtils.isEmpty(SV())) {
            return C1164430gIY.LIZ(UV());
        }
        return SV();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C886340Yj7 c886340Yj7 = (C886340Yj7) obj;
        c886340Yj7.getClass();
        TypeWords typeWords = (TypeWords) c886340Yj7.LIZ;
        if (typeWords != null && !CollectionUtils.isEmpty(typeWords.LIZLLL())) {
            Word word = typeWords.LIZLLL().get(0);
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LLIIJLIL(0);
            trendingWordsShowMobEvent.LLIIL("search_bar_outer");
            trendingWordsShowMobEvent.LLIIIZ(word.getWord());
            trendingWordsShowMobEvent.LJJIJIL(word.getId());
            trendingWordsShowMobEvent.LJJJJZI(GV());
            trendingWordsShowMobEvent.LJLJLJ();
            trendingWordsShowMobEvent.post();
        }
    }

    public final void vW(boolean z) {
        ImageButton imageButton = this.g;
        if (imageButton == null) {
            return;
        }
        if (z) {
            if (imageButton.getVisibility() != 0) {
                this.g.setVisibility(0);
                zW();
            }
        } else if (imageButton.getVisibility() != 8) {
            this.g.setVisibility(8);
            zW();
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (this.j != null) {
            if (boolValueOf.booleanValue()) {
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(8);
            }
        }
    }

    public final void aW(boolean z) {
        String groupId;
        long j;
        SearchIntermediateView searchIntermediateView = this.p;
        final C1164360gIR c1164360gIR = searchIntermediateView.f;
        c1164360gIR.LIZ();
        if (c1164360gIR.LIZLLL != 1) {
            if (c1164360gIR.LIZ == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                c1164360gIR.LIZ = valueAnimator;
                valueAnimator.setFloatValues(0.0f, 1.0f);
                int i = c1164360gIR.LIZJ;
                if (i == 0) {
                    j = 200;
                } else {
                    j = i;
                }
                if (!z) {
                    j = 0;
                }
                c1164360gIR.LIZ.setDuration(j);
                c1164360gIR.LIZ.setInterpolator(new InterpolatorC291820BPd(0.32f, 0.94f, 0.6f, 1.0f));
                c1164360gIR.LIZ.addUpdateListener(new AUListenerS211S0100000_26(c1164360gIR, 12));
                TimonTransmit.android_animation_Animator_addListener(c1164360gIR.LIZ, new AnimatorListenerAdapter() { // from class: X.0gIU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        C1164360gIR c1164360gIR2 = (C1164360gIR) c1164360gIR;
                        c1164360gIR2.LJ.setVisibility(8);
                        c1164360gIR2.LIZJ = BalanceExecutionNormalLow.ID;
                        c1164360gIR2.LJFF = UnitUtils.dp2px(0.0d);
                        c1164360gIR.LIZLLL = 1;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        C1164360gIR c1164360gIR2 = (C1164360gIR) c1164360gIR;
                        c1164360gIR2.LJ.setTranslationY(0.0f);
                        c1164360gIR2.LJ.setAlpha(1.0f);
                    }
                });
            }
            c1164360gIR.LIZ.start();
        }
        SearchIntermediateViewModel searchIntermediateViewModel = searchIntermediateView.a;
        String enterSearchFrom = null;
        if (searchIntermediateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intermediateViewModel");
            searchIntermediateViewModel = null;
        }
        searchIntermediateViewModel.Nl1(0);
        if (2 != getCurrentState() && this.f9479O != null) {
            SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
            if (searchEnterParam != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                groupId = searchEnterParam.getGroupId();
            } else {
                groupId = null;
            }
            this.f9479O.fl1(enterSearchFrom, groupId);
            this.f9479O.Zk1();
        }
    }

    public void nW(Integer num) {
        SearchIntermediateViewModel searchIntermediateViewModel = null;
        if (!CV()) {
            if (uW()) {
                String keyword = this.f.getText().toString();
                SearchIntermediateView searchIntermediateView = this.p;
                KeyWordInputStatus keyWordInputStatus = this.H;
                searchIntermediateView.getClass();
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                searchIntermediateView.LIZ(false);
                searchIntermediateView.LIZLLL(false);
                SearchIntermediateViewModel searchIntermediateViewModel2 = searchIntermediateView.a;
                if (searchIntermediateViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("intermediateViewModel");
                } else {
                    searchIntermediateViewModel = searchIntermediateViewModel2;
                }
                searchIntermediateViewModel.getClass();
                Integer value = searchIntermediateViewModel.yl1().getValue();
                if (value == null || value.intValue() != 3) {
                    searchIntermediateViewModel.Wl1(keyword, keyWordInputStatus);
                    searchIntermediateViewModel.Nl1(3);
                }
                setCurrentState(3);
                this.p.setOpenSugFromState(getCurrentState());
                return;
            }
            return;
        }
        SuggestViewModel suggestViewModel = this.f9479O;
        if (suggestViewModel != null) {
            suggestViewModel.bl1().setValue(num);
        }
        String keyword2 = this.f.getText().toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseDiscoveryAndSearchFragment: openSearchSug, text = ");
        sb.append(keyword2);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        if (this.p.LIZJ()) {
            SearchIntermediateView searchIntermediateView2 = this.p;
            KeyWordInputStatus keyWordInputStatus2 = this.H;
            searchIntermediateView2.getClass();
            Intrinsics.checkNotNullParameter(keyword2, "keyword");
            searchIntermediateView2.LIZ(false);
            searchIntermediateView2.LIZLLL(false);
            SearchIntermediateViewModel searchIntermediateViewModel3 = searchIntermediateView2.a;
            if (searchIntermediateViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("intermediateViewModel");
            } else {
                searchIntermediateViewModel = searchIntermediateViewModel3;
            }
            searchIntermediateViewModel.Il1(keyword2, keyWordInputStatus2);
            return;
        }
        SearchIntermediateView searchIntermediateView3 = this.p;
        KeyWordInputStatus keyWordInputStatus3 = this.H;
        searchIntermediateView3.getClass();
        Intrinsics.checkNotNullParameter(keyword2, "keyword");
        searchIntermediateView3.LIZ(false);
        searchIntermediateView3.LIZLLL(false);
        SearchIntermediateViewModel searchIntermediateViewModel4 = searchIntermediateView3.a;
        if (searchIntermediateViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intermediateViewModel");
        } else {
            searchIntermediateViewModel = searchIntermediateViewModel4;
        }
        searchIntermediateViewModel.Il1(keyword2, keyWordInputStatus3);
        this.p.setOpenSugFromState(getCurrentState());
        setCurrentState(3);
    }

    public void zV(CharSequence charSequence) {
        int i;
        SearchIntermediateViewModel searchIntermediateViewModel;
        boolean z;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        boolean z2 = true;
        if (searchEnterParam != null && searchEnterParam.getShouldShowScanView() && (((i = C3263018g.LIZ) == 1 || i == 2) && (searchIntermediateViewModel = this.A) != null && searchIntermediateViewModel.yl1().getValue() != null)) {
            int iIntValue = this.A.yl1().getValue().intValue();
            if (iIntValue == 0) {
                if (i != 0 && i != 1) {
                    z = false;
                } else {
                    z = true;
                }
                vW(z);
                if (i != 2 && i != 1) {
                    z2 = false;
                }
                wW(z2);
                return;
            }
            if (iIntValue == 1) {
                wW(true);
                vW(false);
                return;
            } else {
                vW(true);
                wW(false);
                return;
            }
        }
        if (!C1163010gGG.LIZJ(getActivity())) {
            if (this.g != null && this.k != null && !TextUtils.isEmpty(charSequence) && this.g.getVisibility() == 8) {
                vW(true);
                wW(false);
            } else {
                if (this.g == null || this.k == null || !TextUtils.isEmpty(charSequence) || this.g.getVisibility() != 0) {
                    return;
                }
                wW(true);
                vW(false);
            }
        }
    }

    public void hW(CharSequence charSequence) {
        SearchEnterParam searchEnterParam;
        String enterSearchFrom;
        String groupId;
        if (TextUtils.isEmpty(charSequence) && this.f9479O != null) {
            SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(getActivity()).a;
            if (searchEnterParam2 != null) {
                enterSearchFrom = searchEnterParam2.getEnterSearchFrom();
                groupId = searchEnterParam2.getGroupId();
            } else {
                enterSearchFrom = null;
                groupId = null;
            }
            this.f9479O.cl1().clear();
            this.f9479O.fl1(enterSearchFrom, groupId);
            this.f9479O.Zk1();
        }
        zV(charSequence);
        if (TextUtils.equals(this.L, charSequence)) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.L);
        String str = (String) charSequence;
        str.toString();
        this.L = str;
        this.M = Long.valueOf(System.currentTimeMillis());
        if (C1209850hTo.LIZIZ(this.f, C1195900h7J.class)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (getCurrentState() == 1) {
                return;
            }
            EcommerceService orNull = EcommerceService.CC.getOrNull();
            if (C1168140gOX.LIZLLL(C1168140gOX.LJIJJLI(getActivity())) && orNull != null && orNull.getMiddlePageBffCenter().isMiddlePageBffEnable() && orNull.getMiddlePageBffCenter().LIZ()) {
                mW();
                return;
            }
            if (this.N && SearchExperienceOptExperiment.LIZ(4)) {
                this.N = false;
                TimonTransmit.android_view_View_post(this.f, new ARunnableS362S0100000_26(this, 2));
                return;
            } else if (this.N && SearchExperienceOptExperiment.LIZ(8)) {
                TimonTransmit.android_view_View_post(this.f, new ARunnableS362S0100000_26(this, 3));
                this.N = false;
                return;
            } else {
                mW();
                return;
            }
        }
        if (getCurrentState() == 2) {
            return;
        }
        str.toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1167060gMn c1167060gMn = new C1167060gMn(str);
        c1167060gMn.LIZIZ = jCurrentTimeMillis;
        ((HashMap) C1166910gMY.LIZ).put(str, c1167060gMn);
        str.toString();
        C1165900gKv.LIZIZ(str);
        if (!this.p.LIZJ() && (searchEnterParam = C1168140gOX.LJIJI(getActivity()).a) != null && zIsEmpty) {
            C1166270gLW.LIZIZ(searchEnterParam, false);
        }
        int selectionStart = this.f.getSelectionStart();
        C1166280gLX c1166280gLX = C1166270gLW.LIZ;
        if (c1166280gLX != null) {
            c1166280gLX.LIZLLL(selectionStart);
        }
        nW(PV());
        StayEnterSearchViewModel stayEnterSearchViewModel = this.y;
        if (stayEnterSearchViewModel != null) {
            if (stayEnterSearchViewModel.Zk1()) {
                this.y.fl1(System.currentTimeMillis());
                this.y.cl1();
            }
            StayEnterSearchViewModel stayEnterSearchViewModel2 = this.y;
            str.toString();
            stayEnterSearchViewModel2.jl1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C1164230gIE c1164230gIE;
        super.onCreate(bundle);
        this.I = new SearchComponentContext(getActivity(), this);
        this.u = SearchStateViewModel.Yk1(getActivity());
        this.v = new C1164240gIF();
        getArguments();
        FragmentActivity activity = getActivity();
        String str = C1163610gHE.b;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.z = (C1163610gHE) ViewModelProviders.of(activity).get(C1163610gHE.class);
        this.A = SearchIntermediateViewModel.Yk1(getActivity());
        this.B = (C1163250gGe) ViewModelProviders.of(getActivity()).get(C1163250gGe.class);
        this.C = (C0Z90) ViewModelProviders.of(getActivity()).get(C0Z90.class);
        this.y = (StayEnterSearchViewModel) ViewModelProviders.of(getActivity()).get(StayEnterSearchViewModel.class);
        C0Z90 c0z90 = this.C;
        NextLiveData<Integer> state = this.A.yl1();
        c0z90.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        if (c0z90.a > 0) {
            state.observeForever(new AObjectS159S0100000_21(c0z90, 345));
        }
        this.A.Ul1(this.u);
        this.D = (SearchStateData) ViewModelProviders.of(this).get(SearchStateData.class);
        this.E = new SearchHintPresenter(this, this);
        FragmentActivity activity2 = getActivity();
        if (this.f9479O == null && activity2 != null) {
            this.f9479O = (SuggestViewModel) ViewModelProviders.of(activity2).get(SuggestViewModel.class);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (c1164230gIE = (C1164230gIE) ViewModelProviders.of(activity3).get(C1164230gIE.class)) != null) {
            c1164230gIE.a.observe(this, new AObjectS164S0100000_26(this, 56));
        }
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam != null && searchEnterParam.getShouldShowScanView()) {
            this.A.yl1().observe(this, new AObserverS256S0100000_26(this, 17));
        }
        if (LifeChannelGoldTaskExp.enable() && C1168140gOX.LJIILJJIL(searchEnterParam)) {
            this.A.Ml1(new AObjectS505S0100000_26(this, 6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x03a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void xV(android.view.View r17) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment.xV(android.view.View):void");
    }

    public static void yW(ImageView imageView, int i) {
        try {
            if (imageView instanceof ImageButton) {
                imageView.setBackgroundResource(i);
            } else if (imageView != null) {
                imageView.setImageResource(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.bas75", "trseim", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchLog", "setImageResource failed", e);
        }
    }

    public final void AW(int i, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        C389401Wn c389401Wn;
        String strLIZIZ;
        Lazy lazy = SearchInputStyleV2Config.LIZ;
        Context context = getContext();
        GradientDrawable gradientDrawable = null;
        if (context != null) {
            if (i != 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            if (z && (c389401Wn = (C389401Wn) SearchInputStyleV2Config.LIZIZ.getValue()) != null && (strLIZIZ = c389401Wn.LIZIZ()) != null) {
                if (!StringsKt__StringsJVMKt.startsWith$default(strLIZIZ, "#", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(strLIZIZ);
                    strLIZIZ = StringBuilderCache.release(sb);
                }
                try {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                    if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor != -1) {
                        Lazy lazy2 = SearchTools.LIZ;
                        gradientDrawable2.setStroke(SearchDensityTool.LIZ(1), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.sea99", "gecoborcol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                }
            }
            Lazy lazy3 = SearchTools.LIZ;
            gradientDrawable2.setCornerRadius(SearchDensityTool.LIZ(16));
            gradientDrawable = gradientDrawable2;
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setBackground(gradientDrawable);
        }
    }

    public final void oW(String str, boolean z) {
        String str2;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam != null) {
            String strHV = HV();
            String strLIZ = "search_order_center";
            if (!TextUtils.equals(getEnterFrom(), "search_order_center")) {
                if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
                    strLIZ = "poi";
                } else {
                    Integer value = this.A.tl1().getValue();
                    if (value == null) {
                        value = 0;
                    }
                    strLIZ = C1164510gIg.LIZ(value.intValue(), getActivity());
                }
            }
            if (z) {
                str2 = "keyboard";
            } else {
                str2 = "search_button";
            }
            SearchBarClickMobEvent searchBarClickMobEvent = new SearchBarClickMobEvent();
            searchBarClickMobEvent.LJJIJIIJI(searchEnterParam.getEnterSearchFrom());
            searchBarClickMobEvent.LJJIJIL(searchEnterParam.getGroupId());
            searchBarClickMobEvent.LJJI("bar_name", "click_search");
            searchBarClickMobEvent.LJJI("search_current_page", strHV);
            searchBarClickMobEvent.LJLIIIL(strLIZ);
            searchBarClickMobEvent.LJJZ(str);
            searchBarClickMobEvent.LJJI("click_area", str2);
            searchBarClickMobEvent.LJLJI(OV());
            searchBarClickMobEvent.LJLJJI(RV());
            searchBarClickMobEvent.post();
            SearchMiddlePageClickMobEvent searchMiddlePageClickMobEvent = new SearchMiddlePageClickMobEvent();
            searchMiddlePageClickMobEvent.LJJLIIIJLLLLLLLZ(NV());
            searchMiddlePageClickMobEvent.LJJI("button_type", "search");
            searchMiddlePageClickMobEvent.LJJIJIIJI(getEnterFrom());
            searchMiddlePageClickMobEvent.LJLJL();
            searchMiddlePageClickMobEvent.post();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x025a  */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0gIP] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void wV(int i, ViewGroup viewGroup, boolean z) {
        TextView textView;
        Lazy lazy = SearchInputStyleAB.LIZ;
        if (SearchInputStyleAB.LIZLLL(getEnterFrom())) {
            return;
        }
        SearchBarBorder searchBarBorder = SearchInputStyleConfig.LIZ;
        viewGroup.setBackground(SearchInputStyleConfig.LIZ(getContext(), z, true, getEnterFrom(), i));
        if (SearchInputStyleAB.LJ(getEnterFrom()) && (textView = this.l) != null && textView.getWidth() == 0) {
            this.l.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0gIC
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (this.a.l.getWidth() > 0) {
                        int paddingLeft = this.a.f.getPaddingLeft();
                        int paddingTop = this.a.f.getPaddingTop();
                        int paddingRight = this.a.f.getPaddingRight();
                        int paddingBottom = this.a.f.getPaddingBottom();
                        int width = paddingRight + this.a.l.getWidth();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.l.getLayoutParams();
                        this.a.f.setPadding(paddingLeft, paddingTop, width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, paddingBottom);
                        this.a.l.removeOnLayoutChangeListener(this);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int i;
        if (C331701Ai.LIZ && viewGroup != null) {
            Lazy lazy = SearchPerformanceHelper.LIZ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = SearchPerformanceHelper.LIZJ(getLayout(), viewGroup);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, getLayout(), viewGroup, false);
        }
        try {
            FragmentActivity activity = getActivity();
            if (activity != null && C1167710gNq.LIZJ(getActivity())) {
                C546101xo.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "new_search_bar_create");
                C1167680gNn c1167680gNn = new C1167680gNn(activity, this, new C1164300gIL(this));
                this.x = c1167680gNn;
                c1167680gNn.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C546101xo.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "new_search_bar_create");
            } else if (activity != null && C1163010gGG.LIZ(activity)) {
                C546101xo.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "ai_search_bar_create");
                C1167760gNv c1167760gNv = new C1167760gNv(activity, this);
                this.x = c1167760gNv;
                c1167760gNv.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C546101xo.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "ai_search_bar_create");
            } else {
                C546101xo.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "old_search_bar_create");
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sv9);
                if (C389301Wm.LIZ(getEnterFrom(), getEnterFromSecond())) {
                    CrashlyticsWrapper.log("SearchLog", "命中搜索框样式v2实验");
                } else {
                    CrashlyticsWrapper.log("SearchLog", "没有命中v2实验");
                    Lazy lazy2 = SearchInputStyleAB.LIZ;
                    if (!SearchInputStyleAB.LJFF(getEnterFrom())) {
                        if (SearchInputStyleAB.LJ(getEnterFrom())) {
                            i = R.layout.__res_0x7f0d3028;
                        } else {
                            i = R.layout.__res_0x7f0d2fa3;
                        }
                    }
                    viewStub.setLayoutResource(i);
                    viewStub.setLayoutInflater(new C1167820gO1(getContext()));
                    viewStub.inflate();
                    C546101xo.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "old_search_bar_create");
                }
                i = R.layout.__res_0x7f0d3029;
                viewStub.setLayoutResource(i);
                viewStub.setLayoutInflater(new C1167820gO1(getContext()));
                viewStub.inflate();
                C546101xo.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode(), "old_search_bar_create");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.bas75", "infseabar", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchBarComponent", "inflateSearchBar failed", e);
        }
        FragmentActivity activity2 = getActivity();
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && activity2 != null) {
            C1163210gGa c1163210gGa = new C1163210gGa(this.I);
            this.w = c1163210gGa;
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivity = c1163210gGa.a.LIZ;
            c788130Up6.getClass();
            C788130Up6.LIZ(C1163210gGa.class, c1163210gGa, fragmentActivity);
        }
        xV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (!BV()) {
            zW();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ZV(java.lang.String r16, java.lang.Long r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment.ZV(java.lang.String, java.lang.Long, boolean):void");
    }

    public static void uV(BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment, String str, C1166810gMO c1166810gMO, String str2) {
        String str3;
        baseDiscoveryAndSearchFragment.getClass();
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        trendingWordsShowMobEvent.LLIIJLIL(0);
        trendingWordsShowMobEvent.LLIIL("search_bar_inner");
        trendingWordsShowMobEvent.LLIIIZ(str);
        trendingWordsShowMobEvent.LJJI("virtual_words_content", c1166810gMO.LJIIJJI);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJJI("virtual_group_id", c1166810gMO.LJIIL);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJJIJIL(str2);
        trendingWordsShowMobEvent.LJJIJIIJIL(baseDiscoveryAndSearchFragment.IV());
        trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(baseDiscoveryAndSearchFragment.NV());
        trendingWordsShowMobEvent.LJJLIIIJ(c1166810gMO.LIZJ);
        trendingWordsShowMobEvent.LJJI("box_impr_id", c1166810gMO.LJIJJLI);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJJLIIJ(-1);
        trendingWordsShowMobEvent.LJZ(str);
        trendingWordsShowMobEvent.LJJIJIIJI(baseDiscoveryAndSearchFragment.getEnterFrom());
        trendingWordsShowMobEvent.LJJJLL(baseDiscoveryAndSearchFragment.getEnterFromSecond());
        trendingWordsShowMobEvent.LJLJJL(baseDiscoveryAndSearchFragment.TV(c1166810gMO));
        trendingWordsShowMobEvent.LJLJI(baseDiscoveryAndSearchFragment.OV());
        trendingWordsShowMobEvent.LJLJJI(baseDiscoveryAndSearchFragment.RV());
        trendingWordsShowMobEvent.LJLL(c1166810gMO.LJ);
        trendingWordsShowMobEvent.LJJJ(baseDiscoveryAndSearchFragment.getPreviousPage());
        trendingWordsShowMobEvent.LJJIFFI(baseDiscoveryAndSearchFragment.getAuthorId());
        trendingWordsShowMobEvent.LJJJJZI(GV());
        trendingWordsShowMobEvent.LJJLJLI(SearchHintIconStrategy.LIZ(c1166810gMO));
        trendingWordsShowMobEvent.LJJLIL(SearchHintIconStrategy.LIZIZ(c1166810gMO));
        trendingWordsShowMobEvent.LJJLJ(SearchHintIconStrategy.LIZJ(c1166810gMO));
        trendingWordsShowMobEvent.LJLJL(baseDiscoveryAndSearchFragment.FV());
        C1IUN c1iun = C1IUN.LIZJ;
        trendingWordsShowMobEvent.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
        trendingWordsShowMobEvent.LLIIII(c1iun.LLLLZI().getGoldTaskTypeParam());
        trendingWordsShowMobEvent.LJLJLJ();
        trendingWordsShowMobEvent.LJLLJ(C1164640gIt.LIZ(baseDiscoveryAndSearchFragment.getActivity()));
        trendingWordsShowMobEvent.LJJI("is_search_button", baseDiscoveryAndSearchFragment.KV());
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(baseDiscoveryAndSearchFragment.getActivity()).a;
        if (searchEnterParam != null && !searchEnterParam.isFirstOpenContainerPage()) {
            str3 = null;
        } else {
            str3 = c1166810gMO.LJIILLIIL;
        }
        trendingWordsShowMobEvent.LLIFFJFJJ(str3);
        trendingWordsShowMobEvent.LJJI("refresh_type", c1166810gMO.LJIILIIL);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        C1162890gG4.LIZ(baseDiscoveryAndSearchFragment.getContext(), trendingWordsShowMobEvent);
        if (C1168140gOX.LJIILJJIL(C1168140gOX.LJIJJLI(baseDiscoveryAndSearchFragment.getActivity()))) {
            trendingWordsShowMobEvent.LJJI("recommend_reason", c1166810gMO.LJJ);
        }
        trendingWordsShowMobEvent.LLIIIILZ(c1166810gMO.LJIILJJIL);
        trendingWordsShowMobEvent.LJJI("sar_from", c1166810gMO.LJIILL);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.post();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseDiscoveryAnaSearchFragment, setHintText = ");
        sb.append(c1166810gMO);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
    }
}
