package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C0FSH;
import X.C1723450uqC;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.PageType;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class GroupAIManageViewModel extends ViewModel {
    public final MutableLiveData<List<C0FSH>> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Map<String, Boolean>> d = new MutableLiveData<>();
    public Conversation e;
    public EnterAiDoubleListPageParams f;
    public boolean g;
    public boolean h;
    public List<Long> i;
    public AssistantAIChangeObserver j;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AssistantAIChangeObserver assistantAIChangeObserver = this.j;
        if (assistantAIChangeObserver != null) {
            C1723450uqC.LIZ().LJJI(assistantAIChangeObserver);
        }
    }

    public final EnterAiDoubleListPageParams Yk1() {
        String conversationId;
        Conversation conversation = this.e;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        return new EnterAiDoubleListPageParams(conversationId, PageType.MANAGE, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "group_ai_manage"), TuplesKt.to("source", "chat_setting")));
    }

    public final void al1(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GroupAIManageViewModel$updateSummarySwitch$1(this, z, null), 3, null);
    }

    public final Object Zk1(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new GroupAIManageViewModel$refreshContent$2(this, z, z2, null), continuation);
        if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCoroutineScope;
        }
        return Unit.INSTANCE;
    }
}
