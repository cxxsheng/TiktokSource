package com.ss.android.ugc.aweme.hotspot.ui;

import X.C19PN;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.widget.GrayLinearLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotTopNLabel extends RecyclerView.ViewHolder implements C19PN {
    public static final /* synthetic */ int g = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public String f;

    @Override // X.C19PN
    public final String LJJL() {
        String str = this.f;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotTopNLabel(ViewGroup itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 308));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(this, itemView, 50));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 324));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 322));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 323));
    }

    @Override // X.C19PN
    public final void bind(Aweme aweme) {
        int rank;
        String string;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        HashMap<String, String> extra;
        HotListStruct hotListStruct3;
        if (aweme != null && (hotListStruct3 = aweme.getHotListStruct()) != null && hotListStruct3.getType() == 0) {
            HotListStruct hotListStruct4 = aweme.getHotListStruct();
            if (hotListStruct4 != null) {
                rank = hotListStruct4.getRank();
            } else {
                rank = 0;
            }
        } else {
            rank = -1;
        }
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GrayLinearLayout grayLinearLayout = (GrayLinearLayout) value;
        String str = null;
        if (aweme != null && (hotListStruct2 = aweme.getHotListStruct()) != null && (extra = hotListStruct2.getExtra()) != null) {
            str = extra.get("display_style");
        }
        grayLinearLayout.setShouldUseGrayStyle(Intrinsics.areEqual(str, ProfileManager.VERSION));
        if (aweme == null || (hotListStruct = aweme.getHotListStruct()) == null || (string = hotListStruct.getHeader()) == null || string.length() == 0) {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1139d5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        LLZIL(rank, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C19PN
    public final void LLZIL(int i, String str) {
        boolean z;
        boolean z2;
        if (1 <= i && i < 21) {
            z = true;
        } else {
            z = false;
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            ViewUtils.LJIILJJIL(false, this.itemView);
        } else if (z) {
            Object value = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Object value2 = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ViewUtils.LJIILJJIL(true, this.itemView, value, value2);
        } else {
            ViewUtils.LJIILJJIL(true, this.itemView);
            Object value3 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            Object value4 = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ViewUtils.LJIILJJIL(false, value3, value4);
        }
        Object value5 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((TextView) value5).setText(str);
        Object value6 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ((TextView) value6).setText(String.valueOf(i));
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            Object value7 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            CharSequence text = ((TextView) value7).getText();
            if (text == null) {
                text = "";
            }
            sb.append((Object) text);
            sb.append(i);
            str = StringBuilderCache.release(sb);
        }
        this.f = str;
    }
}
