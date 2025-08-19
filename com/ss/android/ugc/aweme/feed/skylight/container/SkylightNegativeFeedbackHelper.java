package com.ss.android.ugc.aweme.feed.skylight.container;

import X.C141Y;
import X.C143S;
import X.C143U;
import X.C143V;
import X.C939740aS9;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SkyLightRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SkylightNegativeFeedbackHelper {
    public static int LJFF;
    public final RecyclerView LIZ;
    public final LinearLayoutManager LIZIZ;
    public final C143V LIZJ;
    public final C143S LIZLLL;
    public final List<C143U> LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UserAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UserAction[] $VALUES;
        public static final UserAction CLOSE;
        public static final UserAction REFRESH;
        public static final UserAction SLIDE;
        public final String action;

        public static EnumEntries<UserAction> getEntries() {
            return $ENTRIES;
        }

        public final String getAction() {
            return this.action;
        }

        public static UserAction[] values() {
            return (UserAction[]) $VALUES.clone();
        }

        static {
            UserAction userAction = new UserAction("CLOSE", 0, "close");
            CLOSE = userAction;
            UserAction userAction2 = new UserAction("SLIDE", 1, "slide");
            SLIDE = userAction2;
            UserAction userAction3 = new UserAction("REFRESH", 2, "refresh");
            REFRESH = userAction3;
            UserAction[] userActionArr = {userAction, userAction2, userAction3};
            $VALUES = userActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(userActionArr);
        }

        public static UserAction valueOf(String str) {
            return (UserAction) Enum.valueOf(UserAction.class, str);
        }

        public UserAction(String str, int i, String str2) {
            this.action = str2;
        }
    }

    public final void LIZIZ() {
        BaseAdapter baseAdapter;
        List data;
        long roomId;
        String ownerUserIdString;
        C141Y c141y;
        C939740aS9 c939740aS9;
        Room roomLIZJ;
        C141Y c141y2;
        C939740aS9 c939740aS92;
        Room roomLIZJ2;
        ((ArrayList) this.LJ).clear();
        RecyclerView recyclerView = this.LIZ;
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof BaseAdapter) && (baseAdapter = (BaseAdapter) adapter) != null && (data = baseAdapter.getData()) != null) {
            int i = 0;
            for (Object obj : data) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                List<C143U> list = this.LJ;
                C143U c143u = new C143U();
                boolean z = obj instanceof C141Y;
                if (z && (c141y2 = (C141Y) obj) != null && (c939740aS92 = c141y2.LIZIZ) != null && (roomLIZJ2 = c939740aS92.LIZJ()) != null) {
                    roomId = roomLIZJ2.getRoomId();
                } else {
                    roomId = 0;
                }
                c143u.LIZIZ = roomId;
                if (!z || (c141y = (C141Y) obj) == null || (c939740aS9 = c141y.LIZIZ) == null || (roomLIZJ = c939740aS9.LIZJ()) == null || (ownerUserIdString = roomLIZJ.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "0";
                }
                c143u.LIZJ = ownerUserIdString;
                c143u.LIZ = i;
                ((ArrayList) list).add(c143u);
                i = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.143S, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.143V, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    public SkylightNegativeFeedbackHelper(SkyLightRecyclerView skyLightRecyclerView) {
        RecyclerView.LayoutManager layoutManager;
        this.LIZ = skyLightRecyclerView;
        if (skyLightRecyclerView != 0) {
            layoutManager = skyLightRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        this.LIZIZ = (LinearLayoutManager) layoutManager;
        ?? r1 = new RecyclerView.AdapterDataObserver() { // from class: X.143V
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LIZIZ();
            }
        };
        this.LIZJ = r1;
        ?? r0 = new RecyclerView.OnScrollListener() { // from class: X.143S
            public int a;
            public int b = -1;
            public int c = -1;

            /* JADX WARN: Removed duplicated region for block: B:28:0x00b5  */
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r6, int r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "recyclerView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "newState: "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C202442142z.LIZ(r0)
                    r4 = -1
                    if (r7 == 0) goto L2b
                    r0 = 1
                    if (r7 != r0) goto L2a
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper r0 = r5.d
                    androidx.recyclerview.widget.LinearLayoutManager r0 = r0.LIZIZ
                    if (r0 == 0) goto L28
                    int r4 = r0.findFirstVisibleItemPosition()
                L28:
                    r5.b = r4
                L2a:
                    return
                L2b:
                    int r0 = r5.a
                    if (r0 == 0) goto L2a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "has scroll, dx: "
                    r1.append(r0)
                    int r0 = r5.a
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C202442142z.LIZ(r0)
                    int r0 = r5.a
                    if (r0 <= 0) goto Laa
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper r0 = r5.d
                    androidx.recyclerview.widget.LinearLayoutManager r0 = r0.LIZIZ
                    if (r0 == 0) goto Lb5
                    int r0 = r0.findFirstVisibleItemPosition()
                L52:
                    r5.c = r0
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "pos: "
                    r1.append(r0)
                    int r0 = r5.b
                    r1.append(r0)
                    java.lang.String r0 = " to "
                    r1.append(r0)
                    int r0 = r5.c
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C202442142z.LIZ(r0)
                    int r1 = r5.b
                    int r0 = r5.c
                    if (r1 >= r0) goto L94
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper r3 = r5.d
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper$UserAction r2 = com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper.UserAction.SLIDE
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    int r0 = r5.c
                    int r0 = r0 + (-1)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r3.LIZ(r2, r1, r0)
                L8c:
                    r5.b = r4
                    r5.c = r4
                    r0 = 0
                    r5.a = r0
                    return
                L94:
                    if (r1 <= r0) goto L8c
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper r3 = r5.d
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper$UserAction r2 = com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper.UserAction.SLIDE
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    int r0 = r5.b
                    int r0 = r0 + (-1)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r3.LIZ(r2, r1, r0)
                    goto L8c
                Laa:
                    com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper r0 = r5.d
                    androidx.recyclerview.widget.LinearLayoutManager r0 = r0.LIZIZ
                    if (r0 == 0) goto Lb5
                    int r0 = r0.findFirstVisibleItemPosition()
                    goto L52
                Lb5:
                    r0 = -1
                    goto L52
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C143S.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                this.a += i;
            }
        };
        this.LIZLLL = r0;
        if (skyLightRecyclerView != 0) {
            skyLightRecyclerView.addOnScrollListener(r0);
            RecyclerView.Adapter adapter = skyLightRecyclerView.getAdapter();
            if (adapter != 0) {
                adapter.registerAdapterDataObserver(r1);
            }
        }
        this.LJ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e A[LOOP:0: B:43:0x012c->B:44:0x012e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper.UserAction r15, java.lang.Integer r16, java.lang.Integer r17) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper.LIZ(com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper$UserAction, java.lang.Integer, java.lang.Integer):void");
    }
}
