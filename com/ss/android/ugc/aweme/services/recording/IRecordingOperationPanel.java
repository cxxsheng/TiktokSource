package com.ss.android.ugc.aweme.services.recording;

import X.InterfaceC2352261Gvl;
import X.InterfaceC694530R6a;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.framework.services.IStickerService;

/* loaded from: classes48.dex */
public interface IRecordingOperationPanel {
    SimpleDraweeView backgroundView();

    void closeRecording();

    InterfaceC694530R6a filterModule();

    FragmentManager fragmentManager();

    int getCameraPos();

    Lifecycle getLifecycle();

    void onGameStickerChosen(IStickerService.FaceSticker faceSticker, String str);

    void onHidePanel(String str);

    void onShowPanel(String str);

    void onStickerCancel(IStickerService.FaceSticker faceSticker, String str);

    void onStickerChosen(IStickerService.FaceSticker faceSticker, String str);

    void setCameraPos(int i);

    void updateLiveBackgroundView();

    InterfaceC2352261Gvl videoRecorder();
}
