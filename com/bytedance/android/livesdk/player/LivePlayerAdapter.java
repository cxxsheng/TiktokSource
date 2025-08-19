package com.bytedance.android.livesdk.player;

import X.C434590GuE;
import X.C436960Gy3;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.liveplayer.AdaptiveGradingConfig;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LivePlayerAdapter {
    public static final LivePlayerAdapter LIZ = new LivePlayerAdapter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(18));

    public static void LJFF(VideoLiveManager videoLiveManager, boolean z) {
        if (videoLiveManager != null) {
            videoLiveManager.updateVideoStreamTransmissionStateIfPossible(z);
        }
    }

    public final void onTouchEvent(VideoLiveManager videoLiveManager, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (videoLiveManager != null) {
            videoLiveManager.onTouchEvent(event);
        }
    }

    public static int LIZIZ(VideoLiveManager videoLiveManager, int i) {
        long intOption;
        if (i != 1) {
            if (i == 226) {
                if (videoLiveManager != null) {
                    intOption = videoLiveManager.getIntOption(226, 0L);
                } else {
                    return 0;
                }
            } else {
                switch (i) {
                    case 135:
                        if (videoLiveManager != null) {
                            intOption = videoLiveManager.getIntOption(135, 0L);
                            break;
                        } else {
                            return 0;
                        }
                    case 136:
                        if (videoLiveManager != null) {
                            intOption = videoLiveManager.getIntOption(136, 0L);
                            break;
                        } else {
                            return 0;
                        }
                    case 137:
                        if (videoLiveManager != null) {
                            intOption = videoLiveManager.getIntOption(137, 0L);
                            break;
                        } else {
                            return 0;
                        }
                    default:
                        return -1;
                }
            }
        } else if (videoLiveManager != null) {
            intOption = videoLiveManager.getIntOption(107, 0L);
        } else {
            return 0;
        }
        return (int) intOption;
    }

    public static void LIZJ(VideoLiveManager videoLiveManager, C436960Gy3 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.LIZ) {
            if (videoLiveManager != null) {
                videoLiveManager.setIntOption(NitaOptAB.OPEN_ALL, 1);
                videoLiveManager.setIntOption(129, request.LJII);
                AdaptiveGradingConfig adaptiveGradingConfig = new AdaptiveGradingConfig();
                adaptiveGradingConfig.mBrightness = request.LIZIZ;
                adaptiveGradingConfig.mContrast = request.LIZJ;
                adaptiveGradingConfig.mSaturation = request.LIZLLL;
                adaptiveGradingConfig.mBrightnessThreshold = request.LJ;
                adaptiveGradingConfig.mContrastThreshold = request.LJFF;
                adaptiveGradingConfig.mSaturationThreshold = request.LJI;
                videoLiveManager.setObjectOption(128, adaptiveGradingConfig);
                videoLiveManager.setIntOption(130, 1000);
                return;
            }
            return;
        }
        if (videoLiveManager == null) {
            return;
        }
        videoLiveManager.setIntOption(NitaOptAB.OPEN_ALL, 0);
    }

    public static void LJ(VideoLiveManager videoLiveManager, int i, int i2) {
        if (i != 11) {
            if (i != 12) {
                if (i != 14) {
                    if (i != 15) {
                        if (i != 94) {
                            if (i != 117) {
                                if (i != 142) {
                                    if (i != 147) {
                                        if (i != 226) {
                                            if (i != 122) {
                                                if (i != 123) {
                                                    if (i != 133) {
                                                        if (i != 134) {
                                                            if (i != 154) {
                                                                if (i != 155) {
                                                                    if (i != 200) {
                                                                        if (i != 201) {
                                                                            if (i != 212) {
                                                                                if (i != 213) {
                                                                                    switch (i) {
                                                                                        case 2:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(101, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(69, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 4:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(104, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 5:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(102, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 6:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(103, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 7:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(105, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 8:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(106, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 9:
                                                                                            if (videoLiveManager != null) {
                                                                                                videoLiveManager.setIntOption(114, i2);
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                if (videoLiveManager == null) {
                                                                                    return;
                                                                                }
                                                                                videoLiveManager.setIntOption(215, i2);
                                                                                return;
                                                                            }
                                                                            if (videoLiveManager == null) {
                                                                                return;
                                                                            }
                                                                            videoLiveManager.setIntOption(213, i2);
                                                                            videoLiveManager.setIntOption(214, i2);
                                                                            return;
                                                                        }
                                                                        if (videoLiveManager == null) {
                                                                            return;
                                                                        }
                                                                        videoLiveManager.setIntOption(145, i2);
                                                                        return;
                                                                    }
                                                                    if (videoLiveManager == null) {
                                                                        return;
                                                                    }
                                                                    videoLiveManager.setIntOption(131, i2);
                                                                    return;
                                                                }
                                                                if (videoLiveManager == null) {
                                                                    return;
                                                                }
                                                                videoLiveManager.setIntOption(155, i2);
                                                                return;
                                                            }
                                                            if (videoLiveManager == null) {
                                                                return;
                                                            }
                                                            videoLiveManager.setIntOption(154, i2);
                                                            return;
                                                        }
                                                        if (videoLiveManager == null) {
                                                            return;
                                                        }
                                                        videoLiveManager.setIntOption(134, i2);
                                                        return;
                                                    }
                                                    if (videoLiveManager == null) {
                                                        return;
                                                    }
                                                    videoLiveManager.setIntOption(133, i2);
                                                    return;
                                                }
                                                if (videoLiveManager == null) {
                                                    return;
                                                }
                                                videoLiveManager.setIntOption(123, i2);
                                                return;
                                            }
                                            if (i2 != 1) {
                                                if (i2 != 2 || videoLiveManager == null) {
                                                    return;
                                                }
                                                videoLiveManager.setIntOption(122, 2);
                                                return;
                                            }
                                            if (videoLiveManager == null) {
                                                return;
                                            }
                                            videoLiveManager.setIntOption(122, 1);
                                            return;
                                        }
                                        if (videoLiveManager == null) {
                                            return;
                                        }
                                        videoLiveManager.setIntOption(226, i2);
                                        return;
                                    }
                                    if (videoLiveManager == null) {
                                        return;
                                    }
                                    videoLiveManager.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, i2);
                                    return;
                                }
                                if (videoLiveManager == null) {
                                    return;
                                }
                                videoLiveManager.setIntOption(142, i2);
                                return;
                            }
                            if (videoLiveManager == null) {
                                return;
                            }
                            videoLiveManager.setIntOption(117, i2);
                            return;
                        }
                        if (videoLiveManager == null) {
                            return;
                        }
                        videoLiveManager.setIntOption(94, i2);
                        return;
                    }
                    if (videoLiveManager == null) {
                        return;
                    }
                    videoLiveManager.setIntOption(BuildConfig.VERSION_CODE, i2);
                    return;
                }
                if (videoLiveManager == null) {
                    return;
                }
                videoLiveManager.setIntOption(119, i2);
                return;
            }
            if (videoLiveManager == null) {
                return;
            }
            videoLiveManager.setIntOption(110, i2);
            return;
        }
        if (videoLiveManager == null) {
            return;
        }
        videoLiveManager.setIntOption(113, i2);
    }

    public static void LIZ(VideoLiveManager videoLiveManager, boolean z, int i, String parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        if (z) {
            if (i >= 0) {
                EnumEntries<VideoLiveManager.LivePlayerAudioStereoPlaybackPosition> enumEntries = C434590GuE.LIZIZ;
                if (i < enumEntries.size() && videoLiveManager != null) {
                    videoLiveManager.enableAudioStereoPlayback(enumEntries.get(i), parameter);
                    return;
                }
                return;
            }
            return;
        }
        if (videoLiveManager == null) {
            return;
        }
        videoLiveManager.disableAudioStereoPlayback();
    }

    public static void LIZLLL(VideoLiveManager videoLiveManager, boolean z, int i, float f, int i2) {
        if (!z) {
            if (videoLiveManager != null) {
                videoLiveManager.disableAudioChannelExpand();
            }
        } else if (i >= 0) {
            EnumEntries<VideoLiveManager.LivePlayerAudioExpandPosition> enumEntries = C434590GuE.LIZ;
            if (i < enumEntries.size() && videoLiveManager != null) {
                videoLiveManager.enableAudioChannelExpand(enumEntries.get(i), f, i2);
            }
        }
    }
}
