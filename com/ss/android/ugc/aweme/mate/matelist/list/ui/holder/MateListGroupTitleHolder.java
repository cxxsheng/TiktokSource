package com.ss.android.ugc.aweme.mate.matelist.list.ui.holder;

import X.C370810EYy;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableSimpleMateListStyle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MateListGroupTitleHolder extends EzLayoutViewHolder<C370810EYy> {
    public final Lazy b;

    public MateListGroupTitleHolder() {
        super(R.layout.__res_0x7f0d1331);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 376));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        String str;
        C370810EYy item = (C370810EYy) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        TextView textView = (TextView) this.b.getValue();
        if (textView != null) {
            int i2 = item.LIZ;
            if (i2 != 0) {
                if (i2 != 1) {
                    str = "";
                } else {
                    str = "密友";
                }
            } else {
                str = "朋友";
            }
            textView.setText(str);
        }
        TextView textView2 = (TextView) this.b.getValue();
        if (textView2 != null && EnableSimpleMateListStyle.LIZ() && item.LIZ == 1) {
            textView2.setCompoundDrawablePadding(6);
            Drawable drawable = ContextCompat.getDrawable(textView2.getContext(), R.drawable.__res_0x7f0844ec);
            if (drawable != null) {
                drawable.setBounds(new Rect(0, 0, DuxUnitExtensionKt.LJ(14), DuxUnitExtensionKt.LJ(14)));
                DrawableCompat.setTintList(drawable, ResourcesCompat.getColorStateList(textView2.getContext().getResources(), R.color.__res_0x7f060198, null));
                textView2.setCompoundDrawables(drawable, null, null, null);
            }
        }
    }
}
