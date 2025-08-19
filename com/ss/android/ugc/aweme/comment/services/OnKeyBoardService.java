package com.ss.android.ugc.aweme.comment.services;

import X.InterfaceC1055830dTO;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class OnKeyBoardService implements InterfaceC1055830dTO {
    public void LIZ(boolean z) {
    }

    public void LIZIZ(int i, String str) {
    }

    public void LIZJ(String str) {
    }

    public void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
    }

    public void LJ(boolean z, CommentMobParameters commentMobParameters) {
    }

    public void LJFF(int[] location) {
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // X.InterfaceC1055830dTO
    public String getTag() {
        return "commentInputManager_keyboard";
    }

    public void onClickPublishInternal(ClickPublishParams clickPublishParams) {
        Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
    }

    public void onKeyboardDialogPreShow(boolean z) {
    }

    public void onKeyboardFullscreenChange(boolean z) {
    }
}
