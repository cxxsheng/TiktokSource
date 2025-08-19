package com.ss.android.ugc.aweme.discovery.service.defaultImpl;

import android.view.View;
import android.widget.CheckBox;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.discovery.service.DuoshanViewBgSize;
import com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DuoshanCommonServiceDefaultImpl implements IDuoshanCommonService {
    public static volatile DuoshanCommonServiceDefaultImpl LIZ;

    public static DuoshanCommonServiceDefaultImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (DuoshanCommonServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanCommonServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService
    public final void LIZ(DuxButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService
    public final void LIZIZ(View view, DuoshanViewBgSize size) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(size, "size");
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService
    public final void LIZJ(CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "checkBox");
    }
}
