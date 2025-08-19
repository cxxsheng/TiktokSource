package com.ss.android.ugc.aweme.utils;

import O.O;
import X.C09E0;
import X.C410370FwG;
import X.C418520GMl;
import android.content.Context;
import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StickerUtils {
    public static final StickerUtils INSTANCE = new StickerUtils();

    public final boolean isFlashMobSticker(int i) {
        return i == 24;
    }

    public final boolean isProjectSticker(int i) {
        return i == 24 || i == 30 || i == 3 || i == 11 || i == 4 || i == 25 || i == 23 || i == 15;
    }

    public static boolean LIZ(InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        NormalTrackTimeStamp normalTrackTimeStampLJI = LJI(struct);
        if (normalTrackTimeStampLJI == null || normalTrackTimeStampLJI.getGlobalWidth() <= 0.0f || normalTrackTimeStampLJI.getGlobalHeight() <= 0.0f || normalTrackTimeStampLJI.getGlobalX() <= 0.0f || normalTrackTimeStampLJI.getGlobalY() <= 0.0f || normalTrackTimeStampLJI.getGlobalW() <= 0.0f || normalTrackTimeStampLJI.getGlobalH() <= 0.0f) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        FlashMobInfoStruct flashMobInfoStruct;
        if (aweme == null || (interactStickerStructs = aweme.getInteractStickerStructs()) == null) {
            return null;
        }
        Iterator<T> it = interactStickerStructs.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InteractStickerStruct) next).getType() == 24) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
        if (interactStickerStruct == null || (flashMobInfoStruct = interactStickerStruct.flashMobInfo) == null) {
            return null;
        }
        return flashMobInfoStruct.text;
    }

    public static String LJFF(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        HashtagStruct hashtagInfo;
        if (aweme == null || (interactStickerStructs = aweme.getInteractStickerStructs()) == null) {
            return null;
        }
        Iterator<T> it = interactStickerStructs.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InteractStickerStruct) next).getType() == 9) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
        if (interactStickerStruct == null || (hashtagInfo = interactStickerStruct.getHashtagInfo()) == null) {
            return null;
        }
        return hashtagInfo.getHashtagName();
    }

    public static NormalTrackTimeStamp LJI(InteractStickerStruct struct) {
        List list;
        Intrinsics.checkNotNullParameter(struct, "struct");
        NormalTrackTimeStamp trackTimeStampCache = struct.getTrackTimeStampCache();
        if (trackTimeStampCache != null) {
            return trackTimeStampCache;
        }
        try {
            list = (List) C09E0.LIZ().fromJson(struct.getTrackList(), new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0kJJ
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sti25", "gint4stiloc1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, O.C("[StickerUtils.kt getInteractStickerLocation] sticker position, getGlobalLocation, ", e.getMessage()));
            list = null;
        }
        if (C410370FwG.LIZ(list)) {
            return null;
        }
        Intrinsics.checkNotNull(list);
        NormalTrackTimeStamp normalTrackTimeStamp = (NormalTrackTimeStamp) list.get(0);
        struct.setTrackTimeStampCache(normalTrackTimeStamp);
        return normalTrackTimeStamp;
    }

    public static NormalTrackTimeStamp LIZLLL(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        int type;
        if (aweme != null && (interactStickerStructs = aweme.getInteractStickerStructs()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : interactStickerStructs) {
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                if (INSTANCE.isProjectSticker(interactStickerStruct.getType()) || interactStickerStruct.getType() == 19 || (type = interactStickerStruct.getType()) == 8 || type == 9 || type == 1 || type == 14) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) it.next();
                    StickerUtils stickerUtils = INSTANCE;
                    Intrinsics.checkNotNull(interactStickerStruct2);
                    stickerUtils.getClass();
                    NormalTrackTimeStamp normalTrackTimeStampLJI = LJI(interactStickerStruct2);
                    if (normalTrackTimeStampLJI != null && normalTrackTimeStampLJI.getGlobalWidth() > 0.0f && normalTrackTimeStampLJI.getGlobalHeight() > 0.0f) {
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[StickerUtils.kt getGlobalLocation] sticker position, globalLocation=");
                        sb.append(new Pair(Float.valueOf(normalTrackTimeStampLJI.getGlobalWidth()), Float.valueOf(normalTrackTimeStampLJI.getGlobalHeight())));
                        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                        return normalTrackTimeStampLJI;
                    }
                }
                ToolsLogUtil.d(C418520GMl.LIZIZ, "[StickerUtils.kt getGlobalLocation] sticker position, 当前没有包含新数据的互动贴纸");
                return null;
            }
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[StickerUtils.kt getGlobalLocation] sticker position, 当前没有参与实验的互动贴纸");
        return null;
    }

    public static float LIZJ(NormalTrackTimeStamp normalTrackTimeStamp, Context mContext) {
        float screenHeight;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (normalTrackTimeStamp != null) {
            screenHeight = normalTrackTimeStamp.getGlobalHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(mContext);
        }
        if (screenHeight > 0.0f) {
            return screenHeight;
        }
        return ScreenUtils.getScreenHeight(mContext);
    }

    public static float LJ(NormalTrackTimeStamp normalTrackTimeStamp, Context mContext) {
        float screenWidth;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (normalTrackTimeStamp != null) {
            screenWidth = normalTrackTimeStamp.getGlobalWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(mContext);
        }
        if (screenWidth > 0.0f) {
            return screenWidth;
        }
        return ScreenUtils.getScreenWidth(mContext);
    }

    public final Pair<PointF, PointF> updateLocationWhenCanvasChange(PointF oldXY, PointF oldWH, Pair<Integer, Integer> oldSize, Pair<Integer, Integer> newSize) {
        Intrinsics.checkNotNullParameter(oldXY, "oldXY");
        Intrinsics.checkNotNullParameter(oldWH, "oldWH");
        Intrinsics.checkNotNullParameter(oldSize, "oldSize");
        Intrinsics.checkNotNullParameter(newSize, "newSize");
        PointF pointF = new PointF(oldXY.x, oldXY.y);
        if (oldSize.getFirst().intValue() > 0 && oldSize.getSecond().intValue() > 0 && newSize.getFirst().intValue() > 0 && newSize.getSecond().intValue() > 0) {
            if (oldSize.getFirst().intValue() == newSize.getFirst().intValue() && oldSize.getSecond().intValue() == newSize.getSecond().intValue()) {
                ToolsLogUtil.d(C418520GMl.LIZIZ, "[StickerUtils.kt updateXYWhenCanvasChange] sticker position, 画幅一致 不计算");
            } else {
                float fFloatValue = ((oldXY.x * oldSize.getFirst().floatValue()) + ((newSize.getFirst().intValue() - oldSize.getFirst().intValue()) * 0.5f)) / newSize.getFirst().intValue();
                double d = fFloatValue;
                if (0.0d <= d && d <= 1.0d && !Float.isNaN(fFloatValue)) {
                    pointF.x = fFloatValue;
                }
                pointF.y = oldXY.y;
            }
        } else {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[StickerUtils.kt updateXYWhenCanvasChange] sticker position, 画幅不合法 不计算");
        }
        PointF pointF2 = new PointF(oldWH.x, oldWH.y);
        if (oldSize.getFirst().intValue() > 0 && oldSize.getSecond().intValue() > 0 && newSize.getFirst().intValue() > 0 && newSize.getSecond().intValue() > 0) {
            if (oldSize.getFirst().intValue() == newSize.getFirst().intValue() && oldSize.getSecond().intValue() == newSize.getSecond().intValue()) {
                ToolsLogUtil.d(C418520GMl.LIZIZ, "[StickerUtils.kt updateWHWhenCanvasChange] sticker position, 画幅一致 不计算");
            } else {
                float fFloatValue2 = (oldWH.x * oldSize.getFirst().floatValue()) / newSize.getFirst().intValue();
                double d2 = fFloatValue2;
                if (0.0d <= d2 && d2 <= 1.0d && !Float.isNaN(fFloatValue2)) {
                    pointF2.x = fFloatValue2;
                }
                pointF2.y = oldWH.y;
            }
        } else {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[StickerUtils.kt updateWHWhenCanvasChange] sticker position, 画幅不合法 不计算");
        }
        return new Pair<>(pointF, pointF2);
    }
}
