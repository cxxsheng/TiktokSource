package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S0500000_18;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class ImageTemplateEffectRestoreHandler implements InterfaceC426510GhC {
    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    public ImageTemplateEffectRestoreHandler() {
        NLE.LIZ.LIZIZ(false);
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static String LJFF(C426490GhA c426490GhA) {
        if (c426490GhA.LIZ.LLJILLL() && (c426490GhA.LIZ.LJJLIIIIJ() instanceof InfiniProjectData)) {
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = c426490GhA.LIZ.LJJLIIIIJ();
            Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
            String nleString = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData())).getNleString();
            if (nleString == null) {
                return "";
            }
            return nleString;
        }
        String strLJLILLLLZI = c426490GhA.LIZ.LJLILLLLZI();
        Intrinsics.checkNotNullExpressionValue(strLJLILLLLZI, "getNleData(...)");
        return strLJLILLLLZI;
    }

    public static List LJ(C426490GhA c426490GhA) {
        if (c426490GhA.LIZ.LLJILLL()) {
            if (c426490GhA.LIZ.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = c426490GhA.LIZ.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                List<InfiniPackData> packData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData();
                ArrayList arrayList = new ArrayList();
                for (Object obj : packData) {
                    InfiniPackData infiniPackData = (InfiniPackData) obj;
                    if (infiniPackData.getEditPageEffectData() != null) {
                        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                        Intrinsics.checkNotNull(editPageEffectData);
                        if (editPageEffectData.getSlideImageTemplateModel() != null) {
                            arrayList.add(obj);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InfiniEditEffectData editPageEffectData2 = ((InfiniPackData) it.next()).getEditPageEffectData();
                    Intrinsics.checkNotNull(editPageEffectData2);
                    SlideImageTemplateModel slideImageTemplateModel = editPageEffectData2.getSlideImageTemplateModel();
                    Intrinsics.checkNotNull(slideImageTemplateModel);
                    arrayList2.add(slideImageTemplateModel);
                }
                return arrayList2;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c426490GhA.LIZ.LJZI());
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        C429090GlM c429090GlM;
        Intrinsics.checkNotNullParameter(params, "params");
        List<SlideImageTemplateModel> listLJ = LJ(params);
        if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
            for (SlideImageTemplateModel slideImageTemplateModel : listLJ) {
                if (slideImageTemplateModel == null) {
                    c429090GlM = C429090GlM.LJI;
                } else {
                    boolean useImageTemplate = slideImageTemplateModel.getUseImageTemplate();
                    String templateId = slideImageTemplateModel.getTemplateId();
                    NLEEditor nLEEditor = new NLEEditor();
                    nLEEditor.LJIILIIL(LJFF(params));
                    if (useImageTemplate) {
                        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEEditor.LJIIIZ().LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                        while (true) {
                            NLETrack nLETrack = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            NLETrack next = it.next();
                            if (next.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                                if (next == null || templateId == null || templateId.length() == 0) {
                                    break;
                                }
                                C2268221DjV.LIZ().LJJIJIIJI();
                                if (!CreativeImageTemplateService.LIZ.LIZJ(templateId)) {
                                    slideImageTemplateModel.setUseImageTemplate(false);
                                    AwemeDraft awemeDraft = params.LIZ;
                                    ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEEditor.LJIIIZ().LJJLIIIJL();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                                    Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        NLETrack next2 = it2.next();
                                        if (next2.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                                            nLETrack = next2;
                                            break;
                                        }
                                    }
                                    NLETrack nLETrack2 = nLETrack;
                                    if (nLETrack2 != null) {
                                        nLEEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(nLETrack2);
                                        nLEEditor.LIZJ();
                                        nLEEditor.LJFF();
                                    }
                                    String strLJIIZILJ = nLEEditor.LJIIZILJ();
                                    Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
                                    awemeDraft.LLLLLL(strLJIIZILJ);
                                    final Context context = params.LIZJ.get();
                                    if (context != null) {
                                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                        QmiHandler.setName2(transmitHandler, "ImageTemplateEffectRestoreHandler_checkImageTemplateStatus");
                                        transmitHandler.post(new Runnable() { // from class: X.0TSA
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                CreativeStyleToastFactory.LIZJ(context, "部分模板已下架，请尝试其他模板");
                                            }
                                        });
                                    }
                                    c429090GlM = C429090GlM.LJI;
                                } else {
                                    c429090GlM = C429090GlM.LJII;
                                }
                            }
                        }
                        c429090GlM = C429090GlM.LJI;
                    } else {
                        c429090GlM = C429090GlM.LJI;
                    }
                }
                if (Intrinsics.areEqual(c429090GlM, C429090GlM.LJII)) {
                    return C429090GlM.LJII;
                }
            }
        }
        return C429090GlM.LJI;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.List] */
    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        NLETrack next;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIILIIL(LJFF(params));
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack = next;
        if (nLETrack != null && !nLETrack.getEnable()) {
            nLETrack.setEnable(true);
            nLEEditor.LIZJ();
            nLEEditor.LJFF();
            String strLJIIZILJ = nLEEditor.LJIIZILJ();
            if (params.LIZ.LLJILLL()) {
                if (params.LIZ.LJJLIIIIJ() instanceof InfiniProjectData) {
                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = params.LIZ.LJJLIIIIJ();
                    Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                    ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData())).setNleString(strLJIIZILJ);
                }
            } else {
                params.LIZ.LLLLLL(strLJIIZILJ);
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LJ(params);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        C2268221DjV.LIZ().LJLLI().LIZIZ();
        Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ImageTemplateEffectRestoreHandler$downloadResource$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                objectRef2.element = (T) DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS534S0200000_9((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) 48));
                AtomicInteger atomicInteger = new AtomicInteger(objectRef.element.size());
                List<SlideImageTemplateModel> list = objectRef.element;
                ImageTemplateEffectRestoreHandler imageTemplateEffectRestoreHandler = this;
                C426490GhA c426490GhA = params;
                for (SlideImageTemplateModel slideImageTemplateModel : list) {
                    C2268221DjV.LIZ().LJLLI().LIZ(slideImageTemplateModel.getTemplateStr(), new ALambdaS30S0500000_18(imageTemplateEffectRestoreHandler, (ImageTemplateEffectRestoreHandler) atomicInteger, (AtomicInteger) emitter, (SingleEmitter<C429090GlM>) slideImageTemplateModel, (SlideImageTemplateModel) c426490GhA, (C426490GhA) 1));
                }
            }
        }).blockingGet();
        Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
        return (C429090GlM) objBlockingGet;
    }
}
