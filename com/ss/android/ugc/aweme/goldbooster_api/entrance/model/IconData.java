package com.ss.android.ugc.aweme.goldbooster_api.entrance.model;

import X.C10734041p;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IconData implements IData {
    public final IconType LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final float LJFF;
    public final float LJI;
    public final String LJII;
    public final float LJIIIIZZ;
    public final Function1<C10734041p, Unit> LJIIIZ;

    public enum IconType {
        Url,
        ResId
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IData
    public final EntranceComponents LIZ() {
        return EntranceComponents.Icon;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconData[type = ");
        sb.append(this.LIZ);
        sb.append(", url = ");
        sb.append(this.LIZIZ);
        sb.append(", whiteStyleUrl = ");
        sb.append((String) null);
        sb.append(", resId = ");
        sb.append(this.LIZJ);
        sb.append(", showMakeMoney = ");
        sb.append(this.LIZLLL);
        sb.append(", content = ");
        sb.append(this.LJ);
        sb.append(", height = ");
        sb.append(this.LJFF);
        sb.append(", width = ");
        sb.append(this.LJI);
        sb.append(',');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("visibility = ");
        sb2.append(0);
        sb2.append(", uiType = ");
        sb2.append(this.LJII);
        sb2.append(", bottomMargin = ");
        sb2.append(this.LJIIIIZZ);
        sb2.append(", customIconAction = ");
        sb2.append(this.LJIIIZ);
        sb2.append(']');
        return StringBuilderCache.release(sb2);
    }

    public IconData(Function1<? super IconDataBuilder, Unit> function1) {
        IconDataBuilder iconDataBuilder = new IconDataBuilder();
        function1.invoke(iconDataBuilder);
        this.LIZ = iconDataBuilder.LIZ;
        this.LIZIZ = iconDataBuilder.LIZIZ;
        this.LIZJ = iconDataBuilder.LIZJ;
        this.LIZLLL = iconDataBuilder.LIZLLL;
        this.LJ = iconDataBuilder.LJ;
        this.LJFF = iconDataBuilder.LJFF;
        this.LJI = iconDataBuilder.LJI;
        this.LJII = iconDataBuilder.LJII;
        this.LJIIIIZZ = iconDataBuilder.LJIIIIZZ;
        this.LJIIIZ = iconDataBuilder.LJIIIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IconData)) {
            return false;
        }
        IconData iconData = (IconData) obj;
        if (this.LIZ != iconData.LIZ || !TextUtils.equals(this.LIZIZ, iconData.LIZIZ)) {
            return false;
        }
        iconData.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null) || this.LIZJ != iconData.LIZJ || this.LIZLLL != iconData.LIZLLL || !TextUtils.equals(this.LJ, iconData.LJ) || this.LJFF != iconData.LJFF || this.LJI != iconData.LJI || this.LJIIIIZZ != iconData.LJIIIIZZ) {
            return false;
        }
        iconData.getClass();
        if (!Intrinsics.areEqual(this.LJIIIZ, iconData.LJIIIZ)) {
            return false;
        }
        return true;
    }
}
