package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS1S0321000_24 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0321000_24 aLambdaS1S0321000_24, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        ImagesOpenAlbumUtils.LIZLLL(album, aLambdaS1S0321000_24.z4, Boolean.valueOf(aLambdaS1S0321000_24.z3), aLambdaS1S0321000_24.i5, false);
        album.feature(new ALambdaS27S0310000_24(aLambdaS1S0321000_24.z3, (boolean) aLambdaS1S0321000_24.l2, (ArrayList<String>) aLambdaS1S0321000_24.l1, (InputFunctionConfig) aLambdaS1S0321000_24.l0, (CommentColorMode) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0321000_24 aLambdaS1S0321000_24, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS1S0321000_24(aLambdaS1S0321000_24.z4, aLambdaS1S0321000_24.z3, aLambdaS1S0321000_24.i5, (ArrayList) aLambdaS1S0321000_24.l2, (InputFunctionConfig) aLambdaS1S0321000_24.l1, (CommentColorMode) aLambdaS1S0321000_24.l0, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0321000_24(boolean z, boolean z2, boolean z3, int i, ArrayList<String> arrayList, InputFunctionConfig inputFunctionConfig, CommentColorMode commentColorMode) {
        super(1);
        this.$t = commentColorMode;
        this.z4 = z;
        this.z3 = z2;
        this.i5 = z3 ? 1 : 0;
        this.l2 = i;
        this.l1 = arrayList;
        this.l0 = inputFunctionConfig;
    }
}
