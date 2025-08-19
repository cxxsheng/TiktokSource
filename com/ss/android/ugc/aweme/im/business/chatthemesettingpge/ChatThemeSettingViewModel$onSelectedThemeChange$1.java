package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel$onSelectedThemeChange$1", f = "ChatThemeSettingViewModel.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChatThemeSettingViewModel$onSelectedThemeChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ChatTheme $theme;
    public final /* synthetic */ String $themeId;
    public int label;
    public final /* synthetic */ ChatThemeSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatThemeSettingViewModel$onSelectedThemeChange$1(ChatTheme chatTheme, ChatThemeSettingViewModel chatThemeSettingViewModel, String str, Continuation<? super ChatThemeSettingViewModel$onSelectedThemeChange$1> continuation) {
        super(2, continuation);
        this.$theme = chatTheme;
        this.this$0 = chatThemeSettingViewModel;
        this.$themeId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatThemeSettingViewModel$onSelectedThemeChange$1(this.$theme, this.this$0, this.$themeId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        List<ChatThemeBg> bgList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ChatTheme chatTheme = this.$theme;
            if (chatTheme != null && (bgList = chatTheme.getBgList()) != null) {
                EmptyList = new ArrayList();
                for (Object obj2 : bgList) {
                    if (obj2 != null) {
                        EmptyList.add(obj2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Flow<List<UrlModel>> flowLIZ = this.this$0.b.LIZ(EmptyList);
            final ChatThemeSettingViewModel chatThemeSettingViewModel = this.this$0;
            final String str = this.$themeId;
            FlowCollector<? super List<UrlModel>> flowCollector = new FlowCollector() { // from class: X.0LRk
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj3, Continuation continuation) {
                    ChatThemeSettingViewModel chatThemeSettingViewModel2 = chatThemeSettingViewModel;
                    chatThemeSettingViewModel2.d.setValue(new C547220LRl(chatThemeSettingViewModel2.al1(), str));
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
