package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.C1HGI;
import X.InterfaceC1340110kru;
import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341240ktj;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public class CollectController<T extends InterfaceC1340790kt0, V extends InterfaceC1340780ksz> implements InterfaceC1341240ktj<T, V> {
    public InterfaceC1340110kru LIZ;
    public Function2<? super Function1<? super T, Unit>, ? super Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>, Unit> LIZIZ;
    public V LIZJ;

    @Override // X.InterfaceC1341240ktj
    public final void unBindView() {
        this.LIZJ = null;
    }

    @Override // X.InterfaceC1341240ktj
    public final V getView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1341240ktj
    public final void LIZIZ(T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJ(false, data);
    }

    @Override // X.InterfaceC1341240ktj
    public final void LIZJ(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = view;
        view.setClickListener(new CollectController$bindView$1(this));
    }

    @Override // X.InterfaceC1341240ktj
    public final void LIZ(T data, ICollectEventManager.CollectEventReason reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJ(false, data);
    }

    public String LIZLLL(long j, String textWhenZeroCount) {
        Intrinsics.checkNotNullParameter(textWhenZeroCount, "textWhenZeroCount");
        if (j <= 0) {
            return textWhenZeroCount;
        }
        String strLIZ = C1HGI.LIZ(j);
        Intrinsics.checkNotNull(strLIZ);
        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
            if (j >= 10000000) {
                StringBuilder sb = StringBuilderCache.get();
                Intrinsics.checkNotNull(strLIZ);
                Intrinsics.checkNotNull(strLIZ);
                String strSubstring = strLIZ.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append((char) 19975);
                strLIZ = StringBuilderCache.release(sb);
            } else {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(strLIZ);
        return strLIZ;
    }

    public final void LJ(boolean z, InterfaceC1340790kt0 data) {
        String string;
        Context context;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        V v = this.LIZJ;
        if (v == null) {
            return;
        }
        boolean zLIZ = data.LIZ();
        long jLIZIZ = data.LIZIZ();
        if (zLIZ) {
            v.setToCollect(z);
        } else {
            v.setToUnCollect(z);
        }
        String string2 = v.context().getString(R.string.__res_0x7f1115b0);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        v.setText(LIZLLL(jLIZIZ, string2));
        V v2 = this.LIZJ;
        if (v2 != null && (context = v2.context()) != null) {
            if (zLIZ) {
                i = R.string.__res_0x7f1115b1;
            } else {
                i = R.string.__res_0x7f1115b4;
            }
            string = context.getString(i, LIZLLL(jLIZIZ, string2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = "";
        }
        v.setAccessibilityMsg(string);
    }
}
