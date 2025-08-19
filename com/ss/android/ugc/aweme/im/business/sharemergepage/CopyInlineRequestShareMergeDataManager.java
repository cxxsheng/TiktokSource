package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C580530Mj2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CopyInlineRequestShareMergeDataManager extends ShareMergeDataManager {
    public final C580530Mj2 LJ;
    public final CopyRequestShareMergeDataManager LJFF;

    @Override // com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager
    public final boolean LJI(long j, long j2) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager
    public final Object LJIIJ(List<Long> list, List<ShareMergeMsgDbModel> list2, List<ShareMergeItem> list3, boolean z, Continuation<? super List<Message>> continuation) {
        return LJIILIIL(this, list, list2, list3, z, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Mj2] */
    public CopyInlineRequestShareMergeDataManager(final Message originMsg) {
        super(originMsg);
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        this.LJ = new ShareMergeDataManager(originMsg) { // from class: X.0Mj2
            @Override // com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager
            public final boolean LJI(long j, long j2) {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(originMsg);
                Intrinsics.checkNotNullParameter(originMsg, "originMsg");
            }

            @Override // com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager
            public final Message LIZLLL(ShareMergeItem item) {
                Intrinsics.checkNotNullParameter(item, "item");
                IMModuleTag iMModuleTag = IMModuleTag.SHARE_MERGE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("this manager should not run here, item is ");
                sb.append(item);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return super.LIZLLL(item);
            }

            @Override // com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager
            public final Object LJIIJ(List<Long> list, List<ShareMergeMsgDbModel> list2, List<ShareMergeItem> list3, boolean z, Continuation<? super List<Message>> continuation) throws Exception {
                List<MergeMsgInfo> inlineContent;
                Object next;
                boolean z2;
                ShareMergeContent shareMergeContentLJ = LJ();
                if (shareMergeContentLJ != null && (inlineContent = shareMergeContentLJ.getInlineContent()) != null) {
                    long jLIZ = C539460Kyz.LIZ();
                    ArrayList arrayList = new ArrayList();
                    try {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Boxing.boxLong(((ShareMergeMsgDbModel) it.next()).getMsgId()));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : inlineContent) {
                            if (true ^ arrayList2.contains(Boxing.boxLong(((MergeMsgInfo) obj).getMsgId()))) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            MergeMsgInfo mergeMsgInfo = (MergeMsgInfo) it2.next();
                            Iterator<T> it3 = list3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (((ShareMergeItem) next).getMsgId() == mergeMsgInfo.getMsgId()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            arrayList4.add(C580680MjH.LIZIZ(mergeMsgInfo, (ShareMergeItem) next, LJ()));
                        }
                        arrayList.addAll(arrayList4);
                        LJIIL(jLIZ, arrayList);
                        return arrayList;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.CopyInlineShareMergeDataManager", "renet1ms", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZJ(IMModuleTag.SHARE_MERGE, "some errors occur " + e);
                        throw new Exception(e);
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
        this.LJFF = new CopyRequestShareMergeDataManager(originMsg);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object LJIILIIL(com.ss.android.ugc.aweme.im.business.sharemergepage.CopyInlineRequestShareMergeDataManager r15, java.util.List<java.lang.Long> r16, java.util.List<com.bytedance.im.core.model.ShareMergeMsgDbModel> r17, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem> r18, boolean r19, kotlin.coroutines.Continuation<? super java.util.List<com.bytedance.im.core.model.Message>> r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.CopyInlineRequestShareMergeDataManager.LJIILIIL(com.ss.android.ugc.aweme.im.business.sharemergepage.CopyInlineRequestShareMergeDataManager, java.util.List, java.util.List, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
