package com.relax.runtime.gen;

import X.C949040ah9;
import X.C949270ahW;
import X.C949350ahe;
import java.util.ArrayList;

/* loaded from: classes16.dex */
public class RendererFunction {
    public final long LIZ;

    private native void nativeAddEventListener(long j, long j2, String str, int i, CommonCallback commonCallback, String str2);

    private native void nativeAddEventListenerByName(long j, long j2, String str, String str2, CommonCallback commonCallback, String str3);

    private native void nativeAnchoring(long j, long j2, String str, int i, double d, int i2, double d2, int i3);

    private native long nativeAppendClonedElement(long j, long j2, long j3);

    private native long nativeAppendElement(long j, long j2, long j3);

    private native void nativeBatchSetKeyFramesPropertyBoxShadow(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3);

    private native void nativeBatchSetKeyFramesPropertyFilter(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3);

    private native void nativeBatchSetKeyFramesPropertyTransform(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3);

    private native void nativeBatchSetModifierPropertyNum(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3);

    private native void nativeBatchSetNumAttribute(long j, long j2, Object[] objArr, Object[] objArr2, Object[] objArr3);

    private native void nativeBatchSetNumAttributeByName(long j, long j2, Object[] objArr, Object[] objArr2, Object[] objArr3);

    private native void nativeBatchSetStringAttribute(long j, long j2, Object[] objArr, Object[] objArr2);

    private native void nativeBatchSetStringAttributeByName(long j, long j2, Object[] objArr, Object[] objArr2);

    private native void nativeCancelAnchoring(long j, long j2, String str);

    private native long nativeCloneElement(long j, long j2, boolean z, boolean z2);

    private native long nativeCreate(long j);

    private native void nativeCreateAnchor(long j, long j2, String str);

    private native long nativeCreateAnimaxView(long j);

    private native long nativeCreateAudio(long j);

    private native long nativeCreateCamera(long j);

    private native long nativeCreateCanvas(long j);

    private native long nativeCreateColumn(long j);

    private native long nativeCreateContainerElement(long j, String str);

    private native long nativeCreateElement(long j, String str);

    private native long nativeCreateFlex(long j);

    private native void nativeCreateFlexModifier(long j, int i);

    private native long nativeCreateFoldView(long j);

    private native long nativeCreateFoldViewHeader(long j);

    private native long nativeCreateFoldViewSlot(long j);

    private native long nativeCreateFoldViewSlotDrag(long j);

    private native long nativeCreateFoldViewToolbar(long j);

    private native long nativeCreateGrid(long j);

    private native void nativeCreateGridModifier(long j, int i);

    private native long nativeCreateImage(long j);

    private native long nativeCreateInlineImage(long j);

    private native long nativeCreateInlineText(long j);

    private native long nativeCreateInlineTruncation(long j);

    private native long nativeCreateInput(long j);

    private native void nativeCreateKeyframesAnimationModifier(long j, int i, double d, int i2, double d2, int i3, int i4, int i5, int i6, Object[] objArr);

    private native void nativeCreateKeyframesWithNumericProperties(long j, int i, String str, Object[] objArr, Object[] objArr2, Object[] objArr3, Object[] objArr4);

    private native long nativeCreateLinear(long j);

    private native void nativeCreateLinearModifier(long j, int i);

    private native long nativeCreateList(long j, ComponentAtIndexCallback componentAtIndexCallback, EnqueueComponentCallback enqueueComponentCallback);

    private native long nativeCreateLottie(long j);

    private native long nativeCreateMap(long j);

    private native long nativeCreateMarkdown(long j);

    private native long nativeCreateNavigation(long j);

    private native long nativeCreatePage(long j);

    private native Object nativeCreatePageWrapper(long j);

    private native long nativeCreateRawText(long j, String str);

    private native long nativeCreateRefresh(long j);

    private native long nativeCreateRefreshFooter(long j);

    private native long nativeCreateRefreshHeader(long j);

    private native long nativeCreateRelaxScrollView(long j);

    private native void nativeCreateRoute(long j, String str, Object obj);

    private native long nativeCreateRow(long j);

    private native long nativeCreateScrollView(long j);

    private native long nativeCreateStack(long j);

    private native long nativeCreateSvg(long j);

    private native long nativeCreateText(long j);

    private native long nativeCreateTextArea(long j);

    private native void nativeCreateTextModifier(long j, int i);

    private native void nativeCreateTimingFunction(long j, int i, int i2, Object[] objArr);

    private native void nativeCreateTransitionAnimationModifier(long j, int i, int i2, double d, double d2, int i3);

    private native long nativeCreateVideo(long j);

    private native long nativeCreateView(long j);

    private native void nativeCreateViewModifier(long j, int i);

    private native long nativeCreateViewPager(long j);

    private native long nativeCreateViewPagerItem(long j);

    private native long nativeCreateWrap(long j);

    private native long nativeCreateWrapperElement(long j);

    private native void nativeDestroy(long j);

    private native void nativeDestroyElement(long j, long j2, boolean z);

    private native boolean nativeElementIsEqual(long j, long j2, long j3);

    private native long nativeFirstElement(long j, long j2);

    private native void nativeFlushElementTree(long j);

    private native Long[] nativeGetChildren(long j, long j2);

    private native int nativeGetElementUniqueID(long j, long j2);

    private native Object nativeGetEngineInfo(long j);

    private native long nativeGetParent(long j, long j2);

    private native String nativeGetTag(long j, long j2);

    private native Long[] nativeGetTemplateParts(long j, long j2);

    private native long nativeInsertClonedElementBefore(long j, long j2, long j3, long j4);

    private native long nativeInsertElementBefore(long j, long j2, long j3, long j4);

    private native void nativeInvokeUIMethod(long j, long j2, String str, Object obj, CommonCallback commonCallback, String str2);

    private native boolean nativeIsPartElement(long j, long j2);

    private native boolean nativeIsTemplateElement(long j, long j2);

    private native long nativeLastElement(long j, long j2);

    private native boolean nativeMarkPartElement(long j, long j2, String str);

    private native boolean nativeMarkTemplateElement(long j, long j2);

    private native MeasuredResult nativeMeasureText(long j, String str, MeasureOptions measureOptions, String str2);

    private native long nativeNextElement(long j, long j2);

    private native void nativeRelayoutForTesting(long j);

    private native void nativeRemoveAnchor(long j, long j2, String str);

    private native long nativeRemoveElement(long j, long j2, long j3);

    private native void nativeRemoveEventListener(long j, long j2, String str, int i, CommonCallback commonCallback);

    private native void nativeRemoveEventListenerByName(long j, long j2, String str, String str2, CommonCallback commonCallback);

    private native void nativeReplaceElement(long j, long j2, long j3);

    private native void nativeReplaceElements(long j, long j2, long j3, long j4);

    private native void nativeSetAttribute(long j, long j2, int i, Object obj);

    private native void nativeSetElementModifiers(long j, long j2, Object[] objArr);

    private native void nativeSetFontFace(long j, String str, Object[] objArr);

    private native void nativeSetInitialRoute(long j, String str);

    private native void nativeSetModifierPropertyArray(long j, int i, int i2, Object[] objArr, Object[] objArr2);

    private native void nativeSetModifierPropertyBackgroundPosition(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3, Object[] objArr4);

    private native void nativeSetModifierPropertyBackgroundSize(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3, Object[] objArr4);

    private native void nativeSetModifierPropertyBoxShadow(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3, Object[] objArr4, Object[] objArr5, Object[] objArr6, Object[] objArr7, Object[] objArr8);

    private native void nativeSetModifierPropertyConicGradient(long j, int i, int i2, double d, Object[] objArr, Object[] objArr2, Object[] objArr3, Object[] objArr4);

    private native void nativeSetModifierPropertyFilter(long j, int i, int i2, Object[] objArr, Object[] objArr2);

    private native void nativeSetModifierPropertyLinearGradient(long j, int i, int i2, double d, Object[] objArr, Object[] objArr2);

    private native void nativeSetModifierPropertyNum(long j, int i, int i2, double d, int i3);

    private native void nativeSetModifierPropertyRadialGradient(long j, int i, int i2, Object[] objArr, Object[] objArr2, long j2, Object[] objArr3, Object[] objArr4);

    private native void nativeSetModifierPropertyString(long j, int i, int i2, String str);

    private native void nativeSetModifierPropertyTextDecoration(long j, int i, double d, double d2, long j2);

    private native void nativeSetModifierPropertyTextShadow(long j, int i, Object[] objArr, Object[] objArr2, Object[] objArr3, Object[] objArr4, Object[] objArr5);

    private native void nativeSetModifierPropertyTransform(long j, int i, int i2, Object[] objArr, Object[] objArr2);

    private native void nativeSetNumAttribute(long j, long j2, int i, double d, int i2);

    private native void nativeSetNumAttributeByName(long j, long j2, String str, double d, int i);

    private native void nativeSetStringAttribute(long j, long j2, int i, String str);

    private native void nativeSetStringAttributeByName(long j, long j2, String str, String str2);

    private native void nativeSetTimingFlag(long j, Object obj);

    private native void nativeSwapElement(long j, long j2, long j3);

    public RendererFunction() {
    }

    public final long LJI() {
        return nativeCreateAnimaxView(this.LIZ);
    }

    public final long LJII() {
        return nativeCreateColumn(this.LIZ);
    }

    public final long LJIIIZ() {
        return nativeCreateFlex(this.LIZ);
    }

    public final long LJIIJJI() {
        return nativeCreateFoldView(this.LIZ);
    }

    public final long LJIIL() {
        return nativeCreateFoldViewHeader(this.LIZ);
    }

    public final long LJIILIIL() {
        return nativeCreateFoldViewSlot(this.LIZ);
    }

    public final long LJIILJJIL() {
        return nativeCreateFoldViewSlotDrag(this.LIZ);
    }

    public final long LJIILL() {
        return nativeCreateFoldViewToolbar(this.LIZ);
    }

    public final long LJIILLIIL() {
        return nativeCreateGrid(this.LIZ);
    }

    public final long LJIIZILJ() {
        return nativeCreateImage(this.LIZ);
    }

    public final long LJIJ() {
        return nativeCreateInlineImage(this.LIZ);
    }

    public final long LJIJI() {
        return nativeCreateInlineText(this.LIZ);
    }

    public final long LJIJJ() {
        return nativeCreateInlineTruncation(this.LIZ);
    }

    public final long LJIJJLI() {
        return nativeCreateInput(this.LIZ);
    }

    public final long LJJI() {
        return nativeCreateLinear(this.LIZ);
    }

    public final long LJJII() {
        return nativeCreateLottie(this.LIZ);
    }

    public final long LJJIII() {
        return nativeCreatePage(this.LIZ);
    }

    public final Object LJJIIJ() {
        return nativeCreatePageWrapper(this.LIZ);
    }

    public final long LJJIIZ() {
        return nativeCreateRefresh(this.LIZ);
    }

    public final long LJJIIZI() {
        return nativeCreateRefreshFooter(this.LIZ);
    }

    public final long LJJIJ() {
        return nativeCreateRefreshHeader(this.LIZ);
    }

    public final long LJJIJIIJI() {
        return nativeCreateRelaxScrollView(this.LIZ);
    }

    public final long LJJIJIIJIL() {
        return nativeCreateRow(this.LIZ);
    }

    public final long LJJIJIL() {
        return nativeCreateScrollView(this.LIZ);
    }

    public final long LJJIJL() {
        return nativeCreateStack(this.LIZ);
    }

    public final long LJJIJLIJ() {
        return nativeCreateSvg(this.LIZ);
    }

    public final long LJJIL() {
        return nativeCreateText(this.LIZ);
    }

    public final long LJJIZ() {
        return nativeCreateTextArea(this.LIZ);
    }

    public final long LJJJJ() {
        return nativeCreateViewPager(this.LIZ);
    }

    public final long LJJJJI() {
        return nativeCreateViewPagerItem(this.LIZ);
    }

    public final long LJJJJIZL() {
        return nativeCreateWrap(this.LIZ);
    }

    public final long LJJJJJ() {
        return nativeCreateWrapperElement(this.LIZ);
    }

    public final void LJJJJJL() {
        nativeDestroy(this.LIZ);
    }

    public final void LJJJJLI() {
        nativeFlushElementTree(this.LIZ);
    }

    public final long LJJIIJZLJL() {
        return nativeCreateRawText(this.LIZ, "");
    }

    public final long LJIIIIZZ(String str) {
        return nativeCreateContainerElement(this.LIZ, str);
    }

    public final void LJIIJ(int i) {
        nativeCreateFlexModifier(this.LIZ, i);
    }

    public final void LJJIFFI(int i) {
        nativeCreateLinearModifier(this.LIZ, i);
    }

    public final void LJJJ(int i) {
        nativeCreateTextModifier(this.LIZ, i);
    }

    public final void LJJJIL(int i) {
        nativeCreateViewModifier(this.LIZ, i);
    }

    public RendererFunction(long j) {
        this.LIZ = nativeCreate(j);
    }

    public final void LJJJJL(long j) {
        nativeDestroyElement(this.LIZ, j, true);
    }

    public final long LIZJ(long j, long j2) {
        return nativeAppendElement(this.LIZ, j, j2);
    }

    public final long LJJJJZ(long j, long j2) {
        return nativeRemoveElement(this.LIZ, j, j2);
    }

    public final void LJJJLIIL(ArrayList arrayList, long j) {
        nativeSetElementModifiers(this.LIZ, j, C949040ah9.LIZ(arrayList));
    }

    public final void LJJJI(ArrayList arrayList, int i, int i2) {
        nativeCreateTimingFunction(this.LIZ, i, i2, C949040ah9.LIZ(arrayList));
    }

    public final void LJJJJZI(int i, long j, Object obj) {
        nativeSetAttribute(this.LIZ, j, i, obj);
    }

    public final void LJJL(int i, int i2, String str) {
        nativeSetModifierPropertyString(this.LIZ, i, i2, str);
    }

    public final void LJJLIIIJJI(int i, long j, double d) {
        nativeSetNumAttributeByName(this.LIZ, j, "currentPosition", d, i);
    }

    public final void LJJLIIIJJIZ(int i, long j, String str) {
        nativeSetStringAttribute(this.LIZ, j, i, str);
    }

    public final void LJJLIIIJL(long j, String str, String str2) {
        nativeSetStringAttributeByName(this.LIZ, j, str, str2);
    }

    public final void LJJJZ(int i, int i2, double d, int i3) {
        nativeSetModifierPropertyNum(this.LIZ, i, i2, d, i3);
    }

    public final void LJJLI(int i, double d, double d2, long j) {
        nativeSetModifierPropertyTextDecoration(this.LIZ, i, d, d2, j);
    }

    public final void LJJLIIIJILLIZJL(int i, int i2, long j, double d) {
        nativeSetNumAttribute(this.LIZ, j, i, d, i2);
    }

    public final void LIZLLL(int i, ArrayList<Integer> arrayList, ArrayList<ArrayList<Integer>> arrayList2, ArrayList<ArrayList<ArrayList<Double>>> arrayList3) {
        nativeBatchSetKeyFramesPropertyFilter(this.LIZ, i, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2), C949040ah9.LIZ(arrayList3));
    }

    public final void LJ(int i, ArrayList<Integer> arrayList, ArrayList<ArrayList<Integer>> arrayList2, ArrayList<ArrayList<ArrayList<Double>>> arrayList3) {
        nativeBatchSetKeyFramesPropertyTransform(this.LIZ, i, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2), C949040ah9.LIZ(arrayList3));
    }

    public final void LJFF(int i, ArrayList<Integer> arrayList, ArrayList<Double> arrayList2, ArrayList<Integer> arrayList3) {
        nativeBatchSetModifierPropertyNum(this.LIZ, i, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2), C949040ah9.LIZ(arrayList3));
    }

    public final void LJJJLL(int i, int i2, ArrayList<Double> arrayList, ArrayList<Integer> arrayList2) {
        nativeSetModifierPropertyArray(this.LIZ, i, i2, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2));
    }

    public final void LJJLIIIJ(int i, int i2, ArrayList<Integer> arrayList, ArrayList<ArrayList<Double>> arrayList2) {
        nativeSetModifierPropertyTransform(this.LIZ, i, i2, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2));
    }

    public final void LIZ(long j, String str, int i, CommonCallback commonCallback, Object obj) {
        nativeAddEventListener(this.LIZ, j, str, i, commonCallback, (String) obj);
    }

    public final void LIZIZ(long j, String str, String str2, C949350ahe c949350ahe, Object obj) {
        nativeAddEventListenerByName(this.LIZ, j, str, str2, c949350ahe, (String) obj);
    }

    public final void LJJJJLL(long j, String str, Object obj, C949270ahW c949270ahW, Object obj2) {
        nativeInvokeUIMethod(this.LIZ, j, str, obj, c949270ahW, (String) obj2);
    }

    public final void LJJJLZIJ(int i, int i2, double d, ArrayList<Long> arrayList, ArrayList<Double> arrayList2) {
        nativeSetModifierPropertyLinearGradient(this.LIZ, i, i2, d, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2));
    }

    public final void LJJ(int i, String str, ArrayList<Integer> arrayList, ArrayList<ArrayList<Integer>> arrayList2, ArrayList<ArrayList<Double>> arrayList3, ArrayList<ArrayList<Integer>> arrayList4) {
        nativeCreateKeyframesWithNumericProperties(this.LIZ, i, str, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2), C949040ah9.LIZ(arrayList3), C949040ah9.LIZ(arrayList4));
    }

    public final void LJJLIIIIJ(int i, ArrayList<ArrayList<Double>> arrayList, ArrayList<ArrayList<Integer>> arrayList2, ArrayList<Double> arrayList3, ArrayList<Integer> arrayList4, ArrayList<Long> arrayList5) {
        nativeSetModifierPropertyTextShadow(this.LIZ, i, C949040ah9.LIZ(arrayList), C949040ah9.LIZ(arrayList2), C949040ah9.LIZ(arrayList3), C949040ah9.LIZ(arrayList4), C949040ah9.LIZ(arrayList5));
    }

    public final void LJIL(int i, double d, int i2, double d2, int i3, int i4, int i5, int i6, ArrayList<String> arrayList) {
        nativeCreateKeyframesAnimationModifier(this.LIZ, i, d, i2, d2, i3, i4, i5, i6, C949040ah9.LIZ(arrayList));
    }
}
