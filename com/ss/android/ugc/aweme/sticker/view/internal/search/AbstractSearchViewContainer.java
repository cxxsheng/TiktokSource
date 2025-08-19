package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.AbstractC1991507kM;
import X.C05U6;
import X.C08OC;
import X.C0RGC;
import X.C1363400lTT;
import X.C1365670lX8;
import X.C1818720xJr;
import X.C1825330xUW;
import X.C1825390xUc;
import X.C1825660xV3;
import X.C1825780xVF;
import X.C1825800xVH;
import X.C1826360xWB;
import X.C1826370xWC;
import X.C703340Rbd;
import X.InterfaceC1363420lTV;
import X.InterfaceC1825430xUg;
import X.RunnableC1825760xVD;
import X.RunnableC1825770xVE;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS158S0100000_20;
import Y.AObjectS173S0100000_36;
import Y.ASListenerS24S0100000_36;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.sticker.view.internal.search.StoreKeyBoardHeightSp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class AbstractSearchViewContainer<DATA> implements C0RGC, TextView.OnEditorActionListener {
    public final PublishSubject<C1825800xVH> A;
    public final PublishSubject<AbstractC1991507kM> B;
    public final MutableLiveData<SearchPropMobEvent> C;
    public final MutableLiveData<Pair<Boolean, Integer>> D;
    public final MutableLiveData<String> E;
    public final MutableLiveData<Boolean> F;
    public final int G;
    public long H;
    public C1825330xUW<DATA> I;

    /* renamed from: J, reason: collision with root package name */
    public int f12861J;
    public boolean K;
    public boolean L;
    public boolean M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12862O;
    public final int P;
    public boolean Q;
    public int R;
    public final Lazy S;
    public final C1825660xV3 T;
    public final RunnableC1825770xVE U;
    public final FragmentActivity a;
    public final LifecycleOwner b;
    public final View c;
    public final InterfaceC1825430xUg<DATA> d;
    public final int e;
    public final int f;
    public final C1826370xWC g;
    public final Function0<Unit> h;
    public View i;
    public RelativeLayout j;
    public ViewGroup k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public EditText f12863m;
    public TextView n;
    public View o;
    public TextView p;
    public TextView q;
    public View r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f12864t;
    public RecyclerView u;
    public LinearLayout v;
    public LinearLayout w;
    public StickerAdapter<DATA> x;
    public C08OC y;
    public C703340Rbd z;

    public abstract List<Pair<String, Long>> LIZIZ();

    public abstract StickerAdapter LJIIIIZZ(AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1 abstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1);

    public abstract void LJIL();

    public abstract void LJJIFFI(C1825330xUW<DATA> c1825330xUW);

    public abstract void LJJIIJZLJL(String str, boolean z, boolean z2, boolean z3, boolean z4);

    public abstract boolean LJJIIZI();

    @Override // X.C0RGC
    public final MutableLiveData LIZLLL() {
        return this.D;
    }

    @Override // X.C0RGC
    public LiveData<SearchPropMobEvent> observerSearchMobEvent() {
        return this.C;
    }

    public final boolean LJJII() {
        return this.g.LJIIJJI.LJIILJJIL;
    }

    public final boolean LJJIIJ() {
        if (this.e == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0RGC
    public final void requestFocus() {
        LJ().requestFocus();
    }

    public final EditText LJ() {
        EditText editText = this.f12863m;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("etSearchInput");
        return null;
    }

    public final LifecycleOwner LJFF() {
        return (LifecycleOwner) this.S.getValue();
    }

    public final View LJI() {
        View view = this.i;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootViewInternal");
        return null;
    }

    public final RecyclerView LJII() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvStickerContent");
        return null;
    }

    public final View LJIIIZ() {
        View view = this.r;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchGuessContainer");
        return null;
    }

    public final C08OC LJIIJ() {
        C08OC c08oc = this.y;
        if (c08oc != null) {
            return c08oc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchGuessTagAdapter");
        return null;
    }

    public final StickerAdapter<DATA> LJIIJJI() {
        StickerAdapter<DATA> stickerAdapter = this.x;
        if (stickerAdapter != null) {
            return stickerAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickerAdapter");
        return null;
    }

    public final Observable<AbstractC1991507kM> LJIJJLI() {
        Observable<AbstractC1991507kM> observableHide = this.B.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final boolean LJIJI() {
        Boolean value = this.F.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void LJJ() {
        if (LJII().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutManager layoutManager = LJII().getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(this.T);
        }
    }

    @Override // X.C0RGC
    public final void hideKeyboard() {
        C1365670lX8.LIZ(this.a, LJ());
        if (this.g.LJIILIIL.LIZ) {
            this.K = false;
            this.F.setValue(Boolean.FALSE);
            if (!this.g.LJIILLIIL || LJII().getVisibility() != 0) {
                if (this.f12862O) {
                    this.f12862O = false;
                } else {
                    LJIIL(false, false);
                }
            }
        }
    }

    public final int LIZ() {
        int iDip2Px;
        int i;
        int i2;
        C1818720xJr c1818720xJr = this.g.LJIILIIL;
        if (c1818720xJr.LIZ && this.K && this.f12861J == 0) {
            if (this.L) {
                Object value = StoreKeyBoardHeightSp.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                i2 = ((Keva) value).getInt("keyBoardHeight", 800);
            } else {
                i2 = c1818720xJr.LIZIZ;
            }
            this.f12861J = i2;
        }
        if (this.g.LJIILLIIL) {
            iDip2Px = (int) UIUtils.dip2Px(this.a, 178.0f);
            i = this.f12861J;
        } else {
            iDip2Px = (int) UIUtils.dip2Px(this.a, 152.0f);
            i = this.f12861J;
        }
        return iDip2Px + i;
    }

    public final void LJIILLIIL() {
        if (this.g.LJ <= 0) {
            return;
        }
        Context context = LJI().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, this.g.LJ);
        LinearLayout linearLayout = this.v;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContentRoot");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (this.f == 2) {
            Context context2 = LJI().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.height = iDip2Px - ((int) UIUtils.dip2Px(context2, 24.0f));
        } else {
            Context context3 = LJI().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams.height = iDip2Px - ((int) UIUtils.dip2Px(context3, 68.0f));
        }
        if (this.g.LJIILLIIL) {
            layoutParams.height = -1;
        }
        LinearLayout linearLayout3 = this.v;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContentRoot");
        } else {
            linearLayout2 = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
    }

    @Override // X.C0RGC
    public final void LIZJ() {
        View view;
        int height;
        Object parent = LJI().getParent();
        LinearLayout linearLayout = null;
        if (parent instanceof ViewGroup) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        this.R = height;
        TimonTransmit.android_view_View_postDelayed(LJ(), new RunnableC1825760xVD(this, true), 100L);
        C703340Rbd c703340Rbd = this.z;
        if (c703340Rbd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            c703340Rbd = null;
        }
        c703340Rbd.setState((Enum) CommonUiState.NONE);
        LinearLayout linearLayout2 = this.w;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStickerContainer");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(0);
        if (Intrinsics.areEqual(this.d.U41(), C1825390xUc.LIZ)) {
            LJJIII(false);
        }
        if (this.f == 2) {
            LJII().scrollToPosition(0);
        }
        if (this.f12861J <= 0) {
            TimonTransmit.android_view_View_postDelayed(LJI(), this.U, 100L);
        } else {
            this.A.onNext(new C1825800xVH(LIZ()));
        }
    }

    public final void LJIILIIL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJI(), new View.OnClickListener() { // from class: X.04iH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1214204iH.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1214204iH viewOnClickListenerC1214204iH, View view) {
                String simpleName;
                viewOnClickListenerC1214204iH.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1214204iH.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.sea.AbstractSearchViewContainer$initClickListener$1", "com_ss_android_ugc_aweme_sticker_view_internal_search_AbstractSearchViewContainer$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = this.n;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4072));
        }
        View view = this.o;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4073));
        }
        TextView textView2 = this.p;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 4074));
        }
        LJ().setOnEditorActionListener(this);
        LJ().addTextChangedListener(new TextWatcher(this) { // from class: X.0xVB
            public final /* synthetic */ AbstractSearchViewContainer<DATA> a;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            {
                this.a = this;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int i;
                String string;
                AbstractSearchViewContainer<DATA> abstractSearchViewContainer = this.a;
                View view2 = abstractSearchViewContainer.l;
                LinearLayout linearLayout = null;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClearSearchText");
                    view2 = null;
                }
                int i2 = 8;
                if (TextUtils.isEmpty(String.valueOf(editable))) {
                    i = 8;
                } else {
                    i = 0;
                }
                view2.setVisibility(i);
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                if (abstractSearchViewContainer.LJJII()) {
                    if (abstractSearchViewContainer.LJJIIJ()) {
                        TextView textView3 = abstractSearchViewContainer.p;
                        if (textView3 != null) {
                            if (!TextUtils.isEmpty(String.valueOf(editable))) {
                                i2 = 0;
                            }
                            textView3.setVisibility(i2);
                        }
                    } else {
                        boolean z = !TextUtils.isEmpty(String.valueOf(editable));
                        if (z != abstractSearchViewContainer.Q) {
                            abstractSearchViewContainer.Q = z;
                            TextView textView4 = abstractSearchViewContainer.p;
                            if (textView4 != null) {
                                if (z) {
                                    textView4.setBackground(textView4.getContext().getResources().getDrawable(R.drawable.__res_0x7f080da2));
                                } else {
                                    textView4.setBackground(textView4.getContext().getResources().getDrawable(R.drawable.__res_0x7f080da1));
                                }
                            }
                            abstractSearchViewContainer.LJIJJ(new C1825780xVF(z, abstractSearchViewContainer.N));
                        }
                    }
                }
                if (string.length() == 0) {
                    C703340Rbd c703340Rbd = abstractSearchViewContainer.z;
                    if (c703340Rbd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        c703340Rbd = null;
                    }
                    Enum state = c703340Rbd.getState();
                    CommonUiState commonUiState = CommonUiState.NONE;
                    if (state != commonUiState) {
                        C703340Rbd c703340Rbd2 = abstractSearchViewContainer.z;
                        if (c703340Rbd2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                            c703340Rbd2 = null;
                        }
                        c703340Rbd2.setState((Enum) commonUiState);
                        LinearLayout linearLayout2 = abstractSearchViewContainer.w;
                        if (linearLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("llStickerContainer");
                        } else {
                            linearLayout = linearLayout2;
                        }
                        linearLayout.setVisibility(0);
                    }
                    abstractSearchViewContainer.LJJIII(true);
                } else if (!Intrinsics.areEqual(string, abstractSearchViewContainer.d.G3().getValue())) {
                    if (abstractSearchViewContainer.LJJII()) {
                        abstractSearchViewContainer.d.dd0(abstractSearchViewContainer.LJ().getText().toString());
                    } else {
                        AbstractSearchViewContainer.LJJI(abstractSearchViewContainer, false, abstractSearchViewContainer.M, false, false, 28);
                    }
                }
                abstractSearchViewContainer.M = false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJ(), new ACListenerS40S0100000_2(this, 4075));
        View view2 = this.l;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClearSearchText");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4076));
        if (!LJJIIJ()) {
            new C1363400lTT(this.a, null, null).LIZIZ(new InterfaceC1363420lTV(this) { // from class: X.0xVC
                public final /* synthetic */ AbstractSearchViewContainer<DATA> a;

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardModify(int i) {
                }

                {
                    this.a = this;
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardHide(int i) {
                    if (this.a.LJIJI()) {
                        this.a.F.setValue(Boolean.FALSE);
                        AbstractSearchViewContainer<DATA> abstractSearchViewContainer = this.a;
                        if (!abstractSearchViewContainer.g.LJIILLIIL || abstractSearchViewContainer.LJII().getVisibility() != 0) {
                            AbstractSearchViewContainer<DATA> abstractSearchViewContainer2 = this.a;
                            if (abstractSearchViewContainer2.f12862O) {
                                abstractSearchViewContainer2.f12862O = false;
                            } else {
                                abstractSearchViewContainer2.LJIIL(false, false);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardShow(int i) {
                    if (!this.a.LJIJI()) {
                        AbstractSearchViewContainer<DATA> abstractSearchViewContainer = this.a;
                        abstractSearchViewContainer.f12861J = i;
                        abstractSearchViewContainer.F.setValue(Boolean.TRUE);
                        if (!this.a.L) {
                            Lazy lazy = StoreKeyBoardHeightSp.LIZ;
                            if (i > 0) {
                                Object value = StoreKeyBoardHeightSp.LIZ.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                ((Keva) value).storeInt("keyBoardHeight", i);
                            }
                            this.a.L = true;
                        }
                    }
                }
            });
        }
        LJIL();
    }

    public final void LJIILJJIL() {
        LJIIIZ().setVisibility(0);
        C08OC c08ocLJIIJ = LJIIJ();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(LIZIZ());
        c08ocLJIIJ.LLLLJI(null, arrayList);
        this.d.hE0().observe(LJFF(), new AObjectS173S0100000_36(this, 99));
        this.d.b51().observe(LJFF(), new AObjectS173S0100000_36(this, 100));
        this.d.LJIILIIL().observe(LJFF(), new AObjectS173S0100000_36(this, 101));
        this.E.observe(LJFF(), new AObjectS173S0100000_36(this, 102));
        this.d.QZ().observe(LJFF(), new AObjectS142S0100000_2(this, 102));
        if (!LJJIIJ()) {
            this.d.getMobData().observe(LJFF(), new AObjectS173S0100000_36(this, 103));
        }
        this.d.G3().observe(LJFF(), new AObjectS158S0100000_20(this, 135));
        this.F.observe(LJFF(), new AObjectS173S0100000_36(this, 104));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1] */
    public final void LJIILL() {
        final FragmentActivity fragmentActivity = this.a;
        final int i = this.P;
        ?? r2 = new GridLayoutManager(this, fragmentActivity, i) { // from class: com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1
            public final /* synthetic */ AbstractSearchViewContainer<DATA> a;

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return this.a.g.LJIILLIIL;
            }

            {
                this.a = this;
            }
        };
        LJII().setLayoutManager(r2);
        LJII().setItemViewCacheSize(this.P);
        StickerAdapter<DATA> stickerAdapterLJIIIIZZ = LJIIIIZZ(r2);
        Intrinsics.checkNotNullParameter(stickerAdapterLJIIIIZZ, "<set-?>");
        this.x = stickerAdapterLJIIIIZZ;
        LJII().setAdapter(LJIIJJI());
        LJII().addOnScrollListener(new ASListenerS24S0100000_36(this, 9));
        RecyclerView recyclerView = this.s;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvGuessTag");
            recyclerView = null;
        }
        if (this.g.LJIILLIIL && recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = (int) UIUtils.dip2Px(this.a, 8.0f);
            layoutParams2.height = (int) UIUtils.dip2Px(this.a, 80.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams2);
        }
        this.y = new C08OC(this.E, this.C, this.g, new ALambdaS867S0100000_36(this, 878));
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvGuessTag");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(LJIIJ());
        LJJIIZ(false);
    }

    public final void LJIIZILJ() {
        RelativeLayout relativeLayout = null;
        if (LJJIIJ()) {
            LJI().setBackground(null);
            LJI().setVisibility(0);
            TextView textView = this.n;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = this.o;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView2 = this.p;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = this.j;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlSearchContainer");
            } else {
                relativeLayout = relativeLayout2;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.a, 8.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams2);
            View viewLJIIIZ = LJIIIZ();
            ViewGroup.LayoutParams layoutParams3 = viewLJIIIZ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.leftMargin = (int) UIUtils.dip2Px(this.a, 8.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIIZ, layoutParams4);
            RecyclerView recyclerViewLJII = LJII();
            ViewGroup.LayoutParams layoutParams5 = recyclerViewLJII.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
            layoutParams6.leftMargin = 0;
            layoutParams6.rightMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerViewLJII, layoutParams6);
            LJ().setFocusableInTouchMode(false);
            return;
        }
        LJI().setVisibility(8);
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        TextView textView4 = this.p;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        if (LJJII()) {
            C05U6.LIZ(this.o);
            LJIJJ(new C1825780xVF(false, this.N));
        }
        LJ().setFocusableInTouchMode(true);
        View viewLJIIIZ2 = LJIIIZ();
        if (!this.g.LJIILLIIL || viewLJIIIZ2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams7 = viewLJIIIZ2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        layoutParams8.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIIZ2, layoutParams8);
    }

    public final void LJIJ() {
        View viewInflate;
        int i;
        Function1<? super ViewGroup, Unit> function1;
        if (LJJIIJ()) {
            viewInflate = this.c;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.za__res_0x7f0aa54a);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewStub");
            viewInflate = ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
            Intrinsics.checkNotNull(viewInflate);
        }
        Intrinsics.checkNotNullParameter(viewInflate, "<set-?>");
        this.i = viewInflate;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.za6);
        if (LJJII()) {
            i = R.layout.__res_0x7f0d20df;
        } else {
            i = R.layout.__res_0x7f0d20de;
        }
        viewStub.setLayoutResource(i);
        viewStub.inflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.wdj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.w6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.cf4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.hx__res_0x7f0a3718);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.f12863m = editText;
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id._28r_res_0x7f0abd87);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.nhg);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id._15__res_0x7f0ab6d3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id._28w_res_0x7f0abd8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.q = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.w91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.wn5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.s = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id._284_res_0x7f0abd94);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.f12864t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.y4r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.u = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.w_u_res_0x7f0a97ee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.w = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.y4t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.v = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.w_t_res_0x7f0a97ed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, new ALambdaS920S0100000_36(this, (AbstractSearchViewContainer<Object>) 508)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS886S0100000_2(this, (AbstractSearchViewContainer<Object>) 372)));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this.a, 100.0f));
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, layoutParams);
        viewGroup.addView(c703340Rbd);
        this.z = c703340Rbd;
        LJ().setHint(R.string.__res_0x7f117993);
        LJ().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, this.g.LJIIJJI.LJI));
        LJ().setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, this.g.LJIIJJI.LJII));
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f118612);
        }
        TextView textView2 = this.p;
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f118611);
        }
        TextView textView3 = this.q;
        LinearLayout linearLayout = null;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearchGuess");
            textView3 = null;
        }
        textView3.setText(StyleRecommendTextManager.LIZ(1));
        TextView textView4 = this.q;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearchGuess");
            textView4 = null;
        }
        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, this.g.LJIIJJI.LJFF));
        TextView textView5 = this.f12864t;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
            textView5 = null;
        }
        textView5.setText(R.string.__res_0x7f118bb6);
        C1826360xWB c1826360xWB = this.g.LJIIJJI;
        if (c1826360xWB != null && (function1 = c1826360xWB.LJ) != null) {
            LinearLayout linearLayout2 = this.v;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerContentRoot");
            } else {
                linearLayout = linearLayout2;
            }
            function1.invoke(linearLayout);
        }
    }

    public final void LJIJJ(SearchPropMobEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.C.setValue(event);
    }

    public final void LJJIII(boolean z) {
        if (z) {
            this.d.wn();
        }
        LJIIIZ().setVisibility(0);
        LJII().setVisibility(8);
        TextView textView = this.f12864t;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
            textView = null;
        }
        textView.setVisibility(8);
    }

    public final void LJJIIZ(boolean z) {
        RecyclerView.LayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.s;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvGuessTag");
            recyclerView = null;
        }
        if (this.g.LJIILLIIL) {
            if (z) {
                linearLayoutManager = new StaggeredGridLayoutManager(2, 0);
            } else {
                linearLayoutManager = new SearchFlowLayoutManager();
            }
        } else {
            linearLayoutManager = new LinearLayoutManager(this.a, 0, false);
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        if (!this.g.LJIILLIIL || z) {
            RecyclerView recyclerView3 = this.s;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvGuessTag");
            } else {
                recyclerView2 = recyclerView3;
            }
            final int i = this.G;
            final boolean z2 = this.g.LJIILLIIL;
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(i, z2) { // from class: X.05TO
                public final int a;
                public final boolean b;

                {
                    this.a = i;
                    this.b = z2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = -1;
                    }
                    if (itemCount == 1) {
                        outRect.left = 0;
                        outRect.right = 0;
                        return;
                    }
                    if (this.b) {
                        if (childAdapterPosition <= 1) {
                            outRect.left = 0;
                        } else {
                            outRect.left = this.a;
                        }
                        if (itemCount != 0 && childAdapterPosition == itemCount - 1) {
                            outRect.right = 0;
                            return;
                        }
                        return;
                    }
                    if (childAdapterPosition == 0) {
                        outRect.left = 0;
                        outRect.right = this.a / 2;
                    } else if (childAdapterPosition == itemCount - 1) {
                        outRect.left = this.a / 2;
                        outRect.right = 0;
                    } else {
                        int i2 = this.a;
                        outRect.left = i2 / 2;
                        outRect.right = i2 / 2;
                    }
                }
            });
        }
    }

    public final void LJIIL(boolean z, boolean z2) {
        int iLIZ;
        C1365670lX8.LIZ(this.a, LJ());
        if (this.g.LJIILIIL.LIZ) {
            this.K = false;
            this.F.setValue(Boolean.FALSE);
        }
        if (!this.g.LJIIJJI.LJJIIZ.LIZ || (iLIZ = this.R) == 0) {
            iLIZ = LIZ();
        }
        this.A.onNext(new C1825800xVH(false, LJJIIZI(), z, iLIZ, z2));
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        LJJI(this, true, false, true, false, 24);
        if (LJJII() && !TextUtils.isEmpty(LJ().getText().toString())) {
            this.f12862O = true;
        }
        return true;
    }

    public static void LJJI(AbstractSearchViewContainer abstractSearchViewContainer, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5 = z4;
        boolean z6 = z3;
        boolean z7 = z2;
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z7 = false;
        }
        if ((i & 4) != 0) {
            z6 = false;
        }
        if ((i & 8) != 0) {
            z5 = false;
        }
        String string = abstractSearchViewContainer.LJ().getText().toString();
        if (!TextUtils.isEmpty(string)) {
            if (z) {
                C1365670lX8.LIZ(abstractSearchViewContainer.a, abstractSearchViewContainer.LJ());
                if (abstractSearchViewContainer.g.LJIILIIL.LIZ) {
                    abstractSearchViewContainer.K = false;
                    abstractSearchViewContainer.F.setValue(Boolean.FALSE);
                    if (!abstractSearchViewContainer.g.LJIILLIIL || abstractSearchViewContainer.LJII().getVisibility() != 0) {
                        if (abstractSearchViewContainer.f12862O) {
                            abstractSearchViewContainer.f12862O = false;
                            return;
                        }
                        abstractSearchViewContainer.LJIIL(false, false);
                    }
                }
            }
            abstractSearchViewContainer.LJJIIJZLJL(string, z7, z5, z6, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0xV3] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0xVE] */
    public AbstractSearchViewContainer(FragmentActivity activity, LifecycleOwner owner, View contentView, InterfaceC1825430xUg<DATA> searchListViewModel, int i, int i2, C1826370xWC stickerViewConfigure, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(searchListViewModel, "searchListViewModel");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        this.a = activity;
        this.b = owner;
        this.c = contentView;
        this.d = searchListViewModel;
        this.e = i;
        this.f = i2;
        this.g = stickerViewConfigure;
        this.h = function0;
        PublishSubject<C1825800xVH> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.A = publishSubjectCreate;
        PublishSubject<AbstractC1991507kM> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.B = publishSubjectCreate2;
        this.C = new MutableLiveData<>();
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        new ALambdaS867S0100000_36(this, 879);
        this.N = "";
        this.P = 5;
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 802));
        this.T = new GridLayoutManager.SpanSizeLookup(this) { // from class: X.0xV3
            public final /* synthetic */ AbstractSearchViewContainer<DATA> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i3) {
                if (i3 != 0 && i3 != this.LIZ.LJIIJJI().getItemCount() - 1) {
                    return 1;
                }
                return this.LIZ.P;
            }
        };
        this.U = new Runnable(this) { // from class: X.0xVE
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbstractSearchViewContainer<DATA> a;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractSearchViewContainer<DATA> abstractSearchViewContainer = this.a;
                if (abstractSearchViewContainer.f12861J > 0 || (abstractSearchViewContainer.g.LJIILIIL.LIZ && abstractSearchViewContainer.K)) {
                    abstractSearchViewContainer.A.onNext(new C1825800xVH(abstractSearchViewContainer.LIZ()));
                } else {
                    TimonTransmit.android_view_View_postDelayed(abstractSearchViewContainer.LJI(), this, 100L);
                }
            }

            {
                this.a = this;
            }
        };
        this.G = (int) UIUtils.dip2Px(activity, 12.0f);
    }
}
