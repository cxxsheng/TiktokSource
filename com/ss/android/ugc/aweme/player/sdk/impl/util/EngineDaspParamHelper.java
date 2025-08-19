package com.ss.android.ugc.aweme.player.sdk.impl.util;

import X.C0INL;
import X.C13XJ;
import X.C20049813Qf;
import X.C20049913Qg;
import X.InterfaceC20049613Qd;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.playerkit.dasp.DaspGlobalPlaySignal;
import com.ss.android.ugc.playerkit.dasp.DaspMLFeatureCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.model.meta.VideoTagInfo;
import com.ss.android.ugc.playerkit.model.meta.VolumeInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class EngineDaspParamHelper extends C20049813Qf {
    public static int c = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineDaspParamHelper(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
    }

    public final void LJFF(DaspSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.updateDaspSignal(signal);
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> headers) throws JSONException, NumberFormatException {
        String str;
        MetaInfo metaInfo;
        Surface surface;
        SurfaceHolder surfaceHolder;
        Rect surfaceFrame;
        boolean z;
        Integer numValueOf;
        Boolean bool;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        JSONObject jSONObject;
        float targetLoudness;
        Float f;
        ConcurrentHashMap<String, Object> concurrentHashMapLIZ;
        Boolean bool2;
        Boolean bool3;
        Integer num;
        Integer num2;
        Long l;
        Integer num3;
        Integer num4;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num5;
        Integer num6;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Object obj = headers.get("prepare_only");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LJFF(new DaspSignal("is_prepare_only", zBooleanValue));
        Object obj2 = headers.get("prerender_type");
        if ((obj2 instanceof Integer) && (num6 = (Integer) obj2) != null) {
            int iIntValue = num6.intValue();
            if (zBooleanValue) {
                LJFF(new DaspSignal("prework_trigger", iIntValue));
            }
        }
        Object obj3 = headers.get("codec_type");
        if ((obj3 instanceof Integer) && (num5 = (Integer) obj3) != null) {
            LJFF(new DaspSignal("video_codec_type", num5.intValue()));
        }
        Object obj4 = headers.get("sub_tag");
        if ((obj4 instanceof String) && (str5 = (String) obj4) != null) {
            LJFF(new DaspSignal("dy_play_subtag", str5));
        }
        Object obj5 = headers.get("tag");
        if ((obj5 instanceof String) && (str4 = (String) obj5) != null) {
            LJFF(new DaspSignal("dy_play_tag", str4));
        }
        Object obj6 = headers.get("media_format");
        if ((obj6 instanceof String) && (str3 = (String) obj6) != null) {
            LJFF(new DaspSignal("media_format", str3));
        }
        Object obj7 = headers.get("gear_name");
        if ((obj7 instanceof String) && (str2 = (String) obj7) != null) {
            LJFF(new DaspSignal("is_video_origin_source", StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "origin", false, 2, (Object) null)));
            LJFF(new DaspSignal("video_gear_name", str2));
        } else {
            new ALambdaS871S0100000_40(this, 216);
        }
        Object obj8 = headers.get("quality_type");
        if ((obj8 instanceof Integer) && (num4 = (Integer) obj8) != null) {
            LJFF(new DaspSignal("video_quality", num4.intValue()));
        }
        Object obj9 = headers.get("quality_type_dash");
        if ((obj9 instanceof Integer) && (num3 = (Integer) obj9) != null) {
            LJFF(new DaspSignal("video_quality_dash", num3.intValue()));
        }
        Object obj10 = headers.get("transcode_fps");
        if ((obj10 instanceof Long) && (l = (Long) obj10) != null) {
            LJFF(new DaspSignal("video_fps", Long.valueOf(l.longValue())));
        }
        Object obj11 = headers.get("bitrate");
        if ((obj11 instanceof Integer) && (num2 = (Integer) obj11) != null) {
            LJFF(new DaspSignal("media_bitrate", num2.intValue()));
        }
        Object obj12 = headers.get("bitrate_dash");
        if ((obj12 instanceof Integer) && (num = (Integer) obj12) != null) {
            LJFF(new DaspSignal("media_bitrate_dash", num.intValue()));
        }
        Object obj13 = headers.get("hdr");
        if ((obj13 instanceof Boolean) && (bool3 = (Boolean) obj13) != null) {
            LJFF(new DaspSignal("hdr_video", bool3.booleanValue()));
        }
        Object obj14 = headers.get("hdr_dash");
        if ((obj14 instanceof Boolean) && (bool2 = (Boolean) obj14) != null) {
            LJFF(new DaspSignal("hdr_video_dash", bool2.booleanValue()));
        }
        Object obj15 = headers.get("group_id");
        if ((obj15 instanceof String) && (str = (String) obj15) != null) {
            C0INL c0inl = DaspMLFeatureCenter.LIZ;
            C0INL c0inl2 = DaspMLFeatureCenter.LIZ;
            if (c0inl2 != null) {
                concurrentHashMapLIZ = c0inl2.LIZ(str);
            } else {
                concurrentHashMapLIZ = null;
            }
            if (concurrentHashMapLIZ != null) {
                for (Map.Entry<String, Object> entry : concurrentHashMapLIZ.entrySet()) {
                    Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                    Map.Entry<String, Object> entry2 = entry;
                    if (Intrinsics.areEqual("audio_quality_sensitivity_v1", entry2.getKey())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mlfc_");
                        sb.append(entry2.getKey());
                        String strRelease = StringBuilderCache.release(sb);
                        Object doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(entry2.getValue()));
                        if (doubleOrNull == null) {
                            doubleOrNull = "illegal";
                        }
                        LJFF(new DaspSignal(strRelease, doubleOrNull));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mlfc_");
                        sb2.append(entry2.getKey());
                        LJFF(new DaspSignal(StringBuilderCache.release(sb2), entry2.getValue()));
                    }
                }
            }
            Lazy lazy = DaspGlobalPlaySignal.LIZ;
            HashMap map = (HashMap) DaspGlobalPlaySignal.LIZ().get(str);
            DaspGlobalPlaySignal.LIZ().remove(str);
            if (map != null) {
                for (Object obj16 : map.entrySet()) {
                    Intrinsics.checkNotNullExpressionValue(obj16, "next(...)");
                    Map.Entry entry3 = (Map.Entry) obj16;
                    Object key = entry3.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    LJFF(new DaspSignal((String) key, entry3.getValue()));
                }
            }
        } else {
            str = null;
        }
        if (!PlayerSettingCenter.getColdBootVolumeBalanceOpt().booleanValue()) {
            Object obj17 = headers.get("volume_loud_target");
            if ((obj17 instanceof Float) && (f = (Float) obj17) != null) {
                targetLoudness = f.floatValue();
            } else {
                targetLoudness = 0.0f;
            }
            ISmartVolumeService iSmartVolumeService = ISmartVolumeService.CC.get();
            if (iSmartVolumeService != null && !TextUtils.isEmpty(str)) {
                targetLoudness = iSmartVolumeService.getTargetLoudness(str, "");
            }
            LJFF(new DaspSignal("volume_loudness_target", targetLoudness));
        }
        JSONObject jSONObject2 = new JSONObject();
        Object obj18 = headers.get("meta_info");
        if (obj18 instanceof MetaInfo) {
            metaInfo = (MetaInfo) obj18;
        } else {
            metaInfo = null;
        }
        if (metaInfo != null) {
            VolumeInfo volumeInfo = metaInfo.getVolumeInfo();
            if (volumeInfo != null) {
                LJFF(new DaspSignal("volume_loudness", volumeInfo.getLoudness()));
                LJFF(new DaspSignal("volume_loudness_peak", volumeInfo.getPeak()));
                LJFF(new DaspSignal("volume_loudness_range", volumeInfo.getLoudnessRange()));
                LJFF(new DaspSignal("volume_loudness_range_start", volumeInfo.getLoudnessRangeStart()));
                LJFF(new DaspSignal("volume_loudness_range_end", volumeInfo.getLoudnessRangeEnd()));
                LJFF(new DaspSignal("volume_loudness_max_mom", volumeInfo.getMaximumMomentaryLoudness()));
                LJFF(new DaspSignal("volume_loudness_max_short", volumeInfo.getMaximumShortTermLoudness()));
                LJFF(new DaspSignal("volume_loudness_version", volumeInfo.getVersion()));
                try {
                    jSONObject2.put("volume_loudness", Float.valueOf(volumeInfo.getLoudness()));
                    if (!TextUtils.isEmpty(volumeInfo.getVolumeInfoJson())) {
                        jSONObject = new JSONObject(volumeInfo.getVolumeInfoJson());
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject != null && jSONObject.has("Loudness")) {
                        LJFF(new DaspSignal("volume_info_loudness", Double.valueOf(jSONObject.optDouble("Loudness"))));
                        jSONObject2.put("volume_info_loudness", jSONObject.optDouble("Loudness"));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.EngineDaspParamHelper", "opre2bepl", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            VideoTagInfo videoTagInfo = metaInfo.getVideoTagInfo();
            if (videoTagInfo != null) {
                String strVideoTagV2Level1 = videoTagInfo.VideoTagV2Level1();
                Intrinsics.checkNotNullExpressionValue(strVideoTagV2Level1, "VideoTagV2Level1(...)");
                LJFF(new DaspSignal("v_tag_l1", strVideoTagV2Level1));
                String strVideoTagV2Level2 = videoTagInfo.VideoTagV2Level2();
                Intrinsics.checkNotNullExpressionValue(strVideoTagV2Level2, "VideoTagV2Level2(...)");
                LJFF(new DaspSignal("v_tag_l2", strVideoTagV2Level2));
                try {
                    Integer numValueOf2 = Integer.valueOf(videoTagInfo.VideoTagV2Level1());
                    Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                    jSONObject2.put("v_tag_l1", numValueOf2.intValue());
                    Integer numValueOf3 = Integer.valueOf(videoTagInfo.VideoTagV2Level2());
                    Intrinsics.checkNotNullExpressionValue(numValueOf3, "valueOf(...)");
                    jSONObject2.put("v_tag_l2", numValueOf3.intValue());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.sd.im.uti.EngineDaspParamHelper", "opre2bepl", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", headers);
        if (prepareData != null) {
            LJFF(new DaspSignal("media_duration", prepareData.LJJLIIIJL));
            String actionType = prepareData.LJLZ;
            Intrinsics.checkNotNullExpressionValue(actionType, "actionType");
            LJFF(new DaspSignal("action_type", actionType));
            if (prepareData.LJJLI != null) {
                z = true;
            } else {
                z = false;
            }
            LJFF(new DaspSignal("is_encrypted", z));
            LJFF(new DaspSignal("vr_video", prepareData.LJIIIZ));
            LJFF(new DaspSignal("silent_play", prepareData.LJJLIIIJLJLI));
            SimPlayOption simPlayOption = prepareData.LJZL;
            if (simPlayOption != null) {
                numValueOf = Integer.valueOf(simPlayOption.LIZLLL);
            } else {
                numValueOf = null;
            }
            LJFF(new DaspSignal("dy_content_type", String.valueOf(numValueOf)));
            if (prepareData.LJZL != null) {
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            LJFF(new DaspSignal("seamless_continue", bool));
            SimPlayOption simPlayOption2 = prepareData.LJZL;
            if (simPlayOption2 != null) {
                boolValueOf = Boolean.valueOf(simPlayOption2.LJIIIZ);
            } else {
                boolValueOf = null;
            }
            LJFF(new DaspSignal("category", boolValueOf));
            try {
                SimPlayOption simPlayOption3 = prepareData.LJZL;
                if (simPlayOption3 != null) {
                    boolValueOf2 = Boolean.valueOf(simPlayOption3.LJIIIZ);
                } else {
                    boolValueOf2 = null;
                }
                jSONObject2.put("category", boolValueOf2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pl.sd.im.uti.EngineDaspParamHelper", "opre2bepl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.putMediaExtraInfo(jSONObject2);
        }
        int i = c;
        if (i > 2147483637) {
            i = -10001;
        } else {
            c = i + 1;
        }
        LJFF(new DaspSignal("sim_play_serial_number", i));
        C13XJ player2 = this.b.getPlayer();
        if (player2 != null) {
            surface = player2.getSurface();
        } else {
            surface = null;
        }
        if (!(surface instanceof SurfaceWrapper)) {
            surface = null;
        }
        if (surface != null) {
            SurfaceWrapper surfaceWrapper = (SurfaceWrapper) surface;
            LJFF(new DaspSignal("surface_width", surfaceWrapper.c));
            LJFF(new DaspSignal("surface_height", surfaceWrapper.d));
            LJFF(new DaspSignal("surface_wh_ratio", surfaceWrapper.c / surfaceWrapper.d));
            return;
        }
        C13XJ player3 = this.b.getPlayer();
        if (player3 == null || (surfaceHolder = player3.getSurfaceHolder()) == null || (surfaceFrame = surfaceHolder.getSurfaceFrame()) == null) {
            return;
        }
        LJFF(new DaspSignal("surface_width", surfaceFrame.width()));
        LJFF(new DaspSignal("surface_height", surfaceFrame.height()));
        LJFF(new DaspSignal("surface_wh_ratio", surfaceFrame.width() / surfaceFrame.height()));
    }
}
