package com.ss.android.ugc.aweme.mix.refactor.inner;

import X.AbstractC1023460cdB;
import X.AbstractC1353760lDv;
import X.C0LMC;
import X.C0M2H;
import X.C1296900jkD;
import X.C1355300lGP;
import X.C1671130tTo;
import X.C1699130uCy;
import X.C1699210uD6;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C1699670uDq;
import X.C1699700uDt;
import X.C1BTL;
import X.C2002107m4;
import X.C510180Jsr;
import X.C554180Lhd;
import X.C847703Cu;
import X.InterfaceC1351250l9s;
import X.InterfaceC1699590uDi;
import X.InterfaceC1699710uDu;
import X.InterfaceC2137908Ja;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.jingxuan.core.api.DefaultJxAdaptation;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel;
import com.ss.android.ugc.aweme.search.MixFlowParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CompilationInnerPageFragment extends AbstractC1353760lDv implements InterfaceC1699710uDu, InterfaceC1699590uDi {
    public C1699660uDp H0;
    public MixVideoParam P0;
    public C554180Lhd V0;
    public int b1;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f11310Y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 587));
    public final Lazy Z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 588));
    public final AObjectS151S0100000_13 L0 = new AObjectS151S0100000_13(this, 98);

    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/inner/CompilationInnerPageFragment";
    }

    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CompilationInnerPageFragment";
    }

    @Override // X.AbstractC1353760lDv
    public final List<Aweme> kW(InterfaceC1351250l9s operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        return null;
    }

    @Override // X.InterfaceC1699590uDi
    public final int ba() {
        return this.b1;
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699210uD6 H2() {
        return tW();
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699660uDp lE() {
        return uW();
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699700uDt SM() {
        return (C1699700uDt) tr().LJI.getValue();
    }

    @Override // X.C1351240l9r
    public final String getEnterFrom() {
        String eventType = this.q.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        return eventType;
    }

    @Override // X.AbstractC1353760lDv
    public final int mW() {
        MixVideoParam mixVideoParam = this.P0;
        if (mixVideoParam != null) {
            return mixVideoParam.flowStartPositionInGeneralSearch;
        }
        return 0;
    }

    public final C1699210uD6 tW() {
        return (C1699210uD6) this.Z.getValue();
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699650uDo tr() {
        return tW().Yk1(null);
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new MixVideoListFragmentPanel(this, param);
    }

    @Override // X.AbstractC1353760lDv
    public final void jW() {
        super.jW();
        ((C1355300lGP) this.f11310Y.getValue()).a.setValue(Boolean.TRUE);
        sW(true);
    }

    @Override // X.AbstractC1353760lDv
    public final MixFlowParam lW() {
        return new MixFlowParam(C1699130uCy.LIZIZ(tW().Zk1()), "from_mix_video");
    }

    @Override // X.AbstractC1353760lDv
    public final void oW() {
        super.oW();
        ((C1355300lGP) this.f11310Y.getValue()).a.setValue(Boolean.FALSE);
        sW(false);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1699670uDq c1699670uDq;
        super.onDestroy();
        C1699660uDp c1699660uDpUW = uW();
        if (c1699660uDpUW != null && (c1699670uDq = c1699660uDpUW.LIZ) != null) {
            c1699670uDq.removeObserver(this.L0);
        }
        C1BTL.LIZIZ.LJFF();
        IGrootFeedService.LIZ.getClass();
        C1671130tTo.LIZIZ.LIZ(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1351240l9r
    public final HashMap JV() {
        String str;
        String previousPage;
        HashMap<String, String> map;
        HashMap map2 = new HashMap();
        MixVideoParam mixVideoParam = this.P0;
        if (mixVideoParam != null) {
            str = mixVideoParam.compilationPageType;
        } else {
            str = null;
        }
        String str2 = "";
        if (Intrinsics.areEqual(str, "compilation_immersion_page")) {
            MixVideoParam mixVideoParam2 = this.P0;
            if ((mixVideoParam2 == null || (map = mixVideoParam2.logExtraMap) == null || (previousPage = map.get("previeous_second_page")) == null) && (previousPage = this.q.getPreviousPage()) == null) {
                previousPage = "";
            }
            map2.put("previous_page", previousPage);
            map2.put("is_more_compilation", ProfileManager.VERSION);
            Object obj = map2.get("previous_page");
            if (obj != 0) {
                str2 = obj;
            }
            map2.put("enter_from_second", str2);
            return map2;
        }
        String previousPage2 = this.q.getPreviousPage();
        if (previousPage2 == null) {
            previousPage2 = "";
        }
        map2.put("previous_page", previousPage2);
        map2.put("is_more_compilation", "0");
        Object obj2 = map2.get("previous_page");
        if (obj2 != 0) {
            str2 = obj2;
        }
        map2.put("enter_from_second", str2);
        return map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1699660uDp uW() {
        /*
            r10 = this;
            X.0uDp r0 = r10.H0
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            r4 = 0
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getPreviousPage()
        Ld:
            java.lang.String r1 = "compilation_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            if (r0 == 0) goto La0
            java.lang.String r0 = r0.getPreviousPage()
        L1d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            if (r0 == 0) goto L9c
            java.lang.String r1 = r0.enterMethod
        L29:
            java.lang.String r0 = "click_video_compilation_more"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9e
        L31:
            kotlin.jvm.internal.ALambdaS178S1100000_1 r2 = new kotlin.jvm.internal.ALambdaS178S1100000_1
            java.lang.String r1 = "compilation_inner_init_data"
            r0 = 37
            r2.<init>(r10, r1, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r2)
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            kotlin.jvm.internal.ALambdaS506S0200000_33 r7 = new kotlin.jvm.internal.ALambdaS506S0200000_33
            r0 = 55
            r7.<init>(r10, r1, r0)
        L4b:
            X.0uD6 r3 = r10.tW()
            com.ss.android.ugc.aweme.mix.api.CompilationFlowParam r2 = new com.ss.android.ugc.aweme.mix.api.CompilationFlowParam
            r2.<init>()
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.getMixId()
            if (r0 != 0) goto L60
        L5e:
            java.lang.String r0 = ""
        L60:
            r2.setMixId(r0)
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
        L6b:
            r2.setMixInfo(r0)
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            r5 = 1
            if (r0 == 0) goto L97
            long r0 = r0.enterEpisode
        L76:
            r2.setEnterEpisode(r0)
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            if (r0 == 0) goto L7f
            java.lang.String r4 = r0.preMixId
        L7f:
            r2.setPreMixId(r4)
            X.0uDo r4 = r3.Yk1(r2)
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r10.P0
            if (r0 == 0) goto L8c
            long r5 = r0.enterEpisode
        L8c:
            r8 = 0
            r9 = 4
            X.0uDp r0 = X.C1699650uDo.LIZ(r4, r5, r7, r8, r9)
            r10.H0 = r0
        L94:
            X.0uDp r0 = r10.H0
            return r0
        L97:
            r0 = 1
            goto L76
        L9a:
            r0 = r4
            goto L6b
        L9c:
            r1 = r4
            goto L29
        L9e:
            r7 = r4
            goto L4b
        La0:
            r0 = r4
            goto L1d
        La3:
            r0 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment.uW():X.0uDp");
    }

    @Override // X.C1351240l9r
    public final String NV(String str) {
        String str2;
        String previousPage;
        HashMap<String, String> map;
        MixVideoParam mixVideoParam = this.P0;
        if (mixVideoParam != null) {
            str2 = mixVideoParam.compilationPageType;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "compilation_immersion_page")) {
            MixVideoParam mixVideoParam2 = this.P0;
            if ((mixVideoParam2 == null || (map = mixVideoParam2.logExtraMap) == null || (previousPage = map.get("previeous_second_page")) == null) && (previousPage = this.q.getPreviousPage()) == null) {
                return "";
            }
        } else {
            previousPage = this.q.getPreviousPage();
            if (previousPage == null) {
                return "";
            }
        }
        return previousPage;
    }

    @Override // X.AbstractC1353760lDv
    public final InterfaceC1351250l9s hW(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        CompilationFlow compilationFlowLIZ;
        C1699660uDp c1699660uDpUW = uW();
        if (c1699660uDpUW == null || (compilationFlowLIZ = c1699660uDpUW.LIZ()) == null) {
            compilationFlowLIZ = C1699650uDo.LIZ(tW().Yk1(null), 1L, null, null, 6).LIZ();
        }
        C554180Lhd c554180Lhd = new C554180Lhd(compilationFlowLIZ);
        this.V0 = c554180Lhd;
        return c554180Lhd;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        MixVideoParam mixVideoParamLIZ;
        int i;
        MixStruct mixInfo;
        CompilationPageParam compilationPageParam;
        FragmentActivity activity = getActivity();
        String str = null;
        if (activity != null) {
            mixVideoParamLIZ = C0M2H.LIZ(activity);
        } else {
            mixVideoParamLIZ = null;
        }
        this.P0 = mixVideoParamLIZ;
        FeedParam feedParam = this.q;
        if ((feedParam instanceof CompilationPageParam) && (compilationPageParam = (CompilationPageParam) feedParam) != null) {
            compilationPageParam.setMixParam(mixVideoParamLIZ);
        }
        MixVideoParam mixVideoParam = this.P0;
        if (mixVideoParam != null) {
            str = mixVideoParam.compilationPageType;
        }
        if (Intrinsics.areEqual(str, "compilation_immersion_page")) {
            this.q.setCompilationPageType("compilation_immersion_page");
            this.q.extra.put("mix_avoid_first_video_play", "default");
        }
        Aweme aweme = getAweme();
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            i = mixInfo.enableAd;
        } else {
            i = 0;
        }
        this.b1 = i;
        super.onCreate(bundle);
        IGrootFeedService.LIZ.getClass();
        C1671130tTo.LIZIZ.LIZ(Boolean.TRUE);
    }

    public final void sW(boolean z) {
        FragmentActivity activity;
        MixFlowParam mixFlowParam;
        if (!JxVideoHolderLeftAdapterExp.LIZ(8, this.q.getEventType(), this.q.getTabName(), this.q.getGdLabel()) || (activity = getActivity()) == null) {
            return;
        }
        ((C847703Cu) ViewModelProviders.of(activity).get(C847703Cu.class)).a.setValue(Boolean.valueOf(z));
        C0LMC c0lmc = this.u;
        String eventType = null;
        if ((c0lmc instanceof MixVideoListFragmentPanel) && c0lmc != null) {
            Aweme currentAweme = c0lmc.getCurrentAweme();
            if (currentAweme != null && (mixFlowParam = currentAweme.mixFlowParam) != null) {
                eventType = mixFlowParam.getEventType();
            }
            if (JxVideoHolderLeftAdapterExp.LIZ(8, eventType, c0lmc.param.getTabName(), c0lmc.param.getGdLabel())) {
                DefaultJxAdaptation.LJ().LIZIZ();
            }
        }
    }

    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        MixStruct mixInfo;
        MixStruct mixInfo2;
        Intrinsics.checkNotNullParameter(view, "view");
        MixVideoParam mixVideoParam = this.P0;
        String str2 = null;
        if (mixVideoParam != null && (mixInfo2 = mixVideoParam.getMixInfo()) != null) {
            str = mixInfo2.mixId;
        } else {
            str = null;
        }
        C1296900jkD.LIZJ(str, "mix_video_play").LJFF();
        super.onViewCreated(view, bundle);
        MixVideoParam mixVideoParam2 = this.P0;
        if (mixVideoParam2 != null && (mixInfo = mixVideoParam2.getMixInfo()) != null) {
            str2 = mixInfo.mixId;
        }
        C1296900jkD.LIZJ(str2, "mix_video_play").LJ();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String mixId;
        String previousPage;
        String previousPage2;
        C1699660uDp c1699660uDpUW;
        CompilationFlow compilationFlowLIZ;
        List<Aweme> listNl1;
        C1699660uDp c1699660uDpUW2;
        CompilationFlow compilationFlowLIZ2;
        CompilationFlow compilationFlowLIZ3;
        C1699670uDq c1699670uDq;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MixVideoParam mixVideoParam = this.P0;
        String mixId2 = null;
        if (mixVideoParam != null) {
            mixId = mixVideoParam.getMixId();
        } else {
            mixId = null;
        }
        C1296900jkD.LIZJ(mixId, "mix_video_play").LIZLLL();
        C1699660uDp c1699660uDpUW3 = uW();
        if (c1699660uDpUW3 != null && (c1699670uDq = c1699660uDpUW3.LIZ) != null) {
            c1699670uDq.observeForever(this.L0);
        }
        C1699660uDp c1699660uDpUW4 = uW();
        if (c1699660uDpUW4 != null && (compilationFlowLIZ3 = c1699660uDpUW4.LIZ()) != null) {
            compilationFlowLIZ3.Hl1(false);
        }
        MixVideoParam mixVideoParam2 = this.P0;
        if (mixVideoParam2 != null) {
            previousPage = mixVideoParam2.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (!Intrinsics.areEqual(previousPage, "offline_active_download")) {
            MixVideoParam mixVideoParam3 = this.P0;
            if (mixVideoParam3 != null) {
                previousPage2 = mixVideoParam3.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            if (!Intrinsics.areEqual(previousPage2, "offline_mode") && (c1699660uDpUW = uW()) != null && (compilationFlowLIZ = c1699660uDpUW.LIZ()) != null && (listNl1 = compilationFlowLIZ.nl1()) != null && ((ArrayList) listNl1).size() < 2 && (c1699660uDpUW2 = uW()) != null && (compilationFlowLIZ2 = c1699660uDpUW2.LIZ()) != null) {
                compilationFlowLIZ2.qU(null);
            }
        }
        tW().d.observe(this, new C510180Jsr(new ALambdaS917S0100000_33(this, 422)));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2002107m4.Yk1(activity, this, new InterfaceC2137908Ja() { // from class: X.0uD5
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    this.a.tW().d.setValue(new Pair(Source.PLAY, aweme));
                }
            });
        }
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        MixVideoParam mixVideoParam4 = this.P0;
        if (mixVideoParam4 != null) {
            mixId2 = mixVideoParam4.getMixId();
        }
        C1296900jkD.LIZJ(mixId2, "mix_video_play").LIZJ();
        return viewOnCreateView;
    }
}
