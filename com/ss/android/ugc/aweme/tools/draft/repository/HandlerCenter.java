package com.ss.android.ugc.aweme.tools.draft.repository;

import X.C0T3L;
import X.C0T3M;
import X.C0TO9;
import X.C2268221DjV;
import X.C429090GlM;
import X.C429100GlN;
import X.C429440Glv;
import X.C429460Glx;
import X.C752200TVv;
import X.C752240TVz;
import X.C756280Tep;
import X.InterfaceC426510GhC;
import X.InterfaceC429060GlJ;
import Y.AConsumerS97S0100000_9;
import Y.AOSubscribeS32S1000000_9;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.interact.ext.StickerItemModelExtKt;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.AiEnhanceEffectInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AICreationEffectRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AIGCDraftRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AdvancedEditMusicRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AutoEnhanceRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CanvasNewStyleEffectRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTemplateRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectOmitDataRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectPoiDefaultStyleRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ImageTemplateEffectRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.KtvRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicSyncRestoreOptimizeHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.SmartMovieNLEModelRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.StickerWatermarkRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TimeEffectRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ViewStickerRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS123S0110000_9;
import kotlin.jvm.internal.ALambdaS130S0110000_17;
import kotlin.jvm.internal.ALambdaS131S0110000_18;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS81S0210000_18;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class HandlerCenter {
    public static final /* synthetic */ int LIZ = 0;

    public static List LJ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        ArrayList arrayList = new ArrayList();
        C429100GlN.LIZ(arrayList, new MusicRestoreHandler(), "music", new ALambdaS849S0100000_18(draft, 375));
        C429100GlN.LIZ(arrayList, new CoverTextConfigRestoreHandler(), "cover_text_config_restore", new ALambdaS849S0100000_18(draft, 376));
        C429100GlN.LIZ(arrayList, new C752200TVv(), "local_hash_tag_config_restore", new ALambdaS848S0100000_17(draft, 366));
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C429100GlN.LIZ(arrayList, new ViewStickerRestoreHandler(applicationLIZIZ), "view_sticker", new ALambdaS848S0100000_17(draft, 367));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<Effect>() { // from class: X.0TVw
            public final String LIZIZ = "effect_poi_style";
            public AwemeDraft LIZJ;

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(Effect effect) {
                Effect obj = effect;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getUnzipPath();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(Effect effect) {
                Effect obj = effect;
                Intrinsics.checkNotNullParameter(obj, "obj");
                String original_effect_id = obj.getOriginal_effect_id();
                if (original_effect_id == null || original_effect_id.length() == 0) {
                    return obj.getEffectId();
                }
                return original_effect_id;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<Effect> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                ArrayList arrayList2 = new ArrayList();
                ArrayList<Effect> arrayListLJJJIL = draft2.LJJJIL();
                if (arrayListLJJJIL != null && !arrayListLJJJIL.isEmpty()) {
                    ArrayList<Effect> arrayListLJJJIL2 = draft2.LJJJIL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJJIL2, "getEffectPoiStyleList(...)");
                    ArrayList<Effect> arrayList3 = new ArrayList<>();
                    CollectionsKt.filterNotNullTo(arrayListLJJJIL2, arrayList3);
                    draft2.LLLIILIL(arrayList3);
                    arrayList2.addAll(draft2.LJJJIL());
                }
                if (draft2.LJLLL() != null) {
                    arrayList2.add(draft2.LJLLL());
                }
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(Effect obj, String path) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIIJJI(AwemeDraft draft2, Map<String, ? extends Effect> effectIdToEffectMap) {
                ArrayList<Effect> arrayList2;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                Intrinsics.checkNotNullParameter(effectIdToEffectMap, "effectIdToEffectMap");
                if (this.LIZJ == null) {
                    this.LIZJ = draft2;
                }
                ArrayList<Effect> arrayListLJJJIL = draft2.LJJJIL();
                if (arrayListLJJJIL != null) {
                    arrayList2 = new ArrayList<>();
                    Iterator<Effect> it = arrayListLJJJIL.iterator();
                    while (it.hasNext()) {
                        Effect next = it.next();
                        if (next != null && effectIdToEffectMap.containsKey(next.getEffectId())) {
                            next = effectIdToEffectMap.get(next.getEffectId());
                        }
                        arrayList2.add(next);
                    }
                } else {
                    arrayList2 = null;
                }
                draft2.LLLIILIL(arrayList2);
                Effect effectLJLLL = draft2.LJLLL();
                if (effectLJLLL != null) {
                    Effect effect = effectIdToEffectMap.get(effectLJLLL.getEffectId());
                    if (effect != null) {
                        effectLJLLL = effect;
                    }
                    draft2.LLLLZI(effectLJLLL);
                }
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIIL(Effect newDownloadEffect, Object obj) {
                String effectId;
                AwemeDraft awemeDraft;
                InfoStickerModel infoStickerModelLJJLIIIJ;
                List<StickerItemModel> list;
                Effect effectLJLLL;
                Effect draftEffect = (Effect) obj;
                Intrinsics.checkNotNullParameter(draftEffect, "draftEffect");
                Intrinsics.checkNotNullParameter(newDownloadEffect, "newDownloadEffect");
                String effectId2 = draftEffect.getEffectId();
                AwemeDraft awemeDraft2 = this.LIZJ;
                Object obj2 = null;
                if (awemeDraft2 != null && (effectLJLLL = awemeDraft2.LJLLL()) != null) {
                    effectId = effectLJLLL.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId2, effectId) && (awemeDraft = this.LIZJ) != null && (infoStickerModelLJJLIIIJ = awemeDraft.LJJLIIIJ()) != null && (list = infoStickerModelLJJLIIIJ.stickers) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        StickerItemModel stickerItemModel = (StickerItemModel) next;
                        Intrinsics.checkNotNull(stickerItemModel);
                        if (StickerItemModelExtKt.LIZJ(stickerItemModel)) {
                            obj2 = next;
                            break;
                        }
                    }
                    StickerItemModel stickerItemModel2 = (StickerItemModel) obj2;
                    if (stickerItemModel2 != null) {
                        stickerItemModel2.extra = C2268221DjV.LIZ().LJIIZILJ().ce().LJIIJJI(newDownloadEffect, stickerItemModel2.extra);
                        stickerItemModel2.path = C2268221DjV.LIZ().LJIIZILJ().ce().LIZ(newDownloadEffect);
                    }
                }
            }
        }, "effect_poi_style", new ALambdaS849S0100000_18(draft, 377));
        return arrayList;
    }

    public static boolean LJFF(AwemeDraft awemeDraft) {
        if (awemeDraft.LLJILLL()) {
            if (awemeDraft.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                List<InfiniPackData> packData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData();
                if (!(packData instanceof Collection) || !packData.isEmpty()) {
                    Iterator<T> it = packData.iterator();
                    while (it.hasNext()) {
                        if (InfiniPackDataReviewerExtKt.LJIJI((InfiniPackData) it.next())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJZ = awemeDraft.LJZ();
        if (slideGenericTemplateModelLJZ == null) {
            return false;
        }
        return slideGenericTemplateModelLJZ.getUseGenericTemplate();
    }

    public static boolean LJI(AwemeDraft awemeDraft) {
        if (awemeDraft.LLJILLL()) {
            if (awemeDraft.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                List<InfiniPackData> packData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData();
                if (!(packData instanceof Collection) || !packData.isEmpty()) {
                    Iterator<T> it = packData.iterator();
                    while (it.hasNext()) {
                        if (InfiniPackDataReviewerExtKt.LJIJJ((InfiniPackData) it.next())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        SlideImageTemplateModel slideImageTemplateModelLJZI = awemeDraft.LJZI();
        if (slideImageTemplateModelLJZI == null) {
            return false;
        }
        return slideImageTemplateModelLJZI.getUseImageTemplate();
    }

    public static List LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        ArrayList arrayList = new ArrayList();
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0Ghe
            @Override // X.InterfaceC426510GhC
            public final void LIZJ() {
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

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(final C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
                final AbstractC425740Gfx abstractC425740GfxLIZIZ = DraftCoverExtKt.LIZIZ(params.LIZ);
                if (!(abstractC425740GfxLIZIZ instanceof C425750Gfy) && !(abstractC425740GfxLIZIZ instanceof C425760Gfz)) {
                    if (abstractC425740GfxLIZIZ instanceof C425770Gg0) {
                        VEUtils.getVideoFrames(abstractC425740GfxLIZIZ.LIZ, new int[]{0}, 0, 0, false, new InterfaceC1760420vnp() { // from class: X.0GjV
                            @Override // X.InterfaceC1760420vnp
                            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                                InfiniComposer.Companion.setFirstFrameUltraBitmap("draft_restore", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                return false;
                            }
                        });
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0Gja
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[EDGE_INSN: B:36:0x0041->B:18:0x0041 BREAK  A[LOOP:0: B:22:0x0057->B:38:?]] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r3 = this;
                                X.0Ghe r0 = r3.a
                                X.0GhA r1 = r2
                                r0.getClass()
                                boolean r0 = com.ss.android.ugc.aweme.setting.EnableInfiniNativeText.getEnable()
                                if (r0 == 0) goto L41
                                com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r1.LIZ
                                com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r1 = r0.LJJLIIIIJ()
                                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
                                if (r0 == 0) goto L41
                                com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r1
                                if (r1 == 0) goto L41
                                java.util.List r2 = r1.getPackData()
                                if (r2 == 0) goto L41
                                int r1 = r2.size()
                                r0 = 1
                                if (r1 <= r0) goto L41
                                java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r2)
                                com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
                                boolean r0 = X.C760300TlJ.LIZIZ(r0)
                                if (r0 != 0) goto L41
                                boolean r0 = r2 instanceof java.util.Collection
                                if (r0 == 0) goto L53
                                r0 = r2
                                java.util.Collection r0 = (java.util.Collection) r0
                                boolean r0 = r0.isEmpty()
                                if (r0 == 0) goto L53
                            L41:
                                X.0Gfx r0 = r3
                                java.lang.String r1 = r0.LIZ
                            L45:
                                X.0yu4 r0 = X.C1879610yu4.LIZ
                                android.graphics.Bitmap r2 = r0.LIZ(r1)
                                com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r1 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
                                java.lang.String r0 = "draft_restore"
                                r1.setFirstFrameUltraBitmap(r0, r2)
                                return
                            L53:
                                java.util.Iterator r1 = r2.iterator()
                            L57:
                                boolean r0 = r1.hasNext()
                                if (r0 == 0) goto L41
                                java.lang.Object r0 = r1.next()
                                com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
                                boolean r0 = X.C760300TlJ.LIZIZ(r0)
                                if (r0 == 0) goto L57
                                java.util.Iterator r2 = r2.iterator()
                            L6d:
                                boolean r0 = r2.hasNext()
                                if (r0 == 0) goto L86
                                java.lang.Object r1 = r2.next()
                                com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
                                boolean r0 = X.C760300TlJ.LIZIZ(r1)
                                if (r0 == 0) goto L6d
                                java.lang.String r1 = r1.getCoverUrl()
                                if (r1 != 0) goto L45
                                goto L41
                            L86:
                                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                                java.lang.String r0 = "Collection contains no element matching the predicate."
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC427990Gja.run():void");
                        }
                    });
                }
                return C429090GlM.LJI;
            }
        }, "infini_first_frame_ultra_bmp_restore_handler", AFLambdaS316S0000000_18.get$arr$(501));
        C429100GlN.LIZ(arrayList, new RedPacketRestoreHandler(), "red_packet", new ALambdaS840S0100000_9(draft, 273));
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0TVu
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC426510GhC
            public final void LIZJ() {
            }

            @Override // X.InterfaceC426510GhC
            public final void LIZLLL(C426490GhA params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZ(C426490GhA params) {
                String draftDirFilePath;
                String apiDownloadUrl;
                InfiniPackData infiniPackData;
                String nleString;
                InfiniPackData infiniPackData2;
                List<InfiniClipOriginalData> originDataList;
                InfiniClipOriginalData infiniClipOriginalData;
                Intrinsics.checkNotNullParameter(params, "params");
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = params.LIZ.LJJLIIIIJ();
                if (infiniProjectDraftDataLJJLIIIIJ != null) {
                    InfiniProjectData infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ;
                    List<InfiniPackData> packData = infiniProjectData.getPackData();
                    if (packData != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (originDataList = infiniPackData2.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
                        draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                    } else {
                        draftDirFilePath = null;
                    }
                    if (!TextUtils.isEmpty(draftDirFilePath)) {
                        File file = new File(C1FEY.LJIJJLI);
                        if (file.exists() || file.mkdirs()) {
                            Intrinsics.checkNotNull(draftDirFilePath);
                            if (StringsKt__StringsJVMKt.startsWith$default(draftDirFilePath, "http", false, 2, null)) {
                                ShareToStoryModel shareToStoryModel = params.LIZ.LJJIJ().getShareToStoryModel();
                                if (shareToStoryModel != null && (apiDownloadUrl = shareToStoryModel.getApiDownloadUrl()) != null) {
                                    C0TW3 c0tw3 = new C0TW3(apiDownloadUrl);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("urs://local_assets?file_uri=");
                                    sb.append(c0tw3.LIZ);
                                    C0TWN c0twn = new C0TWN(StringBuilderCache.release(sb), apiDownloadUrl, null, 12);
                                    List<InfiniPackData> packData2 = infiniProjectData.getPackData();
                                    if (packData2 != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData2)) != null && (nleString = infiniPackData.getNleString()) != null) {
                                        C715310Ruw.LJ("", new ALambdaS146S1200000_17(nleString, (InfiniPackData) CollectionsKt___CollectionsKt.first((List) infiniProjectData.getPackData()), c0twn, 7));
                                    }
                                } else {
                                    apiDownloadUrl = draftDirFilePath;
                                }
                                String absolutePath = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                C542480L9f.LIZ(0L, 0L, apiDownloadUrl, absolutePath, null);
                            }
                        }
                    }
                }
                return C429090GlM.LJI;
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA c426490GhA, Function1<? super Integer, Unit> function1) {
                C419040GOl.LIZ(c426490GhA, function1);
                return C429090GlM.LJI;
            }
        }, "canvas_stream_edit_restore", new ALambdaS849S0100000_18(draft, 344));
        C429100GlN.LIZ(arrayList, new ImageTemplateEffectRestoreHandler(), "image_template_effect", new ALambdaS849S0100000_18(draft, 345));
        C429100GlN.LIZ(arrayList, new TextTemplateRestoreHandlerV2(), "tet_template", new ALambdaS849S0100000_18(draft, 346));
        C429100GlN.LIZ(arrayList, new AICreationEffectRestoreHandler(), "ai_creation_effect", new ALambdaS840S0100000_9(draft, 274));
        C429100GlN.LIZ(arrayList, new GenericTemplateRestoreHandler(), "generic_template", new ALambdaS840S0100000_9(draft, 275));
        C429100GlN.LIZ(arrayList, new CoverTemplateRestoreHandler(), "cover_template", new ALambdaS840S0100000_9(draft, 276));
        C429100GlN.LIZ(arrayList, C756280Tep.LIZ(draft), "cutsame", new ALambdaS849S0100000_18(draft, 347));
        C429100GlN.LIZ(arrayList, new C429460Glx(), "edit_page_live_photo_restore_handler", new ALambdaS849S0100000_18(draft, 341));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<InfiniPackLivePhotoData>() { // from class: X.0Glw
            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return "edit_page_live_photo_restore";
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(InfiniPackLivePhotoData infiniPackLivePhotoData) {
                InfiniPackLivePhotoData obj = infiniPackLivePhotoData;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getEffectId();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(InfiniPackLivePhotoData infiniPackLivePhotoData) {
                InfiniPackLivePhotoData obj = infiniPackLivePhotoData;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getEffectPath();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<InfiniPackLivePhotoData> LJFF(AwemeDraft draft2) {
                InfiniProjectData infiniProjectData;
                List<InfiniPackData> packData;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                if (draft2.LLJILLL() && draft2.LJJLIIIIJ() != null) {
                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = draft2.LJJLIIIIJ();
                    if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it = packData.iterator();
                        while (it.hasNext()) {
                            InfiniPackLivePhotoData livePhotoData = ((InfiniPackData) it.next()).getLivePhotoData();
                            if (livePhotoData != null) {
                                arrayList2.add(livePhotoData);
                            }
                        }
                        return arrayList2;
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable, java.util.List] */
            /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler, X.InterfaceC426510GhC
            public final C429090GlM LIZ(C426490GhA params) {
                ?? EmptyList;
                InfiniProjectData infiniProjectData;
                List<InfiniPackData> packData;
                Intrinsics.checkNotNullParameter(params, "params");
                DraftMobUtils.LJIILIIL(params.LIZ, false, "LivePhotoEffectRestore-check", null);
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = params.LIZ.LJJLIIIIJ();
                if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null) {
                    EmptyList = new ArrayList();
                    Iterator it = packData.iterator();
                    while (it.hasNext()) {
                        InfiniPackLivePhotoData livePhotoData = ((InfiniPackData) it.next()).getLivePhotoData();
                        if (livePhotoData != null) {
                            EmptyList.add(livePhotoData);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (EmptyList.isEmpty()) {
                    return C429090GlM.LJI;
                }
                String effectId = ((InfiniPackLivePhotoData) CollectionsKt___CollectionsKt.first((List) EmptyList)).getEffectId();
                C691240QxD.LIZ();
                if (!Intrinsics.areEqual("67711367", effectId)) {
                    Iterator it2 = EmptyList.iterator();
                    if (it2.hasNext()) {
                        ((InfiniPackLivePhotoData) it2.next()).setEffectId("67711367");
                        C429440Glv.LIZLLL("id changed need download");
                        DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                        return C429090GlM.LJII;
                    }
                }
                String effectPath = ((InfiniPackLivePhotoData) CollectionsKt___CollectionsKt.first((List) EmptyList)).getEffectPath();
                if (effectPath != null && effectPath.length() != 0) {
                    if (!FileUtils.LIZJ(effectPath)) {
                        C429440Glv.LIZLLL("path not exist need download");
                        DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                        return C429090GlM.LJII;
                    }
                    if (!C429440Glv.LIZJ(effectPath)) {
                        C429440Glv.LIZLLL("file not valid need download");
                        DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                        return C429090GlM.LJII;
                    }
                    C429090GlM c429090GlMLIZ = super.LIZ(params);
                    DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                    return c429090GlMLIZ;
                }
                C429440Glv.LIZLLL("effect path null need downlaod");
                DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                return C429090GlM.LJII;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(InfiniPackLivePhotoData infiniPackLivePhotoData, String path) {
                InfiniPackLivePhotoData obj = infiniPackLivePhotoData;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.setEffectPath(path);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler, X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA params, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
                final ?? EmptyList;
                C429090GlM c429090GlMLIZIZ;
                InfiniProjectData infiniProjectData;
                List<InfiniPackData> packData;
                InfiniProjectData infiniProjectData2;
                List<InfiniPackData> packData2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
                DraftMobUtils.LJIILIIL(params.LIZ, false, "LivePhotoEffectRestore-downlaod", null);
                C691240QxD.LIZ();
                if (!Intrinsics.areEqual("67711367", "67711367") && !Intrinsics.areEqual("67711365", "67711367")) {
                    C429440Glv.LIZLLL("id changed real downloading");
                    c429090GlMLIZIZ = super.LIZIZ(params, progressCallback);
                } else {
                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = params.LIZ.LJJLIIIIJ();
                    if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData2 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData2 = infiniProjectData2.getPackData()) != null) {
                        EmptyList = new ArrayList();
                        Iterator it = packData2.iterator();
                        while (it.hasNext()) {
                            InfiniPackLivePhotoData livePhotoData = ((InfiniPackData) it.next()).getLivePhotoData();
                            if (livePhotoData != null) {
                                EmptyList.add(livePhotoData);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.livephoto.EditPageUploadLivePhotoEffectRestoreHandler$unzip$1
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter<C429090GlM> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            Disposable disposableLJ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS840S0100000_9(emitter, (SingleEmitter<C429090GlM>) 287));
                            String strLIZIZ = C429440Glv.LIZIZ(this.LIZ);
                            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                            effect.setEffect_id("67711367");
                            effect.setUnzipPath(strLIZIZ);
                            Observable.create(new AOSubscribeS32S1000000_9(strLIZIZ, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS89S0400000_9((List) EmptyList, (List<InfiniPackLivePhotoData>) disposableLJ, (Disposable) emitter, (SingleEmitter<C429090GlM>) effect, (Effect) 17), 84), new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(disposableLJ, (Disposable) emitter, (SingleEmitter<C429090GlM>) 158), 84));
                        }
                    }).blockingGet();
                    Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
                    c429090GlMLIZIZ = (C429090GlM) objBlockingGet;
                    if (c429090GlMLIZIZ.LIZ != 0) {
                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ2 = params.LIZ.LJJLIIIIJ();
                        if ((infiniProjectDraftDataLJJLIIIIJ2 instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ2) != null && (packData = infiniProjectData.getPackData()) != null) {
                            Iterator it2 = packData.iterator();
                            while (it2.hasNext()) {
                                InfiniPackLivePhotoData livePhotoData2 = ((InfiniPackData) it2.next()).getLivePhotoData();
                                if (livePhotoData2 != null) {
                                    C691240QxD.LIZ();
                                    livePhotoData2.setEffectId("67711367");
                                }
                            }
                        }
                        c429090GlMLIZIZ = super.LIZIZ(params, progressCallback);
                    }
                }
                DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-downlaod", null);
                return c429090GlMLIZIZ;
            }
        }, "edit_page_upload_live_photo_restore_handler", new ALambdaS840S0100000_9(draft, 272));
        C429100GlN.LIZ(arrayList, new C752240TVz(), "advanced_edit_transition", new ALambdaS849S0100000_18(draft, 342));
        C429100GlN.LIZ(arrayList, new AdvancedEditMusicRestoreHandler(), "advanced_edit_music", new ALambdaS849S0100000_18(draft, 343));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL(X.C426320Ggt r14) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.HandlerCenter.LIZLLL(X.0Ggt):java.util.List");
    }

    public static List LIZJ(AwemeDraft draft, VideoPublishEditModel model) {
        boolean z;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        ArrayList arrayList = new ArrayList();
        if (draft.LJJIJIL() != 1053 && draft.LJJIJIL() != 1056) {
            z = false;
        } else {
            z = true;
        }
        C429100GlN.LIZIZ(arrayList, new InterfaceC429060GlJ() { // from class: X.0TTe
            @Override // X.InterfaceC429060GlJ
            public final Set<String> LIZ(C429080GlL params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return SetsKt__SetsKt.hashSetOf(params.LIZIZ.LIZLLL(DraftResourceType.MULTI_EDIT).getPath());
            }

            @Override // X.InterfaceC429060GlJ
            public final void LIZIZ(C429080GlL params) {
                List<MultiEditVideoSegmentRecordData> list;
                List<MultiEditVideoSegmentRecordData> list2;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC429180GlV interfaceC429180GlV = params.LIZIZ;
                String sTmpDir = C1FEY.LIZIZ;
                File file = new File(sTmpDir);
                DraftResourceType draftResourceType = DraftResourceType.MULTI_EDIT;
                new File(params.LIZ.legacyWorkDir());
                interfaceC429180GlV.LIZIZ(file, draftResourceType);
                String srcDir = C427920GjT.LIZ(params.LIZIZ.LIZLLL(draftResourceType));
                Intrinsics.checkNotNullExpressionValue(sTmpDir, "sTmpDir");
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = params.LIZ.multiEditVideoRecordData;
                String str = C0S7X.LIZ;
                Intrinsics.checkNotNullParameter(srcDir, "srcDir");
                if (multiEditVideoStatusRecordData != null) {
                    MultiEditVideoRecordData multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData;
                    if (multiEditVideoRecordData != null && (list2 = multiEditVideoRecordData.segmentDataList) != null) {
                        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list2) {
                            C0S7X.LJ(multiEditVideoSegmentRecordData, srcDir, sTmpDir);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[setMultiRecordVideoPath]: video path = ");
                            sb.append(multiEditVideoSegmentRecordData.videoPath);
                            sb.append(" draft video path = ");
                            sb.append(multiEditVideoSegmentRecordData.draftVideoPath);
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        }
                    }
                    MultiEditVideoRecordData multiEditVideoRecordData2 = multiEditVideoStatusRecordData.restoreMultiEditVideoRecordData;
                    if (multiEditVideoRecordData2 != null && (list = multiEditVideoRecordData2.segmentDataList) != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C0S7X.LJ((MultiEditVideoSegmentRecordData) it.next(), srcDir, sTmpDir);
                        }
                    }
                }
            }
        }, "multi", new ALambdaS81S0210000_18(model, z, draft, 1));
        C429100GlN.LIZIZ(arrayList, new InterfaceC429060GlJ() { // from class: X.0GlU
            @Override // X.InterfaceC429060GlJ
            public final Set<String> LIZ(C429080GlL params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return SetsKt__SetsKt.hashSetOf(params.LIZIZ.LIZLLL(DraftResourceType.INFINI_RECORD).getPath());
            }

            @Override // X.InterfaceC429060GlJ
            public final void LIZIZ(C429080GlL params) {
                Intrinsics.checkNotNullParameter(params, "params");
                params.LIZIZ.LIZIZ(new File(C1FEY.LIZIZ), DraftResourceType.INFINI_RECORD);
            }
        }, "infini_record", new ALambdaS131S0110000_18(z, draft, 2));
        C429100GlN.LIZIZ(arrayList, new InterfaceC429060GlJ() { // from class: X.0GlT
            @Override // X.InterfaceC429060GlJ
            public final Set<String> LIZ(C429080GlL params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return SetsKt__SetsKt.hashSetOf(params.LIZIZ.LIZLLL(DraftResourceType.INFINI_PREVIEW).getPath());
            }

            @Override // X.InterfaceC429060GlJ
            public final void LIZIZ(C429080GlL params) {
                String videoSource;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePhotoDraftModel livePhotoDraftModel = params.LIZLLL.LJJIJ().getLivePhotoDraftModel();
                Unit unit = null;
                if (livePhotoDraftModel != null && (videoSource = livePhotoDraftModel.getVideoSource()) != null && StringsKt__StringsKt.contains$default((CharSequence) videoSource, (CharSequence) "1_frag_v", false, 2, (Object) null)) {
                    File file = new File(C1FEY.LIZIZ);
                    params.LIZIZ.LIZIZ(file, DraftResourceType.INFINI_PREVIEW);
                    try {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null) {
                            int length = fileArrListFiles.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                File file2 = fileArrListFiles[i];
                                Intrinsics.checkNotNullExpressionValue(file2.getPath(), "getPath(...)");
                                if (!StringsKt__StringsKt.contains$default((CharSequence) r1, (CharSequence) "1_frag_v", false, 2, (Object) null)) {
                                    File file3 = new File(file2.getParent(), "1_frag_v");
                                    if (file3.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                    }
                                    if (FileUtils.LJFF(file2.getAbsolutePath(), file3.getAbsolutePath())) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    }
                                    unit = Unit.INSTANCE;
                                } else {
                                    i++;
                                }
                            }
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.liv584", "res7fioedpag", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }, "livephoto_video", new ALambdaS849S0100000_18(draft, 366));
        return arrayList;
    }

    public static List LIZIZ(AwemeDraft draft, boolean z) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        ArrayList arrayList = new ArrayList();
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0Gm0
            public final C752310TWg LIZ = new BaseEffectDownloadHandler<MVModel>() { // from class: X.0TWg
                public final String LIZIZ = "effect_download_MvThemeHandler";
                public final C0GU1 LIZJ = C2268221DjV.LIZ().LJLJJL().LJIILLIIL();

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final C0GU1 LJII() {
                    return this.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final String LJIIIIZZ() {
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final /* bridge */ /* synthetic */ String LJ(MVModel mVModel) {
                    return LJIILLIIL(mVModel);
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final List<MVModel> LJFF(AwemeDraft draft2) {
                    Intrinsics.checkNotNullParameter(draft2, "draft");
                    MVModel mv = draft2.LJJIJ().getMv();
                    Intrinsics.checkNotNull(mv);
                    return CollectionsKt__CollectionsJVMKt.listOf(mv);
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final String LJI(MVModel mVModel) {
                    MVModel obj = mVModel;
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    MvCreateVideoData mvCreateVideoData = obj.getMvCreateVideoData();
                    if (mvCreateVideoData != null) {
                        return mvCreateVideoData.mvResUnzipPath;
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final boolean LJIIIZ(String str) {
                    if (str != null && super.LJIIIZ(str) && VEUtils.checkMVResourceIntegrity(str) == 0) {
                        return true;
                    }
                    return false;
                }

                public static String LJIILLIIL(MVModel obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    if (Intrinsics.areEqual(obj.isMediaTemplate(), Boolean.TRUE)) {
                        return obj.getOriginMvId();
                    }
                    String mvId = obj.getMvId();
                    if (mvId != null) {
                        return mvId;
                    }
                    MvCreateVideoData mvCreateVideoData = obj.getMvCreateVideoData();
                    if (mvCreateVideoData != null) {
                        return mvCreateVideoData.mvId;
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final void LJIILIIL(MVModel mVModel, String path) {
                    MVModel obj = mVModel;
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Intrinsics.checkNotNullParameter(path, "path");
                    MvCreateVideoData mvCreateVideoData = obj.getMvCreateVideoData();
                    if (mvCreateVideoData != null) {
                        mvCreateVideoData.mvResUnzipPath = path;
                    }
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final void LJIIL(Effect effect, Object obj) {
                    ArrayList<MvNetFileBean> arrayList2;
                    MVModel obj2 = (MVModel) obj;
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                    Intrinsics.checkNotNullParameter(effect, "effect");
                    MvCreateVideoData mvCreateVideoData = obj2.getMvCreateVideoData();
                    if (mvCreateVideoData != null) {
                        boolean zLIZIZ = C708070RjG.LIZIZ(effect);
                        mvCreateVideoData.isBeatMv = zLIZIZ;
                        if (zLIZIZ) {
                            mvCreateVideoData.beatMvInfo = C708070RjG.LIZ(effect);
                        }
                        mvCreateVideoData.musicIds = effect.getMusic();
                        try {
                            JSONObject jSONObject = new JSONObject(effect.getExtra());
                            List list = (List) C2317371Fga.LIZIZ.fromJson(jSONObject.optString("mv_server_algorithm_result_save_keys"), new TypeToken<List<? extends String>>() { // from class: X.088w
                            }.getType());
                            String strOptString = jSONObject.optString("mv_auto_save_toast");
                            ArrayList<String> arrayList3 = mvCreateVideoData.photoToSave;
                            if ((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 = mvCreateVideoData.newMaskFileData) != null && !arrayList2.isEmpty() && list != null && !list.isEmpty()) {
                                ArrayList<MvNetFileBean> newMaskFileData = mvCreateVideoData.newMaskFileData;
                                Intrinsics.checkNotNullExpressionValue(newMaskFileData, "newMaskFileData");
                                Iterator<MvNetFileBean> it = newMaskFileData.iterator();
                                while (it.hasNext()) {
                                    MvNetFileBean next = it.next();
                                    if (list.contains(next.getAlgorithm()) && !StringsKt__StringsJVMKt.endsWith$default(next.getFilePath(), ".mp4", false, 2, null)) {
                                        mvCreateVideoData.photoToSave.add(next.getFilePath());
                                    }
                                }
                            }
                            mvCreateVideoData.mvAutoSaveToast = strOptString;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.rep.han1.MvThemeRestoreHandler$effectRestoreDelegate$1", "paex", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
                public final C429090GlM LJIIJ(C426490GhA params, Map<String, ? extends Effect> idToEffectsMap, List<? extends MVModel> failedObjects) {
                    String string;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(idToEffectsMap, "idToEffectsMap");
                    Intrinsics.checkNotNullParameter(failedObjects, "failedObjects");
                    Context context = params.LIZJ.get();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f112685);
                    } else {
                        string = null;
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(failedObjects, 10));
                    Iterator<? extends MVModel> it = failedObjects.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(LJIILLIIL(it.next()));
                    }
                    return new C429090GlM(-200, string, null, false, 5, CollectionsKt___CollectionsKt.filterNotNull(arrayList2), 32);
                }
            };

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
                if (params.LIZJ.get() != null && params.LIZ.LJLI() != null) {
                    C429090GlM c429090GlMLIZ = LIZ(params);
                    if (c429090GlMLIZ.LIZ == 1) {
                        return c429090GlMLIZ;
                    }
                    C2268221DjV.LIZ().getApplicationService().getClass();
                }
                return C429090GlM.LJI;
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
                return LIZIZ(params, progressCallback);
            }
        }, "mv", new ALambdaS849S0100000_18(draft, 350));
        C429100GlN.LIZ(arrayList, C756280Tep.LIZ(draft), "cutsame", new ALambdaS849S0100000_18(draft, 357));
        C429100GlN.LIZ(arrayList, new MusicRestoreHandler(), "music", new ALambdaS849S0100000_18(draft, 363));
        C429100GlN.LIZ(arrayList, new KtvRestoreHandler(), "ktv", new ALambdaS849S0100000_18(draft, 364));
        C429100GlN.LIZ(arrayList, new MusicSyncRestoreOptimizeHandler(), "musicSync", new ALambdaS849S0100000_18(draft, 365));
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0TWG
            @Override // X.InterfaceC426510GhC
            public final void LIZJ() {
            }

            @Override // X.InterfaceC426510GhC
            public final void LIZLLL(C426490GhA params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZ(C426490GhA params) {
                int iIntValue;
                List listSplit$default;
                Intrinsics.checkNotNullParameter(params, "params");
                HashSet hashSet = new HashSet();
                if (params.LIZ.LJLLLL() != null) {
                    hashSet.add(params.LIZ.LJLLLL());
                }
                String strLJJJJL = params.LIZ.LJJJJL();
                if (strLJJJJL != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJJJJL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                    hashSet.addAll(listSplit$default);
                }
                if (params.LIZ.LJJL() != null && (!params.LIZ.LJJL().getImageAlbumItems().isEmpty())) {
                    for (ImageEditBean imageEditBean : params.LIZ.LJJL().getImageAlbumItems()) {
                        if (imageEditBean.getFilterInfo().getFilterId().length() > 0) {
                            hashSet.add(imageEditBean.getFilterInfo().getFilterId());
                        }
                    }
                }
                C429090GlM c429090GlM = C429090GlM.LJI;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) next);
                    if (intOrNull != null && (iIntValue = intOrNull.intValue()) >= 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C1FEY.LJIILL);
                        sb.append(iIntValue);
                        if (!FileUtils.LIZJ(StringBuilderCache.release(sb))) {
                            c429090GlM = C429090GlM.LJII;
                            arrayList2.add(next);
                        }
                    }
                }
                params.LJ.put("filter_res_id", arrayList2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[FilterRestoreHandler] id: ");
                sb2.append(arrayList2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                return c429090GlM;
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
                List<String> list;
                Object next;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
                Object obj = params.LJ.get("filter_res_id");
                if ((obj instanceof List) && (list = (List) obj) != null) {
                    InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
                    try {
                        interfaceC1368210lbELJI.LJIIIZ(-1, false);
                        DraftMobUtils.LJIILIIL(params.LIZ, false, "Filter", null);
                        C1368260lbJ c1368260lbJBlockingFirst = interfaceC1368210lbELJI.LJIILJJIL().blockingFirst();
                        boolean z2 = true;
                        DraftMobUtils.LJIILIIL(params.LIZ, true, "Filter", null);
                        for (String str : list) {
                            Iterator<T> it = c1368260lbJBlockingFirst.LIZ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(String.valueOf(((C1368780lc9) next).LIZ), str)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1368780lc9 c1368780lc9 = (C1368780lc9) next;
                            if (c1368780lc9 == null) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("[FilterRestoreHandler] offline id: ");
                                sb.append(str);
                                sb.append(", list: ");
                                List<C1368780lc9> list2 = c1368260lbJBlockingFirst.LIZ;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                Iterator<T> it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(Integer.valueOf(((C1368780lc9) it2.next()).LIZ));
                                }
                                sb.append(arrayList2);
                                DraftMonitorLog.LIZIZ(sb.toString());
                                z2 = false;
                            } else {
                                interfaceC1368210lbELJI.LIZ(c1368780lc9).blockingSubscribe();
                            }
                        }
                        if (z2) {
                            return C429090GlM.LJI;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.fil52", "dowres2", "java/lang/Throwable", ProfileManager.VERSION);
                        DraftMonitorLog.LIZIZ("[FilterRestoreHandler] crash!");
                        DraftMonitorLog.LIZIZ(C0TV9.LIZ(th));
                    }
                    return C0GYN.LIZ(-401, params.LIZJ.get());
                }
                return C429090GlM.LJI;
            }
        }, "filter", new ALambdaS840S0100000_9(draft, 281));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<StickerItemModel>() { // from class: X.0TVy
            public final String LIZIZ = "stickers_need_to_download";

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.stickerId;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.path;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<StickerItemModel> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                InfoStickerModel infoStickerModelLJJLIIIJ = draft2.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                return new ArrayList(infoStickerModelLJJLIIIJ.stickers);
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final boolean LJIILL(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                boolean z2 = false;
                if (obj.isSubtitleRule() || obj.isSubtitle() || obj.isImageSticker() || C744490T2e.LIZIZ(obj) || StickerItemModelExtKt.LIZJ(obj)) {
                    return false;
                }
                String str = obj.stickerId;
                if (str == null || str.length() == 0) {
                    z2 = true;
                }
                return !z2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(StickerItemModel stickerItemModel, String path) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.path = path;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final C429090GlM LJIIJ(C426490GhA params, Map<String, ? extends Effect> idToEffectsMap, List<? extends StickerItemModel> failedObjects) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(idToEffectsMap, "idToEffectsMap");
                Intrinsics.checkNotNullParameter(failedObjects, "failedObjects");
                ArrayList arrayList2 = new ArrayList();
                InfoStickerModel infoStickerModelLJJLIIIJ = params.LIZ.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                List<StickerItemModel> stickers = infoStickerModelLJJLIIIJ.stickers;
                Intrinsics.checkNotNullExpressionValue(stickers, "stickers");
                for (Object obj : stickers) {
                    if (!((ArrayList) failedObjects).contains(obj)) {
                        arrayList2.add(obj);
                    }
                }
                InfoStickerModel infoStickerModelLJJLIIIJ2 = params.LIZ.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ2);
                infoStickerModelLJJLIIIJ2.stickers = arrayList2;
                return super.LJIIJ(params, idToEffectsMap, failedObjects);
            }
        }, "sticker", new ALambdaS848S0100000_17(draft, 363));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<StickerItemModel>() { // from class: X.0T3I
            public final String LIZIZ = "anim_stickers_need_to_download";

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.inStickerId;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.inPath;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<StickerItemModel> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                InfoStickerModel infoStickerModelLJJLIIIJ = draft2.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                return new ArrayList(infoStickerModelLJJLIIIJ.stickers);
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final boolean LJIILL(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                boolean z2 = false;
                if (obj.isSubtitleRule() || obj.isSubtitle() || obj.isImageSticker() || C744490T2e.LIZIZ(obj) || StickerItemModelExtKt.LIZJ(obj)) {
                    return false;
                }
                String str = obj.inStickerId;
                if (str == null || str.length() == 0) {
                    z2 = true;
                }
                return !z2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(StickerItemModel stickerItemModel, String path) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.inPath = path;
            }
        }, "anim_sticker", new ALambdaS848S0100000_17(draft, 364));
        C429100GlN.LIZ(arrayList, new AutoEnhanceRestoreHandler(), "autoEnhance", AFLambdaS315S0000000_17.get$arr$(205));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<ImageStickerItemModel>() { // from class: X.0TVx
            public final String LIZIZ = "stickers_need_to_download";

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(ImageStickerItemModel imageStickerItemModel) {
                ImageStickerItemModel obj = imageStickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getStickerId();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(ImageStickerItemModel imageStickerItemModel) {
                ImageStickerItemModel obj = imageStickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                String filePath = obj.getFilePath();
                if (filePath == null) {
                    return "";
                }
                return filePath;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final boolean LJIILL(ImageStickerItemModel imageStickerItemModel) {
                String stickerId;
                ImageStickerItemModel obj = imageStickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (!super.LJIILL(obj) || (stickerId = obj.getStickerId()) == null || stickerId.length() == 0 || obj.getType() != 0) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<ImageStickerItemModel> LJFF(AwemeDraft draft2) {
                ImageAlbumData imageData;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                ArrayList arrayList2 = new ArrayList();
                ImportModel importModel = draft2.LJJIJ().getImport();
                if (importModel != null && (imageData = importModel.getImageData()) != null && (!imageData.getImageAlbumItems().isEmpty())) {
                    Iterator<T> it = imageData.getImageAlbumItems().iterator();
                    while (it.hasNext()) {
                        arrayList2.addAll(((ImageEditBean) it.next()).getStickerInfo().getStickers());
                    }
                }
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(ImageStickerItemModel imageStickerItemModel, String path) {
                ImageStickerItemModel obj = imageStickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.setFilePath(path);
                if (!LJIIIZ(obj.getFilePath())) {
                    String strLJII = C2268221DjV.LIZ().LJIIZILJ().ce().LJII();
                    if (LJIIIZ(strLJII)) {
                        path = strLJII;
                    }
                }
                obj.setFilePath(path);
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final C429090GlM LJIIJ(C426490GhA params, Map<String, ? extends Effect> idToEffectsMap, List<? extends ImageStickerItemModel> failedObjects) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(idToEffectsMap, "idToEffectsMap");
                Intrinsics.checkNotNullParameter(failedObjects, "failedObjects");
                return super.LJIIJ(params, idToEffectsMap, failedObjects);
            }
        }, "image_edit_sticker", new ALambdaS843S0100000_12(draft, 335));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<StickerItemModel>() { // from class: X.0T3H
            public final String LIZIZ = "stickers_lyric_need_to_download";

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mLyricFontId;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(StickerItemModel stickerItemModel) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mLyricFontPath;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<StickerItemModel> LJFF(AwemeDraft draft2) {
                String str;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                InfoStickerModel infoStickerModelLJJLIIIJ = draft2.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                List<StickerItemModel> stickers = infoStickerModelLJJLIIIJ.stickers;
                Intrinsics.checkNotNullExpressionValue(stickers, "stickers");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : stickers) {
                    StickerItemModel stickerItemModel = (StickerItemModel) obj;
                    if (stickerItemModel.isLyric() && (str = stickerItemModel.mLyricFontId) != null && str.length() != 0) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(StickerItemModel stickerItemModel, String path) {
                StickerItemModel obj = stickerItemModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.mLyricFontPath = path;
            }
        }, "lyric_font", new ALambdaS848S0100000_17(draft, 360));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<InfoStickerModel>() { // from class: X.0T3G
            public final String LIZIZ = "stickers_model_font_need_to_download";
            public final C0GU1 LIZJ;

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final C0GU1 LJII() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            {
                C0GU1 c0gu1CreateFontEffectPlatform = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(c0gu1CreateFontEffectPlatform, "access$getFontEffectPlatform(...)");
                this.LIZJ = c0gu1CreateFontEffectPlatform;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(InfoStickerModel infoStickerModel) {
                InfoStickerModel obj = infoStickerModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mFontId;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(InfoStickerModel infoStickerModel) {
                InfoStickerModel obj = infoStickerModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mFontPath;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<InfoStickerModel> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                InfoStickerModel infoStickerModelLJJLIIIJ = draft2.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(infoStickerModelLJJLIIIJ);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOf) {
                    String str = ((InfoStickerModel) obj).mFontId;
                    if (str != null && str.length() != 0) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(InfoStickerModel infoStickerModel, String path) {
                InfoStickerModel obj = infoStickerModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.mFontPath = path;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIIL(Effect effect, Object obj) {
                InfoStickerModel obj2 = (InfoStickerModel) obj;
                Intrinsics.checkNotNullParameter(obj2, "obj");
                Intrinsics.checkNotNullParameter(effect, "effect");
                obj2.mFontType = ((C1371380lgL) GsonProtectorUtils.fromJson(C728670SbO.LIZ(), effect.getExtra(), C1371380lgL.class)).LJ;
            }
        }, "sticker_font", new ALambdaS848S0100000_17(draft, 361));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<C0T3L>() { // from class: X.0T3J
            public final String LIZIZ = "text_sticker_font_need_to_download";
            public final C0GU1 LIZJ;

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final C0GU1 LJII() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            {
                C0GU1 c0gu1CreateFontEffectPlatform = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(c0gu1CreateFontEffectPlatform, "access$getFontEffectPlatform(...)");
                this.LIZJ = c0gu1CreateFontEffectPlatform;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(C0T3L c0t3l) {
                C0T3L obj = c0t3l;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.LIZIZ.getFontId();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(C0T3L c0t3l) {
                C0T3L obj = c0t3l;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.LIZIZ.getFontPath();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<C0T3L> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                InfoStickerModel infoStickerModelLJJLIIIJ = draft2.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                List<StickerItemModel> stickers = infoStickerModelLJJLIIIJ.stickers;
                Intrinsics.checkNotNullExpressionValue(stickers, "stickers");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : stickers) {
                    if (((StickerItemModel) obj).isTextSticker()) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                    Intrinsics.checkNotNull(stickerItemModel);
                    Object objFromJson = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, (Class<Object>) TextStickerData.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    arrayList3.add(new C0T3L(stickerItemModel, (TextStickerData) objFromJson));
                }
                return arrayList3;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(C0T3L c0t3l, String path) {
                C0T3L obj = c0t3l;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.LIZIZ.setFontPath(path);
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIIL(Effect effect, Object obj) {
                C0T3L obj2 = (C0T3L) obj;
                Intrinsics.checkNotNullParameter(obj2, "obj");
                Intrinsics.checkNotNullParameter(effect, "effect");
                try {
                    C1371380lgL c1371380lgL = (C1371380lgL) C728670SbO.LIZ().fromJson(effect.getExtra(), C1371380lgL.class);
                    if (c1371380lgL != null) {
                        c1371380lgL.LJIILIIL = effect;
                        C1371370lgK.LJII(c1371380lgL, C0T3F.LIZIZ, null);
                        obj2.LIZIZ.setFontType(c1371380lgL.LJ);
                        obj2.LIZ.extra = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(obj2.LIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.rep.han1.res3.tex61", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.e(C0GFS.LIZIZ, e.getMessage());
                }
            }
        }, "text_font", new ALambdaS848S0100000_17(draft, 362));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<C0T3M>() { // from class: X.0T3K
            public final String LIZIZ = "cover_text_font_need_to_download";
            public final C0GU1 LIZJ;

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final C0GU1 LJII() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            {
                C0GU1 c0gu1CreateFontEffectPlatform = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(c0gu1CreateFontEffectPlatform, "access$getFontEffectPlatform(...)");
                this.LIZJ = c0gu1CreateFontEffectPlatform;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(C0T3M c0t3m) {
                C0T3M obj = c0t3m;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.LIZIZ.getFontId();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(C0T3M c0t3m) {
                C0T3M obj = c0t3m;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.LIZIZ.getFontPath();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<C0T3M> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                CoverPublishModel coverPublishModelLJJII = draft2.LJJII();
                Intrinsics.checkNotNull(coverPublishModelLJJII);
                List<StickerItemModel> listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(coverPublishModelLJJII.getEffectTextModel().getTextSticker());
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOfNotNull, 10));
                for (StickerItemModel stickerItemModel : listListOfNotNull) {
                    Object objFromJson = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, (Class<Object>) TextStickerData.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    arrayList2.add(new C0T3M(stickerItemModel, (TextStickerData) objFromJson));
                }
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(C0T3M c0t3m, String path) {
                C0T3M obj = c0t3m;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.LIZIZ.setFontPath(path);
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIIL(Effect effect, Object obj) {
                C0T3M obj2 = (C0T3M) obj;
                Intrinsics.checkNotNullParameter(obj2, "obj");
                Intrinsics.checkNotNullParameter(effect, "effect");
                obj2.LIZIZ.setFontType(((C1371380lgL) GsonProtectorUtils.fromJson(C728670SbO.LIZ(), effect.getExtra(), C1371380lgL.class)).LJ);
                obj2.LIZ.extra = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), obj2.LIZIZ);
            }
        }, "cover_text_font", AFLambdaS316S0000000_18.get$arr$(502));
        C429100GlN.LIZ(arrayList, new CanvasNewStyleEffectRestoreHandler(), "canvas_new_style_effect_restore", new ALambdaS840S0100000_9(draft, 277));
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0TVt
            @Override // X.InterfaceC426510GhC
            public final void LIZJ() {
            }

            @Override // X.InterfaceC426510GhC
            public final void LIZLLL(C426490GhA params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZ(C426490GhA params) {
                List<CanvasSegment> sourceInfo;
                CanvasSegment canvasSegment;
                String sourcePath;
                Intrinsics.checkNotNullParameter(params, "params");
                CanvasVideoData canvasVideoDataLJIJJ = params.LIZ.LJIJJ();
                if (canvasVideoDataLJIJJ != null && (sourceInfo = canvasVideoDataLJIJJ.getSourceInfo()) != null && (canvasSegment = sourceInfo.get(0)) != null && (sourcePath = canvasSegment.getSourcePath()) != null) {
                    File file = new File(C1FEY.LJIJJLI);
                    if ((file.exists() || file.mkdirs()) && StringsKt__StringsJVMKt.startsWith$default(sourcePath, "http", false, 2, null)) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        C542480L9f.LIZ(0L, 0L, sourcePath, absolutePath, null);
                    }
                }
                return C429090GlM.LJI;
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA c426490GhA, Function1<? super Integer, Unit> function1) {
                C419040GOl.LIZ(c426490GhA, function1);
                return C429090GlM.LJI;
            }
        }, "canvas_stream_edit_restore", new ALambdaS843S0100000_12(draft, 336));
        C429100GlN.LIZ(arrayList, new StickerWatermarkRestoreHandler(), "sticker_watermark", AFLambdaS315S0000000_17.get$arr$(204));
        C429100GlN.LIZ(arrayList, new EffectOmitDataRestoreHandler(), "effect_omit_data", new ALambdaS849S0100000_18(draft, 348));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<EffectPointModel>() { // from class: X.0TW4
            public final String LIZIZ = "effect_need_download";

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(EffectPointModel effectPointModel) {
                EffectPointModel obj = effectPointModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getKey();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<EffectPointModel> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                return draft2.LJJJI().LIZ();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(EffectPointModel effectPointModel) {
                EffectPointModel obj = effectPointModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getResDir();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final boolean LJIILJJIL(EffectPointModel effectPointModel) {
                EffectPointModel obj = effectPointModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return C0S20.LIZ(obj.getCategory());
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final boolean LJIILL(EffectPointModel effectPointModel) {
                EffectPointModel obj = effectPointModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (super.LJIILL(obj) && !C0TW6.LIZ(obj)) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(EffectPointModel effectPointModel, String path) {
                EffectPointModel obj = effectPointModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.setResDir(path);
            }
        }, "effect", new ALambdaS849S0100000_18(draft, 349));
        C429100GlN.LIZ(arrayList, new TimeEffectRestoreHandler(), "time_effect", new ALambdaS849S0100000_18(draft, 351));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<C0TO9>() { // from class: X.0TW0
            public final String LIZIZ = "audio_effect_download";

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(C0TO9 c0to9) {
                C0TO9 obj = c0to9;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.LJIJI();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<C0TO9> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                return CollectionsKt__CollectionsJVMKt.listOf(draft2.LJJIJL());
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(C0TO9 c0to9) {
                C0TO9 obj = c0to9;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.LJIIL();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(C0TO9 c0to9, String path) {
                C0TO9 obj = c0to9;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.LJIL(path);
            }
        }, "audio_effect", new ALambdaS849S0100000_18(draft, 352));
        C429100GlN.LIZ(arrayList, new EffectPoiDefaultStyleRestoreHandler(), "effect_poi_default_style", new ALambdaS849S0100000_18(draft, 353));
        C429100GlN.LIZ(arrayList, new RedPacketRestoreHandler(), "red_packet", new ALambdaS849S0100000_18(draft, 354));
        C429100GlN.LIZ(arrayList, new CoverTextConfigRestoreHandler(), "cover_text_config_restore", new ALambdaS130S0110000_17(z, draft, 2));
        C429100GlN.LIZ(arrayList, new C752200TVv(), "local_hash_tag_config_restore", new ALambdaS130S0110000_17(z, draft, 3));
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C429100GlN.LIZ(arrayList, new ViewStickerRestoreHandler(applicationLIZIZ), "view_sticker", new ALambdaS130S0110000_17(z, draft, 4));
        Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
        C429100GlN.LIZ(arrayList, new SmartMovieNLEModelRestoreHandler(applicationLIZIZ2), "smart_movie", new ALambdaS849S0100000_18(draft, 355));
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0Gjx
            @Override // X.InterfaceC426510GhC
            public final void LIZJ() {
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

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
                DraftMobUtils.LJIILIIL(params.LIZ, false, "ImageAlbumDecodeBuffer", null);
                C0SDN c0sdnLJJLI = C2268221DjV.LIZ().LJJLI();
                String strLJJIII = params.LIZ.LJJIII();
                List<ImageEditBean> imageAlbumItems = params.LIZ.LJJL().getImageAlbumItems();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                Iterator<T> it = imageAlbumItems.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ImageEditBean) it.next()).getEditPath());
                }
                c0sdnLJJLI.LJIIZILJ(strLJJIII, arrayList2);
                DraftMobUtils.LJIILIIL(params.LIZ, true, "ImageAlbumDecodeBuffer", null);
                C419040GOl.LIZ(params, progressCallback);
                return C429090GlM.LJI;
            }
        }, "images_album_decode_buffer", new ALambdaS123S0110000_9(z, draft, 1));
        C429100GlN.LIZ(arrayList, new C752240TVz(), "advanced_edit_transition", new ALambdaS849S0100000_18(draft, 356));
        C429100GlN.LIZ(arrayList, new AdvancedEditMusicRestoreHandler(), "advanced_edit_music", new ALambdaS849S0100000_18(draft, 358));
        C429100GlN.LIZ(arrayList, new InterfaceC426510GhC() { // from class: X.0TS7
            @Override // X.InterfaceC426510GhC
            public final void LIZJ() {
            }

            @Override // X.InterfaceC426510GhC
            public final void LIZLLL(C426490GhA params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            /* JADX WARN: Removed duplicated region for block: B:139:0x04ca  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x01f5  */
            @Override // X.InterfaceC426510GhC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C429090GlM LIZ(X.C426490GhA r28) {
                /*
                    Method dump skipped, instructions count: 1288
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TS7.LIZ(X.0GhA):X.0GlM");
            }

            @Override // X.InterfaceC426510GhC
            public final C429090GlM LIZIZ(C426490GhA c426490GhA, Function1<? super Integer, Unit> function1) {
                C419040GOl.LIZ(c426490GhA, function1);
                return C429090GlM.LJI;
            }
        }, "image_template", new ALambdaS849S0100000_18(draft, 359));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<EditPageSlideEffectMobModel>() { // from class: X.0Gm1
            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return "edit_page_effect_restore";
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
                EditPageSlideEffectMobModel obj = editPageSlideEffectMobModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getEffectListString();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<EditPageSlideEffectMobModel> LJFF(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                return CollectionsKt__CollectionsKt.mutableListOf(draft2.LJJIZ());
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
                EditPageSlideEffectMobModel obj = editPageSlideEffectMobModel;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Effect effect = obj.getEffect();
                if (effect != null) {
                    return effect.getUnzipPath();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(EditPageSlideEffectMobModel obj, String path) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
            }
        }, "edit_page_effect_restore_handler", new ALambdaS840S0100000_9(draft, 278));
        C429100GlN.LIZ(arrayList, new ImageTemplateEffectRestoreHandler(), "image_template_effect", new ALambdaS849S0100000_18(draft, 360));
        C429100GlN.LIZ(arrayList, new C429460Glx(), "edit_page_live_photo_restore_handler", new ALambdaS849S0100000_18(draft, 361));
        C429100GlN.LIZ(arrayList, new AIGCDraftRestoreHandler(), "aigc_handler", new ALambdaS849S0100000_18(draft, 362));
        C429100GlN.LIZ(arrayList, new BaseEffectDownloadHandler<AiEnhanceEffectInfo>() { // from class: X.0TW5
            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJIIIIZZ() {
                return "ai_enhance_effect_downloader";
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJ(AiEnhanceEffectInfo aiEnhanceEffectInfo) {
                AiEnhanceEffectInfo obj = aiEnhanceEffectInfo;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getEffectId();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final String LJI(AiEnhanceEffectInfo aiEnhanceEffectInfo) {
                AiEnhanceEffectInfo obj = aiEnhanceEffectInfo;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getEffectPath();
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final List<AiEnhanceEffectInfo> LJFF(AwemeDraft draft2) {
                List<AiEnhanceEffectInfo> effects;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                ArrayList arrayList2 = new ArrayList();
                if (draft2.LLJILLL() && (draft2.LJJLIIIIJ() instanceof InfiniProjectData)) {
                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = draft2.LJJLIIIIJ();
                    Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                    List<InfiniPackData> packData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : packData) {
                        if (InfiniPackDataReviewerExtKt.LJJJ((InfiniPackData) obj)) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        InfiniAiEnhanceData aiEnhanceData = ((InfiniPackData) it.next()).getAiEnhanceData();
                        if (aiEnhanceData != null && (effects = aiEnhanceData.getEffects()) != null) {
                            arrayList2.addAll(effects);
                        }
                    }
                }
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
            public final void LJIILIIL(AiEnhanceEffectInfo aiEnhanceEffectInfo, String path) {
                AiEnhanceEffectInfo obj = aiEnhanceEffectInfo;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(path, "path");
                obj.setEffectPath(path);
            }
        }, "ai_enhance_handler", new ALambdaS840S0100000_9(draft, 279));
        C429100GlN.LIZ(arrayList, new GenericTemplateRestoreHandler(), "generic_template", new ALambdaS840S0100000_9(draft, 280));
        return arrayList;
    }
}
