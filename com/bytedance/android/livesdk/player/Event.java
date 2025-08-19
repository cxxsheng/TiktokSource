package com.bytedance.android.livesdk.player;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class Event {

    public static final class Background extends Event {
        public static final Background INSTANCE = new Background();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Background";
        }
    }

    public static final class ChangeRenderView extends Event {
        public static final ChangeRenderView INSTANCE = new ChangeRenderView();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "ChangeRenderView";
        }
    }

    public static final class Foreground extends Event {
        public static final Foreground INSTANCE = new Foreground();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Foreground";
        }
    }

    public static final class Mute extends Event {
        public static final Mute INSTANCE = new Mute();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Mute";
        }
    }

    public static final class Pause extends Event {
        public static final Pause INSTANCE = new Pause();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Pause";
        }
    }

    public static abstract class Prepare extends Event {

        public static final class FirstFrame extends Prepare {
            public static final FirstFrame INSTANCE = new FirstFrame();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.FirstFrame";
            }
        }

        public static final class PlayerPrepared extends Prepare {
            public static final PlayerPrepared INSTANCE = new PlayerPrepared();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.PlayerPrepared";
            }
        }

        public static final class PrePrepare extends Prepare {
            public static final PrePrepare INSTANCE = new PrePrepare();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.PrePrepare";
            }
        }

        public static final class RenderViewBound extends Prepare {
            public static final RenderViewBound INSTANCE = new RenderViewBound();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.RenderViewBound";
            }
        }

        public static final class SurfaceReady extends Prepare {
            public static final SurfaceReady INSTANCE = new SurfaceReady();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.SurfaceReady";
            }
        }

        public static final class PreCreateSurface extends Prepare {
            public final Context activity;

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.PreCreateSurface";
            }

            public final Context getActivity() {
                return this.activity;
            }

            public PreCreateSurface(Context activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.activity = activity;
            }
        }

        public static final class Reset extends Prepare {
            public final String resolution;

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.Reset";
            }

            public final String getResolution() {
                return this.resolution;
            }

            public Reset() {
                this("");
            }

            public Reset(String resolution) {
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                this.resolution = resolution;
            }
        }
    }

    public static final class Release extends Event {
        public static final Release INSTANCE = new Release();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Release";
        }
    }

    public static final class Stop extends Event {
        public static final Stop INSTANCE = new Stop();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Stop";
        }
    }

    public static final class UnMute extends Event {
        public static final UnMute INSTANCE = new UnMute();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "UnMute";
        }
    }

    public abstract String getName();

    public static final class Start extends Event {
        public final boolean muted;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.muted)};
        }

        public final Start copy(boolean z) {
            return new Start(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Start) {
                return CheckNpe.checkEqual(((Start) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Event$Start:%s", getObjects());
        }

        public final boolean getMuted() {
            return this.muted;
        }

        public Start() {
            this(false);
        }

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start[muted:");
            sb.append(this.muted);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        public Start(boolean z) {
            this.muted = z;
        }
    }
}
