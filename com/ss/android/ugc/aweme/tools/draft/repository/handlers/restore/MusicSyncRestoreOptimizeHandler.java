package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C1900810zSG;
import X.C426490GhA;
import X.C429090GlM;
import X.C750150TNy;
import X.C756890Tfo;
import X.InterfaceC1901150zSo;
import X.InterfaceC426510GhC;
import android.content.Context;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.ugc.aweme.creative.ImportModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class MusicSyncRestoreOptimizeHandler implements InterfaceC426510GhC {
    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ImportModel importModel = params.LIZ.LJJIJ().getImport();
        if (importModel != null && importModel.getEnableDraftReSync()) {
            String str = C1900810zSG.LIZ;
            return C429090GlM.LJII;
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "MusicSync", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicSyncRestoreOptimizeHandler$downloadResource$result$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v30, types: [X.0TS8] */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C429090GlM> emitter) {
                Context applicationContext;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C750150TNy c750150TNyLJJJJI = params.LIZ.LJJJJI();
                if (c750150TNyLJJJJI != null && c750150TNyLJJJJI.LJLJL()) {
                    MusicSyncRestoreOptimizeHandler musicSyncRestoreOptimizeHandler = this;
                    final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(emitter, (SingleEmitter<Boolean>) 725);
                    musicSyncRestoreOptimizeHandler.getClass();
                    C756890Tfo.LIZ().LJFF(new IFoundationAVService.IFetchResourcesListener() { // from class: X.0TS8
                        @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                        public final void onFailed(Exception exc) {
                            aLambdaS893S0100000_9.invoke(Boolean.FALSE);
                        }

                        @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                        public final void onSuccess(String[] strArr) {
                            aLambdaS893S0100000_9.invoke(Boolean.TRUE);
                        }
                    });
                    return;
                }
                List<MultiEditVideoSegmentRecordData> segmentDataList = params.LIZ.LJJLJLI().curMultiEditVideoRecordData.segmentDataList;
                Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
                Iterator<T> it = segmentDataList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MultiEditVideoSegmentRecordData) it.next()).convertModel());
                }
                MusicSyncRestoreOptimizeHandler musicSyncRestoreOptimizeHandler2 = this;
                C426490GhA c426490GhA = params;
                Context context = c426490GhA.LIZJ.get();
                if (context != null) {
                    applicationContext = context.getApplicationContext();
                } else {
                    applicationContext = null;
                }
                String strLJJIII = c426490GhA.LIZ.LJJIII();
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                final ALambdaS585S0200000_9 aLambdaS585S0200000_9 = new ALambdaS585S0200000_9(c426490GhA, (C426490GhA) emitter, (SingleEmitter<C429090GlM>) 16);
                musicSyncRestoreOptimizeHandler2.getClass();
                StringBuilder sb = new StringBuilder();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append(((MediaModel) arrayList.get(i)).getDuration());
                    if (i < arrayList.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C756890Tfo.LIZ().LIZLLL(applicationContext, arrayList.size(), sb.toString(), arrayList, strLJJIII, new InterfaceC1901150zSo() { // from class: X.0G1Z
                    @Override // X.InterfaceC1901150zSo
                    public final void LJ() {
                    }

                    @Override // X.InterfaceC1901150zSo
                    public final void LJFF() {
                    }

                    @Override // X.InterfaceC1901150zSo
                    public final void LJI() {
                    }

                    @Override // X.InterfaceC1901150zSo
                    public final void LIZ() {
                        aLambdaS585S0200000_9.invoke(objectRef.element, Boolean.TRUE);
                    }

                    @Override // X.InterfaceC1901150zSo
                    public final void LIZIZ() {
                        aLambdaS585S0200000_9.invoke(objectRef.element, Boolean.FALSE);
                    }

                    @Override // X.InterfaceC1901150zSo
                    public final void LIZLLL() {
                        aLambdaS585S0200000_9.invoke(objectRef.element, Boolean.TRUE);
                    }

                    @Override // X.InterfaceC1901150zSo
                    public final void LJII() {
                        aLambdaS585S0200000_9.invoke(objectRef.element, Boolean.FALSE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1901150zSo
                    public final void LIZJ(List<? extends AVMusic> list) {
                        objectRef.element = list;
                        aLambdaS585S0200000_9.invoke(list, Boolean.TRUE);
                    }
                }, 0);
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "MusicSync", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
