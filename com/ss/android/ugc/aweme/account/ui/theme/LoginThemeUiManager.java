package com.ss.android.ugc.aweme.account.ui.theme;

import X.C0V8G;
import X.C0VD0;
import X.C0VD9;
import X.C0VDA;
import X.C0VJ3;
import X.C0VJ5;
import X.C0VJ9;
import X.C0VK3;
import X.C0VLE;
import X.C1258404pP;
import X.C19839812d7;
import X.InterfaceC797910VBq;
import X.InterfaceC798150VCo;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.button.BackButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeResHelper;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeUiManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class LoginThemeUiManager implements InterfaceC797910VBq {
    public final BaseAccountFlowFragment LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public int LJ;
    public SmartImageView LJFF;
    public SmartImageView LJI;
    public CloseButton LJII;
    public BackButton LJIIIIZZ;
    public DuxTextView LJIIIZ;
    public TextView LJIIJ;
    public TextView LJIIJJI;
    public DuxAccountActionButton LJIIL;

    @Override // X.InterfaceC797910VBq
    public final SmartImageView LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC797910VBq
    public final boolean LIZ() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    public final String LJFF() {
        return (String) this.LIZJ.getValue();
    }

    public final void LJI() {
        LoginThemeResHelper.ImgArea imgArea;
        if (this.LJI != null) {
            if (this.LIZ.KV()) {
                if (this.LIZ.u == 2) {
                    imgArea = LoginThemeResHelper.ImgArea.BACKGROUND_PAD_HORIZONTAL;
                } else {
                    imgArea = LoginThemeResHelper.ImgArea.BACKGROUND_PAD_VERTICAL;
                }
            } else {
                imgArea = LoginThemeResHelper.ImgArea.BACKGROUND;
            }
            LJIIIIZZ(this.LJI, imgArea, null);
        }
    }

    public final void LJII() {
        LoginThemeResHelper.ImgArea imgArea;
        if (!this.LIZ.KV() && C0V8G.LIZJ(this.LIZ)) {
            SmartImageView smartImageView = this.LJFF;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = this.LJFF;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(0);
        }
        if (this.LIZ.KV()) {
            if (this.LIZ.u == 2) {
                imgArea = LoginThemeResHelper.ImgArea.HEAD_PAD_HORIZONTAL;
            } else {
                imgArea = LoginThemeResHelper.ImgArea.HEAD_PAD_VERTICAL;
            }
        } else {
            imgArea = LoginThemeResHelper.ImgArea.HEAD;
        }
        LJIIIIZZ(this.LJFF, imgArea, new C0VJ9() { // from class: X.0VJ1
            @Override // X.C0VJ9
            public final void onFailed() {
            }

            @Override // X.C0VJ9
            public final void onSuccess() {
                LoginThemeUiManager loginThemeUiManager = this.LIZ;
                CloseButton closeButton = loginThemeUiManager.LJII;
                if (closeButton != null) {
                    closeButton.setButtonColor(C1258404pP.LIZIZ(LoginThemeResHelper.LIZ(loginThemeUiManager.LJFF()), "#ff000000"));
                }
                LoginThemeUiManager loginThemeUiManager2 = this.LIZ;
                BackButton backButton = loginThemeUiManager2.LJIIIIZZ;
                if (backButton != null) {
                    backButton.setLineColor(C1258404pP.LIZIZ(LoginThemeResHelper.LIZ(loginThemeUiManager2.LJFF()), "#ff000000"));
                    backButton.invalidate();
                }
                LoginThemeUiManager loginThemeUiManager3 = this.LIZ;
                DuxTextView duxTextView = loginThemeUiManager3.LJIIIZ;
                if (duxTextView != null) {
                    duxTextView.setTextColor(C1258404pP.LIZIZ(LoginThemeResHelper.LIZIZ(loginThemeUiManager3.LJFF()), "#161823"));
                }
            }
        });
    }

    @Override // X.InterfaceC797910VBq
    public final void LIZJ() {
        Context context;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0VJ3 c0vj3LIZJ;
        FragmentActivity activity = this.LIZ.getActivity();
        boolean z = false;
        if (activity != null) {
            Window window = activity.getWindow();
            if (window != null) {
                window.setStatusBarColor(0);
            }
            int iOV = this.LIZ.OV();
            Window window2 = activity.getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, iOV);
            }
        }
        if (LIZ()) {
            FragmentActivity activity2 = this.LIZ.getActivity();
            if (activity2 != null) {
                String themeId = LJFF();
                Intrinsics.checkNotNullParameter(themeId, "themeId");
                C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
                if (c0vj5 != null && (c0vj3LIZJ = c0vj5.LIZJ()) != null && c0vj3LIZJ.LJII() == 0) {
                    z = true;
                }
                Window window3 = activity2.getWindow();
                if (window3 != null) {
                    C0VK3.LIZ(window3, z);
                }
            }
            if (Intrinsics.areEqual(this.LIZ.getPanelType(), "fullscreen") && (context = this.LIZ.getContext()) != null) {
                AccountHeaderView accountHeaderView = this.LIZ.A;
                ViewGroup.LayoutParams layoutParams = null;
                if (accountHeaderView != null) {
                    layoutParams = accountHeaderView.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = C19839812d7.LIZIZ(context);
                    return;
                }
                return;
            }
            return;
        }
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        View view = baseAccountFlowFragment.B;
        if (view != null) {
            view.setBackgroundColor(baseAccountFlowFragment.WV());
        }
        FragmentActivity activity3 = this.LIZ.getActivity();
        if (activity3 == null) {
            return;
        }
        int iWV = this.LIZ.WV();
        if (iWV != 0 && ColorUtils.calculateLuminance(iWV) > 0.5d) {
            z = true;
        }
        Window window4 = activity3.getWindow();
        if (window4 == null) {
            return;
        }
        C0VK3.LIZ(window4, z);
    }

    @Override // X.InterfaceC797910VBq
    public final void onOrientationChange(int i) {
        if (this.LJ == i) {
            return;
        }
        this.LJ = i;
        LJII();
        LJI();
    }

    public LoginThemeUiManager(BaseAccountFlowFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 384));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 386));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 385));
        this.LJ = 1;
    }

    @Override // X.InterfaceC797910VBq
    public final int LIZLLL(FragmentActivity fragmentActivity) {
        ViewGroup.LayoutParams layoutParams;
        if (this.LIZ.KV()) {
            SmartImageView smartImageView = this.LJFF;
            if (smartImageView != null && (layoutParams = smartImageView.getLayoutParams()) != null) {
                return layoutParams.height;
            }
            return 0;
        }
        return (int) (ScreenUtils.getScreenWidth2(fragmentActivity) * 0.496f);
    }

    @Override // X.InterfaceC797910VBq
    public final void LJ(View root) {
        CloseButton closeView;
        BackButton backView;
        DuxTextView helpButton;
        C0VJ3 c0vj3LIZJ;
        String strLIZLLL;
        final String strLIZ;
        String strLIZIZ;
        String strLJIIIIZZ;
        DuxAccountActionButton duxAccountActionButton;
        final DuxAccountActionButton duxAccountActionButton2;
        TextView textView;
        C0VDA c0vdaLJFF;
        C0VD9 c0vd9LIZJ;
        TextView textView2;
        ViewGroup.LayoutParams layoutParams;
        ViewStub viewStub;
        SmartImageView smartImageView;
        ViewStub viewStub2;
        SmartImageView smartImageView2;
        Intrinsics.checkNotNullParameter(root, "root");
        ActivityResultCaller activityResultCaller = this.LIZ;
        if (!(activityResultCaller instanceof InterfaceC798150VCo)) {
            return;
        }
        String strLJIIIZ = null;
        C0VD0 c0vd0AC = ((InterfaceC798150VCo) activityResultCaller).AC();
        int i = c0vd0AC.LIZ;
        int i2 = c0vd0AC.LIZIZ;
        int i3 = c0vd0AC.LIZJ;
        int i4 = c0vd0AC.LIZLLL;
        int i5 = c0vd0AC.LJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) && (viewStub2 = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            View viewInflate = viewStub2.inflate();
            if (viewInflate instanceof SmartImageView) {
                smartImageView2 = (SmartImageView) viewInflate;
            } else {
                smartImageView2 = null;
            }
            this.LJI = smartImageView2;
        }
        SmartImageView smartImageView3 = this.LJI;
        if (smartImageView3 != null) {
            smartImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i2);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            View viewInflate2 = viewStub.inflate();
            if (viewInflate2 instanceof SmartImageView) {
                smartImageView = (SmartImageView) viewInflate2;
            } else {
                smartImageView = null;
            }
            this.LJFF = smartImageView;
        }
        SmartImageView smartImageView4 = this.LJFF;
        if (smartImageView4 != null) {
            smartImageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i4);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i5);
        DuxAccountActionButton duxAccountActionButton3 = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i3);
        AccountHeaderView accountHeaderView = this.LIZ.A;
        if (accountHeaderView != null) {
            closeView = accountHeaderView.getCloseView();
        } else {
            closeView = null;
        }
        this.LJII = closeView;
        AccountHeaderView accountHeaderView2 = this.LIZ.A;
        if (accountHeaderView2 != null) {
            backView = accountHeaderView2.getBackView();
        } else {
            backView = null;
        }
        this.LJIIIIZZ = backView;
        AccountHeaderView accountHeaderView3 = this.LIZ.A;
        if (accountHeaderView3 != null) {
            helpButton = accountHeaderView3.getHelpButton();
        } else {
            helpButton = null;
        }
        this.LJIIIZ = helpButton;
        this.LJIIJ = textView3;
        this.LJIIJJI = textView4;
        this.LJIIL = duxAccountActionButton3;
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        this.LJ = baseAccountFlowFragment.u;
        if (!baseAccountFlowFragment.KV()) {
            FragmentActivity activity = this.LIZ.getActivity();
            SmartImageView smartImageView5 = this.LJFF;
            if (smartImageView5 != null) {
                layoutParams = smartImageView5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (activity != null) {
                if (layoutParams != null) {
                    layoutParams.height = LIZLLL(activity);
                }
                if (smartImageView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView5, layoutParams);
                }
            }
        }
        if (((InterfaceC798150VCo) this.LIZ).lb() && (textView2 = this.LJIIJ) != null) {
            this.LIZ.NV(textView2, null);
        }
        LJII();
        LJI();
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 != null) {
            c0vj3LIZJ = c0vj5.LIZJ();
        } else {
            c0vj3LIZJ = null;
        }
        C0VJ5 c0vj52 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj52 != null && (c0vdaLJFF = c0vj52.LJFF()) != null && (c0vd9LIZJ = c0vdaLJFF.LIZJ()) != null) {
            strLIZLLL = c0vd9LIZJ.LIZLLL();
            strLIZ = c0vd9LIZJ.LIZ();
            strLIZIZ = c0vd9LIZJ.LIZIZ();
        } else {
            strLIZLLL = null;
            strLIZ = null;
            strLIZIZ = null;
        }
        if (c0vj3LIZJ != null) {
            strLJIIIIZZ = c0vj3LIZJ.LJIIIIZZ();
            strLJIIIZ = c0vj3LIZJ.LJIIIZ();
        } else {
            strLJIIIIZZ = null;
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(strLIZLLL) && (textView = this.LJIIJ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            CharSequence text = textView.getText();
            Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
            sb.append((String) text);
            sb.append(' ');
            sb.append(strLIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease.length() < 15) {
                textView.setText(strRelease);
            }
        }
        if (loaderUtil.isNotNullOrEmpty(strLIZ) && (duxAccountActionButton2 = this.LJIIL) != null) {
            TimonTransmit.android_view_View_post(duxAccountActionButton2, new Runnable() { // from class: X.0BjT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    CharSequence text2 = duxAccountActionButton2.getText();
                    Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type kotlin.String");
                    sb2.append((String) text2);
                    sb2.append(' ');
                    sb2.append(strLIZ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    if (duxAccountActionButton2.getPaint().measureText(strRelease2) < duxAccountActionButton2.getMeasuredWidth() - UnitUtils.dp2px(24.0d)) {
                        duxAccountActionButton2.LJ(strRelease2, strRelease2, null);
                    }
                }
            });
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ) && ((strLIZIZ == null || strLIZIZ.length() < 5) && (duxAccountActionButton = this.LJIIL) != null && ViewExtensionsKt.isVisibile(duxAccountActionButton))) {
            TextView textView5 = this.LJIIJJI;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            TextView textView6 = this.LJIIJJI;
            if (textView6 != null) {
                textView6.setText(strLIZIZ);
            }
            TextView textView7 = this.LJIIJJI;
            if (textView7 != null) {
                if (strLJIIIZ == null) {
                    strLJIIIZ = "";
                }
                textView7.setTextColor(C1258404pP.LIZIZ(strLJIIIZ, "#FE2C55"));
                Drawable background = textView7.getBackground();
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
                gradientDrawable.setColor(C1258404pP.LIZIZ(strLJIIIIZZ, "#FFEAEE"));
            }
        } else {
            TextView textView8 = this.LJIIJJI;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        }
        TextView textView9 = this.LJIIJ;
        if (textView9 != null) {
            if (this.LIZ.KV() || !C0V8G.LIZJ(this.LIZ)) {
                BaseAccountFlowFragment baseAccountFlowFragment2 = this.LIZ;
                BaseAccountFlowFragment baseAccountFlowFragment3 = this.LIZ;
                baseAccountFlowFragment2.G = new C0VLE(baseAccountFlowFragment3, this.LJFF, textView9, baseAccountFlowFragment3.A, C1258404pP.LIZIZ(LoginThemeResHelper.LIZ(LJFF()), "#ff000000"), C1258404pP.LIZIZ(LoginThemeResHelper.LIZIZ(LJFF()), "#161823"));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.lighten.loader.SmartImageView r12, final com.ss.android.ugc.aweme.account.ui.theme.LoginThemeResHelper.ImgArea r13, X.C0VJ9 r14) {
        /*
            r11 = this;
            r5 = r11
            java.lang.String r10 = r5.LJFF()
            kotlin.jvm.internal.ALambdaS903S0100000_19 r4 = new kotlin.jvm.internal.ALambdaS903S0100000_19
            r0 = 394(0x18a, float:5.52E-43)
            r1 = r14
            r4.<init>(r1, r0)
            r3 = r12
            if (r3 != 0) goto L16
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.invoke(r0)
            return
        L16:
            java.lang.String r0 = "themeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "imgArea"
            r9 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0VJ5 r0 = com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZLLL
            r2 = 0
            if (r0 == 0) goto L2a
            X.0VJ3 r2 = r0.LIZJ()
        L2a:
            int[] r1 = X.C0VJ2.LIZ
            int r0 = r9.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L3b;
                case 2: goto L42;
                case 3: goto L49;
                case 4: goto L50;
                case 5: goto L57;
                case 6: goto L5e;
                default: goto L35;
            }
        L35:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L3b:
            if (r2 == 0) goto L98
            java.lang.String r8 = r2.LIZLLL()
            goto L64
        L42:
            if (r2 == 0) goto L98
            java.lang.String r8 = r2.LJFF()
            goto L64
        L49:
            if (r2 == 0) goto L98
            java.lang.String r8 = r2.LJ()
            goto L64
        L50:
            if (r2 == 0) goto L98
            java.lang.String r8 = r2.LIZ()
            goto L64
        L57:
            if (r2 == 0) goto L98
            java.lang.String r8 = r2.LIZJ()
            goto L64
        L5e:
            if (r2 == 0) goto L98
            java.lang.String r8 = r2.LIZIZ()
        L64:
            if (r8 == 0) goto L98
            int r0 = r8.length()
            if (r0 == 0) goto L98
            long r6 = java.lang.System.currentTimeMillis()
            com.bytedance.lighten.core.LightenImageRequestBuilder r2 = com.bytedance.lighten.core.Lighten.load(r8)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r2.bitmapConfig(r0)
            r2.into(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LoginThemeUiManager-"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.callerId(r0)
            X.0VIz r3 = new X.0VIz
            r3.<init>()
            r2.display(r3)
            return
        L98:
            r1 = 1
            com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r0 = r5.LIZ
            java.lang.String r2 = r0.getEnterFrom()
            com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r0 = r5.LIZ
            java.lang.String r3 = r0.getEnterMethod()
            com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r0 = r5.LIZ
            java.lang.String r4 = r0.FV()
            r6 = 0
            r5 = 0
            java.lang.String r8 = r9.getType()
            X.C0VHP.LJIJJ(r1, r2, r3, r4, r5, r6, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.ui.theme.LoginThemeUiManager.LJIIIIZZ(com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.account.ui.theme.LoginThemeResHelper$ImgArea, X.0VJ9):void");
    }
}
