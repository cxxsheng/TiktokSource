package com.ss.android.ugc.gamora.editor.sticker.panel.data;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfoStickerItem {
    public InfoStickerEffect infoStickerEffect;
    public boolean isEmoji;
    public boolean isIMSticker;
    public String effectId = "";
    public String iconUrl = "";
    public String name = "";

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final InfoStickerEffect getInfoStickerEffect() {
        return this.infoStickerEffect;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isEmoji() {
        return this.isEmoji;
    }

    public final boolean isIMSticker() {
        return this.isIMSticker;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = (((((527 + this.effectId.hashCode()) * 31) + this.name.hashCode()) * 31) + this.iconUrl.hashCode()) * 31;
        InfoStickerEffect infoStickerEffect = this.infoStickerEffect;
        if (infoStickerEffect != null) {
            iHashCode = infoStickerEffect.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final void setEmoji(boolean z) {
        this.isEmoji = z;
    }

    public final void setIMSticker(boolean z) {
        this.isIMSticker = z;
    }

    public final void setInfoStickerEffect(InfoStickerEffect infoStickerEffect) {
        this.infoStickerEffect = infoStickerEffect;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public boolean equals(Object obj) {
        InfoStickerEffect infoStickerEffect;
        ProviderEffect sticker;
        String id;
        String id2;
        ProviderEffect sticker2;
        ProviderEffect sticker3;
        InfoStickerEffect infoStickerEffect2;
        Effect loki_effect;
        String effect_id;
        String effect_id2;
        String effect_id3;
        Effect loki_effect2;
        Effect loki_effect3;
        if (obj instanceof InfoStickerItem) {
            if (this.isIMSticker) {
                InfoStickerItem infoStickerItem = (InfoStickerItem) obj;
                if (infoStickerItem.isIMSticker && Intrinsics.areEqual(infoStickerItem.iconUrl, this.iconUrl)) {
                    return true;
                }
            }
            InfoStickerItem infoStickerItem2 = (InfoStickerItem) obj;
            if (infoStickerItem2.effectId.length() > 0 && Intrinsics.areEqual(infoStickerItem2.effectId, this.effectId)) {
                return true;
            }
            InfoStickerEffect infoStickerEffect3 = infoStickerItem2.infoStickerEffect;
            if (infoStickerEffect3 != null) {
                Intrinsics.checkNotNull(infoStickerEffect3);
                Integer source = infoStickerEffect3.getSource();
                String id3 = null;
                if (source != null && source.intValue() == 1 && (infoStickerEffect2 = infoStickerItem2.infoStickerEffect) != null && (loki_effect = infoStickerEffect2.getLoki_effect()) != null && (effect_id = loki_effect.getEffect_id()) != null && effect_id.length() > 0) {
                    InfoStickerEffect infoStickerEffect4 = infoStickerItem2.infoStickerEffect;
                    if (infoStickerEffect4 != null && (loki_effect3 = infoStickerEffect4.getLoki_effect()) != null) {
                        effect_id2 = loki_effect3.getEffect_id();
                    } else {
                        effect_id2 = null;
                    }
                    InfoStickerEffect infoStickerEffect5 = this.infoStickerEffect;
                    if (infoStickerEffect5 != null && (loki_effect2 = infoStickerEffect5.getLoki_effect()) != null) {
                        effect_id3 = loki_effect2.getEffect_id();
                    } else {
                        effect_id3 = null;
                    }
                    if (Intrinsics.areEqual(effect_id2, effect_id3)) {
                        return true;
                    }
                }
                InfoStickerEffect infoStickerEffect6 = infoStickerItem2.infoStickerEffect;
                Intrinsics.checkNotNull(infoStickerEffect6);
                Integer source2 = infoStickerEffect6.getSource();
                if (source2 != null && source2.intValue() == 2 && (infoStickerEffect = infoStickerItem2.infoStickerEffect) != null && (sticker = infoStickerEffect.getSticker()) != null && (id = sticker.getId()) != null && id.length() > 0) {
                    InfoStickerEffect infoStickerEffect7 = infoStickerItem2.infoStickerEffect;
                    if (infoStickerEffect7 != null && (sticker3 = infoStickerEffect7.getSticker()) != null) {
                        id2 = sticker3.getId();
                    } else {
                        id2 = null;
                    }
                    InfoStickerEffect infoStickerEffect8 = this.infoStickerEffect;
                    if (infoStickerEffect8 != null && (sticker2 = infoStickerEffect8.getSticker()) != null) {
                        id3 = sticker2.getId();
                    }
                    if (Intrinsics.areEqual(id2, id3)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
