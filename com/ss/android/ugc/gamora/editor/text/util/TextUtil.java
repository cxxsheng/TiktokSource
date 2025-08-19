package com.ss.android.ugc.gamora.editor.text.util;

import X.C1395270mIs;
import X.C2268221DjV;
import X.C416000GCt;
import X.C535310KsI;
import X.C540660L2f;
import X.C756580TfJ;
import Y.ACallableS4S1100000_8;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PaintFlagsDrawFilter;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class TextUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSavedOriginTextModel start curTime = ");
        sb.append(System.currentTimeMillis());
        C535310KsI.LIZ(StringBuilderCache.release(sb));
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0RNr
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<VideoPublishEditModel> emitter) {
                String secUid;
                InterfaceC497690JWy accountService;
                User curUser;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null) {
                    secUid = curUser.getSecUid();
                } else {
                    secUid = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("origin_text_save_edit_header_for_user_");
                if (secUid == null) {
                    secUid = "";
                }
                sb2.append(secUid);
                String string = Keva.getRepo("repo_origin_text").getString(StringBuilderCache.release(sb2), "");
                if (string != null && string.length() != 0) {
                    C2268221DjV.LIZ().LJJIIZ();
                    AwemeDraft awemeDraftLJIJI = DraftServiceOld.LIZ.LJIJI(string);
                    if (awemeDraftLJIJI != null) {
                        VideoPublishEditModel videoPublishEditModelLIZJ = C750130TNw.LIZJ(awemeDraftLJIJI, null);
                        EditOriginTextModel originTextModel = videoPublishEditModelLIZJ.getOriginTextModel();
                        if (originTextModel != null) {
                            originTextModel.setFromSaveEdit(true);
                        }
                        videoPublishEditModelLIZJ.publishStage = 0;
                        if (awemeDraftLJIJI.LJJZ() != null) {
                            C701690RXo.LJ().LJI(awemeDraftLJIJI.LJJZ(), false);
                        }
                        emitter.onNext(videoPublishEditModelLIZJ);
                        C535310KsI.LIZ("getSavedOriginTextModel hasDraft");
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getSavedOriginTextModel end curTime = ");
                sb3.append(System.currentTimeMillis());
                C535310KsI.LIZ(StringBuilderCache.release(sb3));
                emitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static String LIZJ(String str) {
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.TEXT_MODE);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(strLIZIZ, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(separator);
            strLIZIZ = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append("origin_text_cover.png");
        String strRelease = StringBuilderCache.release(sb2);
        FileUtils.LJII(strRelease, true);
        return strRelease;
    }

    public static void LJFF(final VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EditOriginTextModel originTextModel = model.getOriginTextModel();
        if (originTextModel != null) {
            originTextModel.setFromSaveEdit(false);
        }
        if (C416000GCt.LIZ()) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new TextUtil$updateOriginTextDraft$1(model, null), 2, null);
            return;
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GD0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.CLICK_SAVE, C750130TNw.LJ(model, "originTextModelForUpdate"), model, DraftVisibility.VISIBLE);
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld draftServiceOld3 = DraftServiceOld.LIZ;
                final VideoPublishEditModel videoPublishEditModel = model;
                draftServiceOld3.LJIJJLI(false, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GCz
                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveFailed(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveSuccess() {
                        String secUid;
                        InterfaceC497690JWy accountService;
                        User curUser;
                        Keva repo = Keva.getRepo("repo_origin_text");
                        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null) {
                            secUid = curUser.getSecUid();
                        } else {
                            secUid = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("origin_text_save_edit_header_for_user_");
                        if (secUid == null) {
                            secUid = "";
                        }
                        sb.append(secUid);
                        String strRelease = StringBuilderCache.release(sb);
                        if (Intrinsics.areEqual(repo.getString(strRelease, ""), videoPublishEditModel.getEditContextModel().getCreationId())) {
                            repo.erase(strRelease);
                        }
                    }
                });
            }
        });
    }

    public static Pair LIZLLL(View targetView, String str) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int width = targetView.getWidth();
        int height = targetView.getHeight();
        String strLIZJ = LIZJ(str);
        Bitmap bitmapLIZIZ = LIZIZ(width, height, targetView);
        C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmapLIZIZ, new File(strLIZJ));
        C540660L2f.LJI(bitmapLIZIZ);
        return new Pair(strLIZJ, bitmapLIZIZ);
    }

    public static Object LJ(final View view, final String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        final Function1<Pair<? extends String, ? extends Bitmap>, Unit> function1 = new Function1<Pair<? extends String, ? extends Bitmap>, Unit>() { // from class: com.ss.android.ugc.gamora.editor.text.util.TextUtil$makeSnapShotByCoroutine$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Bitmap> pair) {
                Pair<? extends String, ? extends Bitmap> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                Continuation<Pair<String, Bitmap>> continuation2 = safeContinuation;
                Result.m1866constructorimpl(it);
                continuation2.resumeWith(it);
                return Unit.INSTANCE;
            }
        };
        final boolean z = true;
        C1395270mIs.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.text.util.TextUtil$makeSnapShotAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int width = view.getWidth();
                int height = view.getHeight();
                final String strLIZJ = TextUtil.LIZJ(str);
                final Bitmap bitmapLIZIZ = TextUtil.LIZIZ(width, height, view);
                Task taskCallInBackground = Task.callInBackground(new ACallableS4S1100000_8(bitmapLIZIZ, strLIZJ, 10));
                final boolean z2 = z;
                final Function1<Pair<String, Bitmap>, Unit> function12 = function1;
                taskCallInBackground.continueWith(new bolts.Continuation() { // from class: X.0Ehc
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        if (z2) {
                            C540660L2f.LJI(bitmapLIZIZ);
                        }
                        function12.invoke(new Pair<>(strLIZJ, bitmapLIZIZ));
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static Bitmap LIZIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (view.getDrawingCacheBackgroundColor() != 0) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(view.getDrawingCacheBackgroundColor());
            }
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            view.draw(canvas);
            if (i > 1080) {
                Matrix matrix = new Matrix();
                matrix.postScale(1080.0f / i, 1920.0f / i2);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, i, i2, matrix, true);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.uti.tex26", "gtebit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C535310KsI.LIZ("getTextBitmap OutOfMemoryError");
            C535310KsI.LIZIZ("getTextBitmap error");
            return null;
        }
    }
}
