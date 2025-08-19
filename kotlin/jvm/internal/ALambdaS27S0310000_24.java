package kotlin.jvm.internal;

import X.C0QME;
import X.C1050390dKc;
import X.C1748690vUu;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor;
import com.ss.android.ugc.aweme.services.composer.feature.album.FeatureAlbumDSL;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS27S0310000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0310000_24 aLambdaS27S0310000_24, Object obj) {
        C1050390dKc c1050390dKc = (C1050390dKc) aLambdaS27S0310000_24.l2;
        c1050390dKc.al1((FragmentActivity) aLambdaS27S0310000_24.l0, (CommentPublishParameters) aLambdaS27S0310000_24.l1, aLambdaS27S0310000_24.z3, c1050390dKc.e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0310000_24 aLambdaS27S0310000_24, Object obj) {
        boolean z;
        AlbumColor albumColor;
        InputFunctionConfig inputFunctionConfig;
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        boolean z2 = false;
        if (aLambdaS27S0310000_24.z3 && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().isDeviceSupportLivePhoto(Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        feature.setAddLivePhotoTab(Boolean.valueOf(z));
        feature.setEnableLivePhoto(Boolean.valueOf(z));
        if (C0QME.LIZ()) {
            feature.setShowMultiSelectContainer(Boolean.valueOf(((ArrayList) aLambdaS27S0310000_24.l2).isEmpty()));
            ArrayList arrayList = (ArrayList) aLambdaS27S0310000_24.l2;
            if ((arrayList != null && C1748690vUu.LIZIZ(arrayList)) || ((inputFunctionConfig = (InputFunctionConfig) aLambdaS27S0310000_24.l1) != null && inputFunctionConfig.isMultiSelectDefault())) {
                z2 = true;
            }
            feature.setInitMultiSelect(Boolean.valueOf(z2));
        }
        if (((CommentColorMode) aLambdaS27S0310000_24.l0) == CommentColorMode.MODE_DARK) {
            albumColor = AlbumColor.BLACK;
        } else {
            albumColor = AlbumColor.WHITE;
        }
        feature.setAlbumColor(albumColor);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0310000_24(C1050390dKc c1050390dKc, FragmentActivity fragmentActivity, CommentPublishParameters commentPublishParameters, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1050390dKc;
        this.l0 = fragmentActivity;
        this.l1 = commentPublishParameters;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S0310000_24(boolean z, boolean z2, ArrayList<String> arrayList, InputFunctionConfig inputFunctionConfig, CommentColorMode commentColorMode) {
        super(1);
        this.$t = commentColorMode;
        this.z3 = z;
        this.l2 = z2;
        this.l1 = arrayList;
        this.l0 = inputFunctionConfig;
    }
}
