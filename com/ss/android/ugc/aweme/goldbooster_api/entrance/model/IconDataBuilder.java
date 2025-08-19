package com.ss.android.ugc.aweme.goldbooster_api.entrance.model;

import X.C10734041p;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes19.dex */
public final class IconDataBuilder {
    public int LIZJ;
    public boolean LIZLLL;
    public float LJFF;
    public float LJI;
    public IconData.IconType LIZ = IconData.IconType.ResId;
    public String LIZIZ = "";
    public String LJ = "";
    public String LJII = "custom";
    public float LJIIIIZZ = 5.0f;
    public Function1<? super C10734041p, Unit> LJIIIZ = AFLambdaS353S0000000_1.get$arr$(299);

    public final void setHeight(float f) {
        this.LJFF = f;
    }

    public final void setType(IconData.IconType iconType) {
        this.LIZ = iconType;
    }

    public final void setUrl(String str) {
        this.LIZIZ = str;
    }

    public final void setWidth(float f) {
        this.LJI = f;
    }
}
