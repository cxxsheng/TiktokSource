package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC758270Ti2;
import X.C0S6T;
import X.C1G59;
import X.C2268221DjV;
import X.C756760Tfb;
import X.InterfaceC758280Ti3;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$showDiagnosePanel$1$1$1;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$6(Object obj) {
        super(0, obj, CoverEditOperateUIComponent.class, "coverReDiagnose", "coverReDiagnose()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.receiver;
        if (!coverEditOperateUIComponent.B) {
            coverEditOperateUIComponent.B = true;
            coverEditOperateUIComponent.X0();
            AbstractC758270Ti2 abstractC758270Ti2 = coverEditOperateUIComponent.v;
            if (abstractC758270Ti2 != null) {
                C2268221DjV.LIZ().LJIIJJI().LIZJ(abstractC758270Ti2);
            }
            coverEditOperateUIComponent.vd0().LIZ(false);
            final InfiniPackData data = coverEditOperateUIComponent.I0().r5().getData();
            data.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(coverEditOperateUIComponent.D0().LIZIZ(data, DataDiff$Stage.COVER_PREVIEW, C756760Tfb.LIZIZ));
            C0S6T c0s6t = C0S6T.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preview:hasEdited:");
            sb.append(data.getEditedData().getEditTwiceWhenBackToEditPageFromPublishPage());
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
            coverEditOperateUIComponent.v = C2268221DjV.LIZ().LJIIJJI().LJJIII(coverEditOperateUIComponent.getCreationData(), CollectionsKt__CollectionsKt.mutableListOf(data), new InterfaceC758280Ti3() { // from class: X.0Tmm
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

                @Override // X.InterfaceC758280Ti3
                public final void onComplete() {
                    CoverEditOperateUIComponent coverEditOperateUIComponent2 = coverEditOperateUIComponent;
                    InfiniPackData infiniPackData = data;
                    String path = coverEditOperateUIComponent2.w;
                    if (path == null) {
                        path = CoverExtKt.LJIIIZ(infiniPackData);
                    }
                    Keva keva = C04G0.LIZ;
                    Intrinsics.checkNotNullParameter(path, "path");
                    C04G0.LIZIZ = path;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(coverEditOperateUIComponent2), null, null, new CoverEditOperateUIComponent$showDiagnosePanel$1$1$1(coverEditOperateUIComponent2, C2274291DtI.LJ(coverEditOperateUIComponent2), path, null), 3, null);
                    coverEditOperateUIComponent.D0().LIZ(data, DataDiff$Stage.COVER_DIAGNOSIS);
                }

                @Override // X.InterfaceC758280Ti3
                public final void LIZIZ(String uuid, String coverPath, boolean z) {
                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                    Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                    coverEditOperateUIComponent.w = coverPath;
                }
            }, true);
        }
    }
}
