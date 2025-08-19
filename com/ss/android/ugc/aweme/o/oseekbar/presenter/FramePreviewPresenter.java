package com.ss.android.ugc.aweme.o.oseekbar.presenter;

import X.AbstractC1362670lSI;
import X.C1366190lXy;
import X.C2337008yz;
import X.C2337208z1;
import X.InterfaceC1366030lXi;
import X.InterfaceC1399020mOv;
import X.InterfaceC1684690tpg;
import Y.AObjectS144S0100000_4;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.FramePreviewConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FramePreviewPresenter extends AbstractC1362670lSI {
    public FramePreviewConfig i;
    public IPlayerManager j;
    public String k;
    public RoundImageView l;

    /* renamed from: m, reason: collision with root package name */
    public int f11466m;
    public String n;
    public int o;
    public int p;
    public final Lazy q;
    public final AObjectS144S0100000_4 r;
    public final AObjectS144S0100000_4 s;

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<C2337008yz> nextLiveData;
        NextLiveData<C1366190lXy> nextLiveData2;
        super.onUnBind();
        InterfaceC1399020mOv interfaceC1399020mOv = this.c;
        if (interfaceC1399020mOv != null) {
            interfaceC1399020mOv.LIZJ((InterfaceC1684690tpg) this.q.getValue());
        }
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData2 = c2337208z1T.d) != null) {
            nextLiveData2.removeObserver(this.r);
        }
        C2337208z1 c2337208z1T2 = T();
        if (c2337208z1T2 != null && (nextLiveData = c2337208z1T2.a) != null) {
            nextLiveData.removeObserver(this.s);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FramePreviewPresenter(OSeekbarConfig config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.o = -1;
        this.p = -1;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 805));
        this.r = new AObjectS144S0100000_4(this, 250);
        this.s = new AObjectS144S0100000_4(this, 251);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void V(OISeekbarModel oISeekbarModel) {
        boolean z;
        Pair<Integer, Integer> pairLIZ;
        int iIntValue;
        NextLiveData<C2337008yz> nextLiveData;
        NextLiveData<C1366190lXy> nextLiveData2;
        int i;
        int i2;
        RoundImageView roundImageView;
        int iLJ;
        int iMax;
        ImageView.ScaleType scaleType;
        RoundImageView roundImageView2;
        Float f;
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Integer num2;
        ViewGroup.LayoutParams layoutParams2;
        RoundImageView roundImageView3;
        Float f2;
        Integer num3;
        Integer num4;
        String sourceId;
        InterfaceC1366030lXi interfaceC1366030lXi;
        if (oISeekbarModel != null && !oISeekbarModel.LJI()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getView().setVisibility(8);
            return;
        }
        getView().setVisibility(0);
        this.i = this.h.getFramePreviewConfig();
        OISeekbarModel oISeekbarModel2 = this.a;
        if (oISeekbarModel2 != null) {
            pairLIZ = oISeekbarModel2.LIZ();
        } else {
            pairLIZ = null;
        }
        int iIntValue2 = -1;
        if (pairLIZ != null) {
            iIntValue = pairLIZ.getFirst().intValue();
        } else {
            iIntValue = -1;
        }
        this.o = iIntValue;
        if (pairLIZ != null) {
            iIntValue2 = pairLIZ.getSecond().intValue();
        }
        this.p = iIntValue2;
        InterfaceC1399020mOv interfaceC1399020mOv = this.c;
        if (interfaceC1399020mOv != null) {
            this.j = interfaceC1399020mOv.getPlayer();
            OISeekbarModel oISeekbarModel3 = this.a;
            if ((oISeekbarModel3 instanceof InterfaceC1366030lXi) && (interfaceC1366030lXi = (InterfaceC1366030lXi) oISeekbarModel3) != null) {
                sourceId = interfaceC1366030lXi.getSourceId();
            } else {
                sourceId = null;
            }
            this.k = sourceId;
            InterfaceC1399020mOv interfaceC1399020mOv2 = this.c;
            if (interfaceC1399020mOv2 != null) {
                interfaceC1399020mOv2.LIZ((InterfaceC1684690tpg) this.q.getValue());
            }
        }
        try {
            this.l = (RoundImageView) getQuery().find(R.id.sq__res_0x7f0a7bb5).view();
            FramePreviewConfig framePreviewConfig = this.i;
            if (framePreviewConfig != null && (num4 = framePreviewConfig.f) != null) {
                int iIntValue3 = num4.intValue();
                RoundImageView roundImageView4 = this.l;
                if (roundImageView4 != null) {
                    roundImageView4.setBorderWidth(iIntValue3);
                }
            }
            FramePreviewConfig framePreviewConfig2 = this.i;
            if (framePreviewConfig2 != null && (num3 = framePreviewConfig2.e) != null) {
                int iIntValue4 = num3.intValue();
                RoundImageView roundImageView5 = this.l;
                if (roundImageView5 != null) {
                    roundImageView5.setBorderColor(iIntValue4);
                }
            }
            FramePreviewConfig framePreviewConfig3 = this.i;
            if (framePreviewConfig3 != null && (f2 = framePreviewConfig3.g) != null) {
                float fFloatValue = f2.floatValue();
                RoundImageView roundImageView6 = this.l;
                if (roundImageView6 != null) {
                    roundImageView6.setBorderRadius(fFloatValue);
                }
            }
            FramePreviewConfig framePreviewConfig4 = this.i;
            if (framePreviewConfig4 != null && framePreviewConfig4.i && (roundImageView3 = this.l) != null) {
                roundImageView3.showBorder();
            }
            FramePreviewConfig framePreviewConfig5 = this.i;
            if (framePreviewConfig5 != null && (num2 = framePreviewConfig5.b) != null) {
                int iIntValue5 = num2.intValue();
                RoundImageView roundImageView7 = this.l;
                if (roundImageView7 != null && (layoutParams2 = roundImageView7.getLayoutParams()) != null) {
                    layoutParams2.width = iIntValue5;
                }
            }
            FramePreviewConfig framePreviewConfig6 = this.i;
            if (framePreviewConfig6 != null && (num = framePreviewConfig6.c) != null) {
                int iIntValue6 = num.intValue();
                RoundImageView roundImageView8 = this.l;
                if (roundImageView8 != null && (layoutParams = roundImageView8.getLayoutParams()) != null) {
                    layoutParams.height = iIntValue6;
                }
            }
            FramePreviewConfig framePreviewConfig7 = this.i;
            if (framePreviewConfig7 != null && (f = framePreviewConfig7.a) != null) {
                float fFloatValue2 = f.floatValue();
                RoundImageView roundImageView9 = this.l;
                if (roundImageView9 != null) {
                    roundImageView9.updateRadius(Float.valueOf(fFloatValue2), null, null, null, null);
                }
            }
            FramePreviewConfig framePreviewConfig8 = this.i;
            if ((framePreviewConfig8 == null || framePreviewConfig8.b == null || framePreviewConfig8 == null || framePreviewConfig8.c == null) && (i = this.p) > 0 && (i2 = this.o) > 0 && (roundImageView = this.l) != null) {
                float f3 = i / i2;
                if (f3 > 0.75f) {
                    this.h.getFramePreviewConfig();
                    iLJ = ExtKt.LJ(88);
                    iMax = Math.min((int) (iLJ * f3), ExtKt.LJ(140));
                } else {
                    this.h.getFramePreviewConfig();
                    iLJ = ExtKt.LJ(1) + ExtKt.LJ(140);
                    iMax = Math.max((int) (iLJ * f3), ExtKt.LJ(78));
                }
                roundImageView.getLayoutParams().width = iLJ + roundImageView.getPaddingLeft() + roundImageView.getPaddingRight();
                roundImageView.getLayoutParams().height = iMax + roundImageView.getPaddingTop() + roundImageView.getPaddingBottom();
                roundImageView.setImageDrawable(null);
            }
            FramePreviewConfig framePreviewConfig9 = this.i;
            if (framePreviewConfig9 != null && (scaleType = framePreviewConfig9.d) != null && (roundImageView2 = this.l) != null) {
                roundImageView2.setScaleType(scaleType);
            }
            getView().setVisibility(8);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ose.pre.fra10", "inv", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData2 = c2337208z1T.d) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), this.r, this.h.e);
        }
        C2337208z1 c2337208z1T2 = T();
        if (c2337208z1T2 == null || (nextLiveData = c2337208z1T2.a) == null) {
            return;
        }
        nextLiveData.observe(getQContext().lifecycleOwner(), this.s, this.h.e);
    }
}
