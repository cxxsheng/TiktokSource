package com.ss.android.ugc.aweme.feedliveshare.screen.fragment;

import X.C0R1U;
import X.C0R1V;
import X.C10KT;
import X.C10LK;
import X.C19264910Ii;
import X.C19271210Kt;
import X.C19271510Kw;
import X.C2193408bp;
import X.InterfaceC830090Waa;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeSearchListFragment;
import com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsBottomSheetViewPager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class FlsAwemeSearchListFragment extends AmeBaseFragment {
    public final AwemeListPanelParams c;
    public final String d;
    public final String e;
    public final C0R1U f;
    public final C10KT g;
    public int h;
    public boolean j;
    public View k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f10200m;
    public FlsAwemeSearchKeywordFragment n;
    public C19264910Ii o;
    public DmtEditText p;
    public ImageView q;
    public final PublishSubject<String> r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public final C19271210Kt f10201t;
    public final C0R1V u;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsAwemeSearchListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsAwemeSearchListFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.j = false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s.dispose();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.h == 1) {
            uV();
        }
    }

    public final void uV() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FlsAwemeSearchListFragment_focusEditInput");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Qb0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object systemService;
                DmtEditText dmtEditText = this.a.p;
                if (dmtEditText != null) {
                    dmtEditText.setFocusableInTouchMode(true);
                }
                DmtEditText dmtEditText2 = this.a.p;
                if (dmtEditText2 != null) {
                    dmtEditText2.setFocusable(true);
                }
                DmtEditText dmtEditText3 = this.a.p;
                if (dmtEditText3 != null) {
                    dmtEditText3.requestFocus();
                }
                Context context = this.a.getContext();
                DmtEditText dmtEditText4 = this.a.p;
                if (context != null) {
                    systemService = context.getSystemService("input_method");
                } else {
                    systemService = null;
                }
                if (systemService instanceof InputMethodManager) {
                    ((InputMethodManager) systemService).showSoftInput(dmtEditText4, 2);
                }
            }
        }, 150L);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.j = true;
    }

    public final void vV(String str, String str2) {
        C19271210Kt c19271210Kt = this.f10201t;
        c19271210Kt.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c19271210Kt.LIZ = str;
        C19271210Kt c19271210Kt2 = this.f10201t;
        c19271210Kt2.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c19271210Kt2.LIZIZ = str2;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Editable text;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c.getClass();
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i6j);
        this.f10200m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i6k);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._28r_res_0x7f0abd87);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS53S0100000_16(this, 65));
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nhj);
        this.q = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 66));
        }
        DmtEditText dmtEditText = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hy1);
        this.p = dmtEditText;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.10Kr
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable == null) {
                        ImageView imageView2 = this.a.q;
                        if (imageView2 != null) {
                            C2193408bp.LIZ(imageView2);
                            return;
                        }
                        return;
                    }
                    if (StringsKt__StringsKt.trim((CharSequence) editable.toString()).toString().length() == 0) {
                        ImageView imageView3 = this.a.q;
                        if (imageView3 != null) {
                            C2193408bp.LIZ(imageView3);
                            return;
                        }
                        return;
                    }
                    ImageView imageView4 = this.a.q;
                    if (imageView4 != null) {
                        C2193408bp.LIZIZ(imageView4);
                    }
                    this.a.r.onNext(StringsKt__StringsKt.trim((CharSequence) editable.toString()).toString());
                }
            });
        }
        DmtEditText dmtEditText2 = this.p;
        if (dmtEditText2 != null) {
            dmtEditText2.setHint(C10LK.LIZLLL());
        }
        DmtEditText dmtEditText3 = this.p;
        if (dmtEditText3 != null) {
            dmtEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.10Kq
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    Object text2;
                    Editable text3;
                    if (i == 3) {
                        FlsAwemeSearchListFragment flsAwemeSearchListFragment = this.a;
                        DmtEditText dmtEditText4 = flsAwemeSearchListFragment.p;
                        if (dmtEditText4 == null || (text2 = dmtEditText4.getText()) == null) {
                            text2 = "";
                        }
                        String string = StringsKt__StringsKt.trim((CharSequence) text2.toString()).toString();
                        if (StringUtils.isEmpty(string)) {
                            DmtToast.makeNeutralToast(flsAwemeSearchListFragment.getContext(), R.string.__res_0x7f1130f5).show();
                            DmtEditText dmtEditText5 = flsAwemeSearchListFragment.p;
                            if (dmtEditText5 != null && (text3 = dmtEditText5.getText()) != null) {
                                text3.clear();
                            }
                            flsAwemeSearchListFragment.uV();
                            return false;
                        }
                        flsAwemeSearchListFragment.vV(string, "normal_search");
                        DmtEditText dmtEditText6 = flsAwemeSearchListFragment.p;
                        if (dmtEditText6 != null) {
                            dmtEditText6.setText(string);
                        }
                        C10LK.LJFF(flsAwemeSearchListFragment.getContext(), flsAwemeSearchListFragment.p);
                        flsAwemeSearchListFragment.wV(2, true);
                        return false;
                    }
                    return false;
                }
            });
        }
        DmtEditText dmtEditText4 = this.p;
        if (dmtEditText4 != null) {
            dmtEditText4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.10Ks
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    if (z) {
                        this.a.wV(1, false);
                    }
                }
            });
        }
        this.s.add(this.r.debounce(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 351), 63)));
        this.h = -1;
        if (!TextUtils.isEmpty(this.d)) {
            vV(this.d, this.e);
            DmtEditText dmtEditText5 = this.p;
            if (dmtEditText5 != null) {
                dmtEditText5.setText(this.d);
            }
            wV(2, false);
            return;
        }
        DmtEditText dmtEditText6 = this.p;
        if (dmtEditText6 != null && (text = dmtEditText6.getText()) != null) {
            text.clear();
        }
        ImageView imageView2 = this.q;
        if (imageView2 != null) {
            C2193408bp.LIZ(imageView2);
        }
        vV("", "");
        wV(1, false);
        uV();
    }

    public final void wV(int i, boolean z) {
        if (!this.j || i == this.h) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (this.o == null) {
                C19264910Ii c19264910Ii = new C19264910Ii(this.c, this.u, this.g);
                this.o = c19264910Ii;
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.i6k, c19264910Ii, "");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            DmtEditText dmtEditText = this.p;
            if (dmtEditText != null) {
                dmtEditText.clearFocus();
            }
            FrameLayout frameLayout = this.l;
            if (frameLayout != null) {
                C2193408bp.LIZ(frameLayout);
            }
            FrameLayout frameLayout2 = this.f10200m;
            if (frameLayout2 != null) {
                C2193408bp.LIZIZ(frameLayout2);
            }
            C10LK.LJFF(getContext(), this.p);
            C19264910Ii c19264910Ii2 = this.o;
            if (c19264910Ii2 != null) {
                C19271210Kt c19271210Kt = this.f10201t;
                String searchWord = c19271210Kt.LIZ;
                String source = c19271210Kt.LIZIZ;
                Intrinsics.checkNotNullParameter(searchWord, "searchWord");
                Intrinsics.checkNotNullParameter(source, "source");
                c19264910Ii2.l = searchWord;
                c19264910Ii2.f3896m = source;
                FlsBottomSheetViewPager flsBottomSheetViewPager = c19264910Ii2.g;
                if (flsBottomSheetViewPager != null) {
                    flsBottomSheetViewPager.setCurrentItem(0, true);
                }
                c19264910Ii2.uV(0, z);
            }
        } else {
            if (this.n == null) {
                FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment = new FlsAwemeSearchKeywordFragment(this.c, this.u);
                this.n = flsAwemeSearchKeywordFragment;
                FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.i6j, flsAwemeSearchKeywordFragment, "");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
            FrameLayout frameLayout3 = this.f10200m;
            if (frameLayout3 != null) {
                C2193408bp.LIZ(frameLayout3);
            }
            FrameLayout frameLayout4 = this.l;
            if (frameLayout4 != null) {
                C2193408bp.LIZIZ(frameLayout4);
            }
            uV();
            FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment2 = this.n;
            if (flsAwemeSearchKeywordFragment2 != null) {
                flsAwemeSearchKeywordFragment2.uV(this.f10201t.LIZ);
            }
        }
        this.h = i;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11aa, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0R1V] */
    public FlsAwemeSearchListFragment(AwemeListPanelParams params, String inputSearchWord, String inputSearchWordSource, C19271510Kw profileListener, C10KT listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inputSearchWord, "inputSearchWord");
        Intrinsics.checkNotNullParameter(inputSearchWordSource, "inputSearchWordSource");
        Intrinsics.checkNotNullParameter(profileListener, "profileListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = params;
        this.d = inputSearchWord;
        this.e = inputSearchWordSource;
        this.f = profileListener;
        this.g = listener;
        this.h = -1;
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.r = publishSubjectCreate;
        this.s = new CompositeDisposable();
        this.f10201t = new C19271210Kt();
        this.u = new InterfaceC830090Waa() { // from class: X.0R1V
            @Override // X.InterfaceC830090Waa
            public final void dismissDialog() {
                this.LIZ.f.dismissAllowingStateLoss();
            }

            @Override // X.InterfaceC830090Waa
            public final void LIZ(User user) {
                this.LIZ.f.LIZ(user);
            }

            @Override // X.InterfaceC830090Waa
            public final void search(String word) {
                Intrinsics.checkNotNullParameter(word, "word");
                this.LIZ.vV(word, "search_sug");
                DmtEditText dmtEditText = this.LIZ.p;
                if (dmtEditText != null) {
                    dmtEditText.setText(word);
                }
                this.LIZ.wV(2, false);
            }
        };
    }
}
