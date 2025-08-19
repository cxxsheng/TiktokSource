package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C02X0;
import X.C02X2;
import X.C05U6;
import X.C0T36;
import X.C0T3C;
import X.C0T3F;
import X.C0U1W;
import X.C0XNL;
import X.C1112680ex5;
import X.C1362970lSm;
import X.C1371130lfw;
import X.C1371140lfx;
import X.C1371150lfy;
import X.C1371160lfz;
import X.C1371280lgB;
import X.C1371290lgC;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1371430lgQ;
import X.C645102Ww;
import X.C645302Wy;
import X.C765610Tts;
import X.InterfaceC1371190lg2;
import X.InterfaceC1371250lg8;
import X.InterfaceC1371260lg9;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NewTextStyleEditLayout extends FrameLayout implements C0U1W, InterfaceC1371250lg8 {
    public View a;
    public ColorSelectLayout b;
    public ImageView c;
    public ImageView d;
    public int e;
    public int f;
    public int g;
    public int h;
    public InterfaceC1371190lg2 i;
    public C1371290lgC j;
    public ViewGroup k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12448m;
    public final Lazy n;
    public C1371280lgB o;
    public C1371280lgB p;
    public int q;

    private final int getScene() {
        return 3;
    }

    private final void setGeneralFontSize(int i) {
    }

    private final int getAlignTxt() {
        return this.g;
    }

    public final C1371280lgB getMCurrentTextStyle$tools_creative_camera_edit_release() {
        return this.o;
    }

    public final int getStyleUpdateMode() {
        return this.q;
    }

    public final int getNextTextMode() {
        return (this.e + 1) % 4;
    }

    private final C1371280lgB getCurrentTextParamWithMode() {
        if (this.q == 1) {
            return this.p;
        }
        return this.o;
    }

    private final C1371280lgB getDefaultTextStyle() {
        return (C1371280lgB) this.n.getValue();
    }

    private final int getTextModeWithMode() {
        C1371280lgB c1371280lgB = this.p;
        if (this.q == 1) {
            return LJFF(c1371280lgB);
        }
        return this.e;
    }

    @Override // X.C0U1W
    public final void LIZ() {
        LJIILJJIL(getDefaultTextStyle(), false, AFLambdaS442S0000000_29.get$arr$(5));
    }

    public final ArrayList<C1371380lgL> getFontList() {
        return (ArrayList) this.f12448m.getValue();
    }

    private final int getTextColorWithMode() {
        C1371280lgB c1371280lgB = this.p;
        if (this.q == 1 && c1371280lgB != null) {
            return LJ(c1371280lgB, LJFF(c1371280lgB));
        }
        return this.h;
    }

    public final void LJIIJJI() {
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

    public final void LJIIJ() {
        ImageView imageView;
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (imageView = this.c) != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f081ca7);
                            return;
                        }
                        return;
                    }
                    ImageView imageView2 = this.c;
                    if (imageView2 == null) {
                        return;
                    }
                    imageView2.setImageResource(R.drawable.__res_0x7f081c9a);
                    return;
                }
                ImageView imageView3 = this.c;
                if (imageView3 == null) {
                    return;
                }
                imageView3.setImageResource(R.drawable.__res_0x7f081cb6);
                return;
            }
            ImageView imageView4 = this.c;
            if (imageView4 == null) {
                return;
            }
            imageView4.setImageResource(R.drawable.__res_0x7f081cad);
            return;
        }
        ImageView imageView5 = this.c;
        if (imageView5 == null) {
            return;
        }
        imageView5.setImageResource(R.drawable.__res_0x7f081ca1);
    }

    public final void setStyleUpdateMode(int i) {
        this.q = i;
    }

    public final void setMCurrentTextStyle$tools_creative_camera_edit_release(C1371280lgB c1371280lgB) {
        Intrinsics.checkNotNullParameter(c1371280lgB, "<set-?>");
        this.o = c1371280lgB;
    }

    public final void setTextStyleChangeListener(InterfaceC1371190lg2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    public final int LJFF(C1371280lgB c1371280lgB) {
        if (c1371280lgB.LIZJ) {
            return 1;
        }
        int i = c1371280lgB.LIZIZ;
        if (i == 0) {
            return 0;
        }
        if (((i >> 24) & 255 & 255) == 255) {
            return 3;
        }
        return 2;
    }

    public final void LJI(InterfaceC1371260lg9 interfaceC1371260lg9) {
        if (this.l) {
            C765610Tts.LIZ("TextStyleEditLayout", "updateCurrentBeforeTextStyle cancel ,now forbidUpdateStyle");
            return;
        }
        InterfaceC1371190lg2 interfaceC1371190lg2 = this.i;
        if (interfaceC1371190lg2 != null) {
            interfaceC1371190lg2.LIZIZ(interfaceC1371260lg9);
        }
    }

    public final void LJII(C1371280lgB c1371280lgB) {
        if (this.l) {
            C765610Tts.LIZ("TextStyleEditLayout", "updateCurrentTextStyle cancel ,now forbidUpdateStyle");
            return;
        }
        InterfaceC1371190lg2 interfaceC1371190lg2 = this.i;
        if (interfaceC1371190lg2 != null) {
            interfaceC1371190lg2.LJ(c1371280lgB.LIZ());
        }
    }

    public final int LIZLLL(int i) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0603d9);
        if (NewCoverEditResUtils.LJII(i)) {
            return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
    }

    public final void LJIIIIZZ(int i) {
        int i2;
        if (this.l || i == (i2 = this.h)) {
            return;
        }
        LJI(new C1371150lfy(i2));
        this.h = i;
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (this.q == 1) {
            LJIILIIL(currentTextParamWithMode, getTextModeWithMode(), this.h);
        }
        LJIILIIL(this.o, this.e, this.h);
        LJII(currentTextParamWithMode);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.new13.NewTextStyleEditLayout", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_newstyle_NewTextStyleEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAlignText(int i) {
        LJI(new C1371140lfx(this.g));
        this.g = i;
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (1 == this.q) {
            currentTextParamWithMode.LJFF = this.g;
        }
        this.o.LJFF = this.g;
        LJII(currentTextParamWithMode);
        LJIIJJI();
    }

    public final void setTextMode(int i) {
        LJI(new C1371160lfz(this.e));
        this.e = i;
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (this.q == 1) {
            LJIILIIL(currentTextParamWithMode, this.e, getTextColorWithMode());
        }
        LJIILIIL(this.o, this.e, this.h);
        LJII(currentTextParamWithMode);
        LJIIJ();
        this.f = this.e;
    }

    @Override // X.InterfaceC1371250lg8
    public final void LIZIZ(InterfaceC1371260lg9 interfaceC1371260lg9) {
        if (interfaceC1371260lg9 instanceof C1371150lfy) {
            int i = ((C1371150lfy) interfaceC1371260lg9).LIZ;
            this.h = i;
            ColorSelectLayout colorSelectLayout = this.b;
            if (colorSelectLayout != null) {
                colorSelectLayout.setSelectColorView(i);
            }
        } else if (interfaceC1371260lg9 instanceof C1371130lfw) {
            C1371130lfw c1371130lfw = (C1371130lfw) interfaceC1371260lg9;
            C0T36.LJIIIIZZ().LJIJ(getScene(), c1371130lfw.LIZ);
            C1371290lgC c1371290lgC = this.j;
            if (c1371290lgC != null) {
                c1371290lgC.LJFF();
            }
            LJIIL(this.o, c1371130lfw.LIZIZ);
        } else if (interfaceC1371260lg9 instanceof C1371140lfx) {
            this.g = ((C1371140lfx) interfaceC1371260lg9).LIZ;
            LJIIJJI();
        } else if (interfaceC1371260lg9 instanceof C1371160lfz) {
            this.e = ((C1371160lfz) interfaceC1371260lg9).LIZ;
            LJIIJ();
        }
        LJIILIIL(this.o, this.e, this.h);
        InterfaceC1371190lg2 interfaceC1371190lg2 = this.i;
        if (interfaceC1371190lg2 != null) {
            interfaceC1371190lg2.LIZJ(this.o);
        }
    }

    public final void LIZJ(boolean z) {
        View view;
        ViewGroup viewGroup;
        List<View> list;
        ViewGroup viewGroup2;
        List listTake;
        List list2;
        List listTake2;
        List list3;
        C1371290lgC c1371290lgC = this.j;
        View view2 = null;
        if (c1371290lgC != null && (listTake2 = CollectionsKt___CollectionsKt.take(new C645102Ww(c1371290lgC), 1)) != null && (list3 = CollectionsKt___CollectionsKt.toList(listTake2)) != null) {
            view = (View) CollectionsKt___CollectionsKt.first(list3);
        } else {
            view = null;
        }
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null && (listTake = CollectionsKt___CollectionsKt.take(new C645302Wy(viewGroup2), 1)) != null && (list2 = CollectionsKt___CollectionsKt.toList(listTake)) != null) {
            view2 = (View) CollectionsKt___CollectionsKt.first(list2);
        }
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && (list = CollectionsKt___CollectionsKt.toList(new C02X0(viewGroup))) != null) {
            for (View view3 : list) {
                if (view3 instanceof C1371430lgQ) {
                    Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(new C02X2((ViewGroup) view3), 1)));
                    if ((objFirst instanceof RelativeLayout) && objFirst != null) {
                        view3.setEnabled(z);
                    }
                }
            }
        }
    }

    public final void LJIIIZ(C1371380lgL type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.l) {
            return;
        }
        if (C0T36.LJIIIIZZ().LJIILIIL()) {
            C1371370lgK.LJII(type, C0T3F.LIZIZ, null);
        }
        C0T36.LJIIIIZZ().LIZIZ(getScene());
        C1371380lgL c1371380lgLLIZJ = C0T36.LJIIIIZZ().LIZJ(getScene());
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(getScene());
        if (!type.LIZ()) {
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
        String fileName = type.LJ;
        Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
        C0T36.LJIIIIZZ().LJIJ(getScene(), fileName);
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (Intrinsics.areEqual(type.LIZ, getCurrentTextParamWithMode().LJIIIIZZ)) {
            return;
        }
        if (c1371380lgLLIZJ != null) {
            Intrinsics.checkNotNull(strLIZLLL);
            LJI(new C1371130lfw(strLIZLLL, c1371380lgLLIZJ));
        }
        if (this.q == 1) {
            LJIIL(currentTextParamWithMode, type);
        }
        LJIIL(this.o, type);
        LJII(currentTextParamWithMode);
    }

    public final int LJ(C1371280lgB textParam, int i) {
        Intrinsics.checkNotNullParameter(textParam, "textParam");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return textParam.LIZ;
                }
                return textParam.LIZIZ;
            }
            return (textParam.LIZIZ & ViewCompat.MEASURED_SIZE_MASK) | (Math.min(255, Math.max(0, (int) (1.0f * 255))) << 24);
        }
        return textParam.LIZ;
    }

    public final void LJIIL(C1371280lgB c1371280lgB, C1371380lgL c1371380lgL) {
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
    public NewTextStyleEditLayout(Context context, AttributeSet attributeSet) throws Throwable {
        ImageView imageView;
        ViewGroup viewGroup;
        LinearLayout linearLayout;
        FrameLayout frameLayout;
        boolean zLIZJ;
        ImageView imageView2;
        ColorSelectLayout colorSelectLayout;
        ViewGroup viewGroup2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        this.g = 1;
        this.h = -1;
        this.f12448m = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(516));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, this, 54));
        new C1371280lgB();
        this.o = C1371280lgB.LIZIZ(getDefaultTextStyle());
        this.p = new C1371280lgB();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2700, this, true);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xz1);
        } else {
            imageView = null;
        }
        this.c = imageView;
        View view = this.a;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jfs);
        } else {
            viewGroup = null;
        }
        View view2 = this.a;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z_t_res_0x7f0aab32);
        } else {
            linearLayout = null;
        }
        View view3 = this.a;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jft);
        } else {
            frameLayout = null;
        }
        C1371290lgC c1371290lgCLIZ = C1371290lgC.LIZ(getScene(), getContext());
        this.j = c1371290lgCLIZ;
        c1371290lgCLIZ.setFontUIConfig(new TextFontTypeLayoutConfig(UtilityKotlinExtentionsKt.getDpInt(64), UtilityKotlinExtentionsKt.getDpInt(28), new TextFontDrawableConfig(-1, 536870911, UtilityKotlinExtentionsKt.getDpInt(2), UtilityKotlinExtentionsKt.getDpInt(8), -1), new TextFontDrawableConfig(889192447, 536870911, 0, UtilityKotlinExtentionsKt.getDpInt(8), -1), 0, 0, (int) UtilityKotlinExtentionsKt.LIZ(6.0f)));
        C0T3C.LIZIZ().LIZJ(getContext(), new ALambdaS303S0300000_29(this, frameLayout, linearLayout, 15));
        C1371290lgC c1371290lgC = this.j;
        if (c1371290lgC != null) {
            zLIZJ = c1371290lgC.LIZJ(getFontList());
        } else {
            zLIZJ = false;
        }
        if (viewGroup != null) {
            viewGroup.addView(this.j);
        }
        View view4 = this.a;
        if (view4 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ajm);
        } else {
            imageView2 = null;
        }
        this.d = imageView2;
        if (imageView2 != null) {
            C1112680ex5.LIZ(imageView2, new ALambdaS860S0100000_29(this, 669));
        }
        View view5 = this.a;
        if (view5 != null) {
            colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.d7__res_0x7f0a1f80);
        } else {
            colorSelectLayout = null;
        }
        this.b = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setDefault(-1);
        }
        ColorSelectLayout colorSelectLayout2 = this.b;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lg3
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    this.LIZ.LJIIIIZZ(i);
                    InterfaceC1371190lg2 interfaceC1371190lg2 = this.LIZ.i;
                    if (interfaceC1371190lg2 != null) {
                        interfaceC1371190lg2.LIZLLL(i);
                    }
                }
            });
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lg0
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.setTextMode(this.d.getNextTextMode());
                }
            });
        }
        View view6 = this.a;
        if (view6 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ptx);
        } else {
            viewGroup2 = null;
        }
        this.k = viewGroup2;
        LJIIJ();
        LJIIJJI();
        C1362970lSm.LIZJ(this.c);
        C1362970lSm.LIZIZ(this.d);
        C05U6.LIZ(this.j);
        C05U6.LIZ(this.d);
        if (zLIZJ) {
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            C1371380lgL c1371380lgL = (C1371380lgL) CollectionsKt___CollectionsKt.firstOrNull((List) getFontList());
            c0t36LJIIIIZZ.LJIJ(getScene(), c1371380lgL != null ? c1371380lgL.LJ : null);
            C1371290lgC c1371290lgC2 = this.j;
            if (c1371290lgC2 != null) {
                c1371290lgC2.LJFF();
            }
        }
        C1371290lgC c1371290lgC3 = this.j;
        if (c1371290lgC3 != null) {
            c1371290lgC3.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0lg1
                @Override // X.InterfaceC1371310lgE
                public final void LIZ(C1371380lgL c1371380lgL2) {
                    if (c1371380lgL2 == null) {
                        return;
                    }
                    this.LIZ.LJIIIZ(c1371380lgL2);
                    InterfaceC1371190lg2 interfaceC1371190lg2 = this.LIZ.i;
                    if (interfaceC1371190lg2 != null) {
                        interfaceC1371190lg2.LIZ(c1371380lgL2);
                    }
                }
            });
        }
    }

    public final void LJIILIIL(C1371280lgB c1371280lgB, int i, int i2) {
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
                c1371280lgB.LIZJ = false;
                c1371280lgB.LJ = 0.0f;
                c1371280lgB.LIZIZ = i2;
                c1371280lgB.LIZ = LIZLLL(i2);
                return;
            }
            c1371280lgB.LIZJ = false;
            c1371280lgB.LJ = 0.0f;
            c1371280lgB.LIZIZ = (Math.min(255, Math.max(0, (int) (0.2f * 255))) << 24) | (16777215 & i2);
            c1371280lgB.LIZ = LIZLLL(i2);
            return;
        }
        c1371280lgB.LIZJ = true;
        c1371280lgB.LJ = 1.0f;
        c1371280lgB.LIZLLL = LIZLLL(i2);
        c1371280lgB.LIZ = i2;
        c1371280lgB.LIZIZ = 0;
    }

    public final void LJIILJJIL(C1371280lgB textParam, boolean z, Function2<? super Integer, ? super C1371380lgL, Unit> nowStyle) {
        String effectId;
        C1371380lgL next;
        ResourceType resourceTypeLIZLLL;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(textParam, "textParam");
        Intrinsics.checkNotNullParameter(nowStyle, "nowStyle");
        this.q = z ? 1 : 0;
        if (z) {
            this.p = textParam;
            return;
        }
        this.l = true;
        setAlignText(textParam.LJFF);
        int iLJFF = LJFF(textParam);
        int iLJ = LJ(textParam, iLJFF);
        this.h = iLJ;
        ColorSelectLayout colorSelectLayout = this.b;
        if (colorSelectLayout != null) {
            colorSelectLayout.setSelectColorView(iLJ);
        }
        setTextMode(iLJFF);
        Iterator<C1371380lgL> it = getFontList().iterator();
        while (true) {
            effectId = null;
            if (it.hasNext()) {
                next = it.next();
                C1371380lgL c1371380lgL = next;
                Resource resource = textParam.LJII;
                if (resource != null) {
                    resourceTypeLIZLLL = resource.LIZLLL();
                } else {
                    resourceTypeLIZLLL = null;
                }
                if (resourceTypeLIZLLL == ResourceType.kResourceTypeFile) {
                    Resource resource2 = textParam.LJII;
                    if (resource2 != null) {
                        strLIZJ = resource2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, c1371380lgL.LJIIJJI)) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        C1371380lgL c1371380lgL2 = next;
        nowStyle.invoke(Integer.valueOf(this.h), c1371380lgL2);
        if (c1371380lgL2 != null) {
            C0T36.LJIIIIZZ().LJIJ(getScene(), c1371380lgL2.LJ);
            C1371290lgC c1371290lgC = this.j;
            if (c1371290lgC != null) {
                c1371290lgC.LJFF();
            }
            Resource resource3 = this.o.LJII;
            if (resource3 != null) {
                resource3.LJI(ResourceType.kResourceTypeFile);
            }
            Resource resource4 = this.o.LJII;
            if (resource4 != null) {
                resource4.LJFF(c1371380lgL2.LJIIJJI);
            }
            C1371280lgB c1371280lgB = this.o;
            c1371280lgB.LJIIIIZZ = c1371380lgL2.LIZ;
            Effect effect = c1371380lgL2.LJIILIIL;
            if (effect != null) {
                effectId = effect.getEffectId();
            }
            c1371280lgB.LJIIIZ = effectId;
        } else {
            C0T36.LJIIIIZZ().LIZIZ = null;
            C1371290lgC c1371290lgC2 = this.j;
            if (c1371290lgC2 != null) {
                c1371290lgC2.LJFF();
            }
            C1371280lgB c1371280lgB2 = this.o;
            c1371280lgB2.LJIIIIZZ = null;
            c1371280lgB2.LJIIIZ = null;
        }
        C1371280lgB c1371280lgBLIZ = textParam.LIZ();
        this.o = c1371280lgBLIZ;
        this.l = false;
        LJII(c1371280lgBLIZ);
    }
}
