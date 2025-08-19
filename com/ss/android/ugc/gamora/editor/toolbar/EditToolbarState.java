package com.ss.android.ugc.gamora.editor.toolbar;

import X.C0S91;
import X.C693630R2o;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class EditToolbarState extends UiState {
    public final JediPairEvent<Boolean, AVChallenge> addHashTagIndirect;
    public final C693630R2o<AVChallenge> addHashTagSet;
    public final String autoEnhanceAnnouncement;
    public final String autoEnhanceDescription;
    public final Drawable autoEnhanceIcon;
    public final String backTipText;
    public final Boolean backTipVisible;
    public final Boolean backVisible;
    public final List<C0S91> bottomBarItems;
    public final JediUnitEvent chooseMusicHighlightAnim;
    public final Drawable chooseMusicIcon;
    public final boolean chooseMusicLoading;
    public final String chooseMusicText;
    public final Boolean disableNextStepFromOut;
    public final Boolean hasChosenMusic;
    public final JediUnitEvent hideMoreEvent;
    public final Drawable imLivePhotoIcon;
    public final String imLivePhotoText;
    public final Boolean isBottomBarEnable;
    public final int isEnterByToast;
    public final boolean isGuideBubbleShowing;
    public final View promptMusicView;
    public final Map<Integer, View> promptTitleBarViewMap;
    public final String redPacketText;
    public final C693630R2o<AVChallenge> removeHashTagIndirect;
    public final JediUnitEvent showSmartVideoEntranceAnim;
    public final JediPairEvent<List<C0S91>, Integer> titleBarItemPair;
    public final List<C0S91> titleBarItems;
    public final UI ui;

    public final EditToolbarState copy(UI ui, Boolean bool, Boolean bool2, String str, List<C0S91> list, JediPairEvent<List<C0S91>, Integer> jediPairEvent, List<C0S91> list2, Map<Integer, View> map, View view, Drawable drawable, String str2, JediUnitEvent jediUnitEvent, String str3, Drawable drawable2, boolean z, Boolean bool3, JediUnitEvent jediUnitEvent2, Drawable drawable3, String str4, String str5, JediPairEvent<Boolean, AVChallenge> jediPairEvent2, C693630R2o<? extends AVChallenge> c693630R2o, C693630R2o<? extends AVChallenge> c693630R2o2, Boolean bool4, JediUnitEvent jediUnitEvent3, boolean z2, String str6, Boolean bool5, int i) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditToolbarState(ui, bool, bool2, str, list, jediPairEvent, list2, map, view, drawable, str2, jediUnitEvent, str3, drawable2, z, bool3, jediUnitEvent2, drawable3, str4, str5, jediPairEvent2, c693630R2o, c693630R2o2, bool4, jediUnitEvent3, z2, str6, bool5, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditToolbarState)) {
            return false;
        }
        EditToolbarState editToolbarState = (EditToolbarState) obj;
        return Intrinsics.areEqual(this.ui, editToolbarState.ui) && Intrinsics.areEqual(this.backVisible, editToolbarState.backVisible) && Intrinsics.areEqual(this.backTipVisible, editToolbarState.backTipVisible) && Intrinsics.areEqual(this.backTipText, editToolbarState.backTipText) && Intrinsics.areEqual(this.titleBarItems, editToolbarState.titleBarItems) && Intrinsics.areEqual(this.titleBarItemPair, editToolbarState.titleBarItemPair) && Intrinsics.areEqual(this.bottomBarItems, editToolbarState.bottomBarItems) && Intrinsics.areEqual(this.promptTitleBarViewMap, editToolbarState.promptTitleBarViewMap) && Intrinsics.areEqual(this.promptMusicView, editToolbarState.promptMusicView) && Intrinsics.areEqual(this.imLivePhotoIcon, editToolbarState.imLivePhotoIcon) && Intrinsics.areEqual(this.imLivePhotoText, editToolbarState.imLivePhotoText) && Intrinsics.areEqual(this.hideMoreEvent, editToolbarState.hideMoreEvent) && Intrinsics.areEqual(this.chooseMusicText, editToolbarState.chooseMusicText) && Intrinsics.areEqual(this.chooseMusicIcon, editToolbarState.chooseMusicIcon) && this.chooseMusicLoading == editToolbarState.chooseMusicLoading && Intrinsics.areEqual(this.hasChosenMusic, editToolbarState.hasChosenMusic) && Intrinsics.areEqual(this.chooseMusicHighlightAnim, editToolbarState.chooseMusicHighlightAnim) && Intrinsics.areEqual(this.autoEnhanceIcon, editToolbarState.autoEnhanceIcon) && Intrinsics.areEqual(this.autoEnhanceDescription, editToolbarState.autoEnhanceDescription) && Intrinsics.areEqual(this.autoEnhanceAnnouncement, editToolbarState.autoEnhanceAnnouncement) && Intrinsics.areEqual(this.addHashTagIndirect, editToolbarState.addHashTagIndirect) && Intrinsics.areEqual(this.addHashTagSet, editToolbarState.addHashTagSet) && Intrinsics.areEqual(this.removeHashTagIndirect, editToolbarState.removeHashTagIndirect) && Intrinsics.areEqual(this.disableNextStepFromOut, editToolbarState.disableNextStepFromOut) && Intrinsics.areEqual(this.showSmartVideoEntranceAnim, editToolbarState.showSmartVideoEntranceAnim) && this.isGuideBubbleShowing == editToolbarState.isGuideBubbleShowing && Intrinsics.areEqual(this.redPacketText, editToolbarState.redPacketText) && Intrinsics.areEqual(this.isBottomBarEnable, editToolbarState.isBottomBarEnable) && this.isEnterByToast == editToolbarState.isEnterByToast;
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        Boolean bool = this.backVisible;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.backTipVisible;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.backTipText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<C0S91> list = this.titleBarItems;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        JediPairEvent<List<C0S91>, Integer> jediPairEvent = this.titleBarItemPair;
        int iHashCode6 = (iHashCode5 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        List<C0S91> list2 = this.bottomBarItems;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<Integer, View> map = this.promptTitleBarViewMap;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        View view = this.promptMusicView;
        int iHashCode9 = (iHashCode8 + (view == null ? 0 : view.hashCode())) * 31;
        Drawable drawable = this.imLivePhotoIcon;
        int iHashCode10 = (iHashCode9 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str2 = this.imLivePhotoText;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.hideMoreEvent;
        int iHashCode12 = (iHashCode11 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        String str3 = this.chooseMusicText;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Drawable drawable2 = this.chooseMusicIcon;
        int iHashCode14 = (((iHashCode13 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31) + (this.chooseMusicLoading ? 1231 : 1237)) * 31;
        Boolean bool3 = this.hasChosenMusic;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.chooseMusicHighlightAnim;
        int iHashCode16 = (iHashCode15 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        Drawable drawable3 = this.autoEnhanceIcon;
        int iHashCode17 = (iHashCode16 + (drawable3 == null ? 0 : drawable3.hashCode())) * 31;
        String str4 = this.autoEnhanceDescription;
        int iHashCode18 = (iHashCode17 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.autoEnhanceAnnouncement;
        int iHashCode19 = (iHashCode18 + (str5 == null ? 0 : str5.hashCode())) * 31;
        JediPairEvent<Boolean, AVChallenge> jediPairEvent2 = this.addHashTagIndirect;
        int iHashCode20 = (iHashCode19 + (jediPairEvent2 == null ? 0 : jediPairEvent2.hashCode())) * 31;
        C693630R2o<AVChallenge> c693630R2o = this.addHashTagSet;
        int iHashCode21 = (iHashCode20 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<AVChallenge> c693630R2o2 = this.removeHashTagIndirect;
        int iHashCode22 = (iHashCode21 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        Boolean bool4 = this.disableNextStepFromOut;
        int iHashCode23 = (iHashCode22 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.showSmartVideoEntranceAnim;
        int iHashCode24 = (((iHashCode23 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31) + (this.isGuideBubbleShowing ? 1231 : 1237)) * 31;
        String str6 = this.redPacketText;
        int iHashCode25 = (iHashCode24 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool5 = this.isBottomBarEnable;
        return ((iHashCode25 + (bool5 != null ? bool5.hashCode() : 0)) * 31) + this.isEnterByToast;
    }

    public String toString() {
        return "EditToolbarState(ui=" + this.ui + ", backVisible=" + this.backVisible + ", backTipVisible=" + this.backTipVisible + ", backTipText=" + this.backTipText + ", titleBarItems=" + this.titleBarItems + ", titleBarItemPair=" + this.titleBarItemPair + ", bottomBarItems=" + this.bottomBarItems + ", promptTitleBarViewMap=" + this.promptTitleBarViewMap + ", promptMusicView=" + this.promptMusicView + ", imLivePhotoIcon=" + this.imLivePhotoIcon + ", imLivePhotoText=" + this.imLivePhotoText + ", hideMoreEvent=" + this.hideMoreEvent + ", chooseMusicText=" + this.chooseMusicText + ", chooseMusicIcon=" + this.chooseMusicIcon + ", chooseMusicLoading=" + this.chooseMusicLoading + ", hasChosenMusic=" + this.hasChosenMusic + ", chooseMusicHighlightAnim=" + this.chooseMusicHighlightAnim + ", autoEnhanceIcon=" + this.autoEnhanceIcon + ", autoEnhanceDescription=" + this.autoEnhanceDescription + ", autoEnhanceAnnouncement=" + this.autoEnhanceAnnouncement + ", addHashTagIndirect=" + this.addHashTagIndirect + ", addHashTagSet=" + this.addHashTagSet + ", removeHashTagIndirect=" + this.removeHashTagIndirect + ", disableNextStepFromOut=" + this.disableNextStepFromOut + ", showSmartVideoEntranceAnim=" + this.showSmartVideoEntranceAnim + ", isGuideBubbleShowing=" + this.isGuideBubbleShowing + ", redPacketText=" + this.redPacketText + ", isBottomBarEnable=" + this.isBottomBarEnable + ", isEnterByToast=" + this.isEnterByToast + ')';
    }

    public final JediPairEvent<Boolean, AVChallenge> getAddHashTagIndirect() {
        return this.addHashTagIndirect;
    }

    public final C693630R2o<AVChallenge> getAddHashTagSet() {
        return this.addHashTagSet;
    }

    public final String getAutoEnhanceAnnouncement() {
        return this.autoEnhanceAnnouncement;
    }

    public final String getAutoEnhanceDescription() {
        return this.autoEnhanceDescription;
    }

    public final Drawable getAutoEnhanceIcon() {
        return this.autoEnhanceIcon;
    }

    public final String getBackTipText() {
        return this.backTipText;
    }

    public final Boolean getBackTipVisible() {
        return this.backTipVisible;
    }

    public final Boolean getBackVisible() {
        return this.backVisible;
    }

    public final List<C0S91> getBottomBarItems() {
        return this.bottomBarItems;
    }

    public final JediUnitEvent getChooseMusicHighlightAnim() {
        return this.chooseMusicHighlightAnim;
    }

    public final Drawable getChooseMusicIcon() {
        return this.chooseMusicIcon;
    }

    public final boolean getChooseMusicLoading() {
        return this.chooseMusicLoading;
    }

    public final String getChooseMusicText() {
        return this.chooseMusicText;
    }

    public final Boolean getDisableNextStepFromOut() {
        return this.disableNextStepFromOut;
    }

    public final Boolean getHasChosenMusic() {
        return this.hasChosenMusic;
    }

    public final JediUnitEvent getHideMoreEvent() {
        return this.hideMoreEvent;
    }

    public final Drawable getImLivePhotoIcon() {
        return this.imLivePhotoIcon;
    }

    public final String getImLivePhotoText() {
        return this.imLivePhotoText;
    }

    public final View getPromptMusicView() {
        return this.promptMusicView;
    }

    public final Map<Integer, View> getPromptTitleBarViewMap() {
        return this.promptTitleBarViewMap;
    }

    public final String getRedPacketText() {
        return this.redPacketText;
    }

    public final C693630R2o<AVChallenge> getRemoveHashTagIndirect() {
        return this.removeHashTagIndirect;
    }

    public final JediUnitEvent getShowSmartVideoEntranceAnim() {
        return this.showSmartVideoEntranceAnim;
    }

    public final JediPairEvent<List<C0S91>, Integer> getTitleBarItemPair() {
        return this.titleBarItemPair;
    }

    public final List<C0S91> getTitleBarItems() {
        return this.titleBarItems;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final Boolean isBottomBarEnable() {
        return this.isBottomBarEnable;
    }

    public final int isEnterByToast() {
        return this.isEnterByToast;
    }

    public final boolean isGuideBubbleShowing() {
        return this.isGuideBubbleShowing;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditToolbarState(UI ui, Boolean bool, Boolean bool2, String str, List<C0S91> list, JediPairEvent<List<C0S91>, Integer> jediPairEvent, List<C0S91> list2, Map<Integer, View> map, View view, Drawable drawable, String str2, JediUnitEvent jediUnitEvent, String str3, Drawable drawable2, boolean z, Boolean bool3, JediUnitEvent jediUnitEvent2, Drawable drawable3, String str4, String str5, JediPairEvent<Boolean, AVChallenge> jediPairEvent2, C693630R2o<? extends AVChallenge> c693630R2o, C693630R2o<? extends AVChallenge> c693630R2o2, Boolean bool4, JediUnitEvent jediUnitEvent3, boolean z2, String str6, Boolean bool5, int i) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.backVisible = bool;
        this.backTipVisible = bool2;
        this.backTipText = str;
        this.titleBarItems = list;
        this.titleBarItemPair = jediPairEvent;
        this.bottomBarItems = list2;
        this.promptTitleBarViewMap = map;
        this.promptMusicView = view;
        this.imLivePhotoIcon = drawable;
        this.imLivePhotoText = str2;
        this.hideMoreEvent = jediUnitEvent;
        this.chooseMusicText = str3;
        this.chooseMusicIcon = drawable2;
        this.chooseMusicLoading = z;
        this.hasChosenMusic = bool3;
        this.chooseMusicHighlightAnim = jediUnitEvent2;
        this.autoEnhanceIcon = drawable3;
        this.autoEnhanceDescription = str4;
        this.autoEnhanceAnnouncement = str5;
        this.addHashTagIndirect = jediPairEvent2;
        this.addHashTagSet = c693630R2o;
        this.removeHashTagIndirect = c693630R2o2;
        this.disableNextStepFromOut = bool4;
        this.showSmartVideoEntranceAnim = jediUnitEvent3;
        this.isGuideBubbleShowing = z2;
        this.redPacketText = str6;
        this.isBottomBarEnable = bool5;
        this.isEnterByToast = i;
    }
}
