package kotlin.jvm.internal;

import X.C19332810dX;
import X.C194761111o;
import X.C194777112e;
import com.ss.android.ugc.aweme.profile.model.StripeStatusState;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlMediaSourceDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.BasicCameraMediaTypeDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorMusicDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorFeatureDSL;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootConfig;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS45S0010000_38 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0010000_38(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        C19332810dX setState = (C19332810dX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C19332810dX.LIZ(setState, null, aLambdaS45S0010000_38.z0, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.valueOf(aLambdaS45S0010000_38.z0));
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, null, 0L, false, true, aLambdaS45S0010000_38.z0, true, false, false, false, null, null, 1927);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.valueOf(!aLambdaS45S0010000_38.z0));
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        Boolean bool = Boolean.TRUE;
        mediaType.setPhoto(bool);
        mediaType.setVideo(Boolean.valueOf(!aLambdaS45S0010000_38.z0));
        mediaType.setAlbum(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        StripeStatusState setState = (StripeStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.publishTipsMoveUp, aLambdaS45S0010000_38.z0, setState.tipsData, setState.isPostEmpty);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        StripeStatusState setState = (StripeStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.publishTipsMoveUp, setState.cardServiceReady, setState.tipsData, Boolean.valueOf(aLambdaS45S0010000_38.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        StripeStatusState setState = (StripeStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(Boolean.valueOf(aLambdaS45S0010000_38.z0), setState.cardServiceReady, setState.tipsData, setState.isPostEmpty);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        EnableMode enableMode;
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        if (aLambdaS45S0010000_38.z0) {
            Lazy lazy = IMShootConfig.LIZ;
            enableMode = (EnableMode) IMShootConfig.LIZJ.getValue();
        } else {
            enableMode = EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        music.setEnable(enableMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        C194761111o setPayloadState = (C194761111o) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return C194761111o.LJIIIZ(setPayloadState, false, 0, 0L, false, 0, 0, aLambdaS45S0010000_38.z0, 0, null, null, 0, null, false, false, 0, null, 0, 0, null, null, null, 8388351);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS45S0010000_38 aLambdaS45S0010000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.unifyTrimCrop(AFLambdaS396S0000000_38.get$arr$(759));
        feature.sticker(AFLambdaS396S0000000_38.get$arr$(762));
        feature.thumbs(AFLambdaS396S0000000_38.get$arr$(763));
        feature.aiText(AFLambdaS396S0000000_38.get$arr$(764));
        feature.autoPlay(AFLambdaS396S0000000_38.get$arr$(765));
        feature.toolbar(AFLambdaS396S0000000_38.get$arr$(766));
        if (aLambdaS45S0010000_38.z0) {
            feature.titleBar(AFLambdaS396S0000000_38.get$arr$(767));
        }
        feature.setLivePhotoInitVolume(Float.valueOf(1.0f));
        return Unit.INSTANCE;
    }
}
