package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GU1;
import X.C0GYN;
import X.C0T11;
import X.C1301720jrz;
import X.C1760840voV;
import X.C1893500zGT;
import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.C744200T1b;
import X.C744260T1h;
import X.C765970TuS;
import X.InterfaceC426510GhC;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes11.dex */
public abstract class EffectTextConfigRestoreHandler implements InterfaceC426510GhC {
    public final C0GU1 LIZ;
    public Disposable LIZIZ;

    public abstract boolean LJFF(StickerItemModel stickerItemModel);

    public String LJI() {
        return "covertext";
    }

    public abstract List<StickerItemModel> LJII(AwemeDraft awemeDraft);

    public boolean LJIIIIZZ(C426490GhA params, StickerItemModel item, TextStickerData textData, Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(textData, "textData");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        return true;
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        LJ();
    }

    public EffectTextConfigRestoreHandler() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        this.LIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<StickerItemModel> listLJII = LJII(params.LIZ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJII) {
            if (!LJFF((StickerItemModel) obj)) {
                arrayList.add(obj);
            }
        }
        params.LJ.put("effect_text_sticker_restore_list", arrayList);
        if (arrayList.isEmpty()) {
            return C429090GlM.LJI;
        }
        return C429090GlM.LJII;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        List<StickerItemModel> list;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "EffectTextConfig", null);
        Context context = params.LIZJ.get();
        if (context != null && (context instanceof LifecycleOwner)) {
            C1301720jrz.LIZIZ(new ALambdaS543S0200000_18(this, context, 33));
        }
        Object obj = params.LJ.get("effect_text_sticker_restore_list");
        if ((obj instanceof List) && (list = (List) obj) != null && !list.isEmpty()) {
            loop0: while (true) {
                z = true;
                for (final StickerItemModel stickerItemModel : list) {
                    if (z) {
                        LJ();
                        Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler$downloadItemRes$1
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter<Boolean> emitter) throws Throwable {
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                this.LIZ.LIZIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS849S0100000_18(emitter, (SingleEmitter<Unit>) 379));
                                TextStickerData textStickerData = (TextStickerData) GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), stickerItemModel.extra, TextStickerData.class);
                                String str = stickerItemModel.stickerId;
                                boolean z2 = false;
                                if (str != null && str.length() != 0) {
                                    String stickerId = stickerItemModel.stickerId;
                                    Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
                                    if (StringsKt__StringNumberConversionsKt.toIntOrNull(stickerId) != null) {
                                        Map<String, Effect> mapLIZ = BaseEffectDownloadHandlerKt.LIZ(this.LIZ.LIZ, CollectionsKt__CollectionsKt.arrayListOf(stickerItemModel.stickerId), progressCallback);
                                        if (mapLIZ != null && !mapLIZ.isEmpty()) {
                                            Collection<Effect> collectionValues = mapLIZ.values();
                                            final EffectTextConfigRestoreHandler effectTextConfigRestoreHandler = this.LIZ;
                                            C426490GhA c426490GhA = params;
                                            StickerItemModel stickerItemModel2 = stickerItemModel;
                                            Function1<Integer, Unit> function1 = progressCallback;
                                            for (Effect effect : collectionValues) {
                                                C0T11 c0t11 = (C0T11) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), effect.getExtra(), C0T11.class);
                                                if (c0t11 == null) {
                                                    c0t11 = new C0T11(z2, z2);
                                                }
                                                if (!c0t11.LIZ() && !c0t11.LIZIZ) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(effect.getUnzipPath());
                                                    sb.append(File.separator);
                                                    sb.append("effect_text.json");
                                                    OuterEffectTextLayoutConfig outerEffectTextLayoutConfig = (OuterEffectTextLayoutConfig) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), (Reader) new FileReader(StringBuilderCache.release(sb)), OuterEffectTextLayoutConfig.class);
                                                    List<OuterEffectTextConfig> textConfigs = outerEffectTextLayoutConfig.getTextConfigs();
                                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textConfigs, 10));
                                                    Iterator<T> it = textConfigs.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList.add(((OuterEffectTextConfig) it.next()).getTypefaceId());
                                                    }
                                                    effectTextConfigRestoreHandler.getClass();
                                                    Object objBlockingGet2 = Single.create(new SingleOnSubscribe() { // from class: X.0TWn
                                                        @Override // io.reactivex.SingleOnSubscribe
                                                        public final void subscribe(final SingleEmitter<List<EffectTextFontBean>> it2) {
                                                            Intrinsics.checkNotNullParameter(it2, "it");
                                                            EffectTextConfigRestoreHandler effectTextConfigRestoreHandler2 = effectTextConfigRestoreHandler;
                                                            effectTextConfigRestoreHandler2.LIZ.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0TWo
                                                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                                                                public final void onFail(ExceptionResult exceptionResult) {
                                                                    it2.onSuccess(CollectionsKt__CollectionsKt.emptyList());
                                                                }

                                                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                                                                    it2.onSuccess(C744250T1g.LIZ(effectChannelResponse));
                                                                }
                                                            }, effectTextConfigRestoreHandler2.LJI(), false, false);
                                                        }
                                                    }).blockingGet();
                                                    Intrinsics.checkNotNullExpressionValue(objBlockingGet2, "blockingGet(...)");
                                                    ArrayList arrayList2 = new ArrayList();
                                                    for (T t2 : (List) objBlockingGet2) {
                                                        if (arrayList.contains(((C744200T1b) t2).LIZ.getResourceId())) {
                                                            arrayList2.add(t2);
                                                        }
                                                    }
                                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                                    Iterator it2 = arrayList2.iterator();
                                                    while (it2.hasNext()) {
                                                        arrayList3.add(((C744200T1b) it2.next()).LIZ.getEffectId());
                                                    }
                                                    Map<String, Effect> mapLIZ2 = BaseEffectDownloadHandlerKt.LIZ(effectTextConfigRestoreHandler.LIZ, arrayList3, function1);
                                                    ArrayList arrayList4 = new ArrayList(mapLIZ2.size());
                                                    Iterator<Map.Entry<String, Effect>> it3 = mapLIZ2.entrySet().iterator();
                                                    while (it3.hasNext()) {
                                                        Effect value = it3.next().getValue();
                                                        C744260T1h c744260T1h = (C744260T1h) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), value.getExtra(), C744260T1h.class);
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append(value.getUnzipPath());
                                                        sb2.append(File.separator);
                                                        sb2.append(c744260T1h.LIZ());
                                                        String strRelease = StringBuilderCache.release(sb2);
                                                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                                                        c744260T1h.LIZIZ = strRelease;
                                                        arrayList4.add(new Pair(value.getResourceId(), c744260T1h.LIZIZ));
                                                    }
                                                    Intrinsics.checkNotNull(outerEffectTextLayoutConfig);
                                                    textStickerData.setEffectTextLayoutConfig(C1760840voV.LIZ(outerEffectTextLayoutConfig, C1893500zGT.LIZ(effect.getUnzipPath()), arrayList4));
                                                    stickerItemModel2.extra = GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), textStickerData);
                                                    effectTextConfigRestoreHandler.LJ();
                                                    emitter.onSuccess(Boolean.TRUE);
                                                    z2 = false;
                                                } else {
                                                    DraftMonitorLog.LIZIZ("[RestoreDraftTask] [downloadItemRes] Standard or none return");
                                                    effectTextConfigRestoreHandler.LJ();
                                                    Intrinsics.checkNotNull(textStickerData);
                                                    emitter.onSuccess(Boolean.valueOf(effectTextConfigRestoreHandler.LJIIIIZZ(c426490GhA, stickerItemModel2, textStickerData, function1)));
                                                    return;
                                                }
                                            }
                                            return;
                                        }
                                        DraftMonitorLog.LIZIZ("[RestoreDraftTask] [downloadItemRes] panelResult");
                                        this.LIZ.LJ();
                                        emitter.onSuccess(Boolean.FALSE);
                                        return;
                                    }
                                }
                                this.LIZ.LJ();
                                EffectTextConfigRestoreHandler effectTextConfigRestoreHandler2 = this.LIZ;
                                C426490GhA c426490GhA2 = params;
                                StickerItemModel stickerItemModel3 = stickerItemModel;
                                Intrinsics.checkNotNull(textStickerData);
                                emitter.onSuccess(Boolean.valueOf(effectTextConfigRestoreHandler2.LJIIIIZZ(c426490GhA2, stickerItemModel3, textStickerData, progressCallback)));
                            }
                        }).blockingGet();
                        Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
                        if (((Boolean) objBlockingGet).booleanValue()) {
                            break;
                        }
                    }
                    z = false;
                }
            }
            DraftMobUtils.LJIILIIL(params.LIZ, true, "EffectTextConfig", null);
            if (z) {
                return C429090GlM.LJI;
            }
            return C0GYN.LIZ(-402, params.LIZJ.get());
        }
        return C429090GlM.LJI;
    }
}
