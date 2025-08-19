package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0T36;
import X.C0T3C;
import X.C0T3F;
import X.C0XNL;
import X.C1112680ex5;
import X.C1362970lSm;
import X.C1371280lgB;
import X.C1371290lgC;
import X.C1371370lgK;
import X.C1371380lgL;
import X.InterfaceC1371090lfs;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.CoverNewTextStyleEditLayout;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class CoverNewTextStyleEditLayout extends FrameLayout {
    public View a;
    public ColorSelectLayout b;
    public ImageView c;
    public ImageView d;
    public int e;
    public int f;
    public int g;
    public int h;
    public InterfaceC1371090lfs i;
    public C1371290lgC j;
    public ViewGroup k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13245m;
    public C1371280lgB n;
    public final C1371280lgB o;
    public int p;

    private final int getScene() {
        return 3;
    }

    public final C1371280lgB getMCurrentTextStyle$tools_creative_infini_edit_release() {
        return this.n;
    }

    public final int getStyleUpdateMode() {
        return this.p;
    }

    private final C1371280lgB getCurrentTextParamWithMode() {
        if (this.p == 1) {
            return this.o;
        }
        return this.n;
    }

    private final C1371280lgB getDefaultTextStyle() {
        return (C1371280lgB) this.f13245m.getValue();
    }

    public final ArrayList<C1371380lgL> getFontList() {
        return (ArrayList) this.l.getValue();
    }

    private final int getTextModeWithMode() {
        C1371280lgB c1371280lgB = this.o;
        if (this.p == 1) {
            if (c1371280lgB.LIZJ) {
                return 3;
            }
            int i = c1371280lgB.LIZIZ;
            if (i == 0) {
                return 0;
            }
            if (((i >> 24) & 255 & 255) == 255) {
                return 1;
            }
            return 2;
        }
        return this.e;
    }

    public final void LJ() {
        ImageView imageView;
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (imageView = this.d) != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f081cab);
                    return;
                }
                return;
            }
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                return;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f081c9e);
            return;
        }
        ImageView imageView3 = this.d;
        if (imageView3 == null) {
            return;
        }
        imageView3.setImageResource(R.drawable.__res_0x7f081ca5);
    }

    public final void LIZLLL() {
        ImageView imageView;
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (imageView = this.c) != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f081ca6);
                            return;
                        }
                        return;
                    }
                    ImageView imageView2 = this.c;
                    if (imageView2 == null) {
                        return;
                    }
                    imageView2.setImageResource(R.drawable.__res_0x7f081cac);
                    return;
                }
                ImageView imageView3 = this.c;
                if (imageView3 == null) {
                    return;
                }
                imageView3.setImageResource(R.drawable.__res_0x7f081cb5);
                return;
            }
            ImageView imageView4 = this.c;
            if (imageView4 == null) {
                return;
            }
            imageView4.setImageResource(R.drawable.__res_0x7f081c99);
            return;
        }
        ImageView imageView5 = this.c;
        if (imageView5 == null) {
            return;
        }
        imageView5.setImageResource(R.drawable.__res_0x7f081ca0);
    }

    public final void setStyleUpdateMode(int i) {
        this.p = i;
    }

    public final void setMCurrentTextStyle$tools_creative_infini_edit_release(C1371280lgB c1371280lgB) {
        Intrinsics.checkNotNullParameter(c1371280lgB, "<set-?>");
        this.n = c1371280lgB;
    }

    public final void setTextStyleChangeListener(InterfaceC1371090lfs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    public final void setAlignText(int i) {
        this.g = i;
        this.n.LJFF = i;
        LJ();
    }

    public final void setTextMode(int i) {
        this.e = i;
        LIZLLL();
        this.f = this.e;
    }

    public final int LIZ(int i) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0603d9);
        if (NewCoverEditResUtils.LJII(i)) {
            return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
    }

    public final void LIZIZ(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (this.p == 1) {
            LJI(currentTextParamWithMode, getTextModeWithMode(), this.h);
        }
        LJI(this.n, this.e, this.h);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.CoverNewTextStyleEditLayout", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_CoverNewTextStyleEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setForbidFontSelect(boolean z) {
        if (z) {
            C1371290lgC c1371290lgC = this.j;
            if (c1371290lgC != null) {
                c1371290lgC.setAlpha(0.34f);
            }
            C1371290lgC c1371290lgC2 = this.j;
            if (c1371290lgC2 != null) {
                c1371290lgC2.setItemClickable(false);
                return;
            }
            return;
        }
        C1371290lgC c1371290lgC3 = this.j;
        if (c1371290lgC3 != null) {
            c1371290lgC3.setAlpha(1.0f);
        }
        C1371290lgC c1371290lgC4 = this.j;
        if (c1371290lgC4 == null) {
            return;
        }
        c1371290lgC4.setItemClickable(true);
    }

    public final void LIZJ(C1371380lgL c1371380lgL) {
        if (C0T36.LJIIIIZZ().LJIILIIL()) {
            C1371370lgK.LJII(c1371380lgL, C0T3F.LIZIZ, null);
        }
        C0T36.LJIIIIZZ().LIZIZ(getScene());
        if (c1371380lgL != null) {
            if (!c1371380lgL.LIZ()) {
                if (this.f == TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag() || this.e != 0) {
                    this.f = this.e;
                    this.e = 0;
                }
                ImageView imageView = this.c;
                if (imageView != null) {
                    imageView.setAlpha(0.34f);
                }
                ImageView imageView2 = this.c;
                if (imageView2 != null) {
                    imageView2.setClickable(false);
                }
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    imageView3.setTag(Boolean.FALSE);
                }
            } else {
                if (this.f != TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag()) {
                    this.e = this.f;
                }
                ImageView imageView4 = this.c;
                if (imageView4 != null) {
                    imageView4.setAlpha(1.0f);
                }
                ImageView imageView5 = this.c;
                if (imageView5 != null) {
                    imageView5.setClickable(true);
                }
                ImageView imageView6 = this.c;
                if (imageView6 != null) {
                    imageView6.setTag(Boolean.TRUE);
                }
            }
        }
        String fileName = c1371380lgL.LJ;
        Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
        C0T36.LJIIIIZZ().LJIJ(getScene(), fileName);
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (Intrinsics.areEqual(c1371380lgL.LIZ, getCurrentTextParamWithMode().LJIIIIZZ)) {
            return;
        }
        if (this.p == 1) {
            LJFF(currentTextParamWithMode, c1371380lgL);
        }
        LJFF(this.n, c1371380lgL);
    }

    public static void LJFF(C1371280lgB c1371280lgB, C1371380lgL c1371380lgL) {
        String effectId;
        String str = c1371380lgL.LJIIJJI;
        if (str != null && FileUtils.LIZJ(str)) {
            Resource resource = c1371280lgB.LJII;
            if (resource != null) {
                resource.LJI(ResourceType.kResourceTypeFile);
            }
            Resource resource2 = c1371280lgB.LJII;
            if (resource2 != null) {
                resource2.LJFF(c1371380lgL.LJIIJJI);
            }
            c1371280lgB.LJIIIIZZ = c1371380lgL.LIZ;
            Effect effect = c1371380lgL.LJIILIIL;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            c1371280lgB.LJIIIZ = effectId;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverNewTextStyleEditLayout(Context context, AttributeSet attributeSet) throws Throwable {
        ImageView imageView;
        ViewGroup viewGroup;
        LinearLayout linearLayout;
        FrameLayout frameLayout;
        boolean zLIZJ;
        ImageView imageView2;
        ColorSelectLayout colorSelectLayout;
        ViewGroup viewGroup2;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        this.g = 1;
        this.h = -1;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(635));
        this.f13245m = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, this, 87));
        new C1371280lgB();
        this.n = C1371280lgB.LIZIZ(getDefaultTextStyle());
        this.o = new C1371280lgB();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0ab2, this, true);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xz1);
        } else {
            imageView = null;
        }
        this.c = imageView;
        View view2 = this.a;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jfs);
        } else {
            viewGroup = null;
        }
        View view3 = this.a;
        if (view3 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z_t_res_0x7f0aab32);
        } else {
            linearLayout = null;
        }
        View view4 = this.a;
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.jft);
        } else {
            frameLayout = null;
        }
        C1371290lgC c1371290lgCLIZ = C1371290lgC.LIZ(getScene(), getContext());
        this.j = c1371290lgCLIZ;
        c1371290lgCLIZ.setTag("tag_font_view");
        C1371290lgC c1371290lgC = this.j;
        if (c1371290lgC != null) {
            Lazy lazy = UtilsKt.LIZ;
            double d = 8;
            c1371290lgC.setFontUIConfig(new TextFontTypeLayoutConfig(UnitUtils.dp2px(68), UnitUtils.dp2px(32), new TextFontDrawableConfig(-1, 352321535, UnitUtils.dp2px(2), UnitUtils.dp2px(d), -1), new TextFontDrawableConfig(889192447, 352321535, 0, UnitUtils.dp2px(d), -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        C0T3C.LIZIZ().LIZJ(getContext(), new ALambdaS303S0300000_29(this, frameLayout, linearLayout, 23));
        C1371290lgC c1371290lgC2 = this.j;
        if (c1371290lgC2 != null) {
            zLIZJ = c1371290lgC2.LIZJ(getFontList());
        } else {
            zLIZJ = false;
        }
        if (viewGroup != null) {
            viewGroup.addView(this.j);
        }
        View view5 = this.a;
        if (view5 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ajm);
        } else {
            imageView2 = null;
        }
        this.d = imageView2;
        if (imageView2 != null) {
            C1112680ex5.LIZ(imageView2, new ALambdaS860S0100000_29(this, 883));
        }
        View view6 = this.a;
        if (view6 != null) {
            colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.d7__res_0x7f0a1f80);
        } else {
            colorSelectLayout = null;
        }
        this.b = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setDefault(-1);
        }
        ColorSelectLayout colorSelectLayout2 = this.b;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lfr
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    this.LIZ.LIZIZ(i);
                    InterfaceC1371090lfs interfaceC1371090lfs = this.LIZ.i;
                    if (interfaceC1371090lfs != null) {
                        interfaceC1371090lfs.LIZLLL(i);
                    }
                }
            });
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lfp
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    CoverNewTextStyleEditLayout coverNewTextStyleEditLayout = this.d;
                    coverNewTextStyleEditLayout.e = (coverNewTextStyleEditLayout.e + 1) % 5;
                    C1371280lgB mCurrentTextStyle$tools_creative_infini_edit_release = coverNewTextStyleEditLayout.getMCurrentTextStyle$tools_creative_infini_edit_release();
                    CoverNewTextStyleEditLayout coverNewTextStyleEditLayout2 = this.d;
                    coverNewTextStyleEditLayout.LJI(mCurrentTextStyle$tools_creative_infini_edit_release, coverNewTextStyleEditLayout2.e, coverNewTextStyleEditLayout2.h);
                    CoverNewTextStyleEditLayout coverNewTextStyleEditLayout3 = this.d;
                    int i = coverNewTextStyleEditLayout3.e;
                    InterfaceC1371090lfs interfaceC1371090lfs = coverNewTextStyleEditLayout3.i;
                    if (interfaceC1371090lfs != null) {
                        interfaceC1371090lfs.LIZJ(i);
                    }
                    this.d.LIZLLL();
                }
            });
        }
        View view7 = this.a;
        if (view7 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.ptx);
        } else {
            viewGroup2 = null;
        }
        this.k = viewGroup2;
        LIZLLL();
        LJ();
        C1362970lSm.LIZJ(this.c);
        C1362970lSm.LIZIZ(this.d);
        C05U6.LIZ(this.j);
        C05U6.LIZ(this.d);
        if (zLIZJ) {
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            C1371380lgL c1371380lgL = (C1371380lgL) CollectionsKt___CollectionsKt.firstOrNull((List) getFontList());
            c0t36LJIIIIZZ.LJIJ(getScene(), c1371380lgL != null ? c1371380lgL.LJ : null);
            C1371290lgC c1371290lgC3 = this.j;
            if (c1371290lgC3 != null) {
                c1371290lgC3.LJFF();
            }
        }
        C1371290lgC c1371290lgC4 = this.j;
        if (c1371290lgC4 != null) {
            c1371290lgC4.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0lfq
                @Override // X.InterfaceC1371310lgE
                public final void LIZ(C1371380lgL c1371380lgL2) {
                    if (c1371380lgL2 == null) {
                        return;
                    }
                    C0T36.LJIIIIZZ().LJIJ(6, c1371380lgL2.LJ);
                    this.LIZ.LIZJ(c1371380lgL2);
                    InterfaceC1371090lfs interfaceC1371090lfs = this.LIZ.i;
                    if (interfaceC1371090lfs != null) {
                        interfaceC1371090lfs.LIZ(c1371380lgL2);
                    }
                }
            });
        }
        if (CoverFusionExperiment.INSTANCE.coverEditEnable() && (view = this.a) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si3)) != null) {
            Lazy lazy2 = UtilsKt.LIZ;
            LayoutParamsExtKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitUtils.dp2px(4));
        }
    }

    public final void LJI(C1371280lgB c1371280lgB, int i, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    c1371280lgB.LIZJ = false;
                    c1371280lgB.LJ = 0.0f;
                    c1371280lgB.LIZLLL = 0;
                    c1371280lgB.LIZIZ = 0;
                    c1371280lgB.LIZ = i2;
                    return;
                }
                c1371280lgB.LIZJ = true;
                c1371280lgB.LJ = 1.0f;
                c1371280lgB.LIZLLL = LIZ(i2);
                c1371280lgB.LIZ = i2;
                c1371280lgB.LIZIZ = 0;
                return;
            }
            c1371280lgB.LIZJ = false;
            c1371280lgB.LJ = 0.0f;
            c1371280lgB.LIZIZ = (Math.min(255, Math.max(0, (int) (0.2f * 255))) << 24) | (16777215 & i2);
            c1371280lgB.LIZ = LIZ(i2);
            return;
        }
        c1371280lgB.LIZJ = false;
        c1371280lgB.LJ = 0.0f;
        c1371280lgB.LIZIZ = i2;
        c1371280lgB.LIZ = LIZ(i2);
    }
}
