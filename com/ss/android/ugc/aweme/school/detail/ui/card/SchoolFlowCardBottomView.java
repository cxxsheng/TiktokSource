package com.ss.android.ugc.aweme.school.detail.ui.card;

import X.C0XKJ;
import X.C0XNL;
import X.C0Y1C;
import X.C1048150dH0;
import X.C1068620do1;
import X.C1068680do7;
import X.C1078400e3n;
import X.C1341050ktQ;
import X.C1341130ktY;
import X.C21629419e5;
import X.C872770Y5o;
import X.C877450YNo;
import X.InterfaceC1340780ksz;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class SchoolFlowCardBottomView extends FrameLayout {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final View d;
    public final ImageView e;
    public final TextView f;
    public final View g;
    public final View h;
    public final ImageView i;
    public final TextView j;
    public C872770Y5o k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public final String f11984m;
    public C1068620do1 n;
    public final Lazy o;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final CollectClient<C1341050ktQ, C1341130ktY, InterfaceC1340780ksz, CollectsResponse> getCollectClient() {
        return (CollectClient) this.o.getValue();
    }

    private final p getShareInfo() {
        Aweme aweme = this.l;
        if (aweme != null) {
            p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ("test_dentifier", aweme.getAid()));
            if (pVarLIZJ != null) {
                return pVarLIZJ;
            }
        }
        Aweme aweme2 = this.l;
        if (aweme2 == null) {
            return null;
        }
        String strLIZ = p.LIZ("test_identifier", aweme2.getAid());
        p pVar = new p(aweme2, new C0Y1C(1), strLIZ);
        q.a.LIZ.LIZLLL(pVar, strLIZ);
        return pVar;
    }

    public final void LIZIZ() {
        String aid;
        TextView textView;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        if (awemeById != null || (awemeById = this.l) != null) {
            String strLIZ = C877450YNo.LIZ(awemeById);
            if (!TextUtils.isEmpty(strLIZ) && (textView = this.f) != null) {
                textView.setText(strLIZ);
            }
        }
    }

    public final void LIZJ() {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            j = shareInfo.LIZLLL;
        } else {
            j = 0;
        }
        long j2 = jCurrentTimeMillis - j;
        C872770Y5o c872770Y5o = this.k;
        if (c872770Y5o != null) {
            c872770Y5o.LJI(j2, this.f11984m);
        }
        C872770Y5o c872770Y5o2 = this.k;
        if (c872770Y5o2 != null) {
            if (c872770Y5o2.LJIILIIL) {
                View view = this.a;
                if (view != null) {
                    view.setContentDescription(getContext().getString(R.string.__res_0x7f1130e2));
                    return;
                }
                return;
            }
            View view2 = this.a;
            if (view2 == null) {
                return;
            }
            view2.setContentDescription(getContext().getString(R.string.__res_0x7f1130e3));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.car.SchoolFlowCardBottomView", "com_ss_android_ugc_aweme_school_detail_ui_card_SchoolFlowCardBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        String str;
        Aweme awemeById;
        String aid = null;
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null && numValueOf.intValue() == 13) {
            Object obj = c21629419e5.LIZIZ;
            if (!(obj instanceof String) || (str = (String) obj) == null || (awemeById = AwemeService.LJIJI().getAwemeById(str)) == null) {
                return;
            }
            Aweme aweme = this.l;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, str)) {
                Aweme aweme2 = this.l;
                if (aweme2 != null) {
                    aweme2.setUserDigg(awemeById.getUserDigg());
                }
                C872770Y5o c872770Y5o = this.k;
                if (c872770Y5o != null) {
                    c872770Y5o.LIZIZ(this.l);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolFlowCardBottomView(Context context, AttributeSet attributeSet) throws Throwable {
        ComponentActivity componentActivity;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11984m = "school_detail";
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(574));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d45a1, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oa8);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f55);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._15j_res_0x7f0ab6b6);
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oac);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mr4);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1y6_res_0x7f0ab5b5);
        this.f = textView2;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oab);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ohf);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x37);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_6_res_0x7f0abde6);
        this.j = textView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS908S0100000_24(this, 601));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS908S0100000_24(this, 602));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS908S0100000_24(this, 603));
        }
        if (textView != null) {
            textView.setText(R.string.__res_0x7f113e68);
        }
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f111617);
        }
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f117ff1);
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
        if (context instanceof FragmentActivity) {
            componentActivity = (ComponentActivity) context;
        } else {
            componentActivity = null;
        }
        c1048150dH0.LIZJ(componentActivity, new AObjectS162S0100000_24(this, 126));
    }

    public final void LIZ(Aweme aweme, Fragment fragment, C1068620do1 c1068620do1) {
        C1068680do7 c1068680do7;
        final View view;
        C872770Y5o c872770Y5o;
        this.l = aweme;
        this.n = c1068620do1;
        if (c1068620do1 != null) {
            c1068680do7 = c1068620do1.o;
        } else {
            c1068680do7 = null;
        }
        if (this.b != null) {
            this.k = new C872770Y5o(getContext(), this.b, this.c, c1068680do7, false);
        }
        if (fragment != null) {
            ViewModelProviders.of(fragment).get(C0XKJ.class);
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                ViewModelProviders.of(activity).get(C1078400e3n.class);
            }
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (c872770Y5o = this.k) != null) {
            c872770Y5o.LIZIZ(aweme2);
        }
        LIZIZ();
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            if (C877450YNo.LJI(aweme3)) {
                TextView textView = this.j;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.j;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.j;
                if (textView3 != null) {
                    textView3.setTextSize(2, 12.0f);
                }
                TextView textView4 = this.j;
                if (textView4 != null) {
                    textView4.setText(C877450YNo.LJ(aweme3));
                }
            }
        }
        Aweme aweme4 = this.l;
        if (aweme4 != null && (view = this.g) != null) {
            CollectClient<C1341050ktQ, C1341130ktY, InterfaceC1340780ksz, CollectsResponse> collectClient = getCollectClient();
            final Integer numValueOf = Integer.valueOf(R.id._1yo_res_0x7f0ab5a3);
            BaseLottieCollectView baseLottieCollectView = new BaseLottieCollectView(view, numValueOf) { // from class: X.0e3h
                public final View LIZ;
                public final Integer LIZIZ;
                public final int LIZJ;

                @Override // X.InterfaceC1340780ksz
                public final View rootView() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView
                public final LottieAnimationView collectAnimView() {
                    return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, this.LIZJ);
                }

                @Override // X.InterfaceC1340780ksz
                public final Context context() {
                    Context context = this.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return context;
                }

                @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
                public final TextView textView() {
                    Integer num = this.LIZIZ;
                    if (num != null) {
                        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, num.intValue());
                    }
                    return null;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str;
                    if (TiktokSkinHelper.isNightMode()) {
                        str = "flowfeed_collect_anim_img_star_night/";
                    } else {
                        str = "flowfeed_collect_anim_img_star/";
                    }
                    Intrinsics.checkNotNullParameter(view, "rootView");
                    super(str, "flowfeed_collect_anim.json", new IntRange(0, 40), new IntRange(40, 64), new ALambdaS896S0100000_12(view, 742), null);
                    this.LIZ = view;
                    this.LIZIZ = numValueOf;
                    this.LIZJ = R.id.d5n;
                }
            };
            C1341130ktY c1341130ktY = new C1341130ktY(aweme4);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            collectClient.LIZ(baseLottieCollectView, c1341130ktY, "school_detail", "click", ContextExtKt.getLifecycleOwner(context));
        }
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            if (C877450YNo.LJII(aweme5)) {
                ImageView imageView = this.i;
                if (imageView != null) {
                    imageView.setAlpha(0.5f);
                }
                ImageView imageView2 = this.i;
                if (imageView2 != null) {
                    imageView2.setEnabled(false);
                }
            } else {
                ImageView imageView3 = this.i;
                if (imageView3 != null) {
                    imageView3.setAlpha(1.0f);
                }
                ImageView imageView4 = this.i;
                if (imageView4 != null) {
                    imageView4.setEnabled(true);
                }
            }
        }
        Aweme aweme6 = this.l;
        if (aweme6 != null) {
            if (C877450YNo.LJI(aweme6)) {
                ImageView imageView5 = this.i;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f081f74);
                    return;
                }
                return;
            }
            ImageView imageView6 = this.i;
            if (imageView6 == null) {
                return;
            }
            imageView6.setImageResource(R.drawable.__res_0x7f081f78);
        }
    }
}
