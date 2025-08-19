package com.ss.android.ugc.aweme.social.edit;

import android.content.Intent;
import com.ss.android.ugc.aweme.editmodel.ImagesSecurityData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumCompat;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.social.infini.editor.InfiniEditComposerImageParser;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseInfiniImages$2$1$1", f = "EditComposerIntentParser.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {493, 503, 534}, m = "invokeSuspend", n = {"imageAlbumCompat", "imageAlbumCompat", "infiniComposer", "packComposer", "image", "it", "index$iv", "imageAlbumCompat", "infiniComposer", "packComposer", "canvasSize", "image", "index$iv"}, s = {"L$0", "L$0", "L$1", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$5", "L$6", "L$7", "I$0"})
/* loaded from: classes5.dex */
public final class EditComposerIntentParser$parseInfiniImages$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ InfiniEditComposerImageParser $imagesParser;
    public final /* synthetic */ Ref.ObjectRef<Job> $job2;
    public final /* synthetic */ Intent $this_parseInfiniImages;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ EditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerIntentParser$parseInfiniImages$2$1$1(EditComposerIntentParser editComposerIntentParser, CancellableContinuation<? super Unit> cancellableContinuation, InfiniEditComposerImageParser infiniEditComposerImageParser, Intent intent, String str, Ref.ObjectRef<Job> objectRef, Continuation<? super EditComposerIntentParser$parseInfiniImages$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerIntentParser;
        this.$continuation = cancellableContinuation;
        this.$imagesParser = infiniEditComposerImageParser;
        this.$this_parseInfiniImages = intent;
        this.$creationId = str;
        this.$job2 = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerIntentParser$parseInfiniImages$2$1$1(this.this$0, this.$continuation, this.$imagesParser, this.$this_parseInfiniImages, this.$creationId, this.$job2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseInfiniImages$2$1$1$3", f = "EditComposerIntentParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseInfiniImages$2$1$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CancellableContinuation<Unit> $continuation;
        public final /* synthetic */ ImageAlbumCompat $imageAlbumCompat;
        public final /* synthetic */ InfiniComposer $infiniComposer;
        public final /* synthetic */ Intent $this_parseInfiniImages;
        public int label;
        public final /* synthetic */ EditComposerIntentParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Intent intent, InfiniComposer infiniComposer, EditComposerIntentParser editComposerIntentParser, ImageAlbumCompat imageAlbumCompat, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$this_parseInfiniImages = intent;
            this.$infiniComposer = infiniComposer;
            this.this$0 = editComposerIntentParser;
            this.$imageAlbumCompat = imageAlbumCompat;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$this_parseInfiniImages, this.$infiniComposer, this.this$0, this.$imageAlbumCompat, this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Map<Integer, List<String>> extraUploadText;
            int iIntValue;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$this_parseInfiniImages.putExtra("infini_composer", this.$infiniComposer);
                Intent intent = this.$this_parseInfiniImages;
                BizDataCompat bizDataCompat = this.this$0.LJIIIIZZ;
                List<String> extraUploadFrames = null;
                if (bizDataCompat != null) {
                    extraUploadText = bizDataCompat.getExtraUploadText();
                } else {
                    extraUploadText = null;
                }
                BizDataCompat bizDataCompat2 = this.this$0.LJIIIIZZ;
                if (bizDataCompat2 != null) {
                    extraUploadFrames = bizDataCompat2.getExtraUploadFrames();
                }
                intent.putExtra("extra_infini_composer_security_data", new ImagesSecurityData(extraUploadText, extraUploadFrames));
                this.$this_parseInfiniImages.putExtra("force_landing_image_mode", true);
                this.$this_parseInfiniImages.putExtra("key_need_clean_music_when_back", true);
                this.$this_parseInfiniImages.putExtra("extra_photo_count", this.$imageAlbumCompat.getContents().size());
                this.$this_parseInfiniImages.putExtra("is_multi_photo_mode", true);
                this.$this_parseInfiniImages.putExtra("extra_image_auto_play", Intrinsics.areEqual(this.$imageAlbumCompat.getAutoPlay(), Boxing.boxBoolean(true)));
                this.$this_parseInfiniImages.putExtra("is_multi_photo_mode", true);
                Intent intent2 = this.$this_parseInfiniImages;
                Integer currentIndex = this.$imageAlbumCompat.getCurrentIndex();
                if (currentIndex != null) {
                    iIntValue = currentIndex.intValue();
                } else {
                    iIntValue = 0;
                }
                intent2.putExtra("extra_initial_image_index", iIntValue);
                CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
                return unit;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:98:0x02e0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01af A[Catch: Exception -> 0x02ec, TRY_ENTER, TryCatch #3 {Exception -> 0x02ec, blocks: (B:60:0x017e, B:64:0x0194, B:68:0x01b4, B:73:0x01db, B:78:0x01ed, B:67:0x01af), top: B:123:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d5 A[Catch: Exception -> 0x01ea, TRY_ENTER, TryCatch #4 {Exception -> 0x01ea, blocks: (B:66:0x01a9, B:70:0x01d5, B:75:0x01df), top: B:125:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0267 A[Catch: Exception -> 0x02e6, LOOP:0: B:83:0x0261->B:85:0x0267, LOOP_END, TRY_LEAVE, TryCatch #7 {Exception -> 0x02e6, blocks: (B:82:0x0250, B:83:0x0261, B:85:0x0267), top: B:131:0x0250 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027f A[Catch: Exception -> 0x02e3, TryCatch #8 {Exception -> 0x02e3, blocks: (B:86:0x0275, B:87:0x0279, B:89:0x027f, B:92:0x028d, B:93:0x02ab), top: B:133:0x0275 }] */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, kotlinx.coroutines.Job] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00dd -> B:30:0x00b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x02d1 -> B:29:0x00b8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseInfiniImages$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
