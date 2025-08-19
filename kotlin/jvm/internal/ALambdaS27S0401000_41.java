package kotlin.jvm.internal;

import X.AbstractC20490614zt;
import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.ThreadBubbleMessages;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public class ALambdaS27S0401000_41 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0401000_41 aLambdaS27S0401000_41) {
        FrameLayout frameLayoutLJIJ = LuckyDogPendantManager.p.LJIJ((Activity) aLambdaS27S0401000_41.l0);
        if (frameLayoutLJIJ != null) {
            ((LuckyDogTaskConfig) aLambdaS27S0401000_41.l3).checkPendantShowerIfNeeded(frameLayoutLJIJ, (FrameLayout.LayoutParams) aLambdaS27S0401000_41.l1, aLambdaS27S0401000_41.i4, (PendantStyle) aLambdaS27S0401000_41.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0401000_41 aLambdaS27S0401000_41) {
        ((LuckyDogTaskConfig) aLambdaS27S0401000_41.l3).checkPendantShowerIfNeeded((FrameLayout) aLambdaS27S0401000_41.l0, (FrameLayout.LayoutParams) aLambdaS27S0401000_41.l1, aLambdaS27S0401000_41.i4, (PendantStyle) aLambdaS27S0401000_41.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.im.core.model.Message] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0401000_41 aLambdaS27S0401000_41) {
        List<MessageBody> list;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS27S0401000_41.l0;
        ConversationThreadMessageProcessor conversationThreadMessageProcessor = (ConversationThreadMessageProcessor) aLambdaS27S0401000_41.l3;
        int i = aLambdaS27S0401000_41.i4;
        List<MessageBody> list2 = (List) aLambdaS27S0401000_41.l2;
        ThreadBubbleMessages threadBubbleMessages = (ThreadBubbleMessages) aLambdaS27S0401000_41.l1;
        if (threadBubbleMessages != null) {
            list = threadBubbleMessages.bubble_messages;
        } else {
            list = null;
        }
        objectRef.element = conversationThreadMessageProcessor.j3(i, list2, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS27S0401000_41 aLambdaS27S0401000_41) {
        AbstractC20490614zt abstractC20490614zt = (AbstractC20490614zt) aLambdaS27S0401000_41.l2;
        if (abstractC20490614zt != null) {
            ((FrameLayout) aLambdaS27S0401000_41.l1).addView(abstractC20490614zt, aLambdaS27S0401000_41.i4, (FrameLayout.LayoutParams) aLambdaS27S0401000_41.l0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addView views[root] = ");
        sb.append(((NormalTimerTaskExecutor) aLambdaS27S0401000_41.l3).LIZLLL.get((FrameLayout) aLambdaS27S0401000_41.l1));
        sb.append(" view = ");
        sb.append((AbstractC20490614zt) aLambdaS27S0401000_41.l2);
        sb.append(" equals: ");
        sb.append(Intrinsics.areEqual(((NormalTimerTaskExecutor) aLambdaS27S0401000_41.l3).LIZLLL.get((FrameLayout) aLambdaS27S0401000_41.l1), (AbstractC20490614zt) aLambdaS27S0401000_41.l2));
        LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(((NormalTimerTaskExecutor) aLambdaS27S0401000_41.l3).LIZLLL.get((FrameLayout) aLambdaS27S0401000_41.l1), (AbstractC20490614zt) aLambdaS27S0401000_41.l2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addView views[root] != null ");
            sb2.append(((NormalTimerTaskExecutor) aLambdaS27S0401000_41.l3).LIZLLL.get((FrameLayout) aLambdaS27S0401000_41.l1));
            LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb2));
            FrameLayout frameLayout = (FrameLayout) aLambdaS27S0401000_41.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, ((NormalTimerTaskExecutor) aLambdaS27S0401000_41.l3).LIZLLL.get(frameLayout));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("addView before root.count ");
        sb3.append(((FrameLayout) aLambdaS27S0401000_41.l1).getChildCount());
        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb3));
        NormalTimerTaskExecutor normalTimerTaskExecutor = (NormalTimerTaskExecutor) aLambdaS27S0401000_41.l3;
        FrameLayout frameLayout2 = (FrameLayout) aLambdaS27S0401000_41.l1;
        AbstractC20490614zt abstractC20490614zt2 = (AbstractC20490614zt) aLambdaS27S0401000_41.l2;
        normalTimerTaskExecutor.getClass();
        try {
            int childCount = frameLayout2.getChildCount();
            LuckyDogLogger.i("NormalTimerTaskExecutor", "removeViewFromRoot count = " + childCount);
            for (int i = 0; i < childCount; i++) {
                View childAt = frameLayout2.getChildAt(i);
                LuckyDogLogger.d("NormalTimerTaskExecutor", "removeViewFromRoot child = " + childAt + " view = " + abstractC20490614zt2 + " (child is AbsNormalTimerTaskPendantView) = " + (childAt instanceof AbstractC20490614zt));
                if ((childAt instanceof AbstractC20490614zt) && (!Intrinsics.areEqual(abstractC20490614zt2, childAt))) {
                    LuckyDogLogger.i("NormalTimerTaskExecutor", "removeViewFromRoot child = " + childAt);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, childAt);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.exe.NormalTimerTaskExecutor", "removeViewFromRoot", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("addView after root.count ");
        sb4.append(((FrameLayout) aLambdaS27S0401000_41.l1).getChildCount());
        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0401000_41(LuckyDogTaskConfig luckyDogTaskConfig, Activity activity, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = luckyDogTaskConfig;
        this.l0 = activity;
        this.l1 = layoutParams;
        this.i4 = i;
        this.l2 = pendantStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0401000_41(NormalTimerTaskExecutor normalTimerTaskExecutor, AbstractC20490614zt abstractC20490614zt, FrameLayout frameLayout, int i, FrameLayout.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = normalTimerTaskExecutor;
        this.l2 = abstractC20490614zt;
        this.l1 = frameLayout;
        this.i4 = i;
        this.l0 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0401000_41(LuckyDogTaskConfig luckyDogTaskConfig, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = luckyDogTaskConfig;
        this.l0 = frameLayout;
        this.l1 = layoutParams;
        this.i4 = i;
        this.l2 = pendantStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S0401000_41(Ref.ObjectRef objectRef, Ref.ObjectRef<Message> objectRef2, ConversationThreadMessageProcessor conversationThreadMessageProcessor, int i, List<MessageBody> list, ThreadBubbleMessages threadBubbleMessages) {
        super(0);
        this.$t = threadBubbleMessages;
        this.l0 = objectRef;
        this.l3 = objectRef2;
        this.i4 = conversationThreadMessageProcessor;
        this.l2 = i;
        this.l1 = list;
    }
}
