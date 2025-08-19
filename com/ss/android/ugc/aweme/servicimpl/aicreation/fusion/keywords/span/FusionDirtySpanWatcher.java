package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span;

import X.C419680GQx;
import X.C421410GXo;
import X.C421440GXr;
import X.C421450GXs;
import X.InterfaceC421460GXt;
import android.text.Spannable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S0202000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FusionDirtySpanWatcher extends C421450GXs {
    public final Function1<Object, Boolean> a;
    public final Function1<C419680GQx, Unit> b;
    public final List<AIFusionKeywordSpan> c;

    /* JADX WARN: Multi-variable type inference failed */
    public FusionDirtySpanWatcher(Function1<Object, Boolean> removePredicate, Function1<? super C419680GQx, Unit> function1) {
        Intrinsics.checkNotNullParameter(removePredicate, "removePredicate");
        this.a = removePredicate;
        this.b = function1;
        this.c = new ArrayList();
    }

    @Override // X.C421450GXs, android.text.SpanWatcher
    public final void onSpanAdded(Spannable text, Object what, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        C421410GXo.LIZLLL(new ALambdaS15S0202000_9(what, i, i2, text, 4), false);
        if (what instanceof AIFusionKeywordSpan) {
            ((ArrayList) this.c).add(what);
        }
    }

    @Override // X.C421450GXs, android.text.SpanWatcher
    public final void onSpanRemoved(Spannable text, Object what, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        C421410GXo.LIZLLL(new ALambdaS15S0202000_9(what, i, i2, text, 5), true);
        if (what instanceof AIFusionKeywordSpan) {
            ((ArrayList) this.c).remove(what);
            Function1<C419680GQx, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(((AIFusionKeywordSpan) what).a);
            }
        }
    }

    @Override // X.C421450GXs, android.text.SpanWatcher
    public final void onSpanChanged(final Spannable text, final Object what, final int i, final int i2, final int i3, final int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        C421410GXo.LIZLLL(new Function0<String>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.FusionDirtySpanWatcher.onSpanChanged.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSpanChanged what=");
                sb.append(what);
                sb.append(' ');
                sb.append(i);
                sb.append(' ');
                sb.append(i2);
                sb.append(' ');
                sb.append(i3);
                sb.append(' ');
                sb.append(i4);
                sb.append(" text:");
                sb.append((Object) text);
                return StringBuilderCache.release(sb);
            }
        }, false);
        if ((what instanceof InterfaceC421460GXt) && ((InterfaceC421460GXt) what).LIZ(text)) {
            Object[] spans = text.getSpans(0, text.length(), Object.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : spans) {
                if ((obj instanceof InterfaceC421460GXt) && ((InterfaceC421460GXt) obj).LIZ(text) && this.a.invoke(obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                text.removeSpan(it.next());
            }
            return;
        }
        if (what instanceof C421440GXr) {
            Object[] spans2 = text.getSpans(0, text.length(), Object.class);
            Intrinsics.checkNotNullExpressionValue(spans2, "getSpans(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : spans2) {
                if ((obj2 instanceof InterfaceC421460GXt) && ((InterfaceC421460GXt) obj2).LIZ(text) && this.a.invoke(obj2).booleanValue()) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                text.removeSpan(it2.next());
            }
            return;
        }
        if ((what instanceof FusionDirtySpanWatcher) && !((ArrayList) this.c).isEmpty()) {
            Iterator it3 = new ArrayList(this.c).iterator();
            while (it3.hasNext()) {
                AIFusionKeywordSpan aIFusionKeywordSpan = (AIFusionKeywordSpan) it3.next();
                if (aIFusionKeywordSpan.LIZ(text)) {
                    text.removeSpan(aIFusionKeywordSpan);
                }
            }
        }
    }
}
