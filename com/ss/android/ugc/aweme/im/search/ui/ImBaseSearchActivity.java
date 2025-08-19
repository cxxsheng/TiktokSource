package com.ss.android.ugc.aweme.im.search.ui;

import X.C0MPB;
import X.C1310204xl;
import X.C1435805cv;
import X.C1847060y3Z;
import X.C1857330yK8;
import X.C1857460yKL;
import X.C1857520yKR;
import X.C194000i7;
import X.C20433614qh;
import X.InterfaceC1512505pI;
import X.InterfaceC398260Fcj;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS642S0100000_36;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import com.ss.android.ugc.aweme.im.search.ui.LoadMoreStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ImBaseSearchActivity extends BaseImSlideActivity implements InterfaceC398260Fcj {
    public EnterImSearchParams p;
    public C1857330yK8 q;
    public ImSearchViewModel r;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);
    public Map<Integer, View> e = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 789));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 780));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 781));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 790));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 785));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 784));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 782));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10883m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 788));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 787));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 783));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 786));

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    public abstract int getLayoutId();

    public final ImageButton Y3() {
        return (ImageButton) this.l.getValue();
    }

    public final DmtEditText Z3() {
        return (DmtEditText) this.k.getValue();
    }

    public final AutoRTLImageView a4() {
        return (AutoRTLImageView) this.j.getValue();
    }

    public final ImSearchViewModel c4() {
        ImSearchViewModel imSearchViewModel = this.r;
        if (imSearchViewModel != null) {
            return imSearchViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        if (IMExperienceOpt.LIZ(4)) {
            overridePendingTransition(R.anim.__res_0x7f010487, R.anim.slide_out_left);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C0MPB.LIZ().getClass();
        C20433614qh.LJIIIIZZ().LLLLLZIL(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sea.ui.ImBaseSearchActivity", "com_ss_android_ugc_aweme_im_search_ui_ImBaseSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        if (IMExperienceOpt.LIZ(6)) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
            return;
        }
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
        immersionBarWith2.statusBarColor(R.color.BGPrimary);
        immersionBarWith2.autoStatusBarDarkModeEnable(true);
        immersionBarWith2.init();
    }

    public void initView() {
        LinearLayoutManager linearLayoutManager;
        String str;
        int length;
        String keys;
        Integer numValueOf;
        String hint;
        String hint2;
        RecyclerView recyclerView = (RecyclerView) this.f10883m.getValue();
        if (!C194000i7.LIZ) {
            linearLayoutManager = new LinearLayoutManager(this, 1, false);
        } else {
            linearLayoutManager = new LinearLayoutManager(this) { // from class: com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity.initView.1
                {
                    super(this, 1, false);
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                    try {
                        super.onLayoutChildren(recycler, state);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.ui.ImBaseSearchActivity$initView$1", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZLLL(IMModuleTag.SEARCH, "ImBaseSearchActivity onLayoutChildren", e);
                    }
                }
            };
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        this.q = new C1857330yK8(c4(), this);
        ((RecyclerView) this.f10883m.getValue()).setAdapter(this.q);
        if (C1857460yKL.LJ && c4().a == 4) {
            final C1857330yK8 c1857330yK8 = this.q;
            if (c1857330yK8 != null) {
                c1857330yK8.showLoadMoreLoading();
                c1857330yK8.j = C1857330yK8.class.getSimpleName();
                c1857330yK8.resetShowFooter(true);
                c1857330yK8.LLLLLJIL(R.string.__res_0x7f11226e);
                c4().d.observe(this, new C1310204xl(new ALambdaS486S0200000_13(c1857330yK8, this, 111)));
                c1857330yK8.o = new InterfaceC1512505pI() { // from class: X.0LY8
                    @Override // X.InterfaceC1512505pI
                    public final void loadMore() {
                        if (this.c4().d.getValue() != LoadMoreStatus.LOADING && this.c4().d.getValue() != LoadMoreStatus.LOAD_SUCCESS_AND_OVER) {
                            IMLog2.LIZ(IMModuleTag.SEARCH, "ImBaseSearchActivity loadMore conversation", null);
                            ImSearchViewModel imSearchViewModelC4 = this.c4();
                            String str2 = imSearchViewModelC4.e;
                            if (str2 != null) {
                                imSearchViewModelC4.n.LIZJ(str2);
                            }
                            c1857330yK8.showLoadMoreLoading();
                        }
                    }
                };
            }
        } else {
            C1857330yK8 c1857330yK82 = this.q;
            if (c1857330yK82 != null) {
                c1857330yK82.resetShowFooter(false);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.f10883m.getValue(), new ATListenerS642S0100000_36(this, 6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.g.getValue(), new ACListenerS40S0100000_2(this, 2939));
        C1435805cv.LIZJ((View) this.g.getValue(), String.valueOf(getString(R.string.__res_0x7f1108d8)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.h.getValue(), new ACListenerS40S0100000_2(this, 2940));
        View view = (View) this.h.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f110cca));
        sb.append(',');
        sb.append(getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Y3(), new ACListenerS40S0100000_2(this, 2941));
        Z3().addTextChangedListener(new TextWatcher() { // from class: X.0LqL
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strValueOf = String.valueOf(editable);
                this.a.c4().el1(strValueOf);
                if (TextUtils.isEmpty(strValueOf)) {
                    this.a.Y3().setVisibility(8);
                    ((RecyclerView) this.a.f10883m.getValue()).scrollToPosition(0);
                } else {
                    this.a.Y3().setVisibility(0);
                }
                this.a.c4().b.setValue(strValueOf);
            }
        });
        Z3().setOnKeyListener(new View.OnKeyListener() { // from class: X.0yKJ
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                if (i == 66) {
                    KeyboardUtils.dismissKeyboard(this.a.Z3());
                    return true;
                }
                return false;
            }
        });
        if (IMExperienceOpt.LIZ(10)) {
            str = "\u2006";
        } else {
            str = "";
        }
        EnterImSearchParams enterImSearchParams = this.p;
        String keys2 = null;
        if (enterImSearchParams != null && (numValueOf = Integer.valueOf(enterImSearchParams.getType())) != null) {
            if (numValueOf.intValue() == 1) {
                DmtEditText dmtEditTextZ3 = Z3();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(getString(R.string.__res_0x7f1148f8));
                dmtEditTextZ3.setHint(StringBuilderCache.release(sb2));
                a4().setImageResource(R.drawable.im_sub_search_contact);
            } else if (numValueOf.intValue() == 2) {
                DmtEditText dmtEditTextZ32 = Z3();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(getString(R.string.__res_0x7f114906));
                dmtEditTextZ32.setHint(StringBuilderCache.release(sb3));
                a4().setImageResource(R.drawable.im_sub_search_group);
            } else {
                int i = R.drawable.im_sub_search_history;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 3) {
                        DmtEditText dmtEditTextZ33 = Z3();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str);
                        sb4.append(getString(R.string.__res_0x7f11490f));
                        dmtEditTextZ33.setHint(StringBuilderCache.release(sb4));
                        a4().setImageResource(R.drawable.im_sub_search_history);
                    } else if (numValueOf != null) {
                        if (numValueOf.intValue() == 4) {
                            DmtEditText dmtEditTextZ34 = Z3();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append(getString(R.string.__res_0x7f11490f));
                            dmtEditTextZ34.setHint(StringBuilderCache.release(sb5));
                            AutoRTLImageView autoRTLImageViewA4 = a4();
                            EnterImSearchParams enterImSearchParams2 = this.p;
                            if (enterImSearchParams2 != null && enterImSearchParams2.getPureUi()) {
                                i = R.drawable.im_search_legacy_uikit_ic_searshbar_search;
                            }
                            autoRTLImageViewA4.setImageResource(i);
                        } else if (numValueOf.intValue() == 5) {
                            DmtEditText dmtEditTextZ35 = Z3();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(str);
                            sb6.append(C1857520yKR.LIZLLL);
                            dmtEditTextZ35.setHint(StringBuilderCache.release(sb6));
                            a4().setImageResource(R.drawable.im_search_legacy_uikit_ic_searshbar_search);
                        } else if (numValueOf.intValue() == 0) {
                            EnterImSearchParams enterImSearchParams3 = this.p;
                            if (enterImSearchParams3 != null) {
                                hint = enterImSearchParams3.getHint();
                            } else {
                                hint = null;
                            }
                            if (!TextUtils.isEmpty(hint)) {
                                DmtEditText dmtEditTextZ36 = Z3();
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(str);
                                EnterImSearchParams enterImSearchParams4 = this.p;
                                if (enterImSearchParams4 != null) {
                                    hint2 = enterImSearchParams4.getHint();
                                } else {
                                    hint2 = null;
                                }
                                sb7.append(hint2);
                                dmtEditTextZ36.setHint(StringBuilderCache.release(sb7));
                            } else {
                                DmtEditText dmtEditTextZ37 = Z3();
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append(str);
                                sb8.append(getString(R.string.__res_0x7f1148f6));
                                dmtEditTextZ37.setHint(StringBuilderCache.release(sb8));
                            }
                            a4().setImageResource(R.drawable.im_search_legacy_uikit_ic_searshbar_search);
                        }
                    }
                }
            }
        }
        DmtEditText dmtEditTextZ38 = Z3();
        EnterImSearchParams enterImSearchParams5 = this.p;
        if (enterImSearchParams5 != null) {
            keys2 = enterImSearchParams5.getKeys();
        }
        dmtEditTextZ38.setText(keys2);
        DmtEditText dmtEditTextZ39 = Z3();
        EnterImSearchParams enterImSearchParams6 = this.p;
        if (enterImSearchParams6 != null && (keys = enterImSearchParams6.getKeys()) != null) {
            length = keys.length();
        } else {
            length = 0;
        }
        dmtEditTextZ39.setSelection(length);
        if (TextUtils.isEmpty(Z3().getText())) {
            Y3().setVisibility(8);
        } else {
            Y3().setVisibility(0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.n.getValue(), new ATListenerS642S0100000_36(this, 7));
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS212S1100000_36(this, name, 30));
    }

    public View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.e).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.e.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity.onCreate(android.os.Bundle):void");
    }
}
