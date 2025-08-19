package com.ttreader.tthtmlparser.dyreader;

import X.C2222871BsY;
import X.C2223211Bt6;
import X.C2223231Bt8;
import X.InterfaceC2223151Bt0;
import X.InterfaceC2223161Bt1;
import X.InterfaceC2223171Bt2;
import X.InterfaceC2223221Bt7;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import com.ttreader.tttext.dyreader.JavaDrawerCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class TTEpubChapter {
    public static final List<WeakReference<TTEpubChapter>> chapters_ = new ArrayList();
    public final long instance_;
    public final C2222871BsY resource_manager_;

    private native void nativeAddLink(long j, int i, int i2, int i3, int i4, int i5);

    private native int[] nativeChapterExtraDelegates(long j);

    private native float[] nativeCharRectForRange(long j, int i, int i2, int i3);

    private native int nativeClosestLineForPoint(long j, int i, int i2, int i3);

    private native int nativeClosestPosForPoint(long j, int i, int i2, int i3);

    private native int[] nativeDelegateRangeInPage(long j, int i, int i2);

    private native void nativeDestroyChapter(long j);

    private native byte[] nativeDrawPage(long j, int i, boolean z);

    private native byte[] nativeDrawPage(long j, int i, boolean z, float f, long j2);

    private native int nativeFindPageByID(long j, String str);

    private native boolean nativeFirstParaAcrossPage(long j, int i);

    private native String nativeFootnoteContent(long j, String str, int i);

    private native int[] nativeFootnoteInPage(long j, int i);

    private native int[] nativeFootnoteRange(long j, int i, int i2);

    private native String nativeGetPageTextBackgroundColor(long j, int i, int i2);

    private native boolean nativeGetPageTextBold(long j, int i, int i2);

    private native String nativeGetPageTextColor(long j, int i, int i2);

    private native String nativeGetString(long j);

    private native boolean nativeHasPageBackground(long j, int i);

    private native boolean nativeIsLastLineOfParagraph(long j, int i, int i2);

    private native boolean nativeIsPageEndWithBorder(long j, int i);

    private native boolean nativeLastParaAcrossPage(long j, int i);

    private native int nativeLineForPos(long j, int i, int i2);

    private native int nativeLineIndexForPoint(long j, int i, int i2, int i3);

    private native int[] nativeLineRange(long j, int i, int i2, int i3, boolean z);

    private native String nativeLineString(long j, int i, int i2);

    private native int[] nativeLinkInPage(long j, int i);

    private native int[] nativeLinkRange(long j, int i, int i2);

    private native void nativeModifyParagraphTextBoldAndItalic(long j, int i, int i2, int i3, boolean z, boolean z2);

    private native void nativeModifyParagraphTextColor(long j, int i, int i2, int i3, int i4);

    private native void nativeModifyParagraphTextStyle(long j, int i, int i2, int i3, int i4, boolean z, boolean z2);

    private native int nativePageCount(long j);

    private native int[] nativePageData(long j, int i);

    private native int[] nativePageExtraDelagates(long j, int i);

    private native float nativePageLayoutBottom(long j, int i);

    private native float nativePageLayoutedHeight(long j, int i);

    private native float nativePageLayoutedTop(long j, int i);

    private native String[] nativePageLineString(long j, int i, int i2);

    private native float nativePageMarginBottom(long j, int i);

    private native int[] nativePageRange(long j, int i);

    private native int nativePageRowCount(long j, int i);

    private native int[] nativePageRunDelegates(long j, int i);

    private native float[] nativePageSize(long j, int i);

    private native String nativePageText(long j, int i);

    private native int nativeParagraphCount(long j);

    private native int[] nativeParagraphInPage(long j, int i);

    private native int[] nativeParagraphRange(long j, int i);

    private native int[] nativeParagraphRangeInPage(long j, int i, int i2);

    private native String nativeParagraphText(long j, int i);

    private native int[] nativePointRange(long j, int i, int i2, int i3);

    private native int[] nativeRangeForFloatElementsInLine(long j, int i, int i2);

    private native float[] nativeRectForExtraDelegate(long j, int i, int i2);

    private native float[] nativeRectForFloatElementsInLine(long j, int i, int i2);

    private native float[] nativeRectForLine(long j, int i, int i2, int i3);

    private native float[] nativeRectForPos(long j, int i, int i2);

    private native float[] nativeRectForRange(long j, int i, int i2, int i3);

    private native float[] nativeRectForRunDelegate(long j, int i, int i2);

    private native void nativeRemoveAllLink(long j, int i);

    private native void nativeRemoveLink(long j, int i, int i2);

    private native float[] nativeSelectionRect(long j, int i, int i2, int i3);

    private native void nativeSetPageTextBackgroundColor(long j, int i, int i2, int i3, String str);

    private native void nativeSetPageTextBold(long j, int i, int i2, int i3, boolean z);

    private native void nativeSetPageTextColor(long j, int i, int i2, int i3, String str);

    public long GetInstance() {
        return this.instance_;
    }

    public C2222871BsY GetResourceManager() {
        return this.resource_manager_;
    }

    public String GetString() {
        return nativeGetString(this.instance_);
    }

    public InterfaceC2223161Bt1[] ChapterExtraDelegates() {
        checkState();
        return ToRunDelegates(nativeChapterExtraDelegates(this.instance_));
    }

    public int PageCount() {
        checkState();
        return nativePageCount(this.instance_);
    }

    public int ParagraphCount() {
        checkState();
        return nativeParagraphCount(this.instance_);
    }

    public void finalize() throws Throwable {
        RemoveChapter(this);
        super.finalize();
        nativeDestroyChapter(this.instance_);
    }

    private void checkState() {
        if (this.instance_ != 0) {
        } else {
            throw new IllegalStateException("instance_ is null");
        }
    }

    private RectF ToRect(float[] fArr) {
        return ToRect(fArr, 0);
    }

    public boolean IsPageEndWithBorder(int i) {
        return nativeIsPageEndWithBorder(this.instance_, i);
    }

    public static void AddChapter(TTEpubChapter tTEpubChapter) {
        List<WeakReference<TTEpubChapter>> list = chapters_;
        synchronized (list) {
            list.add(new WeakReference<>(tTEpubChapter));
        }
    }

    private Range ToRange(int[] iArr) {
        return new Range(iArr[0], iArr[1]);
    }

    public int FindPageByID(String str) {
        checkState();
        return nativeFindPageByID(this.instance_, str);
    }

    public boolean IsFirstParagraphAcrossPage(int i) {
        long j = this.instance_;
        if (j == 0) {
            return false;
        }
        return nativeFirstParaAcrossPage(j, i);
    }

    public boolean IsLastParagraphAcrossPage(int i) {
        long j = this.instance_;
        if (j == 0) {
            return false;
        }
        return nativeLastParaAcrossPage(j, i);
    }

    public float PageBottomMargin(int i) {
        return TTEpubUtils.Dp2Px(nativePageMarginBottom(this.instance_, i));
    }

    public TTEpubPageData PageData(int i) {
        return new TTEpubPageData(nativePageData(this.instance_, i));
    }

    public float PageLayoutedBottom(int i) {
        return TTEpubUtils.Dp2Px(nativePageLayoutBottom(this.instance_, i));
    }

    public float PageLayoutedHeight(int i) {
        return TTEpubUtils.Dp2Px(nativePageLayoutedHeight(this.instance_, i));
    }

    public float PageLayoutedTop(int i) {
        return TTEpubUtils.Dp2Px(nativePageLayoutedTop(this.instance_, i));
    }

    public Range PageRange(int i) {
        checkState();
        return ToRange(nativePageRange(this.instance_, i));
    }

    public int PageRowCount(int i) {
        checkState();
        return nativePageRowCount(this.instance_, i);
    }

    public C2223231Bt8 PageSize(int i) {
        checkState();
        return ToSize(nativePageSize(this.instance_, i));
    }

    public String PageText(int i) {
        checkState();
        return nativePageText(this.instance_, i);
    }

    public int[] ParagraphInPage(int i) {
        checkState();
        return nativeParagraphInPage(this.instance_, i);
    }

    public String ParagraphText(int i) {
        long j = this.instance_;
        if (j == 0) {
            return "";
        }
        return nativeParagraphText(j, i);
    }

    public void RemoveAllLinkInPage(int i) {
        long j = this.instance_;
        if (j == 0) {
            return;
        }
        nativeRemoveAllLink(j, i);
    }

    public boolean hasPageBackground(int i) {
        checkState();
        return nativeHasPageBackground(this.instance_, i);
    }

    private InterfaceC2223161Bt1[] ToRunDelegates(int[] iArr) {
        InterfaceC2223161Bt1[] interfaceC2223161Bt1Arr = new InterfaceC2223161Bt1[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            interfaceC2223161Bt1Arr[i] = this.resource_manager_.LJFF(iArr[i]);
        }
        return interfaceC2223161Bt1Arr;
    }

    public InterfaceC2223161Bt1[] PageAttachments(int i) {
        checkState();
        int[] iArrNativePageRunDelegates = nativePageRunDelegates(this.instance_, i);
        int length = iArrNativePageRunDelegates.length;
        InterfaceC2223161Bt1[] interfaceC2223161Bt1Arr = new InterfaceC2223161Bt1[length];
        for (int i2 = 0; i2 < length; i2++) {
            interfaceC2223161Bt1Arr[i2] = this.resource_manager_.LJFF(iArrNativePageRunDelegates[i2]);
        }
        return interfaceC2223161Bt1Arr;
    }

    public InterfaceC2223161Bt1[] PageExtraAttachments(int i) {
        checkState();
        int[] iArrNativePageExtraDelagates = nativePageExtraDelagates(this.instance_, i);
        int length = iArrNativePageExtraDelagates.length;
        InterfaceC2223161Bt1[] interfaceC2223161Bt1Arr = new InterfaceC2223161Bt1[length];
        for (int i2 = 0; i2 < length; i2++) {
            interfaceC2223161Bt1Arr[i2] = this.resource_manager_.LJFF(iArrNativePageExtraDelagates[i2]);
        }
        return interfaceC2223161Bt1Arr;
    }

    public InterfaceC2223151Bt0[] PageLinks(int i) {
        checkState();
        int[] iArrNativeLinkInPage = nativeLinkInPage(this.instance_, i);
        int length = iArrNativeLinkInPage.length;
        InterfaceC2223151Bt0[] interfaceC2223151Bt0Arr = new InterfaceC2223151Bt0[length];
        for (int i2 = 0; i2 < length; i2++) {
            interfaceC2223151Bt0Arr[i2] = this.resource_manager_.LJ(iArrNativeLinkInPage[i2]);
        }
        return interfaceC2223151Bt0Arr;
    }

    public Range ParagraphRange(int i) {
        long j = this.instance_;
        if (j == 0) {
            return new Range(-1, 0);
        }
        return ToRange(nativeParagraphRange(j, i));
    }

    public C2223231Bt8 ToSize(float[] fArr) {
        return new C2223231Bt8(TTEpubUtils.Dp2Px(fArr[0]), TTEpubUtils.Dp2Px(fArr[1]));
    }

    public static TTEpubChapter FindChapterByInstance(long j) {
        List<WeakReference<TTEpubChapter>> list = chapters_;
        synchronized (list) {
            Iterator<WeakReference<TTEpubChapter>> it = list.iterator();
            while (it.hasNext()) {
                TTEpubChapter tTEpubChapter = it.next().get();
                if (tTEpubChapter != null && tTEpubChapter.instance_ == j) {
                    return tTEpubChapter;
                }
            }
            return null;
        }
    }

    public static void RemoveChapter(TTEpubChapter tTEpubChapter) {
        List<WeakReference<TTEpubChapter>> list = chapters_;
        synchronized (list) {
            for (int size = list.size() - 1; size >= 0; size--) {
                List<WeakReference<TTEpubChapter>> list2 = chapters_;
                WeakReference<TTEpubChapter> weakReference = list2.get(size);
                if (weakReference.get() == null || tTEpubChapter == weakReference.get()) {
                    list2.remove(size);
                }
            }
        }
    }

    public InterfaceC2223171Bt2[] PageFootnotes(int i) {
        InterfaceC2223171Bt2 interfaceC2223171Bt2;
        checkState();
        int[] iArrNativeFootnoteInPage = nativeFootnoteInPage(this.instance_, i);
        int length = iArrNativeFootnoteInPage.length;
        InterfaceC2223171Bt2[] interfaceC2223171Bt2Arr = new InterfaceC2223171Bt2[length];
        for (int i2 = 0; i2 < length; i2++) {
            C2222871BsY c2222871BsY = this.resource_manager_;
            int i3 = iArrNativeFootnoteInPage[i2];
            if (i3 >= 0) {
                if (i3 < c2222871BsY.LIZJ.size()) {
                    interfaceC2223171Bt2 = c2222871BsY.LIZJ.get(i3);
                }
                interfaceC2223171Bt2Arr[i2] = interfaceC2223171Bt2;
            } else {
                c2222871BsY.getClass();
            }
            interfaceC2223171Bt2 = null;
            interfaceC2223171Bt2Arr[i2] = interfaceC2223171Bt2;
        }
        return interfaceC2223171Bt2Arr;
    }

    public void DrawPage(Canvas canvas, int i) {
        DrawPage(canvas, i, false);
    }

    public Range LineRangeInPage(int i, int i2) {
        return LineRangeInPage(i, i2, false);
    }

    public TTEpubChapter(long j, C2222871BsY c2222871BsY) {
        this.instance_ = j;
        this.resource_manager_ = c2222871BsY;
        AddChapter(this);
    }

    public String FootnoteContentById(String str, int i) {
        checkState();
        return nativeFootnoteContent(this.instance_, str, i);
    }

    public String GetPageTextBackgroundColor(int i, int i2) {
        checkState();
        return nativeGetPageTextBackgroundColor(this.instance_, i, i2);
    }

    public boolean GetPageTextBold(int i, int i2) {
        checkState();
        return nativeGetPageTextBold(this.instance_, i, i2);
    }

    public String GetPageTextColor(int i, int i2) {
        checkState();
        return nativeGetPageTextColor(this.instance_, i, i2);
    }

    public boolean IsLineLastOfParagraph(int i, int i2) {
        checkState();
        return nativeIsLastLineOfParagraph(this.instance_, i, i2);
    }

    public int LineIndexForPosition(int i, int i2) {
        checkState();
        return nativeLineForPos(this.instance_, i, i2);
    }

    public String LineString(int i, int i2) {
        checkState();
        return nativeLineString(this.instance_, i, i2);
    }

    public String[] PageLineString(int i, int i2) {
        checkState();
        return nativePageLineString(this.instance_, i, i2);
    }

    public Range ParagraphRangeInPage(int i, int i2) {
        checkState();
        return ToRange(nativeParagraphRangeInPage(this.instance_, i, i2));
    }

    public RectF RectForPositionInPage(int i, int i2) {
        checkState();
        return ToRect(nativeRectForPos(this.instance_, i, i2));
    }

    public Range AttachmentRangeInPage(InterfaceC2223161Bt1 interfaceC2223161Bt1, int i) {
        checkState();
        return ToRange(nativeDelegateRangeInPage(this.instance_, this.resource_manager_.LIZJ(interfaceC2223161Bt1), i));
    }

    public int ClosestLineIndexToPoint(Point point, int i) {
        checkState();
        return nativeClosestLineForPoint(this.instance_, (int) TTEpubUtils.Px2Dp(point.x + 0.5f), (int) TTEpubUtils.Px2Dp(point.y + 0.5f), i);
    }

    public int ClosestPositionToPoint(Point point, int i) {
        checkState();
        return nativeClosestPosForPoint(this.instance_, (int) TTEpubUtils.Px2Dp(point.x + 0.5f), (int) TTEpubUtils.Px2Dp(point.y + 0.5f), i);
    }

    public Range FootnoteRangeInPage(InterfaceC2223171Bt2 interfaceC2223171Bt2, int i) {
        checkState();
        return ToRange(nativeFootnoteRange(this.instance_, this.resource_manager_.LIZ(interfaceC2223171Bt2), i));
    }

    public int LineIndexForPoint(Point point, int i) {
        checkState();
        return nativeLineIndexForPoint(this.instance_, (int) TTEpubUtils.Px2Dp(point.x + 0.5f), (int) TTEpubUtils.Px2Dp(point.y + 0.5f), i);
    }

    public Range LinkRangeInPage(InterfaceC2223151Bt0 interfaceC2223151Bt0, int i) {
        checkState();
        return ToRange(nativeLinkRange(this.instance_, this.resource_manager_.LIZIZ(interfaceC2223151Bt0), i));
    }

    public RectF[] RectFloatElementsInLine(int i, int i2) {
        checkState();
        float[] fArrNativeRectForFloatElementsInLine = nativeRectForFloatElementsInLine(this.instance_, i, i2);
        int length = fArrNativeRectForFloatElementsInLine.length / 4;
        RectF[] rectFArr = new RectF[length];
        for (int i3 = 0; i3 < length; i3++) {
            rectFArr[i3] = ToRect(fArrNativeRectForFloatElementsInLine, i3 * 4);
        }
        return rectFArr;
    }

    public RectF RectForAttachment(InterfaceC2223161Bt1 interfaceC2223161Bt1, int i) {
        checkState();
        return ToRect(nativeRectForRunDelegate(this.instance_, this.resource_manager_.LIZJ(interfaceC2223161Bt1), i));
    }

    public RectF RectForExtraAttachment(InterfaceC2223161Bt1 interfaceC2223161Bt1, int i) {
        checkState();
        return ToRect(nativeRectForExtraDelegate(this.instance_, this.resource_manager_.LIZJ(interfaceC2223161Bt1), i));
    }

    public RectF RectForRangeInPage(Range range, int i) {
        checkState();
        return ToRect(nativeRectForRange(this.instance_, range.location, range.length, i));
    }

    public void RemoveLinkInPage(InterfaceC2223151Bt0 interfaceC2223151Bt0, int i) {
        long j = this.instance_;
        if (j == 0) {
            return;
        }
        nativeRemoveLink(j, this.resource_manager_.LIZIZ(interfaceC2223151Bt0), i);
    }

    private RectF ToRect(float[] fArr, int i) {
        int i2 = i + 1;
        return new RectF(TTEpubUtils.Dp2Px(fArr[i]), TTEpubUtils.Dp2Px(fArr[i2]), TTEpubUtils.Dp2Px(fArr[i] + fArr[i + 2]), TTEpubUtils.Dp2Px(fArr[i2] + fArr[i + 3]));
    }

    public RectF[] CharRectForRangeInPage(Range range, int i) {
        checkState();
        float[] fArrNativeCharRectForRange = nativeCharRectForRange(this.instance_, range.location, range.length, i);
        int length = fArrNativeCharRectForRange.length / 4;
        RectF[] rectFArr = new RectF[length];
        for (int i2 = 0; i2 < length; i2++) {
            rectFArr[i2] = ToRect(fArrNativeCharRectForRange, i2 * 4);
        }
        return rectFArr;
    }

    public Range RangeAtPoint(Point point, int i) {
        checkState();
        int[] iArrNativePointRange = nativePointRange(this.instance_, (int) TTEpubUtils.Px2Dp(point.x + 0.5f), (int) TTEpubUtils.Px2Dp(point.y + 0.5f), i);
        return new Range(iArrNativePointRange[0], iArrNativePointRange[1]);
    }

    public Range[] RangeForFloatElementsInLine(int i, int i2) {
        checkState();
        int[] iArrNativeRangeForFloatElementsInLine = nativeRangeForFloatElementsInLine(this.instance_, i, i2);
        int length = iArrNativeRangeForFloatElementsInLine.length / 2;
        Range[] rangeArr = new Range[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 2;
            rangeArr[i3] = new Range(iArrNativeRangeForFloatElementsInLine[i4], iArrNativeRangeForFloatElementsInLine[i4 + 1]);
        }
        return rangeArr;
    }

    public RectF RectForLineInPage(int i, int i2) {
        checkState();
        return ToRect(nativeRectForLine(this.instance_, i, 1, i2));
    }

    public RectF[] SelectionRectForRange(Range range, int i) {
        checkState();
        float[] fArrNativeSelectionRect = nativeSelectionRect(this.instance_, range.location, range.length, i);
        int length = fArrNativeSelectionRect.length / 4;
        RectF[] rectFArr = new RectF[length];
        for (int i2 = 0; i2 < length; i2++) {
            rectFArr[i2] = ToRect(fArrNativeSelectionRect, i2 * 4);
        }
        return rectFArr;
    }

    public void DrawPage(Canvas canvas, int i, InterfaceC2223221Bt7 interfaceC2223221Bt7) {
        DrawPage(canvas, i, false, false, interfaceC2223221Bt7);
    }

    public void SetPageTextBackgroundColor(int i, Range range, String str) {
        checkState();
        nativeSetPageTextBackgroundColor(this.instance_, i, range.location, range.length, str);
    }

    public void SetPageTextBold(int i, Range range, boolean z) {
        checkState();
        nativeSetPageTextBold(this.instance_, i, range.location, range.length, z);
    }

    public void SetPageTextColor(int i, Range range, String str) {
        checkState();
        nativeSetPageTextColor(this.instance_, i, range.location, range.length, str);
    }

    public void DrawPage(Canvas canvas, int i, boolean z) {
        checkState();
        new C2223211Bt6(canvas, this.resource_manager_, null).LIZ(nativeDrawPage(this.instance_, i, z));
    }

    public Range LineRangeInPage(int i, int i2, boolean z) {
        checkState();
        int[] iArrNativeLineRange = nativeLineRange(this.instance_, i, 1, i2, z);
        return new Range(iArrNativeLineRange[0], iArrNativeLineRange[1]);
    }

    public void ModifyParagraphTextColor(int i, int i2, Range range) {
        long j = this.instance_;
        if (j == 0) {
            return;
        }
        nativeModifyParagraphTextColor(j, i, i2, range.location, range.length);
    }

    public RectF[] RectForLineInPage(int i, int i2, int i3) {
        checkState();
        float[] fArrNativeRectForLine = nativeRectForLine(this.instance_, i, i2, i3);
        RectF[] rectFArr = new RectF[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            rectFArr[i4] = ToRect(fArrNativeRectForLine, i4 << 2);
        }
        return rectFArr;
    }

    public void AddLinkInPage(InterfaceC2223151Bt0 interfaceC2223151Bt0, Range range, int i) {
        long j = this.instance_;
        if (j == 0) {
            return;
        }
        nativeAddLink(j, this.resource_manager_.LIZIZ(interfaceC2223151Bt0), interfaceC2223151Bt0.GetStyle().ordinal(), range.location, range.length, i);
    }

    public Range[] LineRangeInPage(int i, int i2, int i3, boolean z) {
        checkState();
        int[] iArrNativeLineRange = nativeLineRange(this.instance_, i, i2, i3, z);
        Range[] rangeArr = new Range[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i4 << 1;
            rangeArr[i4] = new Range(iArrNativeLineRange[i5], iArrNativeLineRange[i5 + 1]);
        }
        return rangeArr;
    }

    public void ModifyParagraphTextStyle(int i, Range range, boolean z, boolean z2) {
        long j = this.instance_;
        if (j == 0) {
            return;
        }
        nativeModifyParagraphTextBoldAndItalic(j, i, range.location, range.length, z, z2);
    }

    public void ModifyParagraphTextStyle(int i, Range range, int i2, boolean z, boolean z2) {
        long j = this.instance_;
        if (j == 0) {
            return;
        }
        nativeModifyParagraphTextStyle(j, i, range.location, range.length, i2, z, z2);
    }

    public void DrawPage(Canvas canvas, int i, boolean z, boolean z2, InterfaceC2223221Bt7 interfaceC2223221Bt7) {
        checkState();
        JavaDrawerCallback javaDrawerCallback = new JavaDrawerCallback(interfaceC2223221Bt7);
        float fPx2Dp = TTEpubUtils.Px2Dp(canvas.getHeight());
        long j = this.instance_;
        if (!z2) {
            fPx2Dp = Float.MAX_VALUE;
        }
        new C2223211Bt6(canvas, this.resource_manager_, javaDrawerCallback).LIZ(nativeDrawPage(j, i, z, fPx2Dp, javaDrawerCallback.GetInstance()));
    }
}
