package kotlin.jvm.internal;

import android.os.SystemClock;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImEnterGroupApplySetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupApplyEnterBlock;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class ALambdaS32S0300100_13 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0300100_13 aLambdaS32S0300100_13) {
        List<ConversationApplyInfo> list;
        ALambdaS538S0200000_13 aLambdaS538S0200000_13 = new ALambdaS538S0200000_13((EnterGroupReviewModel) aLambdaS32S0300100_13.l2, (ConversationAuditListResult) aLambdaS32S0300100_13.l1, 44);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        long j = aLambdaS32S0300100_13.j3;
        long j2 = jElapsedRealtime2 - j;
        ConversationAuditListResult conversationAuditListResult = (ConversationAuditListResult) aLambdaS32S0300100_13.l1;
        if (conversationAuditListResult != null) {
            list = conversationAuditListResult.LIZIZ;
        } else {
            list = null;
        }
        EnterGroupReviewModel.Companion.LIZ(list, new ALambdaS0S0400300_13(aLambdaS538S0200000_13, jElapsedRealtime, j, (EnterGroupReviewModel) aLambdaS32S0300100_13.l2, (IMError) aLambdaS32S0300100_13.l0, j2, conversationAuditListResult, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0300100_13 aLambdaS32S0300100_13) throws JSONException {
        List<ConversationApplyInfo> list;
        int size;
        String strRelease;
        ConversationAuditListResult conversationAuditListResult = (ConversationAuditListResult) aLambdaS32S0300100_13.l1;
        if (conversationAuditListResult != null && (list = conversationAuditListResult.LIZIZ) != null && (size = list.size()) > 0) {
            DuxTextView duxTextViewLJJIL = ((GroupApplyEnterBlock) aLambdaS32S0300100_13.l2).LJJIL();
            if (duxTextViewLJJIL != null) {
                duxTextViewLJJIL.setVisibility(0);
            }
            DuxTextView duxTextViewLJJIL2 = ((GroupApplyEnterBlock) aLambdaS32S0300100_13.l2).LJJIL();
            if (duxTextViewLJJIL2 != null) {
                Lazy lazy = ImEnterGroupApplySetting.LIZIZ;
                if (size > ((ImEnterGroupApplySetting.Config) lazy.getValue()).getMultipleChoiceCount()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((ImEnterGroupApplySetting.Config) lazy.getValue()).getMultipleChoiceCount());
                    sb.append("+ 条");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(size);
                    sb2.append(" 条");
                    strRelease = StringBuilderCache.release(sb2);
                }
                duxTextViewLJJIL2.setText(strRelease);
            }
        } else {
            DuxTextView duxTextViewLJJIL3 = ((GroupApplyEnterBlock) aLambdaS32S0300100_13.l2).LJJIL();
            if (duxTextViewLJJIL3 != null) {
                duxTextViewLJJIL3.setVisibility(8);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS32S0300100_13.j3;
        GroupApplyEnterBlock.LJJJ((GroupApplyEnterBlock) aLambdaS32S0300100_13.l2, true, (IMError) aLambdaS32S0300100_13.l0, jElapsedRealtime, jElapsedRealtime, (ConversationAuditListResult) aLambdaS32S0300100_13.l1, 16);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0300100_13 aLambdaS32S0300100_13) {
        Boolean boolValueOf;
        int size;
        Long lValueOf;
        List<ConversationApplyInfo> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchNewestEnterGroupReviewDataSuccess hasMoreData=");
        ConversationAuditListResult conversationAuditListResult = (ConversationAuditListResult) aLambdaS32S0300100_13.l1;
        List<ConversationApplyInfo> list2 = null;
        if (conversationAuditListResult != null) {
            boolValueOf = Boolean.valueOf(conversationAuditListResult.LIZJ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" count=");
        ConversationAuditListResult conversationAuditListResult2 = (ConversationAuditListResult) aLambdaS32S0300100_13.l1;
        if (conversationAuditListResult2 != null && (list = conversationAuditListResult2.LIZIZ) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append(", nextCursor:");
        ConversationAuditListResult conversationAuditListResult3 = (ConversationAuditListResult) aLambdaS32S0300100_13.l1;
        if (conversationAuditListResult3 != null) {
            lValueOf = Long.valueOf(conversationAuditListResult3.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        ALambdaS538S0200000_13 aLambdaS538S0200000_13 = new ALambdaS538S0200000_13((EnterGroupReviewModel) aLambdaS32S0300100_13.l2, (ConversationAuditListResult) aLambdaS32S0300100_13.l1, 43);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS32S0300100_13.j3;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        ConversationAuditListResult conversationAuditListResult4 = (ConversationAuditListResult) aLambdaS32S0300100_13.l1;
        if (conversationAuditListResult4 != null) {
            list2 = conversationAuditListResult4.LIZIZ;
        }
        EnterGroupReviewModel.Companion.LIZ(list2, new ALambdaS0S0400300_13(aLambdaS538S0200000_13, jElapsedRealtime2, aLambdaS32S0300100_13.j3, (EnterGroupReviewModel) aLambdaS32S0300100_13.l2, (IMError) aLambdaS32S0300100_13.l0, jElapsedRealtime, conversationAuditListResult4, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0300100_13(ConversationAuditListResult conversationAuditListResult, GroupApplyEnterBlock groupApplyEnterBlock, long j, IMError iMError, int i) {
        super(0);
        this.$t = i;
        this.l1 = conversationAuditListResult;
        this.l2 = groupApplyEnterBlock;
        this.j3 = j;
        this.l0 = iMError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0300100_13(ConversationAuditListResult conversationAuditListResult, long j, EnterGroupReviewModel enterGroupReviewModel, IMError iMError, int i) {
        super(0);
        this.$t = i;
        this.l1 = conversationAuditListResult;
        this.j3 = j;
        this.l2 = enterGroupReviewModel;
        this.l0 = iMError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0300100_13(long j, ConversationAuditListResult conversationAuditListResult, EnterGroupReviewModel enterGroupReviewModel, IMError iMError, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l1 = conversationAuditListResult;
        this.l2 = enterGroupReviewModel;
        this.l0 = iMError;
    }
}
