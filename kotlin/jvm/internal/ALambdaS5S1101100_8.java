package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS5S1101100_8 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS5S1101100_8 r8, java.lang.Object r9) {
        /*
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter r0 = (com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter) r0
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.feed.param.FeedParam> r0 = r0.a
            r7 = 0
            if (r0 == 0) goto L39
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L39
            android.content.Context r2 = r0.getBaseContext()
            if (r2 == 0) goto L39
            int r3 = r8.i2
            java.lang.Object r1 = r8.l1
            com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter r1 = (com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter) r1
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType.DELETE
            int r0 = r0.getValue()
            if (r3 != r0) goto L60
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.feed.param.FeedParam> r0 = r1.a
            if (r0 == 0) goto L7a
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L7a
            r0 = 2131850131(0x7f117393, float:1.9333816E38)
            java.lang.String r0 = r1.getString(r0)
        L36:
            com.bytedance.dux.toast.DuxToast.showText(r2, r0)
        L39:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils.LIZ
            long r1 = r8.j3
            java.lang.String r0 = r8.s0
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r0)
            int r4 = r8.i2
            r5 = 0
            java.lang.String r6 = "detail"
            boolean r0 = r9 instanceof java.lang.Exception
            if (r0 == 0) goto L56
            if (r9 == 0) goto L56
            int r0 = X.C21237017wz.LIZ(r9)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L56:
            java.lang.String r8 = r9.getMessage()
            com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils.LJFF(r1, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L60:
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType.RESTORE
            int r0 = r0.getValue()
            if (r3 != r0) goto L7c
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.feed.param.FeedParam> r0 = r1.a
            if (r0 == 0) goto L7a
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L7a
            r0 = 2131850137(0x7f117399, float:1.9333828E38)
            java.lang.String r0 = r1.getString(r0)
            goto L36
        L7a:
            r0 = r7
            goto L36
        L7c:
            java.lang.String r0 = ""
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S1101100_8.invoke$1(kotlin.jvm.internal.ALambdaS5S1101100_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS5S1101100_8 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S1101100_8.invoke$0(kotlin.jvm.internal.ALambdaS5S1101100_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1101100_8(RecentDeleteDetailFeedBottomPresenter recentDeleteDetailFeedBottomPresenter, String str, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = recentDeleteDetailFeedBottomPresenter;
        this.s0 = str;
        this.i2 = i;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1101100_8(RecentDeleteDetailFeedBottomPresenter recentDeleteDetailFeedBottomPresenter, long j, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = recentDeleteDetailFeedBottomPresenter;
        this.j3 = j;
        this.s0 = str;
        this.i2 = i;
    }
}
