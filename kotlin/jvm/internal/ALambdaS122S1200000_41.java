package kotlin.jvm.internal;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.customer_box.CSBBoxManager;
import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS122S1200000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS122S1200000_41 aLambdaS122S1200000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CSBBoxManager) aLambdaS122S1200000_41.l2).n3((CSBConversationModel) aLambdaS122S1200000_41.l1);
        } else {
            InterfaceC20413314nQ cSBBoxBridge = ((CSBBoxManager) aLambdaS122S1200000_41.l2).getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deleteCSBConversation db failed ");
                sb.append(aLambdaS122S1200000_41.s0);
                C20405914mE.LIZIZ(cSBBoxBridge, StringBuilderCache.release(sb), null, 6);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS122S1200000_41 aLambdaS122S1200000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).e.size() > 0) {
                ((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).e.remove(aLambdaS122S1200000_41.s0);
                ((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).f.add(aLambdaS122S1200000_41.s0);
                if (((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).e.size() <= 0) {
                    RestoreDeletedConvListHandler restoreDeletedConvListHandler = (RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2;
                    Function1<? super Boolean, Unit> function1 = restoreDeletedConvListHandler.h;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    } else {
                        restoreDeletedConvListHandler.n3(CollectionsKt___CollectionsKt.toList(restoreDeletedConvListHandler.f));
                    }
                }
            }
        } else if (!((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).e.isEmpty()) {
            RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = (RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2;
            String str = RestoreDeletedConvListHandler.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("恢复失败_final_cid=");
            sb.append(aLambdaS122S1200000_41.s0);
            sb.append("_cursor=");
            sb.append(((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).g);
            restoreDeletedConvListHandler2.logi(str, StringBuilderCache.release(sb));
            RestoreDeletedConvListHandler restoreDeletedConvListHandler3 = (RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2;
            Function1<? super Boolean, Unit> function12 = restoreDeletedConvListHandler3.h;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            } else {
                restoreDeletedConvListHandler3.m3(((RequestItem) aLambdaS122S1200000_41.l1).e);
            }
            ((RestoreDeletedConvListHandler) aLambdaS122S1200000_41.l2).e.clear();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S1200000_41(RestoreDeletedConvListHandler restoreDeletedConvListHandler, String str, RequestItem requestItem, int i) {
        super(1);
        this.$t = i;
        this.l2 = restoreDeletedConvListHandler;
        this.s0 = str;
        this.l1 = requestItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S1200000_41(CSBBoxManager cSBBoxManager, CSBConversationModel cSBConversationModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = cSBBoxManager;
        this.l1 = cSBConversationModel;
        this.s0 = str;
    }
}
