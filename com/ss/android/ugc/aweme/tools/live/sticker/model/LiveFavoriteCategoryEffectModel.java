package com.ss.android.ugc.aweme.tools.live.sticker.model;

import X.C0G71;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LiveFavoriteCategoryEffectModel extends CategoryEffectModel {
    public static final C0G71 Companion = new Object() { // from class: X.0G71
    };
    public final FetchFavoriteListResponse favoriteData;
    public final EffectListResponse videoUsedStickers;

    public final Object[] LIZ() {
        return new Object[]{this.favoriteData, this.videoUsedStickers};
    }

    public final LiveFavoriteCategoryEffectModel copy(FetchFavoriteListResponse favoriteData, EffectListResponse videoUsedStickers) {
        Intrinsics.checkNotNullParameter(favoriteData, "favoriteData");
        Intrinsics.checkNotNullParameter(videoUsedStickers, "videoUsedStickers");
        return new LiveFavoriteCategoryEffectModel(favoriteData, videoUsedStickers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveFavoriteCategoryEffectModel) {
            return CheckNpe.checkEqual(((LiveFavoriteCategoryEffectModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveFavoriteCategoryEffectModel:%s,%s", LIZ());
    }

    public final int getLiveFavoriteCount$tools_creative_live_release() {
        List<Effect> effects = this.favoriteData.getEffects();
        if (effects != null) {
            return effects.size();
        }
        return 0;
    }

    public final boolean isDividerEffect$tools_creative_live_release(int i) {
        return Intrinsics.areEqual("id_divider_video_used_sticker", getEffects().get(i).getId());
    }

    public final boolean isEmptyFavoriteEffect$tools_creative_live_release(int i) {
        return Intrinsics.areEqual("id_empty_favorite", getEffects().get(i).getId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFavoriteCategoryEffectModel(FetchFavoriteListResponse favoriteData, EffectListResponse videoUsedStickers) {
        boolean z;
        boolean z2;
        boolean z3;
        super("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList());
        Intrinsics.checkNotNullParameter(favoriteData, "favoriteData");
        Intrinsics.checkNotNullParameter(videoUsedStickers, "videoUsedStickers");
        this.favoriteData = favoriteData;
        this.videoUsedStickers = videoUsedStickers;
        setCategoryKey("sticker_category:favorite");
        ArrayList arrayList = new ArrayList();
        List<Effect> collectEffects = favoriteData.getCollectEffects();
        if (collectEffects != null && !collectEffects.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if ((!z) && collectEffects != null) {
            arrayList.addAll(collectEffects);
        }
        List<Effect> collection = videoUsedStickers.getCollection();
        if (collection != null && !collection.isEmpty()) {
            arrayList.addAll(collection);
        }
        setCollectEffects(arrayList);
        ArrayList arrayList2 = new ArrayList();
        List<Effect> effects = favoriteData.getEffects();
        if (effects != null && !effects.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            List<Effect> data = videoUsedStickers.getData();
            if (data != null && !data.isEmpty()) {
                Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                effect.setId("id_empty_favorite");
                effect.setUnzipPath("");
                arrayList2.add(effect);
            }
            z3 = false;
        } else {
            arrayList2.addAll(favoriteData.getEffects());
            z3 = true;
        }
        ArrayList arrayList3 = new ArrayList();
        if (z3) {
            List<Effect> effects2 = favoriteData.getEffects();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects2, 10));
            Iterator<T> it = effects2.iterator();
            while (it.hasNext()) {
                arrayList4.add(((Effect) it.next()).getResourceId());
            }
            List<Effect> data2 = this.videoUsedStickers.getData();
            if (data2 != null && !data2.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : data2) {
                    if (!arrayList4.contains(((Effect) obj).getResourceId())) {
                        arrayList5.add(obj);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    arrayList3.addAll(arrayList5);
                }
            }
        } else {
            List<Effect> data3 = videoUsedStickers.getData();
            if (data3 != null && !data3.isEmpty()) {
                arrayList3.addAll(videoUsedStickers.getData());
            }
        }
        if (!arrayList3.isEmpty()) {
            Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect2.setId("id_divider_video_used_sticker");
            effect2.setUnzipPath("");
            arrayList2.add(effect2);
            arrayList2.addAll(arrayList3);
        }
        setEffects(arrayList2);
    }
}
