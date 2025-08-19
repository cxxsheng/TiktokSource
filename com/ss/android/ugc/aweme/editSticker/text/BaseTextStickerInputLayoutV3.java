package com.ss.android.ugc.aweme.editSticker.text;

import X.C04AB;
import X.C05U6;
import X.C0SYC;
import X.C0T36;
import X.C0X70;
import X.C0X72;
import X.C0XNL;
import X.C1360650lP2;
import X.C1361390lQE;
import X.C1361440lQJ;
import X.C1371290lgC;
import X.C1473905j4;
import X.C288270BBm;
import X.C706770RhA;
import X.C736350Snm;
import X.C737990SqQ;
import X.C738010SqS;
import X.C738060SqX;
import X.C740940SvB;
import X.C744300T1l;
import X.C744830T3m;
import X.InterfaceC1370990lfi;
import X.InterfaceC1371310lgE;
import X.InterfaceC2179151AAc;
import X.InterfaceC709600Rlj;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS54S0100000_17;
import Y.ATListenerS251S0000000_17;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class BaseTextStickerInputLayoutV3 extends KeyBoardLayout {
    public List<InteractTextStructWrap> A;
    public int B;
    public boolean C;
    public TextStickerV2 D;
    public TextStickerData E;
    public Function1<? super Boolean, Unit> F;
    public String G;
    public final Lazy H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9673J;
    public final Context K;
    public Function0<Unit> L;
    public Function4<? super List<TextStickerTextWrap>, ? super C737990SqQ, ? super C1361440lQJ, ? super Boolean, Unit> M;
    public int j;
    public C744830T3m k;
    public C1360650lP2 l;

    /* renamed from: m, reason: collision with root package name */
    public C1361390lQE f9674m;
    public C738010SqS n;
    public Font o;
    public final C0X70 p;
    public boolean q;
    public View r;
    public TextStickerEditText s;

    /* renamed from: t, reason: collision with root package name */
    public View f9675t;
    public View u;
    public TabState v;
    public InterfaceC2179151AAc w;
    public C0SYC x;
    public C0X72 y;
    public InterfaceC709600Rlj z;

    public int LJIJI(boolean z) {
        return R.layout.__res_0x7f0d0fdf;
    }

    public void LJIJJ(View view) {
    }

    public int getScene() {
        return 0;
    }

    public int getTemplateUsed() {
        return 0;
    }

    public final void setTextRecordMode(boolean z) {
    }

    /* loaded from: classes24.dex */
    public class Font {
        public C1371290lgC LIZ;
        public boolean LIZIZ;
        public final BaseTextStickerInputLayoutV3$Font$clickFontStyleListener$1 LIZJ;

        public TextFontTypeLayoutConfig LIZIZ() {
            return null;
        }

        public InterfaceC1371310lgE LIZ() {
            return this.LIZJ;
        }

        public void LJ() {
            C0T36.LJIIIIZZ().LJIJJ(BaseTextStickerInputLayoutV3.this.getScene(), false);
        }

        public final void LJI() {
            C1371290lgC c1371290lgC = BaseTextStickerInputLayoutV3.this.getMFont().LIZ;
            if (c1371290lgC != null) {
                c1371290lgC.setClickFontStyleListener(LIZ());
            }
            C1371290lgC c1371290lgC2 = BaseTextStickerInputLayoutV3.this.getMFont().LIZ;
            if (c1371290lgC2 != null) {
                c1371290lgC2.setMobFontStateListener(new InterfaceC1370990lfi() { // from class: X.0Sm6
                    @Override // X.InterfaceC1370990lfi
                    public final void LIZ(C1371380lgL c1371380lgL) {
                        if (c1371380lgL != null) {
                            MobClickBus.LIZ(new C728080SaR(c1371380lgL));
                        }
                    }
                });
            }
        }

        public Font() {
            this.LIZJ = new BaseTextStickerInputLayoutV3$Font$clickFontStyleListener$1(BaseTextStickerInputLayoutV3.this, this);
        }

        public final void LJFF(String fontType) {
            Intrinsics.checkNotNullParameter(fontType, "fontType");
            C0T36.LJIIIIZZ().LJIJ(BaseTextStickerInputLayoutV3.this.getScene(), fontType);
            LIZLLL(false);
        }

        public void LIZJ(View view) {
            boolean z;
            ViewGroup viewGroup;
            BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3 = BaseTextStickerInputLayoutV3.this;
            C1371290lgC c1371290lgCLIZ = C1371290lgC.LIZ(baseTextStickerInputLayoutV3.getScene(), baseTextStickerInputLayoutV3.K);
            c1371290lgCLIZ.setItemRadius((int) C04AB.LIZ(c1371290lgCLIZ.getContext(), 26.0f));
            TextFontTypeLayoutConfig textFontTypeLayoutConfigLIZIZ = LIZIZ();
            if (textFontTypeLayoutConfigLIZIZ != null) {
                c1371290lgCLIZ.setFontUIConfig(textFontTypeLayoutConfigLIZIZ);
            }
            c1371290lgCLIZ.LIZJ(C0T36.LJIIIIZZ().LJI());
            this.LIZ = c1371290lgCLIZ;
            View mRootView = BaseTextStickerInputLayoutV3.this.getMRootView();
            if (mRootView != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.jfs)) != null) {
                viewGroup.addView(this.LIZ);
            }
            LJI();
            LJ();
            if (BaseTextStickerInputLayoutV3.this.getScene() == 0) {
                z = true;
            } else {
                z = false;
            }
            LIZLLL(z);
            C05U6.LIZ(this.LIZ);
        }

        public void LIZLLL(boolean z) {
            TextStickerEditText mEditText = BaseTextStickerInputLayoutV3.this.getMEditText();
            if (mEditText != null) {
                mEditText.setFontType(C0T36.LJIIIIZZ().LIZLLL(BaseTextStickerInputLayoutV3.this.getScene()));
            }
            if (z) {
                int iLIZIZ = C0T36.LJIIIIZZ().LIZIZ(BaseTextStickerInputLayoutV3.this.getScene());
                if (iLIZIZ > 0) {
                    TextStickerEditText mEditText2 = BaseTextStickerInputLayoutV3.this.getMEditText();
                    if (mEditText2 != null) {
                        mEditText2.setFontSize(iLIZIZ);
                    }
                } else {
                    TextStickerEditText mEditText3 = BaseTextStickerInputLayoutV3.this.getMEditText();
                    if (mEditText3 != null) {
                        mEditText3.setFontSize(BaseTextStickerInputLayoutV3.this.getGeneralFontSize());
                    }
                }
            }
            BaseTextStickerInputLayoutV3.this.getMShade().LJ(C0T36.LJIIIIZZ().LIZJ(BaseTextStickerInputLayoutV3.this.getScene()));
        }
    }

    public final TextStickerV2 getEditTextSticker() {
        return this.D;
    }

    public final boolean getEffectTextMode() {
        return this.C;
    }

    public final int getGeneralFontSize() {
        return this.j;
    }

    public final C1360650lP2 getMAlign() {
        return this.l;
    }

    public final Function0<Unit> getMBubbleViewDismiss() {
        return this.L;
    }

    public final C1361390lQE getMColor() {
        return this.f9674m;
    }

    public final String getMCreationId() {
        return this.G;
    }

    public final TextStickerData getMData() {
        return this.E;
    }

    public final TextStickerEditText getMEditText() {
        return this.s;
    }

    public final Font getMFont() {
        return this.o;
    }

    public final View getMInputLayout() {
        return this.u;
    }

    public final int getMOtherTextWikiNum() {
        return this.B;
    }

    public final C738010SqS getMReadText() {
        return this.n;
    }

    public View getMRootView() {
        return this.r;
    }

    public final C744830T3m getMShade() {
        return this.k;
    }

    public final Function1<Boolean, Unit> getMShowBottomTab() {
        return this.F;
    }

    public final C0SYC getMShowListener() {
        return this.x;
    }

    public final C0X72 getMShowV2Listener() {
        return this.y;
    }

    public final C0X70 getMSure() {
        return this.p;
    }

    public final InterfaceC709600Rlj getMTextStickerInputMobListener() {
        return this.z;
    }

    public final Function4<List<TextStickerTextWrap>, C737990SqQ, C1361440lQJ, Boolean, Unit> getResultUnit() {
        return this.M;
    }

    public final InterfaceC2179151AAc getStickerCountCallback() {
        return this.w;
    }

    public final TabState getTabState() {
        return this.v;
    }

    public final boolean getTextSizeChanged() {
        return this.I;
    }

    public final List<InteractTextStructWrap> getTextStructWrapList() {
        return this.A;
    }

    public final View getTitleLayout() {
        return this.f9675t;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public void LIZ() {
        C0SYC c0syc = this.x;
        if (c0syc != null) {
            c0syc.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LIZIZ() {
        C0SYC c0syc = this.x;
        if (c0syc != null) {
            c0syc.show();
        }
    }

    public final void LJIJ() {
        Function0<Unit> function0 = this.L;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public List<TextExtraStruct> getTextExtraList() {
        return new ArrayList();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class TabState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabState[] $VALUES;
        public static final TabState FONT;
        public static final TabState HASH_SUG;
        public static final TabState MENTION_SUG;
        public static final TabState NEW_STYLE;
        public static final TabState NULL;
        public static final TabState STYLE;
        public static final TabState TEMPLATE;
        public static final TabState TEMPLATE_INPUT;

        public static EnumEntries<TabState> getEntries() {
            return $ENTRIES;
        }

        public static TabState[] values() {
            return (TabState[]) $VALUES.clone();
        }

        static {
            TabState tabState = new TabState("NULL", 0);
            NULL = tabState;
            TabState tabState2 = new TabState("STYLE", 1);
            STYLE = tabState2;
            TabState tabState3 = new TabState("NEW_STYLE", 2);
            NEW_STYLE = tabState3;
            TabState tabState4 = new TabState("TEMPLATE", 3);
            TEMPLATE = tabState4;
            TabState tabState5 = new TabState("TEMPLATE_INPUT", 4);
            TEMPLATE_INPUT = tabState5;
            TabState tabState6 = new TabState("MENTION_SUG", 5);
            MENTION_SUG = tabState6;
            TabState tabState7 = new TabState("HASH_SUG", 6);
            HASH_SUG = tabState7;
            TabState tabState8 = new TabState("FONT", 7);
            FONT = tabState8;
            TabState[] tabStateArr = {tabState, tabState2, tabState3, tabState4, tabState5, tabState6, tabState7, tabState8};
            $VALUES = tabStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabStateArr);
        }

        public static TabState valueOf(String str) {
            return (TabState) Enum.valueOf(TabState.class, str);
        }

        public TabState(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public void LJIIJ() {
        C0X72 c0x72 = this.y;
        if (c0x72 != null) {
            c0x72.onDismiss();
        }
        this.v = TabState.NULL;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public IBinder getEditTextWindowToken() {
        TextStickerEditText textStickerEditText = this.s;
        if (textStickerEditText != null) {
            return textStickerEditText.getWindowToken();
        }
        return null;
    }

    public int getFontSize() {
        TextStickerEditText textStickerEditText = this.s;
        if (textStickerEditText != null) {
            return textStickerEditText.getEditFontSize();
        }
        return 0;
    }

    public final C738060SqX getKeva() {
        return (C738060SqX) this.H.getValue();
    }

    public final TextStickerTextWrap getTextWrap() {
        return C744300T1l.LIZLLL(this.A, this.s);
    }

    public List<TextStickerTextWrap> getTextWrapList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getTextWrap());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public void LJIIJJI() {
        C1371290lgC c1371290lgC = this.o.LIZ;
        if (c1371290lgC != null) {
            c1371290lgC.LJFF();
        }
        C0X72 c0x72 = this.y;
        if (c0x72 != null) {
            c0x72.onShow();
        }
    }

    public Point getEditInputCenterPoint() {
        DisplayMetrics displayMetrics;
        Context context = this.K;
        int i = 0;
        if (context != null && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
            i = displayMetrics.widthPixels;
        }
        View view = this.u;
        Intrinsics.checkNotNull(view);
        return new Point(i / 2, ((int) C04AB.LIZ(this.K, 52.0f)) + (view.getHeight() / 2));
    }

    public Point getEditInputScreenCenterPoint() {
        int[] iArr = new int[2];
        View view = this.u;
        Intrinsics.checkNotNull(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        View view2 = this.u;
        Intrinsics.checkNotNull(view2);
        int width = view2.getWidth() / 2;
        View view3 = this.u;
        Intrinsics.checkNotNull(view3);
        Point point = new Point(width, view3.getHeight() / 2);
        int iLJIIIZ = (iArr[0] + point.x) - C736350Snm.LJIIIZ(C736350Snm.LIZ);
        View view4 = this.u;
        Intrinsics.checkNotNull(view4);
        return new Point(iLJIIIZ, ((int) view4.getY()) + point.y);
    }

    public final void setEditTextSticker(TextStickerV2 textStickerV2) {
        this.D = textStickerV2;
    }

    public final void setEffectTextMode(boolean z) {
        this.C = z;
    }

    public final void setGeneralFontSize(int i) {
        this.j = i;
    }

    public final void setMBubbleViewDismiss(Function0<Unit> function0) {
        this.L = function0;
    }

    public final void setMCreationId(String str) {
        this.G = str;
    }

    public final void setMData(TextStickerData textStickerData) {
        this.E = textStickerData;
    }

    public final void setMEditText(TextStickerEditText textStickerEditText) {
        this.s = textStickerEditText;
    }

    public final void setMInputLayout(View view) {
        this.u = view;
    }

    public final void setMOtherTextWikiNum(int i) {
        this.B = i;
    }

    public void setMRootView(View view) {
        this.r = view;
    }

    public final void setMShowBottomTab(Function1<? super Boolean, Unit> function1) {
        this.F = function1;
    }

    public final void setMShowListener(C0SYC c0syc) {
        this.x = c0syc;
    }

    public final void setMShowV2Listener(C0X72 c0x72) {
        this.y = c0x72;
    }

    public final void setMTextStickerInputMobListener(InterfaceC709600Rlj interfaceC709600Rlj) {
        this.z = interfaceC709600Rlj;
    }

    public final void setNewIcon(boolean z) {
        this.q = z;
    }

    public final void setNewStyle(boolean z) {
        this.f9673J = z;
    }

    public final void setResultUnit(Function4<? super List<TextStickerTextWrap>, ? super C737990SqQ, ? super C1361440lQJ, ? super Boolean, Unit> function4) {
        this.M = function4;
    }

    public final void setStickerCountCallback(InterfaceC2179151AAc interfaceC2179151AAc) {
        this.w = interfaceC2179151AAc;
    }

    public final void setTextSizeChanged(boolean z) {
        this.I = z;
    }

    public final void setTitleLayout(View view) {
        this.f9675t = view;
    }

    public C1360650lP2 LJIILJJIL(boolean z) {
        return new C1360650lP2(this);
    }

    public C1361390lQE LJIILL(boolean z) {
        return new C1361390lQE(this);
    }

    public Font LJIILLIIL(boolean z) {
        return new Font();
    }

    public C744830T3m LJIIZILJ(boolean z) {
        return new C744830T3m(this);
    }

    public final void setMAlign(C1360650lP2 c1360650lP2) {
        Intrinsics.checkNotNullParameter(c1360650lP2, "<set-?>");
        this.l = c1360650lP2;
    }

    public final void setMColor(C1361390lQE c1361390lQE) {
        Intrinsics.checkNotNullParameter(c1361390lQE, "<set-?>");
        this.f9674m = c1361390lQE;
    }

    public final void setMFont(Font font) {
        Intrinsics.checkNotNullParameter(font, "<set-?>");
        this.o = font;
    }

    public final void setMReadText(C738010SqS c738010SqS) {
        Intrinsics.checkNotNullParameter(c738010SqS, "<set-?>");
        this.n = c738010SqS;
    }

    public final void setMShade(C744830T3m c744830T3m) {
        Intrinsics.checkNotNullParameter(c744830T3m, "<set-?>");
        this.k = c744830T3m;
    }

    public final void setTabState(TabState tabState) {
        Intrinsics.checkNotNullParameter(tabState, "<set-?>");
        this.v = tabState;
    }

    public void setTextStickerInputMobListener(InterfaceC709600Rlj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z = listener;
    }

    public final void setTextStructWrapList(List<InteractTextStructWrap> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.A = list;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.BaseTextStickerInputLayoutV3", "com_ss_android_ugc_aweme_editSticker_text_BaseTextStickerInputLayoutV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setData(TextStickerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.E = data;
        TextStickerEditText.FillMode mode = data.getBgFillMode();
        int color = data.getColor();
        int align = data.getAlign();
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.k.LIZLLL(mode);
        this.l.LIZLLL(align);
        C1361390lQE c1361390lQE = this.f9674m;
        c1361390lQE.LIZ = color;
        c1361390lQE.LIZIZ();
        if (!TextUtils.isEmpty(data.getFontType())) {
            Font font = this.o;
            String fontType = data.getFontType();
            Intrinsics.checkNotNull(fontType);
            font.LJFF(fontType);
        }
    }

    public final void LJIJJLI(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextStickerEditText textStickerEditText;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ViewGroup.LayoutParams layoutParams = null;
        setMRootView(LayoutInflater.from(this.K).inflate(LJIJI(z), (ViewGroup) null));
        View mRootView = getMRootView();
        if (mRootView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.input_layout);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View mRootView2 = getMRootView();
        if (mRootView2 != null) {
            textStickerEditText = (TextStickerEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView2, R.id.fpt);
        } else {
            textStickerEditText = null;
        }
        this.s = textStickerEditText;
        this.k = LJIIZILJ(z);
        this.l = LJIILJJIL(z);
        this.f9674m = LJIILL(z);
        this.o = LJIILLIIL(z);
        this.n = new C738010SqS(this);
        this.k.LIZ(getMRootView());
        this.l.LIZ(getMRootView());
        this.f9674m.LIZ(getMRootView());
        final C738010SqS c738010SqS = this.n;
        View mRootView3 = getMRootView();
        if (mRootView3 != null) {
            c738010SqS.getClass();
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView3, R.id.vgq);
        } else {
            imageView = null;
        }
        c738010SqS.LIZ = imageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = c738010SqS.LIZ;
        if (imageView2 != null) {
            C1473905j4.LIZIZ(imageView2);
        }
        ImageView imageView3 = c738010SqS.LIZ;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS29S0200000_16(c738010SqS.LIZLLL, c738010SqS, 46));
        }
        TextStickerEditText mEditText = c738010SqS.LIZLLL.getMEditText();
        if (mEditText != null) {
            mEditText.addTextChangedListener(new C288270BBm() { // from class: X.0Sqj
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    int i;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(s, "s");
                    String string = s.toString();
                    int length = string.length() - 1;
                    int i2 = 0;
                    boolean z3 = false;
                    while (i2 <= length) {
                        if (!z3) {
                            i = i2;
                        } else {
                            i = length;
                        }
                        if (Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z3) {
                            if (!z2) {
                                z3 = true;
                            } else {
                                i2++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    if (TextUtils.isEmpty(string.subSequence(i2, length + 1).toString())) {
                        c738010SqS.LIZ();
                        return;
                    }
                    C738010SqS c738010SqS2 = c738010SqS;
                    ImageView imageView4 = c738010SqS2.LIZ;
                    if (imageView4 != null) {
                        imageView4.setClickable(true);
                    }
                    c738010SqS2.LIZIZ(c738010SqS2.LIZIZ);
                }
            });
        }
        this.o.LIZJ(getMRootView());
        C0X70 c0x70 = this.p;
        getMRootView();
        View mRootView4 = c0x70.LIZIZ.getMRootView();
        if (mRootView4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView4, R.id.zjx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3 = c0x70.LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(baseTextStickerInputLayoutV3, new ACListenerS54S0100000_17(baseTextStickerInputLayoutV3, 7));
        C1473905j4.LIZIZ(baseTextStickerInputLayoutV3);
        c0x70.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ATListenerS251S0000000_17(2));
        View mRootView5 = getMRootView();
        if (mRootView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRootView5, new ACListenerS54S0100000_17(this, 6));
        }
        LJIJJ(getMRootView());
        addView(getMRootView());
        View mRootView6 = getMRootView();
        if (mRootView6 != null) {
            layoutParams = mRootView6.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = C706770RhA.LJIILIIL(this.K);
        View mRootView7 = getMRootView();
        if (mRootView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mRootView7, layoutParams2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseTextStickerInputLayoutV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextStickerInputLayoutV3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = C740940SvB.LIZ;
        this.k = LJIIZILJ(false);
        this.l = LJIILJJIL(false);
        this.f9674m = LJIILL(false);
        this.n = new C738010SqS(this);
        this.o = LJIILLIIL(false);
        this.p = new C0X70(this);
        this.v = TabState.NULL;
        this.A = new ArrayList();
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(73));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040694});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.K = context;
        LJIJJLI(false);
    }
}
