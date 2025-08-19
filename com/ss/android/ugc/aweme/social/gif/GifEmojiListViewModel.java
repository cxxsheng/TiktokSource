package com.ss.android.ugc.aweme.social.gif;

import X.C0DWW;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.repo.GifEmojiListRepository;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes48.dex */
public final class GifEmojiListViewModel extends JediViewModel<GifEmojiListState> {
    public Disposable d;
    public final GifEmojiListRepository a = new GifEmojiListRepository();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(866));
    public final List<String> c = new ArrayList();
    public final ListMiddleware<GifEmojiListState, GifEmoji, Payload> e = new ListMiddleware<>(12, new ALambdaS935S0100000_51(this, 261), new ALambdaS935S0100000_51(this, 264), (Function2) null);

    public final void al1() {
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        setState(AFLambdaS411S0000000_51.get$arr$(115));
        ((ArrayList) this.c).clear();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        ListMiddleware<GifEmojiListState, GifEmoji, Payload> listMiddleware = this.e;
        listMiddleware.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel$onStart$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((GifEmojiListState) obj).getListState();
            }
        }, AFLambdaS465S0000000_51.get$arr$(7));
        bindMiddleware(listMiddleware);
    }

    public final Payload Yk1() {
        new Payload(true, 0);
        GifEmojiListState state = getState();
        return new Payload(state.getListState().getPayload().getHasMore().getValue(), state.getListState().getPayload().getCursor());
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new GifEmojiListState("", "", "", null, "", "", "", new ArrayList(), false, null, 0, "", "", "", new ListState(new Payload(true, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public final void Zk1(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        withState(new ALambdaS175S1100000_51(source, this, 14));
    }
}
