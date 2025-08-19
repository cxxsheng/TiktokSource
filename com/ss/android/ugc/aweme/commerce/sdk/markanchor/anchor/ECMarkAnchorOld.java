package com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor;

import X.C1028480clH;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECMarkAnchorOld extends BaseFeedsAnchor {
    public final Lazy A;
    public final String x;
    public final String y;
    public final FeedParam z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        LJJI("product_entrance_show");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        LJJI("product_entrance_click");
    }

    public final void LJJI(String str) {
        String openUrl;
        String str2;
        String eventType;
        String eventType2;
        String btm;
        AnchorInfo anchorInfo;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            openUrl = anchorInfo.getOpenUrl();
        } else {
            openUrl = null;
        }
        C1028480clH c1028480clH = C1028480clH.LIZ;
        FeedParam feedParam = this.z;
        Aweme aweme2 = this.l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Intrinsics.areEqual(this.y, "graphic_minidetail")) {
            str2 = "tuwen_cart_tag";
        } else {
            str2 = "comment_cart_tag";
        }
        linkedHashMap.put("ecom_entrance_form", str2);
        FeedParam feedParam2 = this.z;
        String str3 = "";
        if ((feedParam2 == null || (eventType = feedParam2.getEventType()) == null) && (eventType = this.x) == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        FeedParam feedParam3 = this.z;
        if ((feedParam3 != null && (eventType2 = feedParam3.getEventType()) != null) || (eventType2 = this.x) != null) {
            str3 = eventType2;
        }
        linkedHashMap.put("source_page", str3);
        if (Intrinsics.areEqual(this.y, "graphic_minidetail")) {
            btm = BtmPointConst.TUWEN_DETAIL_MARK_ANCHOR.getBtm();
        } else {
            btm = BtmPointConst.COMMENT_MARK_ANCHOR.getBtm();
        }
        ViewGroup viewGroup = this.a;
        c1028480clH.getClass();
        linkedHashMap.putAll(C1028480clH.LIZ(btm, viewGroup));
        C1028480clH.LJ(str, openUrl, feedParam, aweme2, linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        Context context;
        String openUrl;
        String btm;
        String str;
        String eventType;
        String eventType2;
        AnchorInfo anchorInfo;
        if (view != null && (context = view.getContext()) != null) {
            super.onClick(view);
            Aweme aweme = this.l;
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                openUrl = anchorInfo.getOpenUrl();
            } else {
                openUrl = null;
            }
            IMarkAnchorService iMarkAnchorService = (IMarkAnchorService) this.A.getValue();
            FeedParam feedParam = this.z;
            Aweme aweme2 = this.l;
            C1028480clH c1028480clH = C1028480clH.LIZ;
            if (Intrinsics.areEqual(this.y, "graphic_minidetail")) {
                btm = BtmPointConst.TUWEN_DETAIL_MARK_ANCHOR.getBtm();
            } else {
                btm = BtmPointConst.COMMENT_MARK_ANCHOR.getBtm();
            }
            c1028480clH.getClass();
            String strLIZIZ = C1028480clH.LIZIZ(view, btm);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (Intrinsics.areEqual(this.y, "graphic_minidetail")) {
                str = "tuwen_cart_tag";
            } else {
                str = "comment_cart_tag";
            }
            linkedHashMap.put("ecom_entrance_form", str);
            FeedParam feedParam2 = this.z;
            String str2 = "";
            if ((feedParam2 == null || (eventType = feedParam2.getEventType()) == null) && (eventType = this.x) == null) {
                eventType = "";
            }
            linkedHashMap.put("enter_from", eventType);
            FeedParam feedParam3 = this.z;
            if ((feedParam3 != null && (eventType2 = feedParam3.getEventType()) != null) || (eventType2 = this.x) != null) {
                str2 = eventType2;
            }
            linkedHashMap.put("source_page", str2);
            iMarkAnchorService.LIZJ(context, openUrl, feedParam, aweme2, null, strLIZIZ, linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(org.json.JSONObject r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            super.LJIILLIIL(r7, r8)
            java.lang.String r1 = r6.y
            java.lang.String r0 = "graphic_minidetail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r1 = "comment_cart_tag"
            if (r0 == 0) goto L42
            java.lang.String r0 = "tuwen_cart_tag"
        L11:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r5 = 0
            if (r0 == 0) goto L84
            r4 = 2
            if (r8 == 0) goto Lb5
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r8.commonAnchor
            if (r0 == 0) goto Lb5
            java.util.List<com.ss.ugc.aweme.AnchorSceneInfo> r0 = r0.anchorSceneInfoList
            if (r0 == 0) goto Lb5
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L2c:
            boolean r1 = r2.hasNext()
            r0 = 0
            if (r1 == 0) goto L44
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.ugc.aweme.AnchorSceneInfo r0 = (com.ss.ugc.aweme.AnchorSceneInfo) r0
            int r0 = r0.sceneType
            if (r0 != r4) goto L2c
            r3.add(r1)
            goto L2c
        L42:
            r0 = r1
            goto L11
        L44:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r3, r0)
            com.ss.ugc.aweme.AnchorSceneInfo r0 = (com.ss.ugc.aweme.AnchorSceneInfo) r0
            if (r0 == 0) goto Lb5
            java.lang.String r3 = r0.lightIconUrl
            java.lang.String r2 = r0.darkIconUrl
        L50:
            android.view.ViewGroup r0 = r6.a
            android.content.Context r1 = r0.getContext()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lb3
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto Lb3
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            boolean r0 = r0.LJJIJIL(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L6f:
            int r0 = androidx.appcompat.app.AppCompatDelegate.getDefaultNightMode()
            if (r0 != r4) goto Lab
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lab
            if (r2 == 0) goto L84
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r6.c
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r0, r2)
        L84:
            if (r8 == 0) goto L90
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r8.getAnchorInfo()
            if (r0 == 0) goto L90
            java.lang.String r5 = r0.getOpenUrl()
        L90:
            X.0clH r0 = X.C1028480clH.LIZ
            r0.getClass()
            java.lang.Long r0 = X.C1028480clH.LIZJ(r5)
            if (r0 == 0) goto Laa
            long r1 = r0.longValue()
            kotlin.Lazy r0 = r6.A
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService r0 = (com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService) r0
            r0.LIZ(r1)
        Laa:
            return
        Lab:
            if (r3 == 0) goto L84
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r6.c
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r0, r3)
            goto L84
        Lb3:
            r1 = r5
            goto L6f
        Lb5:
            r3 = r5
            r2 = r5
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.ECMarkAnchorOld.LJIILLIIL(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMarkAnchorOld(ViewGroup parent, Activity activity, String str, String str2, FeedParam feedParam) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = str;
        this.y = str2;
        this.z = feedParam;
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(255));
    }
}
