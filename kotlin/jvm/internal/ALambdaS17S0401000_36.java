package kotlin.jvm.internal;

import X.C1835800xlP;
import X.C1835810xlQ;
import X.C1853130yDM;
import X.C1853180yDR;
import X.InterfaceC1853100yDJ;
import Y.ACListenerS10S0301000_29;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.closefriends.colorring.im.ImColorRingActionDelegate;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS17S0401000_36 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0401000_36 aLambdaS17S0401000_36, Object obj) {
        boolean z;
        String uid;
        IMUser iMUser = (IMUser) obj;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind getUserResult, IMUser is null == ");
        if (iMUser == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", uid = ");
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        socialLog.LIZLLL("ImColorRingActionDelegate", StringBuilderCache.release(sb));
        if (iMUser != null) {
            ((InterfaceC1853100yDJ) aLambdaS17S0401000_36.l2).LIZIZ((C1853130yDM) aLambdaS17S0401000_36.l0, null);
            ColorRingView colorRingView = (ColorRingView) aLambdaS17S0401000_36.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(colorRingView, new ACListenerS10S0301000_29((ImColorRingActionDelegate) aLambdaS17S0401000_36.l3, colorRingView, iMUser, aLambdaS17S0401000_36.i4, 0));
        } else {
            ((InterfaceC1853100yDJ) aLambdaS17S0401000_36.l2).LIZIZ(new C1853180yDR(false, ""), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0401000_36 aLambdaS17S0401000_36, Object obj) {
        C1835810xlQ c1835810xlQLJI;
        IMError iMError = (IMError) obj;
        CheckMsgInfo checkMsgInfoLIZ = null;
        if (iMError != null && (c1835810xlQLJI = C1835800xlP.LJI(iMError)) != null) {
            checkMsgInfoLIZ = c1835810xlQLJI.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(iMError);
        IMLog.i(StringBuilderCache.release(sb));
        ((OtherPublicGroupActivity) aLambdaS17S0401000_36.l3).Z3().LJJI(checkMsgInfoLIZ, ((OtherPublicGroup) aLambdaS17S0401000_36.l0).LJIIIIZZ(), aLambdaS17S0401000_36.i4, ((OtherPublicGroupActivity) aLambdaS17S0401000_36.l3).a4().y, (String) ((Ref.ObjectRef) aLambdaS17S0401000_36.l1).element, (String) ((Ref.ObjectRef) aLambdaS17S0401000_36.l2).element, (OtherPublicGroup) aLambdaS17S0401000_36.l0, "ConfirmEnterGroupDialog");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S0401000_36(OtherPublicGroupActivity otherPublicGroupActivity, OtherPublicGroupActivity otherPublicGroupActivity2, OtherPublicGroup otherPublicGroup, int i, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l3 = otherPublicGroupActivity;
        this.l0 = otherPublicGroupActivity2;
        this.i4 = otherPublicGroup;
        this.l1 = i;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0401000_36(InterfaceC1853100yDJ interfaceC1853100yDJ, C1853130yDM c1853130yDM, ColorRingView colorRingView, ImColorRingActionDelegate imColorRingActionDelegate, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = interfaceC1853100yDJ;
        this.l0 = c1853130yDM;
        this.l1 = colorRingView;
        this.l3 = imColorRingActionDelegate;
        this.i4 = i;
    }
}
