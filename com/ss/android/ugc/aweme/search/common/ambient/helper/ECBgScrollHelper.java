package com.ss.android.ugc.aweme.search.common.ambient.helper;

import X.AbstractC1174490gYm;
import X.C1174470gYk;
import X.C1174480gYl;
import X.C1174520gYp;
import X.C1174540gYr;
import X.C1174580gYv;
import X.C1214150hak;
import X.C219100mA;
import X.C938603ev;
import X.InterfaceC1174500gYn;
import X.InterfaceC1174560gYt;
import X.InterfaceC1175240gZz;
import X.InterfaceC1177850geC;
import X.InterfaceC1181990gks;
import X.ViewTreeObserverOnScrollChangedListenerC1174600gYx;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.absettings.ECAmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.search.common.ambient.property.ECPropertyManager;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECBgScrollHelper extends AbstractC1174490gYm<Object> {
    public static final /* synthetic */ int z = 0;
    public SearchBackgroundConfig f;
    public int i;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1181990gks f12042m;
    public C1174540gYr p;
    public C1174540gYr q;
    public int s;
    public int u;
    public final Map<String, SearchBackgroundConfig> g = new LinkedHashMap();
    public final Map<String, InterfaceC1174560gYt> h = new LinkedHashMap();
    public final Map<String, Integer> j = new LinkedHashMap();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(661));
    public final Set<InterfaceC1177850geC> n = new LinkedHashSet();
    public final Map<String, Set<InterfaceC1177850geC>> o = new LinkedHashMap();
    public final Map<String, C1174540gYr> r = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public int f12043t = -1;
    public String v = "";
    public final ViewTreeObserverOnScrollChangedListenerC1174600gYx w = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0gYx
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            this.a.Zk1();
        }
    };
    public final C1174480gYl x = new InterfaceC1174500gYn() { // from class: X.0gYl
        @Override // X.InterfaceC1174500gYn
        public final void LIZ(float f) {
            SearchBackgroundConfig regressionConfig;
            this.LIZ.Zk1();
            InterfaceC1174560gYt interfaceC1174560gYt = this.LIZ.d;
            if ((interfaceC1174560gYt == null || !interfaceC1174560gYt.oF()) && this.LIZ.el1()) {
                ECBgScrollHelper eCBgScrollHelper = this.LIZ;
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = null;
                if (eCBgScrollHelper.u - f <= 0.0f) {
                    if (eCBgScrollHelper.i == 1) {
                        return;
                    }
                    SearchBackgroundConfig searchBackgroundConfig = eCBgScrollHelper.f;
                    if (searchBackgroundConfig != null && (regressionConfig = searchBackgroundConfig.getRegressionConfig()) != null) {
                        searchHeaderBackgroundConfig = regressionConfig.getSearchHeaderBackgroundConfig();
                    }
                    eCBgScrollHelper.hl1(searchHeaderBackgroundConfig);
                    this.LIZ.i = 1;
                    return;
                }
                SearchBackgroundConfig searchBackgroundConfig2 = eCBgScrollHelper.f;
                if (searchBackgroundConfig2 != null) {
                    searchHeaderBackgroundConfig = searchBackgroundConfig2.getSearchHeaderBackgroundConfig();
                }
                eCBgScrollHelper.hl1(searchHeaderBackgroundConfig);
                this.LIZ.i = 2;
            }
        }
    };
    public final C1174470gYk y = new C1174470gYk(this);

    @Override // X.AbstractC1174490gYm
    public final InterfaceC1174500gYn Yk1() {
        return this.x;
    }

    public final C1174520gYp cl1() {
        return (C1174520gYp) this.l.getValue();
    }

    public final boolean el1() {
        SearchBackgroundConfig searchBackgroundConfig = this.f;
        if (searchBackgroundConfig != null && searchBackgroundConfig.getRegressionConfig() != null) {
            return true;
        }
        return false;
    }

    public final String dl1() {
        InterfaceC1175240gZz interfaceC1175240gZzLJII;
        Integer numLJJIJIIJIL;
        TabFeedModel tabFeedModelNc;
        InterfaceC1181990gks interfaceC1181990gks = this.f12042m;
        if (interfaceC1181990gks == null || (interfaceC1175240gZzLJII = interfaceC1181990gks.LJII()) == null || (numLJJIJIIJIL = interfaceC1175240gZzLJII.LJJIJIIJIL()) == null || (tabFeedModelNc = interfaceC1175240gZzLJII.Nc(numLJJIJIIJIL.intValue())) == null) {
            return null;
        }
        return tabFeedModelNc.tabType;
    }

    public final void il1() {
        int height;
        int height2;
        int height3;
        int height4;
        int iLIZ;
        FrameLayout frameLayout = cl1().LJFF;
        if (frameLayout != null) {
            height = frameLayout.getHeight();
        } else {
            height = 0;
        }
        View view = cl1().LJI;
        if (view != null) {
            height2 = view.getHeight();
        } else {
            height2 = 0;
        }
        ViewGroup viewGroup = cl1().LJIIIIZZ;
        if (viewGroup != null) {
            height3 = viewGroup.getHeight();
        } else {
            height3 = 0;
        }
        DmtTabLayout dmtTabLayout = cl1().LIZLLL;
        if (dmtTabLayout != null) {
            height4 = dmtTabLayout.getHeight();
        } else {
            height4 = 0;
        }
        ViewGroup viewGroup2 = cl1().LJ;
        if (viewGroup2 != null) {
            iLIZ = C1214150hak.LIZ(viewGroup2);
        } else {
            iLIZ = 0;
        }
        int i = height + height2 + height3 + height4 + iLIZ;
        if (this.s != i) {
            this.s = i;
            C1174540gYr c1174540gYr = this.p;
            if (c1174540gYr != null) {
                c1174540gYr.LJ(new ALambdaS910S0100000_26(this, 404), false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2  */
    @Override // X.AbstractC1174490gYm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1() {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper.Zk1():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0130, code lost:
    
        if ((r1 / r4) < 0.5f) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hl1(com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig r12) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper.hl1(com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig):void");
    }

    public final void al1(String str, C1174580gYv c1174580gYv) {
        Integer numValueOf;
        if (this.o.containsKey(str)) {
            Set set = (Set) ((LinkedHashMap) this.o).get(str);
            if (set != null) {
                set.add(c1174580gYv);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current result tabType = ");
            sb.append(str);
            sb.append(", viewSet size = ");
            if (set != null) {
                numValueOf = Integer.valueOf(set.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            Logger.d("ECAmbientOpt", StringBuilderCache.release(sb));
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(c1174580gYv);
        this.o.put(str, linkedHashSet);
    }

    public final WeakReference bl1(Context context, boolean z2) {
        SmartImageView smartImageView = new SmartImageView(context);
        if (z2) {
            GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(context.getResources()).build();
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadii(C938603ev.LIZ(12), C938603ev.LIZ(12), 0.0f, 0.0f);
            genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
            smartImageView.setHierarchy(genericDraweeHierarchyBuild);
        }
        C1174580gYv c1174580gYv = new C1174580gYv(smartImageView);
        if (Intrinsics.areEqual("header", "header")) {
            this.n.add(c1174580gYv);
        }
        return new WeakReference(c1174580gYv);
    }

    public final void gl1(int i, String tabType) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.e.clear();
        InterfaceC1174560gYt interfaceC1174560gYt = this.d;
        if (interfaceC1174560gYt != null) {
            interfaceC1174560gYt.Gg(this.e);
            interfaceC1174560gYt.Ye(this);
        }
        if (i == 11) {
            Set set = (Set) ((LinkedHashMap) this.o).get(tabType);
            if (set != null) {
                set.clear();
            }
            FrameLayout frameLayout = cl1().LIZIZ;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
        }
        this.s = 0;
        this.f12043t = 0;
        this.u = 0;
        if (C219100mA.LIZ && Intrinsics.areEqual(tabType, "goods") && (doubleBallSwipeRefreshLayout = cl1().LJIILLIIL) != null && (viewTreeObserver = doubleBallSwipeRefreshLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.w);
        }
        cl1().getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jl1(android.view.View r11, com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig r12) {
        /*
            r10 = this;
            X.0gYr r1 = r10.p
            r9 = 1
            r4 = 0
            if (r1 == 0) goto L12
            if (r12 == 0) goto Ldf
            r11.getContext()
            com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig r0 = r12.getBackgroundColorConfigLight()
        Lf:
            r1.LIZIZ(r0, r9)
        L12:
            X.0gYr r6 = r10.p
            r3 = 0
            if (r6 == 0) goto L88
            if (r12 == 0) goto Ld3
            r11.getContext()
            com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig r2 = r12.getBackgroundGradientConfigLight()
            if (r2 == 0) goto Ld3
            int r0 = r2.getGradientLayoutType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r8 = 3
            int[] r1 = new int[r8]
            java.lang.String r0 = r2.getStartColor()
            int r0 = X.C1174550gYs.LIZJ(r0)
            r1[r3] = r0
            java.lang.String r0 = r2.getCenterColor()
            int r0 = X.C1174550gYs.LIZJ(r0)
            r1[r9] = r0
            java.lang.String r0 = r2.getEndColor()
            int r0 = X.C1174550gYs.LIZJ(r0)
            r7 = 2
            r1[r7] = r0
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            if (r5 == 0) goto Ld0
            int r0 = r5.intValue()
            if (r0 != 0) goto Lb5
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
        L58:
            r2.<init>(r0, r1)
            r0 = 12
            float r1 = X.C938603ev.LIZ(r0)
            r0 = 8
            float[] r5 = new float[r0]
            r5[r3] = r1
            r5[r9] = r1
            r5[r7] = r1
            r5[r8] = r1
            r0 = 4
            r1 = 0
            r5[r0] = r1
            r0 = 5
            r5[r0] = r1
            r0 = 6
            r5[r0] = r1
            r0 = 7
            r5[r0] = r1
            r2.setCornerRadii(r5)
            java.lang.ref.WeakReference<X.0gYv> r0 = r6.LIZJ
            android.view.View r0 = X.C1174540gYr.LIZLLL(r0)
            if (r0 == 0) goto L88
            r0.setBackground(r2)
        L88:
            if (r12 == 0) goto Lb3
            r11.getContext()
            com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig r1 = r12.getBackgroundImageConfigLight()
        L91:
            java.lang.String r0 = r10.v
            if (r1 == 0) goto L99
            java.lang.String r4 = r1.getImageUrl()
        L99:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto Lb2
            X.0gYr r0 = r10.p
            if (r0 == 0) goto La6
            r0.LIZJ(r1, r3)
        La6:
            if (r1 == 0) goto Lb2
            java.lang.String r0 = r1.getImageUrl()
            if (r0 != 0) goto Lb0
            java.lang.String r0 = ""
        Lb0:
            r10.v = r0
        Lb2:
            return
        Lb3:
            r1 = r4
            goto L91
        Lb5:
            int r0 = r5.intValue()
            if (r0 != r9) goto Lbe
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP
            goto L58
        Lbe:
            int r0 = r5.intValue()
            if (r0 != r7) goto Lc7
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TL_BR
            goto L58
        Lc7:
            int r0 = r5.intValue()
            if (r0 != r8) goto Ld0
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TR_BL
            goto L58
        Ld0:
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            goto L58
        Ld3:
            java.lang.ref.WeakReference<X.0gYv> r0 = r6.LIZJ
            android.view.View r0 = X.C1174540gYr.LIZLLL(r0)
            if (r0 == 0) goto L88
            r0.setBackground(r4)
            goto L88
        Ldf:
            r0 = r4
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper.jl1(android.view.View, com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig):void");
    }

    public final void fl1(FragmentActivity context, String tabType, int i) {
        ECBgScrollHelper eCBgScrollHelper;
        C1174470gYk c1174470gYk;
        FrameLayout frameLayout;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        ViewTreeObserver viewTreeObserver;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        BackgroundColorConfig backgroundColorConfigLight;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        int height;
        int height2;
        int height3;
        int height4;
        int iLIZ;
        FrameLayout frameLayout2;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
        DmtTabLayout dmtTabLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        ECPropertyManager eCPropertyManager = this.a;
        if (eCPropertyManager != null) {
            eCPropertyManager.b = this;
        }
        InterfaceC1174560gYt interfaceC1174560gYt = this.d;
        if (interfaceC1174560gYt != null) {
            interfaceC1174560gYt.ng(this);
        }
        SearchBackgroundConfig searchBackgroundConfig = this.f;
        if (searchBackgroundConfig != null) {
            BackgroundImageConfig backgroundImageConfigLight = null;
            if (searchBackgroundConfig.getSearchHeaderBackgroundConfig() != null && cl1().LIZ != null) {
                FrameLayout frameLayout3 = cl1().LJFF;
                if (frameLayout3 != null) {
                    height = frameLayout3.getHeight();
                } else {
                    height = 0;
                }
                View view = cl1().LJI;
                if (view != null) {
                    height2 = view.getHeight();
                } else {
                    height2 = 0;
                }
                ViewGroup viewGroup = cl1().LJIIIIZZ;
                if (viewGroup != null) {
                    height3 = viewGroup.getHeight();
                } else {
                    height3 = 0;
                }
                DmtTabLayout dmtTabLayout2 = cl1().LIZLLL;
                if (dmtTabLayout2 != null && dmtTabLayout2.getVisibility() == 0 && (dmtTabLayout = cl1().LIZLLL) != null) {
                    height4 = dmtTabLayout.getHeight();
                } else {
                    height4 = 0;
                }
                ViewGroup viewGroup2 = cl1().LJ;
                if (viewGroup2 != null) {
                    iLIZ = C1214150hak.LIZ(viewGroup2);
                } else {
                    iLIZ = 0;
                }
                this.s = height + height2 + height3 + height4 + iLIZ;
                FrameLayout frameLayout4 = cl1().LIZ;
                if ((frameLayout4 == null || frameLayout4.getChildCount() <= 0) && (frameLayout2 = cl1().LIZ) != null) {
                    Context context2 = frameLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C1174540gYr c1174540gYr = new C1174540gYr(context2, frameLayout2);
                    Context context3 = frameLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    c1174540gYr.LIZIZ = bl1(context3, false);
                    Context context4 = frameLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    c1174540gYr.LIZJ = bl1(context4, false);
                    Context context5 = frameLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    c1174540gYr.LIZLLL = bl1(context5, true);
                    this.p = c1174540gYr;
                    c1174540gYr.LIZ();
                }
                FrameLayout frameLayout5 = cl1().LIZ;
                if (frameLayout5 != null) {
                    C1174540gYr c1174540gYr2 = this.p;
                    if (c1174540gYr2 != null) {
                        c1174540gYr2.LJ(new ALambdaS910S0100000_26(this, 403), false);
                    }
                    SearchBackgroundConfig searchBackgroundConfig2 = this.f;
                    if (searchBackgroundConfig2 != null) {
                        searchHeaderBackgroundConfig = searchBackgroundConfig2.getSearchHeaderBackgroundConfig();
                    } else {
                        searchHeaderBackgroundConfig = null;
                    }
                    jl1(frameLayout5, searchHeaderBackgroundConfig);
                }
            }
            SearchBackgroundConfig searchBackgroundConfig3 = this.f;
            if (searchBackgroundConfig3 != null && searchBackgroundConfig3.getSearchResultBackgroundConfig() != null) {
                FrameLayout frameLayout6 = cl1().LIZIZ;
                if ((frameLayout6 == null || frameLayout6.getChildCount() <= 0) && (frameLayout = cl1().LIZIZ) != null) {
                    Context context6 = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    C1174540gYr c1174540gYr3 = new C1174540gYr(context6, frameLayout);
                    C1174580gYv c1174580gYv = new C1174580gYv(new SmartImageView(frameLayout.getContext()));
                    al1(tabType, c1174580gYv);
                    c1174540gYr3.LIZIZ = new WeakReference<>(c1174580gYv);
                    LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
                    linearLayout.setOrientation(1);
                    C1174580gYv c1174580gYv2 = new C1174580gYv(linearLayout);
                    al1(tabType, c1174580gYv2);
                    c1174540gYr3.LIZJ = new WeakReference<>(c1174580gYv2);
                    SmartImageView smartImageView = new SmartImageView(frameLayout.getContext());
                    if (((Boolean) ECAmbientResultBackgroundImageScale.LIZ.getValue()).booleanValue()) {
                        smartImageView.setId(R.id.g2w);
                        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper.bindResult()");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -2));
                    }
                    C1174580gYv c1174580gYv3 = new C1174580gYv(smartImageView);
                    al1(tabType, c1174580gYv3);
                    c1174540gYr3.LIZLLL = new WeakReference<>(c1174580gYv3);
                    this.q = c1174540gYr3;
                    c1174540gYr3.LIZ();
                    this.r.put(tabType, this.q);
                }
                final FrameLayout frameLayout7 = cl1().LIZIZ;
                if (frameLayout7 != null) {
                    C1174580gYv c1174580gYv4 = new C1174580gYv(frameLayout7) { // from class: X.0gYw
                        public final View LJ;
                        public float LJFF;

                        @Override // X.C1174580gYv
                        public final float LIZIZ() {
                            return this.LJFF;
                        }

                        @Override // X.C1174580gYv, X.InterfaceC1177850geC
                        public final View getTargetView() {
                            return this.LJ;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(frameLayout7);
                            Intrinsics.checkNotNullParameter(frameLayout7, "targetView");
                            this.LJ = frameLayout7;
                        }

                        @Override // X.C1174580gYv, X.InterfaceC1177850geC
                        public final void LIZ(float f) {
                            this.LJ.setTranslationY((this.LIZIZ * this.LIZLLL) + f + 0.0f);
                            this.LJFF = f;
                        }
                    };
                    this.e.add(c1174580gYv4);
                    InterfaceC1174560gYt interfaceC1174560gYt2 = this.d;
                    if (interfaceC1174560gYt2 != null) {
                        interfaceC1174560gYt2.x6(c1174580gYv4);
                    }
                    C1174540gYr c1174540gYr4 = this.q;
                    if (c1174540gYr4 != null) {
                        SearchBackgroundConfig searchBackgroundConfig4 = this.f;
                        if (searchBackgroundConfig4 != null && (searchResultBackgroundConfig2 = searchBackgroundConfig4.getSearchResultBackgroundConfig()) != null) {
                            frameLayout7.getContext();
                            backgroundColorConfigLight = searchResultBackgroundConfig2.getBackgroundColorConfigLight();
                        } else {
                            backgroundColorConfigLight = null;
                        }
                        c1174540gYr4.LIZIZ(backgroundColorConfigLight, false);
                    }
                    C1174540gYr c1174540gYr5 = this.q;
                    if (c1174540gYr5 != null) {
                        SearchBackgroundConfig searchBackgroundConfig5 = this.f;
                        if (searchBackgroundConfig5 != null && (searchResultBackgroundConfig = searchBackgroundConfig5.getSearchResultBackgroundConfig()) != null) {
                            frameLayout7.getContext();
                            backgroundImageConfigLight = searchResultBackgroundConfig.getBackgroundImageConfigLight();
                        }
                        c1174540gYr5.LIZJ(backgroundImageConfigLight, true);
                    }
                }
                if (C219100mA.LIZ && Intrinsics.areEqual(tabType, "goods") && (doubleBallSwipeRefreshLayout = cl1().LJIILLIIL) != null && (viewTreeObserver = doubleBallSwipeRefreshLayout.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, this.w);
                }
            }
            C1174520gYp c1174520gYpCl1 = cl1();
            boolean z2 = this.k;
            c1174520gYpCl1.getClass();
            c1174520gYpCl1.LJIIJJI = z2;
            if (context instanceof ECSearchActivity) {
                c1174520gYpCl1.LJIILJJIL = true;
            }
            c1174520gYpCl1.LJIIL = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618a4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618a7)});
            c1174520gYpCl1.LJIILIIL = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618a3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618a6)});
        }
        ECPropertyManager eCPropertyManager2 = this.a;
        if (eCPropertyManager2 != null && (eCBgScrollHelper = eCPropertyManager2.b) != null && (c1174470gYk = eCBgScrollHelper.y) != null) {
            c1174470gYk.LIZ(8, Integer.valueOf(i));
        }
        Zk1();
    }
}
