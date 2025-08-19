package com.ss.android.ugc.aweme.editSticker.text;

import X.C693630R2o;
import X.C744010T0i;
import X.InterfaceC727720SZr;
import X.InterfaceC727730SZs;
import X.InterfaceC744180T0z;
import android.view.View;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditTextStickerViewState implements State {
    public final JediPairEvent<TextStickerData, Boolean> addSticker;
    public final C693630R2o<Function2<C744010T0i, C744010T0i, Unit>> changeToTopListener;
    public final JediUnitEvent dismissHitText;
    public final C693630R2o<View.OnClickListener> guideListener;
    public final JediBooleanEvent guideViewVisibility;
    public final boolean inTimeEditView;
    public final TextStickerData initTextStickerData;
    public final List<TextStickerData> initTextStickerDataList;
    public final float mediaHeight;
    public final float mediaWidth;
    public final C693630R2o<Function1<C744010T0i, Unit>> readTextClickListener;
    public final JediUnitEvent reloadStickerEvent;
    public final JediUnitEvent removeAllStickerEvent;
    public final JediUnitEvent resetGuideViewVisibilityEvent;
    public final JediUnitEvent restoreReadTextEvent;
    public final C693630R2o<C744010T0i> showInputView;
    public final C693630R2o<C744010T0i> sticker2Top;
    public final C693630R2o<Pair<Integer, Integer>> targetCanvasSize;
    public final C693630R2o<InterfaceC744180T0z> textStickerEditListener;
    public final C693630R2o<InterfaceC727720SZr> textStickerListener;
    public final C693630R2o<InterfaceC727730SZs> textStickerMob;
    public final C693630R2o<Function1<C744010T0i, Unit>> timeClickListener;
    public final JediUnitEvent updateLayoutSizeEvent;
    public final Integer updateTextStickerTime;

    public final EditTextStickerViewState copy(boolean z, C693630R2o<? extends C744010T0i> c693630R2o, JediUnitEvent jediUnitEvent, JediPairEvent<TextStickerData, Boolean> jediPairEvent, C693630R2o<? extends View.OnClickListener> c693630R2o2, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, C693630R2o<? extends InterfaceC727720SZr> c693630R2o3, C693630R2o<? extends Function2<? super C744010T0i, ? super C744010T0i, Unit>> c693630R2o4, C693630R2o<? extends InterfaceC744180T0z> c693630R2o5, C693630R2o<? extends Function1<? super C744010T0i, Unit>> c693630R2o6, C693630R2o<? extends Function1<? super C744010T0i, Unit>> c693630R2o7, C693630R2o<? extends InterfaceC727730SZs> c693630R2o8, C693630R2o<Pair<Integer, Integer>> c693630R2o9, C693630R2o<? extends C744010T0i> c693630R2o10, JediUnitEvent jediUnitEvent4, JediUnitEvent jediUnitEvent5, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent6, TextStickerData textStickerData, float f, float f2, Integer num, List<TextStickerData> list) {
        return new EditTextStickerViewState(z, c693630R2o, jediUnitEvent, jediPairEvent, c693630R2o2, jediUnitEvent2, jediUnitEvent3, c693630R2o3, c693630R2o4, c693630R2o5, c693630R2o6, c693630R2o7, c693630R2o8, c693630R2o9, c693630R2o10, jediUnitEvent4, jediUnitEvent5, jediBooleanEvent, jediUnitEvent6, textStickerData, f, f2, num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTextStickerViewState)) {
            return false;
        }
        EditTextStickerViewState editTextStickerViewState = (EditTextStickerViewState) obj;
        return this.inTimeEditView == editTextStickerViewState.inTimeEditView && Intrinsics.areEqual(this.sticker2Top, editTextStickerViewState.sticker2Top) && Intrinsics.areEqual(this.dismissHitText, editTextStickerViewState.dismissHitText) && Intrinsics.areEqual(this.addSticker, editTextStickerViewState.addSticker) && Intrinsics.areEqual(this.guideListener, editTextStickerViewState.guideListener) && Intrinsics.areEqual(this.reloadStickerEvent, editTextStickerViewState.reloadStickerEvent) && Intrinsics.areEqual(this.restoreReadTextEvent, editTextStickerViewState.restoreReadTextEvent) && Intrinsics.areEqual(this.textStickerListener, editTextStickerViewState.textStickerListener) && Intrinsics.areEqual(this.changeToTopListener, editTextStickerViewState.changeToTopListener) && Intrinsics.areEqual(this.textStickerEditListener, editTextStickerViewState.textStickerEditListener) && Intrinsics.areEqual(this.timeClickListener, editTextStickerViewState.timeClickListener) && Intrinsics.areEqual(this.readTextClickListener, editTextStickerViewState.readTextClickListener) && Intrinsics.areEqual(this.textStickerMob, editTextStickerViewState.textStickerMob) && Intrinsics.areEqual(this.targetCanvasSize, editTextStickerViewState.targetCanvasSize) && Intrinsics.areEqual(this.showInputView, editTextStickerViewState.showInputView) && Intrinsics.areEqual(this.removeAllStickerEvent, editTextStickerViewState.removeAllStickerEvent) && Intrinsics.areEqual(this.updateLayoutSizeEvent, editTextStickerViewState.updateLayoutSizeEvent) && Intrinsics.areEqual(this.guideViewVisibility, editTextStickerViewState.guideViewVisibility) && Intrinsics.areEqual(this.resetGuideViewVisibilityEvent, editTextStickerViewState.resetGuideViewVisibilityEvent) && Intrinsics.areEqual(this.initTextStickerData, editTextStickerViewState.initTextStickerData) && Float.compare(this.mediaWidth, editTextStickerViewState.mediaWidth) == 0 && Float.compare(this.mediaHeight, editTextStickerViewState.mediaHeight) == 0 && Intrinsics.areEqual(this.updateTextStickerTime, editTextStickerViewState.updateTextStickerTime) && Intrinsics.areEqual(this.initTextStickerDataList, editTextStickerViewState.initTextStickerDataList);
    }

    public int hashCode() {
        int i = (this.inTimeEditView ? 1231 : 1237) * 31;
        C693630R2o<C744010T0i> c693630R2o = this.sticker2Top;
        int iHashCode = (i + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.dismissHitText;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediPairEvent<TextStickerData, Boolean> jediPairEvent = this.addSticker;
        int iHashCode3 = (iHashCode2 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        C693630R2o<View.OnClickListener> c693630R2o2 = this.guideListener;
        int iHashCode4 = (iHashCode3 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.reloadStickerEvent;
        int iHashCode5 = (iHashCode4 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.restoreReadTextEvent;
        int iHashCode6 = (iHashCode5 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31;
        C693630R2o<InterfaceC727720SZr> c693630R2o3 = this.textStickerListener;
        int iHashCode7 = (iHashCode6 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Function2<C744010T0i, C744010T0i, Unit>> c693630R2o4 = this.changeToTopListener;
        int iHashCode8 = (iHashCode7 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<InterfaceC744180T0z> c693630R2o5 = this.textStickerEditListener;
        int iHashCode9 = (iHashCode8 + (c693630R2o5 == null ? 0 : c693630R2o5.hashCode())) * 31;
        C693630R2o<Function1<C744010T0i, Unit>> c693630R2o6 = this.timeClickListener;
        int iHashCode10 = (iHashCode9 + (c693630R2o6 == null ? 0 : c693630R2o6.hashCode())) * 31;
        C693630R2o<Function1<C744010T0i, Unit>> c693630R2o7 = this.readTextClickListener;
        int iHashCode11 = (iHashCode10 + (c693630R2o7 == null ? 0 : c693630R2o7.hashCode())) * 31;
        C693630R2o<InterfaceC727730SZs> c693630R2o8 = this.textStickerMob;
        int iHashCode12 = (iHashCode11 + (c693630R2o8 == null ? 0 : c693630R2o8.hashCode())) * 31;
        C693630R2o<Pair<Integer, Integer>> c693630R2o9 = this.targetCanvasSize;
        int iHashCode13 = (iHashCode12 + (c693630R2o9 == null ? 0 : c693630R2o9.hashCode())) * 31;
        C693630R2o<C744010T0i> c693630R2o10 = this.showInputView;
        int iHashCode14 = (iHashCode13 + (c693630R2o10 == null ? 0 : c693630R2o10.hashCode())) * 31;
        JediUnitEvent jediUnitEvent4 = this.removeAllStickerEvent;
        int iHashCode15 = (iHashCode14 + (jediUnitEvent4 == null ? 0 : jediUnitEvent4.hashCode())) * 31;
        JediUnitEvent jediUnitEvent5 = this.updateLayoutSizeEvent;
        int iHashCode16 = (iHashCode15 + (jediUnitEvent5 == null ? 0 : jediUnitEvent5.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.guideViewVisibility;
        int iHashCode17 = (iHashCode16 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent6 = this.resetGuideViewVisibilityEvent;
        int iHashCode18 = (iHashCode17 + (jediUnitEvent6 == null ? 0 : jediUnitEvent6.hashCode())) * 31;
        TextStickerData textStickerData = this.initTextStickerData;
        int iHashCode19 = (((((iHashCode18 + (textStickerData == null ? 0 : textStickerData.hashCode())) * 31) + Float.floatToIntBits(this.mediaWidth)) * 31) + Float.floatToIntBits(this.mediaHeight)) * 31;
        Integer num = this.updateTextStickerTime;
        int iHashCode20 = (iHashCode19 + (num == null ? 0 : num.hashCode())) * 31;
        List<TextStickerData> list = this.initTextStickerDataList;
        return iHashCode20 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EditTextStickerViewState(inTimeEditView=" + this.inTimeEditView + ", sticker2Top=" + this.sticker2Top + ", dismissHitText=" + this.dismissHitText + ", addSticker=" + this.addSticker + ", guideListener=" + this.guideListener + ", reloadStickerEvent=" + this.reloadStickerEvent + ", restoreReadTextEvent=" + this.restoreReadTextEvent + ", textStickerListener=" + this.textStickerListener + ", changeToTopListener=" + this.changeToTopListener + ", textStickerEditListener=" + this.textStickerEditListener + ", timeClickListener=" + this.timeClickListener + ", readTextClickListener=" + this.readTextClickListener + ", textStickerMob=" + this.textStickerMob + ", targetCanvasSize=" + this.targetCanvasSize + ", showInputView=" + this.showInputView + ", removeAllStickerEvent=" + this.removeAllStickerEvent + ", updateLayoutSizeEvent=" + this.updateLayoutSizeEvent + ", guideViewVisibility=" + this.guideViewVisibility + ", resetGuideViewVisibilityEvent=" + this.resetGuideViewVisibilityEvent + ", initTextStickerData=" + this.initTextStickerData + ", mediaWidth=" + this.mediaWidth + ", mediaHeight=" + this.mediaHeight + ", updateTextStickerTime=" + this.updateTextStickerTime + ", initTextStickerDataList=" + this.initTextStickerDataList + ')';
    }

    public final JediPairEvent<TextStickerData, Boolean> getAddSticker() {
        return this.addSticker;
    }

    public final C693630R2o<Function2<C744010T0i, C744010T0i, Unit>> getChangeToTopListener() {
        return this.changeToTopListener;
    }

    public final JediUnitEvent getDismissHitText() {
        return this.dismissHitText;
    }

    public final C693630R2o<View.OnClickListener> getGuideListener() {
        return this.guideListener;
    }

    public final JediBooleanEvent getGuideViewVisibility() {
        return this.guideViewVisibility;
    }

    public final boolean getInTimeEditView() {
        return this.inTimeEditView;
    }

    public final TextStickerData getInitTextStickerData() {
        return this.initTextStickerData;
    }

    public final List<TextStickerData> getInitTextStickerDataList() {
        return this.initTextStickerDataList;
    }

    public final float getMediaHeight() {
        return this.mediaHeight;
    }

    public final float getMediaWidth() {
        return this.mediaWidth;
    }

    public final C693630R2o<Function1<C744010T0i, Unit>> getReadTextClickListener() {
        return this.readTextClickListener;
    }

    public final JediUnitEvent getReloadStickerEvent() {
        return this.reloadStickerEvent;
    }

    public final JediUnitEvent getRemoveAllStickerEvent() {
        return this.removeAllStickerEvent;
    }

    public final JediUnitEvent getResetGuideViewVisibilityEvent() {
        return this.resetGuideViewVisibilityEvent;
    }

    public final JediUnitEvent getRestoreReadTextEvent() {
        return this.restoreReadTextEvent;
    }

    public final C693630R2o<C744010T0i> getShowInputView() {
        return this.showInputView;
    }

    public final C693630R2o<C744010T0i> getSticker2Top() {
        return this.sticker2Top;
    }

    public final C693630R2o<Pair<Integer, Integer>> getTargetCanvasSize() {
        return this.targetCanvasSize;
    }

    public final C693630R2o<InterfaceC744180T0z> getTextStickerEditListener() {
        return this.textStickerEditListener;
    }

    public final C693630R2o<InterfaceC727720SZr> getTextStickerListener() {
        return this.textStickerListener;
    }

    public final C693630R2o<InterfaceC727730SZs> getTextStickerMob() {
        return this.textStickerMob;
    }

    public final C693630R2o<Function1<C744010T0i, Unit>> getTimeClickListener() {
        return this.timeClickListener;
    }

    public final JediUnitEvent getUpdateLayoutSizeEvent() {
        return this.updateLayoutSizeEvent;
    }

    public final Integer getUpdateTextStickerTime() {
        return this.updateTextStickerTime;
    }

    public EditTextStickerViewState() {
        this(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditTextStickerViewState(boolean z, C693630R2o<? extends C744010T0i> c693630R2o, JediUnitEvent jediUnitEvent, JediPairEvent<TextStickerData, Boolean> jediPairEvent, C693630R2o<? extends View.OnClickListener> c693630R2o2, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, C693630R2o<? extends InterfaceC727720SZr> c693630R2o3, C693630R2o<? extends Function2<? super C744010T0i, ? super C744010T0i, Unit>> c693630R2o4, C693630R2o<? extends InterfaceC744180T0z> c693630R2o5, C693630R2o<? extends Function1<? super C744010T0i, Unit>> c693630R2o6, C693630R2o<? extends Function1<? super C744010T0i, Unit>> c693630R2o7, C693630R2o<? extends InterfaceC727730SZs> c693630R2o8, C693630R2o<Pair<Integer, Integer>> c693630R2o9, C693630R2o<? extends C744010T0i> c693630R2o10, JediUnitEvent jediUnitEvent4, JediUnitEvent jediUnitEvent5, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent6, TextStickerData textStickerData, float f, float f2, Integer num, List<TextStickerData> list) {
        this.inTimeEditView = z;
        this.sticker2Top = c693630R2o;
        this.dismissHitText = jediUnitEvent;
        this.addSticker = jediPairEvent;
        this.guideListener = c693630R2o2;
        this.reloadStickerEvent = jediUnitEvent2;
        this.restoreReadTextEvent = jediUnitEvent3;
        this.textStickerListener = c693630R2o3;
        this.changeToTopListener = c693630R2o4;
        this.textStickerEditListener = c693630R2o5;
        this.timeClickListener = c693630R2o6;
        this.readTextClickListener = c693630R2o7;
        this.textStickerMob = c693630R2o8;
        this.targetCanvasSize = c693630R2o9;
        this.showInputView = c693630R2o10;
        this.removeAllStickerEvent = jediUnitEvent4;
        this.updateLayoutSizeEvent = jediUnitEvent5;
        this.guideViewVisibility = jediBooleanEvent;
        this.resetGuideViewVisibilityEvent = jediUnitEvent6;
        this.initTextStickerData = textStickerData;
        this.mediaWidth = f;
        this.mediaHeight = f2;
        this.updateTextStickerTime = num;
        this.initTextStickerDataList = list;
    }
}
