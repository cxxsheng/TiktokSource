package com.ss.android.ugc.aweme.im.abtest;

import X.C1745220vPJ;
import X.C1746640vRb;
import X.C1900090zR6;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ab_media_message_failure_opt")
/* loaded from: classes29.dex */
public final class ABMediaMessageFailureOpt {
    public static final ABMediaMessageFailureOpt LIZ = new ABMediaMessageFailureOpt();

    @Group(isDefault = true, value = "默认配置")
    public static final C1745220vPJ LIZIZ = new C1745220vPJ(false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(136));

    public static C1745220vPJ LIZJ() {
        return (C1745220vPJ) LIZJ.getValue();
    }

    public static C1746640vRb LIZLLL(String errorCode) {
        Object next;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Iterator<T> it = LIZJ().LJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1746640vRb) next).LIZ(), errorCode)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1746640vRb) next;
    }

    public static boolean LJ(Message resendMessage) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(resendMessage, "resendMessage");
        int msgType = resendMessage.getMsgType();
        if (msgType != 27) {
            if (msgType == 30) {
                zLIZ = LIZIZ((StoryVideoContent) CommonExtKt.LJJJZ(resendMessage, StoryVideoContent.class, true), resendMessage);
            } else {
                return false;
            }
        } else {
            zLIZ = LIZ(resendMessage, (StoryPictureContent) CommonExtKt.LJJJZ(resendMessage, StoryPictureContent.class, true));
        }
        if (!zLIZ) {
            Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
            if (activityLIZIZ != null) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activityLIZIZ);
                duxAlertDialogBuilder.message("资源已失效");
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "我知道了", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.show();
            }
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(StoryVideoContent storyVideoContent, Message message) {
        if (LIZJ().LJ() && message != null && storyVideoContent != null) {
            String localVideoPath = StoryVideoContent.Companion.getLocalVideoPath(storyVideoContent, message);
            String originFileLocalUri = storyVideoContent.getOriginFileLocalUri();
            boolean zLIZ = C1900090zR6.LIZ(localVideoPath);
            boolean zLIZ2 = C1900090zR6.LIZ(originFileLocalUri);
            IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkVideoResendValid localPath: ");
            sb.append(localVideoPath);
            sb.append(' ');
            sb.append(zLIZ);
            sb.append(", originUri ");
            sb.append(originFileLocalUri);
            sb.append(' ');
            sb.append(zLIZ2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!zLIZ && !zLIZ2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZ(Message message, StoryPictureContent storyPictureContent) {
        boolean z;
        String str;
        if (LIZJ().LJ() && message != null && storyPictureContent != null) {
            if (storyPictureContent.getType() == 2704) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (storyPictureContent.getUrl() != null && storyPictureContent.getLivePhotoVideo() != null) {
                    IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "checkPhotoResendValid live photo already uploaded", null);
                } else {
                    String compressPath = storyPictureContent.getCompressPath(message);
                    String picturePath = storyPictureContent.getPicturePath(message);
                    String str2 = message.getLocalExt().get("live_photo_local_video_path");
                    boolean zLIZ = C1900090zR6.LIZ(compressPath);
                    boolean zLIZ2 = C1900090zR6.LIZ(picturePath);
                    boolean zLIZ3 = C1900090zR6.LIZ(str2);
                    IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkPhotoResendValid live photo compressPath: ");
                    sb.append(compressPath);
                    sb.append(' ');
                    sb.append(zLIZ);
                    sb.append(", localPath ");
                    sb.append(picturePath);
                    sb.append(' ');
                    sb.append(zLIZ2);
                    sb.append(", videoPath ");
                    sb.append(str2);
                    sb.append(' ');
                    sb.append(zLIZ3);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if ((zLIZ || zLIZ2) && zLIZ3) {
                        return true;
                    }
                    return false;
                }
            } else {
                String compressPath2 = storyPictureContent.getCompressPath(message);
                String picturePath2 = storyPictureContent.getPicturePath(message);
                Map<String, String> localExt = message.getLocalExt();
                if (localExt != null) {
                    str = localExt.get("l:media_file_origin_uri");
                } else {
                    str = null;
                }
                boolean zLIZ4 = C1900090zR6.LIZ(compressPath2);
                boolean zLIZ5 = C1900090zR6.LIZ(picturePath2);
                boolean zLIZ6 = C1900090zR6.LIZ(str);
                IMModuleTag iMModuleTag2 = IMModuleTag.NEW_IM_MEDIA_SEND;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkPhotoResendValid compressPath: ");
                sb2.append(compressPath2);
                sb2.append(' ');
                sb2.append(zLIZ4);
                sb2.append(", localPath ");
                sb2.append(picturePath2);
                sb2.append(' ');
                sb2.append(zLIZ5);
                sb2.append(", originUri ");
                sb2.append(str);
                sb2.append(' ');
                sb2.append(zLIZ6);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (zLIZ4 || zLIZ5 || zLIZ6) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
