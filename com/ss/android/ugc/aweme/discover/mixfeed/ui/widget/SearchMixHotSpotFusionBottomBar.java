package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C0XNL;
import X.C0Z14;
import X.C0ZHL;
import X.C1215740hdJ;
import X.C14H2;
import X.C1FKX;
import X.C1HIT;
import X.C874120YAt;
import X.C900590ZEo;
import X.InterfaceC1992507kW;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import X.InterpolatorC300840Bjz;
import Y.ACListenerS63S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotFusionBottomBar;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.discover.presenter.viewmodel.SearchHotSpotPublishViewModel;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class SearchMixHotSpotFusionBottomBar extends C1FKX {
    public final C0ZHL e;
    public View f;
    public DuxButton g;
    public Map<String, String> h;
    public String i;
    public final String j;
    public BottomBarConfig k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9444m;
    public final int n;
    public final ACListenerS63S0100000_26 o;
    public final Lazy p;

    public final Map<String, String> getSearchParams() {
        return this.h;
    }

    private final C0Z14 getSearchResultViewModel() {
        return (C0Z14) this.p.getValue();
    }

    public final void setSearchParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.h = map;
    }

    @Override // X.C1FKX
    public final boolean LIZJ(BottomBarConfig bottomBarConfig) {
        ButtonInfo buttonInfo;
        if (bottomBarConfig != null && (buttonInfo = bottomBarConfig.getButtonInfo()) != null) {
            return buttonInfo.isShow();
        }
        return false;
    }

    @Override // X.C1FKX
    public final void LIZIZ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d316c, this, true);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b44);
        this.g = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ci__res_0x7f0a14f9);
    }

    @Override // X.C1FKX, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.SearchMixHotSpotFusionBottomBar", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_SearchMixHotSpotFusionBottomBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixHotSpotFusionBottomBar(C0ZHL moduleContext) {
        super(moduleContext.LIZ);
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.e = moduleContext;
        this.h = new LinkedHashMap();
        this.i = "";
        String string = getContext().getString(R.string.__res_0x7f1178f4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.j = string;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        this.f9444m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06185b);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06185c);
        this.o = new ACListenerS63S0100000_26(this, 8);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 224));
    }

    @Override // X.C1FKX
    public final void LIZLLL(boolean z) {
        if (z) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
            BottomBarConfig bottomBarConfig = this.k;
            String hotspotSentence = null;
            SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(null);
            searchResultShowMobEvent.LJJIJIIJI("general_search");
            searchResultShowMobEvent.LJJLIIIJ(C1215740hdJ.LIZ());
            searchResultShowMobEvent.LJJLL(C1215740hdJ.LIZ());
            searchResultShowMobEvent.LJJZ(C1215740hdJ.LIZIZ());
            if (bottomBarConfig != null) {
                hotspotSentence = bottomBarConfig.getHotspotSentence();
            }
            searchResultShowMobEvent.LJ("trending_topic_connect_words", hotspotSentence, InterfaceC1992507kW.LIZ);
            searchResultShowMobEvent.post();
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1HIR] */
    @Override // X.C1FKX
    public final void LIZ(BottomBarConfig bottomBarConfig) {
        ButtonInfo buttonInfo;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        String buttonCopyWriting;
        String buttonCopyWriting2;
        this.k = bottomBarConfig;
        Object obj = null;
        if (bottomBarConfig != null) {
            buttonInfo = bottomBarConfig.getButtonInfo();
        } else {
            buttonInfo = null;
        }
        boolean zIsShow = false;
        if (buttonInfo == null) {
            LIZLLL(false);
            return;
        }
        ButtonInfo buttonInfo2 = bottomBarConfig.getButtonInfo();
        if (buttonInfo2 != null) {
            zIsShow = buttonInfo2.isShow();
        }
        LIZLLL(zIsShow);
        if (zIsShow) {
            ButtonInfo buttonInfo3 = bottomBarConfig.getButtonInfo();
            if (buttonInfo3 != null) {
                buttonCopyWriting = buttonInfo3.getButtonCopyWriting();
            } else {
                buttonCopyWriting = null;
            }
            if (C14H2.LIZIZ(buttonCopyWriting)) {
                buttonCopyWriting2 = this.j;
            } else {
                ButtonInfo buttonInfo4 = bottomBarConfig.getButtonInfo();
                if (buttonInfo4 == null || (buttonCopyWriting2 = buttonInfo4.getButtonCopyWriting()) == null) {
                    buttonCopyWriting2 = "";
                }
            }
            this.i = buttonCopyWriting2;
            SearchHotSpotPublishViewModel searchHotSpotPublishViewModel = getSearchHotSpotPublishViewModel();
            if (searchHotSpotPublishViewModel != null) {
                searchHotSpotPublishViewModel.a = true;
            }
            DuxButton duxButton = this.g;
            if (duxButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, this.o);
            }
            DuxButton duxButton2 = this.g;
            if (duxButton2 != null) {
                duxButton2.setText(this.i);
            }
            ButtonInfo buttonInfo5 = bottomBarConfig.getButtonInfo();
            if (buttonInfo5 != null) {
                int buttonBgType = buttonInfo5.getButtonBgType();
                if (buttonBgType != 1) {
                    if (buttonBgType != 2) {
                        if (buttonBgType != 3) {
                            DuxButton duxButton3 = this.g;
                            if (duxButton3 != null) {
                                duxButton3.setBackgroundResource(R.drawable.__res_0x7f085550);
                            }
                            DuxButton duxButton4 = this.g;
                            if (duxButton4 != null) {
                                duxButton4.setTextColor(this.l);
                            }
                            DuxButton duxButton5 = this.g;
                            if (duxButton5 != null) {
                                duxButton5.setIcon(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0855ad));
                            }
                        } else {
                            DuxButton duxButton6 = this.g;
                            if (duxButton6 != null) {
                                duxButton6.setBackgroundResource(R.drawable.__res_0x7f08554f);
                            }
                            DuxButton duxButton7 = this.g;
                            if (duxButton7 != null) {
                                duxButton7.setTextColor(this.n);
                            }
                            DuxButton duxButton8 = this.g;
                            if (duxButton8 != null) {
                                duxButton8.setIcon(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0855af));
                            }
                        }
                    } else {
                        DuxButton duxButton9 = this.g;
                        if (duxButton9 != null) {
                            duxButton9.setBackgroundResource(R.drawable.__res_0x7f08554e);
                        }
                        DuxButton duxButton10 = this.g;
                        if (duxButton10 != null) {
                            duxButton10.setTextColor(this.f9444m);
                        }
                        DuxButton duxButton11 = this.g;
                        if (duxButton11 != null) {
                            duxButton11.setIcon(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0855ae));
                        }
                    }
                } else {
                    DuxButton duxButton12 = this.g;
                    if (duxButton12 != null) {
                        duxButton12.setBackgroundResource(R.drawable.__res_0x7f085550);
                    }
                    DuxButton duxButton13 = this.g;
                    if (duxButton13 != null) {
                        duxButton13.setTextColor(this.l);
                    }
                    DuxButton duxButton14 = this.g;
                    if (duxButton14 != null) {
                        duxButton14.setIcon(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0855ad));
                    }
                }
            }
        }
        C0ZHL c0zhl = this.e;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                final ?? r0 = new C1HIT() { // from class: X.1HIR
                    @Override // X.C1HIT
                    public final void hide() {
                        ButtonInfo buttonInfo6;
                        SearchMixHotSpotFusionBottomBar searchMixHotSpotFusionBottomBar = this.LIZ;
                        BottomBarConfig bottomBarConfig2 = searchMixHotSpotFusionBottomBar.k;
                        if (bottomBarConfig2 != null && (buttonInfo6 = bottomBarConfig2.getButtonInfo()) != null && buttonInfo6.getInteractionStyle() == 1) {
                            searchMixHotSpotFusionBottomBar.LJ(1.0f, 0.0f, new ALambdaS882S0100000_51(searchMixHotSpotFusionBottomBar, 223));
                        }
                    }

                    @Override // X.C1HIT
                    public final void show() {
                        ButtonInfo buttonInfo6;
                        SearchMixHotSpotFusionBottomBar searchMixHotSpotFusionBottomBar = this.LIZ;
                        BottomBarConfig bottomBarConfig2 = searchMixHotSpotFusionBottomBar.k;
                        if (bottomBarConfig2 != null && (buttonInfo6 = bottomBarConfig2.getButtonInfo()) != null && buttonInfo6.getInteractionStyle() == 1) {
                            searchMixHotSpotFusionBottomBar.LJ(0.0f, 1.0f, new ALambdaS882S0100000_51(searchMixHotSpotFusionBottomBar, 225));
                        }
                    }
                };
                interfaceC884120YfXLJJLIIIJJIZ.LJIIIIZZ(new C900590ZEo(r0) { // from class: X.1HIS
                    public final C1HIT b;
                    public int d;
                    public final float c = C850710XIs.LIZIZ(132);
                    public boolean e = true;

                    {
                        this.b = r0;
                    }

                    @Override // X.C900590ZEo, X.C0ZFA
                    public final void LIZIZ(int i, int i2) {
                        int i3 = this.d + i2;
                        this.d = i3;
                        float f = i3;
                        float f2 = this.c;
                        if (f >= f2 && this.e) {
                            this.e = false;
                            C1HIT c1hit = this.b;
                            if (c1hit != null) {
                                c1hit.hide();
                                return;
                            }
                            return;
                        }
                        if (f > f2 || this.e) {
                            return;
                        }
                        this.e = true;
                        C1HIT c1hit2 = this.b;
                        if (c1hit2 == null) {
                            return;
                        }
                        c1hit2.show();
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b7 A[Catch: all -> 0x01cf, TryCatch #5 {all -> 0x01cf, blocks: (B:117:0x01b1, B:119:0x01b7, B:121:0x01bd, B:124:0x01c4), top: B:155:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1344930kzg LJFF(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType r16) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotFusionBottomBar.LJFF(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType):X.0kzg");
    }

    public final void LJ(float f, float f2, final Function0<Unit> function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", f, f2);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.46f, 0.0f, 0.18f, 1.0f));
        objectAnimatorOfFloat.setDuration(460L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03an
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                function0.invoke();
            }
        });
        objectAnimatorOfFloat.start();
    }
}
