package com.ss.android.ugc.aweme.im.sdk.share.panel.model;

import X.C1082790eAs;
import X.C1740710vI2;
import X.C1844780xzt;
import X.C1845010y0G;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FakeRecentShareContact extends IMContact {
    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getDisplayName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        int size;
        List<C1082790eAs> listLIZIZ;
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            size = listLIZIZ.size();
        } else {
            size = 0;
        }
        String string = C1740710vI2.LIZIZ().getString(R.string.__res_0x7f11473f, Integer.valueOf(size));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
