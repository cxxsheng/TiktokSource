package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import X.AbstractC375870Ehi;
import X.C1719990ukc;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes29.dex */
public final class SingleAtMemberListViewModel extends AbstractC375870Ehi {
    public LifecycleOwner v;
    public Disposable w;
    public final CoroutineScope x = CoroutineScopeKt.MainScope();

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        Bl1(null);
    }

    @Override // X.AbstractC397190Fb0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        try {
            CoroutineScopeKt.cancel$default(this.x, null, 1, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.at.SingleAtMemberListViewModel", "ocle2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        Bl1(str);
    }

    public final Observable<List<SingleChatAIMember>> Al1(Function1<? super ChatBot, Boolean> function1) {
        Observable<List<SingleChatAIMember>> observable = ConversationExtKt.LJJIFFI(xl1(), function1).flatMapIterable(new AFunctionS466S0100000_34(AFLambdaS381S0000000_23.get$arr$(227), 3)).flatMap(new AFunctionS466S0100000_34(new ALambdaS918S0100000_34(this, 103), 3)).toList().toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    public final void Bl1(String str) {
        List<ChatBot> chatBots;
        if (!C1719990ukc.LIZIZ.LIZIZ().LIZLLL(xl1())) {
            return;
        }
        Conversation conversationXl1 = xl1();
        if (conversationXl1 != null && (chatBots = conversationXl1.getChatBots()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : chatBots) {
                if (((ChatBot) obj).isPetAIBot()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Disposable disposable = this.w;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.w = Al1(null).map(new AFunctionS466S0100000_34(new ALambdaS64S1000000_13(str, 3), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 104), 22), new AConsumerS121S0100000_34((SingleAtMemberListViewModel$refreshInner$3) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleAtMemberListViewModel$refreshInner$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wwwwww get single al bot failed ");
                        sb.append(th);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        return Unit.INSTANCE;
                    }
                }, 22));
                return;
            }
        }
        this.g.postValue(CollectionsKt__CollectionsKt.emptyList());
    }
}
