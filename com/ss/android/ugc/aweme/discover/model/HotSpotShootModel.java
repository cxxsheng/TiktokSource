package com.ss.android.ugc.aweme.discover.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotShootModel {
    public String challengeIds;
    public String effectId;
    public String enterFrom;
    public String fromGroupId;
    public String hotSpotId;
    public String hotSpotWord;
    public boolean isAIEffect;
    public boolean isPicTemplate;
    public Map<String, String> mobLogMap;
    public String musicId;
    public String mvId;
    public String shootWay;
    public String stickerTextInfo;

    public HotSpotShootModel() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSpotShootModel)) {
            return false;
        }
        HotSpotShootModel hotSpotShootModel = (HotSpotShootModel) obj;
        return this.isAIEffect == hotSpotShootModel.isAIEffect && Intrinsics.areEqual(this.effectId, hotSpotShootModel.effectId) && Intrinsics.areEqual(this.musicId, hotSpotShootModel.musicId) && Intrinsics.areEqual(this.mvId, hotSpotShootModel.mvId) && Intrinsics.areEqual(this.hotSpotWord, hotSpotShootModel.hotSpotWord) && Intrinsics.areEqual(this.hotSpotId, hotSpotShootModel.hotSpotId) && this.isPicTemplate == hotSpotShootModel.isPicTemplate && Intrinsics.areEqual(this.challengeIds, hotSpotShootModel.challengeIds) && Intrinsics.areEqual(this.stickerTextInfo, hotSpotShootModel.stickerTextInfo) && Intrinsics.areEqual(this.shootWay, hotSpotShootModel.shootWay) && Intrinsics.areEqual(this.enterFrom, hotSpotShootModel.enterFrom) && Intrinsics.areEqual(this.fromGroupId, hotSpotShootModel.fromGroupId) && Intrinsics.areEqual(this.mobLogMap, hotSpotShootModel.mobLogMap);
    }

    public final int hashCode() {
        int i = (this.isAIEffect ? 1231 : 1237) * 31;
        String str = this.effectId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.musicId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mvId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.hotSpotWord;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hotSpotId;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isPicTemplate ? 1231 : 1237)) * 31;
        String str6 = this.challengeIds;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.stickerTextInfo;
        int iHashCode7 = (((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.shootWay.hashCode()) * 31) + this.enterFrom.hashCode()) * 31;
        String str8 = this.fromGroupId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.mobLogMap;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "HotSpotShootModel(isAIEffect=" + this.isAIEffect + ", effectId=" + this.effectId + ", musicId=" + this.musicId + ", mvId=" + this.mvId + ", hotSpotWord=" + this.hotSpotWord + ", hotSpotId=" + this.hotSpotId + ", isPicTemplate=" + this.isPicTemplate + ", challengeIds=" + this.challengeIds + ", stickerTextInfo=" + this.stickerTextInfo + ", shootWay=" + this.shootWay + ", enterFrom=" + this.enterFrom + ", fromGroupId=" + this.fromGroupId + ", mobLogMap=" + this.mobLogMap + ')';
    }

    public final String LIZ() {
        return this.challengeIds;
    }

    public final String LIZIZ() {
        return this.effectId;
    }

    public final String LIZJ() {
        return this.enterFrom;
    }

    public final String LIZLLL() {
        return this.fromGroupId;
    }

    public final String LJ() {
        return this.hotSpotId;
    }

    public final String LJFF() {
        return this.hotSpotWord;
    }

    public final Map<String, String> LJI() {
        return this.mobLogMap;
    }

    public final String LJII() {
        return this.musicId;
    }

    public final String LJIIIIZZ() {
        return this.mvId;
    }

    public final String LJIIIZ() {
        return this.shootWay;
    }

    public final String LJIIJ() {
        return this.stickerTextInfo;
    }

    public final boolean LJIIJJI() {
        return this.isAIEffect;
    }

    public final void LJIIL(boolean z) {
        this.isAIEffect = z;
    }

    public final void LJIILIIL(String str) {
        this.challengeIds = str;
    }

    public final void LJIILJJIL(String str) {
        this.effectId = str;
    }

    public final void LJIILLIIL(String str) {
        this.fromGroupId = str;
    }

    public final void LJIIZILJ(String str) {
        this.hotSpotId = str;
    }

    public final void LJIJ(String str) {
        this.hotSpotWord = str;
    }

    public final void LJIJI(Map<String, String> map) {
        this.mobLogMap = map;
    }

    public final void LJIJJ(String str) {
        this.musicId = str;
    }

    public final void LJIJJLI(String str) {
        this.mvId = str;
    }

    public final void LJIL(boolean z) {
        this.isPicTemplate = z;
    }

    public final void LJJI(String str) {
        this.stickerTextInfo = str;
    }

    public final void LJIILL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void LJJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootWay = str;
    }

    public HotSpotShootModel(Object obj) {
        this.isAIEffect = false;
        this.effectId = null;
        this.musicId = null;
        this.mvId = null;
        this.hotSpotWord = null;
        this.hotSpotId = null;
        this.isPicTemplate = false;
        this.challengeIds = null;
        this.stickerTextInfo = null;
        this.shootWay = "hotspot";
        this.enterFrom = "hotspot";
        this.fromGroupId = null;
        this.mobLogMap = null;
    }
}
