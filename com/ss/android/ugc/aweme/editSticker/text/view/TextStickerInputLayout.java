package com.ss.android.ugc.aweme.editSticker.text.view;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C04AB;
import X.C05U6;
import X.C0SYC;
import X.C0SZM;
import X.C0T21;
import X.C0T29;
import X.C0T2B;
import X.C0T2C;
import X.C0T2E;
import X.C0T36;
import X.C0XNL;
import X.C1362970lSm;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1473905j4;
import X.C1773190w8Q;
import X.C288270BBm;
import X.C410370FwG;
import X.C674970QSu;
import X.C696680REh;
import X.C706770RhA;
import X.C744300T1l;
import X.C744410T1w;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import X.InterfaceC696710REk;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS54S0100000_17;
import Y.ATListenerS251S0000000_17;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class TextStickerInputLayout extends FrameLayout {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f9679O = 0;
    public String A;
    public String B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public C0T21 H;
    public List<InteractTextStructWrap> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9680J;
    public boolean K;
    public Function0<Unit> L;
    public int M;
    public C0T29 N;
    public final Context a;
    public int b;
    public View c;
    public TextStickerEditText d;
    public ColorSelectLayout e;
    public ImageView f;
    public ImageView g;
    public ImageView h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9681m;
    public final InputMethodManager n;
    public C0SYC o;
    public InterfaceC696710REk p;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public C1371290lgC f9682t;
    public ViewGroup u;
    public View v;
    public View w;
    public View x;
    public LinearLayout y;
    public String z;

    public void LJFF() {
    }

    public int getLayoutRes() {
        return R.layout.__res_0x7f0d0fdf;
    }

    public int getScene() {
        return 0;
    }

    public C0T2C getVisibleController() {
        return null;
    }

    public void setEffectText(List<TextStickerTextWrap> list) {
    }

    public void setOnReadTextClickListener(C0T2B c0t2b) {
    }

    public void setVisibleController(C0T2C c0t2c) {
    }

    public void setWikiTextStickerMob(C0T2E c0t2e) {
    }

    public int getAlignTxt() {
        return this.k;
    }

    public int getCurColor() {
        return this.l;
    }

    public int getCurTxtMode() {
        return this.i;
    }

    public EditText getEditText() {
        return this.d;
    }

    public boolean getSpeakingStatus() {
        return this.G;
    }

    public int getFontSize() {
        return this.d.getEditFontSize();
    }

    public List<TextExtraStruct> getTextExtraList() {
        return new ArrayList();
    }

    public void LIZLLL() {
        C0T36.LJIIIIZZ().LJIJJ(getScene(), false);
    }

    public void LJIIJ() {
        InputMethodManager inputMethodManager;
        if (this.d != null && (inputMethodManager = this.n) != null) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }

    public String getCurFont() {
        return C0T36.LJIIIIZZ().LIZLLL(getScene());
    }

    public Point getEditPageSize() {
        return new Point(getWidth(), getHeight());
    }

    public TextStickerTextWrap getTextWrap() {
        return C744300T1l.LIZLLL(this.I, this.d);
    }

    public List<TextStickerTextWrap> getTextWrapList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getTextWrap());
        return arrayList;
    }

    public int getTopMargin() {
        return C706770RhA.LJIILIIL(getContext());
    }

    private int getEditTextLength() {
        if (this.d.getText() != null) {
            return this.d.getText().length();
        }
        return 0;
    }

    public void LIZJ() {
        InputMethodManager inputMethodManager;
        TextStickerEditText textStickerEditText = this.d;
        if (textStickerEditText != null && (inputMethodManager = this.n) != null) {
            inputMethodManager.hideSoftInputFromWindow(textStickerEditText.getWindowToken(), 0);
        }
    }

    public String getEditTextStr() {
        if (this.d.getText() != null) {
            return this.d.getText().toString();
        }
        return "";
    }

    public final void LJIIIIZZ() {
        C0SZM.LIZIZ(null, this);
        C0SYC c0syc = this.o;
        if (c0syc != null) {
            c0syc.show();
        }
        if (C410370FwG.LIZ(C0T36.LJIIIIZZ().LJI())) {
            Context context = getContext();
            CukaieToast.LJ.getClass();
            C1773190w8Q.LIZ(R.string.__res_0x7f112220, 1, context);
        }
    }

    public final void LJIILIIL() {
        if (this.f9682t != null) {
            boolean zLJIIL = C0T36.LJIIIIZZ().LJIIL(getScene());
            if (this.f9682t.LIZJ(C0T36.LJIIIIZZ().LJI()) && zLJIIL) {
                LIZLLL();
            }
        }
    }

    public Point getEditInputCenterPoint() {
        DisplayMetrics displayMetrics;
        Context context = this.a;
        int i = 0;
        if (context != null && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
            i = displayMetrics.widthPixels;
        }
        return new Point(i / 2, ((int) C04AB.LIZ(this.a, 52.0f)) + (this.s.getHeight() / 2));
    }

    public Point getEditInputScreenCenterPoint() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.s, iArr);
        Point point = new Point(this.s.getWidth() / 2, this.s.getHeight() / 2);
        return new Point(iArr[0] + point.x, iArr[1] + point.y);
    }

    public void LIZ() throws Resources.NotFoundException {
        this.f9682t.LJFF();
        if (2 == getScene()) {
            this.i = TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag();
        } else {
            this.i = TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
        }
        this.j = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        this.l = C696680REh.LIZIZ().LIZ().LIZIZ;
        this.k = 2;
        this.d.LIZJ(this.l, TextStickerEditText.FillMode.getFillMode(this.i));
        this.d.LJ(0, "");
    }

    public void LJI() {
        if (this.i == TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f081ca0);
        } else if (this.i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f081c99);
        } else if (this.i == TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f081cb5);
        } else if (this.i == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f081cac);
        } else if (this.i == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f081ca6);
        }
        C744410T1w.LIZ(this.i, this.f);
    }

    public void LJIIJJI() {
        if (this.C) {
            int i = this.i;
            TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
            if (i == fillMode.getFlag()) {
                this.i = TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag();
                return;
            }
            if (this.i == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()) {
                this.i = TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag();
                return;
            } else if (this.i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
                this.i = TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag();
                return;
            } else {
                this.i = fillMode.getFlag();
                return;
            }
        }
        int i2 = this.i;
        TextStickerEditText.FillMode fillMode2 = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        if (i2 == fillMode2.getFlag()) {
            this.i = TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag();
        } else if (this.i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
            this.i = TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag();
        } else {
            this.i = fillMode2.getFlag();
        }
    }

    public final void LJIIL() {
        int i = this.k;
        if (i == 2) {
            this.g.setImageResource(R.drawable.__res_0x7f081c9e);
        } else if (i == 1) {
            this.g.setImageResource(R.drawable.__res_0x7f081ca5);
        } else if (i == 3) {
            this.g.setImageResource(R.drawable.__res_0x7f081cab);
        }
        ImageView target = this.g;
        int i2 = this.k;
        Intrinsics.checkNotNullParameter(target, "target");
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f11058d));
                    return;
                }
                return;
            }
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f11058a));
            return;
        }
        target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f11058c));
    }

    public void setBgColorChangeListener(InterfaceC696710REk interfaceC696710REk) {
        this.p = interfaceC696710REk;
    }

    public void setBubbleViewDismiss(Function0<Unit> function0) {
        this.L = function0;
    }

    public void setEnableStroke(boolean z) {
        this.C = z;
    }

    public void setGeneralFontSize(int i) {
        this.b = i;
    }

    public void setInputLayoutShowListener(C0SYC c0syc) {
        this.o = c0syc;
    }

    public void setTextRecordMode(boolean z) {
        this.K = z;
    }

    public void setTextStickerInputMobListener(C0T21 c0t21) {
        this.H = c0t21;
    }

    public void setTextStickerUpdateListener(C0T29 c0t29) {
        this.N = c0t29;
    }

    public void LJIILL(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams.bottomMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams);
    }

    public void LIZIZ(boolean z) {
        if (this.f9681m) {
            return;
        }
        C0SZM.LIZ(null, this);
        this.f9681m = true;
        C0SYC c0syc = this.o;
        if (c0syc != null) {
            c0syc.dismiss();
        }
    }

    public void setReadTextIcon(boolean z) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        this.G = z;
        if (z) {
            imageView.setImageResource(R.drawable.__res_0x7f081c98);
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f081c95);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextStickerInputLayout", "com_ss_android_ugc_aweme_editSticker_text_view_TextStickerInputLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setData(TextStickerData textStickerData) {
        int bgMode = textStickerData.getBgMode();
        int color = textStickerData.getColor();
        int align = textStickerData.getAlign();
        this.i = bgMode;
        this.l = color;
        this.k = align;
        if (TextUtils.isEmpty(textStickerData.getFontType())) {
            C0T36.LJIIIIZZ().LJIJ(getScene(), textStickerData.getFontType());
        }
    }

    public final void LJIILJJIL(C1371380lgL c1371380lgL) {
        if (c1371380lgL == null) {
            return;
        }
        if (!c1371380lgL.LIZ()) {
            if (this.j == TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag() || this.i != TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag()) {
                this.j = this.i;
                this.i = TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
            }
            this.f.setAlpha(0.34f);
            this.f.setClickable(false);
            this.f.setTag(Boolean.FALSE);
            return;
        }
        if (this.j != TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag()) {
            this.i = this.j;
        }
        this.f.setAlpha(1.0f);
        this.f.setClickable(true);
        this.f.setTag(Boolean.TRUE);
    }

    public final void LJIILLIIL(boolean z) {
        if (z) {
            if (this.q.getAlpha() >= 1.0f) {
                return;
            }
            this.q.setAlpha(1.0f);
            this.q.setClickable(true);
            this.q.setTag(Boolean.TRUE);
            return;
        }
        if (this.q.getAlpha() < 1.0f) {
            return;
        }
        this.q.setAlpha(0.34f);
        this.q.setClickable(false);
        this.q.setTag(Boolean.FALSE);
    }

    public void LJ(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040694});
            this.M = typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public TextStickerInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 28;
        this.i = TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
        this.j = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        this.k = 2;
        this.l = -1;
        this.f9681m = true;
        this.F = true;
        this.G = false;
        this.I = new ArrayList();
        this.f9680J = false;
        this.K = false;
        this.L = null;
        this.M = 1;
        this.a = context;
        this.n = (InputMethodManager) context.getSystemService("input_method");
        LJ(context, attributeSet);
        this.C = true;
        View viewInflate = LayoutInflater.from(context).inflate(getLayoutRes(), (ViewGroup) null);
        this.c = viewInflate;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e3i);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.input_layout);
        this.d = (TextStickerEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.fpt);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.xz1);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.jfs);
        this.f9682t = C1371290lgC.LIZ(getScene(), context);
        boolean z = this.f9682t.LIZJ(C0T36.LJIIIIZZ().LJI()) && C0T36.LJIIIIZZ().LJIIL(getScene());
        viewGroup.addView(this.f9682t);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.ajm);
        this.g = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS54S0100000_17(this, 8));
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.vgq);
        this.h = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS54S0100000_17(this, 9));
        }
        this.d.addTextChangedListener(new C288270BBm() { // from class: X.0T1v
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(editable.toString().trim())) {
                    TextStickerInputLayout textStickerInputLayout = this.a;
                    ImageView imageView3 = textStickerInputLayout.h;
                    if (imageView3 != null) {
                        imageView3.setClickable(false);
                        textStickerInputLayout.h.setImageResource(R.drawable.__res_0x7f081c96);
                        return;
                    }
                    return;
                }
                ImageView imageView4 = this.a.h;
                if (imageView4 == null) {
                    return;
                }
                imageView4.setClickable(true);
                TextStickerInputLayout textStickerInputLayout2 = this.a;
                textStickerInputLayout2.setReadTextIcon(textStickerInputLayout2.G);
            }
        });
        ColorSelectLayout colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.d7__res_0x7f0a1f80);
        this.e = colorSelectLayout;
        colorSelectLayout.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0T20
            @Override // X.InterfaceC1372180lhd
            public final void LIZ(int i) {
                TextStickerInputLayout textStickerInputLayout = this.LIZ;
                textStickerInputLayout.d.LIZJ(i, TextStickerEditText.FillMode.getFillMode(textStickerInputLayout.i));
                textStickerInputLayout.l = i;
                C0T21 c0t21 = textStickerInputLayout.H;
                if (c0t21 != null) {
                    c0t21.LJIILLIIL(i);
                }
            }
        });
        this.f9682t.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0T1s
            @Override // X.InterfaceC1371310lgE
            public final void LIZ(C1371380lgL c1371380lgL) {
                boolean z2;
                TextStickerInputLayout textStickerInputLayout = this.LIZ;
                textStickerInputLayout.getClass();
                if (c1371380lgL != null) {
                    if (C0T36.LJIIIIZZ().LJIILIIL()) {
                        C1371370lgK.LJII(c1371380lgL, C0T3F.LIZIZ, null);
                    }
                    int iLIZIZ = C0T36.LJIIIIZZ().LIZIZ(textStickerInputLayout.getScene());
                    textStickerInputLayout.LJIILJJIL(c1371380lgL);
                    C0T36.LJIIIIZZ().LJIJ(textStickerInputLayout.getScene(), c1371380lgL.LJ);
                    textStickerInputLayout.d.setFontType(C0T36.LJIIIIZZ().LIZLLL(textStickerInputLayout.getScene()));
                    textStickerInputLayout.d.LIZJ(textStickerInputLayout.l, TextStickerEditText.FillMode.getFillMode(textStickerInputLayout.i));
                    if (textStickerInputLayout.d.getEditFontSize() > 0 && textStickerInputLayout.d.getEditFontSize() != iLIZIZ && textStickerInputLayout.d.getEditFontSize() != textStickerInputLayout.b) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int scene = textStickerInputLayout.getScene();
                    if ((scene == 0 || scene == 3) && !z2) {
                        int i = c1371380lgL.LJFF;
                        if (i > 0) {
                            textStickerInputLayout.d.setFontSize(i);
                        } else {
                            textStickerInputLayout.d.setFontSize(textStickerInputLayout.b);
                        }
                    }
                    C0T21 c0t21 = textStickerInputLayout.H;
                    if (c0t21 != null) {
                        c0t21.LIZIZ(c1371380lgL);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0T1t
            /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
            @Override // X.AbstractViewOnClickListenerC693200R0x
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r5) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout r2 = r4.d
                    r2.LJIIJJI()
                    r2.LJI()
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText r3 = r2.d
                    int r0 = r2.i
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r1 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.getFillMode(r0)
                    int r0 = r2.l
                    r3.LIZJ(r0, r1)
                    int r1 = r2.i
                    r2.j = r1
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_COLOR
                    int r0 = r0.getFlag()
                    if (r1 == r0) goto L61
                    int r1 = r2.i
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR
                    int r0 = r0.getFlag()
                    if (r1 != r0) goto L3d
                    r1 = 1
                L2c:
                    X.0T21 r0 = r2.H
                    if (r0 == 0) goto L33
                    r0.LIZ(r1)
                L33:
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout r0 = r4.d
                    kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.L
                    if (r0 == 0) goto L3c
                    r0.invoke()
                L3c:
                    return
                L3d:
                    int r1 = r2.i
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR
                    int r0 = r0.getFlag()
                    if (r1 != r0) goto L49
                    r1 = 2
                    goto L2c
                L49:
                    int r1 = r2.i
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR
                    int r0 = r0.getFlag()
                    if (r1 != r0) goto L55
                    r1 = 3
                    goto L2c
                L55:
                    int r1 = r2.i
                    com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR
                    int r0 = r0.getFlag()
                    if (r1 != r0) goto L61
                    r1 = 4
                    goto L2c
                L61:
                    r1 = 0
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C744380T1t.LIZ(android.view.View):void");
            }
        });
        this.u = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.ptx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.zjx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._3cr_res_0x7f0abec7);
        C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        if (this.M == 0) {
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        } else {
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        ACListenerS54S0100000_17 aCListenerS54S0100000_17 = new ACListenerS54S0100000_17(this, 10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, aCListenerS54S0100000_17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, aCListenerS54S0100000_17);
        LJI();
        LJIIL();
        LJFF();
        addView(this.c);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.topMargin = getTopMargin();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.si3), new View.OnClickListener() { // from class: X.0T2A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.bxb);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.bxa);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.xo__res_0x7f0a9ada);
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        this.w.setBackground(C674970QSu.LIZIZ(-1, ViewCompat.MEASURED_SIZE_MASK, (int) C04AB.LIZ(getContext(), 2.0f), (int) C04AB.LIZ(getContext(), 4.0f)));
        View view = this.v;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TR_BL, C696680REh.LIZIZ().LIZ().LIZ);
        gradientDrawable.setGradientType(0);
        view.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.x, new ACListenerS53S0100000_16(this, 62));
        C1362970lSm.LIZIZ(this.x);
        C1362970lSm.LIZJ(this.f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.q, new ATListenerS251S0000000_17(2));
        C1362970lSm.LIZIZ(this.g);
        this.y = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pty);
        C05U6.LIZ(this.f9682t);
        C05U6.LIZ(this.g);
        if (z) {
            LIZLLL();
        }
    }

    public void LJIIIZ(List list, int i, int i2, int i3, String str, boolean z, int i4, int i5) throws Resources.NotFoundException {
        if (this.f9680J) {
            setEffectText(list);
        } else {
            LJII(list, i, i2, i3, str, z, i4, i5);
        }
        if (!this.f9681m && !z) {
            return;
        }
        this.f9681m = false;
        LJIIJ();
        C1371290lgC c1371290lgC = this.f9682t;
        if (c1371290lgC == null) {
            return;
        }
        c1371290lgC.LJFF();
    }

    public void LJII(List list, int i, int i2, int i3, String str, boolean z, int i4, int i5) throws Resources.NotFoundException {
        this.j = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        LJIILIIL();
        TextStickerEditText textStickerEditText = this.d;
        if (textStickerEditText != null) {
            textStickerEditText.setFocusable(true);
            textStickerEditText.setFocusableInTouchMode(true);
            textStickerEditText.requestFocus();
            textStickerEditText.setCursorVisible(true);
        }
        if (!this.K) {
            if (C696680REh.LIZIZ().LIZJ != 0) {
                this.e.setDefault(C696680REh.LIZIZ().LIZJ);
                C696680REh.LIZIZ().LIZJ = 0;
            }
            if (!TextUtils.isEmpty(C696680REh.LIZIZ().LIZLLL)) {
                C0T36.LJIIIIZZ().LJIJ(getScene(), C696680REh.LIZIZ().LIZLLL);
                C696680REh.LIZIZ().LIZLLL = null;
            }
        }
        String strLJI = C744300T1l.LJI(list);
        List<InteractTextStructWrap> listLJII = C744300T1l.LJII(list);
        this.I = listLJII;
        listLJII.size();
        this.d.setTextStructWrapList(this.I);
        this.e.setSelectColorView(i2);
        if (z) {
            LIZ();
        } else {
            this.d.LJ(strLJI.length(), strLJI);
            this.i = i;
            this.k = i3;
            if (str != null && !"default".equals(str)) {
                C0T36.LJIIIIZZ().LJIJ(getScene(), str);
            }
        }
        this.i = i;
        this.l = i2;
        this.k = i3;
        LJI();
        this.d.setFontType(C0T36.LJIIIIZZ().LIZLLL(getScene()));
        int scene = getScene();
        if (i4 > 0 || ((scene == 0 || scene == 3) && (i4 = C0T36.LJIIIIZZ().LIZIZ(getScene())) > 0)) {
            this.d.setFontSize(i4);
        } else {
            this.d.setFontSize(this.b);
        }
        this.d.LIZJ(this.l, TextStickerEditText.FillMode.getFillMode(this.i));
        this.d.setAligin(this.k);
        this.f9682t.LJFF();
        LJIIL();
        LJIILJJIL(C0T36.LJIIIIZZ().LIZJ(getScene()));
        if (!this.F) {
            View view = this.v;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TR_BL, C696680REh.LIZIZ().LIZ().LIZ);
            gradientDrawable.setGradientType(0);
            view.setBackground(gradientDrawable);
        }
    }
}
