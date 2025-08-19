package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector;

import X.C1919870zx0;
import X.C1ES7;
import X.C1ES8;
import X.C1ES9;
import X.C1ESX;
import X.C1ESY;
import X.C2285751ESc;
import X.InterfaceC2285771ESe;
import X.InterfaceC2285791ESg;
import X.InterfaceC837590Wmg;
import android.content.Context;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ReplacementSpan;
import android.text.style.UpdateAppearance;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.noties.markwon.ext.onetex.LatexAsyncDrawableSpan;
import io.noties.markwon.image.AsyncDrawableSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public abstract class BaseWordSelector {
    public final C1919870zx0 LIZ;
    public Context LIZIZ;
    public final ViewTreeObserver.OnScrollChangedListener LIZJ;
    public final ViewTreeObserver.OnGlobalLayoutListener LIZLLL;
    public View LJ;
    public Spannable LJFF;
    public final int[] LJI;
    public final Rect LJII;
    public C1ES7 LJIIIIZZ;
    public int LJIIIZ;
    public C1ES7 LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public final Lazy LJIILL;
    public final List<InterfaceC2285791ESg> LJIILLIIL;
    public final C2285751ESc LJIIZILJ;
    public final C1ESY LJIJ;
    public final C1ESX LJIJI;

    public abstract Layout LJIIL();

    public abstract CharSequence LJIILIIL();

    public abstract void LJIILL();

    public abstract void LJIILLIIL();

    public abstract void LJIIZILJ(Layout layout, int i, C1ES7 c1es7, boolean z);

    public abstract void LJIL(int i, int i2, boolean z);

    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ() {
        /*
            r6 = this;
            android.view.View r0 = r6.LJ
            if (r0 != 0) goto L5
            return
        L5:
            android.text.Layout r5 = r6.LJIIL()
            if (r5 != 0) goto Lc
            return
        Lc:
            android.view.View r1 = r6.LJ
            if (r1 == 0) goto L15
            int[] r0 = r6.LJI
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(r1, r0)
        L15:
            X.1ES7 r1 = r6.LJIIIIZZ
            if (r1 == 0) goto L1e
            X.1ESX r0 = r6.LJIJI
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L1e:
            X.1ES7 r1 = r6.LJIIJ
            if (r1 == 0) goto L27
            X.1ESX r0 = r6.LJIJI
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L27:
            int r4 = r6.LJIIL
            X.1ES7 r2 = r6.LJIIIIZZ
            r3 = 0
            r1 = 1
            if (r2 == 0) goto L55
            boolean r0 = r2.d
            if (r0 == 0) goto L52
            boolean r0 = r2.f
        L35:
            if (r0 != r1) goto L55
        L37:
            r6.LJIIZILJ(r5, r4, r2, r1)
            int r2 = r6.LJIILIIL
            X.1ES7 r1 = r6.LJIIIIZZ
            if (r1 == 0) goto L4f
            boolean r0 = r1.d
            if (r0 == 0) goto L4c
            boolean r0 = r1.f
        L46:
            if (r0 != 0) goto L4f
        L48:
            r6.LJIIZILJ(r5, r2, r1, r3)
            return
        L4c:
            boolean r0 = r1.e
            goto L46
        L4f:
            X.1ES7 r1 = r6.LJIIJ
            goto L48
        L52:
            boolean r0 = r2.e
            goto L35
        L55:
            X.1ES7 r2 = r6.LJIIJ
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector.LJIJ():void");
    }

    public final void LJIJI() {
        try {
            View view = this.LJ;
            if (view != null) {
                LJIILJJIL();
                TimonTransmit.android_view_View_removeCallbacks(view, this.LJIJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(view.getViewTreeObserver(), this.LIZJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this.LIZLLL);
            }
            this.LJ = null;
            C1ES7 c1es7 = this.LJIIIIZZ;
            if (c1es7 != null) {
                c1es7.setTouchMoveListener(null);
            }
            this.LJIIIIZZ = null;
            C1ES7 c1es72 = this.LJIIJ;
            if (c1es72 != null) {
                c1es72.setTouchMoveListener(null);
            }
            this.LJIIJ = null;
            this.LIZIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.BaseWordSelector", "rel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void LJIILJJIL() {
        IMarkdownTextView iMarkdownTextView;
        MarkdownContent markdownContent;
        IMarkdownTextView iMarkdownTextView2;
        MarkdownContent markdownContent2;
        this.LJIILJJIL = false;
        C1ES7 c1es7 = this.LJIIIIZZ;
        if (c1es7 != null) {
            c1es7.LIZ();
        }
        C1ES7 c1es72 = this.LJIIJ;
        if (c1es72 != null) {
            c1es72.LIZ();
        }
        KeyEvent.Callback callback = this.LJ;
        if (callback != null) {
            if ((callback instanceof IMarkdownTextView) && (iMarkdownTextView2 = (IMarkdownTextView) callback) != null && (markdownContent2 = iMarkdownTextView2.getMarkdownContent()) != null) {
                SpannableStringBuilder markdown = markdownContent2.getMarkdown();
                for (UpdateAppearance updateAppearance : ArraysKt___ArraysKt.toList(markdown.getSpans(0, markdown.length(), ReplacementSpan.class))) {
                    if (updateAppearance instanceof InterfaceC837590Wmg) {
                        ((InterfaceC837590Wmg) updateAppearance).LIZ(0, 0, 0);
                    }
                }
            }
            KeyEvent.Callback callback2 = this.LJ;
            if ((callback2 instanceof IMarkdownTextView) && (iMarkdownTextView = (IMarkdownTextView) callback2) != null && (markdownContent = iMarkdownTextView.getMarkdownContent()) != null) {
                SpannableStringBuilder markdown2 = markdownContent.getMarkdown();
                List l = ArraysKt___ArraysKt.toList(markdown2.getSpans(0, markdown2.length(), AsyncDrawableSpan.class));
                int i = this.LJIIL;
                int i2 = this.LJIILIIL;
                Intrinsics.checkNotNullParameter(l, "l");
                ArrayList arrayList = new ArrayList();
                for (Object obj : l) {
                    if (obj instanceof LatexAsyncDrawableSpan) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LatexAsyncDrawableSpan latexAsyncDrawableSpan = (LatexAsyncDrawableSpan) it.next();
                    int spanStart = markdownContent.getMarkdown().getSpanStart(latexAsyncDrawableSpan);
                    int spanStart2 = markdownContent.getMarkdown().getSpanStart(latexAsyncDrawableSpan);
                    if (spanStart >= i && spanStart2 <= i2 && (latexAsyncDrawableSpan instanceof LatexAsyncDrawableSpan) && latexAsyncDrawableSpan != null) {
                        latexAsyncDrawableSpan.setBackgroundSelectedColor(0);
                    }
                }
            }
            CharSequence charSequenceLJIILIIL = LJIILIIL();
            Intrinsics.checkNotNull(charSequenceLJIILIIL, "null cannot be cast to non-null type android.text.Spannable");
            Spannable spannable = (Spannable) charSequenceLJIILIIL;
            this.LJFF = spannable;
            if (spannable != null) {
                spannable.removeSpan(this.LJIILL.getValue());
                View view = this.LJ;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        this.LJIIL = 0;
        this.LJIILIIL = 0;
    }

    public final void LJIJJ() {
        Spannable spannable;
        IMarkdownTextView iMarkdownTextView;
        MarkdownContent markdownContent;
        int i;
        IMarkdownTextView iMarkdownTextView2;
        MarkdownContent markdownContent2;
        int i2;
        if (this.LJ == null) {
            return;
        }
        CharSequence charSequenceLJIILIIL = LJIILIIL();
        if (charSequenceLJIILIIL instanceof Spannable) {
            spannable = (Spannable) charSequenceLJIILIIL;
        } else {
            spannable = null;
        }
        this.LJFF = spannable;
        if (spannable != null) {
            int length = this.LJIIL;
            int length2 = this.LJIILIIL;
            if (length >= 0 && length2 > length && length2 <= spannable.length()) {
                String string = spannable.subSequence(length, length2).toString();
                ArrayList arrayList = new ArrayList();
                arrayList.add("\n");
                arrayList.add("\n ");
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str = (String) next;
                    if (StringsKt__StringsJVMKt.startsWith$default(string, str, false, 2, null)) {
                        length += str.length();
                    }
                    if (StringsKt__StringsJVMKt.endsWith$default(string, str, false, 2, null)) {
                        length2 -= str.length();
                    }
                }
                if (length >= 0 && length < length2 && length2 <= spannable.length()) {
                    this.LJIIL = length;
                    this.LJIILIIL = length2;
                }
            }
            int i3 = this.LJIILIIL;
            int i4 = this.LJIIL;
            if (i4 >= 0 && i4 < i3) {
                BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                Intrinsics.checkNotNullExpressionValue(characterInstance, "getCharacterInstance(...)");
                characterInstance.setText(spannable.toString());
                this.LJIIL = LJIIJJI(characterInstance, this.LJIIL);
                this.LJIILIIL = LJIIJ(characterInstance, this.LJIILIIL);
                spannable.setSpan(this.LJIILL.getValue(), this.LJIIL, this.LJIILIIL, 17);
            }
        }
        int i5 = this.LJIILIIL;
        int i6 = this.LJIIL;
        if (i6 >= 0 && i6 < i5) {
            BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
            Intrinsics.checkNotNullExpressionValue(characterInstance2, "getCharacterInstance(...)");
            characterInstance2.setText(String.valueOf(this.LJFF));
            this.LJIIL = LJIIJJI(characterInstance2, this.LJIIL);
            this.LJIILIIL = LJIIJ(characterInstance2, this.LJIILIIL);
            KeyEvent.Callback callback = this.LJ;
            if ((callback instanceof IMarkdownTextView) && (iMarkdownTextView2 = (IMarkdownTextView) callback) != null && (markdownContent2 = iMarkdownTextView2.getMarkdownContent()) != null) {
                SpannableStringBuilder markdown = markdownContent2.getMarkdown();
                List l = ArraysKt___ArraysKt.toList(markdown.getSpans(0, markdown.length(), AsyncDrawableSpan.class));
                int i7 = this.LJIIL;
                int i8 = this.LJIILIIL;
                C1919870zx0 c1919870zx0 = this.LIZ;
                if (c1919870zx0 != null) {
                    i2 = c1919870zx0.LIZ;
                } else {
                    i2 = 1719254015;
                }
                Intrinsics.checkNotNullParameter(l, "l");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : l) {
                    if (obj instanceof LatexAsyncDrawableSpan) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    LatexAsyncDrawableSpan latexAsyncDrawableSpan = (LatexAsyncDrawableSpan) it2.next();
                    int spanStart = markdownContent2.getMarkdown().getSpanStart(latexAsyncDrawableSpan);
                    int spanStart2 = markdownContent2.getMarkdown().getSpanStart(latexAsyncDrawableSpan);
                    if (spanStart >= i7 && spanStart2 <= i8) {
                        if ((latexAsyncDrawableSpan instanceof LatexAsyncDrawableSpan) && latexAsyncDrawableSpan != null) {
                            latexAsyncDrawableSpan.setBackgroundSelectedColor(i2);
                        }
                    } else if ((latexAsyncDrawableSpan instanceof LatexAsyncDrawableSpan) && latexAsyncDrawableSpan != null) {
                        latexAsyncDrawableSpan.setBackgroundSelectedColor(0);
                    }
                }
            }
        }
        int i9 = this.LJIILIIL;
        int i10 = this.LJIIL;
        if (i10 >= 0 && i10 < i9) {
            BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
            Intrinsics.checkNotNullExpressionValue(characterInstance3, "getCharacterInstance(...)");
            characterInstance3.setText(String.valueOf(this.LJFF));
            this.LJIIL = LJIIJJI(characterInstance3, this.LJIIL);
            this.LJIILIIL = LJIIJ(characterInstance3, this.LJIILIIL);
            KeyEvent.Callback callback2 = this.LJ;
            if ((callback2 instanceof IMarkdownTextView) && (iMarkdownTextView = (IMarkdownTextView) callback2) != null && (markdownContent = iMarkdownTextView.getMarkdownContent()) != null) {
                SpannableStringBuilder markdown2 = markdownContent.getMarkdown();
                for (UpdateAppearance updateAppearance : ArraysKt___ArraysKt.toList(markdown2.getSpans(0, markdown2.length(), ReplacementSpan.class))) {
                    if (updateAppearance instanceof InterfaceC837590Wmg) {
                        InterfaceC837590Wmg interfaceC837590Wmg = (InterfaceC837590Wmg) updateAppearance;
                        int i11 = this.LJIIL;
                        int i12 = this.LJIILIIL;
                        C1919870zx0 c1919870zx02 = this.LIZ;
                        if (c1919870zx02 != null) {
                            i = c1919870zx02.LIZ;
                        } else {
                            i = 1719254015;
                        }
                        interfaceC837590Wmg.LIZ(i11, i12, i);
                    }
                }
            }
        }
        View view = this.LJ;
        if (view != null) {
            view.invalidate();
        }
    }

    public static int LJIIJ(BreakIterator breakIterator, int i) {
        try {
            if (!breakIterator.isBoundary(i)) {
                return breakIterator.following(i);
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.BaseWordSelector", "getSafeEndPos", "java/lang/Exception", ProfileManager.VERSION);
            return breakIterator.getText().getEndIndex();
        }
    }

    public static int LJIIJJI(BreakIterator breakIterator, int i) {
        try {
            if (!breakIterator.isBoundary(i)) {
                return breakIterator.preceding(i);
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.BaseWordSelector", "getSafeStartPos", "java/lang/Exception", ProfileManager.VERSION);
            return breakIterator.getText().getBeginIndex();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1ESY] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1ESX] */
    public BaseWordSelector(View textView, C1919870zx0 c1919870zx0) {
        int i;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = c1919870zx0;
        int[] iArr = new int[2];
        this.LJI = iArr;
        this.LJII = new Rect();
        this.LJIIIZ = -1;
        this.LJIIJJI = -1;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 201));
        this.LJIILLIIL = new ArrayList();
        C2285751ESc c2285751ESc = new C2285751ESc();
        this.LJIIZILJ = c2285751ESc;
        this.LJIJ = new Runnable() { // from class: X.1ESY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseWordSelector baseWordSelector = this.a;
                if (!baseWordSelector.LJIILJJIL || baseWordSelector.LJIIZILJ.LIZ) {
                    return;
                }
                baseWordSelector.LJIJ();
            }
        };
        this.LJIJI = new Runnable() { // from class: X.1ESX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final BaseWordSelector baseWordSelector = this.a;
                if (baseWordSelector.LJIIZILJ.LIZ) {
                    return;
                }
                View view = baseWordSelector.LJ;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1ESW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseWordSelector baseWordSelector2 = baseWordSelector;
                            C1ES7 c1es7 = baseWordSelector2.LJIIIIZZ;
                            if (c1es7 != null && c1es7.d) {
                                return;
                            }
                            C1ES7 c1es72 = baseWordSelector2.LJIIJ;
                            if (c1es72 != null && c1es72.d) {
                                return;
                            }
                            baseWordSelector2.LJIILJJIL();
                        }
                    });
                } else {
                    baseWordSelector.LJIILJJIL();
                }
            }
        };
        this.LIZIZ = textView.getContext();
        this.LJ = textView;
        ((ArrayList) c2285751ESc.LIZIZ).add(new InterfaceC2285771ESe() { // from class: X.1ESd
            @Override // X.InterfaceC2285771ESe
            public final void onStart() {
            }

            @Override // X.InterfaceC2285771ESe
            public final void LIZ() {
                this.LIZ.LJIJ();
            }

            @Override // X.InterfaceC2285771ESe
            public final void LIZIZ(boolean z) {
                BaseWordSelector baseWordSelector = this.LIZ;
                if (baseWordSelector.LJIIIIZZ != null && baseWordSelector.LJIIJ != null) {
                    baseWordSelector.LJIJ();
                }
            }
        });
        if (textView instanceof TextView) {
            TextView textView2 = (TextView) textView;
            textView2.setTextIsSelectable(false);
            textView2.setText(textView2.getText(), TextView.BufferType.SPANNABLE);
        }
        Context context = this.LIZIZ;
        if (c1919870zx0 != null) {
            i = c1919870zx0.LIZIZ;
        } else {
            i = -8799233;
        }
        C1ES7 c1es7 = new C1ES7(context, i);
        c1es7.setIsStartCursor(true);
        c1es7.setChangeListener(new C1ES9() { // from class: X.1ESf
            @Override // X.C1ES9
            public final void LIZ() {
                this.LIZ.LJIIIZ = -1;
            }
        });
        c1es7.setTouchMoveListener(new C1ES8() { // from class: X.1ESZ
            @Override // X.C1ES8
            public final void LIZIZ(C1ES7 view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.LJIILLIIL();
                TimonTransmit.android_view_View_postDelayed(view, this.LIZ.LJIJI, 200L);
            }

            @Override // X.C1ES8
            public final void LIZ(int i2, int i3, boolean z, boolean z2) {
                Boolean boolValueOf;
                boolean z3;
                BaseWordSelector baseWordSelector = this.LIZ;
                if (baseWordSelector.LJIIIZ == -1) {
                    baseWordSelector.LJIIIZ = i3;
                }
                baseWordSelector.LJIJJLI(z, z2, i2, i3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("起始 cursor 移动 isLeft=");
                sb.append(z);
                sb.append(" isMoving=");
                sb.append(z2);
                sb.append(" rawX=");
                sb.append(i2);
                sb.append(" rawY=");
                sb.append(i3);
                sb.append(" isStart=");
                C1ES7 c1es72 = this.LIZ.LJIIIIZZ;
                if (c1es72 != null) {
                    if (c1es72.d) {
                        z3 = c1es72.f;
                    } else {
                        z3 = c1es72.e;
                    }
                    boolValueOf = Boolean.valueOf(z3);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                BaseWordSelector baseWordSelector2 = this.LIZ;
                Iterator it = ((ArrayList) baseWordSelector2.LJIILLIIL).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2285791ESg) it.next()).LIZ(i3, baseWordSelector2.LJIIIZ, z2);
                }
                this.LIZ.LJIIIZ = i3;
            }
        });
        this.LJIIIIZZ = c1es7;
        C1ES7 c1es72 = new C1ES7(this.LIZIZ, c1919870zx0 != null ? c1919870zx0.LIZIZ : -8799233);
        c1es72.setIsStartCursor(false);
        c1es72.setTouchMoveListener(new C1ES8() { // from class: X.1ESa
            @Override // X.C1ES8
            public final void LIZIZ(C1ES7 view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.LJIILLIIL();
                TimonTransmit.android_view_View_postDelayed(view, this.LIZ.LJIJI, 200L);
            }

            @Override // X.C1ES8
            public final void LIZ(int i2, int i3, boolean z, boolean z2) {
                BaseWordSelector baseWordSelector = this.LIZ;
                if (baseWordSelector.LJIIJJI == -1) {
                    baseWordSelector.LJIIJJI = i3;
                }
                baseWordSelector.LJIJJLI(z, z2, i2, i3);
                BaseWordSelector baseWordSelector2 = this.LIZ;
                Iterator it = ((ArrayList) baseWordSelector2.LJIILLIIL).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2285791ESg) it.next()).LIZ(i3, baseWordSelector2.LJIIJJI, z2);
                }
                this.LIZ.LJIIJJI = i3;
            }
        });
        this.LJIIJ = c1es72;
        View view = this.LJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        }
        this.LIZJ = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1ESV
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                BaseWordSelector baseWordSelector = this.a;
                if (baseWordSelector.LJIILJJIL) {
                    int[] iArr2 = baseWordSelector.LJI;
                    float f = iArr2[1];
                    View view2 = baseWordSelector.LJ;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
                    }
                    BaseWordSelector baseWordSelector2 = this.a;
                    if (f != baseWordSelector2.LJI[1]) {
                        C2285751ESc c2285751ESc2 = baseWordSelector2.LJIIZILJ;
                        if (!c2285751ESc2.LIZ) {
                            c2285751ESc2.LIZ = true;
                            Iterator it = ((ArrayList) c2285751ESc2.LIZIZ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC2285771ESe) it.next()).onStart();
                            }
                        }
                        Iterator it2 = ((ArrayList) c2285751ESc2.LIZIZ).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC2285771ESe) it2.next()).LIZ();
                        }
                    }
                }
            }
        };
        View view2 = this.LJ;
        if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver2, this.LIZJ);
        }
        this.LIZLLL = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1ESb
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View view3;
                BaseWordSelector baseWordSelector = this.a;
                if (baseWordSelector.LJIILJJIL && (view3 = baseWordSelector.LJ) != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view3, baseWordSelector.LJIJ);
                    TimonTransmit.android_view_View_postDelayed(view3, baseWordSelector.LJIJ, 100L);
                }
            }
        };
        View view3 = this.LJ;
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LIZLLL);
        }
    }

    public final void LJIJJLI(boolean z, boolean z2, int i, int i2) {
        if (this.LJ == null) {
            return;
        }
        if (!z2) {
            int i3 = this.LJIIL;
            int i4 = this.LJIILIIL;
            if (i3 == i4) {
                if (i3 > 0) {
                    this.LJIIL = i3 - 1;
                } else if (i4 < LJIILIIL().length() - 1) {
                    this.LJIILIIL++;
                }
            }
            LJIILL();
        } else {
            LJIL(i, i2, z);
        }
        LJIJJ();
        LJIJ();
    }
}
