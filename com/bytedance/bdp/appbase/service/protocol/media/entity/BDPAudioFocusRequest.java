package com.bytedance.bdp.appbase.service.protocol.media.entity;

import X.C1795980wjB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BDPAudioFocusRequest {
    public static final Companion Companion = new Companion();
    public final FocusType LIZ;
    public final Usage LIZIZ;
    public final ShareMode LIZJ;
    public final OnAudioFocusChangedListener LIZLLL;

    public interface OnAudioFocusChangedListener {
        void onAudioFocusChanged(String str);
    }

    public enum Result {
        FOCUS_REQUEST_FAILED,
        FOCUS_REQUEST_GRANTED,
        FOCUS_REQUEST_DELAYED
    }

    public enum Usage {
        USAGE_MEDIA,
        USAGE_ALARM
    }

    public enum FocusType {
        GAIN("gain"),
        GAIN_TRANSIENT("gain_transient"),
        GAIN_TRANSIENT_MAY_DUCK("gain_transient_may_duck"),
        GAIN_TRANSIENT_EXCLUSIVE("gain_transient_exclusive"),
        LOSS("loss"),
        LOSS_TRANSIENT("loss_transient"),
        FOCUS_LOSS_TRANSIENT_CAN_DUCK("focus_loss_transient_can_duck"),
        FOCUS_NONE("focus_none");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        FocusType(String str) {
            this.value = str;
        }
    }

    public enum ShareMode {
        SHARE("share"),
        SELF_ONLY("self_only"),
        DEFAULT("default");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ShareMode(String str) {
            this.value = str;
        }
    }

    public final OnAudioFocusChangedListener getListener() {
        return this.LIZLLL;
    }

    public final FocusType getRequestFocusType() {
        return this.LIZ;
    }

    public final ShareMode getShareMode() {
        return this.LIZJ;
    }

    public final Usage getUsage() {
        return this.LIZIZ;
    }

    public static final class Companion {
        public final int convertToSystemUsage(Usage usage) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            if (usage == Usage.USAGE_MEDIA) {
                return 3;
            }
            return 4;
        }

        public final FocusType convertToFocusTypeByValue(String str) {
            for (FocusType focusType : FocusType.values()) {
                if (Intrinsics.areEqual(focusType.getValue(), str)) {
                    return focusType;
                }
            }
            return null;
        }

        public final Result convertToRequestResult(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return Result.FOCUS_REQUEST_FAILED;
                    }
                    return Result.FOCUS_REQUEST_DELAYED;
                }
                return Result.FOCUS_REQUEST_GRANTED;
            }
            return Result.FOCUS_REQUEST_FAILED;
        }

        public final ShareMode convertToShareMode(String str) {
            if (Intrinsics.areEqual(str, "share")) {
                return ShareMode.SHARE;
            }
            if (Intrinsics.areEqual(str, "self_only")) {
                return ShareMode.SELF_ONLY;
            }
            return ShareMode.DEFAULT;
        }

        public final int convertToSystemGainType(FocusType focusState) {
            Intrinsics.checkNotNullParameter(focusState, "focusState");
            int i = C1795980wjB.LIZ[focusState.ordinal()];
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    int i3 = 3;
                    if (i != 3) {
                        i3 = 4;
                        if (i != 4) {
                        }
                    }
                    return i3;
                }
            }
            return i2;
        }

        public final FocusType convertToFocusType(int i) {
            if (i != -3) {
                if (i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        return FocusType.FOCUS_NONE;
                                    }
                                    return FocusType.GAIN_TRANSIENT_EXCLUSIVE;
                                }
                                return FocusType.GAIN_TRANSIENT_MAY_DUCK;
                            }
                            return FocusType.GAIN_TRANSIENT;
                        }
                        return FocusType.GAIN;
                    }
                    return FocusType.LOSS;
                }
                return FocusType.LOSS_TRANSIENT;
            }
            return FocusType.FOCUS_LOSS_TRANSIENT_CAN_DUCK;
        }

        public final Integer convertToFocusState(FocusType focusType) {
            if (focusType == null) {
                return null;
            }
            switch (C1795980wjB.LIZ[focusType.ordinal()]) {
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return -1;
                case 6:
                    return -2;
                case 7:
                    return -3;
                default:
                    return null;
            }
        }
    }

    public BDPAudioFocusRequest(FocusType requestFocusType, Usage usage, ShareMode shareMode, OnAudioFocusChangedListener listener) {
        Intrinsics.checkNotNullParameter(requestFocusType, "requestFocusType");
        Intrinsics.checkNotNullParameter(usage, "usage");
        Intrinsics.checkNotNullParameter(shareMode, "shareMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = requestFocusType;
        this.LIZIZ = usage;
        this.LIZJ = shareMode;
        this.LIZLLL = listener;
    }
}
