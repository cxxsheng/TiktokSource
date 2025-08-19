package com.ss.android.ugc.aweme.text.view;

import X.AbstractC707570RiS;
import X.C0QZ3;
import X.C0R03;
import X.C0T36;
import X.C0XNL;
import X.C2317371Fga;
import X.C423810Gcq;
import X.C694510R5y;
import X.C696650REe;
import X.C696660REf;
import X.C696720REl;
import X.C705340Rer;
import X.C744010T0i;
import X.C744300T1l;
import X.InterfaceC684500QmL;
import X.InterfaceC765180TtB;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordGestureOptimizeExperiment;
import com.ss.android.ugc.aweme.text.view.TextRecordLayout;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TextRecordLayout extends FrameLayout {
    public boolean A;
    public TextStickerInputLayout B;
    public final C696650REe C;
    public C0R03 D;
    public ShortVideoContext E;
    public InterfaceC684500QmL F;
    public final int G;
    public Function0<? extends ViewGroup> H;
    public String I;
    public FrameLayout a;
    public SmartImageView b;
    public View c;
    public View d;
    public TextView e;
    public C744010T0i f;
    public View g;
    public View h;
    public View i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public Fragment f13026m;
    public List<TextStickerTextWrap> n;
    public Point o;
    public long p;
    public float q;
    public float r;
    public final C694510R5y<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<Boolean> f13027t;
    public final C694510R5y<Boolean> u;
    public final C694510R5y<Boolean> v;
    public final C694510R5y<Boolean> w;
    public boolean x;
    public boolean y;
    public long z;

    public final View getBgView() {
        return this.c;
    }

    public final boolean getEnableClick() {
        return this.A;
    }

    public final C694510R5y<Boolean> getEnterEditViewEvent() {
        return this.v;
    }

    public final String getEnterMethod() {
        return this.I;
    }

    public final C0R03 getGestureApi() {
        return this.D;
    }

    public final Function0<ViewGroup> getGetParentLayout() {
        return this.H;
    }

    public final Fragment getMFragment() {
        return this.f13026m;
    }

    public final InterfaceC684500QmL getRecordUIApiComponent() {
        return this.F;
    }

    public final ShortVideoContext getShortVideoContext() {
        return this.E;
    }

    public final C694510R5y<Boolean> getStickerShowEvent() {
        return this.w;
    }

    public final C705340Rer<Boolean> getTextBgChangeEvent() {
        return this.f13027t;
    }

    public final C705340Rer<Boolean> getTextBgColorChangeEvent() {
        return this.s;
    }

    public final C694510R5y<Boolean> getTextRecordFinishEvent() {
        return this.u;
    }

    private final AbstractC707570RiS getDelegateGestureListener() {
        return new AbstractC707570RiS() { // from class: X.0REm
            @Override // X.C1FYZ
            public final C0RCS scene() {
                return new C0RCS() { // from class: X.0REn
                };
            }

            public final boolean LJIIL() {
                ShortVideoContext shortVideoContext = this.a.getShortVideoContext();
                if (shortVideoContext == null || shortVideoContext.x2 != 9) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onDoubleClick(MotionEvent motionEvent) {
                return LJIIL();
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                return LJIIL();
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return LJIIL();
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (!LJIIL() || event.getPointerCount() > 1) {
                    return false;
                }
                this.a.p = System.currentTimeMillis();
                this.a.q = event.getX();
                this.a.r = event.getY();
                return true;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                if (!LJIIL() || motionEvent == null || motionEvent.getPointerCount() > 1) {
                    return false;
                }
                if (this.a.getEnableClick() && System.currentTimeMillis() - this.a.p < 200 && (Math.abs(motionEvent.getX() - this.a.q) <= 5.0f || Math.abs(motionEvent.getY() - this.a.r) <= 5.0f)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TextRecordLayout textRecordLayout = this.a;
                    if (jCurrentTimeMillis - textRecordLayout.z > 500) {
                        textRecordLayout.setEnterMethod("click_screen");
                        this.a.v.LJI(Boolean.TRUE);
                        this.a.z = System.currentTimeMillis();
                    }
                }
                return true;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return LJIIL();
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return RecordGestureOptimizeExperiment.LIZ(this.a.getShortVideoContext());
            }
        };
    }

    public final String getCurFont() {
        String curFont;
        TextStickerInputLayout textStickerInputLayout = this.B;
        if (textStickerInputLayout == null || (curFont = textStickerInputLayout.getCurFont()) == null) {
            return "";
        }
        return curFont;
    }

    public final int getCurTextColor() {
        TextStickerInputLayout textStickerInputLayout = this.B;
        if (textStickerInputLayout != null) {
            return textStickerInputLayout.getCurColor();
        }
        return 0;
    }

    public final TextStickerData getTextStickerData() {
        if (this.f != null) {
            C744010T0i c744010T0i = this.f;
            Intrinsics.checkNotNull(c744010T0i);
            String text = c744010T0i.getText();
            C744010T0i c744010T0i2 = this.f;
            Intrinsics.checkNotNull(c744010T0i2);
            int flag = c744010T0i2.getCurMode().getFlag();
            C744010T0i c744010T0i3 = this.f;
            Intrinsics.checkNotNull(c744010T0i3);
            int curColor = c744010T0i3.getCurColor();
            C744010T0i c744010T0i4 = this.f;
            Intrinsics.checkNotNull(c744010T0i4);
            int curAlignTxt = c744010T0i4.getCurAlignTxt();
            C744010T0i c744010T0i5 = this.f;
            Intrinsics.checkNotNull(c744010T0i5);
            String curFontType = c744010T0i5.getCurFontType();
            C744010T0i c744010T0i6 = this.f;
            Intrinsics.checkNotNull(c744010T0i6);
            TextStickerData textStickerData = new TextStickerData(text, flag, curColor, curAlignTxt, curFontType, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, c744010T0i6.getEditFontSize(), null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -134217760, 4194303, null);
            textStickerData.setEditCenterPoint(this.o);
            List<TextStickerTextWrap> list = this.n;
            Intrinsics.checkNotNull(list);
            textStickerData.setTextWrapList(list);
            return textStickerData;
        }
        return null;
    }

    public final void LIZIZ() {
        TextStickerData textStickerData;
        Point editCenterPoint;
        View view;
        if (this.y) {
            return;
        }
        this.y = true;
        C0T36.LJIIIIZZ().LJIILL(C0T36.LJIIIIZZ().LIZLLL(3));
        TextStickerInputLayout textStickerInputLayout = this.B;
        if (textStickerInputLayout != null) {
            textStickerInputLayout.setVisibility(8);
            Fragment fragment = this.f13026m;
            if (fragment != null && fragment.getParentFragment() != null) {
                InterfaceC765180TtB interfaceC765180TtB = C2317371Fga.LIZJ;
                Fragment fragment2 = this.f13026m;
                Intrinsics.checkNotNull(fragment2);
                fragment2.getParentFragment();
                interfaceC765180TtB.getClass();
            }
            TextStickerInputLayout textStickerInputLayout2 = this.B;
            if (textStickerInputLayout2 != null) {
                textStickerInputLayout2.LIZIZ(true);
            }
            TextStickerInputLayout textStickerInputLayout3 = this.B;
            Intrinsics.checkNotNull(textStickerInputLayout3);
            if (C744300T1l.LJIILJJIL(textStickerInputLayout3.getTextWrapList())) {
                TextStickerInputLayout textStickerInputLayout4 = this.B;
                Intrinsics.checkNotNull(textStickerInputLayout4);
                int curTxtMode = textStickerInputLayout4.getCurTxtMode();
                TextStickerInputLayout textStickerInputLayout5 = this.B;
                Intrinsics.checkNotNull(textStickerInputLayout5);
                int curColor = textStickerInputLayout5.getCurColor();
                TextStickerInputLayout textStickerInputLayout6 = this.B;
                Intrinsics.checkNotNull(textStickerInputLayout6);
                int alignTxt = textStickerInputLayout6.getAlignTxt();
                String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(3);
                TextStickerInputLayout textStickerInputLayout7 = this.B;
                Intrinsics.checkNotNull(textStickerInputLayout7);
                textStickerData = new TextStickerData("", curTxtMode, curColor, alignTxt, strLIZLLL, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, textStickerInputLayout7.getFontSize(), null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -134217760, 4194303, null);
                TextStickerInputLayout textStickerInputLayout8 = this.B;
                Intrinsics.checkNotNull(textStickerInputLayout8);
                List<TextStickerTextWrap> textWrapList = textStickerInputLayout8.getTextWrapList();
                Intrinsics.checkNotNullExpressionValue(textWrapList, "getTextWrapList(...)");
                textStickerData.setTextWrapList(textWrapList);
                TextStickerInputLayout textStickerInputLayout9 = this.B;
                Intrinsics.checkNotNull(textStickerInputLayout9);
                Point editInputScreenCenterPoint = textStickerInputLayout9.getEditInputScreenCenterPoint();
                Intrinsics.checkNotNullExpressionValue(editInputScreenCenterPoint, "getEditInputScreenCenterPoint(...)");
                textStickerData.setEditCenterPoint(editInputScreenCenterPoint);
                editCenterPoint = textStickerData.getEditCenterPoint();
                this.o = editCenterPoint;
                this.n = textStickerData.getTextWrapList();
            } else {
                textStickerData = null;
                editCenterPoint = null;
            }
            if (textStickerData != null && C744300T1l.LJIILJJIL(textStickerData.getTextWrapList())) {
                if (C744300T1l.LJIILJJIL(textStickerData.getTextWrapList())) {
                    C744010T0i c744010T0i = this.f;
                    if (c744010T0i != null) {
                        c744010T0i.LJI(null, textStickerData.getTextWrapList());
                        C744010T0i c744010T0i2 = this.f;
                        if (c744010T0i2 != null) {
                            c744010T0i2.LJ(textStickerData.getBgFillMode(), textStickerData.getColor(), textStickerData.getAlign(), textStickerData.getFontType());
                        }
                    } else {
                        this.f = new C744010T0i(getContext(), null, textStickerData, false);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        C744010T0i c744010T0i3 = this.f;
                        if (c744010T0i3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744010T0i3, layoutParams);
                        }
                        FrameLayout frameLayout = this.a;
                        if (frameLayout != null) {
                            frameLayout.addView(this.f);
                        }
                        C744010T0i c744010T0i4 = this.f;
                        if (c744010T0i4 != null) {
                            c744010T0i4.LJI(null, textStickerData.getTextWrapList());
                        }
                        C744010T0i c744010T0i5 = this.f;
                        if (c744010T0i5 != null) {
                            c744010T0i5.LJ(textStickerData.getBgFillMode(), textStickerData.getColor(), textStickerData.getAlign(), textStickerData.getFontType());
                        }
                        C744010T0i c744010T0i6 = this.f;
                        if (c744010T0i6 != null) {
                            c744010T0i6.setAnimXY(editCenterPoint);
                        }
                    }
                    C744010T0i c744010T0i7 = this.f;
                    if (c744010T0i7 != null) {
                        c744010T0i7.setFontSize(textStickerData.getFontSize());
                    }
                    if (this.x) {
                        this.u.LJI(Boolean.FALSE);
                    }
                }
            } else if (this.f != null) {
                this.f = null;
                FrameLayout frameLayout2 = this.a;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, null);
                }
            }
            this.w.LJI(Boolean.FALSE);
            View view2 = this.k;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            C744010T0i c744010T0i8 = this.f;
            if (c744010T0i8 == null) {
                TextView textView = this.e;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                View view3 = this.l;
                if (view3 != null) {
                    view3.setVisibility(0);
                    return;
                }
                return;
            }
            c744010T0i8.setVisibility(0);
            if (this.f == null || (view = this.l) == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    public final void setEnableClick(boolean z) {
        this.A = z;
    }

    public final void setGestureApi(C0R03 c0r03) {
        this.D = c0r03;
    }

    public final void setGetParentLayout(Function0<? extends ViewGroup> function0) {
        this.H = function0;
    }

    public final void setMFragment(Fragment fragment) {
        this.f13026m = fragment;
    }

    public final void setRecordUIApiComponent(InterfaceC684500QmL interfaceC684500QmL) {
        this.F = interfaceC684500QmL;
    }

    public final void setShortVideoContext(ShortVideoContext shortVideoContext) {
        this.E = shortVideoContext;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.I = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tex.v.TextRecordLayout", "com_ss_android_ugc_aweme_text_view_TextRecordLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        GenericDraweeHierarchy hierarchy;
        C696720REl c696720REl = C696720REl.LJ;
        C696660REf c696660REfLIZJ = c696720REl.LIZJ();
        int i = c696720REl.LIZIZ + 1;
        if (i >= c696720REl.LIZ.size()) {
            i = 0;
        }
        String str = c696720REl.LIZ.get(i).LIZLLL;
        if (str != null) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), null);
        }
        if (c696660REfLIZJ.LIZ) {
            int[] iArr = c696660REfLIZJ.LIZIZ;
            if (iArr != null && iArr.length >= 2) {
                View view = this.d;
                if (view != null) {
                    view.setVisibility(0);
                }
                SmartImageView smartImageView = this.b;
                if (smartImageView != null) {
                    smartImageView.setVisibility(4);
                }
                View view2 = this.d;
                if (view2 != null) {
                    view2.setBackgroundColor(0);
                }
                View view3 = this.d;
                if (view3 != null) {
                    C0QZ3 c0qz3 = new C0QZ3();
                    c0qz3.LIZLLL(0);
                    GradientDrawable.Orientation o = GradientDrawable.Orientation.TR_BL;
                    Intrinsics.checkNotNullParameter(o, "o");
                    c0qz3.LJIIIZ = o;
                    int[] colors = c696660REfLIZJ.LIZIZ;
                    Intrinsics.checkNotNull(colors);
                    Intrinsics.checkNotNullParameter(colors, "colors");
                    c0qz3.LIZJ = colors;
                    view3.setBackground(c0qz3.LIZ());
                }
                this.f13027t.LJI(Boolean.valueOf(z));
                TextView textView = this.e;
                if (textView != null) {
                    textView.setTextColor(c696660REfLIZJ.LIZJ);
                    return;
                }
                return;
            }
            return;
        }
        String str2 = c696660REfLIZJ.LIZLLL;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c696660REfLIZJ.LIZLLL));
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setFadeDuration(0);
        }
        SmartImageView smartImageView3 = this.b;
        if (smartImageView3 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            smartImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        this.f13027t.LJI(Boolean.valueOf(z));
        SmartImageView smartImageView4 = this.b;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(0);
        }
        View view4 = this.d;
        if (view4 != null) {
            view4.setVisibility(4);
        }
        TextView textView2 = this.e;
        if (textView2 == null) {
            return;
        }
        textView2.setTextColor(c696660REfLIZJ.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextRecordLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = new Point();
        this.s = new C694510R5y<>();
        this.f13027t = new C694510R5y<>();
        this.u = new C694510R5y<>();
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.A = true;
        this.C = new C696650REe();
        this.G = C423810Gcq.LIZ(3.0d);
        this.I = "";
    }
}
