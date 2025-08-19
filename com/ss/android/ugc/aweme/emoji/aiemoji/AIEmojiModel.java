package com.ss.android.ugc.aweme.emoji.aiemoji;

import X.C1740710vI2;
import X.C1745020vOz;
import X.C1844710xzm;
import X.InterfaceC1739690vGO;
import Y.AContinuationS314S0200000_34;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class AIEmojiModel implements InterfaceC1739690vGO {
    public static final AIEmojiModel LIZ = new AIEmojiModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(16));
    public static final List<BaseEmoji> LIZJ = new ArrayList();
    public static int LIZLLL = -1;
    public static Map<String, ArtStyleSingle> LJ;

    @Override // X.InterfaceC1739690vGO
    public final void LIZ() {
        Iterator it = ((Set) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1739690vGO) it.next()).LIZ();
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(Resources resources) {
        if (resources == null || resources.getStickerType() != 18) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Emoji emoji) {
        if (emoji != null && emoji.getStickerType() == 18) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Emoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Context contextLJ = C1740710vI2.LJ();
        if (contextLJ == null) {
            contextLJ = C1740710vI2.LIZJ();
        }
        if (!NetworkUtils.isNetworkAvailable(contextLJ)) {
            C1745020vOz.LIZIZ(contextLJ, R.string.__res_0x7f112af5, 0, 12);
            return;
        }
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        String strValueOf = String.valueOf(emoji.getResourcesId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(emoji.getId());
        sb.append(']');
        emojiApi.deleteAIEmoji(strValueOf, StringBuilderCache.release(sb)).continueWith(new AContinuationS314S0200000_34(contextLJ, emoji, 0), Task.UI_THREAD_EXECUTOR).continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation() { // from class: X.0vGP
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.getResult() == null) {
                    new C1741820vJp();
                } else {
                    task.getResult();
                }
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    public static String LIZJ(Emoji emoji) {
        Long lValueOf;
        if (!AIEmojiSetting.LIZ().LJFF() || !LJ(emoji)) {
            return null;
        }
        if (LJ == null) {
            IIMInternalService.Companion.getClass();
            List<ArtStyleSingle> aIEmojiArtList = C1844710xzm.LIZ().getEmojiService().getAIEmojiArtList();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(aIEmojiArtList, 10)), 16));
            for (Object obj : aIEmojiArtList) {
                linkedHashMap.put(((ArtStyleSingle) obj).getArtId(), obj);
            }
            LJ = linkedHashMap;
        }
        Map<String, ArtStyleSingle> map = LJ;
        if (map == null) {
            return null;
        }
        if (emoji != null) {
            lValueOf = Long.valueOf(emoji.getResourcesId());
        } else {
            lValueOf = null;
        }
        ArtStyleSingle artStyleSingle = (ArtStyleSingle) ((LinkedHashMap) map).get(String.valueOf(lValueOf));
        if (artStyleSingle == null) {
            return null;
        }
        return artStyleSingle.getDisplayName();
    }
}
