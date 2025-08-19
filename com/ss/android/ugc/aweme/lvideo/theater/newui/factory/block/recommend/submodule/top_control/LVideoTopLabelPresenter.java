package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control;

import X.C09FV;
import X.C1693080u3D;
import X.C1697760uAl;
import X.C23613096y;
import X.C2383509Fm;
import Y.AObjectS144S0100000_4;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class LVideoTopLabelPresenter extends C09FV {
    public final DuxTextView b0() {
        return (DuxTextView) T(R.id.n6z);
    }

    public final void c0() {
        EntFeedItemType entFeedItemType;
        EpisodeInfoStructNew episodeInfoStructNew;
        C2383509Fm c2383509Fm;
        Aweme aweme;
        HolderRootVM holderRootVMU;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Boolean value;
        Aweme aweme2;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew2;
        Aweme aweme4;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew3;
        Aweme aweme5;
        LVideoBriefStruct lVideoBriefStruct3;
        EntFeedItemType entFeedItemType2;
        EntFeedItemType entFeedItemType3 = EntFeedItemType.LONG_VIDEO;
        C2383509Fm c2383509Fm2 = this.b;
        Aweme aweme6 = null;
        if (c2383509Fm2 != null) {
            entFeedItemType = c2383509Fm2.a;
        } else {
            entFeedItemType = null;
        }
        if (entFeedItemType3 != entFeedItemType) {
            EntFeedItemType entFeedItemType4 = EntFeedItemType.APPOINT;
            if (c2383509Fm2 != null) {
                entFeedItemType2 = c2383509Fm2.a;
            } else {
                entFeedItemType2 = null;
            }
            if (entFeedItemType4 != entFeedItemType2) {
                DuxTextView duxTextViewB0 = b0();
                if (duxTextViewB0 != null) {
                    ViewExtensionsKt.makeGone(duxTextViewB0);
                    return;
                }
                return;
            }
        }
        DuxTextView duxTextViewB02 = b0();
        C2383509Fm c2383509Fm3 = this.b;
        Lazy lazy = RecommendFeedAwemeModelKt.LIZ;
        if (c2383509Fm3 != null && (aweme5 = c2383509Fm3.b) != null && (lVideoBriefStruct3 = aweme5.lvideoBrief) != null) {
            episodeInfoStructNew = lVideoBriefStruct3.episodeInfo;
        } else {
            episodeInfoStructNew = null;
        }
        C23613096y.LIZLLL(duxTextViewB02, episodeInfoStructNew);
        HolderRootVM holderRootVMU2 = U();
        if (holderRootVMU2 != null && (mutableLiveData2 = holderRootVMU2.c) != null && (value = mutableLiveData2.getValue()) != null && value.booleanValue()) {
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            C2383509Fm c2383509Fm4 = this.b;
            if (c2383509Fm4 != null) {
                aweme2 = c2383509Fm4.b;
            } else {
                aweme2 = null;
            }
            if (c1697760uAl.LJIIIZ(aweme2)) {
                DuxTextView duxTextViewB03 = b0();
                if (duxTextViewB03 != null) {
                    duxTextViewB03.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0843fd));
                }
                DuxTextView duxTextViewB04 = b0();
                if (duxTextViewB04 != null) {
                    duxTextViewB04.setText(getQContext().context().getString(R.string.__res_0x7f11561a));
                }
                DuxTextView duxTextViewB05 = b0();
                if (duxTextViewB05 != null) {
                    duxTextViewB05.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                }
                DuxTextView duxTextViewB06 = b0();
                if (duxTextViewB06 != null) {
                    duxTextViewB06.setVisibility(0);
                }
            } else {
                C2383509Fm c2383509Fm5 = this.b;
                if (c2383509Fm5 != null) {
                    aweme6 = c2383509Fm5.b;
                }
                if (c1697760uAl.LIZIZ(aweme6)) {
                    DuxTextView duxTextViewB07 = b0();
                    if (duxTextViewB07 != null) {
                        duxTextViewB07.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f084400));
                    }
                    DuxTextView duxTextViewB08 = b0();
                    if (duxTextViewB08 != null) {
                        duxTextViewB08.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#714A1C"));
                    }
                    DuxTextView duxTextViewB09 = b0();
                    if (duxTextViewB09 != null) {
                        duxTextViewB09.setVisibility(0);
                    }
                } else {
                    C2383509Fm c2383509Fm6 = this.b;
                    if (c2383509Fm6 != null && (aweme3 = c2383509Fm6.b) != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew2.cornerMarkV2 > 0 && (c2383509Fm6 == null || (aweme4 = c2383509Fm6.b) == null || (lVideoBriefStruct2 = aweme4.lvideoBrief) == null || (episodeInfoStructNew3 = lVideoBriefStruct2.episodeInfo) == null || episodeInfoStructNew3.cornerMarkV2 < 9)) {
                        DuxTextView duxTextViewB010 = b0();
                        if (duxTextViewB010 != null) {
                            duxTextViewB010.setVisibility(0);
                        }
                    } else {
                        DuxTextView duxTextViewB011 = b0();
                        if (duxTextViewB011 != null) {
                            ViewExtensionsKt.makeGone(duxTextViewB011);
                        }
                    }
                }
            }
        }
        DuxTextView duxTextViewB012 = b0();
        if (duxTextViewB012 == null || duxTextViewB012.getVisibility() != 8 || (c2383509Fm = this.b) == null || (aweme = c2383509Fm.b) == null || !C1693080u3D.LJIIJ(aweme) || (holderRootVMU = U()) == null || (mutableLiveData = holderRootVMU.r) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        C23613096y.LIZJ(8, b0(), false);
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        StateFlow<Boolean> stateFlow;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData mutableLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null && (mutableLiveData2 = holderRootVMU.b) != null) {
            X(mutableLiveData2, new AObjectS144S0100000_4(this, 232));
        }
        HolderRootVM holderRootVMU2 = U();
        MutableLiveData<Boolean> mutableLiveData3 = null;
        if (holderRootVMU2 != null) {
            stateFlow = holderRootVMU2.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new LVideoTopLabelPresenter$onBindInner$2(this, null));
        HolderRootVM holderRootVMU3 = U();
        if (holderRootVMU3 != null) {
            mutableLiveData = holderRootVMU3.c;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 233));
        HolderRootVM holderRootVMU4 = U();
        if (holderRootVMU4 != null) {
            mutableLiveData3 = holderRootVMU4.r;
        }
        X(mutableLiveData3, new AObjectS144S0100000_4(this, 234));
    }
}
