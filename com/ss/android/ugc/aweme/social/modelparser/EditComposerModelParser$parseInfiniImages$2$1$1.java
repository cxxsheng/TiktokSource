package com.ss.android.ugc.aweme.social.modelparser;

import X.C0L7P;
import X.C425250GfA;
import android.content.Intent;
import com.ss.android.ugc.aweme.editmodel.ImagesSecurityData;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser;
import java.util.List;
import java.util.Map;
import kotlin.Result;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseInfiniImages$2$1$1", f = "EditComposerModelParser.kt", i = {1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {790, 803, 811, 835}, m = "invokeSuspend", n = {"infiniComposer", "packComposer", "image", "it", "index$iv", "infiniComposer", "packComposer", "canvasSize", "image", "index$iv", "infiniComposer", "packComposer", "canvasSize", "image", "index$iv"}, s = {"L$0", "L$4", "L$5", "L$6", "I$0", "L$0", "L$4", "L$5", "L$6", "I$0", "L$0", "L$4", "L$5", "L$6", "I$0"})
/* loaded from: classes5.dex */
public final class EditComposerModelParser$parseInfiniImages$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ InfiniModelImagesParser $imagesParser;
    public final /* synthetic */ Intent $intent;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerModelParser$parseInfiniImages$2$1$1(EditComposerModelParser editComposerModelParser, Continuation<? super Unit> continuation, InfiniModelImagesParser infiniModelImagesParser, Intent intent, String str, Continuation<? super EditComposerModelParser$parseInfiniImages$2$1$1> continuation2) {
        super(2, continuation2);
        this.this$0 = editComposerModelParser;
        this.$continuation = continuation;
        this.$imagesParser = infiniModelImagesParser;
        this.$intent = intent;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$parseInfiniImages$2$1$1(this.this$0, this.$continuation, this.$imagesParser, this.$intent, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseInfiniImages$2$1$1$4", f = "EditComposerModelParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseInfiniImages$2$1$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Continuation<Unit> $continuation;
        public final /* synthetic */ InfiniComposer $infiniComposer;
        public final /* synthetic */ Intent $intent;
        public int label;
        public final /* synthetic */ EditComposerModelParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Intent intent, InfiniComposer infiniComposer, EditComposerModelParser editComposerModelParser, Continuation<? super Unit> continuation, Continuation<? super AnonymousClass4> continuation2) {
            super(2, continuation2);
            this.$intent = intent;
            this.$infiniComposer = infiniComposer;
            this.this$0 = editComposerModelParser;
            this.$continuation = continuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$intent, this.$infiniComposer, this.this$0, this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Map<Integer, ? extends List<String>> map;
            List<String> list;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$intent.putExtra("infini_composer", this.$infiniComposer);
                Intent intent = this.$intent;
                C0L7P c0l7p = this.this$0.LIZIZ.LJIIIZ;
                Boolean bool = null;
                if (c0l7p != null) {
                    map = c0l7p.LJIIL;
                    list = c0l7p.LIZJ;
                } else {
                    map = null;
                    list = null;
                }
                intent.putExtra("extra_infini_composer_security_data", new ImagesSecurityData(map, list));
                this.$intent.putExtra("force_landing_image_mode", true);
                this.$intent.putExtra("key_need_clean_music_when_back", true);
                Intent intent2 = this.$intent;
                C425250GfA c425250GfA = this.this$0.LIZIZ.LJI;
                Intrinsics.checkNotNull(c425250GfA);
                intent2.putExtra("extra_photo_count", c425250GfA.LIZ().size());
                this.$intent.putExtra("is_multi_photo_mode", true);
                Intent intent3 = this.$intent;
                C425250GfA c425250GfA2 = this.this$0.LIZIZ.LJI;
                if (c425250GfA2 != null) {
                    bool = c425250GfA2.LIZIZ;
                }
                intent3.putExtra("extra_image_auto_play", bool);
                this.$intent.putExtra("is_multi_photo_mode", true);
                Intent intent4 = this.$intent;
                C425250GfA c425250GfA3 = this.this$0.LIZIZ.LJI;
                Intrinsics.checkNotNull(c425250GfA3);
                intent4.putExtra("extra_initial_image_index", c425250GfA3.LJ);
                Continuation<Unit> continuation = this.$continuation;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                continuation.resumeWith(unit);
                return unit;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050 A[LOOP:0: B:10:0x004a->B:12:0x0050, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01a5 -> B:80:0x0232). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01ab -> B:67:0x01b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0224 -> B:80:0x0232). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0299 -> B:9:0x0039). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseInfiniImages$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
