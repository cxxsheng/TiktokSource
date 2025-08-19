package com.ss.android.ugc.aweme.tools.draft.service2;

import X.C756200Teh;
import Y.AComparatorS63S0000000_9;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftQueryService implements IDraftQueryService {
    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService
    public final List<AwemeDraft> queryMomentDraft() {
        List<String> draftKeyList = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNewMomentDraftService().getDraftKeyList();
        ArrayList arrayList = new ArrayList();
        for (String str : draftKeyList) {
            AwemeDraft awemeDraftQueryDraft = queryDraft(str, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(458)));
            if (awemeDraftQueryDraft == null) {
                C756200Teh.LIZJ(str);
            } else if (awemeDraftQueryDraft.LJJIJIL() == 1059 && FileUtils.LIZJ(awemeDraftQueryDraft.LJLJLJ().getCoverImagePath()) && awemeDraftQueryDraft.LJLJLLL() != 41) {
                arrayList.add(awemeDraftQueryDraft);
            } else {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().deleteDraft(awemeDraftQueryDraft.LLIIIZ(), awemeDraftQueryDraft, "delete_moment_draft");
                C756200Teh.LIZJ(str);
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS63S0000000_9(18));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService
    public final AwemeDraft queryDraft(String primaryKey, RestoreRequest request) {
        Intrinsics.checkNotNullParameter(primaryKey, "primaryKey");
        Intrinsics.checkNotNullParameter(request, "request");
        return DraftQueryComponent.LJFF.queryDraft(primaryKey);
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService
    public final <T extends BriefAwemeDraft> List<T> queryDrafts(Class<T> clazz, RestoreRequest request) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(request, "request");
        return DraftQueryComponent.LJFF.queryDrafts(clazz, request.getFilter());
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService
    public final <T extends BriefAwemeDraft> List<T> queryVisibleDrafts(Class<T> clazz, RestoreRequest request) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(request, "request");
        return DraftQueryComponent.LJFF.queryVisibleDrafts(clazz);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService
    /* renamed from: restoreDraft-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext> java.lang.Object mo958restoreDraft0E7RQCE(com.ss.android.ugc.aweme.draft.model.AwemeDraft r7, com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest r8, kotlin.coroutines.Continuation<? super kotlin.Result<? extends T>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$1
            if (r0 == 0) goto L41
            r5 = r9
            com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$1 r5 = (com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L41
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L47
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.draft.core.DraftScope r0 = com.ss.android.ugc.aweme.draft.core.DraftScope.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = r0.getCoroutineContext()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$2 r1 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$2
            r0 = 0
            r1.<init>(r8, r7, r6, r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L41:
            com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$1 r5 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$1
            r5.<init>(r6, r9)
            goto L12
        L47:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService.mo958restoreDraft0E7RQCE(com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
