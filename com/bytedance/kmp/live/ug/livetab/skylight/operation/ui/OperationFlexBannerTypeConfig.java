package com.bytedance.kmp.live.ug.livetab.skylight.operation.ui;

import X.C384740Ew1;
import X.C384770Ew4;
import X.C385400Ex5;
import X.InterfaceC384830EwA;
import X.InterfaceC385710Exa;
import com.bytedance.kmp.live.bean.LabelInfo;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.SpliceLabel;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationSingleRoom;
import com.bytedance.kmp.live.commonui.feed.SpanStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class OperationFlexBannerTypeConfig implements InterfaceC385710Exa<FeedItem> {
    public FeedItem LIZ;
    public boolean LIZIZ = true;
    public InterfaceC384830EwA LIZJ;

    @Override // X.InterfaceC385710Exa
    public final SpanStyle LIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return SpanStyle.FULL_LINE;
    }

    @Override // X.InterfaceC385710Exa
    public final void LJFF(IntRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
    }

    @Override // X.InterfaceC385710Exa
    public final KClass LIZLLL(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Reflection.getOrCreateKotlinClass(OperationFlexBannerTypeConfig.class);
    }

    @Override // X.InterfaceC385710Exa
    public final boolean LIZIZ(FeedItem feedItem) {
        FeedItem data = feedItem;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZ == 23 && data.LJFF != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC385710Exa
    public final void LJI(boolean z) {
        int iLJII;
        OperationBanner operationBanner;
        if (this.LIZIZ) {
            this.LIZIZ = false;
            return;
        }
        if (z) {
            InterfaceC384830EwA interfaceC384830EwA = this.LIZJ;
            if (interfaceC384830EwA != null) {
                FeedItem feedItem = this.LIZ;
                if (feedItem != null) {
                    operationBanner = feedItem.LJFF;
                } else {
                    operationBanner = null;
                }
                iLJII = interfaceC384830EwA.LJII(operationBanner);
            } else {
                iLJII = -1;
            }
            LJIIIZ(iLJII);
        }
    }

    public final void LJIIIZ(int i) {
        OperationBanner operationBanner;
        int i2;
        int i3;
        List<OperationCard> list;
        OperationCard operationCard;
        OperationSingleRoom operationSingleRoom;
        Room room;
        String str;
        String str2;
        Long lValueOf;
        String str3;
        String str4;
        String str5;
        SpliceLabel spliceLabel;
        C385400Ex5 c385400Ex5LIZ;
        C385400Ex5 c385400Ex5LIZ2;
        FeedItem feedItem = this.LIZ;
        if (feedItem != null && (operationBanner = feedItem.LJFF) != null && (i3 = i % (i2 = operationBanner.LIZIZ)) >= 0 && i3 < i2 && (list = operationBanner.LIZ) != null && (operationCard = list.get(i3)) != null && (operationSingleRoom = operationCard.LIZJ) != null && (room = operationSingleRoom.LIZIZ) != null) {
            C384740Ew1 c384740Ew1 = new C384740Ew1();
            InterfaceC384830EwA interfaceC384830EwA = this.LIZJ;
            String str6 = "";
            if (interfaceC384830EwA == null || (c385400Ex5LIZ2 = interfaceC384830EwA.LIZ()) == null || (str = c385400Ex5LIZ2.LIZIZ) == null) {
                str = "";
            }
            c384740Ew1.LIZ = str;
            InterfaceC384830EwA interfaceC384830EwA2 = this.LIZJ;
            if (interfaceC384830EwA2 == null || (c385400Ex5LIZ = interfaceC384830EwA2.LIZ()) == null || (str2 = c385400Ex5LIZ.LIZJ) == null) {
                str2 = "";
            }
            c384740Ew1.LIZIZ = str2;
            c384740Ew1.LIZJ = Long.valueOf(room.LIZ);
            User user = room.LJII;
            if (user != null) {
                lValueOf = Long.valueOf(user.LIZ);
            } else {
                lValueOf = null;
            }
            String anchorId = String.valueOf(lValueOf);
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            c384740Ew1.LIZLLL = anchorId;
            FeedItem feedItem2 = this.LIZ;
            if (feedItem2 == null || (str3 = feedItem2.LIZIZ) == null) {
                str3 = "";
            }
            c384740Ew1.LJFF = str3;
            c384740Ew1.LJ = "click";
            LabelInfo labelInfo = room.LJIIIZ;
            if (labelInfo == null || (spliceLabel = labelInfo.LIZIZ) == null || (str4 = spliceLabel.LIZ) == null) {
                str4 = "";
            }
            c384740Ew1.LIZ("recommend_reason", str4);
            c384740Ew1.LIZ("layout_type", "banner");
            FeedItem feedItem3 = this.LIZ;
            if (feedItem3 != null && (str5 = feedItem3.LJ) != null) {
                str6 = str5;
            }
            c384740Ew1.LIZ("supply_type", str6);
            C384770Ew4.LIZ.LIZ("livesdk_live_show", c384740Ew1);
        }
    }

    @Override // X.InterfaceC385710Exa
    public final /* bridge */ /* synthetic */ void LJII(int i, Object obj) {
    }

    @Override // X.InterfaceC385710Exa
    public final Object LJ(int i, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Integer.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    @Override // X.InterfaceC385710Exa
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.kmp.live.bean.feed.FeedItem r14, int r15, X.C385680ExX r16, X.C0F5S r17, int r18) {
        /*
            r13 = this;
            java.lang.String r0 = "data"
            r8 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "eventState"
            r10 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 665555330(0x27ab9182, float:4.7619794E-15)
            r1 = r17
            androidx.compose.runtime.ComposerImpl r3 = r1.LJIJJLI(r0)
            r11 = r18
            r0 = r11 & 6
            r6 = 4
            if (r0 != 0) goto Lad
            boolean r0 = r3.LJIIJJI(r8)
            if (r0 == 0) goto Laa
            r4 = 4
        L24:
            r4 = r4 | r11
        L25:
            r0 = r11 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L32
            boolean r0 = r3.LJIIJJI(r10)
            if (r0 == 0) goto La7
            r0 = 256(0x100, float:3.59E-43)
        L31:
            r4 = r4 | r0
        L32:
            r0 = r11 & 3072(0xc00, float:4.305E-42)
            r7 = r13
            if (r0 != 0) goto L40
            boolean r0 = r3.LIZLLL(r7)
            if (r0 == 0) goto La4
            r0 = 2048(0x800, float:2.87E-42)
        L3f:
            r4 = r4 | r0
        L40:
            r1 = r4 & 1155(0x483, float:1.618E-42)
            r0 = 1154(0x482, float:1.617E-42)
            if (r1 != r0) goto L60
            boolean r0 = r3.LJIIZILJ()
            if (r0 == 0) goto L60
            r3.LJIJ()
        L4f:
            X.1IOV r0 = r3.LJJJJJL()
            if (r0 == 0) goto L5f
            kotlin.jvm.internal.ALambdaS6S0302000_8 r6 = new kotlin.jvm.internal.ALambdaS6S0302000_8
            r12 = 10
            r9 = r15
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r0.LIZLLL = r6
        L5f:
            return
        L60:
            r7.LIZ = r8
            X.0EwA r5 = r7.LIZJ
            r0 = -1030653084(0xffffffffc2917b64, float:-72.741)
            r3.LJIILJJIL(r0)
            boolean r1 = r3.LIZLLL(r7)
            r0 = r4 & 14
            r2 = 0
            if (r0 != r6) goto La2
            r0 = 1
        L74:
            r0 = r0 | r1
            java.lang.Object r1 = r3.LJII()
            if (r0 != 0) goto L84
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L8e
        L84:
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8
            r0 = 46
            r1.<init>(r7, r8, r0)
            r3.LJIILIIL(r1)
        L8e:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r3.LJJJJ(r2)
            X.0Exq r2 = com.bytedance.kmp.live.commonui.uiinfo.ExtKt.LIZJ(r8, r5, r1)
            int r1 = com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner.LIZJ
            int r0 = r4 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.GalleryBannerViewKt.LIZIZ(r2, r10, r3, r0)
            goto L4f
        La2:
            r0 = 0
            goto L74
        La4:
            r0 = 1024(0x400, float:1.435E-42)
            goto L3f
        La7:
            r0 = 128(0x80, float:1.794E-43)
            goto L31
        Laa:
            r4 = 2
            goto L24
        Lad:
            r4 = r11
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationFlexBannerTypeConfig.LIZJ(com.bytedance.kmp.live.bean.feed.FeedItem, int, X.0ExX, X.0F5S, int):void");
    }
}
