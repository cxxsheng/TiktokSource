package com.ss.android.ugc.aweme.im.sdk.relations.header;

import X.C817760Vvn;
import X.InterfaceC1838970xqW;
import Y.ACListenerS35S0300000_36;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class F2fCreateGroupEntrance extends CommonEntrance {
    public final Function3<View, Context, InterfaceC1838970xqW, Boolean> clickInterceptor;
    public final HashMap<String, String> extParams;
    public final boolean needCreateGroupCallBack;

    public HashMap<String, String> fillExtParams(HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return params;
    }

    public final Function3<View, Context, InterfaceC1838970xqW, Boolean> getClickInterceptor() {
        return this.clickInterceptor;
    }

    public final boolean getNeedCreateGroupCallBack() {
        return this.needCreateGroupCallBack;
    }

    public F2fCreateGroupEntrance() {
        this(null, null, false, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public Integer getAvatarResource() {
        return Integer.valueOf(R.drawable.im_ic_share_face_2_face);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public String getNameString() {
        return C817760Vvn.LJFF(R.string.__res_0x7f111245);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS35S0300000_36(this, view, interfaceC1838970xqW, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public F2fCreateGroupEntrance(Map<String, String> map, String str, boolean z, Function3<? super View, ? super Context, ? super InterfaceC1838970xqW, Boolean> function3) {
        super(map, str);
        this.needCreateGroupCallBack = z;
        this.clickInterceptor = function3;
        this.extParams = new HashMap<>();
    }
}
