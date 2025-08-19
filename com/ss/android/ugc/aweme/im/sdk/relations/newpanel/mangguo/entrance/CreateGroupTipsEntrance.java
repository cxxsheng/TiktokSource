package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance;

import X.C1839570xrU;
import X.C1840170xsS;
import X.C575850MbU;
import X.InterfaceC1838970xqW;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupTipsEntrance extends EnterRelationEntrance {
    public final Function1<View, Unit> onViewCreated;
    public final C575850MbU params;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreateGroupTipsEntrance(C575850MbU params, Function1<? super View, Unit> onViewCreated) {
        super(null, null);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onViewCreated, "onViewCreated");
        this.params = params;
        this.onViewCreated = onViewCreated;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        LayoutInflater layoutInflaterFrom;
        View viewInflate;
        C1840170xsS pageData;
        ContactParams contactParams;
        C1839570xrU c1839570xrU;
        Activity activityLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC1838970xqW == null || (pageData = interfaceC1838970xqW.getPageData()) == null || (contactParams = pageData.LIZ.r) == null || (c1839570xrU = contactParams.LIZ) == null || !c1839570xrU.LJ || (activityLIZIZ = IMExtensionsKt.LIZIZ(context)) == null || (layoutInflaterFrom = IMMediaAlbumLargeFontExpKt.LIZ(activityLIZIZ)) == null) {
            layoutInflaterFrom = LayoutInflater.from(context);
        }
        View view = null;
        if (layoutInflaterFrom != null && (viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d1af1, (ViewGroup) null)) != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title)).setText(this.params.LJIJI);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_subtitle)).setText(this.params.LJIJJ);
            view = viewInflate;
        }
        this.onViewCreated.invoke(view);
        return view;
    }
}
