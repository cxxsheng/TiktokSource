package com.ss.android.ugc.aweme.invite.model;

import X.InterfaceC1245004nF;
import android.os.Bundle;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FamiliarInviteShareConfig {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public FamiliarInviteShareScene LIZLLL;
    public String LJ;
    public final String LJFF;
    public final Lazy LJI;
    public final List<InterfaceC1245004nF> LJII;

    public final String LIZ() {
        return LIZIZ().getString("enter_from", "");
    }

    public final Bundle LIZIZ() {
        return (Bundle) this.LJI.getValue();
    }

    public final String LIZJ() {
        return LIZIZ().getString("function_type", "");
    }

    public FamiliarInviteShareConfig() {
        String str = String.format("抖音码分享", Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.LJFF = str;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.LJII = new ArrayList();
    }
}
