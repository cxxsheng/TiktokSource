package com.ss.android.ugc.aweme.closefriends.runtime.textsticker;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C04AB;
import X.C05U6;
import X.C08TP;
import X.C08TQ;
import X.C0GX6;
import X.C0SW2;
import X.C0T36;
import X.C0T3F;
import X.C0XNL;
import X.C1362970lSm;
import X.C1371290lgC;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1371600lgh;
import X.C1372450li4;
import X.C1372460li5;
import X.C1372470li6;
import X.C1372480li7;
import X.C1372490li8;
import X.C1372510liA;
import X.C719500S4b;
import X.C730400SeB;
import X.C738060SqX;
import X.InterfaceC1371310lgE;
import X.InterfaceC1371590lgg;
import X.InterfaceC1372180lhd;
import X.InterfaceC1372440li3;
import X.InterfaceC1372570liG;
import X.InterfaceC1372640liN;
import X.InterfaceC1372650liO;
import X.InterfaceC835460WjF;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS635S0100000_29;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentTextSizeSlider;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import com.ss.ugc.android.editor.base.view.RoundedFrameLayout;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class MomentTextStickerEditor {
    public FragmentActivity LIZ;
    public InputMethodManager LIZIZ;
    public C1371600lgh LIZJ;
    public C1372480li7 LIZLLL;
    public KeyboardMonitor LJ;
    public FrameLayout LJI;
    public InterfaceC1372570liG LJII;
    public View LJIIIIZZ;
    public boolean LJIIJ;
    public final C1372470li6 LJFF = new InterfaceC1372650liO() { // from class: X.0li6
        /* JADX WARN: Removed duplicated region for block: B:100:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x0197  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x028d A[PHI: r13
          0x028d: PHI (r13v1 boolean) = (r13v0 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:209:0x028a, B:204:0x0282, B:206:0x0286] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:214:0x0291 A[PHI: r13 r14
          0x0291: PHI (r13v2 boolean) = (r13v1 boolean), (r13v4 boolean), (r13v4 boolean) binds: [B:212:0x028e, B:181:0x0241, B:183:0x0245] A[DONT_GENERATE, DONT_INLINE]
          0x0291: PHI (r14v1 boolean) = (r14v0 boolean), (r14v3 boolean), (r14v3 boolean) binds: [B:212:0x028e, B:181:0x0241, B:183:0x0245] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0050 A[PHI: r0
          0x0050: PHI (r0v96 int) = (r0v54 int), (r0v101 int) binds: [B:133:0x01a8, B:27:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x00fb  */
        @Override // X.InterfaceC1372650liO
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onKeyboardHeightChanged(int r17) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 740
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1372470li6.onKeyboardHeightChanged(int):void");
        }
    };
    public C730400SeB LJIIIZ = new C730400SeB(null, 2047);
    public int LJIIJJI = -1;
    public volatile MomentTextStickerEditorStatus LJIIL = MomentTextStickerEditorStatus.HAS_HIDDEN;

    public final void LIZ() {
        IBinder windowToken;
        InputMethodManager inputMethodManager;
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null && (windowToken = frameLayout.getWindowToken()) != null && (inputMethodManager = this.LIZIZ) != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public final boolean LIZLLL() {
        int i = C1372510liA.LIZ[this.LJIIL.ordinal()];
        if (i != 2 && i != 3) {
            this.LJIIL = MomentTextStickerEditorStatus.NEED_BLOCK;
            ThreadExtensionKt.LIZLLL(500L, new ALambdaS860S0100000_29(this, CameraPositionSearchWaitTime.DEFAULT));
            return false;
        }
        return true;
    }

    public final void LIZJ(C730400SeB initData) {
        int i;
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(initData, "initData");
        FragmentActivity fragmentActivity = this.LIZ;
        if (fragmentActivity != null && (window2 = fragmentActivity.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            i = attributes.softInputMode;
        } else {
            i = -1;
        }
        this.LJIIJJI = i;
        FragmentActivity fragmentActivity2 = this.LIZ;
        if (fragmentActivity2 != null && (window = fragmentActivity2.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        this.LJIIJ = false;
        this.LJIIIZ = initData;
        C1371600lgh c1371600lgh = this.LIZJ;
        if (c1371600lgh != null) {
            c1371600lgh.a = initData;
        }
        KeyboardMonitor keyboardMonitor = this.LJ;
        if (keyboardMonitor != null) {
            keyboardMonitor.LIZ(this.LJFF);
        }
        InputMethodManager inputMethodManager = this.LIZIZ;
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0liE] */
    public final void LIZIZ(FragmentActivity activity, FrameLayout container) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        MomentTextStickerEditText momentTextStickerEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ColorSelectLayout colorSelectLayout;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        final MomentTextStickerFontController momentTextStickerFontController;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        MomentTextSizeSlider momentTextSizeSlider;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = activity;
        this.LJI = container;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.LIZIZ = (InputMethodManager) systemService;
        this.LJ = C0GX6.LIZ(activity);
        activity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0liC
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                KeyboardMonitor keyboardMonitor;
                KeyboardMonitor keyboardMonitor2;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_RESUME && (keyboardMonitor2 = this.a.LJ) != null) {
                    keyboardMonitor2.LJI();
                }
                if (event == Lifecycle.Event.ON_DESTROY && (keyboardMonitor = this.a.LJ) != null) {
                    keyboardMonitor.LJFF();
                }
            }
        });
        final C1372480li7 c1372480li7 = new C1372480li7();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d261b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        c1372480li7.LJFF = (C1371600lgh) ViewModelProviders.of(activity).get(C1371600lgh.class);
        c1372480li7.LIZ = viewGroup2;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = c1372480li7.LIZ;
        RoundedFrameLayout roundedFrameLayout = null;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._3_d_res_0x7f0ac440);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        c1372480li7.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup4 = c1372480li7.LIZ;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.input_layout);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        c1372480li7.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup5 = c1372480li7.LIZ;
        if (viewGroup5 != null && (momentTextStickerEditText = (MomentTextStickerEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.fpt)) != null) {
            momentTextStickerEditText.setFontSize((int) (momentTextStickerEditText.getTextSize() / momentTextStickerEditText.getResources().getDisplayMetrics().scaledDensity));
        } else {
            momentTextStickerEditText = null;
        }
        c1372480li7.LIZIZ = momentTextStickerEditText;
        ViewGroup viewGroup6 = c1372480li7.LIZ;
        if (viewGroup6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.b5b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        c1372480li7.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup7 = c1372480li7.LIZ;
        if (viewGroup7 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.si3);
        } else {
            viewGroup = null;
        }
        c1372480li7.LJIIL = viewGroup;
        C1371600lgh c1371600lgh = c1372480li7.LJFF;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.xz1);
        MomentTextStickerEditText momentTextStickerEditText2 = c1372480li7.LIZIZ;
        View view = c1372480li7.LJIIIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup8 = c1372480li7.LIZ;
        if (viewGroup8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id._0dv_res_0x7f0aabff)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(0);
            ViewGroup viewGroup9 = c1372480li7.LIZ;
            if (viewGroup9 != null) {
                momentTextSizeSlider = (MomentTextSizeSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id._0du_res_0x7f0aabfe);
            } else {
                momentTextSizeSlider = null;
            }
            c1372480li7.LJIIJJI = momentTextSizeSlider;
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            MomentTextSizeSlider momentTextSizeSlider2 = c1372480li7.LJIIJJI;
            if (momentTextSizeSlider2 != null) {
                if (layoutParams2.startToStart != 0) {
                    z = true;
                } else {
                    z = false;
                }
                momentTextSizeSlider2.setAttachToRight(z);
            }
        }
        MomentTextSizeSlider momentTextSizeSlider3 = c1372480li7.LJIIJJI;
        if (momentTextSizeSlider3 != null) {
            momentTextSizeSlider3.setMobCallback(new ALambdaS966S0100000_29(c1372480li7, 14));
        }
        if (c1371600lgh != null && momentTextStickerEditText2 != null && imageView2 != null) {
            C1371600lgh c1371600lgh2 = c1372480li7.LJFF;
            if (c1371600lgh2 != null) {
                final C1372450li4 c1372450li4 = new C1372450li4(momentTextStickerEditText2, c1371600lgh2);
                c1372450li4.LIZJ = imageView2;
                imageView2.setVisibility(0);
                ImageView imageView3 = c1372450li4.LIZJ;
                if (imageView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0li2
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
                        @Override // X.AbstractViewOnClickListenerC693200R0x
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(android.view.View r11) {
                            /*
                                r10 = this;
                                java.lang.String r0 = "v"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                                X.0li4 r9 = r1
                                X.0lgh r0 = r9.LIZIZ
                                X.0SeB r0 = r0.a
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = r0.LJIIJ
                                int[] r8 = X.C1361430lQI.LIZ
                                int r0 = r0.ordinal()
                                r0 = r8[r0]
                                r5 = 4
                                r6 = 3
                                r4 = 2
                                r3 = 1
                                if (r0 == r3) goto L74
                                if (r0 == r4) goto L71
                                if (r0 == r6) goto L6e
                                if (r0 == r5) goto L6b
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r7 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_COLOR
                            L23:
                                X.0lgh r2 = r9.LIZIZ
                                kotlin.jvm.internal.ALambdaS913S0100000_29 r1 = new kotlin.jvm.internal.ALambdaS913S0100000_29
                                r0 = 276(0x114, float:3.87E-43)
                                r1.<init>(r7, r0)
                                r2.Yk1(r1)
                                r9.LIZ()
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText r2 = r9.LIZ
                                X.0lgh r0 = r9.LIZIZ
                                X.0SeB r0 = r0.a
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r1 = r0.LJIIJ
                                int r0 = r0.LJ
                                r2.LIZJ(r0, r1)
                                X.0li4 r2 = r1
                                X.0lgh r0 = r2.LIZIZ
                                X.0SeB r0 = r0.a
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = r0.LJIIJ
                                int r0 = r0.ordinal()
                                r1 = r8[r0]
                                if (r1 == r3) goto L69
                                if (r1 == r4) goto L67
                                if (r1 == r6) goto L65
                                if (r1 == r5) goto L59
                                r0 = 5
                                if (r1 != r0) goto L69
                                r5 = 2
                            L59:
                                X.0li3 r0 = r2.LIZLLL
                                if (r0 == 0) goto L60
                                r0.LIZ(r5)
                            L60:
                                X.0li4 r0 = r1
                                r0.LJ = r3
                                return
                            L65:
                                r5 = 1
                                goto L59
                            L67:
                                r5 = 3
                                goto L59
                            L69:
                                r5 = 0
                                goto L59
                            L6b:
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r7 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR
                                goto L23
                            L6e:
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r7 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR
                                goto L23
                            L71:
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r7 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR
                                goto L23
                            L74:
                                com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r7 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR
                                goto L23
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1372430li2.LIZ(android.view.View):void");
                        }
                    });
                }
                c1372450li4.LIZ();
                C1362970lSm.LIZJ(c1372450li4.LIZJ);
                c1372480li7.LJIILLIIL = c1372450li4;
            }
            c1372480li7.LJIILL = new MomentTextStickerFontController(momentTextStickerEditText2, c1372480li7.LJFF);
            C0T36.LJIIIIZZ().LJIIZILJ(activity, true);
            if (viewGroup != null && (momentTextStickerFontController = c1372480li7.LJIILL) != null) {
                C1372450li4 c1372450li42 = c1372480li7.LJIILLIIL;
                C1371290lgC c1371290lgCLIZ = C1371290lgC.LIZ(4, momentTextStickerFontController.LIZ.getContext());
                c1371290lgCLIZ.setItemRadius((int) C04AB.LIZ(c1371290lgCLIZ.getContext(), 26.0f));
                int iLIZIZ = (int) (C719500S4b.LIZIZ() * 8.0f);
                TextFontDrawableConfig textFontDrawableConfig = new TextFontDrawableConfig(-1, -1, 0, iLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(momentTextStickerFontController.LIZ.getResources(), R.color.__res_0x7f061c13));
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(momentTextStickerFontController.LIZ.getResources(), R.color.__res_0x7f06015d);
                c1371290lgCLIZ.setFontUIConfig(new TextFontTypeLayoutConfig((int) C04AB.LIZ(momentTextStickerFontController.LIZ.getContext(), 64.0f), (int) C04AB.LIZ(momentTextStickerFontController.LIZ.getContext(), 36.0f), textFontDrawableConfig, new TextFontDrawableConfig(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0, iLIZIZ, -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                c1371290lgCLIZ.LIZJ(C0T36.LJIIIIZZ().LJI());
                momentTextStickerFontController.LIZJ = c1371290lgCLIZ;
                momentTextStickerFontController.LJI = c1372450li42;
                viewGroup.addView(c1371290lgCLIZ);
                C1371290lgC c1371290lgC = momentTextStickerFontController.LIZJ;
                if (c1371290lgC != null) {
                    c1371290lgC.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerFontController$setFontTypeStyleListener$1
                        @Override // X.InterfaceC1371310lgE
                        public final void LIZ(C1371380lgL c1371380lgL) {
                            boolean z2;
                            if (c1371380lgL == null) {
                                return;
                            }
                            C1371370lgK.LIZLLL(new ALambdaS860S0100000_29(c1371380lgL, 201));
                            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                            momentTextStickerFontController.getClass();
                            int iLIZIZ2 = c0t36LJIIIIZZ.LIZIZ(4);
                            int editFontSize = momentTextStickerFontController.LIZ.getEditFontSize();
                            if (editFontSize > 0 && editFontSize != iLIZIZ2 && editFontSize != momentTextStickerFontController.LJ) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            MomentTextStickerFontController momentTextStickerFontController2 = momentTextStickerFontController;
                            String fileName = c1371380lgL.LJ;
                            Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                            momentTextStickerFontController2.getClass();
                            C0T36.LJIIIIZZ().LJIJ(4, fileName);
                            momentTextStickerFontController.LIZ(!z2);
                            InterfaceC1371590lgg interfaceC1371590lgg = momentTextStickerFontController.LIZLLL;
                            if (interfaceC1371590lgg != null) {
                                interfaceC1371590lgg.LIZIZ(c1371380lgL);
                            }
                            momentTextStickerFontController.LJII = true;
                        }
                    });
                }
                String string = ((C738060SqX) momentTextStickerFontController.LJFF.getValue()).LIZ.getString("last_selected_font_file_name_moment", "default");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C0T36.LJIIIIZZ().LJIJ(4, string);
                C1371370lgK.LJII(C0T36.LJIIIIZZ().LIZJ(4), C0T3F.LIZIZ, null);
                momentTextStickerFontController.LIZ(true);
                C05U6.LIZ(momentTextStickerFontController.LIZJ);
            }
        }
        ViewGroup viewGroup10 = c1372480li7.LIZ;
        if (viewGroup10 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.zjx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        c1372480li7.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ATListenerS635S0100000_29(c1372480li7, 4));
        }
        ViewGroup viewGroup11 = c1372480li7.LIZ;
        if (viewGroup11 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.d8a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        c1372480li7.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        final C1372460li5 c1372460li5 = new C1372460li5(c1372480li7.LIZIZ, c1372480li7.LJFF);
        ViewGroup viewGroup12 = c1372480li7.LIZ;
        if (viewGroup12 != null) {
            colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.d7__res_0x7f0a1f80);
        } else {
            colorSelectLayout = null;
        }
        c1372460li5.LIZJ = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setColorChangeListener(new InterfaceC1372180lhd() { // from class: com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerColorController$initView$1
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    TextStickerEditText.FillMode fillMode;
                    C730400SeB c730400SeB;
                    C1371600lgh c1371600lgh3 = c1372460li5.LIZIZ;
                    if (c1371600lgh3 != null) {
                        c1371600lgh3.Yk1(new ALambdaS43S0001000_29(i, 4));
                    }
                    C1372460li5 c1372460li52 = c1372460li5;
                    TextStickerEditText textStickerEditText = c1372460li52.LIZ;
                    if (textStickerEditText != null) {
                        C1371600lgh c1371600lgh4 = c1372460li52.LIZIZ;
                        if (c1371600lgh4 == null || (c730400SeB = c1371600lgh4.a) == null || (fillMode = c730400SeB.LJIIJ) == null) {
                            fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
                        }
                        textStickerEditText.LIZJ(i, fillMode);
                    }
                    C1372460li5 c1372460li53 = c1372460li5;
                    if (c1372460li53.LJ) {
                        c1372460li53.LJ = false;
                        return;
                    }
                    InterfaceC1372180lhd interfaceC1372180lhd = c1372460li53.LIZLLL;
                    if (interfaceC1372180lhd != null) {
                        interfaceC1372180lhd.LIZ(i);
                    }
                    c1372460li5.LJFF = true;
                }
            });
        }
        c1372480li7.LJIILIIL = c1372460li5;
        ViewGroup viewGroup13 = c1372480li7.LIZ;
        if (viewGroup13 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.mpp)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS42S0100000_4(c1372480li7, 171));
        }
        final C1372490li8 c1372490li8 = new C1372490li8(c1372480li7.LIZIZ, c1372480li7.LJFF);
        ViewGroup viewGroup14 = c1372480li7.LIZ;
        if (viewGroup14 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id.ajm);
        } else {
            imageView = null;
        }
        c1372490li8.LIZJ = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerAlignController$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, MomentTextStickerAlignController$initView$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(MomentTextStickerAlignController$initView$1 momentTextStickerAlignController$initView$1, View view2) {
                    String simpleName;
                    C730400SeB c730400SeB;
                    String string2;
                    Editable text;
                    C730400SeB c730400SeB2;
                    C1372490li8 c1372490li82 = c1372490li8;
                    C1371600lgh c1371600lgh3 = c1372490li82.LIZIZ;
                    if (c1371600lgh3 != null && (c730400SeB2 = c1371600lgh3.a) != null) {
                        int i = c730400SeB2.LIZIZ;
                        Ref.IntRef intRef = new Ref.IntRef();
                        int i2 = (i + 1) % 4;
                        intRef.element = i2;
                        if (i2 == 0) {
                            intRef.element = 1;
                        }
                        c1372490li82.LIZIZ.Yk1(new ALambdaS913S0100000_29(intRef, 273));
                    }
                    C1372490li8 c1372490li83 = c1372490li8;
                    C1371600lgh c1371600lgh4 = c1372490li83.LIZIZ;
                    if (c1371600lgh4 != null && (c730400SeB = c1371600lgh4.a) != null) {
                        int i3 = c730400SeB.LIZIZ;
                        TextStickerEditText textStickerEditText = c1372490li83.LIZ;
                        if (textStickerEditText == null || (text = textStickerEditText.getText()) == null || (string2 = text.toString()) == null) {
                            string2 = "";
                        }
                        c1372490li83.LIZ(i3, string2);
                        InterfaceC1372640liN interfaceC1372640liN = c1372490li83.LIZLLL;
                        if (interfaceC1372640liN != null) {
                            interfaceC1372640liN.LIZ(i3);
                        }
                    }
                    c1372490li8.LJ = true;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(momentTextStickerAlignController$initView$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerAlignController$initView$1", "com_ss_android_ugc_aweme_closefriends_runtime_textsticker_MomentTextStickerAlignController$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        c1372480li7.LJIILJJIL = c1372490li8;
        ViewGroup viewGroup15 = c1372480li7.LIZ;
        if (viewGroup15 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id.cfj);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        c1372480li7.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewGroup viewGroup16 = c1372480li7.LIZ;
        if (viewGroup16 != null) {
            roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup16, R.id.c2v);
        }
        c1372480li7.LJIIIIZZ = roundedFrameLayout;
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(C0SW2.LIZ(4.0f));
        }
        MomentTextStickerEditText momentTextStickerEditText3 = c1372480li7.LIZIZ;
        if (momentTextStickerEditText3 != null) {
            momentTextStickerEditText3.addTextChangedListener(new TextWatcher() { // from class: X.0li9
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    C730400SeB c730400SeB;
                    String string2;
                    Editable text;
                    C1372480li7 c1372480li72 = c1372480li7;
                    C1371600lgh c1371600lgh3 = c1372480li72.LJFF;
                    if (c1371600lgh3 != null && (c730400SeB = c1371600lgh3.a) != null) {
                        int i = c730400SeB.LIZIZ;
                        C1372490li8 c1372490li82 = c1372480li72.LJIILJJIL;
                        if (c1372490li82 != null) {
                            MomentTextStickerEditText momentTextStickerEditText4 = c1372480li72.LIZIZ;
                            if (momentTextStickerEditText4 == null || (text = momentTextStickerEditText4.getText()) == null || (string2 = text.toString()) == null) {
                                string2 = "";
                            }
                            c1372490li82.LIZ(i, string2);
                        }
                    }
                }
            });
        }
        this.LJIIIIZZ = viewGroup2;
        container.addView(viewGroup2);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1586);
        ViewGroup viewGroup17 = c1372480li7.LIZ;
        if (viewGroup17 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup17, aCListenerS40S0100000_2);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_22 = new ACListenerS40S0100000_2(this, 1587);
        View view2 = c1372480li7.LIZJ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, aCListenerS40S0100000_22);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_23 = new ACListenerS40S0100000_2(this, 1588);
        View view3 = c1372480li7.LJIIIZ;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, aCListenerS40S0100000_23);
        }
        final ?? r2 = new C08TQ() { // from class: X.0liE
            @Override // X.C08TQ
            public final void LIZ(Function1<? super String, Unit> done) {
                Intrinsics.checkNotNullParameter(done, "done");
                InterfaceC1372570liG interfaceC1372570liG = this.LIZ.LJII;
                if (interfaceC1372570liG != null) {
                    interfaceC1372570liG.LIZ(done);
                }
            }
        };
        View view4 = c1372480li7.LJII;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditorComponent$setOnChangeCanvasBgListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, MomentTextStickerEditorComponent$setOnChangeCanvasBgListener$1.class.getName());
                        LIZ(this, view5);
                    }
                }

                public static void LIZ(MomentTextStickerEditorComponent$setOnChangeCanvasBgListener$1 momentTextStickerEditorComponent$setOnChangeCanvasBgListener$1, View view5) {
                    String simpleName;
                    C08TQ c08tq = r2;
                    if (c08tq != null) {
                        c08tq.LIZ(new ALambdaS913S0100000_29(c1372480li7, 275));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(momentTextStickerEditorComponent$setOnChangeCanvasBgListener$1.toString());
                            sb.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerEditorComponent$setOnChangeCanvasBgListener$1", "com_ss_android_ugc_aweme_closefriends_runtime_textsticker_MomentTextStickerEditorComponent$setOnChangeCanvasBgListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        InterfaceC835460WjF interfaceC835460WjF = new InterfaceC835460WjF() { // from class: X.0liM
            @Override // X.InterfaceC835460WjF
            public final void onBackPressed() {
                this.LIZ.LJIIJ = true;
            }
        };
        MomentTextStickerEditText momentTextStickerEditText4 = c1372480li7.LIZIZ;
        if (momentTextStickerEditText4 != null) {
            momentTextStickerEditText4.setOnBackPressedListener(interfaceC835460WjF);
        }
        InterfaceC1372180lhd interfaceC1372180lhd = new InterfaceC1372180lhd() { // from class: X.0liJ
            @Override // X.InterfaceC1372180lhd
            public final void LIZ(int i) {
                InterfaceC1372570liG interfaceC1372570liG = this.LIZ.LJII;
                if (interfaceC1372570liG != null) {
                    interfaceC1372570liG.LIZJ(i);
                }
            }
        };
        C1372460li5 c1372460li52 = c1372480li7.LJIILIIL;
        if (c1372460li52 != null) {
            c1372460li52.LIZLLL = interfaceC1372180lhd;
        }
        InterfaceC1372640liN interfaceC1372640liN = new InterfaceC1372640liN() { // from class: X.0liK
            @Override // X.InterfaceC1372640liN
            public final void LIZ(int i) {
                InterfaceC1372570liG interfaceC1372570liG = this.LIZ.LJII;
                if (interfaceC1372570liG != null) {
                    interfaceC1372570liG.LJI(i);
                }
            }
        };
        C1372490li8 c1372490li82 = c1372480li7.LJIILJJIL;
        if (c1372490li82 != null) {
            c1372490li82.LIZLLL = interfaceC1372640liN;
        }
        c1372480li7.LJIIJ = new C08TP() { // from class: X.0liL
            @Override // X.C08TP
            public final void LIZ(boolean z2) {
                InterfaceC1372570liG interfaceC1372570liG = this.LIZ.LJII;
                if (interfaceC1372570liG != null) {
                    interfaceC1372570liG.LIZIZ(z2);
                }
            }
        };
        InterfaceC1371590lgg interfaceC1371590lgg = new InterfaceC1371590lgg() { // from class: X.0liH
            @Override // X.InterfaceC1371590lgg
            public final void LIZIZ(C1371380lgL type) {
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1372570liG interfaceC1372570liG = this.LIZ.LJII;
                if (interfaceC1372570liG != null) {
                    interfaceC1372570liG.LJFF(type);
                }
            }
        };
        MomentTextStickerFontController momentTextStickerFontController2 = c1372480li7.LJIILL;
        if (momentTextStickerFontController2 != null) {
            momentTextStickerFontController2.LIZLLL = interfaceC1371590lgg;
        }
        InterfaceC1372440li3 interfaceC1372440li3 = new InterfaceC1372440li3() { // from class: X.0liI
            @Override // X.InterfaceC1372440li3
            public final void LIZ(int i) {
                InterfaceC1372570liG interfaceC1372570liG = this.LIZ.LJII;
                if (interfaceC1372570liG != null) {
                    interfaceC1372570liG.LIZLLL(i);
                }
            }
        };
        C1372450li4 c1372450li43 = c1372480li7.LJIILLIIL;
        if (c1372450li43 != null) {
            c1372450li43.LIZLLL = interfaceC1372440li3;
        }
        this.LIZLLL = c1372480li7;
        this.LIZJ = (C1371600lgh) ViewModelProviders.of(activity).get(C1371600lgh.class);
    }
}
