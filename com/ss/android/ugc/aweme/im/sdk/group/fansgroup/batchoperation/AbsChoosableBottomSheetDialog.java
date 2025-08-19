package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class AbsChoosableBottomSheetDialog extends BottomSheetDialog {
    public abstract String getInputContent();

    public abstract int getIsAllOrNoneSelected();

    public abstract List<IMConversation> getSelectedGroup();

    public abstract void updateSelectedGroup(List<SelfPublicGroupSelectData> list, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsChoosableBottomSheetDialog(FragmentActivity activity) {
        super(activity, R.style.__res_0x7f120718);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
