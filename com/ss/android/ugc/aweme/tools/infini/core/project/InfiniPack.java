package com.ss.android.ugc.aweme.tools.infini.core.project;

import X.C0TWZ;
import X.C620802Nn;
import X.C760450TlY;
import X.C767430Two;
import X.InterfaceC1386520m4l;
import X.InterfaceC741680SwN;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS40S2200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPack implements InterfaceC1386520m4l<InfiniPackData, PackComposer> {
    public static Function1<? super InfiniPack, ? extends InterfaceC741680SwN> LJIIIIZZ;
    public final C760450TlY LIZ;
    public final InfiniPackData LIZIZ;
    public final CreationData LIZJ;
    public InterfaceC741680SwN LIZLLL;
    public NLEModel LJ;
    public NLEModel LJFF;
    public InfiniMultiNLEHelper LJI;
    public final Lazy LJII;

    public /* synthetic */ InfiniPack() {
        throw null;
    }

    public final String toString() {
        return this.LIZIZ.getUuid();
    }

    public final PackEditorRuntime getEditor() {
        return (PackEditorRuntime) this.LJII.getValue();
    }

    public final boolean LJIILJJIL() {
        NLEModel nLEModel = this.LJ;
        NLEModel nLEModel2 = null;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        NLEModel nLEModel3 = this.LJFF;
        if (nLEModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initModelSnapShot");
        } else {
            nLEModel2 = nLEModel3;
        }
        return !nLEModel.unorderEquals(nLEModel2, false);
    }

    public final void LJJ() {
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pack(");
        sb.append(hashCode());
        sb.append(").updateSnapShot");
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        ToolsExtKt.runInUIThread(new ALambdaS849S0100000_18(this, 451));
    }

    public final void LJ() {
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pack(");
        sb.append(hashCode());
        sb.append(").storeNLEOnly");
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        InfiniPackData infiniPackData = this.LIZIZ;
        NLEEditor nLEEditor = new NLEEditor();
        NLEModel nLEModel = this.LJ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        nLEEditor.LJIILLIIL(nLEModel);
        nLEEditor.LIZJ();
        nLEEditor.LJFF();
        infiniPackData.setNleString(nLEEditor.LJIIZILJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJIL() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r3.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIJ(r0)
            r2 = 0
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r3.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIJIIJIL(r0)
            if (r0 != 0) goto L39
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r3.getEditor()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime r0 = r0.LJIIJ()
            java.util.List r1 = r0.LLJ()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L3a
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3a
        L2a:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r3.getEditor()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditorRuntime r0 = r0.LJIILIIL()
            boolean r0 = r0.LJZI()
            if (r0 == 0) goto L39
        L38:
            r2 = 1
        L39:
            return r2
        L3a:
            java.util.Iterator r1 = r1.iterator()
        L3e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r1.next()
            X.0Sgu r0 = (X.InterfaceC732090Sgu) r0
            com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration r0 = r0.LJII()
            boolean r0 = r0.hasPreMvp()
            if (r0 == 0) goto L3e
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack.LJJJIL():boolean");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0255  */
    @Override // X.InterfaceC1386520m4l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData LIZ(boolean r21) {
        /*
            Method dump skipped, instructions count: 1129
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack.LIZ(boolean):com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData");
    }

    public final void LJJJI(PackComposer composer, Pair<Integer, Integer> surfaceSize) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pack(");
        sb.append(hashCode());
        sb.append(").restoreFirstTime | start | composer(");
        sb.append(composer);
        sb.append("), surfaceSize(");
        sb.append(surfaceSize);
        sb.append(')');
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        NLEModel nLEModelInvoke = this.LIZ.LIZ.invoke(this, composer, surfaceSize, this.LIZJ, this.LIZIZ);
        this.LJ = nLEModelInvoke;
        if (nLEModelInvoke == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModelInvoke = null;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLEModelInvoke.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot = next;
            if (this.LIZIZ.getOriginDataList().size() > i) {
                InfiniClipOriginalData infiniClipOriginalData = this.LIZIZ.getOriginDataList().get(i);
                String uuid = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                infiniClipOriginalData.updateUUID(uuid);
            } else {
                ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                C767430Two c767430Two2 = C767430Two.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Pack(");
                sb2.append(hashCode());
                sb2.append(").restoreFirstTime | slot ");
                NLEModel nLEModel = this.LJ;
                if (nLEModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleModel");
                    nLEModel = null;
                }
                ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLEModel.LJJJLL().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayListLJJLIIJ2, null, null, null, 0, null, AFLambdaS367S0000000_13.get$arr$(209), 31, null));
                sb2.append(", origin ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ.getOriginDataList(), null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(485), 31, null));
                toolsLogger2.LIZIZ(c767430Two2, StringBuilderCache.release(sb2));
            }
            i = i2;
        }
        LJJ();
        ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
        C767430Two c767430Two3 = C767430Two.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Pack(");
        sb3.append(hashCode());
        sb3.append(").restoreFirstTime | end | cost ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        toolsLogger3.LIZ(c767430Two3, StringBuilderCache.release(sb3));
    }

    public InfiniPack(C760450TlY config, InfiniPackData data, CreationData creationData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = config;
        this.LIZIZ = data;
        this.LIZJ = creationData;
        Function1<? super InfiniPack, ? extends InterfaceC741680SwN> function1 = LJIIIIZZ;
        Intrinsics.checkNotNull(function1);
        this.LIZLLL = function1.invoke(this);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 450));
    }

    public final boolean LJIIIZ(String clipUUID, String newFilePath, RenderBuz buz) {
        LivePhotoDraftModel livePhotoModel;
        Object next;
        String creationId;
        InfiniPackLivePhotoData livePhotoData;
        CreationData creationData;
        LivePhotoDraftModel livePhotoModel2;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(clipUUID, "clipUUID");
        Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
        Intrinsics.checkNotNullParameter(buz, "buz");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pack(");
        sb.append(hashCode());
        sb.append(").replaceResource | clipUUID(");
        sb.append(clipUUID);
        sb.append("), newFilePath(");
        sb.append(newFilePath);
        sb.append("), buz(");
        sb.append(buz);
        sb.append(')');
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        File file = new File(newFilePath);
        if (file.isFile() && file.exists()) {
            Iterator<T> it = this.LIZIZ.getOriginDataList().iterator();
            while (true) {
                livePhotoModel = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((InfiniClipOriginalData) next).getClipUUID(), clipUUID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
            if (infiniClipOriginalData == null) {
                ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                C767430Two c767430Two2 = C767430Two.LIZIZ;
                StringBuilder sb2 = new StringBuilder("Pack(");
                sb2.append(hashCode());
                sb2.append(").replaceResource | fail, ");
                sb2.append(clipUUID);
                sb2.append(" not exist , current clipList ");
                List<InfiniClipOriginalData> originDataList = this.LIZIZ.getOriginDataList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                Iterator<T> it2 = originDataList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InfiniClipOriginalData) it2.next()).getClipUUID());
                }
                sb2.append(arrayList);
                toolsLogger2.LIZIZ(c767430Two2, sb2.toString());
                return false;
            }
            ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
            C767430Two c767430Two3 = C767430Two.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Pack(");
            sb3.append(hashCode());
            sb3.append(").replaceResource | success, replace ");
            sb3.append(infiniClipOriginalData.getDraftDirFilePath());
            sb3.append(" to ");
            sb3.append(newFilePath);
            toolsLogger3.LIZJ(c767430Two3, StringBuilderCache.release(sb3));
            CreationData creationData2 = this.LIZJ;
            if (creationData2 == null || (editContextModel = creationData2.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
                creationId = "unknown";
            }
            infiniClipOriginalData.updateFilePath(creationId, newFilePath);
            CreationData creationData3 = this.LIZJ;
            if (creationData3 != null) {
                livePhotoModel = creationData3.getLivePhotoModel();
            }
            if (C0TWZ.LIZJ(livePhotoModel) && (creationData = this.LIZJ) != null && (livePhotoModel2 = creationData.getLivePhotoModel()) != null) {
                livePhotoModel2.setVideoSource(newFilePath);
            }
            if (InfiniPackDataReviewerExtKt.LJJJJLL(this.LIZIZ)) {
                InfiniResourceMode type = infiniClipOriginalData.getType();
                if (type == InfiniResourceMode.VIDEO) {
                    InfiniPackLivePhotoData livePhotoData2 = this.LIZIZ.getLivePhotoData();
                    if (livePhotoData2 != null) {
                        this.LIZIZ.setLivePhotoData(livePhotoData2.copy(newFilePath, livePhotoData2.videoWidth, livePhotoData2.videoHeight, livePhotoData2.videoDuration, livePhotoData2.videoRotation, livePhotoData2.imageSource, livePhotoData2.imageWidth, livePhotoData2.imageHeight, livePhotoData2.imageRotation, livePhotoData2.coverPresentTimestampUS, livePhotoData2.effectId, livePhotoData2.effectPath, livePhotoData2.mode, livePhotoData2.originPath, livePhotoData2.version));
                    }
                } else if (type == InfiniResourceMode.IMAGE && (livePhotoData = this.LIZIZ.getLivePhotoData()) != null) {
                    this.LIZIZ.setLivePhotoData(livePhotoData.copy(livePhotoData.videoSource, livePhotoData.videoWidth, livePhotoData.videoHeight, livePhotoData.videoDuration, livePhotoData.videoRotation, newFilePath, livePhotoData.imageWidth, livePhotoData.imageHeight, livePhotoData.imageRotation, livePhotoData.coverPresentTimestampUS, livePhotoData.effectId, livePhotoData.effectPath, livePhotoData.mode, livePhotoData.originPath, livePhotoData.version));
                }
            }
            C620802Nn.LIZ(new ALambdaS40S2200000_18(this, clipUUID, newFilePath, buz, 1));
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Pack(");
        sb4.append(hashCode());
        sb4.append(").replaceResource | fail, is newFilePath ");
        sb4.append(newFilePath);
        sb4.append(" exist? ");
        sb4.append(file.exists());
        sb4.append(' ');
        toolsLogger.LIZIZ(c767430Two, StringBuilderCache.release(sb4));
        return false;
    }
}
