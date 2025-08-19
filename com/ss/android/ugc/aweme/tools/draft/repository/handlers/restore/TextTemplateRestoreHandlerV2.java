package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GU1;
import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.C762240ToR;
import X.InterfaceC426510GhC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TextTemplateRestoreHandlerV2 implements InterfaceC426510GhC {
    public static final HashMap<String, String> LJFF = MapsKt__MapsKt.hashMapOf(TuplesKt.to("sticker", "new_text_template_sticker_anim"), TuplesKt.to("text", "new_text_template_text_anim"), TuplesKt.to("fonts", "new_text_template_font"), TuplesKt.to("default", "new_text_template_sticker"), TuplesKt.to("flower", "new_text_template_flower"));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(670));
    public List<? extends StickerItemModel> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    public Disposable LJ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    public final C0GU1 LJI() {
        return (C0GU1) this.LIZ.getValue();
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C429090GlM.LJII;
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static void LJII(AwemeDraft awemeDraft, String str) {
        if (AwemeDraftExtension.LJIJI(awemeDraft) && (awemeDraft.LJJLIIIIJ() instanceof InfiniProjectData)) {
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
            Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
            ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getProjectStickerData().getInvalidTextTemplate().add(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List<? extends com.ss.android.ugc.aweme.editSticker.model.StickerItemModel>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
        ?? EmptyList;
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "GenericTemplateRestoreHandler", null);
        AwemeDraft awemeDraft = params.LIZ;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LLJILLL()) {
            EmptyList = new ArrayList();
            if (awemeDraft.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                Iterator it = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData().iterator();
                while (it.hasNext()) {
                    InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
                    if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                        for (Object obj : list) {
                            Intrinsics.checkNotNull(obj);
                            EmptyList.add(obj);
                        }
                    }
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZIZ = EmptyList;
        this.LIZJ = AwemeDraftExtension.LJIIL(params.LIZ);
        this.LIZLLL = AwemeDraftExtension.LJIIIIZZ(params.LIZ);
        System.currentTimeMillis();
        if (this.LIZIZ.isEmpty() || (this.LIZJ.isEmpty() && this.LIZLLL.isEmpty())) {
            return C429090GlM.LJI;
        }
        LJ();
        C429090GlM c429090GlM = (C429090GlM) Single.create(new TextTemplateRestoreHandlerV2$downloadResource$result$1(this, progressCallback, params)).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "GenericTemplateRestoreHandler", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }

    public final void LJFF(final String str, Map<String, ? extends List<C762240ToR>> map, final Function4<? super String, ? super String, ? super Boolean, ? super String, Unit> function4, final Function0<Unit> function0) {
        Object next;
        final AtomicInteger atomicInteger = new AtomicInteger(map.size());
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            String str2 = LJFF.get(entry.getKey());
            if (str2 == null) {
                if (atomicInteger.decrementAndGet() == 0) {
                    function0.invoke();
                }
            } else {
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    C762240ToR c762240ToR = (C762240ToR) obj;
                    Intrinsics.checkNotNullParameter(c762240ToR, "<this>");
                    if (true ^ Intrinsics.areEqual(c762240ToR.LIZIZ(), "0")) {
                        arrayList.add(obj);
                    }
                }
                final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strLIZ = ((C762240ToR) it.next()).LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    arrayList2.add(strLIZ);
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", str2));
                Iterator<T> it2 = this.LIZIZ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((StickerItemModel) next).stickerId, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                StickerItemModel stickerItemModel = (StickerItemModel) next;
                if (stickerItemModel == null) {
                    function4.invoke("no sticker", String.valueOf(arrayList2), Boolean.TRUE, str);
                } else if (arrayList2.isEmpty() && atomicInteger.decrementAndGet() == 0) {
                    function0.invoke();
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    try {
                        Result.m1866constructorimpl(Boolean.valueOf(linkedHashSet.addAll(((TextTemplateStickerModel) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextTemplateStickerModel.class)).getDependResPathList())));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.tex41", "fetchNewTextTemplateEffectsInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Iterator it3 = CollectionsKt___CollectionsKt.toList(linkedHashSet).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!FileHelper.LIZ((String) it3.next())) {
                                LJI().LJJLIIIIJ(arrayList2, mapMapOf, new IFetchEffectListByIdsListener() { // from class: X.0GYn
                                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                                    public final void onFail(ExceptionResult exceptionResult) {
                                        String msg;
                                        Function4<String, String, Boolean, String, Unit> function42 = function4;
                                        if (function42 != null) {
                                            if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                                                msg = "";
                                            }
                                            function42.invoke(msg, arrayList2.toString(), Boolean.TRUE, str);
                                        }
                                    }

                                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                    public final void onSuccess(EffectListResponse effectListResponse) {
                                        final List<Effect> data;
                                        EffectListResponse effectListResponse2 = effectListResponse;
                                        if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null) {
                                            TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV2 = this;
                                            final AtomicInteger atomicInteger2 = atomicInteger;
                                            final Function0<Unit> function02 = function0;
                                            final Function4<String, String, Boolean, String, Unit> function42 = function4;
                                            final List<String> list = arrayList2;
                                            final String str3 = str;
                                            textTemplateRestoreHandlerV2.LJI().LJJIIZI(data, new IFetchEffectListListener() { // from class: X.0GYm
                                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                public final void onSuccess(List<Effect> list2) {
                                                    Function0<Unit> function03;
                                                    if (atomicInteger2.decrementAndGet() == 0 && (function03 = function02) != null) {
                                                        function03.invoke();
                                                    }
                                                }

                                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                                                public final void onFail(ExceptionResult exceptionResult) {
                                                    String msg;
                                                    String msg2;
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("TextTemplateEffectDownloadHandler 下载各个依赖的effect资源 [onFail]: ");
                                                    if (exceptionResult != null) {
                                                        msg = exceptionResult.getMsg();
                                                    } else {
                                                        msg = null;
                                                    }
                                                    sb.append(msg);
                                                    StringBuilderCache.release(sb);
                                                    Function4<String, String, Boolean, String, Unit> function43 = function42;
                                                    if (function43 != null) {
                                                        if (exceptionResult == null || (msg2 = exceptionResult.getMsg()) == null) {
                                                            msg2 = "";
                                                        }
                                                        function43.invoke(msg2, list.toString(), Boolean.TRUE, str3);
                                                    }
                                                }
                                            });
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            function0.invoke();
                            break;
                        }
                    }
                }
            }
        }
    }
}
