package kotlin.jvm.internal;

import X.C11A7;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1847660y4X;
import X.C2242191Cic;
import X.C970170bFE;
import X.InterfaceC20541715Jk;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS17S2300000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S2300000_48 aLambdaS17S2300000_48, Object obj) {
        C2242191Cic showTextLabel = (C2242191Cic) obj;
        Intrinsics.checkNotNullParameter(showTextLabel, "$this$showTextLabel");
        String labelText = ((UserInfoFollowLabel) aLambdaS17S2300000_48.l2).getLabelText();
        if (labelText == null) {
            labelText = "铁粉";
        }
        showTextLabel.LJII = labelText;
        showTextLabel.LJI = new ALambdaS29S2300000_48((UserInfoFollowLabel) aLambdaS17S2300000_48.l2, (User) aLambdaS17S2300000_48.l3, aLambdaS17S2300000_48.s1, (MultiIconLabelCellBlock) aLambdaS17S2300000_48.l4, aLambdaS17S2300000_48.s0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S2300000_48 aLambdaS17S2300000_48, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && (str = aLambdaS17S2300000_48.s0) != null) {
            EventBusWrapper.post(new C970170bFE(str));
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS17S2300000_48.l3;
        String str2 = aLambdaS17S2300000_48.s1;
        concurrentHashMap.put(str2, new C11A7(str2, zBooleanValue, false));
        IMSecuritySchemeHelper.LIZ.LIZ((ConcurrentHashMap) aLambdaS17S2300000_48.l3, (List) aLambdaS17S2300000_48.l4, (InterfaceC20541715Jk) aLambdaS17S2300000_48.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S2300000_48 aLambdaS17S2300000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            if (((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getLeftShowTime() > ImLightFriendActivePushAniTimeSetting.LIZ()) {
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).c);
                c1735060v8v.LJIILIIL(iMUser.getUid());
                c1735060v8v.LJI(new C1734970v8m("click_inner_push", aLambdaS17S2300000_48.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
                c1735060v8v.LIZIZ(new C1737590vD0((View) aLambdaS17S2300000_48.l2, (View) aLambdaS17S2300000_48.l3));
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                lightInteractionService.LIZJ(c1735060v8v.LIZ());
                FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB = (FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4;
                friendActiveNotificationWidgetNB.f = false;
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FriendActiveNotificationWidgetNB$sayHello$1_invoke_delayHandler");
                friendActiveNotificationWidgetNB.e = transmitHandler;
                FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB2 = (FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4;
                TransmitHandler transmitHandler2 = friendActiveNotificationWidgetNB2.e;
                if (transmitHandler2 != null) {
                    transmitHandler2.postDelayed(friendActiveNotificationWidgetNB2.k, ImLightFriendActivePushAniTimeSetting.LIZ());
                }
                Context context = ((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getRootBannerView();
                C1847660y4X.LIZ(iMUser, context, aLambdaS17S2300000_48.s0, AFLambdaS346S0000000_48.get$arr$(317));
            } else {
                LightInteractionService lightInteractionService2 = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v2 = new C1735060v8v();
                c1735060v8v2.LJFF(((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).c);
                c1735060v8v2.LJIILIIL(iMUser.getUid());
                c1735060v8v2.LJI(new C1734970v8m("click_inner_push", aLambdaS17S2300000_48.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
                lightInteractionService2.LIZJ(c1735060v8v2.LIZ());
                Context context2 = ((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getRootBannerView();
                C1847660y4X.LIZ(iMUser, context2, aLambdaS17S2300000_48.s0, new ALambdaS879S0100000_48((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4, 295));
            }
        } else {
            Context context3 = ((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String str = aLambdaS17S2300000_48.s1;
            FriendActivePushHandler.Companion.getClass();
            FriendActiveActionHelper.Companion.LJ(context3, str, FriendActivePushHandler.tag, aLambdaS17S2300000_48.s0, null, null, "get_online", ((FriendActiveNotificationWidgetNB) aLambdaS17S2300000_48.l4).getRootBannerView());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2300000_48(String str, String str2, ConcurrentHashMap<String, C11A7> concurrentHashMap, String str3, List<String> list, InterfaceC20541715Jk interfaceC20541715Jk) {
        super(1);
        this.$t = interfaceC20541715Jk;
        this.s0 = str;
        this.l3 = str2;
        this.s1 = concurrentHashMap;
        this.l4 = str3;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S2300000_48(FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB, String str, View view, View view2, String str2, int i) {
        super(1);
        this.$t = i;
        this.l4 = friendActiveNotificationWidgetNB;
        this.s0 = str;
        this.l2 = view;
        this.l3 = view2;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S2300000_48(UserInfoFollowLabel userInfoFollowLabel, User user, String str, MultiIconLabelCellBlock multiIconLabelCellBlock, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = userInfoFollowLabel;
        this.l3 = user;
        this.s1 = str;
        this.l4 = multiIconLabelCellBlock;
        this.s0 = str2;
    }
}
