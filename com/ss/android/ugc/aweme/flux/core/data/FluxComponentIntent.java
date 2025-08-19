package com.ss.android.ugc.aweme.flux.core.data;

import X.C791450UuS;
import X.C791750Uuw;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class FluxComponentIntent implements IFluxIntent {

    public static final class VideoViewHolderDestroy extends FluxComponentIntent {
        public static final VideoViewHolderDestroy INSTANCE = new VideoViewHolderDestroy();
    }

    public static final class ViewHolderSelect extends FluxComponentIntent {
        public static final ViewHolderSelect INSTANCE = new ViewHolderSelect();
    }

    public static final class ViewHolderUnSelect extends FluxComponentIntent {
        public static final ViewHolderUnSelect INSTANCE = new ViewHolderUnSelect();
    }

    public static final class CleanMode extends FluxComponentIntent {
        public final CleanModeCommand cleanModeCommand;

        public final CleanModeCommand getCleanModeCommand() {
            return this.cleanModeCommand;
        }

        public CleanMode(CleanModeCommand cleanModeCommand) {
            Intrinsics.checkNotNullParameter(cleanModeCommand, "cleanModeCommand");
            this.cleanModeCommand = cleanModeCommand;
        }
    }

    public static final class DiggToDestroySomeComponents extends FluxComponentIntent {
        public final Set<String> set;

        public final Set<String> getSet() {
            return this.set;
        }

        public DiggToDestroySomeComponents(Set<String> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            this.set = set;
        }
    }

    public static final class ViewHolderBind extends FluxComponentIntent {
        public final C791450UuS params;

        public final C791450UuS getParams() {
            return this.params;
        }

        public ViewHolderBind(C791450UuS params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.params = params;
        }
    }

    public static final class ViewHolderInit extends FluxComponentIntent {
        public final C791750Uuw params;

        public final C791750Uuw getParams() {
            return this.params;
        }

        public ViewHolderInit(C791750Uuw params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.params = params;
        }
    }

    public static final class ViewHolderUnBind extends FluxComponentIntent {
        public final C791450UuS params;

        public final C791450UuS getParams() {
            return this.params;
        }

        public ViewHolderUnBind(C791450UuS params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.params = params;
        }
    }
}
