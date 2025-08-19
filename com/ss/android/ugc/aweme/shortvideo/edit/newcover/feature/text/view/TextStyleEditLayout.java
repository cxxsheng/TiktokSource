package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.view;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0T35;
import X.C0T36;
import X.C0U1W;
import X.C0XNL;
import X.C1362970lSm;
import X.C1371130lfw;
import X.C1371140lfx;
import X.C1371150lfy;
import X.C1371160lfz;
import X.C1371280lgB;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1373670lk2;
import X.C765610Tts;
import X.InterfaceC1371220lg5;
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
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.view.TextStyleEditLayout;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextStyleEditLayout extends FrameLayout implements C0U1W, InterfaceC1371250lg8 {
    public View a;
    public ColorSelectLayout b;
    public ImageView c;
    public ImageView d;
    public int e;
    public int f;
    public int g;
    public int h;
    public InterfaceC1371220lg5 i;
    public C1371290lgC j;
    public ViewGroup k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12449m;
    public final Lazy n;
    public C1371280lgB o;
    public C1371280lgB p;
    public int q;

    private final void setGeneralFontSize(int i) {
    }

    public final int getScene() {
        return 3;
    }

    private final int getAlignTxt() {
        return this.g;
    }

    public final C1371280lgB getMCurrentTextStyle$tools_creative_camera_edit_release() {
        return this.o;
    }

    public final int getNextTextMode() {
        return (this.e + 1) % 4;
    }

    private final C1371280lgB getDefaultTextStyle() {
        return (C1371280lgB) this.n.getValue();
    }

    @Override // X.C0U1W
    public final void LIZ() {
        LJIIJJI(getDefaultTextStyle(), false);
    }

    public final C1371280lgB getCurrentTextParamWithMode() {
        if (this.q == 1) {
            return this.p;
        }
        return this.o;
    }

    public final List<C1371380lgL> getFontList() {
        return (List) this.f12449m.getValue();
    }

    public final int getTextModeWithMode() {
        C1371280lgB c1371280lgB = this.p;
        if (this.q == 1) {
            return LJ(c1371280lgB);
        }
        return this.e;
    }

    private final int getTextColorWithMode() {
        C1371280lgB c1371280lgB = this.p;
        if (this.q == 1 && c1371280lgB != null) {
            return LIZLLL(c1371280lgB, LJ(c1371280lgB));
        }
        return this.h;
    }

    public final void LJIIIIZZ() {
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

    public final void LJII() {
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
                    imageView2.setImageResource(R.drawable.__res_0x7f081c99);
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
            imageView4.setImageResource(R.drawable.__res_0x7f081cac);
            return;
        }
        ImageView imageView5 = this.c;
        if (imageView5 == null) {
            return;
        }
        imageView5.setImageResource(R.drawable.__res_0x7f081ca0);
    }

    public final void setMCurrentTextStyle$tools_creative_camera_edit_release(C1371280lgB c1371280lgB) {
        Intrinsics.checkNotNullParameter(c1371280lgB, "<set-?>");
        this.o = c1371280lgB;
    }

    public final void setTextStyleChangeListener(InterfaceC1371220lg5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    public final int LJ(C1371280lgB c1371280lgB) {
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

    public final void LJFF(InterfaceC1371260lg9 interfaceC1371260lg9) {
        if (this.l) {
            C765610Tts.LIZ("TextStyleEditLayout", "updateCurrentBeforeTextStyle cancel ,now forbidUpdateStyle");
            return;
        }
        InterfaceC1371220lg5 interfaceC1371220lg5 = this.i;
        if (interfaceC1371220lg5 != null) {
            interfaceC1371220lg5.LIZIZ(interfaceC1371260lg9);
        }
    }

    public final void LJI(C1371280lgB c1371280lgB) {
        if (this.l) {
            C765610Tts.LIZ("TextStyleEditLayout", "updateCurrentTextStyle cancel ,now forbidUpdateStyle");
            return;
        }
        InterfaceC1371220lg5 interfaceC1371220lg5 = this.i;
        if (interfaceC1371220lg5 != null) {
            interfaceC1371220lg5.LJ(c1371280lgB.LIZ());
        }
    }

    public final int LIZJ(int i) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0603d9);
        if (NewCoverEditResUtils.LJII(i)) {
            return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.v.TextStyleEditLayout", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_view_TextStyleEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAlignText(int i) {
        LJFF(new C1371140lfx(this.g));
        this.g = i;
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (1 == this.q) {
            currentTextParamWithMode.LJFF = this.g;
        }
        this.o.LJFF = this.g;
        LJI(currentTextParamWithMode);
        LJIIIIZZ();
    }

    public final void setTextMode(int i) {
        LJFF(new C1371160lfz(this.e));
        this.e = i;
        C1371280lgB currentTextParamWithMode = getCurrentTextParamWithMode();
        if (this.q == 1) {
            LJIIJ(currentTextParamWithMode, this.e, getTextColorWithMode());
        }
        LJIIJ(this.o, this.e, this.h);
        LJI(currentTextParamWithMode);
        LJII();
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
            LJIIIZ(this.o, c1371130lfw.LIZIZ);
        } else if (interfaceC1371260lg9 instanceof C1371140lfx) {
            this.g = ((C1371140lfx) interfaceC1371260lg9).LIZ;
            LJIIIIZZ();
        } else if (interfaceC1371260lg9 instanceof C1371160lfz) {
            this.e = ((C1371160lfz) interfaceC1371260lg9).LIZ;
            LJII();
        }
        LJIIJ(this.o, this.e, this.h);
        InterfaceC1371220lg5 interfaceC1371220lg5 = this.i;
        if (interfaceC1371220lg5 != null) {
            interfaceC1371220lg5.LIZJ(this.o);
        }
    }

    public final int LIZLLL(C1371280lgB textParam, int i) {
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

    public final void LJIIIZ(C1371280lgB c1371280lgB, C1371380lgL c1371380lgL) {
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

    public final void LJIIJJI(C1371280lgB textParam, boolean z) {
        String effectId;
        Object next;
        ResourceType resourceTypeLIZLLL;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(textParam, "textParam");
        this.q = z ? 1 : 0;
        if (z) {
            this.p = textParam;
            return;
        }
        this.l = true;
        setAlignText(textParam.LJFF);
        int iLJ = LJ(textParam);
        int iLIZLLL = LIZLLL(textParam, iLJ);
        this.h = iLIZLLL;
        ColorSelectLayout colorSelectLayout = this.b;
        if (colorSelectLayout != null) {
            colorSelectLayout.setSelectColorView(iLIZLLL);
        }
        setTextMode(iLJ);
        Iterator<T> it = getFontList().iterator();
        while (true) {
            effectId = null;
            if (it.hasNext()) {
                next = it.next();
                C1371380lgL c1371380lgL = (C1371380lgL) next;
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
        C1371380lgL c1371380lgL2 = (C1371380lgL) next;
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
        LJI(c1371280lgBLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStyleEditLayout(Context context, AttributeSet attributeSet) throws Throwable {
        ImageView imageView;
        ViewGroup viewGroup;
        ImageView imageView2;
        ColorSelectLayout colorSelectLayout;
        ViewGroup viewGroup2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        this.g = 1;
        this.h = -1;
        this.f12449m = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(131));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, this, 58));
        new C1371280lgB();
        this.o = C1371280lgB.LIZIZ(getDefaultTextStyle());
        this.p = new C1371280lgB();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d26ff, this, true);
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
        this.j = C1371290lgC.LIZ(getScene(), getContext());
        if (getFontList().isEmpty()) {
            C0T35.LIZIZ().LIZLLL(getContext());
        }
        C1371290lgC c1371290lgC = this.j;
        boolean zLIZJ = c1371290lgC != null ? c1371290lgC.LIZJ(getFontList()) : false;
        if (viewGroup != null) {
            viewGroup.addView(this.j);
        }
        View view2 = this.a;
        if (view2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ajm);
        } else {
            imageView2 = null;
        }
        this.d = imageView2;
        if (imageView2 != null) {
            C1373670lk2.LJ(imageView2, 300, new ALambdaS860S0100000_29(this, 674));
        }
        View view3 = this.a;
        if (view3 != null) {
            colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d7__res_0x7f0a1f80);
        } else {
            colorSelectLayout = null;
        }
        this.b = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setDefault(-1);
        }
        ColorSelectLayout colorSelectLayout2 = this.b;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lfv
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    int i2;
                    TextStyleEditLayout textStyleEditLayout = this.LIZ;
                    if (textStyleEditLayout.l || i == (i2 = textStyleEditLayout.h)) {
                        return;
                    }
                    textStyleEditLayout.LJFF(new C1371150lfy(i2));
                    TextStyleEditLayout textStyleEditLayout2 = this.LIZ;
                    textStyleEditLayout2.h = i;
                    C1371280lgB currentTextParamWithMode = textStyleEditLayout2.getCurrentTextParamWithMode();
                    TextStyleEditLayout textStyleEditLayout3 = this.LIZ;
                    if (textStyleEditLayout3.q == 1) {
                        textStyleEditLayout3.LJIIJ(currentTextParamWithMode, textStyleEditLayout3.getTextModeWithMode(), this.LIZ.h);
                    }
                    TextStyleEditLayout textStyleEditLayout4 = this.LIZ;
                    C1371280lgB mCurrentTextStyle$tools_creative_camera_edit_release = textStyleEditLayout4.getMCurrentTextStyle$tools_creative_camera_edit_release();
                    TextStyleEditLayout textStyleEditLayout5 = this.LIZ;
                    textStyleEditLayout4.LJIIJ(mCurrentTextStyle$tools_creative_camera_edit_release, textStyleEditLayout5.e, textStyleEditLayout5.h);
                    this.LIZ.LJI(currentTextParamWithMode);
                }
            });
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lg4
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.setTextMode(this.d.getNextTextMode());
                }
            });
        }
        View view4 = this.a;
        if (view4 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ptx);
        } else {
            viewGroup2 = null;
        }
        this.k = viewGroup2;
        LJII();
        LJIIIIZZ();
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
            c1371290lgC3.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0lfu
                @Override // X.InterfaceC1371310lgE
                public final void LIZ(C1371380lgL c1371380lgL2) {
                    if (c1371380lgL2 == null || this.LIZ.l) {
                        return;
                    }
                    if (C0T36.LJIIIIZZ().LJIILIIL()) {
                        C1371370lgK.LJII(c1371380lgL2, C0T3F.LIZIZ, null);
                    }
                    C0T36.LJIIIIZZ().LIZIZ(this.LIZ.getScene());
                    C1371380lgL c1371380lgLLIZJ = C0T36.LJIIIIZZ().LIZJ(this.LIZ.getScene());
                    String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(this.LIZ.getScene());
                    TextStyleEditLayout textStyleEditLayout = this.LIZ;
                    textStyleEditLayout.getClass();
                    if (!c1371380lgL2.LIZ()) {
                        if (textStyleEditLayout.f == TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag() || textStyleEditLayout.e != 0) {
                            textStyleEditLayout.f = textStyleEditLayout.e;
                            textStyleEditLayout.e = 0;
                        }
                        ImageView imageView4 = textStyleEditLayout.c;
                        if (imageView4 != null) {
                            imageView4.setAlpha(0.34f);
                        }
                        ImageView imageView5 = textStyleEditLayout.c;
                        if (imageView5 != null) {
                            imageView5.setClickable(false);
                        }
                        ImageView imageView6 = textStyleEditLayout.c;
                        if (imageView6 != null) {
                            imageView6.setTag(Boolean.FALSE);
                        }
                    } else {
                        if (textStyleEditLayout.f != TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag()) {
                            textStyleEditLayout.e = textStyleEditLayout.f;
                        }
                        ImageView imageView7 = textStyleEditLayout.c;
                        if (imageView7 != null) {
                            imageView7.setAlpha(1.0f);
                        }
                        ImageView imageView8 = textStyleEditLayout.c;
                        if (imageView8 != null) {
                            imageView8.setClickable(true);
                        }
                        ImageView imageView9 = textStyleEditLayout.c;
                        if (imageView9 != null) {
                            imageView9.setTag(Boolean.TRUE);
                        }
                    }
                    TextStyleEditLayout textStyleEditLayout2 = this.LIZ;
                    String fileName = c1371380lgL2.LJ;
                    Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                    textStyleEditLayout2.getClass();
                    C0T36.LJIIIIZZ().LJIJ(textStyleEditLayout2.getScene(), fileName);
                    C1371280lgB currentTextParamWithMode = this.LIZ.getCurrentTextParamWithMode();
                    if (Intrinsics.areEqual(c1371380lgL2.LIZ, this.LIZ.getCurrentTextParamWithMode().LJIIIIZZ)) {
                        return;
                    }
                    if (c1371380lgLLIZJ != null) {
                        TextStyleEditLayout textStyleEditLayout3 = this.LIZ;
                        Intrinsics.checkNotNull(strLIZLLL);
                        textStyleEditLayout3.LJFF(new C1371130lfw(strLIZLLL, c1371380lgLLIZJ));
                    }
                    TextStyleEditLayout textStyleEditLayout4 = this.LIZ;
                    if (textStyleEditLayout4.q == 1) {
                        textStyleEditLayout4.LJIIIZ(currentTextParamWithMode, c1371380lgL2);
                    }
                    TextStyleEditLayout textStyleEditLayout5 = this.LIZ;
                    textStyleEditLayout5.LJIIIZ(textStyleEditLayout5.getMCurrentTextStyle$tools_creative_camera_edit_release(), c1371380lgL2);
                    this.LIZ.LJI(currentTextParamWithMode);
                }
            });
        }
    }

    public final void LJIIJ(C1371280lgB c1371280lgB, int i, int i2) {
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
                c1371280lgB.LIZ = LIZJ(i2);
                return;
            }
            c1371280lgB.LIZJ = false;
            c1371280lgB.LJ = 0.0f;
            c1371280lgB.LIZIZ = (Math.min(255, Math.max(0, (int) (0.2f * 255))) << 24) | (16777215 & i2);
            c1371280lgB.LIZ = LIZJ(i2);
            return;
        }
        c1371280lgB.LIZJ = true;
        c1371280lgB.LJ = 1.0f;
        c1371280lgB.LIZLLL = LIZJ(i2);
        c1371280lgB.LIZ = i2;
        c1371280lgB.LIZIZ = 0;
    }
}
