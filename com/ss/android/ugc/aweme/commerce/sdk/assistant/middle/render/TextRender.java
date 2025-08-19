package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import X.AbstractC2326581FvR;
import X.C2322421Foj;
import X.C2324741FsT;
import X.C2324911Fsk;
import X.C2325871FuI;
import X.C2326601FvT;
import X.C2326711Fve;
import X.C2326981Fw5;
import X.C707902io;
import X.InterfaceC2326071Fuc;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ABUtils;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import io.noties.markwon.Markwon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TextRender {
    public final ShoppingGuideViewModel LIZ;
    public final Context LIZIZ;
    public final Function1<String, Unit> LIZJ;
    public C2325871FuI LIZLLL;
    public C2324741FsT LJ;
    public boolean LJFF;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 132));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(298));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 189));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 188));
    public final Map<Integer, Bitmap> LJIIJ = new LinkedHashMap();
    public final C707902io LJIIJJI;
    public final Set<String> LJIIL;

    public final void LIZ() {
        this.LJFF = true;
        Iterator it = ((LinkedHashMap) this.LJIIJ).values().iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        ((LinkedHashMap) this.LJIIJ).clear();
        evictAll();
        this.LJIIL.clear();
    }

    public final Bitmap LIZIZ(int i) {
        Bitmap bitmapDecodeResource;
        Bitmap bitmap = (Bitmap) ((LinkedHashMap) this.LJIIJ).get(Integer.valueOf(i));
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Context context = this.LIZIZ;
        if (context == null || (bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i)) == null) {
            return null;
        }
        this.LJIIJ.put(Integer.valueOf(i), bitmapDecodeResource);
        return bitmapDecodeResource;
    }

    public final void LIZLLL(C2324911Fsk c2324911Fsk, String str) {
        C2324911Fsk c2324911Fsk2;
        C2324911Fsk c2324911Fsk3;
        C2325871FuI c2325871FuI = this.LIZLLL;
        String str2 = null;
        if (c2325871FuI != null) {
            c2324911Fsk2 = c2325871FuI.LIZIZ;
        } else {
            c2324911Fsk2 = null;
        }
        if (!Intrinsics.areEqual(c2324911Fsk2, c2324911Fsk)) {
            this.LIZLLL = new C2325871FuI(this.LIZ, c2324911Fsk);
        }
        C2324741FsT c2324741FsT = this.LJ;
        if (c2324741FsT != null) {
            c2324911Fsk3 = c2324741FsT.LIZIZ;
        } else {
            c2324911Fsk3 = null;
        }
        if (Intrinsics.areEqual(c2324911Fsk3, c2324911Fsk)) {
            C2324741FsT c2324741FsT2 = this.LJ;
            if (c2324741FsT2 != null) {
                str2 = c2324741FsT2.LIZJ;
            }
            if (Intrinsics.areEqual(str2, str)) {
                return;
            }
        }
        this.LJ = new C2324741FsT(this.LIZ, c2324911Fsk, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.02io] */
    public TextRender(ShoppingGuideViewModel shoppingGuideViewModel, Context context, Function1<? super String, Unit> function1) {
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = context;
        this.LIZJ = function1;
        Lazy lazy = ABUtils.LIZ;
        final int iIntValue = ((Number) ABUtils.LIZ.getValue()).intValue();
        this.LJIIJJI = new RenamedLruCache<String, Bitmap>(iIntValue) { // from class: X.02io
            @Override // androidx.collection.RenamedLruCache
            public final void entryRemoved(boolean z, String key, Bitmap bitmap, Bitmap bitmap2) {
                Bitmap oldValue = bitmap;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                super.entryRemoved(z, key, oldValue, bitmap2);
                oldValue.recycle();
            }
        };
        this.LJIIL = new LinkedHashSet();
    }

    public static SpannableStringBuilder LIZJ(TextRender textRender, String source, C2324911Fsk c2324911Fsk, boolean z, int i, int i2) {
        int i3;
        float f;
        List<InterfaceC2326071Fuc> listLIZIZ;
        int iMakeMeasureSpec;
        C2324911Fsk c2324911Fsk2 = c2324911Fsk;
        if ((i2 & 2) != 0) {
            c2324911Fsk2 = null;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            i = 4;
        }
        if ((i2 & 16) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            f = -1.0f;
        } else {
            f = 0.0f;
        }
        textRender.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        textRender.LIZLLL(c2324911Fsk2, null);
        if (C2322421Foj.LJ(textRender.LIZ)) {
            return new SpannableStringBuilder(((Markwon) textRender.LJI.getValue()).LJ(source));
        }
        if (z && i > 0) {
            LimitPrintHelper limitPrintHelper = (LimitPrintHelper) textRender.LJIIIZ.getValue();
            limitPrintHelper.getClass();
            if (i3 < 0) {
                iMakeMeasureSpec = ((Number) limitPrintHelper.LJFF.getValue()).intValue();
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            if (f > 0.0f) {
                limitPrintHelper.LIZ().setTextSize(0, f);
            } else {
                limitPrintHelper.LIZ().setTextSize(1, 15.0f);
            }
            List<InterfaceC2326071Fuc> listLIZIZ2 = limitPrintHelper.LIZIZ.LIZIZ(source);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("… ");
            sb.append((String) limitPrintHelper.LJ.getValue());
            String strRelease = StringBuilderCache.release(sb);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listLIZIZ2;
            int size = arrayList2.size();
            int i4 = 0;
            int lineCount = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                InterfaceC2326071Fuc interfaceC2326071Fuc = (InterfaceC2326071Fuc) arrayList2.get(i4);
                int i5 = i - lineCount;
                String strLIZJ = interfaceC2326071Fuc.LIZJ();
                int length = strLIZJ.length();
                int i6 = 0;
                int i7 = -1;
                while (i6 < length) {
                    int i8 = (i6 + length) / 2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    String strSubstring = strLIZJ.substring(0, i8);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    sb2.append(strRelease);
                    limitPrintHelper.LIZ().setText(limitPrintHelper.LIZJ.LIZLLL(interfaceC2326071Fuc.LIZ(StringBuilderCache.release(sb2))));
                    limitPrintHelper.LIZ().measure(iMakeMeasureSpec, 0);
                    if (limitPrintHelper.LIZ().getLineCount() == i5) {
                        i7 = i8;
                    }
                    if (limitPrintHelper.LIZ().getLineCount() > i5) {
                        length = i8 - 1;
                    } else {
                        i6 = i8 + 1;
                    }
                }
                if (i7 > 0) {
                    Pair pair = TuplesKt.to(Integer.valueOf(i4), Integer.valueOf(i7));
                    if (pair != null) {
                        InterfaceC2326071Fuc interfaceC2326071Fuc2 = (InterfaceC2326071Fuc) arrayList2.get(((Number) pair.getFirst()).intValue());
                        StringBuilder sb3 = StringBuilderCache.get();
                        String strSubstring2 = interfaceC2326071Fuc2.LIZJ().substring(0, ((Number) pair.getSecond()).intValue());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb3.append(strSubstring2);
                        sb3.append(strRelease);
                        AbstractC2326581FvR abstractC2326581FvRLIZ = interfaceC2326071Fuc2.LIZ(StringBuilderCache.release(sb3));
                        if (((String) limitPrintHelper.LJ.getValue()).length() > 0) {
                            C2326601FvT c2326601FvT = new C2326601FvT(source, interfaceC2326071Fuc2.LIZJ().length());
                            int length2 = abstractC2326581FvRLIZ.LIZIZ.length() - ((String) limitPrintHelper.LJ.getValue()).length();
                            int length3 = abstractC2326581FvRLIZ.LIZIZ.length();
                            c2326601FvT.LIZ = length2;
                            c2326601FvT.LIZIZ = length3;
                            abstractC2326581FvRLIZ = abstractC2326581FvRLIZ.LIZLLL(c2326601FvT);
                        }
                        arrayList.add(abstractC2326581FvRLIZ);
                        listLIZIZ = arrayList;
                    }
                } else {
                    limitPrintHelper.LIZ().setText(limitPrintHelper.LIZJ.LIZLLL(interfaceC2326071Fuc));
                    limitPrintHelper.LIZ().measure(iMakeMeasureSpec, 0);
                    lineCount += limitPrintHelper.LIZ().getLineCount();
                    arrayList.add(interfaceC2326071Fuc);
                    i4++;
                }
            }
            listLIZIZ = listLIZIZ2;
        } else {
            listLIZIZ = ((C2326981Fw5) textRender.LJII.getValue()).LIZIZ(source);
        }
        return C2326711Fve.LIZJ((C2326711Fve) textRender.LJIIIIZZ.getValue(), listLIZIZ);
    }
}
