package kotlin.jvm.internal;

import X.C0FQE;
import X.C1728300uy1;
import X.C1741500vJJ;
import X.C1741820vJp;
import X.C1754270vdu;
import X.C1754620veT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiResponse;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS15S1210000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1210000_34 aLambdaS15S1210000_34, Object obj) {
        C1741820vJp result = (C1741820vJp) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((C1741500vJJ) aLambdaS15S1210000_34.l2).LIZIZ("self_collect_emoji", null, result.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rxCollectEmoji result = ");
        sb.append(result.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        SelfEmojiDataOperationHelper.LIZIZ(result, aLambdaS15S1210000_34.s0, aLambdaS15S1210000_34.z3, (Map) aLambdaS15S1210000_34.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S1210000_34 aLambdaS15S1210000_34, Object obj) {
        C1728300uy1 c1728300uy1;
        String str = (String) obj;
        if (str != null) {
            ((PhotoParam) aLambdaS15S1210000_34.l1).setExt("a:pfp_send_to_new_moment_user", str);
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        String str2 = aLambdaS15S1210000_34.s0;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf((PhotoParam) aLambdaS15S1210000_34.l1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aLambdaS15S1210000_34.z3) {
            c1728300uy1 = ((ImPictureSwitchCameraActivity) aLambdaS15S1210000_34.l2).I;
        } else {
            c1728300uy1 = null;
        }
        iChatRoomServiceLIZIZ.LLIIII(str2, listListOf, jCurrentTimeMillis, c1728300uy1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S1210000_34 aLambdaS15S1210000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FQE.LIZ());
            sb.append(',');
            sb.append(C1754620veT.LJ(aLambdaS15S1210000_34.s0));
            ((PhotoParam) aLambdaS15S1210000_34.l1).setExt("a:pic_for_pic", StringBuilderCache.release(sb));
        }
        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = (ImPictureSwitchCameraActivity) aLambdaS15S1210000_34.l2;
        String str = aLambdaS15S1210000_34.s0;
        imPictureSwitchCameraActivity.d4(str, new ALambdaS15S1210000_34((PhotoParam) aLambdaS15S1210000_34.l1, str, aLambdaS15S1210000_34.z3, imPictureSwitchCameraActivity, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1210000_34 aLambdaS15S1210000_34, Object obj) {
        EmojiResponse emojiResponse;
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        C1741820vJp c1741820vJp = new C1741820vJp();
        c1741820vJp.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        c1741820vJp.LIZ = false;
        ArrayList arrayList = new ArrayList();
        if (error instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) error;
            c1741820vJp.LIZJ = apiServerException.getErrorMsg();
            c1741820vJp.LIZLLL = apiServerException.getErrorCode();
            Object rawResponse = apiServerException.getRawResponse();
            boolean z = rawResponse instanceof EmojiResponse;
            List<Emoji> listLJJLIIIJLJLI = null;
            if (z && (emojiResponse = (EmojiResponse) rawResponse) != null) {
                listLJJLIIIJLJLI = emojiResponse.LJJLIIIJLJLI();
            }
            if (apiServerException.getErrorCode() == 7280 && z && listLJJLIIIJLJLI != null && (!listLJJLIIIJLJLI.isEmpty())) {
                Emoji emoji = ((EmojiResponse) rawResponse).LJJLIIIJLJLI().get(0);
                Intrinsics.checkNotNull(emoji);
                arrayList.add(emoji);
                c1741820vJp.LIZ = true;
                c1741820vJp.LIZJ = "";
                c1741820vJp.LIZLLL = 0;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rxCollectEmoji addedEmojiList.size = ");
        sb.append(arrayList.size());
        sb.append(", error=");
        sb.append(error.getMessage());
        IMLog.i(StringBuilderCache.release(sb));
        SelfEmojiDataRepository.a.LIZ(6, c1741820vJp.LIZJ, arrayList, c1741820vJp.LIZ);
        SelfEmojiDataOperationHelper.LIZIZ(c1741820vJp, aLambdaS15S1210000_34.s0, aLambdaS15S1210000_34.z3, (Map) aLambdaS15S1210000_34.l1);
        ((C1741500vJJ) aLambdaS15S1210000_34.l2).LIZIZ("self_collect_emoji", error.getMessage(), c1741820vJp.LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1210000_34(String str, String str2, boolean z, Map<String, String> map, C1741500vJJ c1741500vJJ) {
        super(1);
        this.$t = c1741500vJJ;
        this.s0 = str;
        this.z3 = str2;
        this.l1 = z;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1210000_34(C1741500vJJ c1741500vJJ, C1741500vJJ c1741500vJJ2, String str, boolean z, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = c1741500vJJ;
        this.s0 = c1741500vJJ2;
        this.z3 = str;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1210000_34(PhotoParam photoParam, String str, boolean z, ImPictureSwitchCameraActivity imPictureSwitchCameraActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = photoParam;
        this.s0 = str;
        this.z3 = z;
        this.l2 = imPictureSwitchCameraActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1210000_34(String str, PhotoParam photoParam, ImPictureSwitchCameraActivity imPictureSwitchCameraActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = photoParam;
        this.l2 = imPictureSwitchCameraActivity;
        this.z3 = z;
    }
}
