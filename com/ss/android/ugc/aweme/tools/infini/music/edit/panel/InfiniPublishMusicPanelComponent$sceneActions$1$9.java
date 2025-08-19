package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$9(Object obj) {
        super(0, obj, InfiniPublishMusicPanelComponent.class, "onClickSubtitleAction", "onClickSubtitleAction()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = infiniPublishMusicPanelComponent.F0();
        if (infiniWindowsPreviewApiF0 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiF0.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && !InfiniPackDataReviewerExtKt.LJJIII(data)) {
            if (!NetUtils.LIZJ(infiniPublishMusicPanelComponent.getActivity())) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11075f, infiniPublishMusicPanelComponent.getActivity());
                return;
            }
            str = "main_first";
        } else {
            str = "main_reclick";
        }
        InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) infiniPublishMusicPanelComponent.g.getValue(infiniPublishMusicPanelComponent, InfiniPublishMusicPanelComponent.z[6]);
        if (infiniSubtitleApi != null) {
            infiniSubtitleApi.w81(true, false);
        }
        InfiniEditPageMobKt.LJI(infiniPublishMusicPanelComponent.getCreationData(), str, true, null, false, 24);
    }
}
