package com.ss.android.ugc.aweme.plugin.xground.player.api;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CloudGameInfo {
    public static final Companion LJIJJ = new Companion(0);
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public String LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;

    public final String getExpectCore() {
        return this.LJIIJ;
    }

    public final String getId() {
        return this.LIZ;
    }

    public final boolean isBoe() {
        return this.LIZJ;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final JSONObject LIZIZ() {
        return (JSONObject) this.LIZLLL.getValue();
    }

    public final String getAwemeAuthorUid() {
        Object value = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getAwemeGroupId() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getBrandChannel() {
        Object value = this.LJIJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getButtonPattern() {
        return (String) this.LJIILLIIL.getValue();
    }

    public final String getEnterFrom() {
        return (String) this.LJIIIZ.getValue();
    }

    public final Map<String, String> getExtraMap() {
        return (Map) this.LJ.getValue();
    }

    public final String getGameDescription() {
        Object value = this.LJIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getGameIconUrl() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getGameName() {
        Object value = this.LJIILJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getGameOpsImageUrl() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final int getLeastAppVersion() {
        return ((Number) this.LJIILL.getValue()).intValue();
    }

    public final String getTopicId() {
        return (String) this.LJIIZILJ.getValue();
    }

    public final boolean isFromMiniFeedApk() {
        Companion companion = LJIJJ;
        String enterFrom = getEnterFrom();
        companion.getClass();
        return Intrinsics.areEqual(enterFrom, "miniapk_feed");
    }

    public final boolean isLandScape() {
        return ((Boolean) this.LJI.getValue()).booleanValue();
    }

    public final boolean isFromReserveMiniApk() {
        Companion companion = LJIJJ;
        Object value = this.LJIIJJI.getValue();
        companion.getClass();
        return Intrinsics.areEqual(value, "reserve_miniapk_feed");
    }

    public CloudGameInfo(String id, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = str;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 494));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 495));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 496));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 557));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 551));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 550));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 553));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 558));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 560));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 555));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 556));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 497));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 552));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 559));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 554));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 493));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloudGameInfo(String id, String str, boolean z) {
        this(id, str);
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZJ = z;
    }

    public static JSONObject LIZ(CloudGameInfo cloudGameInfo, String str, int i) throws JSONException {
        if ((i & 1) != 0) {
            str = null;
        }
        cloudGameInfo.getClass();
        JSONObject jSONObject = new JSONObject(cloudGameInfo.LIZIZ);
        if (str == null) {
            str = cloudGameInfo.getEnterFrom();
        }
        jSONObject.put("enter_from", str);
        jSONObject.put("video_enter_from", cloudGameInfo.LJIIL.getValue());
        return jSONObject;
    }
}
