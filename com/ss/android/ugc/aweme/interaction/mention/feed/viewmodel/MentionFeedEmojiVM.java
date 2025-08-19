package com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel;

import X.C1733080v5j;
import Y.AConsumerS111S0100000_24;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.interaction.mention.experiment.MentionFeedBottomEmojiUseRec;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS106S1200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedEmojiVM extends ViewModel {
    public static final List<String> c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[赞]", "[玫瑰]", "[捂脸]", "[爱心]", "[比心]", "[鼓掌]", "[龇牙]", "[流泪]", "[感谢]", "[抱抱你]"});
    public final Map<String, List<String>> a = new LinkedHashMap();
    public final CompositeDisposable b = new CompositeDisposable();

    public final void Yk1(String awemeId, Function2<? super String, ? super List<String>, Unit> function2) {
        IImEmojiService emojiService;
        Observable<AwemeEmojiReplyResponse> observableLJIIJJI;
        Observable<AwemeEmojiReplyResponse> observableSubscribeOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (((Boolean) MentionFeedBottomEmojiUseRec.LIZ.getValue()).booleanValue()) {
            Object obj = ((LinkedHashMap) this.a).get(awemeId);
            if (obj != 0) {
                if (function2 != null) {
                    function2.invoke(awemeId, obj);
                    return;
                }
                return;
            }
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (emojiService = iIMService.getEmojiService()) != null && (observableLJIIJJI = emojiService.LJIIJJI(new C1733080v5j(awemeId, 17, null, "mention_feed_reply", null, 1000L, 96))) != null && (observableSubscribeOn = observableLJIIJJI.subscribeOn(Schedulers.io())) != null && (disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS111S0100000_24(new ALambdaS106S1200000_24(this, (MentionFeedEmojiVM) awemeId, (String) function2, (Function2<? super String, ? super List<String>, Unit>) 3), 51))) != null) {
                this.b.add(disposableSubscribe);
                return;
            }
            return;
        }
        if (function2 != null) {
            function2.invoke(awemeId, CollectionsKt__CollectionsJVMKt.shuffled(c).subList(0, 3));
        }
    }
}
