package com.bytedance.android.livesdk.radio;

import X.C0C05;
import X.C274780Aj3;
import X.C295200Bat;
import X.C297540Bef;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310470BzW;
import X.InterfaceC1162204Zt;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.ui.LiveThemeCallback;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AudioLiveThemeReporter implements LiveThemeCallback {
    public static final C0C05 Companion = new Object() { // from class: X.0C05
    };
    public static final Lazy<AudioLiveThemeReporter> reporter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(304));
    public final Map<String, String> cachedParams = new LinkedHashMap();
    public boolean isAnchor;
    public IVoiceLiveTheme lastTheme;
    public long startTime;

    private final long calculateDuration() {
        if (this.startTime <= 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.startTime;
    }

    public AudioLiveThemeReporter(boolean z) {
        this.isAnchor = z;
    }

    @Override // com.bytedance.android.live.ui.LiveThemeCallback
    public void onThemeEnd(IVoiceLiveTheme iVoiceLiveTheme) {
        reportThemeDuration(calculateDuration(), iVoiceLiveTheme, false);
        this.lastTheme = null;
        this.startTime = 0L;
        this.cachedParams.clear();
    }

    private final Map<String, String> collectAnchorParams(IVoiceLiveTheme iVoiceLiveTheme) {
        String imageUri;
        Long lValueOf;
        int bgType;
        int formatType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iVoiceLiveTheme == null || (imageUri = iVoiceLiveTheme.getImageUri()) == null) {
            imageUri = "";
        }
        linkedHashMap.put("pic_uri", imageUri);
        if (iVoiceLiveTheme != null) {
            lValueOf = Long.valueOf(iVoiceLiveTheme.getId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("template_id", String.valueOf(lValueOf));
        if (iVoiceLiveTheme != null) {
            bgType = iVoiceLiveTheme.getBgType();
        } else {
            bgType = 2;
        }
        putLiveTypeAndFunctionTypes(linkedHashMap, bgType, iVoiceLiveTheme);
        if (iVoiceLiveTheme != null) {
            formatType = iVoiceLiveTheme.getFormatType();
        } else {
            formatType = 0;
        }
        putFormatType(linkedHashMap, formatType);
        linkedHashMap.put("play_mode", C295200Bat.LIZ());
        return linkedHashMap;
    }

    private final String getCurrentPlayModesFromRoom(IRoom iRoom) {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        ArrayList arrayList = new ArrayList();
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null) {
            Iterator<T> it = playModes.iterator();
            while (it.hasNext()) {
                String strLJIIIZ = C297540Bef.LJIIIZ((int) ((Number) it.next()).longValue());
                if (!Intrinsics.areEqual(strLJIIIZ, LiveAudienceAvatarConfig.DEFAULT)) {
                    arrayList.add(strLJIIIZ);
                }
            }
        }
        if (C309430Bxq.LJ() == 16) {
            arrayList.add("link_room");
        }
        if (arrayList.size() == 0) {
            arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    @Override // com.bytedance.android.live.ui.LiveThemeCallback
    public void onThemeStart(IVoiceLiveTheme iVoiceLiveTheme) {
        boolean z;
        if (iVoiceLiveTheme == null) {
            return;
        }
        if (iVoiceLiveTheme.getBgType() != 2 && iVoiceLiveTheme.getBgType() != 5 && iVoiceLiveTheme.getBgType() != 100) {
            return;
        }
        if (!this.isAnchor) {
            logThemeShowWhenEnterRoom(iVoiceLiveTheme, iVoiceLiveTheme.getBgType());
        } else {
            if (this.lastTheme != null) {
                z = true;
            } else {
                z = false;
            }
            C310470BzW.LIZIZ(iVoiceLiveTheme, z, iVoiceLiveTheme.getBgType());
        }
        this.startTime = SystemClock.elapsedRealtime();
        this.lastTheme = iVoiceLiveTheme;
        collectDurationParams(iVoiceLiveTheme, true);
    }

    @Override // com.bytedance.android.live.ui.LiveThemeCallback
    public void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme) {
        boolean z;
        if (iVoiceLiveTheme != null) {
            if (iVoiceLiveTheme.getChoosing()) {
                iVoiceLiveTheme.setChoosing(false);
                return;
            }
            if ((iVoiceLiveTheme.getBgType() != 2 && iVoiceLiveTheme.getBgType() != 5 && iVoiceLiveTheme.getBgType() != 100) || Intrinsics.areEqual(this.lastTheme, iVoiceLiveTheme)) {
                return;
            }
            if (!this.isAnchor) {
                int bgType = iVoiceLiveTheme.getBgType();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("template_id", String.valueOf(iVoiceLiveTheme.getId()));
                String imageUri = iVoiceLiveTheme.getImageUri();
                String str = "";
                if (imageUri == null) {
                    imageUri = "";
                }
                linkedHashMap.put("pic_uri", imageUri);
                int formatType = iVoiceLiveTheme.getFormatType();
                if (formatType != 1) {
                    if (formatType == 2) {
                        str = "dynamic";
                    }
                } else {
                    str = "static";
                }
                linkedHashMap.put("pic_type", str);
                C310470BzW.LIZLLL(bgType, linkedHashMap);
                linkedHashMap.put("play_mode", C295200Bat.LIZ());
                linkedHashMap.put("template_id", String.valueOf(Long.valueOf(iVoiceLiveTheme.getId())));
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_theme_show", linkedHashMap, IRoom.class, C274780Aj3.class);
            } else {
                if (this.lastTheme != null) {
                    z = true;
                } else {
                    z = false;
                }
                C310470BzW.LIZIZ(iVoiceLiveTheme, z, iVoiceLiveTheme.getBgType());
            }
            reportThemeDuration(calculateDuration(), iVoiceLiveTheme, true);
            this.startTime = SystemClock.elapsedRealtime();
            this.lastTheme = iVoiceLiveTheme;
            collectDurationParams(iVoiceLiveTheme, false);
        }
    }

    private final void collectDurationParams(IVoiceLiveTheme iVoiceLiveTheme, boolean z) {
        Map<String, String> mapCollectAudienceParams;
        this.cachedParams.clear();
        Map<String, String> map = this.cachedParams;
        if (this.isAnchor) {
            mapCollectAudienceParams = collectAnchorParams(iVoiceLiveTheme);
        } else {
            mapCollectAudienceParams = collectAudienceParams(iVoiceLiveTheme, z);
        }
        map.putAll(mapCollectAudienceParams);
    }

    private final void putFormatType(Map<String, String> map, int i) {
        String str;
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "dynamic";
            }
        } else {
            str = "static";
        }
        map.put("pic_type", str);
    }

    private final Map<String, String> collectAudienceParams(IVoiceLiveTheme iVoiceLiveTheme, boolean z) {
        String imageUri;
        Long lValueOf;
        int bgType;
        int formatType;
        String strLIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iVoiceLiveTheme == null || (imageUri = iVoiceLiveTheme.getImageUri()) == null) {
            imageUri = "";
        }
        linkedHashMap.put("pic_uri", imageUri);
        IRoom value = null;
        if (iVoiceLiveTheme != null) {
            lValueOf = Long.valueOf(iVoiceLiveTheme.getId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("template_id", String.valueOf(lValueOf));
        if (iVoiceLiveTheme != null) {
            bgType = iVoiceLiveTheme.getBgType();
        } else {
            bgType = 2;
        }
        putLiveTypeAndFunctionTypes(linkedHashMap, bgType, iVoiceLiveTheme);
        if (iVoiceLiveTheme != null) {
            formatType = iVoiceLiveTheme.getFormatType();
        } else {
            formatType = 0;
        }
        putFormatType(linkedHashMap, formatType);
        if (z) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value = room.getValue();
            }
            strLIZ = getCurrentPlayModesFromRoom(value);
        } else {
            strLIZ = C295200Bat.LIZ();
        }
        linkedHashMap.put("play_mode", strLIZ);
        return linkedHashMap;
    }

    private final void logThemeShowWhenEnterRoom(IVoiceLiveTheme iVoiceLiveTheme, int i) {
        IRoom value;
        if (iVoiceLiveTheme == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("template_id", String.valueOf(iVoiceLiveTheme.getId()));
        String imageUri = iVoiceLiveTheme.getImageUri();
        String str = "";
        if (imageUri == null) {
            imageUri = "";
        }
        linkedHashMap.put("pic_uri", imageUri);
        int formatType = iVoiceLiveTheme.getFormatType();
        if (formatType != 1) {
            if (formatType == 2) {
                str = "dynamic";
            }
        } else {
            str = "static";
        }
        linkedHashMap.put("pic_type", str);
        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(iVoiceLiveTheme.getId())));
        C310470BzW.LIZLLL(i, linkedHashMap);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("play_mode", getCurrentPlayModesFromRoom(value));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_theme_show", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    private final void reportAnchorThemeSelectDuration(IVoiceLiveTheme iVoiceLiveTheme, long j) {
        Long lValueOf;
        if (j == 0) {
            return;
        }
        Map<String, String> map = this.cachedParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(j);
        map.put("duration", StringBuilderCache.release(sb));
        Map<String, String> map2 = this.cachedParams;
        if (iVoiceLiveTheme != null) {
            lValueOf = Long.valueOf(iVoiceLiveTheme.getId());
        } else {
            lValueOf = null;
        }
        map2.put("template_id", String.valueOf(lValueOf));
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select_duration", MapsKt__MapsKt.toMap(this.cachedParams), IRoom.class, C274780Aj3.class);
    }

    private final void reportThemeDuration(long j, IVoiceLiveTheme iVoiceLiveTheme, boolean z) {
        if (this.isAnchor) {
            reportAnchorThemeSelectDuration(iVoiceLiveTheme, j);
        } else {
            reportAudienceThemeThemeDuration(j, iVoiceLiveTheme, z);
        }
    }

    private final void reportAudienceThemeThemeDuration(long j, IVoiceLiveTheme iVoiceLiveTheme, boolean z) {
        Long lValueOf;
        if (j == 0) {
            return;
        }
        Map<String, String> map = this.cachedParams;
        String str = "anchor";
        if (!z) {
            if (iVoiceLiveTheme != null && iVoiceLiveTheme.getChangeByAnchor()) {
                iVoiceLiveTheme.setChangeByAnchor(false);
            } else {
                str = "leave";
            }
        }
        map.put("end_type", str);
        Map<String, String> map2 = this.cachedParams;
        if (iVoiceLiveTheme != null) {
            lValueOf = Long.valueOf(iVoiceLiveTheme.getId());
        } else {
            lValueOf = null;
        }
        map2.put("template_id", String.valueOf(lValueOf));
        Map<String, String> map3 = this.cachedParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(j);
        map3.put("duration", StringBuilderCache.release(sb));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_theme_duration", MapsKt__MapsKt.toMap(this.cachedParams), IRoom.class, C274780Aj3.class);
    }

    private final void putLiveTypeAndFunctionTypes(Map<String, String> map, int i, IVoiceLiveTheme iVoiceLiveTheme) {
        IRoom value;
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i == 100) {
                        map.put("live_type", "voice_live");
                        map.put("function_type", "chorus");
                        if (iVoiceLiveTheme == null || iVoiceLiveTheme.getPlayMode() == 0) {
                            map.put("function_type2", "chorus");
                        }
                    }
                } else {
                    map.put("live_type", "voice_live");
                    map.put("function_type", "live");
                    if (iVoiceLiveTheme == null || iVoiceLiveTheme.getPlayMode() == 0) {
                        map.put("function_type2", "radio");
                    }
                }
            } else {
                map.put("live_type", "voice_live");
                map.put("function_type", "radio");
                if (iVoiceLiveTheme == null || iVoiceLiveTheme.getPlayMode() == 0) {
                    map.put("function_type2", "radio");
                }
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (LinkMicPlayMode.isEqualOnVoice(value)) {
                    map.put("function_type", "party");
                    if (iVoiceLiveTheme == null || iVoiceLiveTheme.getPlayMode() == 0) {
                        map.put("function_type2", "party");
                    }
                }
            }
        } else {
            map.put("live_type", "voice_live");
            map.put("function_type", "ktv");
            if (iVoiceLiveTheme == null || iVoiceLiveTheme.getPlayMode() == 0) {
                map.put("function_type2", "ktv");
            }
        }
        if (TextUtils.isEmpty(map.get("function_type2"))) {
            map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        }
    }
}
