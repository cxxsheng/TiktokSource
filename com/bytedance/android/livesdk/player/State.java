package com.bytedance.android.livesdk.player;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public abstract class State {

    public static final class Paused extends State {
        public static final Paused INSTANCE = new Paused();

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Paused";
        }
    }

    public static final class Released extends State {
        public static final Released INSTANCE = new Released();

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Released";
        }
    }

    public static final class Stopped extends State {
        public static final Stopped INSTANCE = new Stopped();

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Stopped";
        }
    }

    public abstract String getName();

    public static final class Background extends State {
        public final boolean muted;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.muted)};
        }

        public final Background copy(boolean z) {
            return new Background(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Background) {
                return CheckNpe.checkEqual(((Background) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("State$Background:%s", getObjects());
        }

        public final boolean getMuted() {
            return this.muted;
        }

        public Background() {
            this(false);
        }

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Background[muted:");
            sb.append(this.muted);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        public Background(boolean z) {
            this.muted = z;
        }
    }

    public static final class Playing extends State {
        public final boolean muted;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.muted)};
        }

        public final Playing copy(boolean z) {
            return new Playing(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Playing) {
                return CheckNpe.checkEqual(((Playing) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("State$Playing:%s", getObjects());
        }

        public final boolean getMuted() {
            return this.muted;
        }

        public Playing() {
            this(false);
        }

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Playing[muted:");
            sb.append(this.muted);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        public Playing(boolean z) {
            this.muted = z;
        }
    }

    public static final class Preparing extends State {
        public final boolean firstFrame;
        public final boolean playerPrepared;
        public final boolean renderViewBound;
        public final boolean surfaceReady;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.renderViewBound), Boolean.valueOf(this.surfaceReady), Boolean.valueOf(this.playerPrepared), Boolean.valueOf(this.firstFrame)};
        }

        public final Preparing copy(boolean z, boolean z2, boolean z3, boolean z4) {
            return new Preparing(z, z2, z3, z4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Preparing) {
                return CheckNpe.checkEqual(((Preparing) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("State$Preparing:%s,%s,%s,%s", getObjects());
        }

        public final boolean getFirstFrame() {
            return this.firstFrame;
        }

        public final boolean getPlayerPrepared() {
            return this.playerPrepared;
        }

        public final boolean getRenderViewBound() {
            return this.renderViewBound;
        }

        public final boolean getSurfaceReady() {
            return this.surfaceReady;
        }

        public Preparing() {
            this(false, false, false, false);
        }

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Prepare[renderViewBound:");
            sb.append(this.renderViewBound);
            sb.append(", surfaceReady:");
            sb.append(this.surfaceReady);
            sb.append(", playerPrepared:");
            sb.append(this.playerPrepared);
            sb.append(", firstFrame:");
            sb.append(this.firstFrame);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        public Preparing(boolean z, boolean z2, boolean z3, boolean z4) {
            this.renderViewBound = z;
            this.surfaceReady = z2;
            this.playerPrepared = z3;
            this.firstFrame = z4;
        }
    }
}
