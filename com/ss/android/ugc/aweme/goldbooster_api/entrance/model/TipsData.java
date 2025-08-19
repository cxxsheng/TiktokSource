package com.ss.android.ugc.aweme.goldbooster_api.entrance.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TipsData implements IData {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IData
    public final EntranceComponents LIZ() {
        return EntranceComponents.Tips;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TipsData[content = ");
        sb.append(this.LIZ);
        sb.append(", duration = ");
        sb.append(this.LIZIZ);
        sb.append(", style = ");
        sb.append(this.LIZJ);
        sb.append(", dismissWhenClick = ");
        sb.append(this.LIZLLL);
        sb.append(", backgroundNinePathUrl = ");
        sb.append((String) null);
        sb.append(", textColor = ");
        sb.append((String) null);
        sb.append(", leftMargin = ");
        sb.append((Object) null);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public TipsData(Function1<? super TipsDataBuilder, Unit> function1) {
        TipsDataBuilder tipsDataBuilder = new TipsDataBuilder();
        function1.invoke(tipsDataBuilder);
        this.LIZ = tipsDataBuilder.LIZ;
        this.LIZIZ = tipsDataBuilder.LIZIZ;
        this.LIZJ = tipsDataBuilder.LIZJ;
        this.LIZLLL = tipsDataBuilder.LIZLLL;
        this.LJ = tipsDataBuilder.LJ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TipsData)) {
            return false;
        }
        TipsData tipsData = (TipsData) obj;
        if (!Intrinsics.areEqual(this.LIZ, tipsData.LIZ) || this.LIZIZ != tipsData.LIZIZ || this.LIZJ != tipsData.LIZJ || this.LIZLLL != tipsData.LIZLLL) {
            return false;
        }
        tipsData.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            return false;
        }
        tipsData.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            return false;
        }
        tipsData.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            return false;
        }
        return true;
    }
}
