package kotlin.jvm.internal;

import X.C1374070lkg;
import X.C1725010usi;
import X.C1735890vAG;
import X.C1745870vQM;
import X.C1745880vQN;
import X.InterfaceC569380MEr;
import Y.ACallableS7S1100000_13;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.bean.AnimateBackground;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS5S0302000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0302000_34 aLambdaS5S0302000_34, Object obj) {
        Integer numValueOf;
        C1374070lkg c1374070lkg = (C1374070lkg) obj;
        if (c1374070lkg == null) {
            ((C1735890vAG) aLambdaS5S0302000_34.l2).setVisibility(8);
        } else {
            ((C1735890vAG) aLambdaS5S0302000_34.l2).setVisibility(0);
            DanmuEmojiAnimateView danmuEmojiAnimateView = ((C1735890vAG) aLambdaS5S0302000_34.l2).a;
            if (danmuEmojiAnimateView != null) {
                int i = aLambdaS5S0302000_34.i4;
                int i2 = aLambdaS5S0302000_34.i3;
                AnimateBackground animateBackground = ((BackgroundImage) aLambdaS5S0302000_34.l0).getAnimateBackground();
                if (animateBackground != null) {
                    numValueOf = Integer.valueOf(animateBackground.getType());
                } else {
                    numValueOf = null;
                }
                danmuEmojiAnimateView.LJ(c1374070lkg, i, i2, numValueOf, false, new ALambdaS865S0100000_34((C1735890vAG) aLambdaS5S0302000_34.l2, 256));
            }
            C1735890vAG c1735890vAG = (C1735890vAG) aLambdaS5S0302000_34.l2;
            c1735890vAG.c = true;
            C1725010usi c1725010usi = (C1725010usi) aLambdaS5S0302000_34.l1;
            Message message = c1725010usi.LIZ;
            String str = c1725010usi.LIZIZ;
            c1735890vAG.getClass();
            Task.call(new ACallableS7S1100000_13(message, str, 0), ThreadPoolHelper.getIOExecutor());
            Set<InterfaceC569380MEr> set = ((C1735890vAG) aLambdaS5S0302000_34.l2).b;
            C1725010usi c1725010usi2 = (C1725010usi) aLambdaS5S0302000_34.l1;
            Iterator<InterfaceC569380MEr> it = set.iterator();
            while (it.hasNext()) {
                it.next().LIZ(c1725010usi2, 0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS5S0302000_34 r18, java.lang.Object r19) {
        /*
            r5 = r19
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState r5 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState) r5
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = r18
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r0
            com.bytedance.im.core.model.Message r7 = r0.getCurrentMessage()
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r0
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.getSessionInfo()
            java.lang.String r8 = r0.getConversationId()
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r0
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r9 = r0.getBulletContent()
            java.lang.Object r4 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r4 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r4
            java.lang.String r10 = r4.bulletChannel
            java.lang.String r11 = r4.bulletBundle
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = r4.getBulletContent()
            r3 = 0
            if (r0 == 0) goto Lda
            java.lang.Boolean r1 = r0.isSystemType()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L40:
            int r12 = r4.hideAvatarIfNeed(r0, r3)
            X.0vQE r15 = r5.getBulletMsgDelegate()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImBulletCardTransparentColorWhiteListSetting r6 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImBulletCardTransparentColorWhiteListSetting.LIZ
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r0
            java.lang.String r5 = r0.bulletBundle
            java.lang.String r4 = r0.bulletChannel
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = r0.getBulletContent()
            if (r0 == 0) goto Ld8
            com.bytedance.im.core.proto.ImDynamicPatch r0 = r0.getImDynamicPatch()
            if (r0 == 0) goto Ld8
            java.lang.String r3 = r0.card_type
        L60:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "asyncUpdateState4-"
            r1.append(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r0
            int r0 = r0.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.getClass()
            boolean r18 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImBulletCardTransparentColorWhiteListSetting.LIZ(r5, r4, r3, r0)
            com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize r1 = com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize.LIZ
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic) r0
            java.lang.String r3 = r0.bulletBundle
            r1.getClass()
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize.LIZJ
            java.lang.Object r0 = r4.getValue()
            X.0vQZ r0 = (X.C1746000vQZ) r0
            int r0 = r0.LIZ()
            r1 = 1
            if (r0 != r1) goto Ld5
            java.lang.Object r0 = r4.getValue()
            X.0vQZ r0 = (X.C1746000vQZ) r0
            int r0 = r0.LIZLLL()
            if (r0 != r1) goto Ld5
            com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollLightLoadSettings r0 = com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollLightLoadSettings.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollLightLoadSettings.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Ld5
            r19 = 1
        Lbf:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState r6 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState
            java.lang.Object r13 = r2.l0
            X.0vQM r13 = (X.C1745870vQM) r13
            java.lang.Object r14 = r2.l1
            X.0vQN r14 = (X.C1745880vQN) r14
            int r1 = r2.i4
            int r0 = r2.i3
            r17 = r0
            r16 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r6
        Ld5:
            r19 = 0
            goto Lbf
        Ld8:
            r3 = 0
            goto L60
        Lda:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S0302000_34.invoke$1(kotlin.jvm.internal.ALambdaS5S0302000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0302000_34(BulletCardCellLogic bulletCardCellLogic, C1745870vQM c1745870vQM, C1745880vQN c1745880vQN, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = bulletCardCellLogic;
        this.l0 = c1745870vQM;
        this.l1 = c1745880vQN;
        this.i4 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0302000_34(C1735890vAG c1735890vAG, int i, int i2, BackgroundImage backgroundImage, C1725010usi c1725010usi, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = c1735890vAG;
        this.i4 = i;
        this.i3 = i2;
        this.l0 = backgroundImage;
        this.l1 = c1725010usi;
    }
}
