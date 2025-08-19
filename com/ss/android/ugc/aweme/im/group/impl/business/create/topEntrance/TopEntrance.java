package com.ss.android.ugc.aweme.im.group.impl.business.create.topEntrance;

import X.C1839570xrU;
import X.C1840170xsS;
import X.InterfaceC1838970xqW;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ITopEntrance;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TopEntrance extends ITopEntrance {
    public TopEntrance() {
        this(false, false);
    }

    public TopEntrance(boolean z, boolean z2) {
        super(z, z2);
    }

    public final LayoutInflater getInfalter(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        C1840170xsS pageData;
        ContactParams contactParams;
        C1839570xrU c1839570xrU;
        LayoutInflater layoutInflaterLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null && (c1839570xrU = contactParams.LIZ) != null && c1839570xrU.LJ) {
            Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context);
            if (activityLIZIZ == null || (layoutInflaterLIZ = IMMediaAlbumLargeFontExpKt.LIZ(activityLIZIZ)) == null) {
                return LayoutInflater.from(context);
            }
            return layoutInflaterLIZ;
        }
        return LayoutInflater.from(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01fb A[PHI: r2
      0x01fb: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v7 java.lang.String) binds: [B:89:0x01f9, B:87:0x01f6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.service.model.ITopEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getContentView(android.content.Context r18, final X.InterfaceC1838970xqW r19) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.topEntrance.TopEntrance.getContentView(android.content.Context, X.0xqW):android.view.View");
    }
}
