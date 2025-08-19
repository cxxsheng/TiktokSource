package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.sticker.data.HotSpotStruct;
import com.ss.ugc.aweme.creative.OriginTextModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditOriginTextModel extends OriginTextModel {
    public boolean changeShowInProfile;
    public long clickFinishTime;
    public String defaultBgColor;
    public boolean defaultShowKeyBoard;
    public boolean enableSetShowInProfile;
    public ArrayList<String> hashtagList;
    public HotSpotStruct hotSpotTag;
    public boolean isFromSaveEdit;
    public String mentionText;
    public List<String> mobHashtagList;
    public boolean mobLaunchShowInProfileState;
    public boolean resumeMusic;
    public String shootSameEffectId;
    public String showEffectId;
    public String textContent;
    public List<TextExtraStruct> textExtra;
    public int textLength;

    public final boolean getChangeShowInProfile() {
        return this.changeShowInProfile;
    }

    public final long getClickFinishTime() {
        return this.clickFinishTime;
    }

    public final String getDefaultBgColor() {
        return this.defaultBgColor;
    }

    public final boolean getDefaultShowKeyBoard() {
        return this.defaultShowKeyBoard;
    }

    public final boolean getEnableSetShowInProfile() {
        return this.enableSetShowInProfile;
    }

    public final ArrayList<String> getHashtagList() {
        return this.hashtagList;
    }

    public final HotSpotStruct getHotSpotTag() {
        return this.hotSpotTag;
    }

    public final String getMentionText() {
        return this.mentionText;
    }

    public final List<String> getMobHashtagList() {
        return this.mobHashtagList;
    }

    public final boolean getMobLaunchShowInProfileState() {
        return this.mobLaunchShowInProfileState;
    }

    public final boolean getResumeMusic() {
        return this.resumeMusic;
    }

    public final String getShootSameEffectId() {
        return this.shootSameEffectId;
    }

    public final String getShowEffectId() {
        return this.showEffectId;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public final int getTextLength() {
        return this.textLength;
    }

    public final boolean isFromSaveEdit() {
        return this.isFromSaveEdit;
    }

    public EditOriginTextModel() {
        super("", "", "", false, "", null, null, null, null, null);
        this.textContent = "";
        this.hashtagList = new ArrayList<>();
        this.mentionText = "";
        this.defaultShowKeyBoard = true;
        this.defaultBgColor = "";
        this.mobHashtagList = new ArrayList();
        this.mobLaunchShowInProfileState = true;
        this.textExtra = new ArrayList();
    }

    public final void setChangeShowInProfile(boolean z) {
        this.changeShowInProfile = z;
    }

    public final void setClickFinishTime(long j) {
        this.clickFinishTime = j;
    }

    public final void setDefaultBgColor(String str) {
        this.defaultBgColor = str;
    }

    public final void setDefaultShowKeyBoard(boolean z) {
        this.defaultShowKeyBoard = z;
    }

    public final void setEnableSetShowInProfile(boolean z) {
        this.enableSetShowInProfile = z;
    }

    public final void setFromSaveEdit(boolean z) {
        this.isFromSaveEdit = z;
    }

    public final void setHotSpotTag(HotSpotStruct hotSpotStruct) {
        this.hotSpotTag = hotSpotStruct;
    }

    public final void setMentionText(String str) {
        this.mentionText = str;
    }

    public final void setMobLaunchShowInProfileState(boolean z) {
        this.mobLaunchShowInProfileState = z;
    }

    public final void setResumeMusic(boolean z) {
        this.resumeMusic = z;
    }

    public final void setShootSameEffectId(String str) {
        this.shootSameEffectId = str;
    }

    public final void setShowEffectId(String str) {
        this.showEffectId = str;
    }

    public final void setTextContent(String str) {
        this.textContent = str;
    }

    public final void setTextLength(int i) {
        this.textLength = i;
    }

    public final void setHashtagList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.hashtagList = arrayList;
    }

    public final void setMobHashtagList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mobHashtagList = list;
    }

    public final void setTextExtra(List<TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textExtra = list;
    }
}
