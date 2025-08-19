package com.bytedance.dux.antiburn;

import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class MiuiAntiBurnDelegate implements IAntiBurn {
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public final View a;
    public boolean b;
    public boolean c;
    public final Lazy d;

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public final void onDetachedFromWindow() {
        this.c = true;
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public final boolean getScreenAntiBurnEnabled() {
        if (g) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (e) {
            linkedHashSet.add("DuxImageView");
        }
        if (f) {
            linkedHashSet.add("SmartImageView");
        }
        if (g) {
            linkedHashSet.addAll(SetsKt__SetsKt.setOf((Object[]) new String[]{"DuxTextView", "DuxImageView", "SmartImageView"}));
        }
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String simpleName = this.a.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) str, false, 2, (Object) null)) {
                    if (!this.a.isAttachedToWindow()) {
                        return this.b;
                    }
                    if (!this.a.isAttachedToWindow() || !this.c) {
                        return false;
                    }
                    this.c = false;
                    return this.b;
                }
            }
        }
        return this.b;
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public final void setScreenAntiBurnEnabled(boolean z) {
        this.b = z;
    }

    public MiuiAntiBurnDelegate(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.c = true;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 62));
    }
}
