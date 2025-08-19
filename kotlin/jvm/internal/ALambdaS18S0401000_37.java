package kotlin.jvm.internal;

import X.C1911490zjU;
import X.C1911500zjV;
import Y.AConsumerS124S0100000_37;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.infini.FixLivePhotoSaveSwitch;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.infini.LivePhotoImportErrorMobUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes32.dex */
public class ALambdaS18S0401000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0401000_37 aLambdaS18S0401000_37, Object obj) {
        ((DitoFragment) aLambdaS18S0401000_37.l3).uW(((Number) obj).longValue(), new ALambdaS71S0301000_37((Function4) aLambdaS18S0401000_37.l2, (Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit>) aLambdaS18S0401000_37.l0, (RecyclerView) aLambdaS18S0401000_37.l1, (C1911490zjU) aLambdaS18S0401000_37.i4, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0401000_37 aLambdaS18S0401000_37, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        com.bytedance.locallife.dito.core.DitoFragment ditoFragment = (com.bytedance.locallife.dito.core.DitoFragment) aLambdaS18S0401000_37.l3;
        ALambdaS71S0301000_37 aLambdaS71S0301000_37 = new ALambdaS71S0301000_37((Function4) aLambdaS18S0401000_37.l2, (Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit>) aLambdaS18S0401000_37.l0, (RecyclerView) aLambdaS18S0401000_37.l1, (C1911500zjV) aLambdaS18S0401000_37.i4, 2);
        if ((ditoFragment.q == -1 || System.currentTimeMillis() - ditoFragment.q <= PageSessionHandleDelay.DEFAULT) && com.bytedance.locallife.dito.core.DitoFragment.JV()) {
            Disposable disposableSubscribe = Observable.interval(jLongValue, 500L, TimeUnit.MILLISECONDS).take(6L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37(aLambdaS71S0301000_37, 26), new Consumer() { // from class: X.01bz
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj2);
                }
            });
            List<Disposable> list = ditoFragment.r;
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "this");
            ((ArrayList) list).add(disposableSubscribe);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S0401000_37 aLambdaS18S0401000_37, Object obj) {
        Long lValueOf;
        String effect_id;
        LivePhotoMode livePhotoMode;
        LivePhotoComposer livePhoto = (LivePhotoComposer) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        if (aLambdaS18S0401000_37.i4 == 1 && ((PackComposer) aLambdaS18S0401000_37.l2).getClips().size() != 3 && (FixLivePhotoSaveSwitch.LIZ() & 8) != 0) {
            LivePhotoImportErrorMobUtilsKt.LIZ(Integer.valueOf(aLambdaS18S0401000_37.i4), Integer.valueOf(((PackComposer) aLambdaS18S0401000_37.l2).getClips().size()), "buildLivePhotoPack live photo clip size error");
        }
        livePhoto.setVideoPath(((ClipComposer) aLambdaS18S0401000_37.l3).getFileUrl());
        livePhoto.setVideoWidth(((ClipComposer) aLambdaS18S0401000_37.l3).getOriginWidth());
        livePhoto.setVideoHeight(((ClipComposer) aLambdaS18S0401000_37.l3).getOriginHeight());
        livePhoto.setVideoDuration(((ClipComposer) aLambdaS18S0401000_37.l3).getDuration());
        livePhoto.setVideoRotation(((ClipComposer) aLambdaS18S0401000_37.l3).getOriginRotation());
        LivePhotoExportModel livePhotoExportModel = ((MyMediaModel) aLambdaS18S0401000_37.l1).x;
        String unzipPath = null;
        if (livePhotoExportModel != null) {
            lValueOf = Long.valueOf(livePhotoExportModel.getCoverPresentTimestampUS());
        } else {
            lValueOf = null;
        }
        livePhoto.setCoverPresentTimestampUS(lValueOf);
        livePhoto.setPhotoPath(((ClipComposer) aLambdaS18S0401000_37.l0).getFileUrl());
        livePhoto.setPhotoWidth(((ClipComposer) aLambdaS18S0401000_37.l0).getOriginWidth());
        livePhoto.setPhotoHeight(((ClipComposer) aLambdaS18S0401000_37.l0).getOriginHeight());
        livePhoto.setPhotoRotation(((ClipComposer) aLambdaS18S0401000_37.l0).getOriginRotation());
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        Effect effect = AlbumLivePhotoRepo.LIZJ;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        livePhoto.setEffectId(effect_id);
        Effect effect2 = AlbumLivePhotoRepo.LIZJ;
        if (effect2 != null) {
            unzipPath = effect2.getUnzipPath();
        }
        livePhoto.setEffectPath(unzipPath);
        if (AlbumChangeLivePhotoState.LIZ()) {
            livePhotoMode = ((MyMediaModel) aLambdaS18S0401000_37.l1).y;
        } else {
            livePhotoMode = LivePhotoMode.LIVE;
        }
        livePhoto.setMode(livePhotoMode.getModeValue());
        livePhoto.setOriginPath(((MyMediaModel) aLambdaS18S0401000_37.l1).getFileLocalUriPath());
        livePhoto.setVersion(aLambdaS18S0401000_37.i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0401000_37(int i, PackComposer packComposer, ClipComposer clipComposer, MyMediaModel myMediaModel, ClipComposer clipComposer2, int i2) {
        super(1);
        this.$t = i2;
        this.i4 = i;
        this.l2 = packComposer;
        this.l3 = clipComposer;
        this.l1 = myMediaModel;
        this.l0 = clipComposer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0401000_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function4, RecyclerView recyclerView, C1911490zjU c1911490zjU, int i) {
        super(1);
        this.$t = i;
        this.l3 = ditoFragment;
        this.l2 = ditoFragment2;
        this.l0 = function4;
        this.l1 = recyclerView;
        this.i4 = c1911490zjU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0401000_37(com.bytedance.locallife.dito.core.DitoFragment ditoFragment, com.bytedance.locallife.dito.core.DitoFragment ditoFragment2, Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function4, RecyclerView recyclerView, C1911500zjV c1911500zjV, int i) {
        super(1);
        this.$t = i;
        this.l3 = ditoFragment;
        this.l2 = ditoFragment2;
        this.l0 = function4;
        this.l1 = recyclerView;
        this.i4 = c1911500zjV;
    }
}
