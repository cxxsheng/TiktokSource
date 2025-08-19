package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.file;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PackageHelper {
    public final Context LIZ;
    public final SchemaInfo LIZIZ;
    public final AbsentValue<MiniAppFileDao> LIZJ;

    public final Chain<MiniAppFileDao> LIZ() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.LIZJ.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = this.LIZJ.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 489));
        }
        return MiniAppSources.loadFileDaoAndCached(this.LIZ, this.LIZIZ, TriggerType.start_page, true);
    }

    public PackageHelper(Context mContext, SchemaInfo mSchemaInfo) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSchemaInfo, "mSchemaInfo");
        this.LIZ = mContext;
        this.LIZIZ = mSchemaInfo;
        this.LIZJ = new AbsentValue<>();
    }
}
