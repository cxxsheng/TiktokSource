package com.ss.android.ugc.aweme.sticker;

import X.C0JXB;
import X.C0JXF;
import X.C0JXG;
import X.C0JXK;
import X.InterfaceC500110Jcc;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes5.dex */
public interface IStickerViewService {
    void addStickersWithModel(AppCompatActivity appCompatActivity, FrameLayout frameLayout, List<Effect> list, boolean z, boolean z2, String str);

    Observable<List<Effect>> getCategoryStickerList(String str);

    String getFaceTrackPath();

    Observable<List<String>> getStickerCategoryList();

    String getStickerFilePath(IStickerService.FaceSticker faceSticker);

    void hideStickerView();

    void initLiveModuleIfNeeded(AppCompatActivity appCompatActivity, String str);

    boolean isShowStickerView();

    void release();

    void removeStickerFilter(C0JXK c0jxk);

    void setOnGameStateChangeListener(C0JXB c0jxb);

    void setPixelLoopDataAndUpdateUI(List<Pair<String, Boolean>> list, int i);

    void setPixelLoopLiveStickerPresenterProcessor(C0JXG c0jxg);

    void setStickerFilter(C0JXK c0jxk);

    void setStickerMobHelper(C0JXF c0jxf);

    void showStickerView(AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, InterfaceC500110Jcc interfaceC500110Jcc);

    void showStickerView(AppCompatActivity appCompatActivity, String str, FrameLayout frameLayout, InterfaceC500110Jcc interfaceC500110Jcc);

    void supplementInteractStickerStructs(BaseShortVideoContext baseShortVideoContext, Aweme aweme);
}
