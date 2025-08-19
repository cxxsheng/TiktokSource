package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C549800LaZ;
import X.C549830Lac;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ResourceUrlValidTimeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public final class BatchUrlListUseCase {
    public final C549800LaZ LIZ;

    public BatchUrlListUseCase(C549800LaZ fetchUrlListUseCase) {
        Intrinsics.checkNotNullParameter(fetchUrlListUseCase, "fetchUrlListUseCase");
        this.LIZ = fetchUrlListUseCase;
    }

    public final Flow<List<UrlModel>> LIZ(List<ChatThemeBg> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        IMLog2.LIZ(IMModuleTag.CHAT_THEME, "batchFetchAndSetUrlModel theme", null);
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (ChatThemeBg chatThemeBg : infoList) {
            UrlModel urlModel = chatThemeBg.getUrlModel();
            UrlModel urlModel2 = new UrlModel();
            if (urlModel != null) {
                arrayList.add(urlModel);
            } else if (StringExtKt.isNotNullOrEmpty(chatThemeBg.getUrl())) {
                urlModel2.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(chatThemeBg.getUrl()));
                UrlModel urlModelConvert = EncryptUrlModel.convert(urlModel2, chatThemeBg.getSkey());
                if (urlModelConvert != null) {
                    chatThemeBg.setUrlModel(urlModelConvert);
                    arrayList.add(urlModelConvert);
                }
            } else if (chatThemeBg.isDefaultBg()) {
                chatThemeBg.setUrlModel(urlModel2);
                arrayList.add(urlModel2);
            } else {
                arrayList2.add(chatThemeBg);
            }
        }
        if (arrayList2.isEmpty()) {
            return FlowKt.flow(new BatchUrlListUseCase$batchFetchAndSetUrlModel$2(arrayList, null));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ChatThemeBg chatThemeBg2 = (ChatThemeBg) it.next();
            long jLIZ = ResourceUrlValidTimeSettings.LIZ();
            Intrinsics.checkNotNullParameter(chatThemeBg2, "<this>");
            arrayList3.add(new C549830Lac(chatThemeBg2.getOid(), "", jLIZ));
        }
        IMLog2.LJIIJ(IMModuleTag.CHAT_THEME, "fetchUrlListUseCase", null);
        C549800LaZ c549800LaZ = this.LIZ;
        c549800LaZ.getClass();
        final Flow flowFlowOn = FlowKt.flowOn(FlowKt.m3542catch(FlowKt.flow(new FetchUrlListUseCase$execute$1(arrayList3, null)), new FlowUseCase$invoke$1(null)), c549800LaZ.LIZ);
        return new Flow<List<? extends UrlModel>>() { // from class: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super List<? extends UrlModel>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, arrayList, arrayList2), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ List b;
                public final /* synthetic */ List c;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1$2", f = "ChatThemeDataUseCase.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, List list, List list2) {
                    this.a = flowCollector;
                    this.b = list;
                    this.c = list2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
                /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection] */
                /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        r13 = this;
                        boolean r0 = r15 instanceof com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto Lda
                        r5 = r15
                        com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto Lda
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto Le1
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r13.a
                        kotlin.Result r14 = (kotlin.Result) r14
                        java.lang.Object r1 = r14.m1875unboximpl()
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                        r12 = 0
                        if (r0 == 0) goto L38
                        r1 = r12
                    L38:
                        java.util.List r1 = (java.util.List) r1
                        if (r1 == 0) goto Lc7
                        java.lang.String r9 = ""
                        java.util.ArrayList r10 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                        r10.<init>(r0)
                        java.util.Iterator r7 = r1.iterator()
                    L4d:
                        boolean r0 = r7.hasNext()
                        if (r0 == 0) goto L77
                        java.lang.Object r2 = r7.next()
                        X.0Fu1 r2 = (X.C408980Fu1) r2
                        com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r1 = new com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel
                        r1.<init>()
                        java.util.List r0 = r2.LIZIZ()
                        r1.setUrlListWithSize(r9, r0)
                        java.lang.String r0 = r2.LIZ()
                        r1.setUri(r0)
                        java.lang.String r0 = r2.LIZ()
                        r1.setOid(r0)
                        r10.add(r1)
                        goto L4d
                    L77:
                        java.util.ArrayList r8 = new java.util.ArrayList
                        r8.<init>()
                        java.util.Iterator r11 = r10.iterator()
                    L80:
                        boolean r0 = r11.hasNext()
                        if (r0 == 0) goto Lcb
                        java.lang.Object r10 = r11.next()
                        com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r10 = (com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel) r10
                        java.util.List r0 = r13.c
                        java.util.Iterator r7 = r0.iterator()
                    L92:
                        boolean r0 = r7.hasNext()
                        if (r0 == 0) goto Lc5
                        java.lang.Object r2 = r7.next()
                        r0 = r2
                        com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg r0 = (com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg) r0
                        java.lang.String r1 = r0.getOid()
                        java.lang.String r0 = r10.getOid()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L92
                    Lad:
                        com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg r2 = (com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg) r2
                        if (r2 == 0) goto L80
                        java.lang.String r0 = r2.getSkey()
                        r10.setSkey(r0)
                        com.ss.android.ugc.aweme.base.model.UrlModel r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel.convert(r10, r9)
                        r2.setUrlModel(r0)
                        if (r0 == 0) goto L80
                        r8.add(r0)
                        goto L80
                    Lc5:
                        r2 = r12
                        goto Lad
                    Lc7:
                        java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
                    Lcb:
                        java.util.List r0 = r13.b
                        java.util.List r0 = kotlin.collections.CollectionsKt.plus(r8, r0)
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r0, r5)
                        if (r0 != r4) goto L22
                        return r4
                    Lda:
                        com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1$2$1
                        r5.<init>(r15)
                        goto L12
                    Le1:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
    }
}
