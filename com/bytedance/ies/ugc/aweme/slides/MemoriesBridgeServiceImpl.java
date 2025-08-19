package com.bytedance.ies.ugc.aweme.slides;

import X.InterfaceC1387880m6x;
import android.app.Activity;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MemoriesBridgeServiceImpl implements InterfaceC1387880m6x {
    public static final MemoriesBridgeServiceImpl LIZ = new MemoriesBridgeServiceImpl();

    @Override // X.InterfaceC1387880m6x
    public final void LIZIZ() {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            return;
        }
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(mainActivity, new NoticeBiz() { // from class: X.18Ok
        });
        builder.setLeftTitle("可在私密下查看往年今日");
        builder.setRightTitle("去看看");
        builder.setDuration(PageSessionHandleDelay.DEFAULT);
        builder.setOutsideTouchable(true);
        builder.setLeftIconAttrs(AFLambdaS387S0000000_29.get$arr$(20));
        builder.setRightTextAttrs(AFLambdaS356S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(36));
        builder.setRightAction(new ALambdaS904S0100000_20(mainActivity, 89));
        builder.build().show();
    }

    @Override // X.InterfaceC1387880m6x
    public final boolean LIZ(CoverImageView view, Pair imgSize, Pair targetSize) {
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imgSize, "imgSize");
        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
        int iIntValue = ((Number) targetSize.getFirst()).intValue();
        int iIntValue2 = ((Number) targetSize.getSecond()).intValue();
        HorizonScaleType horizonScaleType = HorizonScaleType.AUTO_MODE;
        float fIntValue = ((Number) imgSize.getFirst()).intValue() / ((Number) imgSize.getSecond()).intValue();
        if (Math.abs(fIntValue - 0.5625f) < 0.01f) {
            f = fIntValue + 0.01f;
        } else {
            f = 0.5625f;
        }
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return SlidesUtils.LJI(view, iIntValue2, iIntValue, ((Number) imgSize.getSecond()).intValue(), ((Number) imgSize.getFirst()).intValue(), 0, f, horizonScaleType, view.getContext().getResources().getConfiguration().orientation);
        }
        return SlidesUtils.LJFF(view, iIntValue2, iIntValue, ((Number) imgSize.getSecond()).intValue(), ((Number) imgSize.getFirst()).intValue(), f, horizonScaleType, 256);
    }
}
