package com.ss.android.ugc.aweme.comment.audiocomment;

import X.C1063530dfo;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AudioCommentControlComponent extends AbsFeedComponent {
    public Aweme j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AudioCommentControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1063530dfo.LIZLLL = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioCommentControlComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 252));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.j != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLJJIJIL(LJJLIIJ(), new AudioCommentPlayStateModel(2, null, null));
            C1063530dfo.LIZLLL = true;
        }
        this.j = getCurrentAweme();
    }
}
