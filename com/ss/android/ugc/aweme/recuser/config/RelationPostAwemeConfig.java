package com.ss.android.ugc.aweme.recuser.config;

import X.C105P;
import X.C19323010bx;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationPostAwemeConfig extends C105P {
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C19323010bx LJ;
    public final Function3<User, Integer, Integer, Unit> LJFF;
    public final Function1<Bundle, Unit> LJI;
    public final boolean LJII;

    public RelationPostAwemeConfig() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RelationPostAwemeConfig) {
            return CheckNpe.checkEqual(((RelationPostAwemeConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationPostAwemeConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public RelationPostAwemeConfig(boolean z, String scene, C19323010bx uiConfig, Function3 mobClickCover, Function1 routeParamAppender, int i) {
        uiConfig = (i & 4) != 0 ? new C19323010bx(0, 0, 63) : uiConfig;
        mobClickCover = (i & 8) != 0 ? (AnonymousClass1) new Function3<User, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.recuser.config.RelationPostAwemeConfig.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(User user, Integer num, Integer num2) {
                num.intValue();
                num2.intValue();
                Intrinsics.checkNotNullParameter(user, "<unused var>");
                return Unit.INSTANCE;
            }
        } : mobClickCover;
        routeParamAppender = (i & 16) != 0 ? AFLambdaS365S0000000_12.get$arr$(621) : routeParamAppender;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(mobClickCover, "mobClickCover");
        Intrinsics.checkNotNullParameter(routeParamAppender, "routeParamAppender");
        this.LIZJ = z;
        this.LIZLLL = scene;
        this.LJ = uiConfig;
        this.LJFF = mobClickCover;
        this.LJI = routeParamAppender;
        this.LJII = false;
    }
}
