package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ALambdaS1S0011000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0011000_38 aLambdaS1S0011000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        final int i = aLambdaS1S0011000_38.i1;
        final boolean z = aLambdaS1S0011000_38.z0;
        basic.selectControl(new Function1<BasicAlbumSelectControlDSL, Unit>() { // from class: com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils$generateAlbum$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BasicAlbumSelectControlDSL basicAlbumSelectControlDSL) {
                BasicAlbumSelectControlDSL selectControl = basicAlbumSelectControlDSL;
                Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
                selectControl.mediaSource(new ALambdaS45S0010000_38(z, 0));
                selectControl.setMinCount(0);
                selectControl.setMaxCount(Integer.valueOf(i));
                selectControl.setMaxPhotoCount(Integer.valueOf(i));
                selectControl.setMaxVideoCount(1);
                selectControl.setMinVideoDuration(1);
                selectControl.setMaxVideoDuration(900);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0011000_38 aLambdaS1S0011000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS1S0011000_38(aLambdaS1S0011000_38.z0, aLambdaS1S0011000_38.i1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S0011000_38 aLambdaS1S0011000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(new ALambdaS1S0011000_38(aLambdaS1S0011000_38.z0, aLambdaS1S0011000_38.i1, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S0011000_38 aLambdaS1S0011000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS1S0011000_38(aLambdaS1S0011000_38.z0, aLambdaS1S0011000_38.i1, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0011000_38 aLambdaS1S0011000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(AFLambdaS396S0000000_38.get$arr$(157));
        if (!aLambdaS1S0011000_38.z0) {
            selectControl.setMaxCount(1);
            selectControl.setMaxPhotoCount(1);
        } else {
            selectControl.setMaxCount(Integer.valueOf(aLambdaS1S0011000_38.i1));
            selectControl.setMaxPhotoCount(Integer.valueOf(aLambdaS1S0011000_38.i1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0011000_38(int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.z0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0011000_38(boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.z0 = z;
        this.i1 = i;
    }
}
