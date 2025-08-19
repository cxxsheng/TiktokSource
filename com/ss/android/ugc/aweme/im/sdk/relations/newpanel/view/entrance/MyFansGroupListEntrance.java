package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.C1838770xqC;
import X.C817760Vvn;
import X.InterfaceC1838970xqW;
import Y.ACListenerS45S0100000_8;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MyFansGroupListEntrance extends CommonEntrance {
    public MyFansGroupListEntrance() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public Integer getAvatarResource() {
        if (C1838770xqC.LIZ()) {
            return Integer.valueOf(R.drawable.im_ic_fansgroup_new);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public String getNameString() {
        if (C1838770xqC.LIZ()) {
            return C817760Vvn.LJFF(R.string.__res_0x7f11441d);
        }
        return null;
    }

    public MyFansGroupListEntrance(Map<String, String> map) {
        super(map, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance, com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        Intrinsics.checkNotNullParameter(context, "context");
        return super.getContentView(context, interfaceC1838970xqW);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public void bindContentView(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        super.bindContentView(view, interfaceC1838970xqW);
        if (C1838770xqC.LIZ() && view != null) {
            view.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS45S0100000_8(view, 65));
        }
    }
}
