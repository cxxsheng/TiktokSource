package com.ss.android.ugc.aweme.dsp.guider.background;

import X.C1358210lL6;
import X.C1363370lTQ;
import X.C2189431Afi;
import X.C2190121Agp;
import X.C2191121AiR;
import X.C2191251Aie;
import X.C2192441AkZ;
import X.InterfaceC1358230lL8;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BackgroundPlayableGuideLogicCenter extends C2191121AiR implements ActivityStack.OnAppBackGroundListener {
    public TabInfo c;
    public final MutableLiveData<GuideStatus> d;
    public final MutableLiveData<Unit> e;
    public MDPageKey f;
    public InterfaceC1358230lL8 g;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // X.C2191121AiR
    public final void LIZLLL() {
        ActivityStack.removeAppBackGroundListener(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GuideStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GuideStatus[] $VALUES;
        public static final GuideStatus ALLOW;
        public static final GuideStatus COMPLETED;
        public static final GuideStatus NEEDLESS;
        public static final GuideStatus SHOWING;

        public static EnumEntries<GuideStatus> getEntries() {
            return $ENTRIES;
        }

        public static GuideStatus[] values() {
            return (GuideStatus[]) $VALUES.clone();
        }

        static {
            GuideStatus guideStatus = new GuideStatus("ALLOW", 0);
            ALLOW = guideStatus;
            GuideStatus guideStatus2 = new GuideStatus("NEEDLESS", 1);
            NEEDLESS = guideStatus2;
            GuideStatus guideStatus3 = new GuideStatus("SHOWING", 2);
            SHOWING = guideStatus3;
            GuideStatus guideStatus4 = new GuideStatus("COMPLETED", 3);
            COMPLETED = guideStatus4;
            GuideStatus[] guideStatusArr = {guideStatus, guideStatus2, guideStatus3, guideStatus4};
            $VALUES = guideStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(guideStatusArr);
        }

        public static GuideStatus valueOf(String str) {
            return (GuideStatus) Enum.valueOf(GuideStatus.class, str);
        }

        public GuideStatus(String str, int i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0050  */
    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAppBackground() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.dsp.MDPageKey r0 = r4.f
            r3 = 0
            if (r0 == 0) goto L50
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1Aib r0 = X.C2191621AjF.LIZLLL(r0)
            if (r0 == 0) goto L50
            X.1AlK r1 = r0.LIZ
        L10:
            com.ss.android.ugc.aweme.dsp.MDPageKey r0 = r4.f
            if (r0 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1Aib r0 = X.C2191621AjF.LIZLLL(r0)
            if (r0 == 0) goto L1f
            X.1Al2 r3 = r0.LIZIZ
        L1f:
            r2 = 1
            if (r1 == 0) goto L4e
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r1.LIZ()
            if (r0 == 0) goto L4e
            boolean r0 = r0.isPlayingState()
            if (r0 != r2) goto L4e
            r1 = 1
        L2f:
            if (r3 == 0) goto L4c
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r3.LIZ()
            if (r0 == 0) goto L4c
            boolean r0 = r0.isPlayingState()
            if (r0 != r2) goto L4c
        L3d:
            if (r1 != 0) goto L41
            if (r2 == 0) goto L4b
        L41:
            X.0lL8 r0 = r4.g
            if (r0 == 0) goto L48
            r0.LIZIZ()
        L48:
            com.ss.android.ugc.aweme.utils.ActivityStack.removeAppBackGroundListener(r4)
        L4b:
            return
        L4c:
            r2 = 0
            goto L3d
        L4e:
            r1 = 0
            goto L2f
        L50:
            r1 = r3
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter.onAppBackground():void");
    }

    public final void LJ(boolean z) {
        CompleteMethod completeMethod;
        this.d.postValue(GuideStatus.COMPLETED);
        TabInfo tabInfo = this.c;
        if (tabInfo != null) {
            DspTutorialType dspTutorialType = DspTutorialType.BACKWARD;
            if (z) {
                completeMethod = CompleteMethod.ACTION_COMPLETE;
            } else {
                completeMethod = CompleteMethod.CLICK_PAGE;
            }
            C2192441AkZ.LIZIZ(tabInfo, dspTutorialType, completeMethod);
        }
    }

    public final void LJI(DspTutorialType dspTutorialType) {
        Intrinsics.checkNotNullParameter(dspTutorialType, "dspTutorialType");
        this.d.postValue(GuideStatus.SHOWING);
        InterfaceC1358230lL8 interfaceC1358230lL8 = this.g;
        if (interfaceC1358230lL8 != null) {
            interfaceC1358230lL8.LIZJ();
        }
        TabInfo tabInfo = this.c;
        if (tabInfo != null) {
            C2192441AkZ.LIZLLL(tabInfo, dspTutorialType);
        }
    }

    public final void LJFF(TabInfo tabInfo) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        this.c = tabInfo;
        C2191251Aie c2191251Aie = this.b;
        if (c2191251Aie != null && tabInfo == c2191251Aie.LIZIZ) {
            InterfaceC1358230lL8 interfaceC1358230lL8 = this.g;
            if (interfaceC1358230lL8 == null) {
                this.d.postValue(GuideStatus.NEEDLESS);
                return;
            }
            Observable<Boolean> observableDelay = interfaceC1358230lL8.LIZ().delay(1000L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(...)");
            C2189431Afi.LIZ(RxJavaExtensionKt.LIZIZ(observableDelay, new ALambdaS930S0100000_46(this, ReportExperiment.MASK_REPORT)), this.a);
        }
    }

    @Override // X.C2191121AiR
    public final void LIZIZ(C2191251Aie params) {
        InterfaceC1358230lL8 expGuideRepository;
        TabInfo tabInfo;
        TabInfo tabInfo2;
        InterfaceC1358230lL8 lunaGuideRepository;
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
        this.f = params.LIZ;
        boolean z = params.LIZLLL;
        if (C2190121Agp.LIZ() && ((tabInfo2 = params.LIZIZ) == TabInfo.DSP_GUESS_LIKE || tabInfo2 == TabInfo.DSP_MY_COLLECTION || tabInfo2 == TabInfo.DSP_OTHER_COLLECTION)) {
            if (params.LJFF) {
                final C1358210lL6 c1358210lL6 = new C1358210lL6(z);
                lunaGuideRepository = new InterfaceC1358230lL8(c1358210lL6) { // from class: X.0lL7
                    @Override // X.InterfaceC1358230lL8
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1358230lL8
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1358230lL8
                    public final Observable<Boolean> LIZ() {
                        Observable<Boolean> observableJust = Observable.just(Boolean.TRUE);
                        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                        return observableJust;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1358210lL6, "requestParams");
                    }
                };
            } else {
                lunaGuideRepository = new LunaGuideRepository(new C1358210lL6(z));
            }
            this.g = lunaGuideRepository;
            return;
        }
        if (!params.LIZJ && ((tabInfo = params.LIZIZ) == null || tabInfo.isNeedLogin())) {
            return;
        }
        if (params.LJ) {
            expGuideRepository = new CompareGuideRepository(new C1358210lL6(z));
        } else {
            expGuideRepository = new ExpGuideRepository(new C1358210lL6(z));
        }
        this.g = expGuideRepository;
        ActivityStack.addAppBackGroundListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundPlayableGuideLogicCenter(C1363370lTQ viewModel, TabInfo tabInfo) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.c = tabInfo;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }
}
