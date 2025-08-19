package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C0FF8;
import X.C1720320ul9;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20861016dR;
import X.C559630LqQ;
import Y.ACListenerS558S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImStrangerBlockOptimize;
import com.ss.android.ugc.aweme.im.sdk.business.block.ImProfileBlockPeopleFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class BlockUserRoute extends BaseActionbarRoute implements WeakHandler.IHandler {
    public Context activity;
    public String enterFrom;
    public String enterMethod;
    public String mConversationId;
    public WeakHandler mHandler;
    public boolean mIsVisiableReportShow;
    public IMUser mUser;

    public final Context getActivity() {
        return this.activity;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getMConversationId() {
        return this.mConversationId;
    }

    public final boolean getMIsVisiableReportShow() {
        return this.mIsVisiableReportShow;
    }

    public final IMUser getMUser() {
        return this.mUser;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "user_id"});
    }

    public final void queryUser() {
        String uid;
        C0FF8 c0ff8 = new C0FF8();
        IMUser iMUser = this.mUser;
        String secUid = null;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        c0ff8.LIZ.LIZ = uid;
        IMUser iMUser2 = this.mUser;
        if (iMUser2 != null) {
            secUid = iMUser2.getSecUid();
        }
        c0ff8.LIZ.LIZIZ = secUid;
        c0ff8.LIZ.LJ = "BlockUserRoute";
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36(this, 103));
    }

    private final void showBlockDialogWithReport() {
        ImProfileBlockPeopleFragment imProfileBlockPeopleFragment = new ImProfileBlockPeopleFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("user", this.mUser);
        bundle.putString("enter_from", this.enterFrom);
        bundle.putString("enter_method", this.enterMethod);
        bundle.putBoolean("is_show_block_it_see_me_view", false);
        bundle.putBoolean("im_block_fragment_show_report", true);
        bundle.putString("conversation_id", this.mConversationId);
        imProfileBlockPeopleFragment.setArguments(bundle);
        imProfileBlockPeopleFragment.setWeakHandlerListener(this);
        try {
            Context context = this.activity;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            if (supportFragmentManager != null) {
                imProfileBlockPeopleFragment.show(supportFragmentManager, "ImProfileBlockPeopleFragment");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.blo3", "sbldiwr", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
        }
    }

    private final void onBlock() {
        boolean z;
        String uid;
        String secUid;
        String uid2;
        String uid3;
        IMUser iMUser = this.mUser;
        if (iMUser != null && iMUser.isBlock()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z) {
            ABImStrangerBlockOptimize.LIZ.getClass();
            if (ABImStrangerBlockOptimize.LIZ()) {
                showBlockDialogWithReport();
            } else {
                showBlockDialog();
            }
            PlatformAbility.LIZIZ.getProfile().LJJIIJ();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", this.enterFrom);
            c1849320y7D.LJJIFFI("enter_method", this.enterMethod);
            IMUser iMUser2 = this.mUser;
            if (iMUser2 != null && (uid3 = iMUser2.getUid()) != null) {
                str = uid3;
            }
            c1849320y7D.LJJIFFI("to_user_id", str);
            C1866710yZG.LJFF("click_block", c1849320y7D.builder());
            return;
        }
        IMUser iMUser3 = this.mUser;
        if (iMUser3 != null && (secUid = iMUser3.getSecUid()) != null) {
            WeakHandler weakHandler = this.mHandler;
            IMUser iMUser4 = this.mUser;
            if (iMUser4 == null || (uid2 = iMUser4.getUid()) == null) {
                uid2 = "";
            }
            CommonNetApiUtil.LIZ(weakHandler, uid2, secUid, 0, 1);
        }
        PlatformAbility.LIZIZ.getProfile().LJJIZ();
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_from", this.enterFrom);
        c1849320y7D2.LJJIFFI("enter_method", this.enterMethod);
        IMUser iMUser5 = this.mUser;
        if (iMUser5 != null && (uid = iMUser5.getUid()) != null) {
            str = uid;
        }
        c1849320y7D2.LJJIFFI("to_user_id", str);
        C1866710yZG.LJFF("click_unblock", c1849320y7D2.builder());
    }

    private final void showBlockDialog() {
        Integer numValueOf;
        IMUser iMUser = this.mUser;
        if (iMUser != null) {
            numValueOf = Integer.valueOf(iMUser.getUserNotShow());
        } else {
            numValueOf = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getProfile().LJJII();
        boolean z = true;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            platformAbility.getProfile().LJJIJIL();
            if (numValueOf == null || numValueOf.intValue() != 2) {
                ACListenerS558S0100000_36 aCListenerS558S0100000_36 = new ACListenerS558S0100000_36(this, 3);
                IMUser iMUser2 = this.mUser;
                if (iMUser2 == null || iMUser2.getFollowStatus() != 2) {
                    z = false;
                }
                C20861016dR.LJFF(this.activity, z, aCListenerS558S0100000_36);
                return;
            }
        }
        ImProfileBlockPeopleFragment imProfileBlockPeopleFragment = new ImProfileBlockPeopleFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("user", this.mUser);
        bundle.putString("enter_from", "message_chat");
        bundle.putString("enter_method", this.enterMethod);
        imProfileBlockPeopleFragment.setArguments(bundle);
        imProfileBlockPeopleFragment.setWeakHandlerListener(this);
        try {
            Context context = this.activity;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            if (supportFragmentManager != null) {
                imProfileBlockPeopleFragment.show(supportFragmentManager, "ImProfileBlockPeopleFragment");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.blo3", "sbldi", "java/lang/IllegalStateException", ProfileManager.VERSION);
            IMLog.e(e);
        }
    }

    public final void setActivity(Context context) {
        this.activity = context;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setMConversationId(String str) {
        this.mConversationId = str;
    }

    public final void setMIsVisiableReportShow(boolean z) {
        this.mIsVisiableReportShow = z;
    }

    public final void setMUser(IMUser iMUser) {
        this.mUser = iMUser;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) throws JSONException {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsg ");
        Integer numValueOf2 = null;
        if (message != null) {
            numValueOf2 = Integer.valueOf(message.what);
        }
        sb.append(numValueOf2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 1) {
                onBlockResponse(message.obj);
            } else {
                if (numValueOf.intValue() != 3) {
                    return;
                }
                onBlockItSeeMeResponse(message.obj);
            }
        }
    }

    public final void onRefreshUser(IMUser iMUser) {
        Integer numValueOf;
        Integer numValueOf2;
        this.mUser = iMUser;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshUserFollowStatus mUser.followStatus ");
        IMUser iMUser2 = this.mUser;
        Boolean boolValueOf = null;
        if (iMUser2 != null) {
            numValueOf = Integer.valueOf(iMUser2.getFollowStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" , mUser.followerStatus ");
        IMUser iMUser3 = this.mUser;
        if (iMUser3 != null) {
            numValueOf2 = Integer.valueOf(iMUser3.getFollowerStatus());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" block ");
        IMUser iMUser4 = this.mUser;
        if (iMUser4 != null) {
            boolValueOf = Boolean.valueOf(iMUser4.isBlock());
        }
        sb.append(boolValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, false, null, false, 58));
        EventBusWrapper.post(new Object() { // from class: X.0ukv
        });
    }

    private final void onBlockItSeeMeResponse(Object obj) {
        Integer numLJIILIIL;
        if (obj instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) obj;
            if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                C1745020vOz.LJIIIIZZ(this.activity, apiServerException.getErrorMsg(), 0, 12);
                return;
            } else {
                C1745020vOz.LJII(this.activity, R.string.__res_0x7f1149a3, 0, 12);
                return;
            }
        }
        if (obj instanceof Exception) {
            C1745020vOz.LJII(this.activity, R.string.__res_0x7f116154, 0, 12);
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getProfile().LJIILIIL(obj) == null || (numLJIILIIL = platformAbility.getProfile().LJIILIIL(obj)) == null) {
            return;
        }
        if (numLJIILIIL.intValue() == 0) {
            IMUser iMUser = this.mUser;
            if (iMUser != null) {
                platformAbility.getProfile().LJJII();
                iMUser.setUserNotShow(1);
            }
            C1745020vOz.LJII(this.activity, R.string.__res_0x7f113bd0, 0, 12);
            return;
        }
        if (numLJIILIIL.intValue() != 1) {
            return;
        }
        IMUser iMUser2 = this.mUser;
        if (iMUser2 != null) {
            platformAbility.getProfile().LJJIJIL();
            iMUser2.setUserNotShow(2);
        }
        C1745020vOz.LJII(this.activity, R.string.__res_0x7f117086, 0, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onBlockResponse(java.lang.Object r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.BlockUserRoute.onBlockResponse(java.lang.Object):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String param = getParam("user_id");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = param;
        c0ff8.LIZ.LJ = "ReportRoute";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
        if (iMUserLJIILJJIL == null) {
            return false;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "conversation_block", false, 2, (Object) null)) {
            return !iMUserLJIILJJIL.isBlock();
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "conversation_unblock", false, 2, (Object) null)) {
            return false;
        }
        return iMUserLJIILJJIL.isBlock();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BlockUserRoute_doAction_mHandler");
        this.mHandler = weakHandler;
        this.activity = context;
        String param = getParam("user_id");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = param;
        c0ff8.LIZ.LJ = "ReportRoute";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
        if (iMUserLJIILJJIL == null) {
            return Boolean.FALSE;
        }
        this.mUser = iMUserLJIILJJIL;
        this.mConversationId = getParam("conversation_id");
        this.mIsVisiableReportShow = Intrinsics.areEqual(getParam("show_report"), ProfileManager.VERSION);
        String param2 = getParam("enter_method");
        if (param2 == null) {
            param2 = "action_bar";
        }
        this.enterMethod = param2;
        String param3 = getParam("enter_from");
        if (param3 == null) {
            param3 = "message_chat";
        }
        this.enterFrom = param3;
        onBlock();
        return Boolean.TRUE;
    }
}
