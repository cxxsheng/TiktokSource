package com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku;

import X.C0XAI;
import Y.AObjectS148S0100000_8;
import Y.AObjectS149S0100000_9;
import Y.AObjectS158S0100000_20;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MLChannelDanmakuConvert implements IDanmakuQModelCovert<MLChannelPlayableCardModel> {
    public static volatile MLChannelDanmakuConvert LIZ;

    public static MLChannelDanmakuConvert LIZIZ() {
        if (LIZ == null) {
            synchronized (MLChannelDanmakuConvert.class) {
                if (LIZ == null) {
                    LIZ = new MLChannelDanmakuConvert();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert
    public final Class<MLChannelPlayableCardModel> h5() {
        return MLChannelPlayableCardModel.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert
    public final C0XAI LIZ(final QContext qContext, QModel qModel) {
        final MLChannelPlayableCardModel source = (MLChannelPlayableCardModel) qModel;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C0XAI(qContext, source) { // from class: X.0tLg
            public final Aweme a;
            public final /* synthetic */ MLChannelPlayableCardModel b;
            public final /* synthetic */ QContext c;

            @Override // X.C0XAI
            public final void LJIIIZ() {
            }

            @Override // X.C0XAI
            public final int RM0() {
                return 0;
            }

            @Override // X.C0XAI
            public final void Z10(Rect rect) {
                Intrinsics.checkNotNullParameter(rect, "rect");
            }

            @Override // X.C0XAI
            public final String cy0() {
                return "";
            }

            @Override // X.C0XAI
            public final boolean eW0() {
                return false;
            }

            @Override // X.C0XAI
            public final String getEventType() {
                return "homepage_mediumvideo";
            }

            @Override // X.C0XAI
            public final Fragment getFragment() {
                return null;
            }

            @Override // X.C0XAI
            public final Map<String, String> getMobExtra() {
                return null;
            }

            @Override // X.C0XAI
            public final int getPageType() {
                return 40000;
            }

            @Override // X.C0XAI
            public final String getPreviousPage() {
                return "";
            }

            @Override // X.C0XAI
            public final String getSourceId() {
                return null;
            }

            @Override // X.C0XAI
            public final String ha1() {
                return "";
            }

            @Override // X.C0XAI
            public final boolean isLandScape() {
                return false;
            }

            @Override // X.C0XAI
            public final boolean lb1() {
                return false;
            }

            @Override // X.C0XAI, com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 3;
            }

            @Override // X.C0XAI
            public final void tryResumePlay() {
            }

            @Override // X.C0XAI
            public final DanmakuParam x71() {
                return null;
            }

            @Override // X.C0XAI
            public final Boolean CU() {
                return Boolean.FALSE;
            }

            @Override // X.C0XAI
            public final QModel Lk1() {
                return this.b;
            }

            @Override // X.C0XAI
            public final Aweme getAweme() {
                return this.a;
            }

            @Override // X.C0XAI
            public final Fragment LJJLIL() {
                return this.c.getFragment();
            }

            @Override // X.C0XAI
            public final FragmentActivity getActivity() {
                return this.c.activity();
            }

            @Override // X.C0XAI
            public final ISimPlayer LLIIJLIL() {
                C1690690tzM.LIZJ().getClass();
                return DPlayerFeedUtilsKt.LJI();
            }

            @Override // X.C0XAI
            public final boolean isValid() {
                Fragment fragment = this.c.getFragment();
                if (fragment == null || !fragment.isAdded() || fragment.getActivity() == null) {
                    return false;
                }
                return true;
            }

            @Override // X.C0XAI
            public final boolean rK() {
                MutableLiveData<Boolean> mutableLiveData;
                Boolean value;
                C0YXE c0yxe = (C0YXE) this.c.vmOfManager(C0YXE.class);
                if (c0yxe != null && (mutableLiveData = c0yxe.b) != null && (value = mutableLiveData.getValue()) != null) {
                    return value.booleanValue();
                }
                return false;
            }

            @Override // X.C0XAI
            public final boolean isPlaying() {
                ISimPlayer.IPlayState playState;
                String sourceId;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                SimVideoUrlModel simVideoUrlModelLJJIII;
                ISimPlayer iSimPlayerLLIIJLIL = LLIIJLIL();
                if (iSimPlayerLLIIJLIL != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPlaying()) {
                    ISimPlayer iSimPlayerLLIIJLIL2 = LLIIJLIL();
                    if (iSimPlayerLLIIJLIL2 != null && (videoInfoProvider = iSimPlayerLLIIJLIL2.getVideoInfoProvider()) != null && (simVideoUrlModelLJJIII = videoInfoProvider.LJJIII()) != null) {
                        sourceId = simVideoUrlModelLJJIII.getSourceId();
                    } else {
                        sourceId = null;
                    }
                    if (Intrinsics.areEqual(sourceId, this.a.getAid())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C0XAI
            public final void jc1(Rect rect) {
                Intrinsics.checkNotNullParameter(rect, "rect");
            }

            {
                this.b = source;
                this.a = source.a;
            }

            @Override // X.C0XAI
            public final void DG0(Fragment lifecycleOwner, C01WW observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void Sw0(LifecycleOwner lifecycleOwner, View.OnLayoutChangeListener layoutChangeListener) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(layoutChangeListener, "layoutChangeListener");
            }

            @Override // X.C0XAI
            public final void TL0(LifecycleOwner lifecycleOwner, AObjectS148S0100000_8 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void Wb1(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void XM0(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void nY0(Fragment lifecycleOwner, AObjectS149S0100000_9 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            @Deprecated(message = "Only for danmaku alphaPlayer activity. Use subscribePagePauseEvent instead.")
            public final void vR(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void Me1(Fragment lifecycleOwner, AObjectS158S0100000_20 observer) {
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                C0YXE c0yxe = (C0YXE) this.c.vmOfManager(C0YXE.class);
                if (c0yxe != null && (mutableLiveData = c0yxe.b) != null) {
                    mutableLiveData.observe(lifecycleOwner, observer);
                }
            }

            @Override // X.C0XAI
            public final void wA0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                C0YXE c0yxe = (C0YXE) this.c.vmOfManager(C0YXE.class);
                if (c0yxe != null && (mutableLiveData = c0yxe.b) != null) {
                    mutableLiveData.observe(lifecycleOwner, observer);
                }
            }
        };
    }
}
