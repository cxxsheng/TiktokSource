package kotlin.jvm.internal;

import X.C0FQE;
import X.C1728300uy1;
import X.C1754270vdu;
import X.C1754620veT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS4S1310000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1310000_34 aLambdaS4S1310000_34, Object obj) {
        C1728300uy1 c1728300uy1;
        String str = (String) obj;
        if (str != null) {
            ((VideoParam) aLambdaS4S1310000_34.l2).getExt().put("a:pfp_send_to_new_moment_user", str);
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        String str2 = aLambdaS4S1310000_34.s0;
        VideoParam videoParam = (VideoParam) aLambdaS4S1310000_34.l2;
        ImageUploadLogParams imageUploadLogParams = (ImageUploadLogParams) aLambdaS4S1310000_34.l1;
        if (aLambdaS4S1310000_34.z4) {
            c1728300uy1 = ((ImPictureSwitchCameraActivity) aLambdaS4S1310000_34.l3).I;
        } else {
            c1728300uy1 = null;
        }
        iChatRoomServiceLIZIZ.LLIIIILZ(str2, videoParam, imageUploadLogParams, c1728300uy1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1310000_34 aLambdaS4S1310000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FQE.LIZ());
            sb.append(',');
            sb.append(C1754620veT.LJ(aLambdaS4S1310000_34.s0));
            ((VideoParam) aLambdaS4S1310000_34.l2).setExt(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:pic_for_pic", StringBuilderCache.release(sb))));
        }
        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = (ImPictureSwitchCameraActivity) aLambdaS4S1310000_34.l3;
        String str = aLambdaS4S1310000_34.s0;
        imPictureSwitchCameraActivity.d4(str, new ALambdaS4S1310000_34((VideoParam) aLambdaS4S1310000_34.l2, str, (ImageUploadLogParams) aLambdaS4S1310000_34.l1, aLambdaS4S1310000_34.z4, imPictureSwitchCameraActivity, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1310000_34(VideoParam videoParam, String str, ImageUploadLogParams imageUploadLogParams, boolean z, ImPictureSwitchCameraActivity imPictureSwitchCameraActivity, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoParam;
        this.s0 = str;
        this.l1 = imageUploadLogParams;
        this.z4 = z;
        this.l3 = imPictureSwitchCameraActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1310000_34(String str, VideoParam videoParam, ImPictureSwitchCameraActivity imPictureSwitchCameraActivity, ImageUploadLogParams imageUploadLogParams, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = videoParam;
        this.l3 = imPictureSwitchCameraActivity;
        this.l1 = imageUploadLogParams;
        this.z4 = z;
    }
}
