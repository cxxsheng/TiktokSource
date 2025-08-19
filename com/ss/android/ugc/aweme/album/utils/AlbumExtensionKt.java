package com.ss.android.ugc.aweme.album.utils;

import O.O;
import X.C019A;
import X.C0QNH;
import X.C0QQO;
import X.InterfaceC672920QKx;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.CheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumOriginModeChoice;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MediaSelectPage;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.MultiMode;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class AlbumExtensionKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(141));

    public static final boolean LJII(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        return avAlbumModel.x;
    }

    public static final boolean LJIJJ(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        return avAlbumModel.y;
    }

    public static final boolean LJ(AvAlbumModel avAlbumModel) {
        if (avAlbumModel != null) {
            return C0QQO.LJIIIZ(avAlbumModel.a);
        }
        return false;
    }

    public static final boolean LJIILIIL(AvAlbumModel avAlbumModel) {
        if (avAlbumModel == null || avAlbumModel.a != 16) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        if (avAlbumModel.a == 14) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILLIIL(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        if (avAlbumModel.a == 21) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        if (!MaterialFollowupAlbumAbilityUnified.LIZ()) {
            return false;
        }
        if (avAlbumModel.a != 44 && avAlbumModel.a != 3) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(AvAlbumModel avAlbumModel) {
        if (avAlbumModel != null) {
            List<String> list = C0QNH.LIZ;
            if (C0QNH.LIZIZ(avAlbumModel.a)) {
                if (ArraysKt___ArraysKt.contains(C0QNH.LIZJ, avAlbumModel.c) && avAlbumModel.V1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJI(AvAlbumModel avAlbumModel) {
        if (avAlbumModel == null) {
            return false;
        }
        int i = avAlbumModel.a;
        if (C019A.LIZ() != 0 || !C0QQO.LIZIZ(i)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJ(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        if (avAlbumModel.g2 == AlbumItemIconMode.MODE_ICON_REPEAT.getValue()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJI(AvAlbumModel avAlbumModel) {
        if (avAlbumModel == null) {
            return false;
        }
        String str = avAlbumModel.p1;
        if ((str != null && str.length() != 0) || avAlbumModel.v1 == AlbumOriginModeChoice.CHOICE_DEFAULT.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIL(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        if (!avAlbumModel.v && !avAlbumModel.u && !avAlbumModel.r && !LIZIZ(avAlbumModel)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(AvAlbumModel avAlbumModel) {
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        MultiMode multiMode = null;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (feature = pageAlbum.getFeature()) != null) {
            multiMode = feature.getMultiMode();
        }
        if (multiMode == MultiMode.MULTI_MODE_MULTI) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(AvAlbumModel avAlbumModel) {
        ShortVideoContext shortVideoContext;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        if ((avAlbumModel.v && avAlbumModel.u) || LJFF(avAlbumModel) || LJI(avAlbumModel) || LJ(avAlbumModel) || LJIILIIL(avAlbumModel) || avAlbumModel.a == 41 || LIZIZ(avAlbumModel) || ((shortVideoContext = avAlbumModel.b) != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (feature = pageAlbum.getFeature()) != null && feature.getEnableAllTab())) {
            return true;
        }
        return false;
    }

    public static final String LJIIIZ(MyMediaModel myMediaModel) {
        Intrinsics.checkNotNullParameter(myMediaModel, "<this>");
        if (StringsKt__StringsJVMKt.startsWith$default(myMediaModel.getFileLocalUriPath(), MiPushMessage.KEY_CONTENT, false, 2, null)) {
            if (Intrinsics.areEqual(myMediaModel.getRelativePath(), "/")) {
                new StringBuilder();
                String strC = O.C((String) LIZ.getValue(), File.separator, myMediaModel.getFileName());
                Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                return strC;
            }
            new StringBuilder();
            String strC2 = O.C((String) LIZ.getValue(), File.separator, myMediaModel.getRelativePath(), myMediaModel.getFileName());
            Intrinsics.checkNotNullExpressionValue(strC2, "toString(...)");
            return strC2;
        }
        return myMediaModel.getFileLocalUriPath();
    }

    public static final String LJIIJ(MyMediaModel myMediaModel) {
        String fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        if (StringsKt__StringsJVMKt.startsWith$default(fileLocalUriPath, MiPushMessage.KEY_CONTENT, false, 2, null)) {
            if (Intrinsics.areEqual(myMediaModel.getRelativePath(), "/")) {
                new StringBuilder();
                String strC = O.C(File.separator, myMediaModel.getFileName());
                Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                return strC;
            }
            new StringBuilder();
            String strC2 = O.C(File.separator, myMediaModel.getRelativePath(), myMediaModel.getFileName());
            Intrinsics.checkNotNullExpressionValue(strC2, "toString(...)");
            return strC2;
        }
        String fileLocalUriPath2 = myMediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNull(fileLocalUriPath2);
        return fileLocalUriPath2;
    }

    public static final String LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        String path = uri.getPath();
        if (path != null && StringsKt__StringsJVMKt.startsWith$default(path, "/storage", false, 2, null)) {
            StringBuilder sb = new StringBuilder();
            int size = uri.getPathSegments().size();
            for (int i = 3; i < size; i++) {
                sb.append(File.separator);
                sb.append(uri.getPathSegments().get(i));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIZILJ(com.ss.android.ugc.aweme.album.model.AvAlbumModel r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L35
            java.util.List<java.lang.String> r0 = X.C0QNH.LIZ
            int r0 = r4.a
            boolean r0 = X.C0QNH.LIZIZ(r0)
            r2 = 1
            if (r0 == 0) goto L18
            java.lang.String r1 = r4.c
            java.lang.String[] r0 = X.C0QNH.LIZJ
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            if (r0 != 0) goto L34
        L18:
            int r1 = r4.a
            r0 = 12
            if (r1 == r0) goto L34
            r0 = 55
            if (r1 == r0) goto L34
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.b
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r0.LJIIIZ()
            if (r0 == 0) goto L36
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r0.flashMobInfo
            if (r0 == 0) goto L36
            boolean r0 = r0.isJoinMode
            if (r0 != r2) goto L36
        L34:
            r3 = 1
        L35:
            return r3
        L36:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r4.b
            if (r1 == 0) goto L45
            com.ss.ugc.aweme.ImGroupStickerStruct r0 = r1.u
            if (r0 != 0) goto L34
            if (r1 == 0) goto L45
            int r0 = r1.j
            if (r0 != r2) goto L45
            goto L34
        L45:
            boolean r0 = LIZJ(r4)
            if (r0 == 0) goto L35
            boolean r0 = LJIL(r4)
            if (r0 != 0) goto L35
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LJIIZILJ(com.ss.android.ugc.aweme.album.model.AvAlbumModel):boolean");
    }

    public static final boolean LJIJJLI(AvAlbumModel avAlbumModel) {
        AlbumRecommendModel albumRecommendModel;
        List<String> recommendKeywords;
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        AlbumRecommendModel albumRecommendModel2 = avAlbumModel.f5;
        if (albumRecommendModel2 == null || ((TextUtils.isEmpty(albumRecommendModel2.getRecommendText()) && ((albumRecommendModel = avAlbumModel.f5) == null || (recommendKeywords = albumRecommendModel.getRecommendKeywords()) == null || recommendKeywords.isEmpty())) || !AlbumAuthorityDataCenter.LIZ() || ILAReverseExp.LIZ() || ILAScanRepo.LIZLLL() < AlbumSearchConfig.LIZ().LJFF())) {
            return false;
        }
        return true;
    }

    public static final void LIZ(MyMediaModel myMediaModel, boolean z) {
        Intrinsics.checkNotNullParameter(myMediaModel, "<this>");
        if (z) {
            myMediaModel.p = MediaSelectPage.ALBUM_PAGE;
        } else {
            myMediaModel.p = null;
        }
    }

    public static final void LJJ(MediaModel mediaModel, VEUtils.VEVideoFileInfo info) {
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        Intrinsics.checkNotNullParameter(info, "info");
        mediaModel.setWidth(info.width);
        mediaModel.setHeight(info.height);
        mediaModel.setFps(info.fps);
        mediaModel.setCodec(info.codec);
    }

    public static final boolean LJIIL(AvAlbumModel avAlbumModel, InterfaceC672920QKx interfaceC672920QKx) {
        CheckBox checkBoxOrigin;
        if (avAlbumModel == null) {
            return false;
        }
        if (avAlbumModel.v1 != AlbumOriginModeChoice.CHOICE_COMPRESS.getValue() && (avAlbumModel.v1 != AlbumOriginModeChoice.CHOICE_OPTIONAL.getValue() || interfaceC672920QKx == null || (checkBoxOrigin = interfaceC672920QKx.getCheckBoxOrigin()) == null || checkBoxOrigin.isChecked())) {
            return false;
        }
        return true;
    }

    public static final String LJIIIIZZ(Context context, AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0QQO.LIZJ(Integer.valueOf(avAlbumModel.a))) {
            String string = context.getString(R.string.__res_0x7f11223a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(avAlbumModel.M)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        Integer numValueOf = Integer.valueOf(avAlbumModel.a);
        if (numValueOf != null && numValueOf.intValue() == 5) {
            String string2 = context.getString(R.string.__res_0x7f112238);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(avAlbumModel.M)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        String string3 = context.getString(R.string.__res_0x7f112239);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(avAlbumModel.M)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x021b A[Catch: all -> 0x022a, TRY_LEAVE, TryCatch #3 {all -> 0x022a, blocks: (B:22:0x0110, B:33:0x016e, B:34:0x0171, B:36:0x0175, B:48:0x01ec, B:50:0x01f0, B:52:0x01f4, B:53:0x021b, B:40:0x018f, B:43:0x01b9, B:44:0x01bc, B:47:0x01c6, B:45:0x01bd, B:31:0x0144, B:38:0x0179), top: B:83:0x0110, inners: #1, #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v60, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILJJIL(final com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r15, android.content.Context r16, final int r17, final int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LJIILJJIL(com.ss.android.ugc.aweme.mediachoose.helper.MediaModel, android.content.Context, int, int, int, int):boolean");
    }
}
