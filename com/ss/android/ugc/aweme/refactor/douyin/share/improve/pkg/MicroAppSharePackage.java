package com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg;

import X.C1093370eRw;
import X.C19914512pA;
import X.C20688615qj;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MicroAppSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public OnMicroShareEventListener a;

    static {
        new C20688615qj();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroAppSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage, X.C14NO
    public final boolean intercept(InterfaceC1094210eTI channel, Context context) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (super.intercept(channel, context)) {
            return true;
        }
        String strKey = channel.key();
        boolean z = channel instanceof MicroAppShareToDailyChannel;
        if (z) {
            strKey = "share_to_story";
        }
        if (!(channel instanceof WechatChannel) && !(channel instanceof QQChannel) && !(channel instanceof WechatMomentChannel) && !(channel instanceof ImChannel) && !(channel instanceof MiniAppCopyLinkChannel) && !(channel instanceof QzoneChannel) && !z) {
            return false;
        }
        OnMicroShareEventListener onMicroShareEventListener = this.a;
        if (onMicroShareEventListener != null) {
            onMicroShareEventListener.onItemClick(strKey, true);
        }
        HashMap map = new HashMap();
        Object obj = "";
        map.put("enter_from", "");
        map.put("schema_type", 34);
        map.put("object_id", getIdentifier());
        map.put("click_area", strKey);
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        Object obj2 = getExtras().get("panel_name");
        if (obj2 != null) {
            obj = obj2;
        }
        map.put("panel_name", obj);
        C19914512pA.LIZ(map);
        C1093370eRw.LIZIZ(map);
        return true;
    }
}
