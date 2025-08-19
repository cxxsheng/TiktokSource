package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.C010R;
import X.C010S;
import X.C0V5I;
import X.C0V5V;
import X.C0VCK;
import X.C0VCQ;
import X.C0VDG;
import X.C0VDR;
import X.C0VEN;
import X.C13366054v;
import X.C564520LyJ;
import X.C793650Uy0;
import X.C797890VBo;
import X.InterfaceC13364054t;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionTiming;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class IntegratedLoginFragmentDelegate implements ByteXGenericLifecycleObserver {
    public static final List<Integer> r = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4010, 4011, 6, 6, 999, 2156});
    public final BaseAccountLoginFragment a;
    public final IntegratedLoginViewModel b;
    public final C0VDR c;
    public final Bundle d;
    public final Context e;
    public final LinearLayout f;
    public final DuxTextView g;
    public final DuxAvatar h;
    public final DuxAccountActionButton i;
    public final DuxTextView j;
    public final AccountPrivacyView k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f8389m;
    public boolean n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyed();
        }
    }

    public final IntegratedUser LIZLLL() {
        return (IntegratedUser) this.q.getValue();
    }

    public final List<IntegratedUser> LJ() {
        return (List) this.o.getValue();
    }

    public final boolean LJII() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        this.b.Zk1();
        this.a.getLifecycle().removeObserver(this);
    }

    public final String LJFF() {
        if (LJII()) {
            return "multiple_accounts";
        }
        if (LIZLLL().LIZ()) {
            return "douyin_group";
        }
        if (LIZLLL().LIZIZ()) {
            return "trust_user";
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0VCJ] */
    public final void LJI() {
        ShareInfo shareInfo;
        int i;
        ViewTreeObserver viewTreeObserver;
        if (LJ().isEmpty()) {
            AccountLog.LIZJ("IntegratedLoginFragment", "init, integratedUsers is empty");
            this.a.onInterceptError(new JSONObject());
            return;
        }
        if (LJII()) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                C0VCK c0vck = new C0VCK(linearLayout, this.c, this.b, C797890VBo.LIZ(this.a), new InterfaceC13364054t() { // from class: X.0VCJ
                    @Override // X.InterfaceC13364054t
                    public final void LIZ(IntegratedUser user) {
                        FragmentActivity activity;
                        Intent intent;
                        Intrinsics.checkNotNullParameter(user, "user");
                        if (NoDoubleClickUtils.isDoubleClick(this.LIZ.f8389m)) {
                            return;
                        }
                        AccountPrivacyView accountPrivacyView = this.LIZ.k;
                        if (accountPrivacyView != null && accountPrivacyView.LJFF()) {
                            AccountLog.LIZJ("IntegratedLoginFragment", "AccountPrivacyDialog is showing, do not jump");
                            return;
                        }
                        if (this.LIZ.b.a.getValue() == AccountActionState.LOADING) {
                            return;
                        }
                        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ() && (activity = this.LIZ.a.getActivity()) != null && (intent = activity.getIntent()) != null) {
                            intent.putExtra("close_timing", LoginPageInteractionTiming.OTHER.getValue());
                        }
                        this.LIZ.LJIIIIZZ(user);
                    }
                });
                List<IntegratedUser> data = LJ();
                Intrinsics.checkNotNullParameter(data, "data");
                IntegratedUser integratedUser = (IntegratedUser) CollectionsKt___CollectionsKt.firstOrNull((List) data);
                if (integratedUser != null) {
                    integratedUser.f = true;
                }
                C0VDG c0vdg = c0vck.LIZ;
                if (c0vdg != null) {
                    c0vdg.e = data;
                    c0vdg.notifyDataSetChanged();
                }
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(this.f8389m);
                AccountPrivacyView accountPrivacyView = this.k;
                if (accountPrivacyView != null) {
                    int id = accountPrivacyView.getId();
                    LinearLayout linearLayout2 = this.f;
                    if (linearLayout2 != null) {
                        constraintSet.connect(id, 3, linearLayout2.getId(), 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
                constraintSet.applyTo(this.f8389m);
                LinearLayout linearLayout3 = this.f;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                DuxTextView duxTextView = this.g;
                if (duxTextView != null) {
                    duxTextView.setVisibility(8);
                }
                DuxAvatar duxAvatar = this.h;
                if (duxAvatar != null) {
                    duxAvatar.setVisibility(8);
                }
                DuxAccountActionButton duxAccountActionButton = this.i;
                if (duxAccountActionButton != null) {
                    duxAccountActionButton.setVisibility(8);
                }
            }
        } else {
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(this.f8389m);
            AccountPrivacyView accountPrivacyView2 = this.k;
            if (accountPrivacyView2 != null) {
                int id2 = accountPrivacyView2.getId();
                DuxAccountActionButton duxAccountActionButton2 = this.i;
                if (duxAccountActionButton2 != null) {
                    constraintSet2.connect(id2, 3, duxAccountActionButton2.getId(), 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            constraintSet2.applyTo(this.f8389m);
            LinearLayout linearLayout4 = this.f;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            DuxTextView duxTextView2 = this.g;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxAvatar duxAvatar2 = this.h;
            if (duxAvatar2 != null) {
                duxAvatar2.setVisibility(0);
            }
            DuxAccountActionButton duxAccountActionButton3 = this.i;
            if (duxAccountActionButton3 != null) {
                duxAccountActionButton3.setVisibility(0);
            }
            DuxAccountActionButton duxAccountActionButton4 = this.i;
            if (duxAccountActionButton4 != null) {
                duxAccountActionButton4.setEnabled(true);
            }
            if (!LIZLLL().LIZIZ() && LIZLLL().LIZ() && (shareInfo = LIZLLL().e) != null) {
                DuxTextView duxTextView3 = this.l;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                }
                DuxTextView duxTextView4 = this.l;
                if (duxTextView4 != null) {
                    int i2 = shareInfo.a;
                    if (i2 != 1128 && i2 == 2329) {
                        i = R.string.__res_0x7f11084c;
                    } else {
                        i = R.string.__res_0x7f11084a;
                    }
                    duxTextView4.setText(i);
                }
            }
            DuxTextView duxTextView5 = this.g;
            if (duxTextView5 != null) {
                duxTextView5.setText(LIZLLL().b);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(LIZLLL().c);
            lightenImageRequestBuilderLoad.with(this.e);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0VCW
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    DuxAvatar duxAvatar3 = this.a.h;
                    if (duxAvatar3 != null) {
                        duxAvatar3.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        DuxAvatar duxAvatar3 = this.a.h;
                        if (duxAvatar3 != null) {
                            duxAvatar3.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                            return;
                        }
                        return;
                    }
                    DuxAvatar duxAvatar4 = this.a.h;
                    if (duxAvatar4 == null) {
                        return;
                    }
                    duxAvatar4.setAvatar(bitmap);
                }
            });
            DuxAccountActionButton duxAccountActionButton5 = this.i;
            if (duxAccountActionButton5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton5, new ACListenerS40S0100000_2(this, 1261));
            }
            this.b.a.observe(this.a, new AObjectS157S0100000_19(this, 9));
            DuxAccountActionButton duxAccountActionButton6 = this.i;
            if (duxAccountActionButton6 != null) {
                duxAccountActionButton6.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0VCb
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.a.b.Zk1();
                    }
                });
            }
            if (this.i != null) {
                C0VEN.LIZIZ.LJIILJJIL(this.e);
            }
        }
        AccountPrivacyView accountPrivacyView3 = this.k;
        if (accountPrivacyView3 != null) {
            accountPrivacyView3.LIZJ(this.a);
        }
        AccountPrivacyView accountPrivacyView4 = this.k;
        if (accountPrivacyView4 != null) {
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", this.a.getEnterFrom()), TuplesKt.to("enter_method", this.a.getEnterMethod()), TuplesKt.to("login_suggest_method", this.a.getSuggestMethod()), TuplesKt.to("login_panel_type", this.a.getPanelType()));
            Lazy lazy = AccountSpannableFactory.LIZ;
            AccountPrivacyView.LJIIIIZZ(accountPrivacyView4, mapHashMapOf, AccountSpannableFactory.LIZLLL(this.e, false, 6), null, 12);
            accountPrivacyView4.setPrivacySpannable(AccountSpannableFactory.LIZLLL(this.e, false, 6));
        }
        C797890VBo.LIZ(this.a).b.observe(this.a, new C13366054v(new ALambdaS903S0100000_19(this, 101)));
        DuxTextView duxTextView6 = this.j;
        if (duxTextView6 != null) {
            String string = this.e.getString(R.string.__res_0x7f1101a7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.requireActivity(), R.color.__res_0x7f06093c);
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string);
            spannableNewSpannable.setSpan(new ClickableSpan() { // from class: X.0VCS
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (widget instanceof TextView) {
                        TextView textView = (TextView) widget;
                        if (textView.getHighlightColor() != 0) {
                            textView.setHighlightColor(0);
                        }
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    ds.setUnderlineText(false);
                }
            }, 0, string.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS40S0100000_2(this, 1260));
            C564520LyJ.LIZ(duxTextView6);
            duxTextView6.setText(spannableNewSpannable);
            duxTextView6.setHighlightColor(0);
            duxTextView6.setMovementMethod(LinkMovementMethod.getInstance());
        }
        AccountPrivacyView accountPrivacyView5 = this.k;
        if (accountPrivacyView5 != null) {
            accountPrivacyView5.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 102));
        }
        AccountPrivacyView accountPrivacyView6 = this.k;
        if (accountPrivacyView6 != null) {
            accountPrivacyView6.setChecked(this.n);
        }
        this.a.getLifecycle().addObserver(this);
        AccountIntegratedMobUtils.LJIIIIZZ(this.a, LJ());
        AccountIntegratedLoginUtils.LJI("integrated_login");
        View view = this.a.getView();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0VCd
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    C798060VCf c798060VCf;
                    C798320VDf c798320VDf;
                    IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate = this.a;
                    Iterator<T> it = integratedLoginFragmentDelegate.LJ().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((IntegratedUser) next).LIZIZ()) {
                            if (next != null) {
                                C798300VDd c798300VDd = C798360VDj.LIZ;
                                if (c798300VDd.LIZIZ && (c798320VDf = c798300VDd.LIZLLL) != null) {
                                    c798320VDf.LIZJ = ((System.currentTimeMillis() - c798300VDd.LIZ) - c798320VDf.LIZIZ) - c798320VDf.LIZ;
                                }
                            }
                        }
                    }
                    Iterator<T> it2 = integratedLoginFragmentDelegate.LJ().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((IntegratedUser) next2).LIZ()) {
                            if (next2 != null) {
                                C798300VDd c798300VDd2 = C798360VDj.LIZ;
                                if (c798300VDd2.LIZIZ && (c798060VCf = c798300VDd2.LJ) != null) {
                                    c798060VCf.LIZJ = ((System.currentTimeMillis() - c798300VDd2.LIZ) - c798060VCf.LIZIZ) - c798060VCf.LIZ;
                                }
                            }
                        }
                    }
                    C798300VDd c798300VDd3 = C798360VDj.LIZ;
                    String strLJFF = integratedLoginFragmentDelegate.LJFF();
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    BaseAccountLoginFragment baseAccountLoginFragment = integratedLoginFragmentDelegate.a;
                    baseAccountLoginFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", baseAccountLoginFragment.getSuggestMethod()), TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZIZ(integratedLoginFragmentDelegate.LJ())), TuplesKt.to("is_integrated_verify_panel", ProfileManager.VERSION), TuplesKt.to("trust_account_num", String.valueOf(AccountIntegratedMobUtils.LIZLLL(integratedLoginFragmentDelegate.LJ()))), TuplesKt.to("normal_account_num", String.valueOf(AccountIntegratedMobUtils.LIZJ(integratedLoginFragmentDelegate.LJ())))));
                    c798300VDd3.LJ(strLJFF, c793650Uy0);
                    View view2 = this.a.a.getView();
                    if (view2 != null) {
                        final IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate2 = this.a;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0VCc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewTreeObserver viewTreeObserver2;
                                View view3 = integratedLoginFragmentDelegate2.a.getView();
                                if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, this);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public final void LIZ(C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZIZ(LJ())), TuplesKt.to("login_method", "integrated_one_click"), TuplesKt.to("is_integrated_verify_panel", ProfileManager.VERSION)));
    }

    public final void LJIIIIZZ(IntegratedUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!NetworkUtils.isNetworkAvailable(this.e)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.e, "请检查网络连接后重试", null, null, 0, false, null, false, 252, null);
            return;
        }
        AccountPrivacyView accountPrivacyView = this.k;
        if (accountPrivacyView != null) {
            AccountPrivacyView.LJI(accountPrivacyView, this.a, new ALambdaS544S0200000_19(this, user, 13), 2);
        }
    }

    public final void LJIIJJI(String message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        IntegratedUser integratedUser = this.b.e;
        if (integratedUser != null && (str = integratedUser.a) != null) {
            TrustedEnvStrategyExperiment.LIZLLL(str);
        }
        IntegratedUser integratedUser2 = this.b.e;
        if (integratedUser2 != null && !integratedUser2.LIZ()) {
            this.b.el1(this.a);
            return;
        }
        IntegratedLoginViewModel integratedLoginViewModel = this.b;
        BaseAccountLoginFragment baseAccountLoginFragment = this.a;
        integratedLoginViewModel.getClass();
        IntegratedLoginViewModel.bl1(baseAccountLoginFragment);
    }

    public final HashMap<String, String> LIZJ(JSONObject jSONObject) {
        String str;
        HashMap<String, String> mapLJIIL = AccountIntegratedMobUtils.LJIIL(jSONObject);
        mapLJIIL.put("login_method", "integrated_one_click");
        if (LJ().size() > 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLJIIL.put("is_notify_multi_account", str);
        mapLJIIL.put("account_source", AccountIntegratedMobUtils.LIZ(this.b.e));
        String str2 = mapLJIIL.get("login_through_method");
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(",normal_share_login");
            mapLJIIL.put("login_through_method", StringBuilderCache.release(sb));
            return mapLJIIL;
        }
        mapLJIIL.put("login_through_method", "normal_share_login");
        return mapLJIIL;
    }

    public final void LIZIZ(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        if (bundle == null && (bundle = this.d) == null) {
            bundle = new Bundle();
        }
        bundle.remove("from_last_page_manually");
        C0V5I.LJII(this.a, nextStep, Boolean.TRUE, null, bundle);
    }

    public final void LJIIIZ(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        if (bundle == null && (bundle = this.d) == null) {
            bundle = new Bundle();
        }
        bundle.remove("from_last_page_manually");
        C0V5I.LJII(this.a, nextStep, Boolean.FALSE, null, bundle);
    }

    public IntegratedLoginFragmentDelegate(BaseAccountLoginFragment fragment, IntegratedLoginViewModel viewModel, C0VCQ integratedViewList, C0VDR viewHolderConfig) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(integratedViewList, "integratedViewList");
        Intrinsics.checkNotNullParameter(viewHolderConfig, "viewHolderConfig");
        this.a = fragment;
        this.b = viewModel;
        this.c = viewHolderConfig;
        this.d = fragment.getArguments();
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.e = contextRequireContext;
        this.f = integratedViewList.LIZIZ;
        this.g = integratedViewList.LIZLLL;
        this.h = integratedViewList.LJ;
        this.i = integratedViewList.LJFF;
        this.j = integratedViewList.LJI;
        this.k = integratedViewList.LJII;
        this.l = integratedViewList.LJIIIIZZ;
        this.f8389m = integratedViewList.LIZ;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 124));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 125));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 123));
    }

    public final boolean LJIIJ(int i, String str, Scene scene, Step step, JSONObject extra) {
        IntegratedUser integratedUser;
        String errorMsg = str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        boolean zContains = r.contains(Integer.valueOf(i));
        String str2 = ProfileManager.VERSION;
        if (zContains) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 999}).contains(Integer.valueOf(i))) {
                errorMsg = "请先检查网络连接后重试";
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = this.a.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivityRequireActivity, errorMsg, null, null, 0, false, null, false, 252, null);
            IntegratedLoginViewModel integratedLoginViewModel = this.b;
            BaseAccountLoginFragment baseAccountLoginFragment = this.a;
            Pair[] pairArr = new Pair[3];
            if (LJ().size() <= 1) {
                str2 = "0";
            }
            pairArr[0] = TuplesKt.to("is_notify_multi_account", str2);
            pairArr[1] = TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZ(this.b.e));
            pairArr[2] = TuplesKt.to("login_method", "integrated_one_click");
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            integratedLoginViewModel.getClass();
            IntegratedLoginViewModel.dl1(baseAccountLoginFragment, extra, mapHashMapOf);
            this.b.Zk1();
            return true;
        }
        if (!ArraysKt___ArraysKt.contains(C010R.LIZ, i) && (integratedUser = this.b.e) != null && integratedUser.LIZ() && !extra.optBoolean("share_login_fail", false)) {
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObjectOptJSONObject = extra.optJSONObject("monitor_info");
            if (jSONObjectOptJSONObject != null) {
                C0V5V.LIZ(jSONObjectOptJSONObject.optString("failure_stage", ""), new ALambdaS903S0100000_19((HashMap) map, (HashMap<String, String>) 103));
            }
            boolean zYk1 = this.b.Yk1(this.a, LIZJ(extra), map);
            if (!zYk1) {
                this.b.Zk1();
            }
            return zYk1;
        }
        if (ArraysKt___ArraysKt.contains(C010S.LIZ, i)) {
            this.b.Zk1();
        }
        if (!extra.optBoolean("share_login_fail", false)) {
            IntegratedLoginViewModel integratedLoginViewModel2 = this.b;
            BaseAccountLoginFragment baseAccountLoginFragment2 = this.a;
            Pair[] pairArr2 = new Pair[3];
            if (LJ().size() <= 1) {
                str2 = "0";
            }
            pairArr2[0] = TuplesKt.to("is_notify_multi_account", str2);
            pairArr2[1] = TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZ(this.b.e));
            pairArr2[2] = TuplesKt.to("login_method", "integrated_one_click");
            HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(pairArr2);
            integratedLoginViewModel2.getClass();
            IntegratedLoginViewModel.dl1(baseAccountLoginFragment2, extra, mapHashMapOf2);
            return false;
        }
        return false;
    }
}
