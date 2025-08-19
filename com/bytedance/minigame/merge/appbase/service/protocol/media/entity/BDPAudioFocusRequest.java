package com.bytedance.minigame.merge.appbase.service.protocol.media.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BDPAudioFocusRequest {
    public static final Companion Companion = new Companion();
    public final OnAudioFocusChangedListener listener;
    public final FocusType requestFocusType;
    public final ShareMode shareMode;
    public final Usage usage;

    public enum FocusType {
        GAIN,
        GAIN_TRANSIENT,
        GAIN_TRANSIENT_MAY_DUCK,
        GAIN_TRANSIENT_EXCLUSIVE,
        LOSS,
        LOSS_TRANSIENT,
        FOCUS_LOSS_TRANSIENT_CAN_DUCK,
        FOCUS_NONE
    }

    public interface OnAudioFocusChangedListener {
        void onAudioFocusChanged(FocusType focusType);
    }

    public enum Result {
        FOCUS_REQUEST_FAILED,
        FOCUS_REQUEST_GRANTED,
        FOCUS_REQUEST_DELAYED
    }

    public enum ShareMode {
        SHARE,
        SELF_ONLY
    }

    public enum Usage {
        USAGE_MEDIA,
        USAGE_ALARM
    }

    public final OnAudioFocusChangedListener getListener() {
        return this.listener;
    }

    public final FocusType getRequestFocusType() {
        return this.requestFocusType;
    }

    public final ShareMode getShareMode() {
        return this.shareMode;
    }

    public final Usage getUsage() {
        return this.usage;
    }

    public static final class Companion {

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FocusType.values().length];
                try {
                    iArr[FocusType.GAIN.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.med.ent1.BDPAudioFocusRequest$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[FocusType.GAIN_TRANSIENT.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.se.pro12.med.ent1.BDPAudioFocusRequest$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[FocusType.GAIN_TRANSIENT_MAY_DUCK.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.se.pro12.med.ent1.BDPAudioFocusRequest$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[FocusType.GAIN_TRANSIENT_EXCLUSIVE.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.se.pro12.med.ent1.BDPAudioFocusRequest$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final int convertToSystemUsage(Usage usage) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            if (usage == Usage.USAGE_MEDIA) {
                return 3;
            }
            return 4;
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

        public final int convertToSystemGainType(FocusType focusState) {
            Intrinsics.checkNotNullParameter(focusState, "focusState");
            int i = WhenMappings.$EnumSwitchMapping$0[focusState.ordinal()];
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
    }

    public BDPAudioFocusRequest(FocusType requestFocusType, Usage usage, ShareMode shareMode, OnAudioFocusChangedListener listener) {
        Intrinsics.checkNotNullParameter(requestFocusType, "requestFocusType");
        Intrinsics.checkNotNullParameter(usage, "usage");
        Intrinsics.checkNotNullParameter(shareMode, "shareMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.requestFocusType = requestFocusType;
        this.usage = usage;
        this.shareMode = shareMode;
        this.listener = listener;
    }
}
