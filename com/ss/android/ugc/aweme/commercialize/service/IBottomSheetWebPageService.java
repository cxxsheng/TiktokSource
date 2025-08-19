package com.ss.android.ugc.aweme.commercialize.service;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes26.dex */
public interface IBottomSheetWebPageService {
    AbsBottomSheetDialogFragment LIZ(int i, String str, Bundle bundle, FragmentActivity fragmentActivity);

    AbsBottomSheetDialogFragment LIZIZ(int i, Bundle bundle, String str);

    DialogFragment LIZJ(Bundle bundle, Aweme aweme);
}
