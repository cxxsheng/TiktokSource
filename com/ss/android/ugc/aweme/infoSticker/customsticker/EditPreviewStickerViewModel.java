package com.ss.android.ugc.aweme.infoSticker.customsticker;

import X.C0QVA;
import X.C0SDR;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C509690Js4;
import X.C743850Szs;
import X.C765990TuU;
import Y.AConsumerS133S0100000_46;
import Y.AOSubscribeS24S2100000_12;
import Y.AOSubscribeS9S2200000_12;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageParam;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutException;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerExtra;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS29S1100100_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EditPreviewStickerViewModel extends BaseJediViewModel<EditPreviewStickerState> {
    public CompositeDisposable a;
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public int c = -1;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(355));

    public final void cl1() {
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        setState(AFLambdaS405S0000000_46.get$arr$(179));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditPreviewStickerState(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void hl1(MediaModel mediaModel) {
        setState(new ALambdaS930S0100000_46(mediaModel, 507));
    }

    public final void gl1(CutoutException cutoutException) {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerViewModel # onCutoutError : ");
        sb.append(cutoutException.getMessage());
        sb.append(" errCode: ");
        sb.append(cutoutException.getErrCode());
        sb.append(" errMsg: ");
        sb.append(cutoutException.getErrMsg());
        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
        setState(new ALambdaS930S0100000_46(cutoutException, BuildConfig.VERSION_CODE));
    }

    public final void el1(String filePath, String str) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        int[] iArr = {OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null && compositeDisposable.isDisposed()) {
            this.a = new CompositeDisposable();
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS24S2100000_12(filePath, iArr, str, 1)).subscribeOn(Schedulers.io()).timeout(ABManager.getInstance().getLongValue(true, "custom_sticker_compress_timeout", 31744, ImSdkSlowDbOpCostLimitSettings.DEFAULT), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, LivePhotoEditExperiments.DEFAULT), 76), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 501), 76));
        CompositeDisposable compositeDisposable2 = this.a;
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(disposableSubscribe);
        }
    }

    public final void dl1(long j, Effect effect, String str, String str2) {
        CustomStickerExtra customStickerExtra;
        C1G59.LJIILIIL(C418520GMl.LIZIZ, "EditPreviewStickerViewModel # compressImage");
        int[] iArr = {OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
        if (effect != null && (customStickerExtra = (CustomStickerExtra) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), effect.getExtra(), CustomStickerExtra.class)) != null) {
            if (customStickerExtra.getUploadHeightLimit() > 0) {
                iArr[1] = customStickerExtra.getUploadHeightLimit();
            }
            if (customStickerExtra.getUploadWidthLimit() > 0) {
                iArr[0] = customStickerExtra.getUploadWidthLimit();
            }
        }
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null && compositeDisposable.isDisposed()) {
            return;
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS9S2200000_12(iArr, str, str2, this, 1)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS29S1100100_46(j, this, str2, 1), 76), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 498), 76));
        CompositeDisposable compositeDisposable2 = this.a;
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(disposableSubscribe);
        }
    }

    public final void il1(long j, VEAlgorithm vEAlgorithm, VEBachCommonImageParam vEBachCommonImageParam, Integer num, Integer num2, String filePath, String str) {
        if (vEAlgorithm != null && vEBachCommonImageParam != null) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Observable observableCreate = Observable.create(new C765990TuU(j, vEAlgorithm, vEBachCommonImageParam, num, num2, filePath, str));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 508), 76), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 509), 76));
            CompositeDisposable compositeDisposable = this.a;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
                return;
            }
            return;
        }
        C418520GMl tag = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SaliencyCutout:startSaliencyCutout] alg=");
        sb.append(vEAlgorithm);
        sb.append(", param=");
        sb.append(vEBachCommonImageParam);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, java.lang.Integer] */
    public final void fl1(final String filePath, final Effect effect, final VEAlgorithm vEAlgorithm, final VEBachCommonImageParam vEBachCommonImageParam, final String str, final Integer num, final Integer num2, final LifecycleOwner lifecycleOwner) {
        boolean z;
        int iSaliencyCutoutType;
        int iSaliencyCutoutType2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!FileUtils.LIZJ(filePath)) {
            return;
        }
        C418520GMl tag = C418520GMl.LIZIZ;
        C1G59.LJIILIIL(tag, "EditPreviewStickerViewModel # cutoutSticker");
        this.a = new CompositeDisposable();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Lazy lazy = SaliencyCutoutConfigHelper.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SaliencyCutoutConfig saliencyCutoutConfigLIZIZ = SaliencyCutoutConfigHelper.LIZIZ();
            if (saliencyCutoutConfigLIZIZ != null) {
                iSaliencyCutoutType2 = saliencyCutoutConfigLIZIZ.saliencyCutoutType();
            } else {
                iSaliencyCutoutType2 = 0;
            }
            callResult.value = Integer.valueOf(iSaliencyCutoutType2);
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        boolean zLIZ = SaliencyCutoutConfigHelper.LIZ();
        C0SDR c0sdr = C0SDR.LIZ;
        String[] strArrLIZIZ = C0QVA.LIZ().LIZIZ();
        int length = strArrLIZIZ.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (!C0SDR.LJI(strArrLIZIZ[i])) {
                    z = false;
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strategy:");
        sb.append(iIntValue);
        sb.append(" enable:");
        sb.append(zLIZ);
        sb.append(" modelExist:");
        sb.append(z);
        c743850Szs.LJIILIIL("SaliencyCutout", "enableUseSaliencyCutout", StringBuilderCache.release(sb));
        if (zLIZ && z) {
            if (vEAlgorithm != null && vEBachCommonImageParam != null && lifecycleOwner != null) {
                C418520GMl tag2 = C418520GMl.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[SaliencyCutout:saliencyCutout] initSaliencySuccess.value=");
                sb2.append(this.b.getValue());
                StringBuilderCache.release(sb2);
                int i2 = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Integer value = this.b.getValue();
                if (value != null && value.intValue() == 0) {
                    il1(jCurrentTimeMillis, vEAlgorithm, vEBachCommonImageParam, num, num2, filePath, str);
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult2 = callScope2.getCallResult();
                        SaliencyCutoutConfig saliencyCutoutConfigLIZIZ2 = SaliencyCutoutConfigHelper.LIZIZ();
                        if (saliencyCutoutConfigLIZIZ2 != null) {
                            iSaliencyCutoutType = saliencyCutoutConfigLIZIZ2.saliencyCutoutType();
                        } else {
                            iSaliencyCutoutType = 3;
                        }
                        callResult2.value = Integer.valueOf(iSaliencyCutoutType);
                    }
                    this.c = ((Number) callScope2.getCallResult().value).intValue();
                    return;
                }
                Integer value2 = this.b.getValue();
                if (value2 != null && value2.intValue() == 1) {
                    dl1(jCurrentTimeMillis, effect, filePath, str);
                    this.c = 4;
                    return;
                }
                Integer value3 = this.b.getValue();
                if (value3 == null || value3.intValue() != 2) {
                    return;
                }
                this.b.observe(lifecycleOwner, new C509690Js4(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel$saliencyCutout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Integer] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num3) {
                        int iSaliencyCutoutType3;
                        Integer num4 = num3;
                        if (num4 != null) {
                            if (num4.intValue() == 0) {
                                EditPreviewStickerViewModel editPreviewStickerViewModel = this.this$0;
                                VEAlgorithm vEAlgorithm2 = vEAlgorithm;
                                VEBachCommonImageParam vEBachCommonImageParam2 = vEBachCommonImageParam;
                                String str2 = filePath;
                                editPreviewStickerViewModel.il1(jCurrentTimeMillis, vEAlgorithm2, vEBachCommonImageParam2, num, num2, str2, str);
                                EditPreviewStickerViewModel editPreviewStickerViewModel2 = this.this$0;
                                CallScope callScope3 = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope3.getHasMatched()) {
                                    CallResult callResult3 = callScope3.getCallResult();
                                    SaliencyCutoutConfig saliencyCutoutConfigLIZIZ3 = SaliencyCutoutConfigHelper.LIZIZ();
                                    if (saliencyCutoutConfigLIZIZ3 != null) {
                                        iSaliencyCutoutType3 = saliencyCutoutConfigLIZIZ3.saliencyCutoutType();
                                    } else {
                                        iSaliencyCutoutType3 = 3;
                                    }
                                    callResult3.value = Integer.valueOf(iSaliencyCutoutType3);
                                }
                                editPreviewStickerViewModel2.c = ((Number) callScope3.getCallResult().value).intValue();
                                this.this$0.b.removeObservers(lifecycleOwner);
                            } else if (num4.intValue() == 1) {
                                EditPreviewStickerViewModel editPreviewStickerViewModel3 = this.this$0;
                                String str3 = filePath;
                                editPreviewStickerViewModel3.dl1(jCurrentTimeMillis, effect, str3, str);
                                EditPreviewStickerViewModel editPreviewStickerViewModel4 = this.this$0;
                                editPreviewStickerViewModel4.c = 4;
                                editPreviewStickerViewModel4.b.removeObservers(lifecycleOwner);
                            }
                        }
                        C418520GMl tag3 = C418520GMl.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[SaliencyCutout:saliencyCutout] INIT_PROGRESS -> initSaliencySuccess.value=");
                        sb3.append(this.this$0.b.getValue());
                        StringBuilderCache.release(sb3);
                        int i3 = C1G59.LIZ;
                        Intrinsics.checkNotNullParameter(tag3, "tag");
                        return Unit.INSTANCE;
                    }
                }));
                return;
            }
            return;
        }
        dl1(jCurrentTimeMillis, effect, filePath, str);
        this.c = 0;
    }
}
