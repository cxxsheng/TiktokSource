package kotlin.jvm.internal;

import X.C0F0S;
import X.C0F5S;
import X.C0FH7;
import X.C0FK8;
import X.C1745020vOz;
import X.C1835810xlQ;
import X.C20437514rK;
import X.C384150Ev4;
import X.C385010EwS;
import X.C385870Exq;
import X.C388080F3j;
import X.InterfaceC387190Ezy;
import android.os.Handler;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher_androidKt;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.platform.CompositionLocalsKt;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.components.LiveBreathAvatarKt;
import com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt;
import com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.GalleryBannerViewKt;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.activity.TestCreateDelGroupActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ALambdaS77S0301000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((LazySaveableStateHolder) aLambdaS77S0301000_8.l2).LJ(aLambdaS77S0301000_8.l1, (Function2) aLambdaS77S0301000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((SaveableStateHolderImpl) aLambdaS77S0301000_8.l2).LJ(aLambdaS77S0301000_8.l1, (Function2) aLambdaS77S0301000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazyLayoutPrefetcher_androidKt.LIZ((C0F0S) aLambdaS77S0301000_8.l1, (C388080F3j) aLambdaS77S0301000_8.l0, (SubcomposeLayoutState) aLambdaS77S0301000_8.l2, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        CompositionLocalsKt.LIZ((C0FK8) aLambdaS77S0301000_8.l1, (C0FH7) aLambdaS77S0301000_8.l2, (Function2) aLambdaS77S0301000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveBreathAvatarKt.LIZIZ((Function0) aLambdaS77S0301000_8.l2, (InterfaceC387190Ezy) aLambdaS77S0301000_8.l0, (Room) aLambdaS77S0301000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabCapsuleKt.LIZJ((SkylightTabsViewModel) aLambdaS77S0301000_8.l2, (CapsuleViewModel) aLambdaS77S0301000_8.l0, (C384150Ev4) aLambdaS77S0301000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        GalleryBannerViewKt.LIZ((LazyListState) aLambdaS77S0301000_8.l2, (C385870Exq) aLambdaS77S0301000_8.l1, (Function2) aLambdaS77S0301000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS77S0301000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS77S0301000_8 aLambdaS77S0301000_8, Object obj, Object obj2) {
        String str;
        final Conversation conversation = (Conversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        if (conversation != null) {
            Handler handler = (Handler) aLambdaS77S0301000_8.l1;
            final CharSequence charSequence = (CharSequence) aLambdaS77S0301000_8.l0;
            final int i = aLambdaS77S0301000_8.i3;
            handler.postDelayed(new Runnable() { // from class: X.0Fe1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) charSequence);
                    sb.append(' ');
                    sb.append(i);
                    conversationModelImplLIZ.LJIILL(StringBuilderCache.release(sb), null);
                }
            }, 1000L);
        } else {
            TestCreateDelGroupActivity testCreateDelGroupActivity = (TestCreateDelGroupActivity) aLambdaS77S0301000_8.l2;
            int i2 = aLambdaS77S0301000_8.i3;
            if (c1835810xlQ != null) {
                str = c1835810xlQ.LJ;
            } else {
                str = null;
            }
            String statusMsg = ((CheckMsgInfo) C20437514rK.LIZ(CheckMsgInfo.class, str)).getStatusMsg();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("创建第");
            sb.append(i2);
            sb.append(" 个群失败");
            if (statusMsg == null || statusMsg.length() == 0) {
                statusMsg = "。";
            }
            sb.append(statusMsg);
            C1745020vOz.LJIIIIZZ(testCreateDelGroupActivity, StringBuilderCache.release(sb), 0, 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0301000_8(SaveableStateHolderImpl saveableStateHolderImpl, SaveableStateHolderImpl saveableStateHolderImpl2, Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l2 = saveableStateHolderImpl;
        this.l1 = saveableStateHolderImpl2;
        this.l0 = obj;
        this.i3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0301000_8(C0FK8 c0fk8, C0FK8 c0fk82, C0FH7 c0fh7, Function2<? super C0F5S, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0fk8;
        this.l2 = c0fk82;
        this.l0 = c0fh7;
        this.i3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0301000_8(LazySaveableStateHolder lazySaveableStateHolder, LazySaveableStateHolder lazySaveableStateHolder2, Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l2 = lazySaveableStateHolder;
        this.l1 = lazySaveableStateHolder2;
        this.l0 = obj;
        this.i3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0301000_8(C0F0S c0f0s, C388080F3j c388080F3j, SubcomposeLayoutState subcomposeLayoutState, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = c0f0s;
        this.l0 = c388080F3j;
        this.l2 = subcomposeLayoutState;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0301000_8(Function0 function0, Function0<Float> function02, InterfaceC387190Ezy interfaceC387190Ezy, Room room, int i) {
        super(2);
        this.$t = i;
        this.l2 = function0;
        this.l0 = function02;
        this.l1 = interfaceC387190Ezy;
        this.i3 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0301000_8(SkylightTabsViewModel skylightTabsViewModel, CapsuleViewModel capsuleViewModel, C384150Ev4 c384150Ev4, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = skylightTabsViewModel;
        this.l0 = capsuleViewModel;
        this.l1 = c384150Ev4;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0301000_8(LazyListState lazyListState, LazyListState lazyListState2, C385870Exq c385870Exq, Function2<? super Integer, ? super Float, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l2 = lazyListState;
        this.l1 = lazyListState2;
        this.l0 = c385870Exq;
        this.i3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0301000_8(Handler handler, CharSequence charSequence, int i, TestCreateDelGroupActivity testCreateDelGroupActivity, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = handler;
        this.l0 = charSequence;
        this.i3 = i;
        this.l2 = testCreateDelGroupActivity;
    }
}
