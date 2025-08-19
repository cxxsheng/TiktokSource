package kotlin.jvm.internal;

import X.C2348651Gpw;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.home.event.ECIsvComponentPredownloadEvent;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS31S1100100_51 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S1100100_51 aLambdaS31S1100100_51, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ISVDownloadManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preDownload failed, url: ");
        sb.append(aLambdaS31S1100100_51.s0);
        sb.append(", timeCost: ");
        sb.append(System.currentTimeMillis() - aLambdaS31S1100100_51.j2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ((ECIsvComponentPredownloadEvent) aLambdaS31S1100100_51.l1).setSuccess(Boolean.FALSE);
        ECIsvComponentPredownloadEvent eCIsvComponentPredownloadEvent = (ECIsvComponentPredownloadEvent) aLambdaS31S1100100_51.l1;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        eCIsvComponentPredownloadEvent.setErrorMsg(message);
        ((ECIsvComponentPredownloadEvent) aLambdaS31S1100100_51.l1).setTimeCost(Long.valueOf(System.currentTimeMillis() - aLambdaS31S1100100_51.j2));
        ((ECIsvComponentPredownloadEvent) aLambdaS31S1100100_51.l1).post(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S1100100_51 aLambdaS31S1100100_51, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((DanmuEmojiEditDialog) aLambdaS31S1100100_51.l1).danmuEmojiMob.LJ = Long.valueOf(System.currentTimeMillis() - aLambdaS31S1100100_51.j2);
        if (zBooleanValue) {
            ((DanmuEmojiEditDialog) aLambdaS31S1100100_51.l1).isSendingEmoji = true;
            DanmuEmojiUtil.LJIIL("sendDanmuEmoji, isSendingEmoji = true");
            ((DanmuEmojiEditDialog) aLambdaS31S1100100_51.l1).sendDanmuEmoji(aLambdaS31S1100100_51.s0);
            ((DanmuEmojiEditDialog) aLambdaS31S1100100_51.l1).dismissAllowingStateLoss();
        } else {
            DuxToast.showText(((DanmuEmojiEditDialog) aLambdaS31S1100100_51.l1).context(), CommonExtKt.LJIIJJI(R.string.__res_0x7f110466));
            DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS31S1100100_51.l1;
            C2348651Gpw c2348651Gpw = danmuEmojiEditDialog.danmuEmojiMob;
            c2348651Gpw.LIZIZ = 0;
            c2348651Gpw.LIZJ = "valid_content";
            danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1100100_51(String str, long j, ECIsvComponentPredownloadEvent eCIsvComponentPredownloadEvent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = eCIsvComponentPredownloadEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1100100_51(DanmuEmojiEditDialog danmuEmojiEditDialog, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = danmuEmojiEditDialog;
        this.j2 = j;
        this.s0 = str;
    }
}
