package com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser;

import X.C00FX;
import X.C13NO;
import X.C13OU;
import X.C433101fa;
import Y.AComparatorS90S0000000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.experiment.VideoViewWidthParserExp;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class VideoWidthParser implements C13OU {
    public static final VideoWidthParser LIZ = new VideoWidthParser();
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LJ = new ConcurrentHashMap<>();

    @Override // X.C13OU
    public final String key() {
        return "video_width_nearest";
    }

    @Override // X.C13OU
    public final String parseAndNormalize(String str) {
        SimVideoUrlModel simVideoUrlModel;
        if (!((Boolean) VideoViewWidthParserExp.LIZ.getValue()).booleanValue()) {
            return "";
        }
        try {
            Session sessionLJFF = SessionManager.LJJIIZ.LJFF(str);
            if (sessionLJFF != null) {
                simVideoUrlModel = sessionLJFF.urlModel;
            } else {
                simVideoUrlModel = null;
            }
            Integer numLIZIZ = LIZIZ(simVideoUrlModel, C433101fa.LIZ.getAwemeById(str));
            if (numLIZIZ == null) {
                return "";
            }
            return String.valueOf(numLIZIZ.intValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim2.pic.por.par.vid151", "paandnor1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public static Integer LIZIZ(SimVideoUrlModel simVideoUrlModel, Aweme aweme) {
        Video video;
        Collection bitRate;
        int width;
        double width2;
        int height;
        boolean z;
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        boolean z2;
        ConcurrentHashMap<String, Integer> concurrentHashMap2;
        String subTag = null;
        if (simVideoUrlModel != null) {
            if (simVideoUrlModel.hasDashBitrateAndSelectAsMp4()) {
                bitRate = simVideoUrlModel.getDashBitRate();
            } else {
                bitRate = simVideoUrlModel.getBitRate();
            }
        } else {
            if (aweme != null && aweme.getVideo() != null && (video = aweme.getVideo()) != null) {
                if (video.hasDashBitrate() && PlayerSettingCenter.enableDashNewBitrateSelectAsMp4(video.getDuration())) {
                    bitRate = video.getRawBitRate();
                } else {
                    bitRate = video.getBitRate();
                }
            }
            return null;
        }
        if (bitRate != null) {
            C13NO[] c13noArr = (C13NO[]) bitRate.toArray(new C13NO[0]);
            if (simVideoUrlModel != null) {
                width2 = simVideoUrlModel.getWidth();
                height = simVideoUrlModel.getHeight();
            } else {
                if (aweme != null && aweme.getVideo() != null) {
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        width = video2.getWidth();
                    } else {
                        width = 0;
                    }
                    width2 = width;
                    Video video3 = aweme.getVideo();
                    if (video3 != null) {
                        height = video3.getHeight();
                    } else {
                        height = 1;
                    }
                }
                return null;
            }
            double d = width2 / height;
            if (ScreenUtils.LIZ(ApplicationHolder.getApplication()) > ScreenUtils.getScreenHeight(ApplicationHolder.getApplication()) && C00FX.LIZ) {
                if (simVideoUrlModel != null) {
                    subTag = simVideoUrlModel.getSubTag();
                }
                if (d < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int screenHeight = ScreenUtils.getScreenHeight(ApplicationHolder.getApplication());
                if (subTag != null && subTag.length() != 0) {
                    if (z2) {
                        concurrentHashMap2 = LIZLLL;
                    } else {
                        concurrentHashMap2 = LJ;
                    }
                    Integer num = concurrentHashMap2.get(subTag);
                    if (num != null) {
                        screenHeight = num.intValue();
                    }
                }
                return LIZJ(screenHeight, c13noArr, AFLambdaS398S0000000_40.get$arr$(129));
            }
            if (simVideoUrlModel != null) {
                subTag = simVideoUrlModel.getSubTag();
            }
            if (d < 1.0d) {
                z = true;
            } else {
                z = false;
            }
            int iLIZ = ScreenUtils.LIZ(ApplicationHolder.getApplication());
            if (subTag != null && subTag.length() != 0) {
                if (z) {
                    concurrentHashMap = LIZIZ;
                } else {
                    concurrentHashMap = LIZJ;
                }
                Integer num2 = concurrentHashMap.get(subTag);
                if (num2 != null) {
                    iLIZ = num2.intValue();
                }
            }
            return LIZJ(iLIZ, c13noArr, AFLambdaS398S0000000_40.get$arr$(130));
        }
        return null;
    }

    public static Integer LIZJ(int i, C13NO[] c13noArr, Function1 function1) {
        int iAbs;
        int iAbs2;
        Object obj = null;
        C13NO c13no = null;
        for (C13NO c13no2 : c13noArr) {
            if (c13no == null || (iAbs = Math.abs(((Number) function1.invoke(c13no2)).intValue() - i)) < (iAbs2 = Math.abs(((Number) function1.invoke(c13no)).intValue() - i)) || (iAbs == iAbs2 && c13no2.getBitRate() < c13no.getBitRate())) {
                c13no = c13no2;
            }
        }
        if (c13no == null) {
            return null;
        }
        Lazy lazy = VideoViewWidthParserExp.LIZIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            return Integer.valueOf(c13no.getQualityType());
        }
        if (((Number) lazy.getValue()).intValue() != 2) {
            return null;
        }
        Iterator it = ArraysKt___ArraysKt.sortedWith(c13noArr, new AComparatorS90S0000000_40(10)).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C13NO) next).getBitRate() < c13no.getBitRate()) {
                obj = next;
                break;
            }
        }
        C13NO c13no3 = (C13NO) obj;
        if (c13no3 != null) {
            return Integer.valueOf(c13no3.getQualityType());
        }
        return Integer.valueOf(c13no.getQualityType());
    }

    public static void LIZ(int i, int i2, Boolean bool, String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (bool == null) {
            LIZJ.put(subTag, Integer.valueOf(i));
            LIZIZ.put(subTag, Integer.valueOf(i));
            LJ.put(subTag, Integer.valueOf(i2));
            LIZLLL.put(subTag, Integer.valueOf(i2));
            return;
        }
        if (bool.booleanValue()) {
            LIZJ.put(subTag, Integer.valueOf(i));
            LJ.put(subTag, Integer.valueOf(i2));
            return;
        }
        LIZIZ.put(subTag, Integer.valueOf(i));
        LIZLLL.put(subTag, Integer.valueOf(i2));
    }
}
