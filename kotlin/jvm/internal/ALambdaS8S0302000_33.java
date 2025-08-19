package kotlin.jvm.internal;

import X.C1660490tCe;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.model.PhotoPreloadAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS8S0302000_33 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0302000_33 aLambdaS8S0302000_33) {
        SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
        SlidesPhotosLoader.LJII(aLambdaS8S0302000_33.i4, aLambdaS8S0302000_33.i3, (Aweme) aLambdaS8S0302000_33.l0, (Context) aLambdaS8S0302000_33.l1, (PhotoPreloadAction) aLambdaS8S0302000_33.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0302000_33 aLambdaS8S0302000_33) {
        ImageUrlStruct imageUrlStruct;
        String nickname;
        PhotoPreloadAction photoPreloadAction;
        for (int i = aLambdaS8S0302000_33.i4; i < aLambdaS8S0302000_33.i3; i++) {
            List list = (List) aLambdaS8S0302000_33.l2;
            if (list != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                Aweme aweme = (Aweme) aLambdaS8S0302000_33.l0;
                int i2 = aLambdaS8S0302000_33.i4;
                Context context = (Context) aLambdaS8S0302000_33.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload:");
                User author = aweme.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(" position:");
                sb.append(i2);
                sb.append(" uri:");
                sb.append(imageUrlStruct.uri);
                StringBuilderCache.release(sb);
                if (PhotoFirstLaunchOptAB2.LIZ().getImagePreloadMemory()) {
                    photoPreloadAction = PhotoPreloadAction.MAIN_MEMORY;
                } else {
                    photoPreloadAction = PhotoPreloadAction.DEFAULT;
                }
                if (C1660490tCe.LJIIIIZZ(imageUrlStruct)) {
                    SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
                    SlidesPhotosLoader.LJ(context, imageUrlStruct, aweme, photoPreloadAction, i);
                }
                if (C1660490tCe.LJI(imageUrlStruct) && PhotoFirstLaunchOptAB2.LIZ().getSlidesPreload()) {
                    SlidesPhotosLoader slidesPhotosLoader2 = SlidesPhotosLoader.LIZ;
                    SlidesPhotosLoader.LJI(context, imageUrlStruct, aweme, SlidesPreloadSetting.LIZ().getPreloadCover(), SlidesPreloadSetting.LIZ().getVideoPreloadSize(), photoPreloadAction, i2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0302000_33(int i, int i2, int i3, List<ImageUrlStruct> list, Aweme aweme, Context context) {
        super(0);
        this.$t = context;
        this.i4 = i;
        this.i3 = i2;
        this.l2 = i3;
        this.l0 = list;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0302000_33(int i, int i2, Aweme aweme, Context context, PhotoPreloadAction photoPreloadAction, int i3) {
        super(0);
        this.$t = i3;
        this.i4 = i;
        this.i3 = i2;
        this.l0 = aweme;
        this.l1 = context;
        this.l2 = photoPreloadAction;
    }
}
