package kotlin.jvm.internal;

import X.C0FF8;
import X.C1824690xTU;
import X.C1827020xXF;
import X.C1844030xyg;
import X.C1844040xyh;
import X.C1844720xzn;
import X.C1847250y3s;
import X.C1847510y4I;
import X.C1849720y7r;
import X.C1852670yCc;
import X.C1852820yCr;
import X.C1853560yE3;
import X.C1855070yGU;
import X.C1865790yXm;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNetworkException;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xferrari.network.utils.XQExceptionMonitor;
import com.bytedance.android.xferrari.network.utils.XQNetException;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.abtest.ImUserAcceptDowngradeSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopLogic;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineApi;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderLogic;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS104S0110000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(C1844720xzn c1844720xzn, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1844720xzn;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(TopOnlineFolderLogic topOnlineFolderLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = topOnlineFolderLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(boolean z, IncentiveMessageTabTopLogic incentiveMessageTabTopLogic, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = incentiveMessageTabTopLogic;
    }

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
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        Throwable th = (Throwable) obj;
        ((CombinedLoader) aLambdaS104S0110000_36.l0).LJII = false;
        CombinedLoader combinedLoader = (CombinedLoader) aLambdaS104S0110000_36.l0;
        Intrinsics.checkNotNull(th);
        combinedLoader.LIZJ(th, aLambdaS104S0110000_36.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1847510y4I postState = (C1847510y4I) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        boolean z = aLambdaS104S0110000_36.z1;
        int showType = ((IncentiveMessageTabTopLogic) aLambdaS104S0110000_36.l0).getShowType();
        postState.getClass();
        return new C1847510y4I(z, showType);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1847510y4I postState = (C1847510y4I) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        boolean z = aLambdaS104S0110000_36.z1;
        int showType = ((IncentiveMessageTabTopLogic) aLambdaS104S0110000_36.l0).getShowType();
        postState.getClass();
        return new C1847510y4I(z, showType);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        List list = (List) obj;
        C1849720y7r.LIZ.LIZ("CombinedLoader over:", list);
        ((CombinedLoader) aLambdaS104S0110000_36.l0).LJII = false;
        CombinedLoader combinedLoader = (CombinedLoader) aLambdaS104S0110000_36.l0;
        Intrinsics.checkNotNull(list);
        combinedLoader.LIZIZ(list, aLambdaS104S0110000_36.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1824690xTU c1824690xTULIZLLL;
        Throwable th = (Throwable) obj;
        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            c1824690xTULIZLLL = C1827020xXF.LIZIZ(th);
        } else {
            c1824690xTULIZLLL = C1827020xXF.LIZLLL(th);
        }
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS104S0110000_36.l0, c1824690xTULIZLLL, null, aLambdaS104S0110000_36.z1);
        String str = c1824690xTULIZLLL.LIZIZ;
        Intrinsics.checkNotNull(th);
        XQExceptionMonitor.LIZIZ(str, new XQNetException(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        List<BaseInfo> data;
        C1853560yE3 setState = (C1853560yE3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        TopOnlineFolderLogic topOnlineFolderLogic = (TopOnlineFolderLogic) aLambdaS104S0110000_36.l0;
        String str = topOnlineFolderLogic.cacheText;
        if (str == null) {
            C1852820yCr c1852820yCr = topOnlineFolderLogic.textProvider;
            TopOnlineApi topOnlineApi = topOnlineFolderLogic.getTopOnlineApi();
            if (topOnlineApi != null) {
                data = topOnlineApi.getData();
            } else {
                data = null;
            }
            String strLIZ = c1852820yCr.LIZ(data);
            topOnlineFolderLogic.cacheText = strLIZ;
            topOnlineFolderLogic.skylightRepository.LIZLLL(strLIZ);
            str = topOnlineFolderLogic.cacheText;
        }
        return C1853560yE3.LIZ(setState, true, str, aLambdaS104S0110000_36.z1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        boolean zBooleanValue;
        Boolean boolIsFold;
        C1852670yCc setState = (C1852670yCc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        TopOnlineFolderApi topOnlineFolderApi = ((TopOnlineLogic) aLambdaS104S0110000_36.l0).getTopOnlineFolderApi();
        if (topOnlineFolderApi != null && (boolIsFold = topOnlineFolderApi.isFold()) != null) {
            zBooleanValue = boolIsFold.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return C1852670yCc.LIZ(setState, null, false, 0, null, zBooleanValue, aLambdaS104S0110000_36.z1, false, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((GenericTemplateMobHelper) aLambdaS104S0110000_36.l0).LJIJJ("edit_template_preview_page").builder());
        GenericTemplateMobHelper genericTemplateMobHelper = (GenericTemplateMobHelper) aLambdaS104S0110000_36.l0;
        creativeMobEvent.appendParam(genericTemplateMobHelper.LJIL(genericTemplateMobHelper.LJ, genericTemplateMobHelper.LIZLLL).builder());
        if (aLambdaS104S0110000_36.z1) {
            str = "physical_button";
        } else {
            str = "click_btn";
        }
        creativeMobEvent.appendParam("cancel_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1865790yXm.LIZIZ(((C1844030xyg) aLambdaS104S0110000_36.l0).getContext());
        C1855070yGU.LIZIZ.LJFF().LJIIZILJ("find_friends", null, null, aLambdaS104S0110000_36.z1, null, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1865790yXm.LIZIZ(((C1844040xyh) aLambdaS104S0110000_36.l0).getContext());
        C1855070yGU.LIZIZ.LJFF().LJIIZILJ("find_friends", null, null, aLambdaS104S0110000_36.z1, null, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1855070yGU.LIZIZ.LJFF().LJIL(3, ((C1844720xzn) aLambdaS104S0110000_36.l0).a, ((C1844720xzn) aLambdaS104S0110000_36.l0).getContext());
        boolean z = aLambdaS104S0110000_36.z1;
        C1844720xzn c1844720xzn = (C1844720xzn) aLambdaS104S0110000_36.l0;
        C1847250y3s.LIZIZ("password", null, null, z, c1844720xzn.b, c1844720xzn.c, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        C1824690xTU c1824690xTULIZLLL;
        Throwable th = (Throwable) obj;
        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            c1824690xTULIZLLL = C1827020xXF.LIZIZ(th);
        } else if (th instanceof XQNetworkException) {
            XQNetworkException xQNetworkException = (XQNetworkException) th;
            String message = xQNetworkException.getMessage();
            if (message == null) {
                message = "";
            }
            c1824690xTULIZLLL = new C1824690xTU(-3, message, "", xQNetworkException.getInternalErrorCode(), th, null, 32);
        } else {
            c1824690xTULIZLLL = C1827020xXF.LIZLLL(th);
        }
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS104S0110000_36.l0, c1824690xTULIZLLL, null, aLambdaS104S0110000_36.z1);
        String str = c1824690xTULIZLLL.LIZIZ;
        Intrinsics.checkNotNull(th);
        XQExceptionMonitor.LIZIZ(str, new XQNetException(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        IMUser iMUserClone;
        String uid;
        IMUser iMUser = (IMUser) obj;
        ((SingleUserInfoServiceLogic) aLambdaS104S0110000_36.l0).LJIJI(iMUser);
        SingleUserInfoServiceLogic singleUserInfoServiceLogic = (SingleUserInfoServiceLogic) aLambdaS104S0110000_36.l0;
        IMUser fromUser = singleUserInfoServiceLogic.d.getFromUser();
        boolean z = true;
        if (fromUser != null && fromUser.isEnterprise()) {
            singleUserInfoServiceLogic.d.setChatType(2);
        }
        MutableLiveData<IMUser> mutableLiveData = ((SingleUserInfoServiceLogic) aLambdaS104S0110000_36.l0).j;
        String secUid = null;
        if (iMUser != null) {
            iMUserClone = iMUser.clone();
        } else {
            iMUserClone = null;
        }
        mutableLiveData.setValue(iMUserClone);
        if (!aLambdaS104S0110000_36.z1) {
            IMLog.i("SingleChatUserInfo", "fetching by ServiceLogic");
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
            c0ff8.LIZ.LJ = "SingleUserInfoServiceLogic-onCreate-2";
            IMUser fromUser2 = ((SingleUserInfoServiceLogic) aLambdaS104S0110000_36.l0).d.getFromUser();
            if (fromUser2 != null) {
                uid = fromUser2.getUid();
            } else {
                uid = null;
            }
            c0ff8.LIZ.LIZ = uid;
            IMUser fromUser3 = ((SingleUserInfoServiceLogic) aLambdaS104S0110000_36.l0).d.getFromUser();
            if (fromUser3 != null) {
                secUid = fromUser3.getSecUid();
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secUid;
            userRequestParam.LJII = false;
            c0ff8.LIZ("wish_flag", ProfileManager.VERSION);
            if (iMUser == null || !((Boolean) ImUserAcceptDowngradeSettings.LIZ.getValue()).booleanValue()) {
                z = false;
            }
            c0ff8.LIZ("accept_downgrade", String.valueOf(z));
            c0ff8.LIZ("need_check_data_diff", ProfileManager.VERSION);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36((SingleUserInfoServiceLogic) aLambdaS104S0110000_36.l0, 138));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS104S0110000_36 aLambdaS104S0110000_36, Object obj) {
        IMUser iMUserClone;
        String uid;
        IMUser iMUser = (IMUser) obj;
        ((FormatUserInfoServiceLogic) aLambdaS104S0110000_36.l0).LJIJI(iMUser);
        FormatUserInfoServiceLogic formatUserInfoServiceLogic = (FormatUserInfoServiceLogic) aLambdaS104S0110000_36.l0;
        IMUser fromUser = formatUserInfoServiceLogic.d.getFromUser();
        boolean z = true;
        if (fromUser != null && fromUser.isEnterprise()) {
            formatUserInfoServiceLogic.d.setChatType(2);
        }
        MutableLiveData<IMUser> mutableLiveData = ((FormatUserInfoServiceLogic) aLambdaS104S0110000_36.l0).h;
        String secUid = null;
        if (iMUser != null) {
            iMUserClone = iMUser.clone();
        } else {
            iMUserClone = null;
        }
        mutableLiveData.setValue(iMUserClone);
        if (!aLambdaS104S0110000_36.z1) {
            IMLog.i("SingleChatUserInfo", "fetching by ServiceLogic");
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
            c0ff8.LIZ.LJ = "SingleUserInfoServiceLogic-onCreate-2";
            IMUser fromUser2 = ((FormatUserInfoServiceLogic) aLambdaS104S0110000_36.l0).d.getFromUser();
            if (fromUser2 != null) {
                uid = fromUser2.getUid();
            } else {
                uid = null;
            }
            c0ff8.LIZ.LIZ = uid;
            IMUser fromUser3 = ((FormatUserInfoServiceLogic) aLambdaS104S0110000_36.l0).d.getFromUser();
            if (fromUser3 != null) {
                secUid = fromUser3.getSecUid();
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secUid;
            userRequestParam.LJII = false;
            c0ff8.LIZ("wish_flag", ProfileManager.VERSION);
            if (iMUser == null || !((Boolean) ImUserAcceptDowngradeSettings.LIZ.getValue()).booleanValue()) {
                z = false;
            }
            c0ff8.LIZ("accept_downgrade", String.valueOf(z));
            c0ff8.LIZ("need_check_data_diff", ProfileManager.VERSION);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36((FormatUserInfoServiceLogic) aLambdaS104S0110000_36.l0, 163));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0110000_36(INetworkCallBack iNetworkCallBack, INetworkCallBack<Object> iNetworkCallBack2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = iNetworkCallBack;
        this.z1 = iNetworkCallBack2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(SingleUserInfoServiceLogic singleUserInfoServiceLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = singleUserInfoServiceLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(C1844040xyh c1844040xyh, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1844040xyh;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(TopOnlineLogic topOnlineLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = topOnlineLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(FormatUserInfoServiceLogic formatUserInfoServiceLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = formatUserInfoServiceLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0110000_36(CombinedLoader combinedLoader, CombinedLoader<R> combinedLoader2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = combinedLoader;
        this.z1 = combinedLoader2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(GenericTemplateMobHelper genericTemplateMobHelper, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = genericTemplateMobHelper;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0110000_36(C1844030xyg c1844030xyg, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1844030xyg;
        this.z1 = z;
    }
}
