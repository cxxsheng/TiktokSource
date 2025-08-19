package com.bytedance.im.core.report;

import X.InterfaceC1753900vdJ;
import X.InterfaceC20414614nd;
import android.os.SystemClock;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.IAspectWrapper$FilterMsgParam$Builder$build$1;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS43S1400000_34;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AspectWrapper extends MultiInstanceBaseObject implements IAspectWrapper {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectWrapper(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final String z0(String str) {
        InterfaceC20414614nd interfaceC20414614nd = getConversationListModel().f;
        if (interfaceC20414614nd == null) {
            return "";
        }
        return (String) h3("convertHintKey", "GetUserMsgHandlerV2.saveHintInfo", new ALambdaS217S1100000_41(interfaceC20414614nd, str, 7));
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final void K0(IAspectWrapper$FilterMsgParam$Builder$build$1 param) {
        Message message;
        Intrinsics.checkNotNullParameter(param, "param");
        Conversation conversation = param.LIZ;
        List<InterfaceC1753900vdJ> list = getConversationListModel().d;
        if (list == null || (message = param.LIZIZ) == null) {
            return;
        }
        Map<String, String> map = param.LIZJ;
        String str = param.LIZLLL;
        h3("filterMsg", str, new ALambdaS43S1400000_34((List) list, (List<InterfaceC1753900vdJ>) message, (Message) conversation, (Conversation) map, (Map<String, String>) str, (String) 0));
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final void LLLLLLLLLL(Conversation conv, String from) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        Intrinsics.checkNotNullParameter(from, "from");
        h3("interceptBuildLocalConversation", from, new ALambdaS566S0200000_41(this, conv, 48));
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final void LLLZIIL(Message message, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IExtendMsgHandler extendMsgHandler = getBridge().getExtendMsgHandler();
        if (extendMsgHandler == null) {
            return;
        }
        h3("hackContent", from, new ALambdaS566S0200000_41(extendMsgHandler, message, 47));
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final void e(MessageBody messageBody, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IExtendMsgHandler extendMsgHandler = getBridge().getExtendMsgHandler();
        if (extendMsgHandler == null) {
            return;
        }
        h3("onNewMsgNotify", from, new ALambdaS566S0200000_41(extendMsgHandler, messageBody, 50));
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final void I1(Message msg, Map filterLocalExt) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
        List<InterfaceC1753900vdJ> list = getConversationListModel().e;
        if (list != null && !list.isEmpty()) {
            h3("filterStrangerMsg", "GetRecentStrangerHandler.filterConvLocalExtFromMsg", new ALambdaS99S1300000_34((List) list, (List<InterfaceC1753900vdJ>) msg, (Message) filterLocalExt, (Map<String, String>) "GetRecentStrangerHandler.filterConvLocalExtFromMsg", (String) 0));
        }
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final boolean LJJLIIIJJI(Conversation conversation, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IUnReadGroupOwnerMsgConFilter groupOwnerUnReadMsgFilter = getIMClient().getGroupOwnerUnReadMsgFilter();
        if (groupOwnerUnReadMsgFilter == null) {
            return true;
        }
        return ((Boolean) h3("filterUnreadGroupOwnerMsgConv", from, new ALambdaS566S0200000_41(groupOwnerUnReadMsgFilter, conversation, 46))).booleanValue();
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final boolean f2(Message message, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return ((Boolean) h3("needCalculate", from, new ALambdaS566S0200000_41(getIMClient().getSortOrderCalculator(), message, 49))).booleanValue();
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final long l(Conversation conversation, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return ((Number) h3("calculateSortOrder", from, new ALambdaS566S0200000_41(getIMClient().getSortOrderCalculator(), conversation, 44))).longValue();
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final boolean w2(Message msg, String from) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(from, "from");
        IMessageFilter hintMessageFilter = getIMClient().getHintMessageFilter();
        Intrinsics.checkNotNullExpressionValue(hintMessageFilter, "getHintMessageFilter(...)");
        return ((Boolean) h3("filterHintMsg", from, new ALambdaS566S0200000_41(hintMessageFilter, msg, 45))).booleanValue();
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final MessageBody b0(MessageBody messageBody, int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IExtendMsgHandler extendMsgHandler = getBridge().getExtendMsgHandler();
        if (extendMsgHandler == null) {
            return messageBody;
        }
        return (MessageBody) h3("hackMessage", from, new ALambdaS129S0201000_41(extendMsgHandler, messageBody, i, 5));
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final int LLLLLLL(Message msg, MessageBody messageBody, String from) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(from, "from");
        IExtendMsgHandler extendMsgHandler = getBridge().getExtendMsgHandler();
        if (extendMsgHandler == null) {
            return msg.getSvrStatus();
        }
        return ((Number) h3("genMsgSvrStatus", from, new ALambdaS315S0300000_41(extendMsgHandler, msg, messageBody, 7))).intValue();
    }

    public final <T> T h3(final String str, final String str2, Function0<? extends T> function0) {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (!ABSettingsManager.LIZ(context, "im_sdk_aspect_cost_monitor", true, false)) {
            return function0.invoke();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        final long millis = TimeUnit.SECONDS.toMillis(30L);
        Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.report.AspectWrapper$postTimeoutCheck$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AspectWrapper aspectWrapper = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aspect process timeout name=");
                sb.append(str);
                sb.append(" from=");
                sb.append(str2);
                aspectWrapper.loge("AspectWrapper", StringBuilderCache.release(sb));
                this.a.g3(millis, str, str2, true);
            }
        };
        TransmitHandler transmitHandler = getExecutorFactory().a;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(runnable, millis);
        }
        T tInvoke = function0.invoke();
        TransmitHandler transmitHandler2 = getExecutorFactory().a;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacks2(transmitHandler2, runnable);
        }
        g3(SystemClock.uptimeMillis() - jUptimeMillis, str, str2, false);
        return tInvoke;
    }

    @Override // com.bytedance.im.core.model.IAspectWrapper
    public final void J0(List<IMessageFilter> msgFilterList, Message msg, Collection<Message> groupOwnerMsgList, String from) {
        Intrinsics.checkNotNullParameter(msgFilterList, "msgFilterList");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(groupOwnerMsgList, "groupOwnerMsgList");
        Intrinsics.checkNotNullParameter(from, "from");
        h3("filterGroupOwnerMsg", from, new ALambdaS308S0300000_34((List) msgFilterList, (List<IMessageFilter>) msg, (Message) groupOwnerMsgList, (Collection<Message>) 0));
    }

    public final void g3(long j, String str, String str2, boolean z) {
        if (!z && !IMMonitor.LIZIZ(this.imSdkContext, "AspectCostMonitor", 1.0E-4f)) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_aspect_cost";
        teaEventMonitorBuilder.LIZ(str, "name");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost");
        teaEventMonitorBuilder.LIZ(str2, "from");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "timeout");
        teaEventMonitorBuilder.LJFF();
    }
}
