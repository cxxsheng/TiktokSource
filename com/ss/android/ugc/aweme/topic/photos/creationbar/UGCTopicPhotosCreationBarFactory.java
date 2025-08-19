package com.ss.android.ugc.aweme.topic.photos.creationbar;

import X.C1068860doP;
import X.C1071720dt1;
import X.InterfaceC1071710dt0;
import android.net.Uri;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.creation.IPhotosCreationBarFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageInsCreationInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class UGCTopicPhotosCreationBarFactory implements IPhotosCreationBarFactory {
    public static volatile UGCTopicPhotosCreationBarFactory LIZIZ;

    public static UGCTopicPhotosCreationBarFactory LIZJ() {
        if (LIZIZ == null) {
            synchronized (UGCTopicPhotosCreationBarFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UGCTopicPhotosCreationBarFactory();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0dt1] */
    @Override // com.bytedance.ies.ugc.aweme.photos.creation.IPhotosCreationBarFactory
    public final C1071720dt1 LIZIZ() {
        return new InterfaceC1071710dt0() { // from class: X.0dt1
            public ImageInsCreationInfo LIZ;
            public Aweme LIZIZ;

            @Override // X.InterfaceC1071710dt0
            public final void onUnbind() {
                this.LIZ = null;
                this.LIZIZ = null;
            }

            @Override // X.InterfaceC1071710dt0
            public final String LIZIZ() {
                String str;
                ImageInsCreationInfo imageInsCreationInfo = this.LIZ;
                if (imageInsCreationInfo != null && (str = imageInsCreationInfo.schema) != null) {
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNull(uri);
                    Map<String, String> mapLJIIJJI = CommonUtilsKt.LJIIJJI(uri);
                    C1350040l7v c1350040l7v = C1350040l7v.LIZ;
                    InterfaceC1075770dzY.LIZ.getClass();
                    C1075790dza c1075790dzaLIZIZ = C1075800dzb.LIZIZ(mapLJIIJJI);
                    Aweme aweme = this.LIZIZ;
                    c1350040l7v.getClass();
                    C1350040l7v.LIZ(c1075790dzaLIZIZ, aweme);
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.clearQuery();
                    Intrinsics.checkNotNull(builderBuildUpon);
                    CommonUtilsKt.LIZLLL(builderBuildUpon, mapLJIIJJI);
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return null;
            }

            @Override // X.InterfaceC1071710dt0
            public final void LIZ(C1071700dsz args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.LIZ = args.LIZ;
                this.LIZIZ = args.LIZJ;
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.creation.IPhotosCreationBarFactory
    public final boolean LIZ(ImageInsCreationInfo creationInfo, C1068860doP pageData) {
        Uri uri;
        Intrinsics.checkNotNullParameter(creationInfo, "creationInfo");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        String str = creationInfo.schema;
        if (str == null || (uri = Uri.parse(str)) == null || !Intrinsics.areEqual(uri.getAuthority(), "search") || !Intrinsics.areEqual(uri.getQueryParameter("search_from"), "graphic_detail_guide_challenge")) {
            return false;
        }
        return true;
    }
}
