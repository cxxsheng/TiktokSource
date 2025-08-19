package com.ss.android.ugc.aweme.scan;

import X.C0G8J;
import X.C0GU1;
import X.C1HLU;
import X.C20709515u6;
import Y.ACallableS27S1100000_44;
import Y.ACallableS431S0100000_44;
import Y.AContinuationS321S0200000_44;
import Y.AContinuationS688S0100000_44;
import android.app.Activity;
import android.content.Intent;
import android.os.Vibrator;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.model.ScanMaterialResponse;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.scan.CommercializeScanPresenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommercializeScanPresenter implements C1HLU {
    public final Activity LIZ;
    public IScanView LIZIZ;
    public C0GU1 LIZJ;
    public Effect LIZLLL;
    public List<? extends Effect> LJ;
    public Effect LJFF;
    public HashMap<String, Effect> LJI;
    public IQRCodeScanner LJII;
    public final C20709515u6 LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final long LIZIZ() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void LJ(int i, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onCreate() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onDestroy() {
        this.LIZIZ = null;
    }

    @Override // X.C1HLU
    public final void LJII() {
        IQRCodeScanner iQRCodeScanner = this.LJII;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.switchEffectWithTag("", 0, 0, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onPause() {
        IQRCodeScanner iQRCodeScanner = this.LJII;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.pauseEffectAudio(true);
        }
        this.LIZLLL = null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onResume() {
        IQRCodeScanner iQRCodeScanner = this.LJII;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.pauseEffectAudio(false);
        }
        LJIIIIZZ(this.LJFF);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void start() {
        IScanView iScanView = this.LIZIZ;
        if (iScanView != null) {
            iScanView.mq(true);
        }
    }

    public final C0GU1 LJIIIZ() {
        if (this.LIZJ == null) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().effectService().buildEffectPlatform(this.LIZ, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0KqI
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(C0GU1 c0gu1) {
                    taskCompletionSource.trySetResult(c0gu1);
                }
            }, AFLambdaS386S0000000_28.get$arr$(135));
            Task task = taskCompletionSource.getTask();
            task.waitForCompletion();
            this.LIZJ = (C0GU1) task.getResult();
        }
        return this.LIZJ;
    }

    @Override // X.C1HLU
    public final void LJI(IQRCodeScanner codeScanner) {
        Intrinsics.checkNotNullParameter(codeScanner, "codeScanner");
        this.LJII = codeScanner;
    }

    public final void LJIIIIZZ(final Effect effect) {
        if (effect != null && effect != this.LIZLLL) {
            this.LIZLLL = effect;
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ACallableS431S0100000_44 aCallableS431S0100000_44 = new ACallableS431S0100000_44(this, 16);
            Executor executor = Task.UI_THREAD_EXECUTOR;
            Task.call(aCallableS431S0100000_44, executor).continueWith(new Continuation() { // from class: X.199m
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    C0GU1 c0gu1LJIIIZ = this.a.LJIIIZ();
                    Intrinsics.checkNotNull(c0gu1LJIIIZ);
                    Effect effect2 = effect;
                    final CommercializeScanPresenter commercializeScanPresenter = this.a;
                    final TaskCompletionSource<Void> taskCompletionSource2 = taskCompletionSource;
                    c0gu1LJIIIZ.fetchEffect(effect2, new IFetchEffectListener() { // from class: X.199o
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect3) {
                            Intrinsics.checkNotNullParameter(effect3, "effect");
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect3) throws NumberFormatException {
                            Effect effect4 = effect3;
                            Intrinsics.checkNotNullParameter(effect4, "effect");
                            CommercializeScanPresenter commercializeScanPresenter2 = commercializeScanPresenter;
                            if (effect4 != commercializeScanPresenter2.LIZLLL) {
                                taskCompletionSource2.LIZ();
                                return;
                            }
                            IQRCodeScanner iQRCodeScanner = commercializeScanPresenter2.LJII;
                            if (iQRCodeScanner == null) {
                                taskCompletionSource2.LIZIZ(new Exception());
                                return;
                            }
                            Intrinsics.checkNotNull(iQRCodeScanner);
                            String unzipPath = effect4.getUnzipPath();
                            int i = Integer.parseInt(effect4.getEffectId());
                            commercializeScanPresenter.getClass();
                            iQRCodeScanner.switchEffectWithTag(unzipPath, i, 0, "");
                            taskCompletionSource2.LIZJ(null);
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect3, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            taskCompletionSource2.LIZIZ(e.getException());
                        }
                    });
                    return null;
                }
            }, Task.BACKGROUND_EXECUTOR);
            taskCompletionSource.getTask().continueWith(new AContinuationS688S0100000_44(this, 6), executor);
        }
    }

    @Override // X.C1HLU
    public final void LJFF(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put("enter_from", "qr_code_scan");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_variable_entrance", map, "com.ss.android.ugc.aweme.scan.CommercializeScanPresenter", "com.ss.android.ugc.aweme.scan.CommercializeScanPresenter", "fetchEffectList", "(Lkotlin/jvm/functions/Function1;)V", "0");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        IScanView iScanView = this.LIZIZ;
        if (iScanView != null) {
            iScanView.showLoadingDialog();
        }
        C0GU1 c0gu1LJIIIZ = LJIIIZ();
        if (c0gu1LJIIIZ != null) {
            c0gu1LJIIIZ.LJJI("arscan", false, new IFetchEffectChannelListener() { // from class: X.199n
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    taskCompletionSource.LIZIZ(e.getException());
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    EffectChannelResponse response = effectChannelResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.LJ = response.getAllCategoryEffects();
                    CommercializeScanPresenter commercializeScanPresenter = this.LIZ;
                    List<? extends Effect> list = commercializeScanPresenter.LJ;
                    if (list != null && !list.isEmpty()) {
                        HashMap<String, Effect> map2 = commercializeScanPresenter.LJI;
                        if (map2 == null) {
                            commercializeScanPresenter.LJI = new HashMap<>();
                        } else {
                            Intrinsics.checkNotNull(map2);
                            map2.clear();
                        }
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            if (i == 0) {
                                commercializeScanPresenter.LJFF = list.get(i);
                            }
                            HashMap<String, Effect> map3 = commercializeScanPresenter.LJI;
                            Intrinsics.checkNotNull(map3);
                            map3.put(list.get(i).getEffectId(), list.get(i));
                        }
                    }
                    C0GU1 c0gu1LJIIIZ2 = this.LIZ.LJIIIZ();
                    if (c0gu1LJIIIZ2 != null) {
                        final CommercializeScanPresenter commercializeScanPresenter2 = this.LIZ;
                        Effect effect = commercializeScanPresenter2.LJFF;
                        final TaskCompletionSource<Void> taskCompletionSource2 = taskCompletionSource;
                        c0gu1LJIIIZ2.fetchEffect(effect, new IFetchEffectListener() { // from class: X.199p
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect2) {
                                Intrinsics.checkNotNullParameter(effect2, "effect");
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect2) throws NumberFormatException {
                                Effect effect3 = effect2;
                                Intrinsics.checkNotNullParameter(effect3, "effect");
                                IQRCodeScanner iQRCodeScanner = commercializeScanPresenter2.LJII;
                                if (iQRCodeScanner != null) {
                                    String unzipPath = effect3.getUnzipPath();
                                    int i2 = Integer.parseInt(effect3.getEffectId());
                                    commercializeScanPresenter2.getClass();
                                    iQRCodeScanner.switchEffectWithTag(unzipPath, i2, 0, "");
                                }
                                taskCompletionSource2.LIZJ(null);
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect2, ExceptionResult e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                taskCompletionSource2.LIZIZ(e.getException());
                            }
                        });
                    }
                }
            });
        }
        taskCompletionSource.getTask().continueWith(new AContinuationS321S0200000_44(this, callback, 1), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.15u6] */
    public CommercializeScanPresenter(Activity activity, IScanFragmentView iScanFragmentView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = iScanFragmentView;
        this.LJIIIIZZ = new C0G8J<ScanMaterialResponse>() { // from class: X.15u6
        };
    }

    @Override // X.C1HLU
    public final void LIZLLL(int i, String effectId) {
        HashMap<String, Effect> map;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (i == 2) {
            LJIIIIZZ(this.LJFF);
            return;
        }
        if (i != 1 || (map = this.LJI) == null || map.isEmpty()) {
            return;
        }
        HashMap<String, Effect> map2 = this.LJI;
        Intrinsics.checkNotNull(map2);
        LJIIIIZZ(map2.get(effectId));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i != 101) {
            return;
        }
        if (i2 == 1002) {
            IScanView iScanView = this.LIZIZ;
            if (iScanView != null) {
                iScanView.YU();
            }
            IScanView iScanView2 = this.LIZIZ;
            if (iScanView2 != null) {
                iScanView2.TK();
            }
            LJFF(AFLambdaS397S0000000_39.get$arr$(237));
            return;
        }
        IScanView iScanView3 = this.LIZIZ;
        if (iScanView3 == null) {
            return;
        }
        iScanView3.finish();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void LIZJ(int i, int i2, String result, String str, boolean z) {
        Intrinsics.checkNotNullParameter(result, "result");
        Task.call(new ACallableS27S1100000_44(this, result, 4), Task.UI_THREAD_EXECUTOR);
        Vibrator vibrator = (Vibrator) this.LIZ.getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
    }
}
