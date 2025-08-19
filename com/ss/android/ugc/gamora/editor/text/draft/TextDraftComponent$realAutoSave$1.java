package com.ss.android.ugc.gamora.editor.text.draft;

import X.C535310KsI;
import android.view.View;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$realAutoSave$1", f = "TextDraftComponent.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class TextDraftComponent$realAutoSave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ VideoPublishEditModel $newOne;
    public final /* synthetic */ boolean $takePhoto;
    public int label;
    public final /* synthetic */ TextDraftComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextDraftComponent$realAutoSave$1(boolean z, TextDraftComponent textDraftComponent, VideoPublishEditModel videoPublishEditModel, String str, Continuation<? super TextDraftComponent$realAutoSave$1> continuation) {
        super(2, continuation);
        this.$takePhoto = z;
        this.this$0 = textDraftComponent;
        this.$newOne = videoPublishEditModel;
        this.$content = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextDraftComponent$realAutoSave$1(this.$takePhoto, this.this$0, this.$newOne, this.$content, continuation);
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
            if (this.$takePhoto) {
                View viewMe0 = this.this$0.s0().me0();
                if (viewMe0 == null) {
                    return Unit.INSTANCE;
                }
                String creationId = this.$newOne.getEditContextModel().getCreationId();
                this.label = 1;
                obj = TextUtil.LJ(viewMe0, creationId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            TextDraftComponent textDraftComponent = this.this$0;
            String str = this.$content;
            VideoPublishEditModel videoPublishEditModel = this.$newOne;
            Intrinsics.checkNotNull(videoPublishEditModel);
            textDraftComponent.z0(videoPublishEditModel, str);
            return Unit.INSTANCE;
        }
        String str2 = (String) ((Pair) obj).getFirst();
        this.$newOne.setVideoCoverPath(str2);
        if (!FileUtils.LIZJ(str2)) {
            C535310KsI.LIZIZ("realAutoSave makeSnapShot error");
        }
        TextDraftComponent textDraftComponent2 = this.this$0;
        String str3 = this.$content;
        VideoPublishEditModel videoPublishEditModel2 = this.$newOne;
        Intrinsics.checkNotNull(videoPublishEditModel2);
        textDraftComponent2.z0(videoPublishEditModel2, str3);
        return Unit.INSTANCE;
    }
}
