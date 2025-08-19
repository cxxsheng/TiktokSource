package kotlin.jvm.internal;

import X.C016V;
import X.C1716730ufM;
import X.C1716740ufN;
import X.C1716840ufX;
import X.C1717040ufr;
import X.C1730060v0r;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1749890vWq;
import X.C1749990vX0;
import X.C571820MOb;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS32S0310000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0310000_34 aLambdaS32S0310000_34, Object obj) {
        boolean z;
        C1716840ufX setState = (C1716840ufX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message message = (Message) aLambdaS32S0310000_34.l2;
        C1716730ufM c1716730ufM = (C1716730ufM) aLambdaS32S0310000_34.l1;
        if (((C1716740ufN) aLambdaS32S0310000_34.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(aLambdaS32S0310000_34.z3);
        setState.getClass();
        return new C1716840ufX(message, c1716730ufM, z, boolValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0310000_34 aLambdaS32S0310000_34, Object obj) {
        C1717040ufr setState = (C1717040ufr) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        HalfFastReplyInfo halfFastReplyInfo = (HalfFastReplyInfo) aLambdaS32S0310000_34.l0;
        boolean z = aLambdaS32S0310000_34.z3;
        String str = (String) ((Ref.ObjectRef) aLambdaS32S0310000_34.l1).element;
        String str2 = (String) ((Ref.ObjectRef) aLambdaS32S0310000_34.l2).element;
        setState.getClass();
        return new C1717040ufr(true, halfFastReplyInfo, z, !z, str, str2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS32S0310000_34 aLambdaS32S0310000_34, Object obj) {
        Throwable th = (Throwable) obj;
        TextView textView = (TextView) ((WeakReference) aLambdaS32S0310000_34.l1).get();
        if (textView != null) {
            textView.setEnabled(true);
        }
        C1745020vOz.LIZJ(C1740710vI2.LIZJ(), "网络请求失败，请重试", 12);
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConsecutiveChatSwitch failed--");
        sb.append(th.getMessage());
        C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), ((Conversation) aLambdaS32S0310000_34.l2).getConversationId(), null, 24);
        SwitchCompat switchCompat = (SwitchCompat) ((WeakReference) aLambdaS32S0310000_34.l1).get();
        if (switchCompat != null) {
            C1749890vWq.LIZIZ(switchCompat, !aLambdaS32S0310000_34.z3);
        }
        Function1 function1 = (Function1) aLambdaS32S0310000_34.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0310000_34 aLambdaS32S0310000_34, Object obj) {
        String title;
        boolean z;
        AchieveFriendAvatarState setState = (AchieveFriendAvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UrlModel urlModel = (UrlModel) aLambdaS32S0310000_34.l1;
        UrlModel urlModel2 = (UrlModel) aLambdaS32S0310000_34.l0;
        SystemContent systemContent = (SystemContent) ((AchieveFriendAvatarCellLogic) aLambdaS32S0310000_34.l2).getSplitData().LIZIZ;
        if (systemContent != null) {
            title = systemContent.getTitle();
        } else {
            title = null;
        }
        CharSequence subTip = ((AchieveFriendAvatarCellLogic) aLambdaS32S0310000_34.l2).getSubTip(aLambdaS32S0310000_34.z3);
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.achievefriendavatar.AchieveFriendAvatarCellLogic$asyncUpdateState$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C016V.LIZ()) {
            try {
                if (!SettingsManager.getInstance().getBooleanValue("im_enable_achieve_mate_optimize_v2_fix_play_twice", true) && (Intrinsics.areEqual(((C571820MOb) ((AchieveFriendAvatarCellLogic) aLambdaS32S0310000_34.l2).getParam().LIZIZ).LIZ.getExt().get("a:has_dual_avatar_show"), ProfileManager.VERSION) || Intrinsics.areEqual(((C571820MOb) ((AchieveFriendAvatarCellLogic) aLambdaS32S0310000_34.l2).getParam().LIZIZ).LIZ.getLocalExt().get("a:has_dual_avatar_show"), ProfileManager.VERSION))) {
                    z = true;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ab.AchieveFriendBigCardUIAdaptExpFixPlayTwice", "isena", "java/lang/Exception", ProfileManager.VERSION);
            }
            return setState.copy(urlModel, urlModel2, title, subTip, z, aLambdaS32S0310000_34.z3);
        }
        z = false;
        return setState.copy(urlModel, urlModel2, title, subTip, z, aLambdaS32S0310000_34.z3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0310000_34 aLambdaS32S0310000_34, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        TextView textView = (TextView) ((WeakReference) aLambdaS32S0310000_34.l1).get();
        if (textView != null) {
            textView.setEnabled(true);
        }
        if (baseResponse.status_code == 0) {
            C1749990vX0.LIZ(IMModuleTag.STREAK, "updateConsecutiveChatSwitch success", ((Conversation) aLambdaS32S0310000_34.l2).getConversationId(), null, 24);
            SwitchCompat switchCompat = (SwitchCompat) ((WeakReference) aLambdaS32S0310000_34.l1).get();
            if (switchCompat != null) {
                C1749890vWq.LIZIZ(switchCompat, aLambdaS32S0310000_34.z3);
            }
            boolean z = aLambdaS32S0310000_34.z3;
            Conversation conversation = (Conversation) aLambdaS32S0310000_34.l2;
            if (conversation != null) {
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                String conversationId = conversation.getConversationId();
                ALambdaS102S0110000_34 aLambdaS102S0110000_34 = new ALambdaS102S0110000_34(conversation, z, 13);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(conversationId, aLambdaS102S0110000_34, false);
            }
            EventBusWrapper.post(new C1730060v0r());
            Function1 function1 = (Function1) aLambdaS32S0310000_34.l0;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), "网络请求失败，请重试", 12);
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConsecutiveChatSwitch failed--");
            sb.append(baseResponse.message);
            C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), ((Conversation) aLambdaS32S0310000_34.l2).getConversationId(), null, 24);
            SwitchCompat switchCompat2 = (SwitchCompat) ((WeakReference) aLambdaS32S0310000_34.l1).get();
            if (switchCompat2 != null) {
                C1749890vWq.LIZIZ(switchCompat2, !aLambdaS32S0310000_34.z3);
            }
            Function1 function12 = (Function1) aLambdaS32S0310000_34.l0;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0310000_34(UrlModel urlModel, UrlModel urlModel2, AchieveFriendAvatarCellLogic achieveFriendAvatarCellLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = urlModel;
        this.l0 = urlModel2;
        this.l2 = achieveFriendAvatarCellLogic;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0310000_34(HalfFastReplyInfo halfFastReplyInfo, HalfFastReplyInfo halfFastReplyInfo2, boolean z, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l0 = halfFastReplyInfo;
        this.z3 = halfFastReplyInfo2;
        this.l1 = z;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0310000_34(Message message, C1716730ufM c1716730ufM, C1716740ufN c1716740ufN, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = message;
        this.l1 = c1716730ufM;
        this.l0 = c1716740ufN;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0310000_34(WeakReference weakReference, WeakReference<SwitchCompat> weakReference2, Conversation conversation, boolean z, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = weakReference;
        this.l2 = weakReference2;
        this.z3 = conversation;
        this.l0 = z;
    }
}
