package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1340550ksc;
import X.C16B6;
import X.C21400218iD;
import X.InterfaceC1030230co6;
import X.InterfaceC21598119Xs;
import Y.AUListenerS199S0100000_14;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.model.AnchorDisplayInfo;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class BaseFeedsAnchor implements InterfaceC21598119Xs {
    public final ViewGroup a;
    public final ViewGroup b;
    public final RemoteImageView c;
    public final DmtTextView d;
    public final ImageView e;
    public final DmtTextView f;
    public final ViewGroup g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final ViewGroup j;
    public final ImageView k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f8671m;
    public final Lazy n;
    public C16B6 o;
    public long p;
    public boolean q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8672t;
    public InterfaceC1030230co6 u;
    public QUIModuleBusinessScene v;
    public Fragment w;

    @Override // X.InterfaceC21598119Xs
    public void LJFF(String str) {
    }

    @Override // X.InterfaceC21598119Xs
    public void LJIIIIZZ(int i) {
    }

    @Override // X.InterfaceC21598119Xs
    public void LJIIJJI() {
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIIL() {
    }

    @Override // X.InterfaceC21598119Xs
    public void LJIILIIL() {
    }

    public abstract void LJJ();

    public abstract void mobAnchorClickRealImpl(Integer num);

    public final DmtTextView LJIIJ() {
        return this.d;
    }

    public final DmtTextView LJIILL() {
        return this.f;
    }

    public final RemoteImageView LJIIZILJ() {
        return this.c;
    }

    public final ImageView LJIJ() {
        return this.e;
    }

    public final ViewGroup LJIJI() {
        return this.j;
    }

    public final ViewGroup LJIJJ() {
        return this.a;
    }

    public final QUIModuleBusinessScene LJIJJLI() {
        return this.v;
    }

    public final Fragment getFeedItemFragment() {
        return this.w;
    }

    @Override // X.InterfaceC21598119Xs
    public void LJII() {
        LJIL().onPlayCompleted();
        this.r = 0L;
    }

    public final IAnchorsService LJIL() {
        return (IAnchorsService) this.n.getValue();
    }

    @Override // X.InterfaceC21598119Xs
    public void onDestroyView() {
        if (this.f8672t) {
            LJIL().resetVideoPlayTaskManager();
        }
    }

    @Override // X.InterfaceC21598119Xs
    public void LJ() {
        this.f8672t = false;
        if (this.p > 0) {
            this.a.setVisibility(8);
        }
        this.s = true;
        LJIL().resetVideoPlayTaskManager();
    }

    public final void mobAnchorShow() {
        if (this.v == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            return;
        }
        Task.call(new Callable() { // from class: X.0cto
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string;
                AnchorInfo anchorInfo;
                Integer type;
                this.a.LJJ();
                IHunterPreActiveService.LIZ.getClass();
                IHunterPreActiveService iHunterPreActiveService = C1561810qdU.LIZIZ;
                Aweme aweme = this.a.l;
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
                    string = type.toString();
                } else {
                    string = null;
                }
                iHunterPreActiveService.LIZ("feed_anchor_show", string, new ArrayList());
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }

    @Override // X.InterfaceC21598119Xs
    public void LIZLLL() {
        Video video;
        this.f8672t = true;
        if (this.a.getVisibility() == 0) {
            mobAnchorShow();
        }
        this.r = 0L;
        Aweme aweme = this.l;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            int duration = video.getDuration();
            long j = this.p;
            if (j > 0) {
                registerTask(duration, new Runnable() { // from class: X.0cnv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.setVisibility(0);
                        this.a.mobAnchorShow();
                    }
                }, Integer.valueOf((int) j), Boolean.FALSE);
            } else if (this.q) {
                this.s = true;
                LJIL().setHeartBeat(500L);
                LJIL().registerObserverTask(new ALambdaS908S0100000_24(this, 109));
            }
        }
        LJIL().initVideoPlayTaskManager();
    }

    public final void LJIIIZ() {
        String titleTag;
        String title;
        UrlModel urlModelLIZ;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        Aweme aweme = this.l;
        UrlModel icon = null;
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null) {
            titleTag = anchorInfo3.getTitleTag();
        } else {
            titleTag = null;
        }
        this.e.setVisibility(0);
        this.e.setAlpha(1.0f);
        if (TextUtils.isEmpty(titleTag)) {
            this.e.setVisibility(8);
        }
        this.d.setVisibility(0);
        this.d.setAlpha(1.0f);
        this.d.setText(titleTag);
        DmtTextView dmtTextView = this.f;
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo2 = aweme2.getAnchorInfo()) != null) {
            title = anchorInfo2.getTitle();
        } else {
            title = null;
        }
        dmtTextView.setText(title);
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null) {
            icon = anchorInfo.getIcon();
        }
        InterfaceC1030230co6 interfaceC1030230co6 = this.u;
        if (interfaceC1030230co6 != null && (urlModelLIZ = interfaceC1030230co6.LIZ(icon)) != null) {
            icon = urlModelLIZ;
        } else if (icon == null) {
            return;
        }
        FrescoHelper.LJIIJJI(icon, this.c);
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIILJJIL(C16B6 c16b6) {
        this.o = c16b6;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport
    public void setAnchorIconInjector(InterfaceC1030230co6 interfaceC1030230co6) {
        this.u = interfaceC1030230co6;
    }

    public final void setFeedItemFragment(Fragment fragment) {
        this.w = fragment;
    }

    public final void setFragment(Fragment fragment) {
        this.w = fragment;
    }

    @Override // X.InterfaceC21598119Xs
    public final void LIZ(QUIModuleBusinessScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.v = scene;
    }

    @Override // X.InterfaceC21598119Xs
    public void onClick(View view) {
        final Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        Task.call(new Callable() { // from class: X.0UW7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.a.mobAnchorClickRealImpl(numValueOf);
                return null;
            }
        }, MobClickHelper.getExecutorService());
        C1340550ksc c1340550ksc = C1340550ksc.LIZ;
        Aweme aweme = this.l;
        c1340550ksc.getClass();
        C1340550ksc.LIZIZ = aweme;
    }

    public BaseFeedsAnchor(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.m9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f_9_res_0x7f0a2ce0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._3p9_res_0x7f0ac0eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.h46);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._1n__res_0x7f0ab400);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.dmk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.j4j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.n = LazyKt__LazyJVMKt.lazy((BaseFeedsAnchor$videoPlayTaskService$2) new Function0<IAnchorsService>() { // from class: com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor$videoPlayTaskService$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IAnchorsService invoke() {
                return AnchorsServiceImpl.LIZ();
            }
        });
        this.s = true;
        this.v = QUIModuleBusinessScene.FEED;
    }

    public final void displayStateProcess(long j) {
        AnchorInfo anchorInfo;
        AnchorDisplayInfo displayInfo;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (displayInfo = anchorInfo.getDisplayInfo()) != null) {
            if (displayInfo.isSlideBackDisplay() && j < this.r) {
                return;
            }
            this.r = j;
            List<Integer> timeSlices = displayInfo.getTimeSlices();
            if (timeSlices != null) {
                final boolean z = false;
                Integer numValueOf = timeSlices.get(0);
                int i = 1;
                final boolean z2 = true;
                while (timeSlices.size() > i) {
                    int i2 = i + 1;
                    Integer num = timeSlices.get(i);
                    Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                    int iIntValue = num.intValue();
                    if ((iIntValue == 0 && j >= numValueOf.intValue()) || (numValueOf.intValue() <= j && j < iIntValue)) {
                        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0cnu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3;
                                ViewGroup viewGroup = this.a.a;
                                if (z2) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                                viewGroup.setVisibility(i3);
                                if (z2) {
                                    BaseFeedsAnchor baseFeedsAnchor = this.a;
                                    if (baseFeedsAnchor.s) {
                                        baseFeedsAnchor.s = false;
                                        baseFeedsAnchor.mobAnchorShow();
                                    }
                                }
                            }
                        });
                        return;
                    } else {
                        z2 = !z2;
                        numValueOf = Integer.valueOf(iIntValue);
                        i = i2;
                    }
                }
                if (timeSlices.size() > 1) {
                    TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0cnu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3;
                            ViewGroup viewGroup = this.a.a;
                            if (z2) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            viewGroup.setVisibility(i3);
                            if (z2) {
                                BaseFeedsAnchor baseFeedsAnchor = this.a;
                                if (baseFeedsAnchor.s) {
                                    baseFeedsAnchor.s = false;
                                    baseFeedsAnchor.mobAnchorShow();
                                }
                            }
                        }
                    });
                } else if (timeSlices.size() == 1) {
                    if (j >= numValueOf.intValue()) {
                        z = true;
                    }
                    TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0cnu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3;
                            ViewGroup viewGroup = this.a.a;
                            if (z) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            viewGroup.setVisibility(i3);
                            if (z) {
                                BaseFeedsAnchor baseFeedsAnchor = this.a;
                                if (baseFeedsAnchor.s) {
                                    baseFeedsAnchor.s = false;
                                    baseFeedsAnchor.mobAnchorShow();
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void addAnchorExtra(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        duxTextView.setText(text);
        duxTextView.setTextColor(i);
        duxTextView.setTextSize(1, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        duxTextView.setGravity(17);
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.addView(duxTextView);
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 != null) {
            viewGroup3.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        }
        ViewGroup viewGroup4 = this.g;
        if (viewGroup4 != null) {
            viewGroup4.setBackground(null);
        }
    }

    @Override // X.InterfaceC21598119Xs
    public void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AnchorInfo anchorInfo;
        AnchorDisplayInfo displayInfo;
        long j;
        int duration;
        Video video;
        Video video2;
        long jLongValue;
        long jLongValue2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        this.f8672t = false;
        if (aweme == null) {
            return;
        }
        this.l = aweme;
        this.f8671m = jSONObject;
        this.q = false;
        this.s = true;
        this.a.setVisibility(0);
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        this.e.setVisibility(0);
        this.f.setVisibility(0);
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060095);
        this.f.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        this.c.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.d.setFontType(FontName.REGULAR);
        this.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 2.0f);
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = iDip2Px;
            marginLayoutParams.setMarginStart(iDip2Px);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
        this.k.setImageDrawable(ContextCompat.getDrawable(appContextManager.getApplicationContext(), R.drawable.__res_0x7f084230));
        float fLIZ = FeedUiOptAB.LIZ(13.0f);
        this.f.setTextSize(2, fLIZ);
        this.d.setTextSize(2, fLIZ);
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 != null) {
            layoutParams2 = dmtTextView3.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            float f = 0;
            marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams2);
        }
        LJIIIZ();
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (displayInfo = anchorInfo.getDisplayInfo()) != null) {
            Aweme aweme3 = this.l;
            if (aweme3 != null && (video2 = aweme3.getVideo()) != null) {
                long duration2 = video2.getDuration();
                Long playTimes = displayInfo.getPlayTimes();
                if (playTimes != null) {
                    jLongValue = playTimes.longValue();
                } else {
                    jLongValue = 0;
                }
                long j2 = duration2 * jLongValue;
                Long playMillis = displayInfo.getPlayMillis();
                if (playMillis != null) {
                    jLongValue2 = playMillis.longValue();
                } else {
                    jLongValue2 = 0;
                }
                j = j2 + jLongValue2;
            } else {
                j = 0;
            }
            this.p = j;
            if (j > 0) {
                this.a.setVisibility(8);
                return;
            }
            Aweme aweme4 = this.l;
            if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            List<Integer> timeSlices = displayInfo.getTimeSlices();
            if (timeSlices == null || timeSlices.size() == 0) {
                return;
            }
            Iterator<T> it = timeSlices.iterator();
            int iIntValue = -1;
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Integer num = (Integer) next;
                if (i == 0 && num.intValue() > duration) {
                    return;
                }
                if (iIntValue < num.intValue()) {
                    Intrinsics.checkNotNull(num);
                    iIntValue = num.intValue();
                    i = i2;
                } else if (num.intValue() != 0 || i != timeSlices.size() - 1) {
                    return;
                }
            }
            this.q = true;
            this.a.setVisibility(8);
        }
    }

    public final void registerTask(long j, Runnable callBack, Integer num, Boolean bool) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Aweme aweme = this.l;
        if (aweme != null && aweme.isAd() && CommonAdDataBaseUtils.LJLJL(this.l) && (fragment = this.w) != null) {
            C21400218iD.LJFF().LIZ(fragment, callBack, num);
        } else {
            LJIL().registerTask(j, callBack, num, bool);
        }
    }

    public final void setAnchorSubtitle(String str, boolean z, int i, int i2, boolean z2) {
        ViewGroup.LayoutParams layoutParams;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            if (str == null) {
                str = "";
            }
            dmtTextView.setText(str);
        }
        DmtTextView dmtTextView2 = this.h;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (dmtTextView2 != null) {
            layoutParams = dmtTextView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            if (z) {
                f = i;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 0;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            if (z) {
                f2 = i2;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f2 = 0;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams);
        }
        if (z2) {
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setEllipsize(TextUtils.TruncateAt.END);
            }
            DmtTextView dmtTextView4 = this.h;
            if (dmtTextView4 != null) {
                dmtTextView4.setMaxLines(1);
            }
        }
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 17.0f);
            valueAnimatorOfFloat.setDuration(350L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(this, 21));
            valueAnimatorOfFloat.start();
            DmtTextView dmtTextView5 = this.h;
            if (dmtTextView5 != null) {
                dmtTextView5.setAlpha(0.0f);
            }
            DmtTextView dmtTextView6 = this.h;
            if (dmtTextView6 != null && (viewPropertyAnimatorAnimate = dmtTextView6.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null) {
                viewPropertyAnimatorAlpha.setStartDelay(150L);
                viewPropertyAnimatorAlpha.setDuration(200L);
                viewPropertyAnimatorAlpha.start();
                return;
            }
            return;
        }
        DmtTextView dmtTextView7 = this.h;
        if (dmtTextView7 == null) {
            return;
        }
        dmtTextView7.setVisibility(8);
    }
}
