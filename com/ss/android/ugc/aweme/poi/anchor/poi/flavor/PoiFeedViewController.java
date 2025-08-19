package com.ss.android.ugc.aweme.poi.anchor.poi.flavor;

import X.AbstractC207701169g;
import X.AnonymousClass1688;
import X.AnonymousClass1689;
import X.C169X;
import X.C207699169e;
import X.C207700169f;
import X.C207702169h;
import X.C207715169u;
import X.C207719169y;
import X.C207720169z;
import X.InterfaceC1030230co6;
import Y.AComparatorS73S0000000_20;
import Y.AUListenerS7S0100001_42;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTagView;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedViewController;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiFeedViewController implements AnonymousClass1689<C207715169u>, AnchorIconInjectSupport {

    /* renamed from: m, reason: collision with root package name */
    public static final int f11663m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Activity a;
    public final ViewGroup b;
    public final PoiFeedAnchor c;
    public final PoiViewModel d;
    public final IEvent e;
    public final ViewGroup f;
    public final ViewGroup g;
    public final C207720169z h;
    public final C207702169h i;
    public int j;
    public final C207699169e k;
    public final C207700169f l;

    @Override // X.AnonymousClass1689
    public final void reset() {
        reset();
        LIZ();
        this.k.LIZ();
        this.i.reset();
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport
    public final void setAnchorIconInjector(InterfaceC1030230co6 interfaceC1030230co6) {
        this.h.s = interfaceC1030230co6;
    }

    @Override // X.AnonymousClass1689
    public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
        C207715169u state = (C207715169u) anonymousClass1688;
        Intrinsics.checkNotNullParameter(state, "state");
        LIZIZ(state);
        this.k.LIZIZ(state.LIZIZ);
        LIZIZ(state.LIZ);
        this.i.LIZIZ(state);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.169z] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.169f] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0hnz] */
    public PoiFeedViewController(Activity activity, final ViewGroup origin, final ViewGroup viewGroup, PoiFeedAnchor anchor, PoiViewModel vm, IEvent et) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = activity;
        this.b = origin;
        this.c = anchor;
        this.d = vm;
        this.e = et;
        new Paint().setTextSize(f11663m);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i = C207719169y.u;
        this.h = new C207719169y(origin) { // from class: X.169z
            public final C16A0 B;

            @Override // X.C207719169y
            public final C16A1 LIZJ() {
                return this.B;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.16A0] */
            {
                super(origin);
                Intrinsics.checkNotNullParameter(origin, "parent");
                this.B = new C16A1(origin) { // from class: X.16A0
                    @Override // X.C16A1
                    public final View LIZ() {
                        return this.i;
                    }

                    @Override // X.C16A1
                    public final SmartImageView LIZJ() {
                        return this.k;
                    }

                    @Override // X.C16A1
                    public final DmtTextView LIZLLL() {
                        return this.l;
                    }

                    @Override // X.C16A1
                    public final void LJFF(String str, UrlModel urlModel, C1013310cMo c1013310cMo) {
                        if (c1013310cMo == null) {
                            super.LJFF(str, urlModel, c1013310cMo);
                            return;
                        }
                        if (str == null) {
                            return;
                        }
                        C207720169z c207720169z = this;
                        DmtTextView dmtTextView = c207720169z.l;
                        SmartImageView smartImageView = c207720169z.k;
                        if (smartImageView instanceof View) {
                            smartImageView.setVisibility(8);
                        }
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060096));
                        C1214150hak.LJI(dmtTextView, UnitUtils.sp2px(4.0d));
                        C1214150hak.LJIIIIZZ(dmtTextView, 0);
                        float fLIZ = 11.0f;
                        if (FeedUiOptAB.LIZJ()) {
                            fLIZ = FeedUiOptAB.LIZ(11.0f);
                        }
                        dmtTextView.setTextSize(2, fLIZ);
                        int iLJ = c1013310cMo.LJ();
                        if (urlModel != null && iLJ == 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((char) 183);
                            sb.append(str);
                            C16A8.LIZJ(null, dmtTextView, StringBuilderCache.release(sb));
                        } else {
                            C16A8.LIZJ(null, dmtTextView, str);
                        }
                        ImageView imageView = this.i;
                        if (urlModel == null) {
                            imageView.setVisibility(dmtTextView.getVisibility());
                        } else {
                            imageView.setVisibility(8);
                        }
                    }
                };
            }

            @Override // X.C207719169y
            public final void LJI(C207715169u state) {
                Typeface typefaceDefaultFromStyle;
                Intrinsics.checkNotNullParameter(state, "state");
                C1013310cMo c1013310cMo = state.LJIIJJI;
                if (c1013310cMo == null) {
                    super.LJI(state);
                    return;
                }
                int iLIZJ = c1013310cMo.LIZJ();
                int iLJIIIZ = state.LJIIJJI.LJIIIZ();
                ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    Lazy lazy = UtilsKt.LIZ;
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(iLJIIIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.b);
                arrayList.add(this.h);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    TextView textView = (TextView) it.next();
                    if (textView != null) {
                        if (iLIZJ == 1) {
                            typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                        } else {
                            typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                        }
                        textView.setTypeface(typefaceDefaultFromStyle);
                        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = -2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                        }
                    }
                }
            }

            @Override // X.C207719169y
            public final void LJIIJ(C207715169u state) {
                UrlModel urlModel;
                InterfaceC1030230co6 interfaceC1030230co6;
                List<String> urlList;
                UrlModel urlModelLIZ;
                List<String> urlList2;
                Intrinsics.checkNotNullParameter(state, "state");
                C1013310cMo c1013310cMo = state.LJIIJJI;
                if (c1013310cMo == null) {
                    super.LJIIJ(state);
                    return;
                }
                String strLJI = c1013310cMo.LJI();
                if (strLJI == null) {
                    UrlModel urlModel2 = state.LJIIJ;
                    if (urlModel2 != null && (urlList2 = urlModel2.getUrlList()) != null) {
                        strLJI = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                        if (strLJI != null) {
                            urlModel = new UrlModel();
                            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJI));
                            interfaceC1030230co6 = this.s;
                            if (interfaceC1030230co6 != null) {
                                urlModel = urlModelLIZ;
                            }
                            urlList = urlModel.getUrlList();
                            if (urlList != null) {
                            }
                            FrescoHelper.bindImage(this.g, strLJI);
                            return;
                        }
                    }
                } else if (strLJI != null && strLJI.length() != 0) {
                    urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJI));
                    interfaceC1030230co6 = this.s;
                    if (interfaceC1030230co6 != null && (urlModelLIZ = interfaceC1030230co6.LIZ(urlModel)) != null) {
                        urlModel = urlModelLIZ;
                    }
                    urlList = urlModel.getUrlList();
                    if (urlList != null || urlList.isEmpty() || (urlList.size() == 1 && Intrinsics.areEqual(strLJI, CollectionsKt___CollectionsKt.firstOrNull((List) urlList)))) {
                        FrescoHelper.bindImage(this.g, strLJI);
                        return;
                    } else {
                        FrescoHelper.LJIIJJI(urlModel, this.g);
                        return;
                    }
                }
                super.LJIIJ(state);
            }
        };
        int i2 = C207702169h.f4250t;
        this.i = new C207702169h(origin, anchor, vm, this);
        this.k = new C207699169e(anchor, vm, new C169X(viewGroup) { // from class: X.0hnz
            public final TextView LIZ;
            public final DuxPopoverLayout LIZIZ;

            @Override // X.C169X
            public final DuxPopoverLayout getView() {
                return this.LIZIZ;
            }

            {
                TextView textView;
                DuxPopoverLayout duxPopoverLayout = null;
                if (viewGroup != null) {
                    try {
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t7y);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.vc.po.poi65", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    textView = null;
                }
                this.LIZ = textView;
                if (viewGroup != null) {
                    try {
                        duxPopoverLayout = (DuxPopoverLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t7x);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.com.vc.po.poi65", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                this.LIZIZ = duxPopoverLayout;
                if (duxPopoverLayout != null) {
                    duxPopoverLayout.setVisibility(8);
                    duxPopoverLayout.setBubbleOrientation(3);
                }
            }

            @Override // X.C169X
            public final boolean LIZ(C20774016At popViewState) {
                Intrinsics.checkNotNullParameter(popViewState, "popViewState");
                if (this.LIZIZ != null && this.LIZ != null && popViewState.LJFF != 0 && popViewState.LJ != 0 && !TextUtils.isEmpty(popViewState.LIZLLL)) {
                    this.LIZIZ.setMBgColor(popViewState.LJFF);
                    ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(-DuxPopoverLayout.C);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, layoutParams);
                    this.LIZ.setTextColor(popViewState.LJ);
                    this.LIZ.setText(popViewState.LIZLLL);
                    this.LIZIZ.setVisibility(0);
                    return true;
                }
                DuxPopoverLayout duxPopoverLayout = this.LIZIZ;
                if (duxPopoverLayout != null) {
                    duxPopoverLayout.setVisibility(8);
                }
                return false;
            }
        }, new ALambdaS873S0100000_42(this, 450));
        this.l = new AbstractC207701169g(anchor, vm, et) { // from class: X.169f
            @Override // X.AbstractC207701169g
            public final ViewGroup LJIIIZ() {
                return this.j.g;
            }

            @Override // X.AbstractC207701169g
            public final void LIZJ() {
                final C207702169h c207702169h = this.j.i;
                c207702169h.getClass();
                ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.16AS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c207702169h.LIZJ();
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [X.0Wk9, android.view.View] */
            @Override // X.AbstractC207701169g
            public final void LJIIIIZZ(List<MinorTag> tags) {
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(tags, "tags");
                PoiFeedViewController poiFeedViewController = this.j;
                if (poiFeedViewController.c.e == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(poiFeedViewController.g);
                    this.j.g.setVisibility(8);
                    return;
                }
                PoiVideoSetting.LIZ.getClass();
                if (PoiVideoSetting.LIZIZ()) {
                    super.LJIIIIZZ(tags);
                    return;
                }
                ViewGroup viewGroup3 = this.j.g;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                if (tags.isEmpty()) {
                    viewGroup3.setVisibility(8);
                    return;
                }
                ViewParent parent = this.j.b.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    final Context context = this.j.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ?? r2 = new LinearLayout(context) { // from class: X.0Wk9
                        public static final int h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        public static final int i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        public final AttributeSet a;
                        public final int b;
                        public List<MinorTag> c;
                        public ViewGroup d;
                        public final LinkedList<MinorTag> e;
                        public final LinkedList<C836030WkA> f;
                        public int g;

                        public final LinkedList<MinorTag> getVisibleMinorTag() {
                            return this.e;
                        }

                        static {
                            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }

                        public final void setAlignTarget(ViewGroup alignTarget) {
                            Intrinsics.checkNotNullParameter(alignTarget, "alignTarget");
                            this.d = alignTarget;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.a = null;
                            this.b = 0;
                            this.c = CollectionsKt__CollectionsKt.emptyList();
                            this.e = new LinkedList<>();
                            this.f = new LinkedList<>();
                            setOrientation(0);
                            setGravity(16);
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.ui.MinorTagContainer", "com_ss_android_ugc_aweme_poi_anchor_common_ui_MinorTagContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        public final void setData(List<MinorTag> tags2) {
                            MinorTag minorTag;
                            AbstractC835960Wk3 abstractC835960Wk3;
                            Intrinsics.checkNotNullParameter(tags2, "tags");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : tags2) {
                                if (C041T.LIZ(((MinorTag) obj).LIZ)) {
                                    arrayList.add(obj);
                                }
                            }
                            this.c = new ArrayList(arrayList);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                            List<MinorTag> list = this.c;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("render for tags:");
                            sb.append(list.size());
                            sb.append(", newStyle:false");
                            ALog.d("MinorTagView", StringBuilderCache.release(sb));
                            int i3 = 0;
                            for (Object obj2 : list) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                MinorTag minorTag2 = (MinorTag) obj2;
                                Context context2 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                MinorTagView minorTagView = new MinorTagView(context2, this.a, this.b);
                                minorTagView.LIZ(minorTag2, false);
                                addView(minorTagView, new LinearLayout.LayoutParams(-2, -2));
                                View view = null;
                                if (i4 < list.size()) {
                                    minorTag = list.get(i4);
                                } else {
                                    minorTag = null;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("render view add divider, tag:");
                                sb2.append(minorTag2.LIZJ);
                                sb2.append(", nextTag:");
                                if (minorTag != null) {
                                    abstractC835960Wk3 = minorTag.LIZJ;
                                } else {
                                    abstractC835960Wk3 = null;
                                }
                                sb2.append(abstractC835960Wk3);
                                ALog.d("MinorTagView", StringBuilderCache.release(sb2));
                                if (minorTag != null) {
                                    if (!(minorTag2.LIZJ instanceof C836010Wk8) && !(minorTag.LIZJ instanceof C836010Wk8)) {
                                        int i5 = j;
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i5, i);
                                        setPadding(0, i5, 0, 0);
                                        layoutParams.gravity = 16;
                                        view = new View(getContext());
                                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060098));
                                        addView(view, layoutParams);
                                    } else {
                                        ALog.d("MinorTagView", "addPaceView");
                                        view = new View(getContext());
                                        addView(view, new LinearLayout.LayoutParams(h, -1));
                                    }
                                }
                                C836030WkA c836030WkA = new C836030WkA(minorTagView, view);
                                this.f.add(c836030WkA);
                                minorTagView.setTag(c836030WkA);
                                if (view != null) {
                                    view.setTag(c836030WkA);
                                }
                                i3 = i4;
                            }
                            LinkedList<C836030WkA> linkedList = this.f;
                            if (linkedList.size() > 1) {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(linkedList, new AComparatorS73S0000000_20(10));
                            }
                        }

                        @Override // android.widget.LinearLayout, android.view.View
                        public final void onMeasure(int i3, int i4) {
                            int iMakeMeasureSpec;
                            Boolean boolLIZJ;
                            ViewGroup viewGroup4 = this.d;
                            int measuredWidth = UserPublishActiveness.INVALID_VALUE;
                            if (viewGroup4 != null) {
                                PoiVideoSetting.LIZ.getClass();
                                PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
                                if (poiVideoSettingEntityLJFF != null && (boolLIZJ = poiVideoSettingEntityLJFF.LIZJ()) != null && boolLIZJ.booleanValue()) {
                                    measuredWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                } else if (viewGroup4.getMeasuredWidth() >= 0) {
                                    measuredWidth = viewGroup4.getMeasuredWidth();
                                }
                                Object parent2 = this;
                                while (!Intrinsics.areEqual(viewGroup4, parent2) && (parent2 instanceof View)) {
                                    View view = (View) parent2;
                                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        measuredWidth -= ((marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd()) + view.getPaddingStart()) + view.getPaddingEnd();
                                    }
                                    parent2 = view.getParent();
                                    Intrinsics.checkNotNullExpressionValue(parent2, "getParent(...)");
                                }
                                if (!Intrinsics.areEqual(parent2, viewGroup4)) {
                                    throw new IllegalStateException("align target must container's parent view");
                                }
                            }
                            if (this.g != measuredWidth) {
                                this.g = measuredWidth;
                                int childCount = getChildCount();
                                this.e.clear();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("measure tag maxWidth :");
                                sb.append(measuredWidth);
                                ALog.d("MinorTagView", StringBuilderCache.release(sb));
                                for (int i5 = 0; i5 < childCount; i5++) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
                                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                                    int i6 = layoutParams3.width;
                                    if (i6 != -2 && i6 != -1) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                                    } else {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE);
                                    }
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(iMakeMeasureSpec, i4);
                                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                                    if (tag instanceof C836030WkA) {
                                        C836030WkA c836030WkA = (C836030WkA) tag;
                                        if (Intrinsics.areEqual(c836030WkA.LIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                                            c836030WkA.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + layoutParams3.getMarginStart() + layoutParams3.getMarginEnd();
                                        } else if (Intrinsics.areEqual(c836030WkA.LIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                                            c836030WkA.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + layoutParams3.getMarginStart() + layoutParams3.getMarginEnd();
                                        }
                                    }
                                }
                                Iterator<C836030WkA> it = this.f.iterator();
                                while (it.hasNext()) {
                                    C836030WkA next = it.next();
                                    MinorTag data = next.LIZ.getData();
                                    if (data == null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("measure tag:");
                                        sb2.append((String) null);
                                        sb2.append(" is skipped");
                                        ALog.d("MinorTagView", StringBuilderCache.release(sb2));
                                    } else {
                                        measuredWidth -= next.LIZJ + next.LIZLLL;
                                        if (measuredWidth < 0) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("measure tag:");
                                            sb3.append(data.LIZ);
                                            sb3.append(", priority:");
                                            sb3.append(data.LJ);
                                            sb3.append(" can't be show, container:");
                                            sb3.append(getMeasuredWidth());
                                            sb3.append(" free width:");
                                            sb3.append(measuredWidth);
                                            sb3.append(" but need ");
                                            sb3.append(next.LIZJ + next.LIZLLL);
                                            ALog.d("MinorTagView", StringBuilderCache.release(sb3));
                                            next.LIZ.setVisibility(8);
                                            View view2 = next.LIZIZ;
                                            if (view2 != null) {
                                                view2.setVisibility(8);
                                            }
                                        } else {
                                            next.LIZ.setVisibility(0);
                                            View view3 = next.LIZIZ;
                                            if (view3 != null) {
                                                view3.setVisibility(0);
                                            }
                                            this.e.add(data);
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("measure tag:");
                                            sb4.append(data.LIZ);
                                            sb4.append(" priority:");
                                            sb4.append(data.LJ);
                                            sb4.append(" is available, container:");
                                            sb4.append(getMeasuredWidth());
                                            sb4.append(" free width:");
                                            sb4.append(measuredWidth);
                                            sb4.append(", child:");
                                            sb4.append(next.LIZJ + next.LIZLLL);
                                            ALog.d("MinorTagView", StringBuilderCache.release(sb4));
                                        }
                                    }
                                }
                            }
                            super.onMeasure(i3, i4);
                        }
                    };
                    r2.setData(tags);
                    r2.setAlignTarget(viewGroup2);
                    viewGroup3.addView((View) r2, new ViewGroup.LayoutParams(-2, -2));
                    viewGroup3.requestLayout();
                    return;
                }
                ALog.d("ExpandView#Poi", "align target is null");
                EnsureManager.ensureNotReachHere("new anchor bind second line");
            }

            @Override // X.AbstractC207701169g
            public final void LJFF(int i3) {
                Aweme aweme;
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                if (iPoiServiceLLJJJJLIIL != null) {
                    VideoItemParams videoItemParams = this.j.c.c;
                    if (videoItemParams != null) {
                        aweme = videoItemParams.getAweme();
                    } else {
                        aweme = null;
                    }
                    iPoiServiceLLJJJJLIIL.LLILLIZIL(4, aweme, false);
                }
                C207688168t c207688168t = new C207688168t("show_poi_tag");
                c207688168t.LJFF(this.b);
                c207688168t.LIZJ();
                if (i3 != 1 && i3 != 2) {
                    this.j.j = 0;
                    return;
                }
                PoiFeedViewController poiFeedViewController = this.j;
                poiFeedViewController.j = 1;
                if (i3 == 1) {
                    final C207720169z c207720169z = poiFeedViewController.h;
                    c207720169z.f4253m.setVisibility(0);
                    c207720169z.f4253m.setAlpha(0.0f);
                    c207720169z.p.setVisibility(0);
                    int measuredWidth = c207720169z.f.getMeasuredWidth();
                    int i4 = C207719169y.y;
                    final int i5 = measuredWidth + (i4 * 2);
                    c207720169z.p.getLayoutParams().width = i5;
                    c207720169z.p.getLayoutParams().height = C207719169y.A;
                    Drawable background = c207720169z.e.getBackground();
                    if (background != null) {
                        c207720169z.p.setBackground(background);
                        c207720169z.e.setPadding(0, 0, 0, 0);
                        c207720169z.e.setBackground(null);
                        c207720169z.f.setPadding(i4, 0, 0, 0);
                    }
                    TimonTransmit.android_view_View_post(c207720169z.f, new Runnable() { // from class: X.16A2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int width = c207720169z.f4253m.getWidth();
                            final int i6 = C207719169y.A;
                            final int i7 = width - i5;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            float translationX = c207720169z.q.getTranslationX();
                            if (valueAnimatorOfFloat != null) {
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS7S0100001_42(c207720169z, translationX, 0));
                                final C207719169y c207719169y = c207720169z;
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.16AP
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        c207719169y.f.setVisibility(8);
                                    }
                                });
                            }
                            if (valueAnimatorOfFloat != null) {
                                valueAnimatorOfFloat.setDuration(300L);
                            }
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            if (valueAnimatorOfFloat2 != null) {
                                final C207719169y c207719169y2 = c207720169z;
                                final int i8 = i5;
                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07qb
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        Object animatedValue = it.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        c207719169y2.p.getLayoutParams().width = i8 + ((int) (((Float) animatedValue).floatValue() * i7));
                                        c207719169y2.p.getLayoutParams().height = i6;
                                        c207719169y2.p.requestLayout();
                                    }
                                });
                                valueAnimatorOfFloat2.setDuration(200L);
                                valueAnimatorOfFloat2.setStartDelay(150L);
                            }
                            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            float translationX2 = c207720169z.o.getTranslationX() - C207719169y.u;
                            if (valueAnimatorOfFloat3 != null) {
                                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS7S0100001_42(c207720169z, translationX2, 1));
                                valueAnimatorOfFloat3.setDuration(300L);
                                valueAnimatorOfFloat3.setStartDelay(50L);
                            }
                            c207720169z.r.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat3, valueAnimatorOfFloat2);
                            c207720169z.r.start();
                        }
                    });
                }
                C207688168t c207688168t2 = new C207688168t("life_anchor_entrance_new_icon_show");
                c207688168t2.LJI(this.b, "poi_view_model");
                C207707169m c207707169m = this.b;
                c207688168t2.LJFF(new C1354850lFg(this.j.a, c207707169m.d, c207707169m.e));
                c207688168t2.LJI(this.j.a, "activity");
                c207688168t2.LJI(this.j.e, "poi_event_helper");
                c207688168t2.LIZJ();
            }

            @Override // X.AbstractC207701169g
            public final void LJII(List<MinorTag> tags) {
                boolean z;
                Intrinsics.checkNotNullParameter(tags, "tags");
                C207702169h c207702169h = this.j.i;
                c207702169h.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c207702169h.i);
                int size = tags.size();
                int i3 = 0;
                if (size > 1) {
                    z = true;
                } else {
                    z = false;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                for (Object obj : tags) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = ((MinorTag) obj).LIZ;
                    if (!TextUtils.isEmpty(str)) {
                        Context context = c207702169h.i.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        DuxTextView duxTextView = new DuxTextView(context, null, 0);
                        duxTextView.setText(str);
                        duxTextView.setTextSize(11.0f);
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#bfffffff"));
                        duxTextView.setGravity(17);
                        duxTextView.setSingleLine();
                        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 16;
                        c207702169h.i.addView(duxTextView, layoutParams);
                    }
                    if (z && i3 != size - 1) {
                        RemoteImageView remoteImageView = new RemoteImageView(c207702169h.i.getContext());
                        remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt);
                        layoutParams2.setMarginStart(iRoundToInt2);
                        layoutParams2.setMarginEnd(iRoundToInt2);
                        layoutParams2.gravity = 16;
                        remoteImageView.setImageResource(R.drawable.__res_0x7f084de3);
                        c207702169h.i.addView(remoteImageView, layoutParams2);
                    }
                    i3 = i4;
                }
            }
        };
    }
}
