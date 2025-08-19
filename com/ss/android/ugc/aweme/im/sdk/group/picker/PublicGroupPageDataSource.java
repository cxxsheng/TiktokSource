package com.ss.android.ugc.aweme.im.sdk.group.picker;

import X.C1740710vI2;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* loaded from: classes31.dex */
public final class PublicGroupPageDataSource extends SupportPageDataSource<SelfFansGroup> {
    public long LJ;
    public boolean LJFF = true;

    @Override // X.AbstractC1836530xma
    public final void LJFF() {
        this.LJ = 0L;
        this.LJFF = true;
        this.LIZ.clear();
    }

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        int iIntValue;
        String string;
        SelfFansGroup selfFansGroup = (SelfFansGroup) obj;
        if (selfFansGroup == null) {
            return null;
        }
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationId(String.valueOf(selfFansGroup.LJFF()));
        iMConversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
        iMConversation.setConversationName(selfFansGroup.LJII());
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(selfFansGroup.LJI()));
        iMConversation.setConversationAvatar(urlModel);
        Integer numLJIIIIZZ = selfFansGroup.LJIIIIZZ();
        if (numLJIIIIZZ != null) {
            iIntValue = numLJIIIIZZ.intValue();
        } else {
            iIntValue = 0;
        }
        iMConversation.setConversationMemberCount(iIntValue);
        if (!TextUtils.isEmpty(selfFansGroup.LIZLLL())) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113df5, selfFansGroup.LIZLLL());
        } else {
            string = "";
        }
        iMConversation.setGroupLimitDetail(string);
        return iMConversation;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:11:0x002c). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource, X.AbstractC1836530xma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource$getData$1
            if (r0 == 0) goto L6a
            r5 = r10
            com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource$getData$1 r5 = (com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource$getData$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6a
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r7 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L60
            if (r0 != r4) goto L71
            int r9 = r5.I$0
            java.lang.Object r3 = r5.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource r2 = (com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L2c:
            java.util.List r7 = (java.util.List) r7
            int r1 = r7.size()
            r0 = 0
            kotlin.Pair r0 = r2.LJIIIZ(r1, r0, r7)
            java.lang.Object r1 = r0.getSecond()
            java.util.List r1 = (java.util.List) r1
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r2.LIZ
            r0.addAll(r1)
            r3.addAll(r1)
        L45:
            int r0 = r3.size()
            if (r0 >= r9) goto L70
            boolean r0 = r2.LJFF
            if (r0 == 0) goto L70
            int r0 = r2.LIZJ
            r5.L$0 = r2
            r5.L$1 = r3
            r5.I$0 = r9
            r5.label = r4
            java.lang.Object r7 = r2.LJIIJJI(r9, r0, r5)
            if (r7 != r6) goto L2c
            return r6
        L60:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2 = r8
            goto L45
        L6a:
            com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource$getData$1 r5 = new com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource$getData$1
            r5.<init>(r8, r10)
            goto L12
        L70:
            return r3
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource
    public final Object LJIIJJI(int i, int i2, Continuation<? super List<? extends SelfFansGroup>> continuation) throws ExecutionException, InterruptedException {
        Integer numBoxInt;
        String str;
        Integer numBoxInt2;
        Long nextCursor;
        Boolean hasMore;
        long jLongValue;
        boolean zBooleanValue;
        List<SelfFansGroup> groupList;
        Boolean hasMore2;
        Long nextCursor2;
        List<SelfFansGroup> groupList2;
        if (!this.LJFF) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            CreatorFansGroupApi.LIZ.getClass();
            SelfFansGroupResponse selfFansGroupResponse = CreatorFansGroupApi.Companion.LIZ().getSelfFansGroup(Boxing.boxLong(this.LJ), "PublicGroupPageDataSource", null, null, null, Boxing.boxInt(2)).get();
            IMModuleTag iMModuleTag = IMModuleTag.COMMENT_GROUP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getOriginPageList getSelfFansGroup rsp statusCode:");
            if (selfFansGroupResponse == null) {
                numBoxInt = null;
            } else {
                numBoxInt = Boxing.boxInt(selfFansGroupResponse.status_code);
            }
            sb.append(numBoxInt);
            sb.append(", statusMsg:");
            if (selfFansGroupResponse == null) {
                str = null;
            } else {
                str = selfFansGroupResponse.status_msg;
            }
            sb.append(str);
            sb.append(", groupListSize:");
            if (selfFansGroupResponse == null || (groupList2 = selfFansGroupResponse.getGroupList()) == null) {
                numBoxInt2 = null;
            } else {
                numBoxInt2 = Boxing.boxInt(groupList2.size());
            }
            sb.append(numBoxInt2);
            sb.append(", nextCursor:");
            if (selfFansGroupResponse == null) {
                nextCursor = null;
            } else {
                nextCursor = selfFansGroupResponse.getNextCursor();
            }
            sb.append(nextCursor);
            sb.append(", hasMore:");
            if (selfFansGroupResponse == null) {
                hasMore = null;
            } else {
                hasMore = selfFansGroupResponse.getHasMore();
            }
            sb.append(hasMore);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (selfFansGroupResponse == null || (nextCursor2 = selfFansGroupResponse.getNextCursor()) == null) {
                jLongValue = Long.MAX_VALUE;
            } else {
                jLongValue = nextCursor2.longValue();
            }
            this.LJ = jLongValue;
            if (selfFansGroupResponse == null || (hasMore2 = selfFansGroupResponse.getHasMore()) == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = hasMore2.booleanValue();
            }
            this.LJFF = zBooleanValue;
            if (selfFansGroupResponse == null || (groupList = selfFansGroupResponse.getGroupList()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return groupList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.pic.PublicGroupPageDataSource", "goripagli", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.COMMENT_GROUP;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getOriginPageList catch: ");
            sb2.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
