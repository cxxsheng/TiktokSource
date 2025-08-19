package com.bytedance.badger.module;

import X.C465230I6c;
import android.content.Context;
import com.bytedance.badger.BadgerCore;
import com.bytedance.badger.data.BadgerResult;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public abstract class BadgerModuleBase {
    public volatile BadgerResult LIZ;

    public abstract BadgerResult LIZ(Context context);

    public final BadgerResult execute() {
        BadgerResult badgerResult = this.LIZ;
        if (isCacheEnabled() && badgerResult != null) {
            return badgerResult;
        }
        BadgerCore.Companion.getClass();
        try {
            BadgerResult badgerResultLIZ = LIZ(C465230I6c.LIZ().getContext());
            if (!(badgerResultLIZ instanceof BadgerResult.Success) || !isCacheEnabled()) {
                return badgerResultLIZ;
            }
            this.LIZ = badgerResultLIZ;
            return badgerResultLIZ;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception: ");
            sb.append(th.getMessage());
            return new BadgerResult.Failure(-1000, StringBuilderCache.release(sb));
        }
    }

    public abstract String getName();

    public boolean isCacheEnabled() {
        return true;
    }
}
