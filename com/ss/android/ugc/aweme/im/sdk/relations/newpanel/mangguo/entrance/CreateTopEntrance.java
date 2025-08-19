package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance;

import X.C1839570xrU;
import X.C1840170xsS;
import X.InterfaceC1838970xqW;
import X.InterfaceC1847080y3b;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ITopEntrance;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateTopEntrance extends ITopEntrance {
    public CreateTopEntrance() {
        super(false, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ITopEntrance
    public View getContentView(Context context, final InterfaceC1838970xqW interfaceC1838970xqW) {
        final ImTextTitleBar imTextTitleBar;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater infalter = getInfalter(context, interfaceC1838970xqW);
        View viewInflate = null;
        if (infalter != null && (viewInflate = infalter.inflate(R.layout.__res_0x7f0d1beb, (ViewGroup) null)) != null && (imTextTitleBar = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title_bar)) != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xqY
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    View leftView;
                    InterfaceC1838970xqW interfaceC1838970xqW2;
                    C1840110xsM c1840110xsMLIZ;
                    ImTextTitleBar imTextTitleBar2 = imTextTitleBar;
                    if (imTextTitleBar2 != null) {
                        leftView = imTextTitleBar2.getLeftView();
                    } else {
                        leftView = null;
                    }
                    if (!C1373505Ja.LIZIZ(leftView, 500L) && (interfaceC1838970xqW2 = interfaceC1838970xqW) != null && (c1840110xsMLIZ = interfaceC1838970xqW2.LIZ()) != null) {
                        c1840110xsMLIZ.LIZIZ();
                    }
                }
            });
        }
        return viewInflate;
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
}
