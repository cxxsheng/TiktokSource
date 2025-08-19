package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.BackFlowState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.OutShareBackFlowCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS17S1101000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1101000_13 aLambdaS17S1101000_13, Object obj) {
        String noticeText;
        String picUrl;
        BackFlowState setState = (BackFlowState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SystemContent content = ((OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1).getContent();
        String title = null;
        if (content != null) {
            noticeText = content.getNoticeText();
        } else {
            noticeText = null;
        }
        SystemContent content2 = ((OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1).getContent();
        if (content2 != null) {
            picUrl = content2.getPicUrl();
        } else {
            picUrl = null;
        }
        SystemContent content3 = ((OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1).getContent();
        if (content3 != null) {
            title = content3.getTitle();
        }
        String str = aLambdaS17S1101000_13.s0;
        Integer numValueOf = Integer.valueOf(ImResUtilKt.getColor(R.color.__res_0x7f060f4e));
        Integer numValueOf2 = Integer.valueOf(R.drawable.im_bg_notice_msg_wallpaper);
        Integer numValueOf3 = Integer.valueOf(ImResUtilKt.getColor(R.color.BGPrimary));
        Integer numValueOf4 = Integer.valueOf(ImResUtilKt.getColor(aLambdaS17S1101000_13.i2));
        Integer numValueOf5 = Integer.valueOf(ImResUtilKt.getColor(R.color.BGInput));
        OutShareBackFlowCellLogic outShareBackFlowCellLogic = (OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1;
        return new BackFlowState(noticeText, picUrl, title, str, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, outShareBackFlowCellLogic.onClickListener, outShareBackFlowCellLogic.attachListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1101000_13 aLambdaS17S1101000_13, Object obj) {
        String noticeText;
        String picUrl;
        int color;
        BackFlowState setState = (BackFlowState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SystemContent content = ((OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1).getContent();
        String title = null;
        if (content != null) {
            noticeText = content.getNoticeText();
        } else {
            noticeText = null;
        }
        SystemContent content2 = ((OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1).getContent();
        if (content2 != null) {
            picUrl = content2.getPicUrl();
        } else {
            picUrl = null;
        }
        SystemContent content3 = ((OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1).getContent();
        if (content3 != null) {
            title = content3.getTitle();
        }
        String str = aLambdaS17S1101000_13.s0;
        Integer numValueOf = Integer.valueOf(ImResUtilKt.getColor(R.color.__res_0x7f060198));
        if (TiktokSkinHelper.isNightMode()) {
            color = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF");
        } else {
            color = ImResUtilKt.getColor(R.color.__res_0x7f060040);
        }
        Integer numValueOf2 = Integer.valueOf(color);
        Integer numValueOf3 = Integer.valueOf(ImResUtilKt.getColor(aLambdaS17S1101000_13.i2));
        Integer numValueOf4 = Integer.valueOf(ImResUtilKt.getColor(R.color.__res_0x7f060056));
        OutShareBackFlowCellLogic outShareBackFlowCellLogic = (OutShareBackFlowCellLogic) aLambdaS17S1101000_13.l1;
        return new BackFlowState(noticeText, picUrl, title, str, numValueOf, 0, numValueOf2, numValueOf3, numValueOf4, outShareBackFlowCellLogic.onClickListener, outShareBackFlowCellLogic.attachListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1101000_13(OutShareBackFlowCellLogic outShareBackFlowCellLogic, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = outShareBackFlowCellLogic;
        this.s0 = str;
        this.i2 = i;
    }
}
