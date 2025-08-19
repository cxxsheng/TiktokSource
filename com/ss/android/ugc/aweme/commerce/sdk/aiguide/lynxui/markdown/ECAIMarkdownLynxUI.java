package com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown;

import X.C1577590r2w;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import io.noties.markwon.Markwon;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECAIMarkdownLynxUI extends LynxUI<TextView> {
    public boolean a;
    public final Lazy b;

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        return new TextView(context);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map == null) {
            return;
        }
        this.a = map.containsKey("clicklink");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAIMarkdownLynxUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 131));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateExtraData(Object obj) {
        if (obj instanceof C1577590r2w) {
            C1577590r2w c1577590r2w = (C1577590r2w) obj;
            TextPaint textPaint = c1577590r2w.LIZIZ;
            if (textPaint != null) {
                getView().setTextSize(0, textPaint.getTextSize());
                getView().setTextColor(textPaint.getColor());
            }
            String str = c1577590r2w.LIZ;
            if (str != null) {
                ((Markwon) this.b.getValue()).LIZLLL(getView(), str);
            }
        }
    }
}
