package com.ss.android.ugc.aweme.social.infini;

import X.C1IUQ;
import X.C432140GqH;
import android.content.Intent;
import com.ss.android.ugc.aweme.editmodel.ImagesSecurityData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser$parseInfiniImages$2$1$1", f = "InfiniEditComposerIntentParser.kt", i = {1}, l = {141, 153}, m = "invokeSuspend", n = {"infiniComposer"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class InfiniEditComposerIntentParser$parseInfiniImages$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ C432140GqH $imagesParser;
    public final /* synthetic */ Ref.ObjectRef<Job> $job2;
    public final /* synthetic */ Intent $this_parseInfiniImages;
    public Object L$0;
    public int label;
    public final /* synthetic */ InfiniEditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerIntentParser$parseInfiniImages$2$1$1(InfiniEditComposerIntentParser infiniEditComposerIntentParser, CancellableContinuation<? super Unit> cancellableContinuation, Intent intent, C432140GqH c432140GqH, Ref.ObjectRef<Job> objectRef, Continuation<? super InfiniEditComposerIntentParser$parseInfiniImages$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniEditComposerIntentParser;
        this.$continuation = cancellableContinuation;
        this.$this_parseInfiniImages = intent;
        this.$imagesParser = c432140GqH;
        this.$job2 = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditComposerIntentParser$parseInfiniImages$2$1$1(this.this$0, this.$continuation, this.$this_parseInfiniImages, this.$imagesParser, this.$job2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser$parseInfiniImages$2$1$1$2", f = "InfiniEditComposerIntentParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser$parseInfiniImages$2$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CancellableContinuation<Unit> $continuation;
        public final /* synthetic */ InfiniComposer $infiniComposer;
        public final /* synthetic */ Intent $this_parseInfiniImages;
        public int label;
        public final /* synthetic */ InfiniEditComposerIntentParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Intent intent, InfiniComposer infiniComposer, InfiniEditComposerIntentParser infiniEditComposerIntentParser, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_parseInfiniImages = intent;
            this.$infiniComposer = infiniComposer;
            this.this$0 = infiniEditComposerIntentParser;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_parseInfiniImages, this.$infiniComposer, this.this$0, this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Map<Integer, List<String>> extraUploadText;
            UiConfig uiConfig;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$this_parseInfiniImages.putExtra("infini_composer", this.$infiniComposer);
                Intent intent = this.$this_parseInfiniImages;
                BizDataCompat bizDataCompat = this.this$0.LJFF;
                List<String> extraUploadFrames = null;
                if (bizDataCompat != null) {
                    extraUploadText = bizDataCompat.getExtraUploadText();
                } else {
                    extraUploadText = null;
                }
                BizDataCompat bizDataCompat2 = this.this$0.LJFF;
                if (bizDataCompat2 != null) {
                    extraUploadFrames = bizDataCompat2.getExtraUploadFrames();
                }
                intent.putExtra("extra_infini_composer_security_data", new ImagesSecurityData(extraUploadText, extraUploadFrames));
                this.$this_parseInfiniImages.putExtra("force_landing_image_mode", true);
                this.$this_parseInfiniImages.putExtra("key_need_clean_music_when_back", true);
                this.$this_parseInfiniImages.putExtra("extra_photo_count", this.this$0.LJ.getInstances().size());
                this.$this_parseInfiniImages.putExtra("is_multi_photo_mode", true);
                this.$this_parseInfiniImages.putExtra("is_multi_photo_mode", true);
                FlowConfig flowConfig = this.this$0.LIZIZ.getFlowConfig();
                if (flowConfig != null && (uiConfig = flowConfig.getUiConfig()) != null) {
                    this.$this_parseInfiniImages.putExtra("extra_ui_config", C1IUQ.LIZ(uiConfig));
                }
                CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
                return unit;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a6 A[PHI: r29
      0x01a6: PHI (r29v4 java.util.List<com.ss.android.ugc.aweme.common.VideoImageExtractBean>) = 
      (r29v1 java.util.List<com.ss.android.ugc.aweme.common.VideoImageExtractBean>)
      (r29v5 java.util.List<com.ss.android.ugc.aweme.common.VideoImageExtractBean>)
     binds: [B:97:0x019e, B:99:0x01a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0484 A[PHI: r20
      0x0484: PHI (r20v1 int) = (r20v0 int), (r20v6 int) binds: [B:277:0x0480, B:59:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a0 A[PHI: r29
      0x01a0: PHI (r29v5 java.util.List<com.ss.android.ugc.aweme.common.VideoImageExtractBean>) = 
      (r29v1 java.util.List<com.ss.android.ugc.aweme.common.VideoImageExtractBean>)
      (r29v6 java.util.List<com.ss.android.ugc.aweme.common.VideoImageExtractBean>)
     binds: [B:97:0x019e, B:95:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v14, types: [T, kotlinx.coroutines.Job] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser$parseInfiniImages$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
