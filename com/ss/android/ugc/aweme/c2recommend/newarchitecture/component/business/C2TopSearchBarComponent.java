package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C489701oi;
import X.C507930JpE;
import X.C951460al3;
import X.InterfaceC678470Qcc;
import X.RunnableC2206311BGo;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.appbar.AppBarLayout;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2TopSearchBarComponent;
import com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar;
import com.ss.android.ugc.aweme.c2recommend.vm.C2HeaderVM;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class C2TopSearchBarComponent extends C1B8J {
    public ViewGroup c;
    public DoubleBallSwipeRefreshLayout d;
    public AppBarLayout e;
    public View f;
    public ViewStub g;
    public View h;
    public View i;
    public View j;
    public DuxTextView k;
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public C2TopSearchBar f8842m;
    public DuxImageView n;
    public boolean u;
    public boolean v;
    public final String b = "C2TopSearchBarComponent";
    public final String o = "#FFFFFF";
    public final String p = "#161823";
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 295));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 296));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 294));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8843t = LazyKt__LazyJVMKt.lazy((C2TopSearchBarComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2TopSearchBarComponent$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "C2TopSearchBarComponent$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(198));
    public final RunnableC2206311BGo x = new Runnable() { // from class: X.1BGo
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C2HeaderVM c2HeaderVMLJJIIJZLJL = this.a.LJJIIJZLJL();
            if (c2HeaderVMLJJIIJZLJL != null) {
                c2HeaderVMLJJIIJZLJL.Yk1("auto");
            }
        }
    };
    public int y = -1;
    public final float z = 0.6f;

    public final C2HeaderVM LJJIIJZLJL() {
        return (C2HeaderVM) this.s.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        C2TopSearchBar c2TopSearchBar = this.f8842m;
        if (c2TopSearchBar != null) {
            ((ArrayList) c2TopSearchBar.i).clear();
        }
    }

    public final void LJJIIZI() {
        if (((Boolean) this.w.getValue()).booleanValue()) {
            QmiHandler.removeCallbacks2((Handler) this.f8843t.getValue(), this.x);
            ((Handler) this.f8843t.getValue()).postDelayed(this.x, C2TopHeaderRefactor.LIZIZ().LJIIIZ() * 1000);
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        String strLJFF;
        if (TiktokSkinHelper.isNightMode()) {
            strLJFF = C2TopHeaderRefactor.LIZIZ().LJ();
        } else {
            strLJFF = C2TopHeaderRefactor.LIZIZ().LJFF();
        }
        if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJFF);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append("_title_icon_preload");
            lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
            lightenImageRequestBuilderLoad.with(LJIILIIL().getContext());
            lightenImageRequestBuilderLoad.loadBitmap();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) throws Throwable {
        int iRoundToInt;
        int iRoundToInt2;
        int i;
        FontMode fontMode;
        Resources resources;
        View viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i2;
        String strLJFF;
        int iIntValue;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Word> mutableLiveData2;
        int iIntValue2;
        Typeface fontSync;
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e79);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e77);
        this.e = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._81_res_0x7f0a05cc);
        this.d = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czu);
        this.g = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cz5);
        C2ViewHelper.LIZ.getClass();
        int iLJII = C2ViewHelper.LJII(null);
        C2ViewHelper.LJFF();
        int iLJ = C2ViewHelper.LJ();
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.d;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setPadding(0, 0, 0, 0);
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.setPadding(0, iLJII, 0, iLJ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LJIILIIL().getContext()), R.layout.__res_0x7f0d1134, this.e, false);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        AppBarLayout appBarLayout = this.e;
        if (appBarLayout != null) {
            appBarLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View view2 = this.f;
        if (view2 != null) {
            this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cz1);
            this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.czv);
            this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.czw);
            this.f8842m = (C2TopSearchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cy6);
            this.n = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cy7);
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - C2ViewHelper.LJII(null);
            if (LJIILIIL().getArguments().LIZ.LIZ.LIZ.LIZIZ) {
                i2 = LJIILIIL().getArguments().LIZ.LIZ.LIZ.LIZ;
            } else {
                i2 = 0;
            }
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8 - i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view3 = this.j;
            if (view3 != null) {
                view3.setPadding(0, iRoundToInt3, 0, iRoundToInt4);
            }
            View view4 = this.j;
            if (view4 != null) {
                if (ViewCompat.isLaidOut(view4) && !view4.isLayoutRequested()) {
                    C2HeaderVM c2HeaderVMLJJIIJZLJL = LJJIIJZLJL();
                    if (c2HeaderVMLJJIIJZLJL != null) {
                        c2HeaderVMLJJIIJZLJL.b = view4.getHeight();
                    }
                } else {
                    view4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1BGp
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view5, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                            view5.removeOnLayoutChangeListener(this);
                            C2HeaderVM c2HeaderVMLJJIIJZLJL2 = this.a.LJJIIJZLJL();
                            if (c2HeaderVMLJJIIJZLJL2 != null) {
                                c2HeaderVMLJJIIJZLJL2.b = view5.getHeight();
                            }
                        }
                    });
                }
            }
            boolean zIsNightMode = TiktokSkinHelper.isNightMode();
            DuxTextView duxTextView = this.k;
            if (duxTextView != null) {
                duxTextView.setText(C2TopHeaderRefactor.LIZIZ().LJIIJ());
            }
            DuxTextView duxTextView2 = this.k;
            if (duxTextView2 != null) {
                Context context = LJIILIIL().getContext();
                if (context == null || (fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface")) == null) {
                    fontSync = Typeface.DEFAULT_BOLD;
                }
                duxTextView2.setTypeface(fontSync);
            }
            DuxTextView duxTextView3 = this.k;
            if (duxTextView3 != null) {
                if (zIsNightMode) {
                    iIntValue2 = ((Number) this.q.getValue()).intValue();
                } else {
                    iIntValue2 = ((Number) this.r.getValue()).intValue();
                }
                duxTextView3.setTextColor(iIntValue2);
            }
            if (zIsNightMode) {
                strLJFF = C2TopHeaderRefactor.LIZIZ().LJ();
            } else {
                strLJFF = C2TopHeaderRefactor.LIZIZ().LJFF();
            }
            if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
                SmartImageView smartImageView = this.l;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append("_title_icon");
                lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
                lightenImageRequestBuilderLoad.with(LJIILIIL().getContext());
                lightenImageRequestBuilderLoad.into(this.l);
                lightenImageRequestBuilderLoad.display();
            } else {
                SmartImageView smartImageView2 = this.l;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(8);
                }
            }
            if (C2TopHeaderRefactor.LIZIZ().LIZJ() == 1) {
                C2TopSearchBar c2TopSearchBar = this.f8842m;
                if (c2TopSearchBar != null) {
                    c2TopSearchBar.setVisibility(0);
                }
                DuxImageView duxImageView = this.n;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                }
                C2TopSearchBar c2TopSearchBar2 = this.f8842m;
                if (c2TopSearchBar2 != null) {
                    c2TopSearchBar2.E1(zIsNightMode);
                }
                C2TopSearchBar c2TopSearchBar3 = this.f8842m;
                if (c2TopSearchBar3 != null) {
                    ((ArrayList) c2TopSearchBar3.i).add(new InterfaceC678470Qcc() { // from class: X.1BGq
                        @Override // X.InterfaceC678470Qcc
                        public final void LIZ() {
                            this.LIZ.u = true;
                        }

                        @Override // X.InterfaceC678470Qcc
                        public final void LIZIZ() {
                            this.LIZ.u = true;
                        }
                    });
                }
                C2HeaderVM c2HeaderVMLJJIIJZLJL2 = LJJIIJZLJL();
                if (c2HeaderVMLJJIIJZLJL2 != null && (mutableLiveData2 = c2HeaderVMLJJIIJZLJL2.c) != null) {
                    mutableLiveData2.observe(LJIILIIL().getFragment(), new C507930JpE(new ALambdaS928S0100000_44(this, 53)));
                }
                LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 162));
                LJIILIIL().y31().LJIIIIZZ(new ALambdaS930S0100000_46(this, 163));
                C2HeaderVM c2HeaderVMLJJIIJZLJL3 = LJJIIJZLJL();
                if (c2HeaderVMLJJIIJZLJL3 != null && (mutableLiveData = c2HeaderVMLJJIIJZLJL3.d) != null) {
                    mutableLiveData.observe(LJIILIIL().getFragment(), new C507930JpE(new ALambdaS928S0100000_44(this, 54)));
                }
            } else {
                C2TopSearchBar c2TopSearchBar4 = this.f8842m;
                if (c2TopSearchBar4 != null) {
                    c2TopSearchBar4.setVisibility(8);
                }
                DuxImageView duxImageView2 = this.n;
                if (duxImageView2 != null) {
                    duxImageView2.setVisibility(0);
                }
                DuxImageView duxImageView3 = this.n;
                if (duxImageView3 != null) {
                    Drawable drawable = duxImageView3.getDrawable();
                    if (zIsNightMode) {
                        iIntValue = ((Number) this.q.getValue()).intValue();
                    } else {
                        iIntValue = ((Number) this.r.getValue()).intValue();
                    }
                    DrawableCompat.setTint(drawable, iIntValue);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView3, new ACListenerS37S0200000_24(this, duxImageView3, 13));
                }
            }
            LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 164));
        }
        if (C2TopHeaderRefactor.LIZIZ().LIZLLL() == 1) {
            View view5 = this.f;
            if (view5 != null) {
                ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                if (layoutParams != null) {
                    AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
                    layoutParams2.setScrollFlags(1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
            }
            ViewStub viewStub = this.g;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.h = viewInflate;
            if (viewInflate != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cz2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                IMExtKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C2ViewHelper.LJII(null) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            AppBarLayout appBarLayout2 = this.e;
            if (appBarLayout2 != null) {
                appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1BGm
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout3, int i3) {
                        int height;
                        C2HeaderVM c2HeaderVMLJJIIJZLJL4 = this.a.LJJIIJZLJL();
                        if (c2HeaderVMLJJIIJZLJL4 != null) {
                            c2HeaderVMLJJIIJZLJL4.a.setValue(Integer.valueOf(Math.abs(i3)));
                        }
                        C2TopSearchBarComponent c2TopSearchBarComponent = this.a;
                        if (c2TopSearchBarComponent.y < 0) {
                            AppBarLayout appBarLayout4 = c2TopSearchBarComponent.e;
                            if (appBarLayout4 != null) {
                                height = appBarLayout4.getHeight();
                            } else {
                                height = -1;
                            }
                            c2TopSearchBarComponent.y = height;
                        }
                        float fAbs = Math.abs(i3);
                        float f = fAbs / r1.y;
                        View view6 = this.a.f;
                        if (view6 != null) {
                            view6.setAlpha(1 - f);
                        }
                        C2TopSearchBarComponent c2TopSearchBarComponent2 = this.a;
                        if (f >= c2TopSearchBarComponent2.z) {
                            View view7 = c2TopSearchBarComponent2.h;
                            if (view7 != null) {
                                view7.setVisibility(0);
                            }
                            C2TopSearchBarComponent c2TopSearchBarComponent3 = this.a;
                            View view8 = c2TopSearchBarComponent3.i;
                            if (view8 != null) {
                                float f2 = c2TopSearchBarComponent3.z;
                                view8.setAlpha((f - f2) / (1 - f2));
                                return;
                            }
                            return;
                        }
                        View view9 = c2TopSearchBarComponent2.h;
                        if (view9 == null) {
                            return;
                        }
                        view9.setVisibility(8);
                    }
                });
            }
            View view6 = this.i;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS37S0200000_24(this, view6, 14));
            }
            View view7 = this.h;
            if (view7 != null) {
                view7.setVisibility(8);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        int i3 = -1;
        if (((Number) C489701oi.LIZIZ(LJIILIIL().getScene().getValue(), Integer.class, "c2_feed_ui_refine_adjustment_divider", 0)).intValue() == 1) {
            RelativeLayout relativeLayout = new RelativeLayout(LJIILIIL().getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
            View view8 = new View(LJIILIIL().getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            Context context2 = LJIILIIL().getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                view8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060630));
            }
            relativeLayout.addView(view8);
            AppBarLayout appBarLayout3 = this.e;
            if (appBarLayout3 != null) {
                appBarLayout3.addView(relativeLayout);
            }
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            i3 = C951460al3.LIZ[fontMode.ordinal()];
        }
        if (i3 != 1) {
            if (i3 != 2) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                i = 18;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                i = 20;
            }
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            i = 22;
        }
        SmartImageView smartImageView3 = this.l;
        if (smartImageView3 != null) {
            ViewGroup.LayoutParams layoutParams3 = smartImageView3.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = iRoundToInt;
                layoutParams3.height = iRoundToInt;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        DuxTextView duxTextView4 = this.k;
        if (duxTextView4 != null) {
            duxTextView4.setTextSize(1, i);
        }
        DuxTextView duxTextView5 = this.k;
        if (duxTextView5 != null) {
            duxTextView5.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DuxImageView duxImageView4 = this.n;
        if (duxImageView4 != null) {
            ViewGroup.LayoutParams layoutParams4 = duxImageView4.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.width = iRoundToInt2;
                layoutParams4.height = iRoundToInt2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView4, layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}
