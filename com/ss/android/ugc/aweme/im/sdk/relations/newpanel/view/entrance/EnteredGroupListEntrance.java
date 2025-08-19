package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.InterfaceC1838970xqW;
import Y.ACListenerS48S0200000_36;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EnteredGroupListEntrance extends CommonEntrance {
    public EnteredGroupListEntrance() {
        super(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public Integer getAvatarResource() {
        return Integer.valueOf(R.drawable.im_ic_entered_group_list_v2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public String getNameString() {
        return ResUtilKt.getString(R.string.__res_0x7f114925);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance, com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        Intrinsics.checkNotNullParameter(context, "context");
        return super.getContentView(context, interfaceC1838970xqW);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public void bindContentView(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        super.bindContentView(view, interfaceC1838970xqW);
        if (view != null) {
            view.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS48S0200000_36(view, interfaceC1838970xqW, 20));
        }
    }
}
