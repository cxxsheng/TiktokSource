package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.expend;

import X.InterfaceC2326631FvW;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ExpendSpan extends URLSpan {
    public final InterfaceC2326631FvW a;
    public final String b;
    public final int c;
    public final long d;

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a.LIZ(this.c, this.d, widget, this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setAlpha(255);
        ds.setUnderlineText(false);
        ds.setColor(1930827811);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpendSpan(InterfaceC2326631FvW handler, String data, int i) {
        super("");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = handler;
        this.b = data;
        this.c = i;
        this.d = jElapsedRealtime;
    }
}
