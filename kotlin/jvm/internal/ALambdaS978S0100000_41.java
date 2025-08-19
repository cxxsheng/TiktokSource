package kotlin.jvm.internal;

import X.C14U9;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20517915Ag;
import X.C966080b8d;
import X.InterfaceC534120KqN;
import X.InterfaceC559030LpS;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.ss.android.ugc.aweme.homepage.cta.TopCornerEntrancePreload;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public class ALambdaS978S0100000_41 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS978S0100000_41(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS978S0100000_41(MessageModelImpl messageModelImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = messageModelImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS978S0100000_41(GeneralNoticeContentUI generalNoticeContentUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = generalNoticeContentUI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS978S0100000_41.l0;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.initMsgCallbackOnPush(messageModelImpl.LIZIZ, "", zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS978S0100000_41.l0;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.registerCallbackOnPush(messageModelImpl.LIZIZ, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS978S0100000_41.l0;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.unRegisterOnPush(messageModelImpl.LIZIZ, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS978S0100000_41.l0;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.unRegisterOnPush(messageModelImpl.LIZIZ, zBooleanValue);
        }
        ((MessageModelImpl) aLambdaS978S0100000_41.l0).LJJIIJZLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS978S0100000_41.l0;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.initMsgCallbackOnPush(messageModelImpl.LIZIZ, "", zBooleanValue);
        }
        ((MessageModelImpl) aLambdaS978S0100000_41.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        C20517915Ag c20517915AgLIZ;
        TopCornerLocation.Position pos = (TopCornerLocation.Position) obj;
        C966080b8d data = (C966080b8d) obj2;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZ() != null && (c20517915AgLIZ = C14U9.LIZ((Context) aLambdaS978S0100000_41.l0, data)) != null) {
            if (pos == TopCornerLocation.Position.RIGHT) {
                TopCornerEntrancePreload.LIZIZ.put(data.LIZ(), c20517915AgLIZ);
            } else {
                TopCornerEntrancePreload.LIZ.put(data.LIZ(), c20517915AgLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS978S0100000_41 aLambdaS978S0100000_41, Object obj, Object obj2) {
        String centerTitleBarText;
        int iIntValue = ((Number) obj).intValue();
        final View itemView = (View) obj2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS978S0100000_41.l0;
        if (iIntValue == generalNoticeContentUI.generalNoticeParams.LJI - 1 && !generalNoticeContentUI.hasShowLastUnreadItemAnim) {
            generalNoticeContentUI.hasShowLastUnreadItemAnim = true;
            View view = generalNoticeContentUI.mUnreadMessageTipsView;
            if (view != null) {
                view.setVisibility(8);
            }
            GeneralNoticeContentUI generalNoticeContentUI2 = (GeneralNoticeContentUI) aLambdaS978S0100000_41.l0;
            if (generalNoticeContentUI2.hasClickUnreadTipsView) {
                generalNoticeContentUI2.hasClickUnreadTipsView = true;
                itemView.setVisibility(0);
                TimonTransmit.android_view_View_postDelayed(itemView, new Runnable() { // from class: X.0lBl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        itemView.setVisibility(8);
                    }
                }, 800L);
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                IGeneralNoticeTitleLogicApi iGeneralNoticeTitleApi = ((GeneralNoticeContentUI) aLambdaS978S0100000_41.l0).getIGeneralNoticeTitleApi();
                if (iGeneralNoticeTitleApi != null) {
                    centerTitleBarText = iGeneralNoticeTitleApi.getCenterTitleBarText();
                } else {
                    centerTitleBarText = null;
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("account_type", centerTitleBarText);
                c1849320y7D.LJIL(((GeneralNoticeContentUI) aLambdaS978S0100000_41.l0).generalNoticeParams.LJI, "show_cnt");
                C1866710yZG.LJFF("unread_message_show", c1849320y7D.builder());
            }
        } else {
            itemView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
