package kotlin.jvm.internal;

import X.C1060390dak;
import X.C1060490dau;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnStyle;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS10S0120000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0120000_24 aLambdaS10S0120000_24, Object obj) {
        C1060390dak updateViewState = (C1060390dak) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return C1060390dak.LIZ(updateViewState, (PublishBtnStyle) aLambdaS10S0120000_24.l0, new C1060490dau(aLambdaS10S0120000_24.z1, aLambdaS10S0120000_24.z2), null, updateViewState.LIZLLL + 1, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S0120000_24 aLambdaS10S0120000_24, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS10S0120000_24(aLambdaS10S0120000_24.z2, aLambdaS10S0120000_24.z1, (CommentColorMode) aLambdaS10S0120000_24.l0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0120000_24 aLambdaS10S0120000_24, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        ImagesOpenAlbumUtils.LIZLLL(album, aLambdaS10S0120000_24.z2, Boolean.valueOf(aLambdaS10S0120000_24.z1), 1, true);
        album.feature(new ALambdaS94S0110000_24((CommentColorMode) aLambdaS10S0120000_24.l0, aLambdaS10S0120000_24.z1, 4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0120000_24(PublishBtnStyle publishBtnStyle, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishBtnStyle;
        this.z1 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0120000_24(boolean z, boolean z2, CommentColorMode commentColorMode, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.z1 = z2;
        this.l0 = commentColorMode;
    }
}
