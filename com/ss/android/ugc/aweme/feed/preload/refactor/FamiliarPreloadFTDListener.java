package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C1023880cdr;
import X.C1024850cfQ;
import X.C1024870cfS;
import X.C175300f6;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarAvatarPreloadClearByConfigSettings;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarPreloadFTDListener implements FTDListener {
    public static volatile FamiliarPreloadFTDListener LIZ;

    public static FamiliarPreloadFTDListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarPreloadFTDListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarPreloadFTDListener();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    @Deprecated(message = "后续迁移至朋友页生命周期")
    public final void o1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        String str;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZ != FamiliarDotType.TRUE_DOT_UNREAD) {
            return;
        }
        C1024850cfQ c1024850cfQ = info.LIZLLL;
        if (info.LIZIZ.contains(FTDShowResult.AVATAR_SUCCESS)) {
            if (c1024850cfQ != null) {
                str = c1024850cfQ.LIZ;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                FamiliarFeedPreloadManager.f.LJJJ(true);
                return;
            }
        }
        if (!info.LIZ() || !C175300f6.LIZ) {
            return;
        }
        FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
        familiarFeedPreloadManager.LJJIIZ("头像未展示时,预加载红点对应 aweme");
        familiarFeedPreloadManager.LJJJ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(X.C1024870cfS r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto La
            com.ss.android.ugc.aweme.familiar.param.FamiliarDotType r1 = r7.LIZ
        L5:
            com.ss.android.ugc.aweme.familiar.param.FamiliarDotType r0 = com.ss.android.ugc.aweme.familiar.param.FamiliarDotType.TRUE_DOT_UNREAD
            if (r1 == r0) goto Lc
            return
        La:
            r1 = r5
            goto L5
        Lc:
            X.0cfQ r1 = r7.LIZLLL
            if (r1 == 0) goto Lb3
            java.lang.String r0 = r1.LIZ
            java.lang.String r4 = r1.LJ
        L14:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            r2 = 1
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager r0 = com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager.f
            r0.LJJJ(r2)
        L20:
            if (r4 == 0) goto L8c
            int r0 = r4.length()
            if (r0 == 0) goto L8c
            X.0cfQ r0 = r7.LIZLLL
            if (r0 == 0) goto Lb0
            java.lang.String r1 = r0.LJFF
        L2e:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.preload.exp.FamiliarAvatarPreloadClearTypeSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            if (r0 == 0) goto L8c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.preload.exp.FamiliarAvatarPreloadClearByAidSettings.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.preload.exp.FamiliarAvatarPreloadClearByAidSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager r3 = com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager.f
            if (r4 == 0) goto Lb7
            r3.getClass()
            int r0 = r4.length()
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r1 = r3.a
            if (r1 == 0) goto L8c
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L8c
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L76
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L8d
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8d
        L76:
            r2 = 0
        L77:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isStashContainsAid = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.LJJIIZ(r0)
            if (r2 != 0) goto Lb7
        L8c:
            return
        L8d:
            java.util.Iterator r1 = r1.iterator()
        L91:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lae
            java.lang.String r0 = r0.getAid()
        La7:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L91
            goto L77
        Lae:
            r0 = r5
            goto La7
        Lb0:
            r1 = r5
            goto L2e
        Lb3:
            r0 = r5
            r4 = r5
            goto L14
        Lb7:
            r3.LJJIJLIJ()
            return
        Lbb:
            com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager r0 = com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager.f
            r0.LJJIJLIJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarPreloadFTDListener.p1(X.0cfS):void");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (i == 53 && C1023880cdr.LIZ()) {
            FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
            familiarFeedPreloadManager.getClass();
            if (!((Boolean) FamiliarAvatarPreloadClearByConfigSettings.LIZ.getValue()).booleanValue()) {
                familiarFeedPreloadManager.LJJIIZ("onSocialCountResponse not clear by config");
                return;
            }
            Set setLJFF = NoticeManager.LJFF();
            if (setLJFF != null && !setLJFF.isEmpty()) {
                return;
            }
            familiarFeedPreloadManager.LJJIJLIJ();
            familiarFeedPreloadManager.LJJIIZ("onSocialCountResponse clear by config");
        }
    }
}
