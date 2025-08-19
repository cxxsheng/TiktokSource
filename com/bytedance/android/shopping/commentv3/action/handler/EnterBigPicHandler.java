package com.bytedance.android.shopping.commentv3.action.handler;

import X.AbstractC20562515Rk;
import X.C15RT;
import X.C15SU;
import X.C20562215Rh;
import X.C20563315Rs;
import X.C621002Np;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import com.bytedance.android.shopping.commentv3.view.CommentGalleryDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class EnterBigPicHandler extends AbstractC20562515Rk<C15SU> {
    public final String LJFF = ActionType.ENTER_BIG_PIC.getType();
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 52));

    @Override // X.AbstractC20562515Rk
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC20562515Rk
    public final void LJ(C20562215Rh handleActionParams) {
        Map<?, ?> mapLIZ;
        Map<?, ?> mapLIZ2;
        Boolean boolLIZ;
        List<CommentNodeVO> arrayList;
        Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
        View view = handleActionParams.LIZIZ;
        if (view != null && (mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ)) != null) {
            LifecycleOwner lifecycleOwner = null;
            String strLJ = C621002Np.LJ(mapLIZ, "comment_id", null);
            if (strLJ != null && (mapLIZ2 = C20563315Rs.LIZ(handleActionParams.LIZ)) != null) {
                int iLIZIZ = C621002Np.LIZIZ(mapLIZ2, "position", 0);
                Map<?, ?> mapLIZ3 = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ3 != null && (boolLIZ = C621002Np.LIZ("is_append", null, mapLIZ3)) != null) {
                    boolean zBooleanValue = boolLIZ.booleanValue();
                    Context contextLIZJ = LIZJ();
                    LifecycleOwner lifecycleOwner2 = this.LIZLLL;
                    if (lifecycleOwner2 != null) {
                        lifecycleOwner = lifecycleOwner2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    }
                    CommentGalleryDialog commentGalleryDialog = new CommentGalleryDialog(contextLIZJ, lifecycleOwner, LIZLLL());
                    commentGalleryDialog.setEnterMultipicModeCb((Function0) this.LJI.getValue());
                    C15RT value = LIZLLL().LJFF.LJIIL.getValue();
                    if (value == null || (arrayList = value.LIZ) == null) {
                        arrayList = new ArrayList<>();
                    }
                    commentGalleryDialog.showToPosition(arrayList, strLJ, iLIZIZ, zBooleanValue, view);
                }
            }
        }
    }
}
