package com.ss.android.ugc.aweme.comment.keyboard.utils;

import X.InterfaceC1061360dcJ;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentCameraParam;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes18.dex */
public final class ImagesOpenAlbumUtils$getBizData$1 extends Lambda implements Function1<BizDataDsl, Unit> {
    public final /* synthetic */ String $albumShootWay;
    public final /* synthetic */ InterfaceC1061360dcJ $cmtContext;
    public final /* synthetic */ String $cmtTipsName;
    public final /* synthetic */ InputFunctionConfig $inputConfig;
    public final /* synthetic */ boolean $livePhotoEnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesOpenAlbumUtils$getBizData$1(String str, String str2, InterfaceC1061360dcJ interfaceC1061360dcJ, boolean z, InputFunctionConfig inputFunctionConfig) {
        super(1);
        this.$albumShootWay = str;
        this.$cmtTipsName = str2;
        this.$cmtContext = interfaceC1061360dcJ;
        this.$livePhotoEnable = z;
        this.$inputConfig = inputFunctionConfig;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BizDataDsl bizDataDsl) {
        boolean z;
        String str;
        User userLIZIZ;
        String uid;
        BizDataDsl bizData = bizDataDsl;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(this.$albumShootWay);
        bizData.setEnterFrom("comment_image_upload");
        Pair[] pairArr = new Pair[1];
        PassDataType passDataType = PassDataType.COMMENT_CAMERA;
        CommentCameraParam commentCameraParam = new CommentCameraParam();
        String str2 = this.$cmtTipsName;
        InterfaceC1061360dcJ interfaceC1061360dcJ = this.$cmtContext;
        boolean z2 = this.$livePhotoEnable;
        InputFunctionConfig inputFunctionConfig = this.$inputConfig;
        commentCameraParam.setCmtTipsName(str2);
        commentCameraParam.setEnterFrom(interfaceC1061360dcJ.getEventType());
        commentCameraParam.setLivePhotoEnable(Boolean.valueOf(z2));
        if (inputFunctionConfig != null && !inputFunctionConfig.getEnableAlbumCamera()) {
            z = true;
        } else {
            z = false;
        }
        commentCameraParam.setEnableAlbumCamera(true ^ z);
        pairArr[0] = TuplesKt.to(passDataType, commentCameraParam);
        bizData.setComposerPassData(MapsKt__MapsKt.mutableMapOf(pairArr));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        InterfaceC1061360dcJ interfaceC1061360dcJ2 = this.$cmtContext;
        CommentRoot<?> commentRootLJIIJJI = interfaceC1061360dcJ2.LJIIJJI();
        String str3 = "";
        if (commentRootLJIIJJI == null || (str = commentRootLJIIJJI.LIZ) == null) {
            str = "";
        }
        linkedHashMap2.put("group_id", str);
        CommentRoot<?> commentRootLJIIJJI2 = interfaceC1061360dcJ2.LJIIJJI();
        if (commentRootLJIIJJI2 != null && (userLIZIZ = commentRootLJIIJJI2.LIZIZ()) != null && (uid = userLIZIZ.getUid()) != null) {
            str3 = uid;
        }
        linkedHashMap2.put("author_id", str3);
        linkedHashMap2.put("enter_method", "cmt_pic_button_click");
        linkedHashMap.put("permission_toast_show", linkedHashMap2);
        linkedHashMap.put("permission_toast_click", linkedHashMap2);
        bizData.setComposerMob(linkedHashMap);
        return Unit.INSTANCE;
    }
}
