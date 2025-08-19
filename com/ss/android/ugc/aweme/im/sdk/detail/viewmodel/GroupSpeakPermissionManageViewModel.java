package com.ss.android.ugc.aweme.im.sdk.detail.viewmodel;

import X.AbstractC1754990vf4;
import X.AbstractC399230FeI;
import X.AbstractC399250FeK;
import X.C399360FeV;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class GroupSpeakPermissionManageViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public String a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 244));
    public final MutableSharedFlow<AbstractC399250FeK> c = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final MutableSharedFlow<AbstractC399230FeI> d = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    public final AbstractC1754990vf4 al1() {
        return (AbstractC1754990vf4) this.b.getValue();
    }

    public final void Yk1(SpeakPermissionMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Conversation conversationLIZIZ = al1().LIZIZ();
        if (conversationLIZIZ == null || ConversationExtKt.LJLIIL(conversationLIZIZ) == mode) {
            return;
        }
        ALambdaS533S0200000_8 aLambdaS533S0200000_8 = new ALambdaS533S0200000_8(this, mode, 37);
        ALambdaS481S0200000_8 aLambdaS481S0200000_8 = new ALambdaS481S0200000_8(this, mode, 84);
        AbstractC1754990vf4 abstractC1754990vf4Al1 = al1();
        String str = this.a;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str = null;
        }
        abstractC1754990vf4Al1.LJII(mode, new C399360FeV(mode, aLambdaS533S0200000_8, aLambdaS481S0200000_8, str));
    }

    public final void bl1(Set<Long> newUidSet) {
        Intrinsics.checkNotNullParameter(newUidSet, "newUidSet");
        Conversation conversationLIZIZ = al1().LIZIZ();
        if (conversationLIZIZ == null) {
            return;
        }
        ALambdaS533S0200000_8 aLambdaS533S0200000_8 = new ALambdaS533S0200000_8(this, (GroupSpeakPermissionManageViewModel) newUidSet, (Set<Long>) 39);
        SpeakPermissionMode speakPermissionModeLJLIIL = ConversationExtKt.LJLIIL(conversationLIZIZ);
        SpeakPermissionMode speakPermissionMode = SpeakPermissionMode.OWNER_AND_OTHERS;
        if (speakPermissionModeLJLIIL == speakPermissionMode) {
            aLambdaS533S0200000_8.invoke();
            return;
        }
        ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(aLambdaS533S0200000_8, 245);
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 235);
        AbstractC1754990vf4 abstractC1754990vf4Al1 = al1();
        String str = this.a;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str = null;
        }
        abstractC1754990vf4Al1.LJII(speakPermissionMode, new C399360FeV(speakPermissionMode, aLambdaS839S0100000_8, aLambdaS892S0100000_8, str));
    }

    public final <T> void Zk1(MutableSharedFlow<T> mutableSharedFlow, T t2) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GroupSpeakPermissionManageViewModel$emitInViewModelScope$1(mutableSharedFlow, t2, null), 3, null);
    }
}
