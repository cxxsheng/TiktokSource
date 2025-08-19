package com.ss.android.ugc.gamora.editor.cover.title;

import X.C05BU;
import X.C05SY;
import X.C0R63;
import X.C1370830lfS;
import X.C1G55;
import X.C2268221DjV;
import X.C744000T0h;
import X.C744050T0m;
import X.C744080T0p;
import Y.AObjectS185S0100000_50;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import com.ss.android.ugc.gamora.editor.cover.title.RecTitleFragment;
import com.ss.android.ugc.gamora.editor.cover.title.widget.RecTitleView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class RecTitleFragment extends Fragment implements SceneInterface {
    public C05BU c;
    public RecTitleView d;
    public ViewGroup e;
    public LottieAnimationView f;
    public C744000T0h h;
    public final C744050T0m k;
    public final Function3<Integer, RecCoverTitleBean, Boolean, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13815m;
    public List<RecCoverTitleBean> n;
    public final C1G55 g = new C1G55();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(742));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/gamora/editor/cover/title/RecTitleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RecTitleFragment";
    }

    public RecTitleFragment() {
        EffectTextMgr effectTextMgrLIZJ = C2268221DjV.LIZ().LJJJLIIL().LIZJ();
        if (effectTextMgrLIZJ instanceof C744050T0m) {
            this.k = (C744050T0m) effectTextMgrLIZJ;
        }
        this.l = new ALambdaS1004S0100000_17(this, 12);
    }

    public final void uV() {
        C744080T0p c744080T0p;
        Function1<? super List<RecCoverTitleBean>, Unit> function1;
        String value;
        MutableLiveData<String> mutableLiveData;
        if (this.f13815m && this.n != null) {
            ViewGroup viewGroup = this.e;
            C05BU c05bu = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            RecTitleView recTitleView = this.d;
            if (recTitleView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                recTitleView = null;
            }
            recTitleView.setState(0);
            recTitleView.setVisibility(0);
            recTitleView.setAlpha(0.0f);
            recTitleView.animate().alpha(1.0f).setDuration(300L);
            List<RecCoverTitleBean> list = this.n;
            if (list != null) {
                C05BU c05bu2 = this.c;
                if (c05bu2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
                    c05bu2 = null;
                }
                c05bu2.LLLLIL(list);
                RecTitleView recTitleView2 = this.d;
                if (recTitleView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    recTitleView2 = null;
                }
                RecyclerView.LayoutManager layoutManager = recTitleView2.getRecyclerView().getLayoutManager();
                if (layoutManager != null && (layoutManager instanceof StaggeredGridLayoutManager)) {
                    C05BU c05bu3 = this.c;
                    if (c05bu3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
                    } else {
                        c05bu = c05bu3;
                    }
                    C744000T0h c744000T0h = this.h;
                    if (c744000T0h == null || (mutableLiveData = c744000T0h.c) == null || (value = mutableLiveData.getValue()) == null) {
                        value = "";
                    }
                    c05bu.LLLLL(value, (StaggeredGridLayoutManager) layoutManager);
                }
                C744050T0m c744050T0m = this.k;
                if (c744050T0m != null && (c744080T0p = c744050T0m.LJIJI) != null && (function1 = c744080T0p.LJIIL) != null) {
                    function1.invoke(list);
                }
            }
        }
    }

    public final void vV(List<RecCoverTitleBean> list) {
        boolean z;
        String creationId;
        C744080T0p c744080T0p;
        String str;
        C744080T0p c744080T0p2;
        EditContextModel editContextModel;
        MutableLiveData<String> mutableLiveData;
        String value;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            C05BU c05bu = this.c;
            RecTitleView recTitleView = null;
            if (c05bu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
                c05bu = null;
            }
            c05bu.LLLLIL(list);
            RecTitleView recTitleView2 = this.d;
            if (recTitleView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                recTitleView2 = null;
            }
            RecyclerView.LayoutManager layoutManager = recTitleView2.getRecyclerView().getLayoutManager();
            if (layoutManager != null && (layoutManager instanceof StaggeredGridLayoutManager)) {
                C05BU c05bu2 = this.c;
                if (c05bu2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
                    c05bu2 = null;
                }
                C744000T0h c744000T0h = this.h;
                if (c744000T0h != null && (mutableLiveData = c744000T0h.c) != null && (value = mutableLiveData.getValue()) != null) {
                    str2 = value;
                }
                c05bu2.LLLLL(str2, (StaggeredGridLayoutManager) layoutManager);
            }
            RecTitleView recTitleView3 = this.d;
            if (recTitleView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                recTitleView = recTitleView3;
            }
            recTitleView.setState(0);
            return;
        }
        Object value2 = this.j.getValue();
        C744050T0m c744050T0m = this.k;
        if (c744050T0m == null || (c744080T0p2 = c744050T0m.LJIJI) == null || (editContextModel = c744080T0p2.LJIIIZ) == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        C744050T0m c744050T0m2 = this.k;
        if (c744050T0m2 != null && (c744080T0p = c744050T0m2.LJIJI) != null && (str = c744080T0p.LJIIJ) != null) {
            str2 = str;
        }
        ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 267);
        ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 380);
        value2.getClass();
        C1370830lfS.LIZ(creationId, str2, aLambdaS934S0100000_50, aLambdaS881S0100000_50, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C744080T0p c744080T0p;
        String creationId;
        C744080T0p c744080T0p2;
        String str;
        C744080T0p c744080T0p3;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(view, "view");
        List<RecCoverTitleBean> list = null;
        ViewGroup viewGroup = null;
        list = null;
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.h = (C744000T0h) C0R63.LIZIZ(this, (FragmentActivity) context, null).get(C744000T0h.class);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bb4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (RecTitleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p9s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vid);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieContent");
            textView = null;
        }
        textView.setText(StyleRecommendTextManager.LIZ(6));
        RecTitleView recTitleView = this.d;
        if (recTitleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            recTitleView = null;
        }
        recTitleView.setState(3);
        RecTitleView recTitleView2 = this.d;
        if (recTitleView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            recTitleView2 = null;
        }
        RecyclerView recyclerView = recTitleView2.getRecyclerView();
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 0));
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        C05BU c05bu = new C05BU(context2, this.l, this.k);
        recyclerView.setAdapter(c05bu);
        this.c = c05bu;
        recyclerView.addItemDecoration(new C05SY());
        recyclerView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(recyclerView.getContext(), 50.0f));
        C744000T0h c744000T0h = this.h;
        if (c744000T0h != null) {
            c744000T0h.a.observe(this, new AObjectS185S0100000_50(this, 36));
            c744000T0h.c.observe(this, new AObjectS185S0100000_50(this, 37));
            C05BU c05bu2 = this.c;
            if (c05bu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
                c05bu2 = null;
            }
            c05bu2.g = new ALambdaS901S0100000_17(c744000T0h, 789);
        }
        RecTitleView recTitleView3 = this.d;
        if (recTitleView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            recTitleView3 = null;
        }
        recTitleView3.setRetryAction(new ALambdaS881S0100000_50(this, 382));
        if (this.g.LIZ.getBoolean("first_time_in_rec", true)) {
            this.g.LIZ.storeBoolean("first_time_in_rec", false);
            RecTitleView recTitleView4 = this.d;
            if (recTitleView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                recTitleView4 = null;
            }
            recTitleView4.setVisibility(8);
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieContainer");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
            C2268221DjV.LIZ().getUiService().getClass();
            if (TiktokSkinHelper.isNightMode()) {
                LottieAnimationView lottieAnimationView = this.f;
                if (lottieAnimationView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                    lottieAnimationView = null;
                }
                lottieAnimationView.setAnimation("lottie/cover_title_night.json");
            } else {
                LottieAnimationView lottieAnimationView2 = this.f;
                if (lottieAnimationView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                    lottieAnimationView2 = null;
                }
                lottieAnimationView2.setAnimation("lottie/cover_title_light.json");
            }
            LottieAnimationView lottieAnimationView3 = this.f;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView3 = null;
            }
            TimonTransmit.android_view_View_postDelayed(lottieAnimationView3, new Runnable() { // from class: X.1G54
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LottieAnimationView lottieAnimationView4 = this.a.f;
                    if (lottieAnimationView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                        lottieAnimationView4 = null;
                    }
                    lottieAnimationView4.playAnimation();
                }
            }, 350L);
            Object value = this.j.getValue();
            C744050T0m c744050T0m = this.k;
            String str2 = "";
            if (c744050T0m == null || (c744080T0p3 = c744050T0m.LJIJI) == null || (editContextModel = c744080T0p3.LJIIIZ) == null || (creationId = editContextModel.getCreationId()) == null) {
                creationId = "";
            }
            C744050T0m c744050T0m2 = this.k;
            if (c744050T0m2 != null && (c744080T0p2 = c744050T0m2.LJIJI) != null && (str = c744080T0p2.LJIIJ) != null) {
                str2 = str;
            }
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 268);
            ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 381);
            value.getClass();
            C1370830lfS.LIZ(creationId, str2, aLambdaS934S0100000_50, aLambdaS881S0100000_50, false);
            ViewGroup viewGroup3 = this.e;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieContainer");
            } else {
                viewGroup = viewGroup3;
            }
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.1G56
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecTitleFragment recTitleFragment = this.a;
                    recTitleFragment.f13815m = true;
                    recTitleFragment.uV();
                }
            }, 3350L);
            return;
        }
        RecTitleView recTitleView5 = this.d;
        if (recTitleView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            recTitleView5 = null;
        }
        recTitleView5.setVisibility(0);
        ViewGroup viewGroup4 = this.e;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieContainer");
            viewGroup4 = null;
        }
        viewGroup4.setVisibility(8);
        RecTitleView recTitleView6 = this.d;
        if (recTitleView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            recTitleView6 = null;
        }
        recTitleView6.setState(1);
        C744050T0m c744050T0m3 = this.k;
        if (c744050T0m3 != null && (c744080T0p = c744050T0m3.LJIJI) != null) {
            list = c744080T0p.LJIIJJI;
        }
        vV(list);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0310, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
