package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.refmsg;

import X.AbstractC1845090y0O;
import X.C0MS0;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RefMsgFactory extends AbstractC1845090y0O<RefContent> {
    public static volatile RefMsgFactory LIZIZ;

    public static RefMsgFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (RefMsgFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RefMsgFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return input.LIZ instanceof RefContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<RefContent> input, C1847130y3g shareContext) {
        String strLIZ;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        RefContent refContent = (RefContent) input.LIZ;
        if (refContent.getRichTextInfos() != null) {
            ArrayList<RichTextInfo> richTextInfos = refContent.getRichTextInfos();
            if (richTextInfos != null && !richTextInfos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<RichTextInfo> it = richTextInfos.iterator();
                while (it.hasNext()) {
                    HashMap<String, String> info = it.next().getInfo();
                    if (info != null && (str = info.get("uid")) != null && str.length() > 0) {
                        arrayList.add(str);
                    }
                }
                strLIZ = C0MS0.LIZ(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "listToString(...)");
            } else {
                strLIZ = "";
            }
            if (strLIZ.length() != 0) {
                input.LIZIZ.put("s:mentioned_users", strLIZ);
            }
        }
    }
}
