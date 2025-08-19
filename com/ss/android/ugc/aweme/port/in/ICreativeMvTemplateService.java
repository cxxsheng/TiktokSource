package com.ss.android.ugc.aweme.port.in;

import X.C703510Rbu;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import java.util.List;

/* loaded from: classes2.dex */
public interface ICreativeMvTemplateService {

    /* loaded from: classes11.dex */
    public interface IMvThemeUtil {
        void LIZ(Context context, AwemeDraft awemeDraft);

        void LIZIZ(FragmentActivity fragmentActivity);

        String LIZJ(String str);

        String LIZLLL();

        void LJ(AwemeDraft awemeDraft);

        String LJFF();

        void LJI();

        void LJII(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, C703510Rbu c703510Rbu, String str, int i);

        String LJIIIIZZ();

        void LJIIIZ(AwemeDraft awemeDraft);

        Intent LJIIJ(CutSameEditData cutSameEditData);
    }

    String LIZ();

    void LIZIZ(String str, List<String> list);

    IMvThemeUtil LIZJ();

    String cutSameSDKVersion();
}
