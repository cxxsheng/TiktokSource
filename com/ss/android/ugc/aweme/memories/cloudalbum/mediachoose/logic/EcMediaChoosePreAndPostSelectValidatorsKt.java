package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CheckMediaErr;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcMediaChoosePreAndPostSelectValidatorsKt {
    public static final void LIZ(Context context, CheckMediaErr err) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(err, "err");
        if (err instanceof CheckMediaErr.MediaTooLarge) {
            string = context.getResources().getString(R.string.__res_0x7f1114e0, Long.valueOf(((CheckMediaErr.MediaTooLarge) err).getLimit()));
        } else if (err instanceof CheckMediaErr.VideoTooLong) {
            string = context.getResources().getString(R.string.__res_0x7f1114e3, Long.valueOf(((CheckMediaErr.VideoTooLong) err).getLimit() / 60));
        } else if (err instanceof CheckMediaErr.OverStorage) {
            string = context.getResources().getString(R.string.__res_0x7f1114e2, Long.valueOf(((CheckMediaErr.OverStorage) err).getLimit() / 1024));
        } else if (err instanceof CheckMediaErr.OverUploadCountLimit) {
            string = context.getResources().getString(R.string.__res_0x7f1114e1, Integer.valueOf(((CheckMediaErr.OverUploadCountLimit) err).getLimit()));
        } else if (err instanceof CheckMediaErr.FileNotExist) {
            string = context.getResources().getString(R.string.__res_0x7f111515);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(string);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS188S1100000_12(context, string, 8));
    }
}
