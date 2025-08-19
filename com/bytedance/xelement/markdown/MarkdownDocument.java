package com.bytedance.xelement.markdown;

import X.C0IO7;
import X.C1274400j9v;
import X.C1893380zGH;
import X.C2223271BtC;
import X.C2223281BtD;
import X.C2223301BtF;
import X.C2223311BtG;
import X.C2292891EiC;
import X.C2292901EiD;
import X.InterfaceC2293031EiQ;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.facebook.drawee.drawable.ScalingUtils;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.Assertions;
import com.lynx.tasm.behavior.shadow.MeasureParam;
import com.lynx.tasm.behavior.shadow.MeasureResult;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.ShadowStyle;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.fontface.FontFaceManager;
import com.lynx.tasm.utils.GradientUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttreader.tttext.lite.JavaFontManager;
import com.ttreader.tttext.lite.TTFont;
import com.ttreader.tttext.lite.TTTextDefinition;
import com.ttreader.tttext.lite.TTTextUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class MarkdownDocument {
    public InterfaceC2293031EiQ mLoader;
    public MarkdownShadowNode mShadowNode;
    public final long mInstance = nativeCreateInstance();
    public C0IO7 mResourceManager = new C0IO7();

    public static native void initial();

    private native void nativeAllowBreakAroundPunctuation(long j, boolean z);

    private native long nativeCreateInstance();

    private native void nativeDestroyInstance(long j);

    private native byte[] nativeDraw(long j);

    private native byte[] nativeDrawWithCursor(long j, int i, boolean z);

    private native int[] nativeGetCharRangeByPoint(long j, float f, float f2, int i);

    private native String nativeGetContentByCharRange(long j, int i, int i2);

    private native float[] nativeGetCursorPosition(long j, int i, boolean z);

    private native String nativeGetImageByTouchPosition(long j, float f, float f2);

    private native String[] nativeGetImages(long j);

    private native float[] nativeGetInlineViewOrigin(long j, String str);

    private native String[] nativeGetLinkByPosition(long j, float f, float f2);

    private native float[] nativeGetLinkRects(long j);

    private native String[] nativeGetLinks(long j);

    private native int nativeGetMaxTypewriterStep(long j);

    private native int nativeGetPageCharCount(long j);

    private native float[] nativeGetSelectionRectByCharPos(long j, long j2, long j3);

    private native int[] nativeGetSyntaxRange(long j, String str);

    private native float[] nativeLayout(long j, float f, float f2, int i);

    private native int nativeOnTouchEvent(long j, int i, float f, float f2);

    private native void nativeParse(long j, String str, int i, int i2, float f);

    private native void nativeSetStyle(long j, byte[] bArr);

    private native int nativeTypewriterStepToChar(long j, int i);

    public C0IO7 getResourceManager() {
        return this.mResourceManager;
    }

    public String[] getImages() {
        return nativeGetImages(this.mInstance);
    }

    public int getMaxTypewriterStep() {
        return nativeGetMaxTypewriterStep(this.mInstance);
    }

    public int getPageCharCount() {
        return nativeGetPageCharCount(this.mInstance);
    }

    public void finalize() throws Throwable {
        super.finalize();
        nativeDestroyInstance(this.mInstance);
    }

    public ArrayList<C2292891EiC> getLinks() {
        boolean z;
        ArrayList<C2292891EiC> arrayList = new ArrayList<>();
        String[] strArrNativeGetLinks = nativeGetLinks(this.mInstance);
        float[] fArrNativeGetLinkRects = nativeGetLinkRects(this.mInstance);
        if (strArrNativeGetLinks != null && fArrNativeGetLinkRects != null) {
            int length = fArrNativeGetLinkRects.length / 4;
            int i = length * 2;
            if (strArrNativeGetLinks.length == i) {
                z = true;
            } else {
                z = false;
            }
            Assertions.assertCondition(z);
            if (strArrNativeGetLinks.length != i) {
                return arrayList;
            }
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 4;
                int i4 = i2 * 2;
                C2292891EiC c2292891EiC = new C2292891EiC();
                c2292891EiC.LIZJ = i2;
                c2292891EiC.LIZ = strArrNativeGetLinks[i4];
                c2292891EiC.LIZIZ = strArrNativeGetLinks[i4 + 1];
                c2292891EiC.LIZLLL = new RectF(TTTextUtils.Dp2Px(fArrNativeGetLinkRects[i3]), TTTextUtils.Dp2Px(fArrNativeGetLinkRects[i3 + 1]), TTTextUtils.Dp2Px(fArrNativeGetLinkRects[i3 + 2]), TTTextUtils.Dp2Px(fArrNativeGetLinkRects[i3 + 3]));
                arrayList.add(c2292891EiC);
            }
        }
        return arrayList;
    }

    public void allowBreakAroundPunctuation(boolean z) {
        nativeAllowBreakAroundPunctuation(this.mInstance, z);
    }

    public int typewriterStepToChar(int i) {
        return nativeTypewriterStepToChar(this.mInstance, i);
    }

    public void draw(C2223271BtC c2223271BtC) {
        c2223271BtC.LIZ(nativeDraw(this.mInstance));
    }

    public float[] getInlineViewOrigin(String str) {
        float[] fArrNativeGetInlineViewOrigin = nativeGetInlineViewOrigin(this.mInstance, str);
        fArrNativeGetInlineViewOrigin[0] = TTTextUtils.Dp2Px(fArrNativeGetInlineViewOrigin[0]);
        fArrNativeGetInlineViewOrigin[1] = TTTextUtils.Dp2Px(fArrNativeGetInlineViewOrigin[1]);
        return fArrNativeGetInlineViewOrigin;
    }

    public ArrayList<C2292901EiD> getSyntaxRanges(String str) {
        int[] iArrNativeGetSyntaxRange = nativeGetSyntaxRange(this.mInstance, str);
        int length = iArrNativeGetSyntaxRange.length / 2;
        ArrayList<C2292901EiD> arrayList = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            C2292901EiD c2292901EiD = new C2292901EiD();
            int i2 = i * 2;
            c2292901EiD.LIZ = iArrNativeGetSyntaxRange[i2];
            c2292901EiD.LIZIZ = iArrNativeGetSyntaxRange[i2 + 1];
            arrayList.add(c2292901EiD);
        }
        return arrayList;
    }

    public void onTextOverflow(String str) {
        final MarkdownShadowNode markdownShadowNode = this.mShadowNode;
        if (markdownShadowNode != null && markdownShadowNode.isBindEvent("overflow")) {
            final LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(markdownShadowNode.getSignature(), "overflow");
            lynxDetailEvent.addDetail("type", str);
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zGK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    markdownShadowNode.getContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                }
            });
        }
    }

    public void setStyle(ReadableMap readableMap) {
        if (readableMap == null) {
            nativeSetStyle(this.mInstance, null);
            return;
        }
        C1274400j9v c1274400j9v = new C1274400j9v();
        try {
            c1274400j9v.LIZIZ(readableMap.asHashMap());
            nativeSetStyle(this.mInstance, c1274400j9v.LIZ.toByteArray());
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.xe.mar4.MarkdownDocument", "setStyle", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float[] getRunDelegateSize(int r5) {
        /*
            r4 = this;
            X.0IO7 r1 = r4.mResourceManager
            if (r5 < 0) goto L1d
            java.util.ArrayList<X.1EiK> r0 = r1.LIZ
            int r0 = r0.size()
            if (r5 >= r0) goto L20
            java.util.ArrayList<X.1EiK> r0 = r1.LIZ
            java.lang.Object r2 = r0.get(r5)
            X.1EiK r2 = (X.InterfaceC2292971EiK) r2
        L14:
            r0 = 3
            float[] r3 = new float[r0]
            r3 = {x0044: FILL_ARRAY_DATA , data: [0, 0, 0} // fill-array
            if (r2 != 0) goto L22
            return r3
        L1d:
            r1.getClass()
        L20:
            r2 = 0
            goto L14
        L22:
            float r0 = r2.LIZ()
            float r1 = com.ttreader.tttext.lite.TTTextUtils.Px2Dp(r0)
            r0 = 0
            r3[r0] = r1
            float r0 = r2.LIZIZ()
            float r1 = com.ttreader.tttext.lite.TTTextUtils.Px2Dp(r0)
            r0 = 1
            r3[r0] = r1
            float r0 = r2.LIZJ()
            float r1 = com.ttreader.tttext.lite.TTTextUtils.Px2Dp(r0)
            r0 = 2
            r3[r0] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.xelement.markdown.MarkdownDocument.getRunDelegateSize(int):float[]");
    }

    public int loadFont(String str) {
        TTFont tTFont;
        final MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) this.mLoader;
        markdownShadowNode.getClass();
        if (!TextUtils.isEmpty(str)) {
            Typeface typeface = TypefaceCache.getTypeface(markdownShadowNode.getContext(), str, 0);
            if (typeface == null) {
                FontFaceManager.getInstance().getTypeface(markdownShadowNode.getContext(), str, 0, new TypefaceCache.TypefaceListener(markdownShadowNode) { // from class: X.1Ei3
                    public final WeakReference<ShadowNode> a;

                    {
                        this.a = new WeakReference<>(markdownShadowNode);
                    }

                    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
                    public final void onTypefaceUpdate(Typeface typeface2, int i) {
                        ShadowNode shadowNode = this.a.get();
                        if (shadowNode != null && !shadowNode.isDestroyed()) {
                            if (shadowNode instanceof MarkdownShadowNode) {
                                MarkdownShadowNode markdownShadowNode2 = (MarkdownShadowNode) shadowNode;
                                markdownShadowNode2.setStyleSheet(markdownShadowNode2.f);
                            }
                            shadowNode.markDirty();
                        }
                    }
                });
                tTFont = null;
            } else {
                tTFont = new TTFont();
                tTFont.face = typeface;
                tTFont.font_style = TTTextDefinition.FontStyle.kNormal;
                tTFont.font_weight = TTTextDefinition.FontWeight.kNormal_400;
            }
        } else {
            tTFont = null;
        }
        this.mResourceManager.getClass();
        if (tTFont == null) {
            return 0;
        }
        return JavaFontManager.GetInstance().RegisterFont(tTFont);
    }

    public String getContentByCharRange(int i, int i2) {
        return nativeGetContentByCharRange(this.mInstance, i, i2);
    }

    public String getImageByTouchPosition(float f, float f2) {
        return nativeGetImageByTouchPosition(this.mInstance, TTTextUtils.Px2Dp(f), TTTextUtils.Px2Dp(f2));
    }

    public String[] getLinkByTouchPosition(float f, float f2) {
        return nativeGetLinkByPosition(this.mInstance, TTTextUtils.Px2Dp(f), TTTextUtils.Px2Dp(f2));
    }

    public MarkdownDocument(InterfaceC2293031EiQ interfaceC2293031EiQ, MarkdownShadowNode markdownShadowNode) {
        this.mLoader = interfaceC2293031EiQ;
        this.mShadowNode = markdownShadowNode;
    }

    public float[] findCursorPosition(int i, boolean z) {
        float[] fArrNativeGetCursorPosition = nativeGetCursorPosition(this.mInstance, i, z);
        fArrNativeGetCursorPosition[0] = TTTextUtils.Dp2Px(fArrNativeGetCursorPosition[0]);
        fArrNativeGetCursorPosition[1] = TTTextUtils.Dp2Px(fArrNativeGetCursorPosition[1]);
        fArrNativeGetCursorPosition[3] = TTTextUtils.Dp2Px(fArrNativeGetCursorPosition[3]);
        return fArrNativeGetCursorPosition;
    }

    public ArrayList<RectF> getSelectionRectByCharPos(long j, long j2) {
        int length;
        float[] fArrNativeGetSelectionRectByCharPos = nativeGetSelectionRectByCharPos(this.mInstance, j, j2);
        if (fArrNativeGetSelectionRectByCharPos == null) {
            length = 0;
        } else {
            length = fArrNativeGetSelectionRectByCharPos.length / 4;
        }
        ArrayList<RectF> arrayList = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            int i2 = i * 4;
            arrayList.add(new RectF(TTTextUtils.Dp2Px(fArrNativeGetSelectionRectByCharPos[i2]), TTTextUtils.Dp2Px(fArrNativeGetSelectionRectByCharPos[i2 + 1]), TTTextUtils.Dp2Px(fArrNativeGetSelectionRectByCharPos[i2 + 2]), TTTextUtils.Dp2Px(fArrNativeGetSelectionRectByCharPos[i2 + 3])));
        }
        return arrayList;
    }

    public void drawWithCursor(C2223271BtC c2223271BtC, int i, boolean z) {
        c2223271BtC.LIZ(nativeDrawWithCursor(this.mInstance, i, z));
    }

    public int[] getCharRangeByPoint(float f, float f2, int i) {
        return nativeGetCharRangeByPoint(this.mInstance, TTTextUtils.Px2Dp(f), TTTextUtils.Px2Dp(f2), i);
    }

    public int onTouchEvent(int i, float f, float f2) {
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    if (i != 3) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                }
            } else {
                i2 = 3;
            }
        }
        return nativeOnTouchEvent(this.mInstance, i2, TTTextUtils.Px2Dp(f), TTTextUtils.Px2Dp(f2));
    }

    public float[] layoutMarkdown(float f, float f2, int i) {
        float[] fArrNativeLayout = nativeLayout(this.mInstance, TTTextUtils.Px2Dp(f), TTTextUtils.Px2Dp(f2), i);
        fArrNativeLayout[0] = TTTextUtils.Dp2Px(fArrNativeLayout[0]);
        fArrNativeLayout[1] = TTTextUtils.Dp2Px(fArrNativeLayout[1]);
        return fArrNativeLayout;
    }

    public int measureInlineView(String str, float f, float f2) {
        C2223301BtF c2223301BtF;
        InterfaceC2293031EiQ interfaceC2293031EiQ = this.mLoader;
        float fDp2Px = TTTextUtils.Dp2Px(f);
        float fDp2Px2 = TTTextUtils.Dp2Px(f2);
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) interfaceC2293031EiQ;
        int i = 0;
        while (true) {
            if (i < markdownShadowNode.getChildCount()) {
                ShadowNode childAt = markdownShadowNode.getChildAt(i);
                if (childAt instanceof NativeLayoutNodeRef) {
                    NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) childAt;
                    if (nativeLayoutNodeRef.getIdSelector() != null && nativeLayoutNodeRef.getIdSelector().equals(str)) {
                        MeasureParam measureParam = new MeasureParam();
                        if (fDp2Px <= 0.0f) {
                            fDp2Px = markdownShadowNode.v.mWidth;
                        }
                        measureParam.mWidth = fDp2Px;
                        if (fDp2Px2 <= 0.0f) {
                            fDp2Px2 = markdownShadowNode.v.mHeight;
                        }
                        measureParam.mHeight = fDp2Px2;
                        MeasureParam measureParam2 = markdownShadowNode.v;
                        measureParam.mWidthMode = measureParam2.mWidthMode;
                        measureParam.mHeightMode = measureParam2.mHeightMode;
                        MeasureResult measureResultMeasureNativeNodeWithBaseline = nativeLayoutNodeRef.measureNativeNodeWithBaseline(markdownShadowNode.w, measureParam);
                        ShadowStyle shadowStyle = nativeLayoutNodeRef.getShadowStyle();
                        int widthResult = (int) measureResultMeasureNativeNodeWithBaseline.getWidthResult();
                        int heightResult = (int) measureResultMeasureNativeNodeWithBaseline.getHeightResult();
                        c2223301BtF = new C2223301BtF(widthResult, heightResult, (int) measureResultMeasureNativeNodeWithBaseline.getBaselineResult(), str);
                        if (shadowStyle != null) {
                            int i2 = shadowStyle.verticalAlign;
                            float f3 = shadowStyle.verticalAlignLength;
                            float f4 = markdownShadowNode.H;
                            if (i2 == 9) {
                                c2223301BtF.LIZJ = f3;
                            } else if (i2 != 11 && i2 != 6) {
                                c2223301BtF.LIZJ = 0.0f;
                            } else {
                                c2223301BtF.LIZJ = ((heightResult + (f4 * 0.6f)) / 2.0f) - c2223301BtF.LIZLLL;
                            }
                        }
                    }
                }
                i++;
            } else {
                c2223301BtF = null;
                break;
            }
        }
        return this.mResourceManager.LIZ(c2223301BtF);
    }

    public void parseMarkdown(String str, int i, int i2, float f) {
        nativeParse(this.mInstance, str, i, i2, TTTextUtils.Px2Dp(f));
    }

    public int generateBackground(String str, float f, float f2, float f3) {
        Object obj = this.mLoader;
        TTTextUtils.Dp2Px(f);
        float fDp2Px = TTTextUtils.Dp2Px(f2);
        float fDp2Px2 = TTTextUtils.Dp2Px(f3);
        ShadowNode shadowNode = (ShadowNode) obj;
        shadowNode.getClass();
        LynxBackground lynxBackground = new LynxBackground(shadowNode.getContext());
        if (!TextUtils.isEmpty(str)) {
            float f4 = shadowNode.getContext().getScreenMetrics().widthPixels;
            ReadableArray gradientArray = GradientUtils.getGradientArray(str, f4, 1.0f, 1.0f, fDp2Px2, fDp2Px, 1.0f, f4, r1.heightPixels);
            if (gradientArray != null) {
                lynxBackground.setLayerImage(gradientArray, null);
            }
        }
        return this.mResourceManager.LIZ(new C2223311BtG(lynxBackground));
    }

    public int loadImage(String str, float f, float f2, float f3, float f4) {
        C2223281BtD c2223281BtD;
        InterfaceC2293031EiQ interfaceC2293031EiQ = this.mLoader;
        float fDp2Px = TTTextUtils.Dp2Px(f);
        float fDp2Px2 = TTTextUtils.Dp2Px(f2);
        float fDp2Px3 = TTTextUtils.Dp2Px(f3);
        float fDp2Px4 = TTTextUtils.Dp2Px(f4);
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) interfaceC2293031EiQ;
        C1893380zGH c1893380zGH = (C1893380zGH) ((HashMap) markdownShadowNode.Q).get(str);
        if (c1893380zGH == null) {
            c1893380zGH = new C1893380zGH(markdownShadowNode.i, ScalingUtils.ScaleType.FIT_CENTER, markdownShadowNode.getContext(), str, markdownShadowNode.E);
            ((HashMap) markdownShadowNode.Q).put(str, c1893380zGH);
        }
        if (c1893380zGH.LIZLLL) {
            float f5 = c1893380zGH.LIZ;
            float f6 = c1893380zGH.LIZIZ;
            if (fDp2Px > 0.0f) {
                if (fDp2Px2 <= 0.0f) {
                    fDp2Px2 = (f6 * fDp2Px) / f5;
                }
            } else if (fDp2Px2 > 0.0f) {
                fDp2Px = (f5 * fDp2Px2) / f6;
            } else {
                fDp2Px = f5;
                fDp2Px2 = f6;
            }
            if (fDp2Px3 > 0.0f && fDp2Px > fDp2Px3) {
                fDp2Px2 *= fDp2Px3 / fDp2Px;
            } else {
                fDp2Px3 = fDp2Px;
            }
            if (fDp2Px4 > 0.0f && fDp2Px2 > fDp2Px4) {
                fDp2Px3 *= fDp2Px4 / fDp2Px2;
            } else {
                fDp2Px4 = fDp2Px2;
            }
            c2223281BtD = new C2223281BtD(c1893380zGH, (int) fDp2Px3, (int) fDp2Px4);
        } else {
            c2223281BtD = null;
        }
        return this.mResourceManager.LIZ(c2223281BtD);
    }
}
