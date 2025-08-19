package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$9(Object obj) {
        super(0, obj, InfiniMusicPanelComponent.class, "onClickSubtitleAction", "onClickSubtitleAction()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean zIsLogin;
        String str;
        InterfaceC497690JWy accountService;
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        infiniMusicPanelComponent.getClass();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            CreativeLoginDSLKt.LIZLLL(c420420GTt, infiniMusicPanelComponent.getActivity(), "video_edit_page", "", null);
            return;
        }
        if (!InfiniPackDataReviewerExtKt.LJJIII(infiniMusicPanelComponent.W0().r5().getData())) {
            if (!NetUtils.LIZJ(infiniMusicPanelComponent.getActivity())) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11075f, infiniMusicPanelComponent.getActivity());
                return;
            }
            str = "main_first";
        } else {
            str = "main_reclick";
        }
        InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) infiniMusicPanelComponent.i.getValue(infiniMusicPanelComponent, InfiniMusicPanelComponent.V[8]);
        if (infiniSubtitleApi != null) {
            infiniSubtitleApi.w81(true, false);
        }
        InfiniEditPageMobKt.LJI(infiniMusicPanelComponent.B, str, true, null, false, 24);
    }
}
