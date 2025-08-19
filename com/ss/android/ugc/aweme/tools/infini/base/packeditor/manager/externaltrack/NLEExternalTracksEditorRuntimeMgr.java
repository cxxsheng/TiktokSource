package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.externaltrack;

import X.C725320SQl;
import X.C766930Tw0;
import X.C766990Tw6;
import X.InterfaceC725460SQz;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLEExternalTracksEditorRuntimeMgr implements InterfaceC725460SQz<INLEMainTrackEditorRuntime> {
    public final NLEModel LIZ;
    public final Function0<C725320SQl> LIZIZ;
    public final Function2<INLEEditor, BaseOperation, Unit> LIZJ;
    public List<NLETrackEditorRuntimeImpl> LIZLLL;

    @Override // X.InterfaceC725460SQz
    public final Object LIZ() {
        for (NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl : this.LIZLLL) {
            if (Intrinsics.areEqual(nLETrackEditorRuntimeImpl.LJJIIJ(), "duel_track")) {
                return nLETrackEditorRuntimeImpl;
            }
        }
        return null;
    }

    public final List<NLETrackEditorRuntimeImpl> LIZIZ() {
        ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            String strLIZ = C766930Tw0.LIZ(nLETrack);
            if (strLIZ != null && strLIZ.length() != 0 && !nLETrack.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            NLEModel nLEModel = this.LIZ;
            Function0<C725320SQl> function0 = this.LIZIZ;
            Intrinsics.checkNotNull(nLETrack2);
            String strLIZ2 = C766930Tw0.LIZ(nLETrack2);
            Intrinsics.checkNotNull(strLIZ2);
            NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl = new NLETrackEditorRuntimeImpl(nLEModel, function0, new C766990Tw6(false, strLIZ2));
            nLETrackEditorRuntimeImpl.LIZJ = new ALambdaS491S0200000_18(this, nLETrackEditorRuntimeImpl, 130);
            arrayList2.add(nLETrackEditorRuntimeImpl);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC725460SQz
    public final void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<NLETrackEditorRuntimeImpl> listLIZIZ = LIZIZ();
        this.LIZLLL = listLIZIZ;
        Iterator<NLETrackEditorRuntimeImpl> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(nleModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NLEExternalTracksEditorRuntimeMgr(NLEModel nleModel, Function0<? extends C725320SQl> nleSession, Function2<? super INLEEditor, ? super BaseOperation, Unit> handleOperationDelegate) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        Intrinsics.checkNotNullParameter(handleOperationDelegate, "handleOperationDelegate");
        this.LIZ = nleModel;
        this.LIZIZ = nleSession;
        this.LIZJ = handleOperationDelegate;
        this.LIZLLL = LIZIZ();
    }
}
