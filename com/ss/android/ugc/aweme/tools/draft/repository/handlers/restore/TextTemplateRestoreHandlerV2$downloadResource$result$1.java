package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C426490GhA;
import X.C429090GlM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2$downloadResource$result$1;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS39S1400000_18;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TextTemplateRestoreHandlerV2$downloadResource$result$1<T> implements SingleOnSubscribe {
    public final /* synthetic */ TextTemplateRestoreHandlerV2 LIZ;
    public final /* synthetic */ Function1<Integer, Unit> LIZIZ;
    public final /* synthetic */ C426490GhA LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public TextTemplateRestoreHandlerV2$downloadResource$result$1(TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV2, Function1<? super Integer, Unit> function1, C426490GhA c426490GhA) {
        this.LIZ = textTemplateRestoreHandlerV2;
        this.LIZIZ = function1;
        this.LIZJ = c426490GhA;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this.LIZ.LJ = DraftRepositoryUtilsKt.LJ(this.LIZIZ, 20L, 1.5d, new ALambdaS840S0100000_9(emitter, (SingleEmitter<C429090GlM>) 285));
        final AtomicInteger atomicInteger = new AtomicInteger(CollectionsKt___CollectionsKt.distinct(this.LIZ.LIZJ).size() + CollectionsKt___CollectionsKt.distinct(this.LIZ.LIZLLL).size());
        List listDistinct = CollectionsKt___CollectionsKt.distinct(this.LIZ.LIZJ);
        final TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV2 = this.LIZ;
        final C426490GhA c426490GhA = this.LIZJ;
        int i = 0;
        for (T t2 : listDistinct) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final String str = (String) t2;
            textTemplateRestoreHandlerV2.LJI().downloadEffect(str, new IFetchEffectListener() { // from class: X.0ToM
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Object next;
                    Effect effect2 = effect;
                    if (effect2 != null) {
                        final String str2 = str;
                        final TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV22 = textTemplateRestoreHandlerV2;
                        final C426490GhA c426490GhA2 = c426490GhA;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        final SingleEmitter<C429090GlM> singleEmitter = emitter;
                        List<C762240ToR> listLIZ = C762220ToP.LIZ(effect2.getSdkExtra());
                        if (listLIZ != null) {
                            if (listLIZ.isEmpty()) {
                                TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV22, c426490GhA2, atomicInteger2, singleEmitter, str2, false, null, null);
                                return;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<T> it = listLIZ.iterator();
                            while (true) {
                                String str3 = "";
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next2 = it.next();
                                String strLIZJ = ((C762240ToR) next2).LIZJ();
                                if (strLIZJ != null) {
                                    str3 = strLIZJ;
                                }
                                Object arrayList = linkedHashMap.get(str3);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(str3, arrayList);
                                }
                                ((List) arrayList).add(next2);
                            }
                            if (ABManager.getInstance().getBooleanValue(true, "fix_new_text_template_report_error", 31744, true) && C762210ToO.LIZ(effect2)) {
                                textTemplateRestoreHandlerV22.LJFF(str2, linkedHashMap, new Function4<String, String, Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2$downloadResource$result$1$2$1$onSuccess$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(String str4, String str5, Boolean bool, String str6) {
                                        String msg = str4;
                                        String effectId = str5;
                                        bool.booleanValue();
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        Intrinsics.checkNotNullParameter(effectId, "effectId");
                                        TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV22, c426490GhA2, atomicInteger2, singleEmitter, effectId, true, str6, null);
                                        return Unit.INSTANCE;
                                    }
                                }, new ALambdaS39S1400000_18(str2, (String) textTemplateRestoreHandlerV22, (TextTemplateRestoreHandlerV2) c426490GhA2, (C426490GhA) atomicInteger2, (AtomicInteger) singleEmitter, (SingleEmitter<C429090GlM>) 1));
                                return;
                            }
                            final Function4<String, String, Boolean, String, Unit> function4 = new Function4<String, String, Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2$downloadResource$result$1$2$1$onSuccess$1$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(String str4, String str5, Boolean bool, String str6) {
                                    String msg = str4;
                                    String effectId = str5;
                                    bool.booleanValue();
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                                    TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV22, c426490GhA2, atomicInteger2, singleEmitter, effectId, true, str6, msg);
                                    return Unit.INSTANCE;
                                }
                            };
                            final ALambdaS39S1400000_18 aLambdaS39S1400000_18 = new ALambdaS39S1400000_18(str2, (String) textTemplateRestoreHandlerV22, (TextTemplateRestoreHandlerV2) c426490GhA2, (C426490GhA) atomicInteger2, (AtomicInteger) singleEmitter, (SingleEmitter<C429090GlM>) 2);
                            textTemplateRestoreHandlerV22.getClass();
                            final AtomicInteger atomicInteger3 = new AtomicInteger(linkedHashMap.size());
                            Iterator it2 = linkedHashMap.entrySet().iterator();
                            while (it2.hasNext()) {
                                Iterable iterable = (Iterable) ((Map.Entry) it2.next()).getValue();
                                final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                                Iterator it3 = iterable.iterator();
                                while (it3.hasNext()) {
                                    String strLIZ = ((C762240ToR) it3.next()).LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    arrayList2.add(strLIZ);
                                }
                                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", "dependence"));
                                Iterator<T> it4 = textTemplateRestoreHandlerV22.LIZIZ.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        if (Intrinsics.areEqual(((StickerItemModel) next).stickerId, str2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                StickerItemModel stickerItemModel = (StickerItemModel) next;
                                if (stickerItemModel == null) {
                                    function4.invoke("no sticker", arrayList2.toString(), Boolean.TRUE, str2);
                                } else {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    try {
                                        Result.m1866constructorimpl(Boolean.valueOf(linkedHashSet.addAll(((TextTemplateStickerModel) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextTemplateStickerModel.class)).getDependResPathList())));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.tex41", "feteffi", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    Iterator it5 = CollectionsKt___CollectionsKt.toList(linkedHashSet).iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            if (!FileHelper.LIZ((String) it5.next())) {
                                                textTemplateRestoreHandlerV22.LJI().LJJLIIIIJ(arrayList2, mapMapOf, new IFetchEffectListByIdsListener() { // from class: X.0GYo
                                                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                                                    public final void onFail(ExceptionResult exceptionResult) {
                                                        String msg;
                                                        Function4<String, String, Boolean, String, Unit> function42 = function4;
                                                        if (function42 != null) {
                                                            if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                                                                msg = "";
                                                            }
                                                            function42.invoke(msg, arrayList2.toString(), Boolean.TRUE, str2);
                                                        }
                                                    }

                                                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                    public final void onSuccess(EffectListResponse effectListResponse) {
                                                        final List<Effect> data;
                                                        EffectListResponse effectListResponse2 = effectListResponse;
                                                        if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null) {
                                                            TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV23 = textTemplateRestoreHandlerV22;
                                                            final AtomicInteger atomicInteger4 = atomicInteger3;
                                                            final Function0<Unit> function0 = aLambdaS39S1400000_18;
                                                            final Function4<String, String, Boolean, String, Unit> function42 = function4;
                                                            final List<String> list = arrayList2;
                                                            final String str4 = str2;
                                                            textTemplateRestoreHandlerV23.LJI().LJJIIZI(data, new IFetchEffectListListener() { // from class: X.0GYl
                                                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                                public final void onSuccess(List<Effect> list2) {
                                                                    Function0<Unit> function02;
                                                                    if (atomicInteger4.decrementAndGet() == 0 && (function02 = function0) != null) {
                                                                        function02.invoke();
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
                                                                        function43.invoke(msg2, list.toString(), Boolean.TRUE, str4);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else {
                                            aLambdaS39S1400000_18.invoke();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV2, c426490GhA, atomicInteger, emitter, str, false, null, e.getMsg());
                }
            });
            i = i2;
        }
        List listDistinct2 = CollectionsKt___CollectionsKt.distinct(this.LIZ.LIZLLL);
        final TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV22 = this.LIZ;
        final C426490GhA c426490GhA2 = this.LIZJ;
        int i3 = 0;
        for (T t3 : listDistinct2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final String str2 = (String) t3;
            textTemplateRestoreHandlerV22.LJI().downloadEffect(str2, new IFetchEffectListener() { // from class: X.0ToN
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (effect2 != null) {
                        String str3 = str2;
                        final TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV23 = textTemplateRestoreHandlerV22;
                        final C426490GhA c426490GhA3 = c426490GhA2;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        final SingleEmitter<C429090GlM> singleEmitter = emitter;
                        List<C762240ToR> listLIZ = C762220ToP.LIZ(effect2.getSdkExtra());
                        if (listLIZ != null) {
                            if (listLIZ.isEmpty()) {
                                TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV23, c426490GhA3, atomicInteger2, singleEmitter, str3, false, null, null);
                                return;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Object obj : listLIZ) {
                                String strLIZJ = ((C762240ToR) obj).LIZJ();
                                if (strLIZJ == null) {
                                    strLIZJ = "";
                                }
                                Object arrayList = linkedHashMap.get(strLIZJ);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(strLIZJ, arrayList);
                                }
                                ((List) arrayList).add(obj);
                            }
                            textTemplateRestoreHandlerV23.LJFF(str3, linkedHashMap, new Function4<String, String, Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2$downloadResource$result$1$3$1$onSuccess$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(String str4, String str5, Boolean bool, String str6) {
                                    String msg = str4;
                                    String effectId = str5;
                                    bool.booleanValue();
                                    String str7 = str6;
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                                    if (ABManager.getInstance().getBooleanValue(true, "fix_new_text_template_report_error", 31744, true)) {
                                        TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV23, c426490GhA3, atomicInteger2, singleEmitter, effectId, true, str7, null);
                                    } else {
                                        TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV23, c426490GhA3, atomicInteger2, singleEmitter, effectId, true, str7, msg);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, new ALambdaS39S1400000_18(str3, (String) textTemplateRestoreHandlerV23, (TextTemplateRestoreHandlerV2) c426490GhA3, (C426490GhA) atomicInteger2, (AtomicInteger) singleEmitter, (SingleEmitter<C429090GlM>) 3));
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(textTemplateRestoreHandlerV22, c426490GhA2, atomicInteger, emitter, str2, false, null, e.getMsg());
                }
            });
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2 r8, X.C426490GhA r9, java.util.concurrent.atomic.AtomicInteger r10, io.reactivex.SingleEmitter<X.C429090GlM> r11, java.lang.String r12, boolean r13, java.lang.String r14, java.lang.String r15) {
        /*
            r3 = r15
            if (r3 == 0) goto L15
            int r0 = r3.length()
            if (r0 == 0) goto L15
            if (r13 == 0) goto L69
            if (r14 == 0) goto L69
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r9.LIZ
            r8.getClass()
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2.LJII(r0, r14)
        L15:
            int r0 = r10.decrementAndGet()
            if (r0 != 0) goto L5f
            r8.LJ()
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r1 = r9.LIZ
            boolean r0 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIJI(r1)
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r0 = r1.LJJLIIIIJ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r1 = r1.LJJLIIIIJ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r1
            com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData r0 = r1.getProjectStickerData()
            java.util.Set r0 = r0.getInvalidTextTemplate()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L60
            X.0GlM r0 = new X.0GlM
            r1 = -401(0xfffffffffffffe6f, float:NaN)
            java.lang.String r2 = "原文字模板获取失败，请尝试其他模板"
            r5 = 5
            r4 = 1
            r6 = 0
            r7 = 16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.onSuccess(r0)
        L58:
            X.0GU1 r0 = r8.LJI()
            r0.destroy()
        L5f:
            return
        L60:
            r8.LJ()
            X.0GlM r0 = X.C429090GlM.LJI
            r11.onSuccess(r0)
            goto L58
        L69:
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r9.LIZ
            r8.getClass()
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2.LJII(r0, r12)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ(com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2, X.0GhA, java.util.concurrent.atomic.AtomicInteger, io.reactivex.SingleEmitter, java.lang.String, boolean, java.lang.String, java.lang.String):void");
    }
}
