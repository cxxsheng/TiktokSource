package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control;

import X.C09FV;
import X.C09G0;
import X.C09HI;
import X.C2383509Fm;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes45.dex */
public final class BottomPlayerMutePresenter extends C09FV {
    public final DuxImageView b0() {
        return (DuxImageView) getQuery().find(R.id.q11).viewNullable();
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        MutableStateFlow<Boolean> mutableStateFlow;
        MutableLiveData<Boolean> mutableLiveData;
        DuxImageView duxImageViewB0;
        String str;
        MutableStateFlow<Boolean> mutableStateFlow2;
        Intrinsics.checkNotNullParameter(model, "model");
        LVTPlayerViewModel lVTPlayerViewModelV = V();
        MutableLiveData<Long> mutableLiveData2 = null;
        if (lVTPlayerViewModelV != null) {
            mutableStateFlow = lVTPlayerViewModelV.a;
        } else {
            mutableStateFlow = null;
        }
        Z(mutableStateFlow, new BottomPlayerMutePresenter$onBindInner$1(this, null));
        DuxImageView duxImageViewB02 = b0();
        if (duxImageViewB02 != null) {
            LVTPlayerViewModel lVTPlayerViewModelV2 = V();
            if (lVTPlayerViewModelV2 != null && (mutableStateFlow2 = lVTPlayerViewModelV2.a) != null && mutableStateFlow2.getValue().booleanValue()) {
                str = "取消静音";
            } else {
                str = "静音";
            }
            duxImageViewB02.setContentDescription(str);
        }
        DuxImageView duxImageViewB03 = b0();
        if (duxImageViewB03 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageViewB03, new ACListenerS42S0100000_4(this, 416));
        }
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            mutableLiveData = holderRootVMU.c;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 219));
        HolderRootVM holderRootVMU2 = U();
        if (holderRootVMU2 != null) {
            mutableLiveData2 = holderRootVMU2.j;
        }
        X(mutableLiveData2, new AObjectS144S0100000_4(this, 220));
        c0(false);
        if (LVTheaterLargeFontAdaptationExp.LIZ() && (duxImageViewB0 = b0()) != null) {
            ViewGroup.LayoutParams layoutParams = duxImageViewB0.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = DuxUnitExtensionKt.LJ(20);
                layoutParams.height = DuxUnitExtensionKt.LJ(20);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageViewB0, layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    public final void c0(boolean z) {
        MutableStateFlow<Boolean> mutableStateFlow;
        boolean zBooleanValue;
        String strValueOf;
        String str;
        String str2;
        Aweme aweme;
        MutableStateFlow<Boolean> mutableStateFlow2;
        MutableStateFlow<Boolean> mutableStateFlow3;
        if (z) {
            DuxImageView duxImageViewB0 = b0();
            if (duxImageViewB0 == null || duxImageViewB0.getVisibility() != 0) {
                LVTPlayerViewModel lVTPlayerViewModelV = V();
                if (lVTPlayerViewModelV != null && (mutableStateFlow2 = lVTPlayerViewModelV.a) != null) {
                    zBooleanValue = mutableStateFlow2.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recommend_mute_");
                C2383509Fm c2383509Fm = this.b;
                if (c2383509Fm == null || (aweme = c2383509Fm.b) == null || (strValueOf = aweme.getAid()) == null) {
                    strValueOf = String.valueOf(hashCode());
                }
                sb.append(strValueOf);
                String strRelease = StringBuilderCache.release(sb);
                C09HI c09hiW = W();
                if (c09hiW != null && c09hiW.al1(strRelease)) {
                    C09HI c09hiW2 = W();
                    if (c09hiW2 != null) {
                        c09hiW2.bl1(strRelease);
                    }
                    C2383509Fm c2383509Fm2 = this.b;
                    C09HI c09hiW3 = W();
                    String str3 = null;
                    if (c09hiW3 != null) {
                        str = c09hiW3.g;
                    } else {
                        str = null;
                    }
                    C09HI c09hiW4 = W();
                    if (c09hiW4 != null) {
                        str3 = c09hiW4.h;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    C09G0.LIZLLL(eventMapBuilderNewBuilder, c2383509Fm2, str, str3);
                    if (zBooleanValue) {
                        str2 = "mute";
                    } else {
                        str2 = "un_mute";
                    }
                    eventMapBuilderNewBuilder.appendParam("volumne_type", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_volume_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "mobVolumeShow", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/model/RecommendFeedAwemeModel;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
                }
            }
            DuxImageView duxImageViewB02 = b0();
            if (duxImageViewB02 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxImageViewB02);
            }
            LVTPlayerViewModel lVTPlayerViewModelV2 = V();
            if (lVTPlayerViewModelV2 != null && (mutableStateFlow3 = lVTPlayerViewModelV2.b) != null) {
                mutableStateFlow3.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        DuxImageView duxImageViewB03 = b0();
        if (duxImageViewB03 != null) {
            ViewExtensionsKt.makeGone(duxImageViewB03);
        }
        LVTPlayerViewModel lVTPlayerViewModelV3 = V();
        if (lVTPlayerViewModelV3 == null || (mutableStateFlow = lVTPlayerViewModelV3.b) == null) {
            return;
        }
        mutableStateFlow.setValue(Boolean.FALSE);
    }
}
