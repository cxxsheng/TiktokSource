package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC20673315oG;
import X.C20680015pL;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommandShareChannel extends ForwardChannel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandShareChannel(IntentChannel channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        ShareInfo shareInfo;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Serializable serializableLIZIZ = content.LIZIZ("share_info");
        if (serializableLIZIZ instanceof ShareInfo) {
            shareInfo = (ShareInfo) serializableLIZIZ;
        } else {
            shareInfo = null;
        }
        if (shareInfo == null) {
            return false;
        }
        String strLIZJ = content.LIZJ("uri");
        if (strLIZJ.length() == 0) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(content.LIZ(0, "scheme_type"));
        if (numValueOf.intValue() == 0) {
            return false;
        }
        int iIntValue = numValueOf.intValue();
        String strLIZJ2 = content.LIZJ("object_id");
        if (strLIZJ2.length() == 0) {
            return false;
        }
        new C20680015pL(context).LIZ(strLIZJ, iIntValue, strLIZJ2, "").subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS265S0300000_42(shareInfo, this, context, 15), 95));
        return true;
    }
}
