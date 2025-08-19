package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.AbstractC19824012aZ;
import X.C112J;
import androidx.fragment.app.DialogFragment;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RebuildCloseFriendTask extends AbstractC19824012aZ<DialogFragment> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS563S0200000_38(this, context, 11));
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Function1 function1 = (Function1) PopViewManager.LIZLLL("CloseFriendsGuideInvite");
        if (function1 != null) {
            return function1.invoke(Boolean.TRUE);
        }
        return null;
    }
}
