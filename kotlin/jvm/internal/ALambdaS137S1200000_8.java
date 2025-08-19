package kotlin.jvm.internal;

import X.C0LKR;
import X.C113X;
import X.C117F;
import X.C1754270vdu;
import X.C376900EjN;
import X.C377390EkA;
import X.C377420EkD;
import X.C377860Ekv;
import X.C378650EmC;
import X.C381740ErB;
import X.C382250Es0;
import X.C382270Es2;
import X.InterfaceC377530EkO;
import X.InterfaceC377620EkX;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction$checkShow$1$1;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.HangoutWidgetProxy;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataServiceImpl;
import com.ss.android.ugc.aweme.closefriends.relation.event.CloseFriendsEventCenter;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes.HolidayWishPushWidget;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBDatabase;
import com.ss.android.ugc.aweme.localize.service.storage.read.TableReader;
import com.ss.android.ugc.aweme.profile.model.User;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.HandleORMOperation;
import com.tencent.wcdb.orm.TableBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS137S1200000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        ((Database) aLambdaS137S1200000_8.l2).createTable(aLambdaS137S1200000_8.s0, (TableBinding) aLambdaS137S1200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        ((HangoutWidgetProxy) aLambdaS137S1200000_8.l2).LIZIZ((Context) aLambdaS137S1200000_8.l1, BaseHangoutWidgetAction.Companion.Command.CHECK_SHOW, TuplesKt.to("aid", aLambdaS137S1200000_8.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        HandleORMOperation handleORMOperation = (HandleORMOperation) ((WCDBDatabase) aLambdaS137S1200000_8.l2).LIZJ.getValue();
        if (handleORMOperation != null) {
            handleORMOperation.createTable(aLambdaS137S1200000_8.s0, (TableBinding) aLambdaS137S1200000_8.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        BaseHangoutWidgetAction baseHangoutWidgetAction = (BaseHangoutWidgetAction) aLambdaS137S1200000_8.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkShow ");
        sb.append(aLambdaS137S1200000_8.s0);
        baseHangoutWidgetAction.log(StringBuilderCache.release(sb));
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$checkShow$1$1((BaseHangoutWidgetAction) aLambdaS137S1200000_8.l2, (Context) aLambdaS137S1200000_8.l1, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        InterfaceC377620EkX interfaceC377620EkXLIZLLL = C376900EjN.LIZ(((TableReader) aLambdaS137S1200000_8.l2).LIZ).LIZLLL();
        String str = aLambdaS137S1200000_8.s0;
        if (str == null) {
            str = "";
        }
        return C377420EkD.LIZ(interfaceC377620EkXLIZLLL.LJFF(str, C377390EkA.LIZ((C377860Ekv) aLambdaS137S1200000_8.l1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        List list = (List) aLambdaS137S1200000_8.l1;
        CloseFriendsDataServiceImpl closeFriendsDataServiceImpl = (CloseFriendsDataServiceImpl) aLambdaS137S1200000_8.l2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String str = "";
            if (it.hasNext()) {
                C381740ErB c381740ErB = (C381740ErB) it.next();
                String str2 = c381740ErB.LIZ;
                if (str2 != null) {
                    str = str2;
                }
                arrayList.add(new C382250Es0(str, closeFriendsDataServiceImpl.LJIILJJIL(str2), C117F.LIZIZ(c381740ErB.LIZIZ)));
            } else {
                CloseFriendsEventCenter.LIZ(new C382270Es2(arrayList, aLambdaS137S1200000_8.s0, new C113X(0, "", "", new Bundle())));
                return Unit.INSTANCE;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS137S1200000_8 aLambdaS137S1200000_8) {
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = ((HolidayWishPushWidget) aLambdaS137S1200000_8.l2).getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = ((IMUser) aLambdaS137S1200000_8.l1).getUid();
        c0lkr.LJI = aLambdaS137S1200000_8.s0;
        c0lkr.LJII = "inner_push";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(11);
        businessExtra.setNeedHalfScreen(true);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS137S1200000_8 r16) {
        /*
            Method dump skipped, instructions count: 1273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS137S1200000_8.invoke$7(kotlin.jvm.internal.ALambdaS137S1200000_8):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1200000_8(HolidayWishPushWidget holidayWishPushWidget, IMUser iMUser, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = holidayWishPushWidget;
        this.l1 = iMUser;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1200000_8(HangoutWidgetProxy hangoutWidgetProxy, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = hangoutWidgetProxy;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1200000_8(User user, String str, C378650EmC c378650EmC, int i) {
        super(0);
        this.$t = i;
        this.l1 = user;
        this.s0 = str;
        this.l2 = c378650EmC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1200000_8(List list, List<C381740ErB> list2, String str, CloseFriendsDataServiceImpl closeFriendsDataServiceImpl) {
        super(0);
        this.$t = closeFriendsDataServiceImpl;
        this.l1 = list;
        this.s0 = list2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1200000_8(WCDBDatabase wCDBDatabase, WCDBDatabase wCDBDatabase2, String str, TableBinding<?> tableBinding) {
        super(0);
        this.$t = tableBinding;
        this.l2 = wCDBDatabase;
        this.s0 = wCDBDatabase2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1200000_8(TableReader tableReader, TableReader<InterfaceC377530EkO> tableReader2, String str, C377860Ekv c377860Ekv) {
        super(0);
        this.$t = c377860Ekv;
        this.l2 = tableReader;
        this.s0 = tableReader2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1200000_8(BaseHangoutWidgetAction baseHangoutWidgetAction, BaseHangoutWidgetAction<Object> baseHangoutWidgetAction2, String str, Context context) {
        super(0);
        this.$t = context;
        this.l2 = baseHangoutWidgetAction;
        this.s0 = baseHangoutWidgetAction2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1200000_8(Database database, Database database2, String str, TableBinding<?> tableBinding) {
        super(0);
        this.$t = tableBinding;
        this.l2 = database;
        this.s0 = database2;
        this.l1 = str;
    }
}
