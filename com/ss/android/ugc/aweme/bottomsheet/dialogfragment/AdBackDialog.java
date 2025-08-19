package com.ss.android.ugc.aweme.bottomsheet.dialogfragment;

import X.C1ED3;
import X.C1ED4;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AdBackDialog extends AdBottomSheetDialog implements C1ED3 {
    public List<C1ED4> backPressedListeners;

    @Override // X.C1ED3
    public List<C1ED4> getBackPressedListeners() {
        return this.backPressedListeners;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Iterator<C1ED4> it = getBackPressedListeners().iterator();
        if (it.hasNext()) {
            it.next().onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    public void setBackPressedListeners(List<C1ED4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.backPressedListeners = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdBackDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBackDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.backPressedListeners = new ArrayList();
    }
}
