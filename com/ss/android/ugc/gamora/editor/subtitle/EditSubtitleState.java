package com.ss.android.ugc.gamora.editor.subtitle;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditSubtitleState extends UiState {
    public final boolean canTranslateIntoMandarin;
    public final boolean isUsingMandarin;
    public final String language;
    public final List<UtteranceWithWords> recognizeSuccess;
    public final JediUnitEvent removeSubtitleEvent;
    public final boolean requestUploadAuthKeyState;
    public final JediUnitEvent showExitUi;
    public final Function1<Boolean, Unit> showRetryUi;
    public final boolean submitState;
    public final List<UtteranceWithWords> translateSuccess;
    public final UI ui;
    public final boolean uploadState;

    public final EditSubtitleState copy(UI ui, JediUnitEvent jediUnitEvent, Function1<? super Boolean, Unit> function1, boolean z, boolean z2, boolean z3, JediUnitEvent jediUnitEvent2, List<UtteranceWithWords> recognizeSuccess, List<UtteranceWithWords> translateSuccess, boolean z4, boolean z5, String str) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(recognizeSuccess, "recognizeSuccess");
        Intrinsics.checkNotNullParameter(translateSuccess, "translateSuccess");
        return new EditSubtitleState(ui, jediUnitEvent, function1, z, z2, z3, jediUnitEvent2, recognizeSuccess, translateSuccess, z4, z5, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditSubtitleState)) {
            return false;
        }
        EditSubtitleState editSubtitleState = (EditSubtitleState) obj;
        return Intrinsics.areEqual(this.ui, editSubtitleState.ui) && Intrinsics.areEqual(this.showExitUi, editSubtitleState.showExitUi) && Intrinsics.areEqual(this.showRetryUi, editSubtitleState.showRetryUi) && this.requestUploadAuthKeyState == editSubtitleState.requestUploadAuthKeyState && this.uploadState == editSubtitleState.uploadState && this.submitState == editSubtitleState.submitState && Intrinsics.areEqual(this.removeSubtitleEvent, editSubtitleState.removeSubtitleEvent) && Intrinsics.areEqual(this.recognizeSuccess, editSubtitleState.recognizeSuccess) && Intrinsics.areEqual(this.translateSuccess, editSubtitleState.translateSuccess) && this.canTranslateIntoMandarin == editSubtitleState.canTranslateIntoMandarin && this.isUsingMandarin == editSubtitleState.isUsingMandarin && Intrinsics.areEqual(this.language, editSubtitleState.language);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.showExitUi;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.showRetryUi;
        int iHashCode3 = (((((((iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31) + (this.requestUploadAuthKeyState ? 1231 : 1237)) * 31) + (this.uploadState ? 1231 : 1237)) * 31) + (this.submitState ? 1231 : 1237)) * 31;
        JediUnitEvent jediUnitEvent2 = this.removeSubtitleEvent;
        int iHashCode4 = (((((((((iHashCode3 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31) + this.recognizeSuccess.hashCode()) * 31) + this.translateSuccess.hashCode()) * 31) + (this.canTranslateIntoMandarin ? 1231 : 1237)) * 31) + (this.isUsingMandarin ? 1231 : 1237)) * 31;
        String str = this.language;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "EditSubtitleState(ui=" + this.ui + ", showExitUi=" + this.showExitUi + ", showRetryUi=" + this.showRetryUi + ", requestUploadAuthKeyState=" + this.requestUploadAuthKeyState + ", uploadState=" + this.uploadState + ", submitState=" + this.submitState + ", removeSubtitleEvent=" + this.removeSubtitleEvent + ", recognizeSuccess=" + this.recognizeSuccess + ", translateSuccess=" + this.translateSuccess + ", canTranslateIntoMandarin=" + this.canTranslateIntoMandarin + ", isUsingMandarin=" + this.isUsingMandarin + ", language=" + this.language + ')';
    }

    public final boolean getCanTranslateIntoMandarin() {
        return this.canTranslateIntoMandarin;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final List<UtteranceWithWords> getRecognizeSuccess() {
        return this.recognizeSuccess;
    }

    public final JediUnitEvent getRemoveSubtitleEvent() {
        return this.removeSubtitleEvent;
    }

    public final boolean getRequestUploadAuthKeyState() {
        return this.requestUploadAuthKeyState;
    }

    public final JediUnitEvent getShowExitUi() {
        return this.showExitUi;
    }

    public final Function1<Boolean, Unit> getShowRetryUi() {
        return this.showRetryUi;
    }

    public final boolean getSubmitState() {
        return this.submitState;
    }

    public final List<UtteranceWithWords> getTranslateSuccess() {
        return this.translateSuccess;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final boolean getUploadState() {
        return this.uploadState;
    }

    public final boolean isUsingMandarin() {
        return this.isUsingMandarin;
    }

    public EditSubtitleState() {
        this(new C693740R2z(), null, null, false, false, false, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false, false, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditSubtitleState(UI ui, JediUnitEvent jediUnitEvent, Function1<? super Boolean, Unit> function1, boolean z, boolean z2, boolean z3, JediUnitEvent jediUnitEvent2, List<UtteranceWithWords> recognizeSuccess, List<UtteranceWithWords> translateSuccess, boolean z4, boolean z5, String str) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(recognizeSuccess, "recognizeSuccess");
        Intrinsics.checkNotNullParameter(translateSuccess, "translateSuccess");
        this.ui = ui;
        this.showExitUi = jediUnitEvent;
        this.showRetryUi = function1;
        this.requestUploadAuthKeyState = z;
        this.uploadState = z2;
        this.submitState = z3;
        this.removeSubtitleEvent = jediUnitEvent2;
        this.recognizeSuccess = recognizeSuccess;
        this.translateSuccess = translateSuccess;
        this.canTranslateIntoMandarin = z4;
        this.isUsingMandarin = z5;
        this.language = str;
    }
}
