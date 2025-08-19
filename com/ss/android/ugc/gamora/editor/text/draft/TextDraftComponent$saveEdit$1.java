package com.ss.android.ugc.gamora.editor.text.draft;

import X.C535310KsI;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveEdit$1", f = "TextDraftComponent.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class TextDraftComponent$saveEdit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $contentView;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ AVMusic $curMusic;
    public final /* synthetic */ VideoPublishEditModel $newOne;
    public int label;
    public final /* synthetic */ TextDraftComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextDraftComponent$saveEdit$1(View view, VideoPublishEditModel videoPublishEditModel, TextDraftComponent textDraftComponent, AVMusic aVMusic, String str, Continuation<? super TextDraftComponent$saveEdit$1> continuation) {
        super(2, continuation);
        this.$contentView = view;
        this.$newOne = videoPublishEditModel;
        this.this$0 = textDraftComponent;
        this.$curMusic = aVMusic;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextDraftComponent$saveEdit$1(this.$contentView, this.$newOne, this.this$0, this.$curMusic, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            View view = this.$contentView;
            String creationId = this.$newOne.getEditContextModel().getCreationId();
            this.label = 1;
            obj = TextUtil.LJ(view, creationId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) ((Pair) obj).getFirst();
        if (!FileUtils.LIZJ(str)) {
            C535310KsI.LIZIZ("saveDraft makeSnapShot error");
        }
        this.$newOne.setVideoCoverPath(str);
        TextDraftComponent textDraftComponent = this.this$0;
        VideoPublishEditModel videoPublishEditModel = this.$newOne;
        Intrinsics.checkNotNull(videoPublishEditModel);
        AVMusic aVMusic = this.$curMusic;
        KProperty<Object>[] kPropertyArr = TextDraftComponent.i;
        textDraftComponent.getClass();
        TextDraftComponent.A0(videoPublishEditModel, aVMusic, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin_text_save_edit_header_for_user_");
        String str2 = this.this$0.g;
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        this.this$0.u0().storeString(StringBuilderCache.release(sb), this.$creationId);
        return Unit.INSTANCE;
    }
}
