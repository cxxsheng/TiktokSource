package com.ss.android.ugc.aweme.story.quickshoot;

import X.AbstractC2274651Dts;
import X.C0R50;
import X.C0R58;
import X.C686960QqJ;
import X.C687760Qrb;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C701330RWe;
import X.C739390Ssg;
import X.InterfaceC419010GOi;
import X.InterfaceC684500QmL;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC688810QtI;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.RecordContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class QuickShootControlProgressComponent extends StoryBaseRecordControlProgressComponent {
    public final DistinctMutableLiveState C;

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent, X.C0R1F
    public final C692300Qyv<Boolean> Tb() {
        return this.C;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent, X.C0R1F
    public final void ui() {
        QuickShootControlProgressScene quickShootControlProgressScene;
        StoryBaseRecordControlProgressScene storyBaseRecordControlProgressSceneD0 = D0();
        if ((storyBaseRecordControlProgressSceneD0 instanceof QuickShootControlProgressScene) && (quickShootControlProgressScene = (QuickShootControlProgressScene) storyBaseRecordControlProgressSceneD0) != null) {
            quickShootControlProgressScene.ui();
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent
    public final void u0() {
        if (getShortVideoContext().x2 != 15 && !C701330RWe.LJJLI(getShortVideoContext())) {
            super.u0();
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "QuickShootComponent#onCreateStart");
        }
        if (getShortVideoContext().u1 && ((getShortVideoContext().x2 == 15 || C701330RWe.LJJLI(getShortVideoContext())) && this.a.LIZLLL(InterfaceC692890Qzs.class))) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS370S0000000_16(13));
        }
        if (this.a.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 889));
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 890));
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent, X.C0R1F
    public final void Nc() {
        InterfaceC687510QrC interfaceC687510QrCF0;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        InterfaceC688810QtI interfaceC688810QtIIH02;
        D0().Ie().setVisibility(0);
        Bh(true);
        InterfaceC689590QuY interfaceC689590QuYZ0 = z0();
        if ((interfaceC689590QuYZ0 != null && interfaceC689590QuYZ0.f5(C739390Ssg.LIZJ(R.string.__res_0x7f117428)) != null) || ((interfaceC687510QrCF0 = F0()) != null && interfaceC687510QrCF0.FB0(CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND))) {
            if (!getShortVideoContext().LJJJ()) {
                if (getShortVideoContext().LJII() >= 15000) {
                    N0(C739390Ssg.LIZJ(R.string.__res_0x7f11742a));
                    return;
                } else {
                    N0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
                    return;
                }
            }
            if (getShortVideoContext().e < 15000) {
                if (getShortVideoContext().LJII() >= 15000) {
                    InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) this.a.LJIILIIL(null, InterfaceC685810QoS.class);
                    if (interfaceC685810QoS != null && (interfaceC688810QtIIH02 = interfaceC685810QoS.IH0()) != null) {
                        interfaceC688810QtIIH02.gc();
                    }
                    getShortVideoContext().LJJLIL(true);
                    N0(C739390Ssg.LIZJ(R.string.__res_0x7f11742a));
                    return;
                }
                if (getShortVideoContext().LJII() >= getShortVideoContext().e) {
                    InterfaceC685810QoS interfaceC685810QoS2 = (InterfaceC685810QoS) this.a.LJIILIIL(null, InterfaceC685810QoS.class);
                    if (interfaceC685810QoS2 != null && (interfaceC688810QtIIH0 = interfaceC685810QoS2.IH0()) != null) {
                        interfaceC688810QtIIH0.gc();
                    }
                    getShortVideoContext().LJJLIL(true);
                    N0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
                    return;
                }
                N0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
                return;
            }
            if (getShortVideoContext().LJII() >= 15000) {
                N0(C739390Ssg.LIZJ(R.string.__res_0x7f11742a));
            } else {
                N0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
            }
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent
    public final void s0(boolean z) {
        if (getShortVideoContext().x2 != 15 && !C701330RWe.LJJLI(getShortVideoContext())) {
            super.s0(z);
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent
    public final void t0(C0R58 ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (getShortVideoContext().x2 != 15 && !C701330RWe.LJJLI(getShortVideoContext())) {
            super.t0(ev);
        }
    }

    public final void N0(String str) {
        View viewF5;
        InterfaceC689590QuY interfaceC689590QuYZ0 = z0();
        if (interfaceC689590QuYZ0 != null) {
            viewF5 = interfaceC689590QuYZ0.f5(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
        } else {
            viewF5 = null;
        }
        if (viewF5 != null) {
            getShortVideoContext().x2 = C687760Qrb.LIZ(str);
            InterfaceC689590QuY interfaceC689590QuYZ02 = z0();
            if (interfaceC689590QuYZ02 != null) {
                interfaceC689590QuYZ02.E6(0, C739390Ssg.LIZJ(R.string.__res_0x7f117428));
            }
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 != null) {
                interfaceC688630Qt0.r3(str);
            }
            getShortVideoContext().b.x = true;
        }
        InterfaceC687510QrC interfaceC687510QrCF0 = F0();
        if (interfaceC687510QrCF0 != null && interfaceC687510QrCF0.FB0(CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND)) {
            getShortVideoContext().x2 = C687760Qrb.LIZ(str);
            InterfaceC687510QrC interfaceC687510QrCF02 = F0();
            if (interfaceC687510QrCF02 != null) {
                interfaceC687510QrCF02.pG(0, CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND, true);
            }
            InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
            if (interfaceC688630Qt02 != null) {
                interfaceC688630Qt02.r3(str);
            }
            getShortVideoContext().b.x = true;
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent, X.C0R1F
    public final void Da(boolean z) {
        int i;
        if (z) {
            i = 1000;
        } else {
            i = 1001;
        }
        if (RecordLivePhotoShootButtonStyleB.LIZ() && getShortVideoContext().LJIIJJI().isOpen()) {
            i = 5;
        }
        Ve(z);
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII).B41(RecordSettingLogicComponent.class);
        if (C686960QqJ.LIZ(getShortVideoContext()) && recordSettingLogicComponent != null) {
            recordSettingLogicComponent.A0(new ALambdaS86S0110000_16(this, z, 32));
        } else {
            R7(i, z);
        }
        B0().uO(true, false);
        InterfaceC692890Qzs interfaceC692890QzsB0 = B0();
        C0R50 c0r50 = new C0R50("reset progress");
        c0r50.LIZ = 3;
        interfaceC692890QzsB0.iE0(c0r50);
        Bh(false);
        j6(4);
        RecordContext recordContext = getShortVideoContext().b.N;
        recordContext.a.reset();
        recordContext.b.reset();
        recordContext.d.reset();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickShootControlProgressComponent(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(i, diContainer, parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.C = new DistinctMutableLiveState(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent
    public final StoryBaseRecordControlProgressScene x0(C692300Qyv progressMaxDuration, C692300Qyv progressClipAnchors, C692300Qyv progressClipWithStitch, C692300Qyv retakeState, C692300Qyv retakeVideoContext, C692300Qyv retakeProgressClipAnchors, C692300Qyv retakeProgressClipWithStitch, C692300Qyv progressSegmentVisible, C689040Qtf c689040Qtf, C689040Qtf c689040Qtf2, C692300Qyv recordLayoutBubbleView, Function0 function0) {
        Intrinsics.checkNotNullParameter(progressMaxDuration, "progressMaxDuration");
        Intrinsics.checkNotNullParameter(progressClipAnchors, "progressClipAnchors");
        Intrinsics.checkNotNullParameter(progressClipWithStitch, "progressClipWithStitch");
        Intrinsics.checkNotNullParameter(retakeState, "retakeState");
        Intrinsics.checkNotNullParameter(retakeVideoContext, "retakeVideoContext");
        Intrinsics.checkNotNullParameter(retakeProgressClipAnchors, "retakeProgressClipAnchors");
        Intrinsics.checkNotNullParameter(retakeProgressClipWithStitch, "retakeProgressClipWithStitch");
        Intrinsics.checkNotNullParameter(progressSegmentVisible, "progressSegmentVisible");
        Intrinsics.checkNotNullParameter(recordLayoutBubbleView, "recordLayoutBubbleView");
        return new QuickShootControlProgressScene(this.a, progressMaxDuration, progressClipAnchors, progressClipWithStitch, retakeState, retakeVideoContext, retakeProgressClipAnchors, retakeProgressClipWithStitch, progressSegmentVisible, c689040Qtf2, recordLayoutBubbleView, function0);
    }
}
