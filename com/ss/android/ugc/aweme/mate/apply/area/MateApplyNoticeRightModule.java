package com.ss.android.ugc.aweme.mate.apply.area;

import X.AnonymousClass1183;
import X.C378970Emi;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateApplyNoticeRightModule {
    public final TextView LIZ;
    public final MateApplyViewModel LIZIZ;
    public C378970Emi LIZJ;

    public final void LIZJ() {
        RelationLog.i("Social_Friends_MateApplyNoticeRightModule", "onDestroy called");
    }

    public final void LIZIZ() {
        RelationLog.i("Social_Friends_MateApplyNoticeRightModule", "onCreate");
        TextView textView = this.LIZ;
        if (textView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS922S0100000_38(this, 567));
        }
    }

    public final IMateApplyStateHandler LIZ() {
        Object next;
        IMateApplyStateHandler.Companion companion = IMateApplyStateHandler.LIZ;
        int iLJII = this.LIZJ.LJII();
        companion.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get called with status: ");
        sb.append(iLJII);
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
        Iterator<T> it = IMateApplyStateHandler.Companion.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IMateApplyStateHandler) next).getStatus() == iLJII) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AnonymousClass1183 value = (IMateApplyStateHandler) next;
        if (value == null) {
            value = IMateApplyStateHandler.Companion.LIZJ.getValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get returning handler: ");
        sb2.append(value.getClass().getSimpleName());
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb2));
        return value;
    }

    public MateApplyNoticeRightModule(TextView textView, MateApplyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = textView;
        this.LIZIZ = viewModel;
        this.LIZJ = new C378970Emi();
    }
}
