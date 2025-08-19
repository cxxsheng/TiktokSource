package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C2268221DjV;
import X.C420520GUd;
import X.C426490GhA;
import X.C429090GlM;
import X.C676810QZw;
import X.InterfaceC426510GhC;
import Y.AFunctionS443S0100000_9;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes2.dex */
public final class StickerWatermarkRestoreHandler implements InterfaceC426510GhC {
    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        List<String> capturedPhotoPaths;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZ;
        List<TimeSpeedModelExtension> listLIZ = C420520GUd.LIZ(awemeDraft);
        HashSet hashSet = new HashSet();
        if (listLIZ != null) {
            for (TimeSpeedModelExtension timeSpeedModelExtension : listLIZ) {
                SavePhotoStickerInfo savePhotoStickerInfo = timeSpeedModelExtension.getSavePhotoStickerInfo();
                if (savePhotoStickerInfo != null) {
                    capturedPhotoPaths = savePhotoStickerInfo.getCapturedPhotoPaths();
                } else {
                    capturedPhotoPaths = null;
                }
                if (!C676810QZw.LIZ(capturedPhotoPaths)) {
                    String str = C420520GUd.LIZ;
                    String strLJJIII = awemeDraft.LJJIII();
                    String stickerId = timeSpeedModelExtension.getStickerId();
                    Intrinsics.checkNotNullExpressionValue(stickerId, "getStickerId(...)");
                    String strLIZIZ = C420520GUd.LIZIZ(strLJJIII, stickerId);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("StickerWatermarkRestoreHandler checkResourceValidity watermarkPath = ");
                    sb.append(strLIZIZ);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    if (!TextUtils.isEmpty(strLIZIZ) && !FileUtils.LIZJ(strLIZIZ)) {
                        DraftMonitorLog.LIZIZ("StickerWatermarkRestoreHandler watermark not exist need to download");
                        hashSet.add(strLIZIZ);
                    }
                }
            }
        }
        if (!hashSet.isEmpty()) {
            params.LJ.put("water_mark_download", hashSet);
            return C429090GlM.LJII;
        }
        return C429090GlM.LJI;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.util.ArrayList] */
    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        boolean zBooleanValue;
        Disposable disposable;
        Disposable disposable2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt__CollectionsKt.emptyList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String string = null;
        DraftMobUtils.LJIILIIL(params.LIZ, false, "StickerWatermark", null);
        Set<String> set = (Set) params.LJ.get("water_mark_download");
        if (set != null) {
            ?? arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            for (String path : set) {
                String str = C420520GUd.LIZ;
                Intrinsics.checkNotNullParameter(path, "path");
                String name = new File(path).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                arrayList.add(StringsKt__StringsJVMKt.replace$default(name, "_watermark.png", "", false, 4, (Object) null));
            }
            objectRef.element = arrayList;
            Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.StickerWatermarkRestoreHandler$downloadResource$1$2
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<EffectListResponse> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    objectRef2.element = (T) DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS840S0100000_9(emitter, (SingleEmitter<C429090GlM>) 284));
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null).LIZ(objectRef.element, null, new IFetchEffectListByIdsListener() { // from class: X.0GDe
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            Exception nullPointerException;
                            if (exceptionResult == null || (nullPointerException = exceptionResult.getException()) == null) {
                                nullPointerException = new NullPointerException();
                            }
                            emitter.tryOnError(nullPointerException);
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) {
                            if (effectListResponse != null) {
                                emitter.onSuccess(effectListResponse);
                            } else {
                                emitter.tryOnError(new NullPointerException());
                            }
                        }
                    });
                }
            }).observeOn(Schedulers.io()).map(new AFunctionS443S0100000_9(new ALambdaS482S0200000_9(this, params, 156), 15)).onErrorReturn(new Function() { // from class: X.02MO
                @Override // io.reactivex.functions.Function
                public final Object apply(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.FALSE;
                }
            }).blockingGet();
            Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
            zBooleanValue = ((Boolean) objBlockingGet).booleanValue();
        } else {
            zBooleanValue = true;
        }
        DraftMobUtils.LJIILIIL(params.LIZ, true, "StickerWatermark", null);
        if (zBooleanValue) {
            DraftMonitorLog.LIZIZ("StickerWatermarkRestoreHandler success");
            Disposable disposable3 = (Disposable) objectRef2.element;
            if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = (Disposable) objectRef2.element) != null) {
                disposable2.dispose();
            }
            return C429090GlM.LJI;
        }
        DraftMonitorLog.LIZIZ("StickerWatermarkRestoreHandler failed");
        Disposable disposable4 = (Disposable) objectRef2.element;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable = (Disposable) objectRef2.element) != null) {
            disposable.dispose();
        }
        Context context = params.LIZJ.get();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f112681);
        }
        return new C429090GlM(-401, string, null, true, 3, (List) objectRef.element, 32);
    }
}
