package com.ss.android.ugc.aweme.profile.edit;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EditGenderHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentManager fragmentManager, String[] strArr, final Function1 onItemClick) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        if (fragmentManager != null) {
            if (strArr != null && strArr.length != 0) {
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                for (final String str : strArr) {
                    duxActionSheetBuilder.addAction(str, null, new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.profile.edit.EditGenderHelper$showEditGenderDialog$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(View view, DialogFragment dialogFragment) {
                            View view2 = view;
                            DialogFragment dialog = dialogFragment;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            dialog.dismiss();
                            onItemClick.invoke(str);
                            return Unit.INSTANCE;
                        }
                    });
                }
                duxActionSheetBuilder.build().show(fragmentManager, (String) null);
            }
        }
    }
}
