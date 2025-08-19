package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance;

import X.AbstractC1838200xpH;
import X.C1839570xrU;
import X.C1840170xsS;
import X.C575850MbU;
import X.InterfaceC1838970xqW;
import Y.ACListenerS35S0300000_36;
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
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupEntrance extends EnterRelationEntrance {
    public final Function2<AbstractC1838200xpH, InterfaceC1838970xqW, Unit> createGroupCallback;
    public final C575850MbU params;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreateGroupEntrance(C575850MbU params, Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> function2) {
        super(null, null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.createGroupCallback = function2;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        LayoutInflater layoutInflaterFrom;
        C1840170xsS pageData;
        ContactParams contactParams;
        C1839570xrU c1839570xrU;
        Activity activityLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC1838970xqW == null || (pageData = interfaceC1838970xqW.getPageData()) == null || (contactParams = pageData.LIZ.r) == null || (c1839570xrU = contactParams.LIZ) == null || !c1839570xrU.LJ || (activityLIZIZ = IMExtensionsKt.LIZIZ(context)) == null || (layoutInflaterFrom = IMMediaAlbumLargeFontExpKt.LIZ(activityLIZIZ)) == null) {
            layoutInflaterFrom = LayoutInflater.from(context);
        }
        Intrinsics.checkNotNull(layoutInflaterFrom);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d1af0, (ViewGroup) null);
        ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.be1)).setImageResource(R.drawable.im_ic_entered_group_list_v2);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5)).setText(this.params.LJ);
        viewInflate.setVisibility(0);
        Intrinsics.checkNotNull(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS35S0300000_36(viewInflate, this, interfaceC1838970xqW, 8));
        return viewInflate;
    }
}
