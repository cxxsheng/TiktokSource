package com.ss.android.ugc.aweme.social.edit;

import X.C421710GYs;
import X.C542160L7z;
import X.C751360TSp;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.edit.ImageCompat;
import com.ss.ugc.aweme.filter.FilterConfig;
import com.ss.ugc.aweme.images.Image;
import com.ss.ugc.aweme.images.ImageAlbum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseImages$2$1$1", f = "EditComposerIntentParser.kt", i = {0, 1, 1, 2, 2, 2, 3, 3}, l = {405, 420, 434, 441}, m = "invokeSuspend", n = {"imageAlbumCompat", "imageAlbumCompat", "picDraftPaths", "imageAlbumCompat", "picDraftPaths", "imageCompat", "imageAlbumCompat", "picDraftPaths"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$5", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class EditComposerIntentParser$parseImages$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ C421710GYs $imagesParser;
    public final /* synthetic */ Ref.ObjectRef<Job> $job2;
    public final /* synthetic */ Intent $this_parseImages;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ EditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerIntentParser$parseImages$2$1$1(EditComposerIntentParser editComposerIntentParser, CancellableContinuation<? super Unit> cancellableContinuation, C421710GYs c421710GYs, Intent intent, String str, Ref.ObjectRef<Job> objectRef, Continuation<? super EditComposerIntentParser$parseImages$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerIntentParser;
        this.$continuation = cancellableContinuation;
        this.$imagesParser = c421710GYs;
        this.$this_parseImages = intent;
        this.$creationId = str;
        this.$job2 = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerIntentParser$parseImages$2$1$1(this.this$0, this.$continuation, this.$imagesParser, this.$this_parseImages, this.$creationId, this.$job2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseImages$2$1$1$3", f = "EditComposerIntentParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseImages$2$1$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CancellableContinuation<Unit> $continuation;
        public final /* synthetic */ ImageAlbum $imageAlbumCompat;
        public final /* synthetic */ ArrayList<String> $picDraftPaths;
        public final /* synthetic */ Intent $this_parseImages;
        public int label;
        public final /* synthetic */ EditComposerIntentParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(ArrayList<String> arrayList, Intent intent, EditComposerIntentParser editComposerIntentParser, ImageAlbum imageAlbum, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$picDraftPaths = arrayList;
            this.$this_parseImages = intent;
            this.this$0 = editComposerIntentParser;
            this.$imageAlbumCompat = imageAlbum;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$picDraftPaths, this.$this_parseImages, this.this$0, this.$imageAlbumCompat, this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            List<String> extraUploadFrames;
            Map<Integer, List<String>> extraUploadText;
            String path;
            List<StickerItemModel> stickerItemModelList;
            FilterBean filterBean;
            ImageCompat imageCompat;
            ImageCompat imageCompat2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList<String> arrayList = this.$picDraftPaths;
                int iIntValue = 0;
                if (arrayList != null) {
                    Intent intent = this.$this_parseImages;
                    Context context = this.this$0.LIZ;
                    ImageAlbum imageAlbum = this.$imageAlbumCompat;
                    Intrinsics.checkNotNullParameter(imageAlbum, "<this>");
                    if (arrayList.size() != imageAlbum.getContents().size()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    List<Image> contents = imageAlbum.getContents();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contents, 10));
                    Iterator<T> it = contents.iterator();
                    int i = 0;
                    while (true) {
                        extraUploadFrames = null;
                        Float filterIntensity = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Image image = (Image) next;
                        if (z) {
                            path = image.getPath();
                        } else {
                            String str = arrayList.get(i);
                            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                            path = str;
                        }
                        String originpath = image.getOriginpath();
                        if (originpath == null) {
                            originpath = new String();
                        }
                        boolean z2 = image instanceof ImageCompat;
                        if (z2 && (imageCompat2 = (ImageCompat) image) != null) {
                            stickerItemModelList = imageCompat2.getStickerItemModelList();
                        } else {
                            stickerItemModelList = null;
                        }
                        if (z2 && (imageCompat = (ImageCompat) image) != null) {
                            filterBean = imageCompat.getFilterBean();
                        } else {
                            filterBean = null;
                        }
                        FilterConfig filterConfig = image.getFilterConfig();
                        if (filterConfig != null) {
                            filterIntensity = filterConfig.getFilterIntensity();
                        }
                        arrayList2.add(new C542160L7z(path, originpath, stickerItemModelList, filterBean, filterIntensity));
                        i = i2;
                    }
                    EditComposerIntentParser editComposerIntentParser = this.this$0;
                    Pair<Integer, Integer> pair = editComposerIntentParser.LIZLLL;
                    boolean zAreEqual = Intrinsics.areEqual(editComposerIntentParser.LJII.getHdr(), Boxing.boxBoolean(true));
                    BizDataCompat bizDataCompat = this.this$0.LJIIIIZZ;
                    if (bizDataCompat != null) {
                        extraUploadText = bizDataCompat.getExtraUploadText();
                    } else {
                        extraUploadText = null;
                    }
                    BizDataCompat bizDataCompat2 = this.this$0.LJIIIIZZ;
                    if (bizDataCompat2 != null) {
                        extraUploadFrames = bizDataCompat2.getExtraUploadFrames();
                    }
                    intent.putExtra("extra_image_edit_data", C751360TSp.LIZ(context, arrayList2, pair, zAreEqual, extraUploadText, extraUploadFrames, null));
                }
                this.$this_parseImages.putExtra("is_multi_photo_mode", true);
                Intent intent2 = this.$this_parseImages;
                Integer currentIndex = this.$imageAlbumCompat.getCurrentIndex();
                if (currentIndex != null) {
                    iIntValue = currentIndex.intValue();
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012e A[LOOP:0: B:30:0x0128->B:32:0x012e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02bf  */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, kotlinx.coroutines.Job] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004a -> B:10:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004f -> B:10:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006b -> B:10:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0143 -> B:10:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0169 -> B:9:0x0036). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseImages$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
