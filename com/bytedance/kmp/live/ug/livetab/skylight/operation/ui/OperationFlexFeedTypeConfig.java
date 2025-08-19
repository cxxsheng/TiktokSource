package com.bytedance.kmp.live.ug.livetab.skylight.operation.ui;

import X.C0F0I;
import X.C0F5S;
import X.C1IOV;
import X.C384740Ew1;
import X.C384770Ew4;
import X.C385400Ex5;
import X.C385680ExX;
import X.InterfaceC384830EwA;
import X.InterfaceC385710Exa;
import androidx.compose.runtime.ComposerImpl;
import com.bytedance.kmp.live.bean.LabelInfo;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.SpliceLabel;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.commonui.OperationKt;
import com.bytedance.kmp.live.commonui.feed.SpanStyle;
import com.bytedance.kmp.live.commonui.uiinfo.ExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS6S0302000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class OperationFlexFeedTypeConfig implements InterfaceC385710Exa<FeedItem> {
    public InterfaceC384830EwA LIZ;
    public IntRange LIZJ;
    public final LinkedHashMap<Integer, FeedItem> LIZIZ = new LinkedHashMap<>();
    public boolean LIZLLL = true;

    @Override // X.InterfaceC385710Exa
    public final SpanStyle LIZ(Object obj) {
        return SpanStyle.DEFAULT;
    }

    @Override // X.InterfaceC385710Exa
    public final KClass LIZLLL(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Reflection.getOrCreateKotlinClass(OperationFlexFeedTypeConfig.class);
    }

    @Override // X.InterfaceC385710Exa
    public final boolean LIZIZ(FeedItem feedItem) {
        FeedItem data = feedItem;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZ != 23) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC385710Exa
    public final void LJI(boolean z) {
        IntRange intRange;
        Set set;
        if (this.LIZLLL) {
            this.LIZLLL = false;
            return;
        }
        if (z && (intRange = this.LIZJ) != null && (set = CollectionsKt___CollectionsKt.toSet(intRange)) != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = this.LIZIZ.get(Integer.valueOf(((Number) it.next()).intValue()));
                if (feedItem != null) {
                    LJIIIZ(feedItem);
                }
            }
        }
    }

    @Override // X.InterfaceC385710Exa
    public final void LJFF(IntRange range) {
        Iterable arrayList;
        Intrinsics.checkNotNullParameter(range, "range");
        List list = CollectionsKt___CollectionsKt.toList(range);
        IntRange intRange = this.LIZJ;
        if (intRange == null || (arrayList = CollectionsKt___CollectionsKt.toSet(intRange)) == null) {
            arrayList = new ArrayList();
        }
        Iterator it = CollectionsKt___CollectionsKt.subtract(list, CollectionsKt___CollectionsKt.toSet(arrayList)).iterator();
        while (it.hasNext()) {
            FeedItem feedItem = this.LIZIZ.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (feedItem != null) {
                LJIIIZ(feedItem);
            }
        }
        this.LIZJ = range;
    }

    public final void LJIIIZ(FeedItem feedItem) {
        String str;
        long j;
        LabelInfo labelInfo;
        SpliceLabel spliceLabel;
        String str2;
        User user;
        C385400Ex5 c385400Ex5LIZ;
        String str3;
        C385400Ex5 c385400Ex5LIZ2;
        C384740Ew1 c384740Ew1 = new C384740Ew1();
        InterfaceC384830EwA interfaceC384830EwA = this.LIZ;
        String str4 = "";
        if (interfaceC384830EwA == null || (c385400Ex5LIZ2 = interfaceC384830EwA.LIZ()) == null || (str = c385400Ex5LIZ2.LIZIZ) == null) {
            str = "";
        }
        c384740Ew1.LIZ = str;
        InterfaceC384830EwA interfaceC384830EwA2 = this.LIZ;
        if (interfaceC384830EwA2 != null && (c385400Ex5LIZ = interfaceC384830EwA2.LIZ()) != null && (str3 = c385400Ex5LIZ.LIZJ) != null) {
            str4 = str3;
        }
        c384740Ew1.LIZIZ = str4;
        Room room = feedItem.LIZJ;
        if (room != null) {
            j = room.LIZ;
        } else {
            j = 0;
        }
        c384740Ew1.LIZJ = Long.valueOf(j);
        Room room2 = feedItem.LIZJ;
        Long lValueOf = null;
        if (room2 != null && (user = room2.LJII) != null) {
            lValueOf = Long.valueOf(user.LIZ);
        }
        String anchorId = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        c384740Ew1.LIZLLL = anchorId;
        String requestId = feedItem.LIZIZ;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        c384740Ew1.LJFF = requestId;
        c384740Ew1.LJ = "click";
        Room room3 = feedItem.LIZJ;
        if (room3 != null && (labelInfo = room3.LJIIIZ) != null && (spliceLabel = labelInfo.LIZIZ) != null && (str2 = spliceLabel.LIZ) != null && str2.length() > 0) {
            c384740Ew1.LIZ("recommend_reason", str2);
        }
        c384740Ew1.LIZ("layout_type", "dual");
        String str5 = feedItem.LJ;
        if (str5.length() > 0) {
            c384740Ew1.LIZ("supply_type", str5);
        }
        C384770Ew4.LIZ.LIZ("livesdk_live_show", c384740Ew1);
    }

    @Override // X.InterfaceC385710Exa
    public final Object LJ(int i, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Integer.valueOf(i);
    }

    @Override // X.InterfaceC385710Exa
    public final void LJII(int i, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.put(Integer.valueOf(i), data);
    }

    @Override // X.InterfaceC385710Exa
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final void LIZJ(FeedItem data, int i, C385680ExX eventState, C0F5S c0f5s, int i2) {
        int i3;
        float fLJ;
        float f;
        C385400Ex5 c385400Ex5LIZ;
        String str;
        Integer intOrNull;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventState, "eventState");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1719019006);
        if ((i2 & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(data)) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            i3 = i6 | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(eventState)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i2 & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(this)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1155) == 1154 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            float f2 = 12;
            InterfaceC384830EwA interfaceC384830EwA = this.LIZ;
            int iIntValue = 0;
            if (interfaceC384830EwA != null) {
                fLJ = interfaceC384830EwA.LJ();
            } else {
                fLJ = 0;
            }
            if (Float.compare(fLJ, 0) > 0) {
                f = (fLJ - f2) / 2;
            } else {
                f = 180;
            }
            InterfaceC384830EwA interfaceC384830EwA2 = this.LIZ;
            if (interfaceC384830EwA2 != null && (c385400Ex5LIZ = interfaceC384830EwA2.LIZ()) != null && (str = c385400Ex5LIZ.LJFF) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            }
            C0F0I c0f0iLJ = ExtKt.LJ(data, f, iIntValue, this.LIZ);
            if (c0f0iLJ == null) {
                C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                if (c1iovLJJJJJL != null) {
                    c1iovLJJJJJL.LIZLLL = new ALambdaS6S0302000_8(this, data, i, eventState, i2, 11);
                    return;
                }
                return;
            }
            OperationKt.LIZLLL(c0f0iLJ, eventState, composerImplLJIJJLI, (i3 >> 3) & 112);
        }
        C1IOV c1iovLJJJJJL2 = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL2 != null) {
            c1iovLJJJJJL2.LIZLLL = new ALambdaS6S0302000_8(this, data, i, eventState, i2, 12);
        }
    }
}
