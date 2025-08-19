package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.C0WS6;
import X.C11S6;
import X.C12HM;
import X.C12HN;
import X.C19699211vX;
import X.C2545009rR;
import X.C646030PFm;
import X.InterfaceC1244704nC;
import X.InterfaceC19642211mL;
import X.InterfaceC19771212Hb;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.ReplyInputDialog;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.service.IHostContext;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.ITTDownloadIntercept;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ALambdaS87S0201000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS87S0201000_39 aLambdaS87S0201000_39, Object obj) {
        C12HN c12hn = ((C12HM) obj).LIZ;
        c12hn.LJIIJ = aLambdaS87S0201000_39.i2;
        c12hn.LJIIJJI = (InterfaceC1244704nC) aLambdaS87S0201000_39.l1;
        c12hn.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS87S0201000_39 aLambdaS87S0201000_39, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 4) {
                ((RealChainInfo) aLambdaS87S0201000_39.l1).setSendClickEvent(Boolean.FALSE);
                ((ITTDownloadIntercept.Chain) aLambdaS87S0201000_39.l0).proceed(aLambdaS87S0201000_39.i2);
                return null;
            }
            if (num.intValue() != 5) {
                return null;
            }
            ((RealChainInfo) aLambdaS87S0201000_39.l1).setSendClickEvent(Boolean.FALSE);
            ((ITTDownloadIntercept.Chain) aLambdaS87S0201000_39.l0).proceed("LANDING_PAGE");
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S0201000_39 aLambdaS87S0201000_39, Object obj) {
        IGameCPService iGameCPService;
        int iLIZLLL;
        Set<String> setM;
        String strB0;
        C19699211vX c19699211vX = ((CardAnimationControllerPreView) aLambdaS87S0201000_39.l1).LJIIJ;
        if (c19699211vX == null || !c19699211vX.isCleared()) {
            CardAnimationControllerPreView cardAnimationControllerPreView = (CardAnimationControllerPreView) aLambdaS87S0201000_39.l1;
            GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) aLambdaS87S0201000_39.l0;
            String str = gameIntroduceCardItem.z;
            if (str == null) {
                str = "";
            }
            int i = gameIntroduceCardItem.e;
            cardAnimationControllerPreView.getClass();
            if (i != IntroduceCardType.GAME.getType() || (((iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) == null || (strB0 = iGameCPService.b0()) == null || strB0.length() <= 0 || !Intrinsics.areEqual(strB0, str)) && ((iLIZLLL = C11S6.LIZ.getValue().LIZLLL()) == 2 || iLIZLLL == 3 || (iGameCPService != null && (setM = iGameCPService.M()) != null && !CollectionsKt___CollectionsKt.contains(setM, str))))) {
                CardAnimationControllerPreView.LJI((CardAnimationControllerPreView) aLambdaS87S0201000_39.l1, "timeout", null, null, null, 30);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa A[PHI: r22
      0x00aa: PHI (r22v2 java.lang.String) = (r22v1 java.lang.String), (r22v4 java.lang.String), (r22v4 java.lang.String) binds: [B:45:0x00a7, B:31:0x0054, B:33:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS87S0201000_39 r21, java.lang.Object r22) {
        /*
            r9 = r22
            java.lang.String r9 = (java.lang.String) r9
            r2 = r21
            java.lang.Object r1 = r2.l1
            com.bytedance.android.gamecp.business.comment.CommentReplyListView r1 = (com.bytedance.android.gamecp.business.comment.CommentReplyListView) r1
            int r5 = r2.i2
            com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter r0 = r1.d
            r13 = 0
            if (r0 == 0) goto Lbc
            java.util.ArrayList<com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail> r0 = r0.c
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail r0 = (com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail) r0
            if (r0 == 0) goto Lbc
            com.bytedance.android.gamecp.business.comment.data.ReplyInfo r0 = r0.k
            r7 = 1
            if (r0 == 0) goto Lbd
            long r3 = r0.d
            int r6 = (int) r3
            if (r6 != r7) goto Laf
            if (r0 == 0) goto Lbd
            java.lang.String r12 = r0.a
            java.lang.String r14 = r0.a
        L2d:
            java.lang.String r21 = "second_level_main"
        L2f:
            java.lang.String r15 = r1.h
            java.lang.String r22 = ""
            if (r15 != 0) goto L37
            r15 = r22
        L37:
            java.lang.String r6 = r1.i
            if (r6 != 0) goto L3d
            r6 = r22
        L3d:
            com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel r8 = r1.f
            r4 = 0
            if (r8 == 0) goto Lad
            int r3 = r8.e
            boolean r4 = r8.f
        L46:
            if (r8 == 0) goto La7
            X.09rj r7 = r8.r
            if (r7 == 0) goto La7
            java.lang.String r7 = r7.b
            if (r7 == 0) goto La7
            r22 = r7
        L52:
            X.09rj r7 = r8.r
            if (r7 == 0) goto Laa
            java.lang.Long r7 = r7.c
            if (r7 == 0) goto Laa
            long r18 = r7.longValue()
        L5e:
            r20 = r4
            r16 = r3
            r17 = r6
            X.C19688311tm.LIZJ(r15, r16, r17, r18, r20, r21, r22)
            if (r0 == 0) goto L71
            com.bytedance.android.gamecp.host_api.model.user.User r3 = r0.e
            if (r3 == 0) goto L71
            java.lang.String r13 = r3.getId()
        L71:
            com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel r6 = r1.f
            if (r6 == 0) goto L9d
            android.content.Context r7 = r1.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            java.lang.String r8 = r1.h
            java.lang.String r10 = r1.g
            r3 = 2
            long r3 = (long) r3
            java.lang.Long r11 = java.lang.Long.valueOf(r3)
            kotlin.jvm.internal.ALambdaS5S2201000_39 r15 = new kotlin.jvm.internal.ALambdaS5S2201000_39
            r21 = 0
            r15 = r15
            r16 = r1
            r17 = r9
            r18 = r12
            r19 = r0
            r20 = r5
            r15.<init>(r16, r17, r18, r19, r20, r21)
            r6.hl1(r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L9d:
            java.lang.Object r0 = r2.l0
            com.bytedance.android.gamecp.business.comment.ReplyInputDialog r0 = (com.bytedance.android.gamecp.business.comment.ReplyInputDialog) r0
            r0.dismiss()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La7:
            if (r8 == 0) goto Laa
            goto L52
        Laa:
            r18 = 0
            goto L5e
        Lad:
            r3 = 0
            goto L46
        Laf:
            if (r0 == 0) goto Lb9
            java.lang.String r12 = r0.f
            java.lang.String r14 = r0.a
        Lb5:
            java.lang.String r21 = "second_level_sub"
            goto L2f
        Lb9:
            r12 = r13
            r14 = r13
            goto Lb5
        Lbc:
            r0 = r13
        Lbd:
            r12 = r13
            r14 = r13
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS87S0201000_39.invoke$0(kotlin.jvm.internal.ALambdaS87S0201000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S0201000_39 aLambdaS87S0201000_39, Object obj) {
        Integer numValueOf;
        String currentUserId;
        InterfaceC19642211mL interfaceC19642211mLUser;
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        if (abstractC19782212Lh != null) {
            int i = aLambdaS87S0201000_39.i2;
            String[] strArr = (String[]) aLambdaS87S0201000_39.l1;
            final BDImageXUploaderListener bDImageXUploaderListener = (BDImageXUploaderListener) aLambdaS87S0201000_39.l0;
            final BDImageXUploader bDImageXUploader = new BDImageXUploader();
            bDImageXUploader.setUploadDomain(C0WS6.LIZ.getValue().LIZ());
            bDImageXUploader.setTopAccessKey(((C2545009rR) abstractC19782212Lh.LIZ).a);
            bDImageXUploader.setTopSecretKey(((C2545009rR) abstractC19782212Lh.LIZ).b);
            bDImageXUploader.setTopSessionToken(((C2545009rR) abstractC19782212Lh.LIZ).c);
            bDImageXUploader.setServiceID(((C2545009rR) abstractC19782212Lh.LIZ).f);
            bDImageXUploader.setTraceId("live_cooperation_partner_evaluation");
            IHostContext hostContext = HostProxy.getHostService().getHostContext();
            String strLJJIJL = null;
            if (hostContext != null) {
                numValueOf = Integer.valueOf(hostContext.hostAppId());
                strLJJIJL = hostContext.LJJIJL();
            } else {
                numValueOf = null;
            }
            IHostUserService userService = HostProxy.getHostService().getUserService();
            if (userService == null || (interfaceC19642211mLUser = userService.user()) == null || (currentUserId = interfaceC19642211mLUser.getCurrentUserId()) == null) {
                currentUserId = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appid=");
            sb.append(numValueOf);
            sb.append("&did=");
            sb.append(strLJJIJL);
            sb.append("&uid=");
            sb.append(currentUserId);
            sb.append("&Region=cn&StoreRegion=cn");
            bDImageXUploader.setServerParameter(StringBuilderCache.release(sb));
            bDImageXUploader.setObjectType("image");
            bDImageXUploader.setRWTimeout(40);
            bDImageXUploader.setMaxFailTime(70);
            bDImageXUploader.setTranTimeOutUnit(8);
            bDImageXUploader.setFileRetryCount(1);
            bDImageXUploader.setEnableHttps(1);
            bDImageXUploader.setFilePath(i, strArr);
            bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0oXi
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i2, int i3) {
                    return bDImageXUploaderListener.imageXUploadCheckNetState(i2, i3);
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i2, int i3, String str) {
                    bDImageXUploaderListener.onLog(i2, i3, str);
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i2, long j, BDImageXInfo bDImageXInfo) {
                    bDImageXUploaderListener.onNotify(i2, j, bDImageXInfo);
                    if (i2 == 0) {
                        bDImageXUploader.close();
                    }
                }
            });
            bDImageXUploader.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0201000_39(CardAnimationControllerPreView cardAnimationControllerPreView, GameIntroduceCardItem gameIntroduceCardItem, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = cardAnimationControllerPreView;
        this.l0 = gameIntroduceCardItem;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0201000_39(RealChainInfo realChainInfo, ITTDownloadIntercept.Chain chain, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = realChainInfo;
        this.l0 = chain;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0201000_39(CommentReplyListView commentReplyListView, int i, ReplyInputDialog replyInputDialog, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = commentReplyListView;
        this.i2 = i;
        this.l0 = replyInputDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0201000_39(int i, String[] strArr, BDImageXUploaderListener bDImageXUploaderListener, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = strArr;
        this.l0 = bDImageXUploaderListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0201000_39(int i, InterfaceC1244704nC interfaceC1244704nC, InterfaceC19771212Hb interfaceC19771212Hb, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = interfaceC1244704nC;
        this.l0 = interfaceC19771212Hb;
    }
}
