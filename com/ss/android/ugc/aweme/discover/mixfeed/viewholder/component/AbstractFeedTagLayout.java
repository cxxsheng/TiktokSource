package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component;

import X.C1192970h2a;
import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.PoiWeakStyleAnchorMobFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public abstract class AbstractFeedTagLayout {
    public static final int LJIIJ;
    public static final int LJIIJJI;
    public static final int LJIIL;
    public static final int LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final View LIZ;
    public Aweme LIZIZ;
    public ItemMobParam LIZJ;
    public DmtTextView LIZLLL;
    public SmartImageView LJ;
    public View LJFF;
    public final ACListenerS40S0100000_2 LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public ViewGroup LJIIIZ;

    public abstract void LIZIZ(Aweme aweme);

    public abstract void LIZJ();

    public abstract void LIZLLL();

    public abstract boolean LJ(Aweme aweme);

    public void LJFF() {
    }

    public void LJI() {
    }

    public void LJII() {
        LJFF();
    }

    public final void LJIIJ() {
        this.LIZIZ = null;
        View view = this.LJFF;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LJIIIIZZ() {
        View view;
        ViewGroup viewGroup;
        View view2 = this.LJFF;
        if (view2 != null && ViewExtensionsKt.isVisibile(view2)) {
            if ((!((Boolean) PoiWeakStyleAnchorMobFix.LIZ.getValue()).booleanValue() || ((viewGroup = this.LJIIIZ) != null && viewGroup.getVisibility() == 0)) && (view = this.LJFF) != null) {
                C1192970h2a.LIZ(view, new Runnable() { // from class: X.0Y1m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Aweme aweme;
                        ViewGroup viewGroup2;
                        View view3;
                        if (!((Boolean) PoiWeakStyleAnchorMobFix.LIZ.getValue()).booleanValue() || (((viewGroup2 = this.a.LJIIIZ) != null && viewGroup2.getVisibility() == 0) || ((view3 = this.a.LJFF) != null && ViewExtensionsKt.isVisibile(view3)))) {
                            AbstractFeedTagLayout abstractFeedTagLayout = this.a;
                            if (abstractFeedTagLayout.LJII && (aweme = abstractFeedTagLayout.LIZIZ) != null && abstractFeedTagLayout.LJ(aweme)) {
                                abstractFeedTagLayout.LJI();
                            }
                            this.a.LJII = false;
                        }
                    }
                });
            }
        }
    }

    public final void LJIIIZ() {
        ViewGroup viewGroup;
        View view = this.LJFF;
        if (view != null && ViewExtensionsKt.isVisibile(view)) {
            if (!((Boolean) PoiWeakStyleAnchorMobFix.LIZ.getValue()).booleanValue() || ((viewGroup = this.LJIIIZ) != null && viewGroup.getVisibility() == 0)) {
                this.LJII = true;
            }
        }
    }

    static {
        float f = 8;
        LJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public AbstractFeedTagLayout(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LJI = new ACListenerS40S0100000_2(this, 1865);
        this.LJII = true;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 458));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.search.mob.ItemMobParam r11, android.view.ViewGroup r12) {
        /*
            r9 = this;
            r9.LIZIZ = r10
            r9.LIZJ = r11
            if (r10 == 0) goto La1
            android.view.ViewGroup r0 = r9.LJIIIZ
            r2 = 0
            if (r0 != 0) goto L25
            r3 = 2131099677(0x7f06001d, float:1.7811714E38)
            if (r12 == 0) goto La2
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment.LIZ()
            if (r0 == 0) goto L23
            android.view.View r0 = r9.LIZ
            android.content.Context r0 = r0.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r3)
            r12.setBackgroundColor(r0)
        L23:
            r9.LJIIIZ = r12
        L25:
            com.bytedance.lighten.loader.SmartImageView r0 = r9.LJ
            if (r0 == 0) goto L2d
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r9.LIZLLL
            if (r0 != 0) goto L7f
        L2d:
            android.view.ViewGroup r1 = r9.LJIIIZ
            if (r1 == 0) goto L7f
            kotlin.Lazy r0 = r9.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
            kotlin.Lazy r0 = r9.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            r1.addView(r0)
            r0 = 2131363982(0x7f0a088e, float:1.8347788E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r9.LJFF = r0
            r0 = 2131363980(0x7f0a088c, float:1.8347784E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            r9.LJ = r0
            r0 = 2131364034(0x7f0a08c2, float:1.8347894E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            r9.LIZLLL = r0
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment.LIZ()
            if (r0 == 0) goto L7f
            com.bytedance.lighten.loader.SmartImageView r3 = r9.LJ
            if (r3 == 0) goto L78
            r4 = 4
            r5 = 1
            r6 = 1
            r7 = 1
            r8 = 1
            X.C0YN2.LJIIJ(r3, r4, r5, r6, r7, r8)
        L78:
            android.view.View r0 = r9.LJFF
            if (r0 == 0) goto L7f
            r0.setBackground(r2)
        L7f:
            r9.LIZIZ(r10)
            android.view.View r1 = r9.LJFF
            if (r1 == 0) goto L8b
            Y.ACListenerS40S0100000_2 r0 = r9.LJI
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L8b:
            android.view.View r1 = r9.LJFF
            if (r1 == 0) goto La1
            r0 = 0
            r1.setVisibility(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LIZIZ
            if (r0 == 0) goto La1
            android.view.View r1 = r9.LJFF
            X.0Y1n r0 = new X.0Y1n
            r0.<init>()
            X.C1192970h2a.LIZ(r1, r0)
        La1:
            return
        La2:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment.LIZ()
            if (r0 == 0) goto Lc5
            android.view.View r1 = r9.LIZ
            r0 = 2131412232(0x7f0ac508, float:1.844565E38)
            android.view.View r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r12 == 0) goto Lc0
            android.view.View r0 = r9.LIZ
            android.content.Context r0 = r0.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r3)
            r12.setBackgroundColor(r0)
        Lc0:
            android.view.ViewGroup r12 = (android.view.ViewGroup) r12
            if (r12 != 0) goto L23
            return
        Lc5:
            android.view.View r1 = r9.LIZ
            r0 = 2131404102(0x7f0aa546, float:1.8429161E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            if (r1 == 0) goto Le1
            r0 = 2131570917(0x7f0d30e5, float:1.8767502E38)
            r1.setLayoutResource(r0)
            android.view.View r12 = r1.inflate()
            boolean r0 = r12 instanceof android.view.ViewGroup
            if (r0 == 0) goto Le1
            goto Lc0
        Le1:
            r12 = r2
            goto Lc0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.search.mob.ItemMobParam, android.view.ViewGroup):void");
    }
}
