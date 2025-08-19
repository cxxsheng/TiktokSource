package com.ss.android.ugc.aweme.social.modelparser;

import X.C0G9Q;
import X.C0L7O;
import X.C0L7P;
import X.C0L7S;
import X.C0L7Y;
import X.C1020003s3;
import X.C425250GfA;
import X.C542160L7z;
import X.C751360TSp;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.ugc.aweme.filter.FilterConfig;
import java.util.ArrayList;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseImages$2$1$1", f = "EditComposerModelParser.kt", i = {1, 2, 2, 3}, l = {729, 739, 748, 752}, m = "invokeSuspend", n = {"picDraftPaths", "picDraftPaths", "image", "picDraftPaths"}, s = {"L$0", "L$0", "L$3", "L$0"})
/* loaded from: classes5.dex */
public final class EditComposerModelParser$parseImages$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ C0G9Q $imagesParser;
    public final /* synthetic */ Intent $intent;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerModelParser$parseImages$2$1$1(EditComposerModelParser editComposerModelParser, Continuation<? super Unit> continuation, C0G9Q c0g9q, Intent intent, Continuation<? super EditComposerModelParser$parseImages$2$1$1> continuation2) {
        super(2, continuation2);
        this.this$0 = editComposerModelParser;
        this.$continuation = continuation;
        this.$imagesParser = c0g9q;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$parseImages$2$1$1(this.this$0, this.$continuation, this.$imagesParser, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseImages$2$1$1$2", f = "EditComposerModelParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseImages$2$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Continuation<Unit> $continuation;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ ArrayList<String> $picDraftPaths;
        public int label;
        public final /* synthetic */ EditComposerModelParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(ArrayList<String> arrayList, Intent intent, EditComposerModelParser editComposerModelParser, Continuation<? super Unit> continuation, Continuation<? super AnonymousClass2> continuation2) {
            super(2, continuation2);
            this.$picDraftPaths = arrayList;
            this.$intent = intent;
            this.this$0 = editComposerModelParser;
            this.$continuation = continuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$picDraftPaths, this.$intent, this.this$0, this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            Map<Integer, ? extends List<String>> map;
            List<String> list;
            Boolean bool;
            boolean z;
            String str;
            String str2;
            Float filterIntensity;
            FilterConfig filterConfigLIZ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList<String> arrayList2 = this.$picDraftPaths;
                if (arrayList2 != null) {
                    Intent intent = this.$intent;
                    EditComposerModelParser editComposerModelParser = this.this$0;
                    Context context = editComposerModelParser.LIZ;
                    C425250GfA c425250GfA = editComposerModelParser.LIZIZ.LJI;
                    if (c425250GfA != null) {
                        int i = 0;
                        if (arrayList2.size() != c425250GfA.LIZ().size()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        List<C0L7S> listLIZ = c425250GfA.LIZ();
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                        for (Object obj2 : listLIZ) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C0L7S c0l7s = (C0L7S) obj2;
                            if (z) {
                                str = c0l7s.LIZ;
                            } else {
                                String str3 = arrayList2.get(i);
                                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                                str = str3;
                            }
                            if (C1020003s3.LIZIZ(c0l7s.LIZIZ)) {
                                str2 = c0l7s.LIZ;
                            } else {
                                str2 = c0l7s.LIZIZ;
                            }
                            List<? extends StickerItemModel> list2 = c0l7s.LJFF;
                            FilterBean filterBean = c0l7s.LJI;
                            C0L7Y c0l7y = c0l7s.LJ;
                            if (c0l7y != null && (filterConfigLIZ = c0l7y.LIZ()) != null) {
                                filterIntensity = filterConfigLIZ.getFilterIntensity();
                            } else {
                                filterIntensity = null;
                            }
                            arrayList.add(new C542160L7z(str, str2, list2, filterBean, filterIntensity, c0l7s.LJII));
                            i = i2;
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                    EditComposerModelParser editComposerModelParser2 = this.this$0;
                    Pair<Integer, Integer> pair = editComposerModelParser2.LJFF;
                    C0L7O c0l7o = editComposerModelParser2.LIZIZ;
                    boolean z2 = c0l7o.LJIILL;
                    C0L7P c0l7p = c0l7o.LJIIIZ;
                    if (c0l7p != null) {
                        map = c0l7p.LJIIL;
                        list = c0l7p.LIZJ;
                    } else {
                        map = null;
                        list = null;
                    }
                    C425250GfA c425250GfA2 = c0l7o.LJI;
                    if (c425250GfA2 != null) {
                        bool = c425250GfA2.LIZLLL;
                    } else {
                        bool = null;
                    }
                    intent.putExtra("extra_image_edit_data", C751360TSp.LIZ(context, arrayList, pair, z2, map, list, bool));
                }
                this.$intent.putExtra("is_multi_photo_mode", true);
                Intent intent2 = this.$intent;
                C425250GfA c425250GfA3 = this.this$0.LIZIZ.LJI;
                Intrinsics.checkNotNull(c425250GfA3);
                intent2.putExtra("extra_initial_image_index", c425250GfA3.LJ);
                Continuation<Unit> continuation = this.$continuation;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                continuation.resumeWith(unit);
                return unit;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0138 A[LOOP:0: B:33:0x0132->B:35:0x0138, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0053 -> B:10:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x014a -> B:10:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x016f -> B:9:0x002c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseImages$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
