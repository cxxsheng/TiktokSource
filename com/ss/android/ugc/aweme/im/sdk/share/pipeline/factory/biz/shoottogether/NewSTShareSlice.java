package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.shoottogether;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewSTShareSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile NewSTShareSlice LIZJ;
    public final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("a:lora_mix_photo_users", "a:mix_photos_info", "a:mix_photo_user", "a:mix_photo_generate_status", "a:mix_photo_play_id", "a:mix_photo_wait_generate_text");

    public static NewSTShareSlice LJFF() {
        if (LIZJ == null) {
            synchronized (NewSTShareSlice.class) {
                if (LIZJ == null) {
                    LIZJ = new NewSTShareSlice();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("ai_group_photo", shareContext.LIZJ.getItemType());
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Message message;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Serializable serializable = shareContext.LIZJ.getExtras().getSerializable("share_cur_message");
        if (serializable != null && (serializable instanceof Message) && (message = (Message) serializable) != null) {
            Iterator<String> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                String next = it.next();
                String str = message.getExt().get(next);
                if (str != null) {
                    input.LIZIZ.put(next, str);
                }
            }
        }
    }
}
