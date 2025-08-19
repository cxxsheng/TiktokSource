package com.ss.android.ugc.aweme.player.sdk.psmv3.session;

import X.C20072813Zb;
import X.C20108113fI;
import X.InterfaceC20091613cd;
import X.InterfaceC20110413ff;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.xiaomi.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class PlaySessionV3 extends C20072813Zb {
    public Status LJIL;
    public final Lazy LJJ;
    public boolean LJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status INIT;
        public static final Status PAUSED;
        public static final Status PREPARED;
        public static final Status RELEASED;
        public static final Status RESET;
        public static final Status RESUME;
        public static final Status STOPPED;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("INIT", 0);
            INIT = status;
            Status status2 = new Status("PREPARED", 1);
            PREPARED = status2;
            Status status3 = new Status("RESUME", 2);
            RESUME = status3;
            Status status4 = new Status("PAUSED", 3);
            PAUSED = status4;
            Status status5 = new Status("STOPPED", 4);
            STOPPED = status5;
            Status status6 = new Status("RESET", 5);
            RESET = status6;
            Status status7 = new Status("RELEASED", 6);
            RELEASED = status7;
            Status[] statusArr = {status, status2, status3, status4, status5, status6, status7};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    @Override // X.C20072813Zb
    public final void LJIIJ() {
        super.LJIIJ();
        C20108113fI.LIZ("Session", new ALambdaS871S0100000_40(this, 232));
        this.LJIL = Status.PAUSED;
    }

    @Override // X.C20072813Zb
    public final void LJIILIIL() {
        LJIILJJIL(false);
        C20108113fI.LIZIZ("Session", LJJIII(BuildConfig.BUILD_TYPE));
        this.LJIL = Status.RELEASED;
    }

    @Override // X.C20072813Zb
    public final void LJIILLIIL() {
        super.LJIILLIIL();
        C20108113fI.LIZIZ("Session", LJJIII("reset"));
        this.LJIL = Status.RESET;
    }

    @Override // X.C20072813Zb
    public final void LJIIZILJ() {
        super.LJIIZILJ();
        C20108113fI.LIZ("Session", new ALambdaS871S0100000_40(this, 233));
        this.LJIL = Status.RESUME;
    }

    @Override // X.C20072813Zb
    public final void LJJI() {
        super.LJJI();
        C20108113fI.LIZ("Session", new ALambdaS871S0100000_40(this, 235));
        this.LJIL = Status.STOPPED;
    }

    @Override // X.C20072813Zb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Session (");
        sb.append((String) this.LJJ.getValue());
        sb.append(") | ");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key=");
        sb3.append(this.LIZ);
        sb3.append(" ; status (");
        sb3.append(this.LJIL);
        sb3.append(')');
        sb2.append(StringBuilderCache.release(sb3));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.C20072813Zb
    public final void LJIJ(String str) {
        super.LJIJ(str);
        C20108113fI.LIZ("Session", new ALambdaS871S0100000_40(this, 234));
        this.LJIL = Status.RESUME;
    }

    public final String LJJIII(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append((String) this.LJJ.getValue());
        sb.append(" -> #");
        sb.append(str);
        sb.append("#!!! | key=");
        sb.append(this.LIZ);
        sb.append(" ; status (");
        sb.append(this.LJIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C20072813Zb
    public final void LJIIL(PrepareData prepareData) {
        boolean z;
        String str;
        super.LJIIL(prepareData);
        boolean z2 = true;
        if (prepareData != null && prepareData.LJIJ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare ");
        if (z) {
            str = "(prerender)";
        } else {
            str = "";
        }
        sb.append(str);
        C20108113fI.LIZIZ("Session", LJJIII(StringBuilderCache.release(sb)));
        if (!z) {
            C20108113fI.LIZIZ("Session", "--------------------------");
        }
        this.LJIL = Status.PREPARED;
        if (prepareData == null || !prepareData.LJIIJJI) {
            z2 = false;
        }
        this.LJJI = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaySessionV3(PlayerConfig.Type playerType, InterfaceC20110413ff playThread, PrepareData prepareData, InterfaceC20091613cd sessionCallback, IPlayInfoCallback iPlayInfoCallback) {
        super(playerType, playThread, prepareData, sessionCallback, iPlayInfoCallback);
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        Intrinsics.checkNotNullParameter(playThread, "playThread");
        Intrinsics.checkNotNullParameter(sessionCallback, "sessionCallback");
        this.LJIL = Status.INIT;
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 231));
    }
}
