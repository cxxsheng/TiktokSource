package com.ss.android.ugc.aweme.collect.component;

import X.C0XNL;
import X.C1111104Gc;
import X.C15LU;
import X.C16J2;
import X.C16J3;
import X.C16J4;
import X.C16J5;
import X.C20545915La;
import X.C20546815Lj;
import X.C2151108Oc;
import X.C943003fd;
import X.C944403fr;
import X.InterfaceC2151208Od;
import X.InterfaceC282460AvR;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.utils.PoiCollectLargeFontModeUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectFilterView;
import com.ss.android.ugc.aweme.dynamic.view.collection.filter.InterceptRadioButton;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class DitoPoiCollectFilterView extends BaseDitoView<C943003fd> implements View.OnClickListener, C15LU {
    public DmtTextView A;
    public ImageView B;
    public RadioGroup C;
    public View D;
    public InterceptRadioButton E;
    public InterceptRadioButton F;
    public int G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f8944J;
    public View K;
    public C16J4 L;
    public boolean M;
    public final Lazy N;
    public View v;
    public DmtTextView w;
    public ImageView x;
    public DmtTextView y;
    public ImageView z;

    private final int getArrowColorResId() {
        return R.color.__res_0x7f06159d;
    }

    private final int getTextColorResId() {
        return R.color.TextPrimary;
    }

    private final C16J5 getMFilter() {
        return (C16J5) this.N.getValue();
    }

    public final void LJJLIIIJ() {
        this.I = false;
        this.M = false;
        this.f8944J = -1;
        this.K = null;
        this.L = null;
    }

    public final void LJJLI() {
        int i = this.G;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJJJJZI(this.B, false);
                }
            } else {
                LJJJJZI(this.z, false);
            }
        } else {
            LJJJJZI(this.x, false);
        }
        this.G = 0;
        LJJJLZIJ(0);
        if (getMFilter().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(getMFilter());
        }
    }

    public final void LJJLIIIIJ() {
        Activity activity;
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            Context context = getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-poi_collect_page_distance_sort_permission_request");
            C20545915La c20545915La = new C20545915La();
            c20545915La.LJ = true;
            iPoiServiceLLJJJJLIIL.LJJJJL(activity, tokenCertWith, "collect_page_sort", this, c20545915La, Boolean.FALSE);
        }
    }

    @Override // X.C15LU
    public final void onPermissionGranted() {
        C2151108Oc c2151108Oc;
        C2151108Oc c2151108Oc2;
        if (this.I) {
            RadioGroup radioGroup = this.C;
            if (radioGroup != null) {
                radioGroup.check(R.id.tvr);
            }
        } else if (this.M) {
            if (getMFilter().LJII == 1) {
                C16J5 mFilter = getMFilter();
                int i = this.f8944J;
                View view = this.K;
                C16J4 c16j4 = this.L;
                mFilter.getClass();
                if (view != null && c16j4 != null) {
                    if (i != 0) {
                        if (i == 1 && (c2151108Oc2 = mFilter.LJ) != null) {
                            c2151108Oc2.c = c16j4;
                            InterfaceC2151208Od interfaceC2151208Od = c2151108Oc2.b;
                            if (interfaceC2151208Od != null) {
                                interfaceC2151208Od.LIZIZ(view, c16j4);
                            }
                        }
                    } else {
                        C2151108Oc c2151108Oc3 = mFilter.LIZLLL;
                        if (c2151108Oc3 != null) {
                            c2151108Oc3.c = c16j4;
                            InterfaceC2151208Od interfaceC2151208Od2 = c2151108Oc3.b;
                            if (interfaceC2151208Od2 != null) {
                                interfaceC2151208Od2.LIZIZ(view, c16j4);
                            }
                        }
                    }
                }
            }
            if (getMFilter().LJII == 3) {
                C16J5 mFilter2 = getMFilter();
                int i2 = this.f8944J;
                View view2 = this.K;
                C16J4 c16j42 = this.L;
                mFilter2.getClass();
                if (view2 != null && c16j42 != null) {
                    if (i2 != 0) {
                        if (i2 == 1 && (c2151108Oc = mFilter2.LJ) != null) {
                            c2151108Oc.c = c16j42;
                            InterfaceC2151208Od interfaceC2151208Od3 = c2151108Oc.b;
                            if (interfaceC2151208Od3 != null) {
                                interfaceC2151208Od3.LIZIZ(view2, c16j42);
                            }
                        }
                    } else {
                        C2151108Oc c2151108Oc4 = mFilter2.LIZLLL;
                        if (c2151108Oc4 != null) {
                            c2151108Oc4.c = c16j42;
                            InterfaceC2151208Od interfaceC2151208Od4 = c2151108Oc4.b;
                            if (interfaceC2151208Od4 != null) {
                                interfaceC2151208Od4.LIZIZ(view2, c16j42);
                            }
                        }
                    }
                }
            }
        }
        LJJLIIIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        Integer num;
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2888, this);
        this.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvn);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvk);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvo);
        this.y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvl);
        this.z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvm);
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvp);
        this.B = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvq);
        this.C = (RadioGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvu);
        this.E = (InterceptRadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvs);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvt);
        this.F = (InterceptRadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvr);
        if (PoiCollectLargeFontModeUtil.LIZ()) {
            DmtTextView dmtTextView = this.w;
            if (dmtTextView != null) {
                C1111104Gc.LIZJ(dmtTextView, 13.0f);
            }
            DmtTextView dmtTextView2 = this.y;
            if (dmtTextView2 != null) {
                C1111104Gc.LIZJ(dmtTextView2, 13.0f);
            }
            DmtTextView dmtTextView3 = this.A;
            if (dmtTextView3 != null) {
                C1111104Gc.LIZJ(dmtTextView3, 13.0f);
            }
            InterceptRadioButton interceptRadioButton = this.E;
            if (interceptRadioButton != null) {
                C1111104Gc.LIZJ(interceptRadioButton, 13.0f);
            }
            InterceptRadioButton interceptRadioButton2 = this.F;
            if (interceptRadioButton2 != null) {
                C1111104Gc.LIZJ(interceptRadioButton2, 13.0f);
            }
            ImageView imageView = this.x;
            if (imageView != null) {
                C1111104Gc.LIZ(12, 12, imageView);
            }
            ImageView imageView2 = this.z;
            if (imageView2 != null) {
                C1111104Gc.LIZ(12, 12, imageView2);
            }
            ImageView imageView3 = this.B;
            if (imageView3 != null) {
                C1111104Gc.LIZ(12, 12, imageView3);
            }
            View view = this.D;
            if (view != null) {
                C1111104Gc.LIZ(MathKt__MathJVMKt.roundToInt(0.5d), 12, view);
            }
        }
        DmtTextView dmtTextView4 = this.w;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, this);
        }
        ImageView imageView4 = this.x;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, this);
        }
        DmtTextView dmtTextView5 = this.y;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, this);
        }
        ImageView imageView5 = this.z;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, this);
        }
        DmtTextView dmtTextView6 = this.A;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, this);
        }
        ImageView imageView6 = this.B;
        if (imageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView6, this);
        }
        InterceptRadioButton interceptRadioButton3 = this.E;
        if (interceptRadioButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(interceptRadioButton3, new CompoundButton.OnCheckedChangeListener() { // from class: X.16JA
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        this.a.LJJJLL(0);
                    }
                }
            });
        }
        InterceptRadioButton interceptRadioButton4 = this.E;
        if (interceptRadioButton4 != null) {
            InterfaceC282460AvR interfaceC282460AvR = new InterfaceC282460AvR() { // from class: X.16JD
                @Override // X.InterfaceC282460AvR
                public final boolean LIZ() {
                    this.LIZ.LJJJLIIL(0);
                    return true;
                }
            };
            if (!((ArrayList) interceptRadioButton4.l).contains(interfaceC282460AvR)) {
                ((ArrayList) interceptRadioButton4.l).add(interfaceC282460AvR);
            }
        }
        InterceptRadioButton interceptRadioButton5 = this.F;
        if (interceptRadioButton5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(interceptRadioButton5, new CompoundButton.OnCheckedChangeListener() { // from class: X.16JB
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        this.a.LJJJLL(1);
                    }
                }
            });
        }
        InterceptRadioButton interceptRadioButton6 = this.F;
        if (interceptRadioButton6 != null) {
            InterfaceC282460AvR interfaceC282460AvR2 = new InterfaceC282460AvR() { // from class: X.16J8
                @Override // X.InterfaceC282460AvR
                public final boolean LIZ() {
                    if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                        this.LIZ.LJJLIIIJ();
                        DitoPoiCollectFilterView ditoPoiCollectFilterView = this.LIZ;
                        ditoPoiCollectFilterView.I = true;
                        ditoPoiCollectFilterView.LJJLIIIIJ();
                        return false;
                    }
                    this.LIZ.LJJJLIIL(0);
                    return true;
                }
            };
            if (!((ArrayList) interceptRadioButton6.l).contains(interfaceC282460AvR2)) {
                ((ArrayList) interceptRadioButton6.l).add(interfaceC282460AvR2);
            }
        }
        int iIntValue = 1;
        if (!Intrinsics.areEqual(getDitoViewModel().z.get("sort_type"), (Object) 1) || !SimpleLocationHelper.Companion.isLocationEnabled()) {
            Object obj = getDitoViewModel().z.get("sort_type");
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        this.H = iIntValue;
        getDataCenter().LJZ().observe(this, new C944403fr(new ALambdaS885S0100000_1(this, 87)));
        getDataCenter().LJJLIIIJJIZ().observe(this, new C944403fr(new ALambdaS926S0100000_42(this, 159)));
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x034f  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.collect.component.DitoPoiCollectFilterView.LJJJJI():void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJZ(this, view);
        } else {
            OperateMonitor.onClick(view, DitoPoiCollectFilterView.class.getName());
            LJJJZ(this, view);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectFilterView", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectFilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(int r9) {
        /*
            r8 = this;
            r4 = 0
            r8.LJJJLIIL(r4)
            int r0 = r8.H
            if (r0 != r9) goto L9
            return
        L9:
            r8.H = r9
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r8.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r3 = r0.z
            int r0 = r8.H
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "sort_type"
            r3.put(r0, r1)
            int r1 = r8.H
            r0 = 1
            if (r1 == r0) goto L47
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r8.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.z
            java.lang.String r0 = "selectorType1Permission"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L47
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r8.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.z
            java.lang.String r0 = "selectorType2Permission"
            java.lang.Object r0 = r1.get(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L48
        L47:
            r4 = 1
        L48:
            java.lang.String r1 = "should_post_location"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r3.put(r1, r0)
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r8.getModel()
            if (r0 == 0) goto L79
            X.0zhb r0 = r0.LIZIZ
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r1 = r0.LIZ
            if (r1 == 0) goto L79
            java.lang.String r0 = "sortRefresh"
            java.util.List r2 = r1.getActions(r0)
            if (r2 == 0) goto L79
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = r8.getDitoViewModel()
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r8.getDitoViewModel()
            java.util.Map r3 = X.C163S.LIZ(r0)
            r4 = 0
            r7 = 28
            r5 = r4
            r6 = r4
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel.LIZJ(r1, r2, r3, r4, r5, r6, r7)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.collect.component.DitoPoiCollectFilterView.LJJJLL(int):void");
    }

    public final void LJJJLIIL(int i) {
        C16J3 c16j3LIZJ;
        C16J2 c16j2LIZIZ;
        C16J3 c16j3LIZJ2;
        C16J2 c16j2LIZ;
        C16J3 c16j3LIZJ3;
        C16J2 c16j2LIZJ;
        if (this.G == i) {
            return;
        }
        if (i == 0) {
            LJJLI();
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJJJJZI(this.B, true);
                    LJJJJZI(this.B, false);
                    C943003fd model = getModel();
                    if (model != null && (c16j3LIZJ3 = model.LIZJ()) != null && (c16j2LIZJ = c16j3LIZJ3.LIZJ()) != null) {
                        getMFilter().LIZ(3, c16j2LIZJ, 0);
                    }
                }
            } else {
                LJJJJZI(this.z, true);
                LJJJJZI(this.z, false);
                C943003fd model2 = getModel();
                if (model2 != null && (c16j3LIZJ2 = model2.LIZJ()) != null && (c16j2LIZ = c16j3LIZJ2.LIZ()) != null) {
                    getMFilter().LIZ(2, c16j2LIZ, 0);
                }
            }
        } else {
            LJJJJZI(this.x, true);
            LJJJJZI(this.x, false);
            C943003fd model3 = getModel();
            if (model3 != null && (c16j3LIZJ = model3.LIZJ()) != null && (c16j2LIZIZ = c16j3LIZJ.LIZIZ()) != null) {
                getMFilter().LIZ(1, c16j2LIZIZ, 1);
            }
        }
        this.G = i;
        LJJJLZIJ(i);
        if (getMFilter().isShowing()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(getMFilter(), this);
    }

    public final void LJJL(boolean z) {
        if (z) {
            LJJJLZIJ(0);
        } else {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187);
            DmtTextView dmtTextView = this.w;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DmtTextView dmtTextView2 = this.y;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DmtTextView dmtTextView3 = this.A;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ImageView imageView = this.x;
                if (imageView != null) {
                    imageView.setImageDrawable(drawableMutate);
                }
                ImageView imageView2 = this.z;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(drawableMutate);
                }
                ImageView imageView3 = this.B;
                if (imageView3 != null) {
                    imageView3.setImageDrawable(drawableMutate);
                }
            }
            InterceptRadioButton interceptRadioButton = this.F;
            if (interceptRadioButton != null) {
                interceptRadioButton.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            InterceptRadioButton interceptRadioButton2 = this.E;
            if (interceptRadioButton2 != null) {
                interceptRadioButton2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
        DmtTextView dmtTextView4 = this.w;
        if (dmtTextView4 != null) {
            dmtTextView4.setEnabled(z);
        }
        ImageView imageView4 = this.x;
        if (imageView4 != null) {
            imageView4.setEnabled(z);
        }
        DmtTextView dmtTextView5 = this.y;
        if (dmtTextView5 != null) {
            dmtTextView5.setEnabled(z);
        }
        ImageView imageView5 = this.z;
        if (imageView5 != null) {
            imageView5.setEnabled(z);
        }
        DmtTextView dmtTextView6 = this.A;
        if (dmtTextView6 != null) {
            dmtTextView6.setEnabled(z);
        }
        ImageView imageView6 = this.B;
        if (imageView6 != null) {
            imageView6.setEnabled(z);
        }
        RadioGroup radioGroup = this.C;
        if (radioGroup != null) {
            radioGroup.setEnabled(z);
        }
    }

    public final void LJJJLZIJ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        DmtTextView dmtTextView = this.w;
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                        }
                        DmtTextView dmtTextView2 = this.y;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                        }
                        DmtTextView dmtTextView3 = this.A;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
                        }
                        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                        if (drawable != null) {
                            DrawableCompat.wrap(drawable);
                            Drawable drawableMutate = drawable.mutate();
                            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                            ImageView imageView = this.B;
                            if (imageView != null) {
                                imageView.setImageDrawable(drawableMutate);
                            }
                            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                        }
                        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                        if (drawable2 != null) {
                            DrawableCompat.wrap(drawable2);
                            Drawable drawableMutate2 = drawable2.mutate();
                            Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                            ImageView imageView2 = this.z;
                            if (imageView2 != null) {
                                imageView2.setImageDrawable(drawableMutate2);
                            }
                            DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                        }
                        Drawable drawable3 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                        if (drawable3 != null) {
                            DrawableCompat.wrap(drawable3);
                            Drawable drawableMutate3 = drawable3.mutate();
                            Intrinsics.checkNotNullExpressionValue(drawableMutate3, "mutate(...)");
                            ImageView imageView3 = this.B;
                            if (imageView3 != null) {
                                imageView3.setImageDrawable(drawableMutate3);
                            }
                            DrawableCompat.setTint(drawableMutate3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
                        }
                        ImageView imageView4 = this.z;
                        if (imageView4 != null) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView4, "rotation", imageView4.getRotation(), 0.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.start();
                        }
                        ImageView imageView5 = this.x;
                        if (imageView5 != null) {
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView5, "rotation", imageView5.getRotation(), 0.0f);
                            objectAnimatorOfFloat2.setDuration(200L);
                            objectAnimatorOfFloat2.start();
                        }
                        ImageView imageView6 = this.B;
                        if (imageView6 != null) {
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView6, "rotation", imageView6.getRotation(), 180.0f);
                            objectAnimatorOfFloat3.setDuration(200L);
                            objectAnimatorOfFloat3.start();
                        }
                        InterceptRadioButton interceptRadioButton = this.F;
                        if (interceptRadioButton != null) {
                            interceptRadioButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                        }
                        InterceptRadioButton interceptRadioButton2 = this.E;
                        if (interceptRadioButton2 != null) {
                            interceptRadioButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                            return;
                        }
                        return;
                    }
                    return;
                }
                DmtTextView dmtTextView4 = this.w;
                if (dmtTextView4 != null) {
                    dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                }
                DmtTextView dmtTextView5 = this.y;
                if (dmtTextView5 != null) {
                    dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
                }
                DmtTextView dmtTextView6 = this.A;
                if (dmtTextView6 != null) {
                    dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                }
                Drawable drawable4 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                if (drawable4 != null) {
                    DrawableCompat.wrap(drawable4);
                    Drawable drawableMutate4 = drawable4.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate4, "mutate(...)");
                    ImageView imageView7 = this.x;
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(drawableMutate4);
                    }
                    DrawableCompat.setTint(drawableMutate4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                }
                Drawable drawable5 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                if (drawable5 != null) {
                    DrawableCompat.wrap(drawable5);
                    Drawable drawableMutate5 = drawable5.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate5, "mutate(...)");
                    ImageView imageView8 = this.z;
                    if (imageView8 != null) {
                        imageView8.setImageDrawable(drawableMutate5);
                    }
                    DrawableCompat.setTint(drawableMutate5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
                }
                Drawable drawable6 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                if (drawable6 != null) {
                    DrawableCompat.wrap(drawable6);
                    Drawable drawableMutate6 = drawable6.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate6, "mutate(...)");
                    ImageView imageView9 = this.B;
                    if (imageView9 != null) {
                        imageView9.setImageDrawable(drawableMutate6);
                    }
                    DrawableCompat.setTint(drawableMutate6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                }
                ImageView imageView10 = this.z;
                if (imageView10 != null) {
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView10, "rotation", imageView10.getRotation(), 180.0f);
                    objectAnimatorOfFloat4.setDuration(200L);
                    objectAnimatorOfFloat4.start();
                }
                ImageView imageView11 = this.x;
                if (imageView11 != null) {
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView11, "rotation", imageView11.getRotation(), 0.0f);
                    objectAnimatorOfFloat5.setDuration(200L);
                    objectAnimatorOfFloat5.start();
                }
                ImageView imageView12 = this.B;
                if (imageView12 != null) {
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView12, "rotation", imageView12.getRotation(), 0.0f);
                    objectAnimatorOfFloat6.setDuration(200L);
                    objectAnimatorOfFloat6.start();
                }
                InterceptRadioButton interceptRadioButton3 = this.F;
                if (interceptRadioButton3 != null) {
                    interceptRadioButton3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                }
                InterceptRadioButton interceptRadioButton4 = this.E;
                if (interceptRadioButton4 == null) {
                    return;
                }
                interceptRadioButton4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                return;
            }
            DmtTextView dmtTextView7 = this.w;
            if (dmtTextView7 != null) {
                dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            }
            DmtTextView dmtTextView8 = this.y;
            if (dmtTextView8 != null) {
                dmtTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            }
            DmtTextView dmtTextView9 = this.A;
            if (dmtTextView9 != null) {
                dmtTextView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            }
            Drawable drawable7 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
            if (drawable7 != null) {
                DrawableCompat.wrap(drawable7);
                Drawable drawableMutate7 = drawable7.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate7, "mutate(...)");
                ImageView imageView13 = this.x;
                if (imageView13 != null) {
                    imageView13.setImageDrawable(drawableMutate7);
                }
                DrawableCompat.setTint(drawableMutate7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            }
            Drawable drawable8 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
            if (drawable8 != null) {
                DrawableCompat.wrap(drawable8);
                Drawable drawableMutate8 = drawable8.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate8, "mutate(...)");
                ImageView imageView14 = this.z;
                if (imageView14 != null) {
                    imageView14.setImageDrawable(drawableMutate8);
                }
                DrawableCompat.setTint(drawableMutate8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            }
            Drawable drawable9 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
            if (drawable9 != null) {
                DrawableCompat.wrap(drawable9);
                Drawable drawableMutate9 = drawable9.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate9, "mutate(...)");
                ImageView imageView15 = this.B;
                if (imageView15 != null) {
                    imageView15.setImageDrawable(drawableMutate9);
                }
                DrawableCompat.setTint(drawableMutate9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            }
            ImageView imageView16 = this.z;
            if (imageView16 != null) {
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageView16, "rotation", imageView16.getRotation(), 0.0f);
                objectAnimatorOfFloat7.setDuration(200L);
                objectAnimatorOfFloat7.start();
            }
            ImageView imageView17 = this.x;
            if (imageView17 != null) {
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(imageView17, "rotation", imageView17.getRotation(), 180.0f);
                objectAnimatorOfFloat8.setDuration(200L);
                objectAnimatorOfFloat8.start();
            }
            ImageView imageView18 = this.B;
            if (imageView18 != null) {
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(imageView18, "rotation", imageView18.getRotation(), 0.0f);
                objectAnimatorOfFloat9.setDuration(200L);
                objectAnimatorOfFloat9.start();
            }
            InterceptRadioButton interceptRadioButton5 = this.F;
            if (interceptRadioButton5 != null) {
                interceptRadioButton5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            }
            InterceptRadioButton interceptRadioButton6 = this.E;
            if (interceptRadioButton6 == null) {
                return;
            }
            interceptRadioButton6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            return;
        }
        DmtTextView dmtTextView10 = this.w;
        if (dmtTextView10 != null) {
            dmtTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getTextColorResId()));
        }
        DmtTextView dmtTextView11 = this.y;
        if (dmtTextView11 != null) {
            dmtTextView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getTextColorResId()));
        }
        DmtTextView dmtTextView12 = this.A;
        if (dmtTextView12 != null) {
            dmtTextView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getTextColorResId()));
        }
        Drawable drawable10 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
        if (drawable10 != null) {
            DrawableCompat.wrap(drawable10);
            Drawable drawableMutate10 = drawable10.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate10, "mutate(...)");
            DrawableCompat.setTint(drawableMutate10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getArrowColorResId()));
            ImageView imageView19 = this.x;
            if (imageView19 != null) {
                imageView19.setImageDrawable(drawableMutate10);
            }
            ImageView imageView20 = this.z;
            if (imageView20 != null) {
                imageView20.setImageDrawable(drawableMutate10);
            }
            ImageView imageView21 = this.B;
            if (imageView21 != null) {
                imageView21.setImageDrawable(drawableMutate10);
            }
        }
        ImageView imageView22 = this.z;
        if (imageView22 != null) {
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(imageView22, "rotation", imageView22.getRotation(), 0.0f);
            objectAnimatorOfFloat10.setDuration(200L);
            objectAnimatorOfFloat10.start();
        }
        ImageView imageView23 = this.B;
        if (imageView23 != null) {
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(imageView23, "rotation", imageView23.getRotation(), 0.0f);
            objectAnimatorOfFloat11.setDuration(200L);
            objectAnimatorOfFloat11.start();
        }
        ImageView imageView24 = this.x;
        if (imageView24 != null) {
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(imageView24, "rotation", imageView24.getRotation(), 0.0f);
            objectAnimatorOfFloat12.setDuration(200L);
            objectAnimatorOfFloat12.start();
        }
        InterceptRadioButton interceptRadioButton7 = this.F;
        if (interceptRadioButton7 != null) {
            interceptRadioButton7.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f0615a1));
        }
        InterceptRadioButton interceptRadioButton8 = this.E;
        if (interceptRadioButton8 == null) {
            return;
        }
        interceptRadioButton8.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f0615a1));
    }

    @Override // X.C15LU
    public void onPermissionEvent(int i, String str) {
        C20546815Lj.onPermissionEvent(this, i, str);
    }

    @Override // X.C15LU
    public final void LIZ(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LJJLIIIJ();
    }

    public static void LJJJJZI(View view, boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        if (z) {
            if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
                viewPropertyAnimatorAnimate2.rotation(180.0f);
                viewPropertyAnimatorAnimate2.setDuration(300L);
                viewPropertyAnimatorAnimate2.start();
                return;
            }
            return;
        }
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.rotation(0.0f);
        viewPropertyAnimatorAnimate.setDuration(200L);
        viewPropertyAnimatorAnimate.start();
    }

    public static void LJJJZ(DitoPoiCollectFilterView ditoPoiCollectFilterView, View view) {
        String simpleName;
        ditoPoiCollectFilterView.getClass();
        if (view != null) {
            int id = view.getId();
            if (id != R.id.tvn && id != R.id.tvo) {
                if (id != R.id.tvl && id != R.id.tvm) {
                    if (id == R.id.tvp || id == R.id.tvq) {
                        if (3 == ditoPoiCollectFilterView.G) {
                            ditoPoiCollectFilterView.LJJJLIIL(0);
                        } else {
                            ditoPoiCollectFilterView.LJJJLIIL(3);
                        }
                    }
                } else if (2 == ditoPoiCollectFilterView.G) {
                    ditoPoiCollectFilterView.LJJJLIIL(0);
                } else {
                    ditoPoiCollectFilterView.LJJJLIIL(2);
                }
            } else if (1 == ditoPoiCollectFilterView.G) {
                ditoPoiCollectFilterView.LJJJLIIL(0);
            } else {
                ditoPoiCollectFilterView.LJJJLIIL(1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(ditoPoiCollectFilterView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectFilterView", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectFilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoPoiCollectFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8944J = -1;
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(context, this, 16));
    }
}
