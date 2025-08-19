package com.ss.android.ugc.aweme.album.als.search;

import X.C0MDO;
import X.C505060Jkb;
import X.C526060KdN;
import X.C526220Kdd;
import X.InterfaceC526240Kdf;
import X.InterfaceC526250Kdg;
import X.InterfaceC526260Kdh;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1", f = "AlbumSearchCategoryTagComponent.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AlbumSearchTagModel $searchCategoryTagModel;
    public int label;
    public final /* synthetic */ AlbumSearchCategoryTagComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1(AlbumSearchTagModel albumSearchTagModel, AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent, Continuation<? super AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1> continuation) {
        super(2, continuation);
        this.$searchCategoryTagModel = albumSearchTagModel;
        this.this$0 = albumSearchCategoryTagComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1(this.$searchCategoryTagModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1$1", f = "AlbumSearchCategoryTagComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map<String, C526220Kdd> $result;
        public int label;
        public final /* synthetic */ AlbumSearchCategoryTagComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent, Map<String, C526220Kdd> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = albumSearchCategoryTagComponent;
            this.$result = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int size;
            Integer tagType;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent = this.this$0;
                AlbumSearchTagModel albumSearchTagModel = ((AvAlbumModel) albumSearchCategoryTagComponent.c.getValue(albumSearchCategoryTagComponent, AlbumSearchCategoryTagComponent.h[0])).g5;
                if (albumSearchTagModel != null) {
                    Map<String, C526220Kdd> map = this.$result;
                    AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent2 = this.this$0;
                    if (map.keySet().contains("全部")) {
                        size = map.size() - 1;
                    } else {
                        size = map.size();
                    }
                    albumSearchTagModel.setTagNum(Boxing.boxInt(size));
                    if (size > 0) {
                        albumSearchTagModel.setHasTagRecommend(Boxing.boxBoolean(true));
                        albumSearchTagModel.setNoRecommendReason(null);
                    } else {
                        albumSearchTagModel.setHasTagRecommend(Boxing.boxBoolean(false));
                        albumSearchTagModel.setNoRecommendReason("no_sucai");
                    }
                    Integer searchScene = albumSearchTagModel.getSearchScene();
                    if (searchScene != null && searchScene.intValue() == 4 && (tagType = albumSearchTagModel.getTagType()) != null && tagType.intValue() == 3) {
                        String strLIZ = StyleRecommendTextManager.LIZ(13);
                        String str = (String) CollectionsKt___CollectionsKt.firstOrNull(map.keySet());
                        if (str != null) {
                            albumSearchTagModel.setTagText(str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZ);
                            sb.append((char) 8220);
                            sb.append(str);
                            sb.append((char) 8221);
                            albumSearchTagModel.setSearchBarHint(StringBuilderCache.release(sb));
                            InterfaceC526240Kdf interfaceC526240Kdf = (InterfaceC526240Kdf) albumSearchCategoryTagComponent2.findReadyComponent(albumSearchCategoryTagComponent2, InterfaceC526240Kdf.class);
                            if (interfaceC526240Kdf != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strLIZ);
                                sb2.append((char) 8220);
                                sb2.append(str);
                                sb2.append((char) 8221);
                                interfaceC526240Kdf.Cd1(StringBuilderCache.release(sb2));
                                interfaceC526240Kdf.QF();
                            }
                        }
                    }
                }
                ChooseMediaViewModel chooseMediaViewModelT0 = this.this$0.t0();
                Map<String, C526220Kdd> mediaList = this.$result;
                chooseMediaViewModelT0.getClass();
                Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                chooseMediaViewModelT0.p.setValue(new C526060KdN(null, false, "", mediaList, 1));
                AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent3 = this.this$0;
                InterfaceC526250Kdg interfaceC526250Kdg = (InterfaceC526250Kdg) albumSearchCategoryTagComponent3.findReadyComponent(albumSearchCategoryTagComponent3, InterfaceC526250Kdg.class);
                if (interfaceC526250Kdg != null) {
                    interfaceC526250Kdg.Jn();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        String tagJson;
        Map<String, C526220Kdd> mapLIZIZ;
        List<String> tagKeyWords;
        String tagText;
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
            Integer maxTagCategory = this.$searchCategoryTagModel.getMaxTagCategory();
            if (maxTagCategory != null) {
                iIntValue = maxTagCategory.intValue();
            } else {
                iIntValue = -1;
            }
            Integer tagType = this.$searchCategoryTagModel.getTagType();
            if (tagType != null && tagType.intValue() == 1 && (tagText = this.$searchCategoryTagModel.getTagText()) != null && !StringsKt__StringsKt.isBlank(tagText)) {
                InterfaceC526260Kdh interfaceC526260Kdh = (InterfaceC526260Kdh) this.this$0.g.getValue();
                String tagText2 = this.$searchCategoryTagModel.getTagText();
                Intrinsics.checkNotNull(tagText2);
                mapLIZIZ = C505060Jkb.LIZIZ(interfaceC526260Kdh.LJFF(tagText2, this.$searchCategoryTagModel.getSearchScene(), iIntValue, MyMediaModel.class));
            } else {
                Integer tagType2 = this.$searchCategoryTagModel.getTagType();
                if (tagType2 != null && tagType2.intValue() == 2 && (tagKeyWords = this.$searchCategoryTagModel.getTagKeyWords()) != null && !tagKeyWords.isEmpty()) {
                    InterfaceC526260Kdh interfaceC526260Kdh2 = (InterfaceC526260Kdh) this.this$0.g.getValue();
                    List<String> tagKeyWords2 = this.$searchCategoryTagModel.getTagKeyWords();
                    Intrinsics.checkNotNull(tagKeyWords2);
                    mapLIZIZ = C505060Jkb.LIZIZ(interfaceC526260Kdh2.LJIIJJI(tagKeyWords2, this.$searchCategoryTagModel.getSearchScene(), iIntValue, MyMediaModel.class));
                } else {
                    Integer tagType3 = this.$searchCategoryTagModel.getTagType();
                    if (tagType3 != null && tagType3.intValue() == 3 && (tagJson = this.$searchCategoryTagModel.getTagJson()) != null && !StringsKt__StringsKt.isBlank(tagJson)) {
                        InterfaceC526260Kdh interfaceC526260Kdh3 = (InterfaceC526260Kdh) this.this$0.g.getValue();
                        String tagJson2 = this.$searchCategoryTagModel.getTagJson();
                        Intrinsics.checkNotNull(tagJson2);
                        mapLIZIZ = C505060Jkb.LIZIZ(interfaceC526260Kdh3.LJI(tagJson2, this.$searchCategoryTagModel.getSearchScene(), iIntValue, MyMediaModel.class));
                    }
                }
            }
            if (mapLIZIZ != null) {
                HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, mapLIZIZ, null);
                this.label = 1;
                if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
