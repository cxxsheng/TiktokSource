package kotlin.jvm.internal;

import X.C1428350nAE;
import X.C1460080nzP;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1463260o4X;
import X.C1463270o4Y;
import X.C1463340o4f;
import X.C1463350o4g;
import X.C1464290o6C;
import X.C1464310o6E;
import X.C1464610o6i;
import X.C1465660o8P;
import X.C1465740o8X;
import X.C1621630sBy;
import X.C941030aUE;
import X.InterfaceC1472150oIs;
import X.InterfaceC1485280oe3;
import X.InterfaceC1487800oi7;
import X.InterfaceC1576470r18;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayApi;
import com.bytedance.android.live.browser.jsbridge.base.CropAndUploadEmojiResultModel;
import com.bytedance.android.live.browser.jsbridge.upload.CropAndUploadEmojiMethod;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2;
import com.bytedance.android.live.profit.api.IProfitServiceExternal;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ALambdaS80S0201000_30 extends Lambda implements Function1 {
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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShelfManagementCardListAdapterV2.OnItemClickListener onItemClickListener = ((ShelfManagementCardListAdapterV2) aLambdaS80S0201000_30.l1).f;
        if (onItemClickListener != null) {
            onItemClickListener.LIZ((ShelfCardInfo) aLambdaS80S0201000_30.l0, ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition.Cover, aLambdaS80S0201000_30.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShelfManagementCardListAdapterV2.OnItemClickListener onItemClickListener = ((ShelfManagementCardListAdapterV2) aLambdaS80S0201000_30.l1).f;
        if (onItemClickListener != null) {
            onItemClickListener.LIZ((ShelfCardInfo) aLambdaS80S0201000_30.l0, ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition.Title, aLambdaS80S0201000_30.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShelfManagementCardListAdapterV2.OnItemClickListener onItemClickListener = ((ShelfManagementCardListAdapterV2) aLambdaS80S0201000_30.l1).f;
        if (onItemClickListener != null) {
            onItemClickListener.LIZ((ShelfCardInfo) aLambdaS80S0201000_30.l0, ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition.MORE, aLambdaS80S0201000_30.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1472150oIs interfaceC1472150oIs = ((ShelfManagementCardListAdapterV2) aLambdaS80S0201000_30.l1).c;
        if (interfaceC1472150oIs != null) {
            interfaceC1472150oIs.LIZ((ShelfCardInfo) aLambdaS80S0201000_30.l0, aLambdaS80S0201000_30.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShelfManagementCardListAdapterV2.OnItemClickListener onItemClickListener = ((ShelfManagementCardListAdapterV2) aLambdaS80S0201000_30.l1).f;
        if (onItemClickListener != null) {
            onItemClickListener.LIZ((ShelfCardInfo) aLambdaS80S0201000_30.l0, ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition.REVIEW_REJECTED, aLambdaS80S0201000_30.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        C1463340o4f it = (C1463340o4f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1463340o4f c1463340o4f = (C1463340o4f) aLambdaS80S0201000_30.l0;
        c1463340o4f.LIZ = it.LIZ;
        c1463340o4f.LIZIZ = it.LIZIZ;
        ((C1463260o4X) aLambdaS80S0201000_30.l1).f3375m.put(Integer.valueOf(aLambdaS80S0201000_30.i2), (C1463340o4f) aLambdaS80S0201000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        C1463350o4g it = (C1463350o4g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1463350o4g c1463350o4g = (C1463350o4g) aLambdaS80S0201000_30.l0;
        c1463350o4g.LIZ = it.LIZ;
        c1463350o4g.LIZIZ = it.LIZIZ;
        ((C1463270o4Y) aLambdaS80S0201000_30.l1).B.put(Integer.valueOf(aLambdaS80S0201000_30.i2), (C1463350o4g) aLambdaS80S0201000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a563);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        login.setMessage(strLJJIII);
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS80S0201000_30.l0;
        objectRef.element = objectRef.element;
        login.setSource("enableGift");
        login.setActionType("gift_send");
        login.LIZ(aLambdaS80S0201000_30.i2);
        login.setBundle((Bundle) aLambdaS80S0201000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1576470r18 privilegeSlardarMonitor = ((IProfitServiceExternal) ServiceManager.LJIIJ(IProfitServiceExternal.class)).getPrivilegeSlardarMonitor();
        String str = ((CropAndUploadEmojiMethod) aLambdaS80S0201000_30.l1).f;
        int i = aLambdaS80S0201000_30.i2;
        Intrinsics.checkNotNull(th);
        String strErrorMsg = ErrorUtilsKt.errorMsg(th);
        if (strErrorMsg == null) {
            strErrorMsg = "";
        }
        privilegeSlardarMonitor.LIZIZ(i, C1428350nAE.LIZ(th), str, strErrorMsg);
        ALogger.e("CropAndUploadEmojiMethod", th);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) aLambdaS80S0201000_30.l0);
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1194c3));
        CropAndUploadEmojiMethod cropAndUploadEmojiMethod = (CropAndUploadEmojiMethod) aLambdaS80S0201000_30.l1;
        cropAndUploadEmojiMethod.getClass();
        CropAndUploadEmojiResultModel cropAndUploadEmojiResultModel = new CropAndUploadEmojiResultModel();
        cropAndUploadEmojiResultModel.LIZ(CropAndUploadEmojiResultModel.Code.Success);
        cropAndUploadEmojiResultModel.LIZIZ(0);
        cropAndUploadEmojiMethod.finishWithResult(cropAndUploadEmojiResultModel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        ALogger.i("XplayGlobalService", "getInteractEntranceItem success");
        InteractEntranceCell interactEntranceCellLIZ = ((XplayApi.GetInteractEntranceCellResponse) ((ExtraResponse) obj).LIZJ).LIZ();
        if (interactEntranceCellLIZ != null) {
            C1464310o6E c1464310o6ELIZ = C1464290o6C.LIZ(interactEntranceCellLIZ.LJII());
            int i = aLambdaS80S0201000_30.i2;
            RoomContext roomContext = (RoomContext) aLambdaS80S0201000_30.l1;
            Context context = (Context) aLambdaS80S0201000_30.l0;
            if (!c1464310o6ELIZ.LJIIL.contains(Integer.valueOf(i))) {
                ALogger.i("XplayGlobalService", "startXplay failed, cause: not in supportLiveScene");
                ToastUtil.centerToast("该场景暂不支持此玩法");
            } else {
                C1465660o8P c1465660o8P = C1465660o8P.LIZIZ;
                DataCenter value = roomContext.yl1().getValue();
                long roomId = roomContext.getRoom().getValue().getRoomId();
                String ownerUserIdString = roomContext.getRoom().getValue().getOwnerUserIdString();
                String str = "";
                if (ownerUserIdString == null) {
                    ownerUserIdString = "";
                }
                boolean zBooleanValue = roomContext.isAnchor().getValue().booleanValue();
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                    str = currentUserIdStr;
                }
                XplayScene xplayScene = XplayScene.TalkRoom;
                C1465740o8X c1465740o8X = new C1465740o8X(false, false, null, 2047);
                c1465740o8X.LIZIZ = true;
                c1465660o8P.LJFF(new C1464610o6i(context, roomId, ownerUserIdString, zBooleanValue, str, xplayScene, null, c1464310o6ELIZ, value, c1465740o8X, null, true, 1088));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS80S0201000_30 aLambdaS80S0201000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && c941030aUE.data != 0) {
            if (aLambdaS80S0201000_30.i2 == 0) {
                DataCenter dataCenter = ((C1460080nzP) aLambdaS80S0201000_30.l1).d;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_paid_live_sell_ticket_id", "");
                }
                DataCenter dataCenter2 = ((C1460080nzP) aLambdaS80S0201000_30.l1).d;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_paid_live_sell_ticket_owner_id", "");
                }
            } else {
                long j = ((TicketData) c941030aUE.data).ticketId;
                if (j > 0 && j == ((Ref.LongRef) aLambdaS80S0201000_30.l0).element) {
                    if (!NewCommonSlotOpt.LIZIZ()) {
                        C1460160nzX.LIZ(((C1460080nzP) aLambdaS80S0201000_30.l1).d);
                        boolean z = LiveFlavorUtils.isDouyin;
                        C1460080nzP c1460080nzP = (C1460080nzP) aLambdaS80S0201000_30.l1;
                        ToolbarBroadcastFunction toolbarBroadcastFunction = ToolbarBroadcastFunction.PAID_LIVE_TICKET;
                        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(c1460080nzP.d);
                        c1460190nzaLIZ.LJI = false;
                        c1460190nzaLIZ.LJIIIIZZ = false;
                        c1460190nzaLIZ.LJIILIIL = false;
                        c1460190nzaLIZ.LJIIL = false;
                        c1460190nzaLIZ.LJIIJ = false;
                        c1460190nzaLIZ.LJIIJJI = false;
                        c1460190nzaLIZ.LJIIIZ = false;
                        c1460190nzaLIZ.LJIILJJIL = false;
                        c1460190nzaLIZ.LJII = true;
                        Intrinsics.checkNotNullParameter(toolbarBroadcastFunction, "<set-?>");
                        c1460190nzaLIZ.LJIILL = toolbarBroadcastFunction;
                        DataCenter dataCenter3 = c1460080nzP.d;
                        if (dataCenter3 != null) {
                            dataCenter3.lambda$put$1("data_live_mini_app_commerce_status", c1460190nzaLIZ);
                        }
                    }
                    DataCenter dataCenter4 = ((C1460080nzP) aLambdaS80S0201000_30.l1).d;
                    if (dataCenter4 != null) {
                        dataCenter4.lambda$put$1("data_paid_live_sell_ticket_id", String.valueOf(((Ref.LongRef) aLambdaS80S0201000_30.l0).element));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0201000_30(C1463340o4f c1463340o4f, C1463260o4X c1463260o4X, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1463340o4f;
        this.l1 = c1463260o4X;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0201000_30(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, int i, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l0 = objectRef;
        this.i2 = objectRef2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0201000_30(C1463350o4g c1463350o4g, C1463270o4Y c1463270o4Y, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1463350o4g;
        this.l1 = c1463270o4Y;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0201000_30(ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2, ShelfCardInfo shelfCardInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = shelfManagementCardListAdapterV2;
        this.l0 = shelfCardInfo;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0201000_30(CropAndUploadEmojiMethod cropAndUploadEmojiMethod, int i, File file, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = cropAndUploadEmojiMethod;
        this.i2 = i;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0201000_30(int i, C1460080nzP c1460080nzP, Ref.LongRef longRef, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c1460080nzP;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0201000_30(int i, RoomContext roomContext, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = roomContext;
        this.l0 = context;
    }
}
