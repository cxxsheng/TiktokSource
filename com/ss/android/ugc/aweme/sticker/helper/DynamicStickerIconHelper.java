package com.ss.android.ugc.aweme.sticker.helper;

import X.C699860RQn;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class DynamicStickerIconHelper {
    public static final DynamicStickerIconHelper LIZ = new DynamicStickerIconHelper();
    public static final Keva LIZIZ = Keva.getRepo("dynamic_sticker_icon_repo");
    public static final HashMap<Integer, String> LIZJ = new HashMap<>();
    public static final List<String> LIZLLL = new ArrayList();

    public final boolean getStickerUsed(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return LIZIZ.getBoolean(effectId, false);
    }

    public final void setStickerUsed(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        LIZIZ.storeBoolean(effectId, true);
    }

    public final String getDynamicIcon(Effect effect, String extraKey) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        String strLIZLLL = C699860RQn.LIZLLL(effect.getExtra(), extraKey);
        if (strLIZLLL != null && strLIZLLL.length() != 0 && !getStickerUsed(effect.getId()) && !effect.getFileUrl().getUrlList().isEmpty()) {
            String strSubstringBeforeLast = StringsKt__StringsKt.substringBeforeLast(effect.getFileUrl().getUrlList().get(0), '/', "");
            if (strSubstringBeforeLast.length() == 0) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstringBeforeLast);
            sb.append('/');
            sb.append(strLIZLLL);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void removeShowDynamicIconEffectId(int i, int i2, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        setStickerUsed(effectId);
        if (i != 1) {
            if (i == 2) {
                ((ArrayList) LIZLLL).remove(effectId);
                return;
            }
            return;
        }
        LIZJ.remove(Integer.valueOf(i2));
    }

    public final void setShowDynamicIconEffectId(int i, int i2, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (i != 1) {
            if (i == 2) {
                ((ArrayList) LIZLLL).add(effectId);
            }
        } else {
            LIZJ.put(Integer.valueOf(i2), effectId);
        }
    }

    public final boolean judgeEffectShowingDynamicIcon(int i, int i2, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            return ((ArrayList) LIZLLL).contains(effectId);
        }
        return LIZJ.containsKey(Integer.valueOf(i2));
    }
}
