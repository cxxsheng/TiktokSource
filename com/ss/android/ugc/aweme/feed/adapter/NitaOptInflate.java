package com.ss.android.ugc.aweme.feed.adapter;

import X.C546350LOc;
import X.InterfaceC21599019Yb;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.nita.inflate.DetailInflateCommitter;
import java.util.List;

/* loaded from: classes40.dex */
public class NitaOptInflate {
    public static boolean LIZ = true;

    public static void LJFF(final boolean z) {
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView("DetailPreloadV3")) {
            Nita.LJIIZILJ("DetailPreloadV3");
        }
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0jxa
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "DetailPreloadV3";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return DetailInflateCommitter.LIZ().getDetailV3LayoutArray(z);
            }
        });
        nita.preCreateView("DetailPreloadV3", 1, null);
    }

    public static Aweme LIZ(int i, List list) {
        if (list.size() <= i) {
            return null;
        }
        return (Aweme) list.get(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(Context context, String str) {
        if (!(context instanceof InterfaceC21599019Yb)) {
            return;
        }
        ((InterfaceC21599019Yb) context).preloadView(str);
    }

    public static C546350LOc LIZIZ(int i, Activity activity) {
        Nita nita = Nita.INSTANCE;
        nita.getClass();
        if (Nita.LJIIJJI(i, null, "DetailPreloadV3")) {
            return new C546350LOc(((AbsGlobalNitaView) nita.getNitaView("DetailPreloadV3")).getReuseViewWithActvity(i, activity, true), true);
        }
        return new C546350LOc(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, new FrameLayout(activity), false), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r17, android.content.Context r18, java.util.List r19) {
        /*
            r6 = r19
            r14 = r18
            if (r6 == 0) goto Lc5
            int r0 = r6.size()
            r7 = r17
            if (r0 <= r7) goto Lc5
            if (r14 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = LIZ(r7, r6)
            r11 = 0
            if (r1 == 0) goto Le4
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r1.getMixInfo()
            if (r0 == 0) goto Le4
            r8 = 1
        L1e:
            r3 = 2
            if (r1 == 0) goto Lde
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            if (r0 == 0) goto Lde
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            java.lang.Integer r0 = r0.getType()
            int r0 = r0.intValue()
            if (r0 != r3) goto Ld9
            r17 = 1
        L37:
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r1.getStatus()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r1.getStatus()
            boolean r0 = r0.isAllowComment()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            long r4 = r0.getCommentCount()
            r1 = 80
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L60
            java.lang.String r0 = "page_selected"
            LJ(r14, r0)
        L60:
            int r0 = r7 + 1
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = LIZ(r0, r6)
            if (r1 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r1.getMixInfo()
            if (r0 == 0) goto L70
            int r8 = r8 + 1
        L70:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            java.lang.Integer r0 = r0.getType()
            int r0 = r0.intValue()
            if (r0 != r3) goto Ld6
            int r17 = r17 + 1
        L86:
            if (r8 <= 0) goto L97
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            r5 = r14
            android.app.Activity r5 = (android.app.Activity) r5
            java.lang.String r6 = "feed_bottom_layout"
            r7 = 2131560440(0x7f0d07f8, float:1.8746252E38)
            r9 = 0
            X.C1672400tVr.LIZIZ(r5, r6, r7, r8, r9)
        L97:
            if (r11 <= 0) goto Lae
            boolean r0 = com.ss.android.ugc.aweme.experiment.FeedUiOptAB.LIZJ()
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            r8 = r14
            android.app.Activity r8 = (android.app.Activity) r8
            java.lang.String r9 = "feed_anchor_tag"
            r10 = 2131560667(0x7f0d08db, float:1.8746713E38)
            r12 = 0
            X.C1672400tVr.LIZIZ(r8, r9, r10, r11, r12)
        Lae:
            if (r17 <= 0) goto Lc5
            com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService r1 = com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl.LJJJJIZL()
            com.ss.android.ugc.aweme.poi.anchor.AnchorType r0 = com.ss.android.ugc.aweme.poi.anchor.AnchorType.Poi
            int r16 = r1.LJJIJIL(r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            android.app.Activity r14 = (android.app.Activity) r14
            java.lang.String r15 = "feed_poi_tag"
            r18 = 0
            X.C1672400tVr.LIZIZ(r14, r15, r16, r17, r18)
        Lc5:
            return
        Lc6:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            r8 = r14
            android.app.Activity r8 = (android.app.Activity) r8
            java.lang.String r9 = "feed_anchor_tag"
            r10 = 2131560666(0x7f0d08da, float:1.874671E38)
            r12 = 0
            X.C1672400tVr.LIZIZ(r8, r9, r10, r11, r12)
            goto Lae
        Ld6:
            int r11 = r11 + 1
            goto L86
        Ld9:
            r17 = 0
            r11 = 1
            goto L37
        Lde:
            r17 = 0
            if (r1 == 0) goto L60
            goto L37
        Le4:
            r8 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate.LIZJ(int, android.content.Context, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc A[PHI: r3
      0x00bc: PHI (r3v1 int) = (r3v0 int), (r3v7 int) binds: [B:44:0x00b9, B:28:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r12, android.content.Context r13, java.util.List r14) {
        /*
            r6 = r14
            r9 = r13
            if (r6 == 0) goto Lbf
            if (r9 == 0) goto Lbf
            int r5 = r6.size()
            if (r5 > r12) goto Ld
            return
        Ld:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = LIZ(r12, r6)
            if (r1 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r1.getStatus()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r1.getStatus()
            boolean r0 = r0.isAllowComment()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            long r3 = r0.getCommentCount()
            r1 = 80
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L3c
            java.lang.String r0 = "page_selected"
            LJ(r9, r0)
        L3c:
            r2 = 2
            int r0 = r12 + 2
            if (r5 > r0) goto L42
            return
        L42:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = LIZ(r0, r6)
            r12 = 1
            if (r1 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r1.getMixInfo()
            if (r0 == 0) goto Lb8
            r3 = 1
        L50:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            if (r0 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            java.lang.Integer r0 = r0.getType()
            int r0 = r0.intValue()
            if (r0 != r2) goto Lb5
            r6 = 0
        L65:
            if (r3 <= 0) goto L76
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            r0 = r9
            android.app.Activity r0 = (android.app.Activity) r0
            java.lang.String r1 = "feed_bottom_layout"
            r2 = 2131560440(0x7f0d07f8, float:1.8746252E38)
            r4 = 2000(0x7d0, double:9.88E-321)
            X.C1672400tVr.LIZIZ(r0, r1, r2, r3, r4)
        L76:
            if (r6 <= 0) goto L8d
            boolean r0 = com.ss.android.ugc.aweme.experiment.FeedUiOptAB.LIZJ()
            if (r0 == 0) goto La5
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            r3 = r9
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.String r4 = "feed_anchor_tag"
            r5 = 2131560667(0x7f0d08db, float:1.8746713E38)
            r7 = 2500(0x9c4, double:1.235E-320)
            X.C1672400tVr.LIZIZ(r3, r4, r5, r6, r7)
        L8d:
            if (r12 <= 0) goto Lbf
            com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService r1 = com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl.LJJJJIZL()
            com.ss.android.ugc.aweme.poi.anchor.AnchorType r0 = com.ss.android.ugc.aweme.poi.anchor.AnchorType.Poi
            int r11 = r1.LJJIJIL(r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            android.app.Activity r9 = (android.app.Activity) r9
            java.lang.String r10 = "feed_poi_tag"
            r13 = 2500(0x9c4, double:1.235E-320)
            X.C1672400tVr.LIZIZ(r9, r10, r11, r12, r13)
            return
        La5:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1672400tVr.LIZ
            r3 = r9
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.String r4 = "feed_anchor_tag"
            r5 = 2131560666(0x7f0d08da, float:1.874671E38)
            r7 = 2500(0x9c4, double:1.235E-320)
            X.C1672400tVr.LIZIZ(r3, r4, r5, r6, r7)
            goto L8d
        Lb5:
            r6 = 1
            r12 = 0
            goto L65
        Lb8:
            r3 = 0
            if (r1 == 0) goto Lbc
            goto L50
        Lbc:
            r12 = 0
            r6 = 0
            goto L65
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate.LIZLLL(int, android.content.Context, java.util.List):void");
    }
}
