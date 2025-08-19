package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC758270Ti2;
import X.C0S6T;
import X.C1G59;
import X.C2268221DjV;
import X.C756760Tfb;
import X.InterfaceC758280Ti3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$3(Object obj) {
        super(0, obj, CoverEditOperateUIComponent.class, "preview", "preview()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.receiver;
        AbstractC758270Ti2 abstractC758270Ti2 = coverEditOperateUIComponent.v;
        if (abstractC758270Ti2 != null) {
            C2268221DjV.LIZ().LJIIJJI().LIZJ(abstractC758270Ti2);
        }
        coverEditOperateUIComponent.X0();
        coverEditOperateUIComponent.vd0().LIZ(false);
        ProfileServiceImpl.LIZ().loadPostCacheFile();
        final InfiniPackData data = coverEditOperateUIComponent.I0().r5().getData();
        data.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(coverEditOperateUIComponent.D0().LIZIZ(data, DataDiff$Stage.COVER_PREVIEW, C756760Tfb.LIZIZ));
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview:hasEdited:");
        sb.append(data.getEditedData().getEditTwiceWhenBackToEditPageFromPublishPage());
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        coverEditOperateUIComponent.v = C2268221DjV.LIZ().LJIIJJI().LJJIII(coverEditOperateUIComponent.getCreationData(), CollectionsKt__CollectionsKt.mutableListOf(data), new InterfaceC758280Ti3() { // from class: X.0Tml
            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
            }

            @Override // X.InterfaceC758280Ti3
            public final void failed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // X.InterfaceC758280Ti3
            public final void start(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
            @Override // X.InterfaceC758280Ti3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onComplete() {
                /*
                    r10 = this;
                    com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent r0 = r1
                    java.lang.String r6 = r0.w
                    r3 = 1
                    if (r6 != 0) goto L23
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r2
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r0 = r0.getCoverModel()
                    boolean r0 = r0.getEnterCoverEditFromSlides()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L1d
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r2
                    java.lang.String r6 = r0.getCoverUrl()
                    if (r6 != 0) goto L23
                L1d:
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r2
                    java.lang.String r6 = com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt.LJIIIZ(r0)
                L23:
                    com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent r2 = r1
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = r2
                    X.0Tfu r0 = r2.vd0()
                    java.util.List r0 = r0.LJJIJLIJ()
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    X.0SwN r0 = (X.InterfaceC741680SwN) r0
                    if (r0 == 0) goto Lb9
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
                    if (r0 == 0) goto Lb9
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r0 = r0.getCoverModel()
                    if (r0 == 0) goto Lb9
                    boolean r0 = r0.getEnterCoverEditFromSlides()
                    if (r0 != r3) goto Lb9
                L49:
                    r4 = 0
                L4a:
                    com.ss.android.ugc.aweme.setting.CoverFusionExperiment r0 = com.ss.android.ugc.aweme.setting.CoverFusionExperiment.INSTANCE
                    boolean r0 = r0.coverEditEnable()
                    if (r0 == 0) goto La2
                    kotlin.Pair r3 = X.C524530Kau.LIZ(r6)
                    java.lang.Object r0 = r3.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r1 = r0.intValue()
                    java.lang.Object r0 = r3.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    if (r1 >= r0) goto Lb7
                L6c:
                    r9 = 1
                L6d:
                    android.app.Activity r5 = X.C2274291DtI.LJ(r2)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.getCreationData()
                    com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
                    java.lang.String r7 = r0.getText()
                    java.lang.String r1 = ""
                    if (r7 != 0) goto L82
                    r7 = r1
                L82:
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.getCreationData()
                    com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
                    java.lang.String r8 = r0.getTitle()
                    if (r8 != 0) goto L91
                    r8 = r1
                L91:
                    X.C758380TiD.LJI(r4, r5, r6, r7, r8, r9)
                    com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent r0 = r1
                    X.0SG4 r2 = r0.D0()
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = r2
                    com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage r0 = com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage.COVER_PREVIEW
                    r2.LIZ(r1, r0)
                    return
                La2:
                    boolean r0 = r2.T0()
                    if (r0 == 0) goto L6c
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r0 = r1.getCoverModel()
                    com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getPickFrameInfo()
                    boolean r0 = X.C0TEI.LJFF(r0)
                    if (r0 != 0) goto Lb7
                    goto L6c
                Lb7:
                    r9 = 0
                    goto L6d
                Lb9:
                    boolean r0 = r2.T0()
                    if (r0 != 0) goto L49
                    r4 = 1
                    goto L4a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C761200Tml.onComplete():void");
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid, String coverPath, boolean z) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                coverEditOperateUIComponent.w = coverPath;
            }
        }, coverEditOperateUIComponent.T0());
        if (coverEditOperateUIComponent.T0()) {
            NoteMobUtils.LJJIJIIJI(coverEditOperateUIComponent.getCreationData());
            return;
        }
        CreationData creationData = coverEditOperateUIComponent.getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cover_preview_click", new ALambdaS901S0100000_17(creationData, 444));
    }
}
