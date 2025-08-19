package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import X.C0R66;
import X.C0SOF;
import X.C1373670lk2;
import X.C1386110m46;
import X.C1386130m48;
import X.C1396080mKB;
import X.C1396090mKC;
import X.C1396110mKE;
import X.C1396220mKP;
import X.C1396270mKU;
import X.C1748690vUu;
import X.C2274461DtZ;
import X.C706770RhA;
import X.C730180Sdp;
import X.C730230Sdu;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushStrokePreview;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EnableBrushPopwindowOpt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CenterLayoutManager;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushBottomItemView;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushColorBottomItemView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniBrushSceneV2 extends UIScene<C1396220mKP, C1396090mKC> {
    public final ValueAnimator A;
    public final ValueAnimator B;
    public C730180Sdp C;
    public final C1396270mKU D;
    public float E;
    public final Lazy F;
    public ViewGroup a;
    public ViewGroup b;
    public TextView c;
    public TextView d;
    public BrushBottomItemView e;
    public BrushBottomItemView f;
    public BrushColorBottomItemView g;
    public BrushBottomItemView h;
    public BrushBottomItemView i;
    public BrushBottomItemView j;
    public FrameLayout k;
    public BrushZoomView l;

    /* renamed from: m, reason: collision with root package name */
    public CircleSeekBar f13201m;
    public BrushStrokePreview n;
    public ImageView o;
    public ImageView p;
    public InterfaceC1386040m3z q;
    public InterfaceC1386040m3z r;
    public InterfaceC1386040m3z s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f13202t;
    public BrushListAdapter u;
    public boolean v;
    public boolean w;
    public boolean x;
    public Surface y;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 868));

    public final void LLJJIJIIJIL() {
        InterfaceC1386040m3z interfaceC1386040m3z = this.q;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.dismiss();
        }
        InterfaceC1386040m3z interfaceC1386040m3z2 = this.s;
        if (interfaceC1386040m3z2 != null) {
            interfaceC1386040m3z2.dismiss();
        }
        InterfaceC1386040m3z interfaceC1386040m3z3 = this.r;
        if (interfaceC1386040m3z3 != null) {
            interfaceC1386040m3z3.dismiss();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        TextureView zoomSurface;
        super.onDestroyView();
        Surface surface = this.y;
        if (surface != null) {
            surface.release();
        }
        BrushZoomView brushZoomView = this.l;
        if (brushZoomView != null && (zoomSurface = brushZoomView.getZoomSurface()) != null) {
            zoomSurface.setSurfaceTextureListener(null);
        }
    }

    public final void LLJJIJIL() {
        BrushBottomItemView brushBottomItemView = this.h;
        if (brushBottomItemView != null) {
            brushBottomItemView.setBackground(R.color.transparent);
        }
        BrushBottomItemView brushBottomItemView2 = this.i;
        if (brushBottomItemView2 != null) {
            brushBottomItemView2.setBackground(R.color.transparent);
        }
        BrushBottomItemView brushBottomItemView3 = this.j;
        if (brushBottomItemView3 != null) {
            brushBottomItemView3.setBackground(R.color.transparent);
        }
        BrushBottomItemView brushBottomItemView4 = this.e;
        if (brushBottomItemView4 != null) {
            brushBottomItemView4.setBackground(R.color.transparent);
        }
        BrushBottomItemView brushBottomItemView5 = this.h;
        if (brushBottomItemView5 != null) {
            brushBottomItemView5.E1();
        }
        BrushBottomItemView brushBottomItemView6 = this.i;
        if (brushBottomItemView6 != null) {
            brushBottomItemView6.E1();
        }
        BrushBottomItemView brushBottomItemView7 = this.j;
        if (brushBottomItemView7 != null) {
            brushBottomItemView7.E1();
        }
        BrushBottomItemView brushBottomItemView8 = this.e;
        if (brushBottomItemView8 != null) {
            brushBottomItemView8.E1();
        }
    }

    public InfiniBrushSceneV2() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        this.A = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        this.B = valueAnimatorOfFloat2;
        this.D = new C1396270mKU();
        this.E = 1.0f;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 848));
    }

    public final void LLJJL(Float f) {
        float fFloatValue;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = getUiStates().getState().LJFF / 100.0f;
        }
        BrushZoomView brushZoomView = this.l;
        if (brushZoomView != null) {
            brushZoomView.setRadius(((15 + (135 * fFloatValue)) / 2.0f) * this.E);
        }
    }

    public final void LLJJJIL(boolean z) {
        Float fValueOf = null;
        if (z) {
            this.A.cancel();
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                fValueOf = Float.valueOf(viewGroup.getAlpha());
            }
            Intrinsics.checkNotNull(fValueOf);
            if (fValueOf.floatValue() < 1.0f) {
                this.B.addUpdateListener(new AUListenerS213S0100000_29(this, 111));
                this.B.start();
                return;
            }
            return;
        }
        this.B.cancel();
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 != null) {
            fValueOf = Float.valueOf(viewGroup2.getAlpha());
        }
        Intrinsics.checkNotNull(fValueOf);
        if (fValueOf.floatValue() <= 0.0f) {
            return;
        }
        this.A.addUpdateListener(new AUListenerS213S0100000_29(this, 112));
        this.A.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJJJ(boolean z) {
        boolean z2;
        InterfaceC1386040m3z interfaceC1386040m3z;
        BrushBottomItemView brushBottomItemView = this.e;
        if (brushBottomItemView != null) {
            brushBottomItemView.E1();
        }
        List<C1396110mKE> dataList = getUiActions().LJI.invoke();
        if (dataList == null) {
            dataList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.q == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if ((z2 || this.v) && C1748690vUu.LIZIZ(dataList)) {
            this.v = false;
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.__res_0x7f0d29e3, (ViewGroup) null);
            int iMin = Math.min(C706770RhA.LJIIIZ(getActivity()) - C0SOF.LIZ(48), (dataList.size() * C0SOF.LIZ(44)) + C0SOF.LIZ(20));
            Intrinsics.checkNotNull(viewInflate);
            this.f13202t = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wau);
            CenterLayoutManager centerLayoutManager = new CenterLayoutManager(getActivity(), 0, false);
            RecyclerView recyclerView = this.f13202t;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(centerLayoutManager);
            }
            BrushListAdapter brushListAdapter = new BrushListAdapter(new ALambdaS913S0100000_29(this, 680), getUiActions().LJIJJ);
            this.u = brushListAdapter;
            brushListAdapter.c = dataList;
            brushListAdapter.notifyDataSetChanged();
            RecyclerView recyclerView2 = this.f13202t;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.u);
            }
            RecyclerView recyclerView3 = this.f13202t;
            if (recyclerView3 != null && (layoutParams = recyclerView3.getLayoutParams()) != null) {
                layoutParams.width = iMin;
            }
            RecyclerView recyclerView4 = this.f13202t;
            if (recyclerView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView4, layoutParams);
            }
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            C1386130m48 c1386130m48 = new C1386130m48();
            c1386130m48.LIZ.LIZLLL = false;
            c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060728));
            c1386130m48.LIZ.LIZIZ = Long.MIN_VALUE;
            c1386130m48.LIZLLL(viewInflate);
            c1386130m48.LIZ.LJIIJ = iMin;
            c1386130m48.LIZ.LJIIJJI = (int) UIUtils.dip2Px(64.0f);
            boolean z3 = !EnableBrushPopwindowOpt.LIZ();
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LJ = z3;
            c1386110m46.LJJIIJ = true;
            c1386110m46.LJJ = new InterfaceC1386190m4E() { // from class: X.0mK8
                @Override // X.InterfaceC1386190m4E
                public final void bubbleDismiss() {
                    int i = DuxPopoverLayout.C;
                    DuxPopoverLayout.F = C0SOF.LIZ(40);
                    DuxPopoverLayout.G = C0SOF.LIZ(42);
                }
            };
            this.q = CreativeStylePopoverFactory.LIZ(activityRequireActivity, 1609, c1386130m48);
        }
        InterfaceC1386040m3z interfaceC1386040m3z2 = this.q;
        if (interfaceC1386040m3z2 != null && !interfaceC1386040m3z2.isShowing()) {
            if (EnableBrushPopwindowOpt.LIZ() && (interfaceC1386040m3z = this.q) != null) {
                interfaceC1386040m3z.LIZJ();
            }
            InterfaceC1386040m3z interfaceC1386040m3z3 = this.q;
            if (interfaceC1386040m3z3 != null) {
                BrushBottomItemView brushBottomItemView2 = this.e;
                Intrinsics.checkNotNull(brushBottomItemView2);
                interfaceC1386040m3z3.LJIIJ(brushBottomItemView2, false, 0.0f, 0, C0SOF.LIZ(-12), false);
            }
            BrushListAdapter brushListAdapter2 = this.u;
            if (brushListAdapter2 != null) {
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                brushListAdapter2.c = dataList;
                brushListAdapter2.notifyDataSetChanged();
            }
            for (Object obj : dataList) {
                if (((C1396110mKE) obj).LIZJ) {
                    if (obj != null) {
                        RecyclerView recyclerView5 = this.f13202t;
                        if (recyclerView5 != null) {
                            recyclerView5.smoothScrollToPosition(dataList.indexOf(obj));
                        }
                        getUiActions().LJII.invoke(obj, Boolean.TRUE, Boolean.valueOf(z), Boolean.FALSE);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        BrushBottomItemView brushBottomItemView;
        BrushBottomItemView brushBottomItemView2;
        TextureView zoomSurface;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.exk);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.exj);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1s__res_0x7f0ab4c9);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1s__res_0x7f0ab4c8);
        this.e = (BrushBottomItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5s);
        this.f = (BrushBottomItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b64);
        this.g = (BrushColorBottomItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b6h);
        this.h = (BrushBottomItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b4g);
        this.i = (BrushBottomItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b8o);
        this.j = (BrushBottomItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b7y);
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ivw);
        this.l = (BrushZoomView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cbx);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mob);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.moa);
        BrushStrokePreview brushStrokePreview = (BrushStrokePreview) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cby);
        this.n = brushStrokePreview;
        if (brushStrokePreview != null) {
            brushStrokePreview.setInNewBrush(true);
        }
        BrushZoomView brushZoomView = this.l;
        if (brushZoomView != null && (zoomSurface = brushZoomView.getZoomSurface()) != null) {
            zoomSurface.setSurfaceTextureListener((TextureView.SurfaceTextureListener) this.z.getValue());
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C2274461DtZ.LIZ(activityRequireActivity, new ALambdaS860S0100000_29(this, 854));
        TextView textView = this.c;
        if (textView != null) {
            C1373670lk2.LIZLLL(textView, new ALambdaS860S0100000_29(this, 855));
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            C1373670lk2.LIZLLL(textView2, new ALambdaS860S0100000_29(this, 856));
        }
        BrushBottomItemView brushBottomItemView3 = this.e;
        if (brushBottomItemView3 != null) {
            C1373670lk2.LIZLLL(brushBottomItemView3, new ALambdaS860S0100000_29(this, 859));
        }
        BrushBottomItemView brushBottomItemView4 = this.f;
        if (brushBottomItemView4 != null) {
            C1373670lk2.LIZLLL(brushBottomItemView4, new ALambdaS860S0100000_29(this, 860));
        }
        BrushColorBottomItemView brushColorBottomItemView = this.g;
        if (brushColorBottomItemView != null) {
            C1373670lk2.LIZLLL(brushColorBottomItemView, new ALambdaS860S0100000_29(this, 861));
        }
        BrushBottomItemView brushBottomItemView5 = this.h;
        if (brushBottomItemView5 != null) {
            C1373670lk2.LIZLLL(brushBottomItemView5, new ALambdaS860S0100000_29(this, 864));
        }
        BrushBottomItemView brushBottomItemView6 = this.i;
        if (brushBottomItemView6 != null) {
            C1373670lk2.LIZLLL(brushBottomItemView6, new ALambdaS860S0100000_29(this, 867));
        }
        BrushBottomItemView brushBottomItemView7 = this.j;
        if (brushBottomItemView7 != null) {
            C1373670lk2.LIZLLL(brushBottomItemView7, new ALambdaS860S0100000_29(this, 851));
        }
        ImageView imageView = this.o;
        if (imageView != null) {
            C1373670lk2.LIZLLL(imageView, new ALambdaS860S0100000_29(this, 852));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView2, new View.OnLongClickListener() { // from class: X.052E
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C052E.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(C052E c052e, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c052e.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.ui.InfiniBrushSceneV2$initView$12", "com_ss_android_ugc_aweme_tools_infini_brush_ui_InfiniBrushSceneV2$initView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c052e.a.getUiActions().LJIILL.invoke();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        ImageView imageView3 = this.p;
        if (imageView3 != null) {
            C1373670lk2.LIZLLL(imageView3, new ALambdaS860S0100000_29(this, 853));
        }
        C730230Sdu c730230Sdu = new C730230Sdu();
        NLEEditor nLEEditorInvoke = getUiActions().LIZ.invoke();
        if (nLEEditorInvoke == null) {
            nLEEditorInvoke = new NLEEditor();
        }
        c730230Sdu.LJ = nLEEditorInvoke;
        c730230Sdu.LJIIL = getUiActions().LIZJ.invoke();
        c730230Sdu.LIZIZ = false;
        c730230Sdu.LIZIZ("material_brush", this.D);
        FragmentActivity activity = SceneExtensionsKt.LJ(this);
        Intrinsics.checkNotNullParameter(activity, "activity");
        c730230Sdu.LIZJ = activity;
        GestureScene scene = GestureScene.BRUSH;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c730230Sdu.LJI = scene;
        ViewModelStoreOwner viewModeStoreOwner = C0R66.LJIIJ(SceneExtensionsKt.LJ(this), this);
        Intrinsics.checkNotNullParameter(viewModeStoreOwner, "viewModeStoreOwner");
        c730230Sdu.LJFF = viewModeStoreOwner;
        LifecycleOwner lifecycleOwner = C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this));
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        c730230Sdu.LJIILIIL = lifecycleOwner;
        C730180Sdp c730180SdpLIZ = c730230Sdu.LIZ();
        this.C = c730180SdpLIZ;
        FrameLayout frameLayout = this.k;
        Intrinsics.checkNotNull(frameLayout);
        c730180SdpLIZ.LJ(frameLayout);
        C730180Sdp c730180Sdp = this.C;
        if (c730180Sdp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPanel");
            c730180Sdp = null;
        }
        c730180Sdp.LIZIZ("material_brush");
        C1396270mKU c1396270mKU = this.D;
        c1396270mKU.LJIIZILJ = new C1396080mKB(this);
        c1396270mKU.LJIJ = getUiActions().LIZLLL;
        if (getUiStates().getState().LJIILIIL && (brushBottomItemView2 = this.i) != null) {
            brushBottomItemView2.setVisibility(8);
        }
        if (getUiStates().getState().LJIILJJIL && (brushBottomItemView = this.h) != null) {
            brushBottomItemView.setVisibility(8);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396220mKP) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 685), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1396220mKP) obj).LJI);
            }
        }, null, new ALambdaS885S0100000_1(this, 285), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396220mKP) obj).LJII;
            }
        }, null, new ALambdaS901S0100000_17(this, 415), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396220mKP) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 686), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1396220mKP) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 681), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1396220mKP) obj).LJIIIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 682), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1396220mKP) obj).LJIIJ);
            }
        }, null, new ALambdaS904S0100000_20(this, 336), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396220mKP) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 683), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2$initStatus$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396220mKP) obj).LJIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 684), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d36, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
