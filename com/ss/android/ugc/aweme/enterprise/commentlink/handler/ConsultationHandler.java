package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import X.AbstractC1377070lpW;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class ConsultationHandler extends AbstractC1377070lpW {
    public User LJ;
    public String LJFF = "";
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(252));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(253));

    @Override // X.AbstractC1377070lpW
    public final void LIZIZ() {
        Serializable serializable;
        String string;
        Bundle bundle = this.LIZIZ;
        if (bundle != null) {
            serializable = bundle.getSerializable("user");
        } else {
            serializable = null;
        }
        this.LJ = (User) serializable;
        Bundle bundle2 = this.LIZIZ;
        if (bundle2 == null || (string = bundle2.getString("aweme_id")) == null) {
            string = "";
        }
        this.LJFF = string;
    }

    @Override // X.AbstractC1377070lpW
    public final void LIZ() throws JSONException {
        Long l;
        String str;
        IIMService iIMService = IMProxy.get();
        if (iIMService.getConversationService().LJIILLIIL() || this.LJFF.length() == 0) {
            return;
        }
        IMChatExt iMChatExt = new IMChatExt();
        iMChatExt.commerceScene = "comment_link";
        iMChatExt.objectId = this.LJFF;
        JSONObject jSONObject = new JSONObject();
        LinkData linkData = this.LIZLLL;
        if (linkData != null) {
            l = linkData.componentId;
        } else {
            l = null;
        }
        JSONObject jSONObjectPut = jSONObject.put("component_id", String.valueOf(l));
        LinkData linkData2 = this.LIZLLL;
        if (linkData2 != null) {
            str = linkData2.saiyanLinkName;
        } else {
            str = null;
        }
        iMChatExt.adExtraData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("component_name", str));
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJII.getValue(), null, null, new ConsultationHandler$handle$1(iIMService, this, iMChatExt, null), 3, null);
    }
}
