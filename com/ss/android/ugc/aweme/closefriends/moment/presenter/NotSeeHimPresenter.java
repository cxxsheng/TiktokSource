package com.ss.android.ugc.aweme.closefriends.moment.presenter;

import X.C1365660lX7;
import X.C1402430mUQ;
import X.C1404840mYJ;
import X.C19294910Tw;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NotSeeHimPresenter {
    public static final NotSeeHimPresenter LIZ = new NotSeeHimPresenter();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static void LIZ(C1365660lX7 params) {
        User author;
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(params, "params");
        FragmentActivity fragmentActivity = params.LIZJ;
        if (C1404840mYJ.LIZ(params.LIZ, params.LIZIZ) && fragmentActivity != null) {
            if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
                DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f112e40).show();
                return;
            }
            View view = params.LIZ;
            if (view != null && view.getContext() != null) {
                C1402430mUQ c1402430mUQ = params.LIZIZ;
                View view2 = params.LIZ;
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                Context context = view2.getContext();
                Object[] objArr = new Object[1];
                User author2 = null;
                if (c1402430mUQ != null && (aweme2 = c1402430mUQ.LIZ) != null) {
                    author = aweme2.getAuthor();
                } else {
                    author = null;
                }
                objArr[0] = C19294910Tw.LIZJ(author, true, false);
                duxAlertDialogBuilder.title(context.getString(R.string.__res_0x7f112d6c, objArr));
                Context context2 = view2.getContext();
                Object[] objArr2 = new Object[1];
                if (c1402430mUQ != null && (aweme = c1402430mUQ.LIZ) != null) {
                    author2 = aweme.getAuthor();
                }
                objArr2[0] = C19294910Tw.LIZJ(author2, true, true);
                duxAlertDialogBuilder.message(context2.getString(R.string.__res_0x7f112d6b, objArr2));
                String string = view2.getContext().getString(R.string.__res_0x7f112d46);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                String string2 = view2.getContext().getString(R.string.__res_0x7f112daa);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxAlertDialogBuilder.positiveButton(string2, new ALambdaS966S0100000_29(params, 12));
                duxAlertDialogBuilder.show();
            }
        }
    }
}
