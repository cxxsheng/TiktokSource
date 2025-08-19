package com.ss.android.ugc.aweme.storage.whitelist;

import X.AnonymousClass1851;
import X.C01Z8;
import X.C757840ThL;
import X.C757850ThM;
import X.InterfaceC755500TdZ;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class AVStorageWhiteListService implements InterfaceC755500TdZ {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AVStorageWhiteListService$settingsWhiteList$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.storage.whitelist.AVStorageWhiteListService$settingsWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            List<String> cacheCleanDefaultWhiteList = C01Z8.LIZIZ.LIZ.getCacheCleanDefaultWhiteList();
            Intrinsics.checkNotNullExpressionValue(cacheCleanDefaultWhiteList, "getCacheCleanDefaultWhiteList(...)");
            return CollectionsKt___CollectionsKt.toSet(cacheCleanDefaultWhiteList);
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyKt.lazyOf(new C757850ThM());
    public final Lazy LIZJ = LazyKt__LazyKt.lazyOf(new Object() { // from class: X.0ThO
    });
    public final Lazy LIZLLL = LazyKt__LazyKt.lazyOf(new C757840ThL());
    public final Set<String> LJ = AnonymousClass1851.LIZJ();

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
    public final void onDraftDelete(List<? extends AwemeDraft> drafts, boolean z) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
    public final void onDraftUpdate(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
    }

    @Override // X.InterfaceC755500TdZ
    public final Set<String> LIZIZ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll((Set) this.LIZ.getValue());
        return linkedHashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    @Override // X.InterfaceC755500TdZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set<java.lang.String> getPrefixWhiteList() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storage.whitelist.AVStorageWhiteListService.getPrefixWhiteList():java.util.Set");
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
    public final void onDraftSave(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        ((C757840ThL) this.LIZLLL.getValue()).LIZ.set(true);
    }

    @Override // X.InterfaceC755500TdZ
    public final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        C757850ThM c757850ThM = (C757850ThM) this.LIZIZ.getValue();
        c757850ThM.getClass();
        if (StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        boolean zAdd = c757850ThM.LIZIZ.add(str);
        c757850ThM.LIZ.set(zAdd);
        return zAdd;
    }
}
