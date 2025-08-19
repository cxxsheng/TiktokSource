package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class BaseEntranceConfig {

    @SerializedName("style")
    public final String LIZ;

    @SerializedName("data")
    public final Map<String, Object> LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;

    public boolean LJ() {
        return false;
    }

    public void LJFF() {
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public BaseEntranceConfig() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseEntranceConfig(style=");
        sb.append(this.LIZ);
        sb.append(", dataMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseEntranceConfig LIZ() {
        boolean z;
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        String str2 = this.LIZ;
        if (Intrinsics.areEqual(str2, C2BottomTabEntranceStyle.DOUBLE_CARD.getConfigStyle())) {
            return new DoubleCardEntranceConfig(this.LIZ, this.LIZIZ);
        }
        if (Intrinsics.areEqual(str2, C2BottomTabEntranceStyle.DOUBLE_CARD_TEXT.getConfigStyle())) {
            return new DoubleCardTextEntranceConfig(this.LIZ, this.LIZIZ);
        }
        if (Intrinsics.areEqual(str2, C2BottomTabEntranceStyle.ICON_TEXT.getConfigStyle())) {
            return new IconTextEntranceConfig(this.LIZ, this.LIZIZ);
        }
        if (!Intrinsics.areEqual(str2, C2BottomTabEntranceStyle.ICON.getConfigStyle())) {
            return null;
        }
        return new IconEntranceConfig(this.LIZ, this.LIZIZ);
    }

    public void LJI(String str) {
        this.LIZJ = str;
    }

    public void LIZLLL(Function1<? super Boolean, Unit> isReady) {
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        isReady.invoke(Boolean.FALSE);
    }

    public final void LIZJ(Function1<? super Boolean, Unit> isReady) {
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        Boolean bool = this.LJFF;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            isReady.invoke(bool);
        } else {
            LIZLLL(new ALambdaS493S0200000_20(this, (BaseEntranceConfig) isReady, (Function1<? super Boolean, Unit>) 39));
        }
    }

    public BaseEntranceConfig(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 268));
    }
}
