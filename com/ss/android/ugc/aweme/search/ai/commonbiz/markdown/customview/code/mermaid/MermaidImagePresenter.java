package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid;

import X.C320070CZu;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MermaidImagePresenter {
    public static final Map<Integer, C320070CZu> LIZJ;
    public boolean LIZ;
    public C320070CZu LIZIZ;

    static {
        Map<Integer, C320070CZu> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<Integer, C320070CZu>() { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$Companion$mermaidImageCache$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<Integer, C320070CZu>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<Integer, C320070CZu>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<Integer> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<C320070CZu> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Integer> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<C320070CZu> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(Integer num) {
                return super.containsKey((Object) num);
            }

            public /* bridge */ boolean containsValue(C320070CZu c320070CZu) {
                return super.containsValue((Object) c320070CZu);
            }

            public /* bridge */ C320070CZu get(Integer num) {
                return (C320070CZu) super.get((Object) num);
            }

            public /* bridge */ C320070CZu remove(Integer num) {
                return (C320070CZu) super.remove((Object) num);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof Integer)) {
                    return false;
                }
                return containsKey((Integer) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof C320070CZu)) {
                    return false;
                }
                return containsValue((C320070CZu) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return get((Integer) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C320070CZu remove(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return remove((Integer) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Integer, C320070CZu> entry) {
                int size = size();
                Map<Integer, C320070CZu> map = MermaidImagePresenter.LIZJ;
                if (size > 20) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C320070CZu get(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return get((Integer) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return remove((Integer) obj);
            }

            public /* bridge */ C320070CZu getOrDefault(Integer num, C320070CZu c320070CZu) {
                return (C320070CZu) super.getOrDefault((Object) num, (Integer) c320070CZu);
            }

            public final /* bridge */ C320070CZu getOrDefault(Object obj, C320070CZu c320070CZu) {
                if (!(obj instanceof Integer)) {
                    return c320070CZu;
                }
                return getOrDefault((Integer) obj, c320070CZu);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof Integer)) {
                    return obj2;
                }
                return getOrDefault((Integer) obj, (C320070CZu) obj2);
            }

            public /* bridge */ boolean remove(Integer num, C320070CZu c320070CZu) {
                return super.remove((Object) num, (Object) c320070CZu);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof Integer) || !(obj2 instanceof C320070CZu)) {
                    return false;
                }
                return remove((Integer) obj, (C320070CZu) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZJ = mapSynchronizedMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r8, kotlin.coroutines.Continuation<? super X.C320070CZu> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$1
            if (r0 == 0) goto L74
            r6 = r9
            com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$1 r6 = (com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            if (r0 == 0) goto L41
            if (r0 != r3) goto L7a
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter r2 = (com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter) r2
            kotlin.ResultKt.throwOnFailure(r5)
        L2a:
            X.0CZu r5 = (X.C320070CZu) r5
            if (r5 == 0) goto L3d
            java.util.Map<java.lang.Integer, X.0CZu> r1 = com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter.LIZJ
            int r0 = r8.hashCode()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.put(r0, r5)
            r2.LIZIZ = r5
        L3d:
            r0 = 0
            r2.LIZ = r0
            return r5
        L41:
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.Map<java.lang.Integer, X.0CZu> r1 = com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter.LIZJ
            int r0 = r8.hashCode()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.Object r0 = r1.get(r0)
            X.0CZu r0 = (X.C320070CZu) r0
            r7.LIZIZ = r0
            if (r0 == 0) goto L59
            return r0
        L59:
            r7.LIZ = r3
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$info$1 r1 = new com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$info$1
            r0 = 0
            r1.<init>(r8, r0)
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r5 != r4) goto L72
            return r4
        L72:
            r2 = r7
            goto L2a
        L74:
            com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$1 r6 = new com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$1
            r6.<init>(r7, r9)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
