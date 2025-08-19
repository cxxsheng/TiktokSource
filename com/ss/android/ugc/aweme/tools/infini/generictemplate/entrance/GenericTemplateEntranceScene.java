package com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance;

import O.O;
import X.C0UCC;
import X.C0UCJ;
import X.C1072340du1;
import X.C1249404nx;
import X.C759160TjT;
import X.InterfaceC1386040m3z;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.template.EnableMultiMaterialMusicBeatTemplateStyle;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class GenericTemplateEntranceScene extends UIScene<C0UCJ, C1249404nx> {
    public final CreationData a;
    public View b;
    public ViewGroup c;
    public RemoteImageView d;
    public DuxTextView e;
    public View f;
    public final C0UCC g;
    public View h;
    public View i;
    public RemoteImageView j;
    public DuxTextView k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13356m;
    public int n;
    public int o;
    public InterfaceC1386040m3z p;
    public boolean q;

    public final void LLJJJIL(boolean z) {
        int i = this.n;
        if (i == -1) {
            return;
        }
        if (z) {
            this.o = 4;
            if (i == 2) {
                LLJJIJIL(false);
                return;
            }
        } else {
            this.o = 3;
        }
        LLJJIJIL(z);
    }

    public GenericTemplateEntranceScene(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = creationData;
        this.g = new C0UCC("", "一键成片", false);
        this.l = ((Number) EnableMultiMaterialMusicBeatTemplateStyle.LIZ.getValue()).intValue();
        this.n = -1;
        this.o = -1;
    }

    public static void LLJJIJIIJIL(RemoteImageView remoteImageView) {
        if (remoteImageView != null) {
            remoteImageView.clearAnimation();
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(666L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setRepeatMode(1);
            remoteImageView.startAnimation(rotateAnimation);
        }
    }

    public final void LLJJJ(boolean z) {
        int i = 0;
        View view = null;
        if (ABManager.getInstance().getBooleanValue(true, "fix_template_feature_history_bug", 31744, true)) {
            View view2 = this.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
            } else {
                view = view2;
            }
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
        } else {
            view = view3;
        }
        if (!z) {
            i = 4;
        }
        view.setVisibility(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    public final void LLJJIJIL(boolean z) {
        Boolean boolValueOf;
        boolean z2;
        int i = 0;
        RemoteImageView remoteImageView = null;
        if (this.h == null) {
            if (this.l == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
            ViewGroup viewGroup = this.c;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceContainerRoot");
                viewGroup = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2e15, viewGroup, z2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z_g_res_0x7f0aab25);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mx8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.j = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.moz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.k = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View view = this.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 1149));
            DuxTextView duxTextView = this.k;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelBeat");
                duxTextView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 1150));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        if (this.l == 1) {
            if (z) {
                View view2 = this.b;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                    view2 = null;
                }
                if (view2.getVisibility() == 0) {
                    InterfaceC1386040m3z interfaceC1386040m3z = this.p;
                    if (interfaceC1386040m3z != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1386040m3z.isShowing());
                    } else {
                        boolValueOf = null;
                    }
                    if (!C759160TjT.LIZLLL(boolValueOf)) {
                        ?? r0 = this.b;
                        if (r0 == 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                        } else {
                            remoteImageView = r0;
                        }
                        TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0m42
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1386040m3z interfaceC1386040m3zLIZ;
                                GenericTemplateEntranceScene genericTemplateEntranceScene = this.a;
                                RemoteImageView remoteImageView2 = null;
                                if (genericTemplateEntranceScene.p == null) {
                                    View view3 = genericTemplateEntranceScene.i;
                                    if (view3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
                                        view3 = null;
                                    }
                                    view3.setVisibility(0);
                                    View view4 = this.a.i;
                                    if (view4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
                                        view4 = null;
                                    }
                                    view4.setBackgroundResource(R.drawable.__res_0x7f080b71);
                                    DuxTextView duxTextView2 = this.a.k;
                                    if (duxTextView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cancelBeat");
                                        duxTextView2 = null;
                                    }
                                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                                    GenericTemplateEntranceScene genericTemplateEntranceScene2 = this.a;
                                    Activity activity = genericTemplateEntranceScene2.getActivity();
                                    View view5 = this.a.h;
                                    if (activity != null && view5 != null) {
                                        C1386130m48 c1386130m48 = new C1386130m48();
                                        C1386110m46 c1386110m46 = c1386130m48.LIZ;
                                        c1386110m46.LJJIJ = false;
                                        c1386110m46.LJJIIJZLJL = true;
                                        c1386110m46.LJJIIZ = true;
                                        c1386130m48.LIZ.LJJIIZI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060587);
                                        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061c1b));
                                        c1386130m48.LIZ.LIZIZ = -1L;
                                        c1386130m48.LIZLLL(view5);
                                        C1386110m46 c1386110m462 = c1386130m48.LIZ;
                                        c1386110m462.LIZLLL = false;
                                        c1386110m462.LJJII = false;
                                        c1386110m462.LJIIZILJ = false;
                                        c1386110m462.LJ = false;
                                        interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1680, c1386130m48);
                                    } else {
                                        interfaceC1386040m3zLIZ = null;
                                    }
                                    genericTemplateEntranceScene2.p = interfaceC1386040m3zLIZ;
                                }
                                View view6 = this.a.b;
                                if (view6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                                    view6 = null;
                                }
                                if (view6.getWidth() > 0) {
                                    View view7 = this.a.b;
                                    if (view7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                                        view7 = null;
                                    }
                                    if (view7.getHeight() > 0) {
                                        GenericTemplateEntranceScene genericTemplateEntranceScene3 = this.a;
                                        InterfaceC1386040m3z interfaceC1386040m3z2 = genericTemplateEntranceScene3.p;
                                        if (interfaceC1386040m3z2 != null) {
                                            View view8 = genericTemplateEntranceScene3.b;
                                            if (view8 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                                                view8 = null;
                                            }
                                            interfaceC1386040m3z2.LJII(view8, 48, true, 0.0f, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        }
                                        RemoteImageView remoteImageView3 = this.a.j;
                                        if (remoteImageView3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("beatLoadingIcon");
                                        } else {
                                            remoteImageView2 = remoteImageView3;
                                        }
                                        GenericTemplateEntranceScene.LLJJIJIIJIL(remoteImageView2);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            RemoteImageView remoteImageView2 = this.j;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beatLoadingIcon");
            } else {
                remoteImageView = remoteImageView2;
            }
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29((View) remoteImageView, 985));
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.p;
            if (interfaceC1386040m3z2 == null) {
                return;
            }
            interfaceC1386040m3z2.dismiss();
            return;
        }
        if (z) {
            if (this.q) {
                return;
            }
            View view3 = this.i;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.b;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                view4 = null;
            }
            view4.setVisibility(8);
            if (QuickSwitchEditMultiMaterial.LIZ()) {
                View view5 = this.i;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
                    view5 = null;
                }
                view5.setBackgroundResource(R.drawable.__res_0x7f080b70);
            } else {
                View view6 = this.i;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
                    view6 = null;
                }
                view6.setBackgroundResource(R.drawable.__res_0x7f080b72);
            }
            RemoteImageView remoteImageView3 = this.j;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beatLoadingIcon");
            } else {
                remoteImageView = remoteImageView3;
            }
            LLJJIJIIJIL(remoteImageView);
            this.q = true;
            return;
        }
        this.q = false;
        RemoteImageView remoteImageView4 = this.j;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beatLoadingIcon");
            remoteImageView4 = null;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29((View) remoteImageView4, 985));
        View view7 = this.i;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
            view7 = null;
        }
        view7.setVisibility(8);
        ?? r02 = this.b;
        if (r02 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
        } else {
            remoteImageView = r02;
        }
        if (!this.f13356m) {
            i = 8;
        }
        remoteImageView.setVisibility(i);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_f_res_0x7f0aab24);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_e_res_0x7f0aab23);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mx5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._19l_res_0x7f0ab758);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DuxTextView duxTextView = this.e;
        View view2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceName");
            duxTextView = null;
        }
        duxTextView.setText(this.g.LIZIZ());
        String strLIZ = this.g.LIZ();
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (QuickSwitchEditMultiMaterial.LIZ()) {
                RemoteImageView remoteImageView = this.d;
                if (remoteImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entranceIcon");
                    remoteImageView = null;
                }
                AVFrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f0827d1);
            } else {
                RemoteImageView remoteImageView2 = this.d;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entranceIcon");
                    remoteImageView2 = null;
                }
                AVFrescoHelper.bindDrawableResource(remoteImageView2, R.drawable.__res_0x7f0827cf);
            }
        } else {
            RemoteImageView remoteImageView3 = this.d;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceIcon");
                remoteImageView3 = null;
            }
            AVFrescoHelper.bindImage(remoteImageView3, this.g.LIZ());
        }
        if (this.g.LIZJ()) {
            View view3 = this.f;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
                view3 = null;
            }
            view3.setVisibility(0);
        } else {
            View view4 = this.f;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
                view4 = null;
            }
            view4.setVisibility(8);
            DuxTextView duxTextView2 = this.e;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceName");
                duxTextView2 = null;
            }
            ViewExKt.updateMarginRight(duxTextView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view5 = this.b;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
            view5 = null;
        }
        ViewCompat.setAccessibilityDelegate(view5, new AccessibilityDelegateCompat() { // from class: X.0m43
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                info.setImportantForAccessibility(true);
                info.setContentDescription(this.a.g.LIZIZ());
            }
        });
        View view6 = this.f;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            view6 = null;
        }
        new StringBuilder();
        view6.setContentDescription(O.C(getString(R.string.__res_0x7f1114a8), this.g.LIZIZ()));
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            View view7 = this.b;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                view7 = null;
            }
            float f = 10;
            C1072340du1.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view7);
            View view8 = this.b;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                view8 = null;
            }
            view8.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view9 = this.b;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                view9 = null;
            }
            view9.setBackgroundResource(R.drawable.__res_0x7f080b70);
            RemoteImageView remoteImageView4 = this.d;
            if (remoteImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceIcon");
                remoteImageView4 = null;
            }
            remoteImageView4.setImageResource(R.drawable.__res_0x7f0827d1);
            RemoteImageView remoteImageView5 = this.d;
            if (remoteImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceIcon");
                remoteImageView5 = null;
            }
            remoteImageView5.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0827d1);
        }
        View view10 = this.b;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
            view10 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view10, new ACListenerS16S0200000_2(view10, this, 1147));
        View view11 = this.f;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        } else {
            view2 = view11;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 1148));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0UCJ) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 887), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0UCJ) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 888), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene.onViewCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0UCJ) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 635), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene.onViewCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0UCJ) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 885), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene.onViewCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0UCJ) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 886), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e14, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(0, 0, 0, DuxUnitExtensionKt.dp2px(23));
            }
            viewGroup.setPadding(0, DuxUnitExtensionKt.dp2px(60), 0, 0);
        }
        return viewGroup;
    }
}
