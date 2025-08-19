package com.ss.android.ugc.aweme.im.group.impl.business.join.delegate;

import X.C0FF8;
import X.C1729700v0H;
import X.C1740710vI2;
import X.InterfaceC396620Fa5;
import X.InterfaceC396760FaJ;
import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AddMemberDelegate implements InterfaceC396620Fa5 {
    public final InterfaceC396620Fa5 LIZ;
    public final InterfaceC396760FaJ LIZIZ;
    public CheckMsgInfo LIZJ;

    @Override // X.InterfaceC396620Fa5
    public final CheckMsgInfo LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC396620Fa5
    public final InterfaceC396760FaJ LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC396620Fa5
    public final void LIZJ(CheckMsgInfo checkMsgInfo) {
        this.LIZJ = checkMsgInfo;
    }

    @Override // X.InterfaceC396620Fa5
    public final void onFailure(IMError iMError) {
        this.LIZ.onFailure(iMError);
    }

    public AddMemberDelegate(InterfaceC396620Fa5 addMemberCallback) {
        Intrinsics.checkNotNullParameter(addMemberCallback, "addMemberCallback");
        this.LIZ = addMemberCallback;
        this.LIZIZ = addMemberCallback.LJ();
        this.LIZJ = addMemberCallback.LIZIZ();
    }

    @Override // X.InterfaceC396620Fa5
    public final boolean LIZ(List<? extends IMUser> list) {
        String string;
        if (!this.LIZ.LIZ(list) && list != null) {
            StringBuilder sb = new StringBuilder();
            for (IMUser iMUser : list) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LJ = "GroupMemberAdd-parseCheckMsg";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                c0ff8.LIZ.LIZ = iMUser.getUid();
                String secUid = iMUser.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZIZ = secUid;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                if (iMUserLJJ != null) {
                    sb.append(C1729700v0H.LJIILL(iMUserLJJ, true, "contact.name", null));
                    sb.append("、");
                } else {
                    sb.append(iMUser.getDisplayName());
                    sb.append("、");
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            if (list.size() > 1) {
                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(list.size()));
            } else {
                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
            }
            Intrinsics.checkNotNull(string);
            LJFF(string, list);
        }
        return true;
    }

    public final void LJFF(String str, List<? extends IMContact> list) {
        Context context;
        Activity activity;
        InterfaceC396760FaJ interfaceC396760FaJ = this.LIZIZ;
        if (interfaceC396760FaJ != null && interfaceC396760FaJ.getContext() != null) {
            InterfaceC396760FaJ interfaceC396760FaJ2 = this.LIZIZ;
            Context context2 = null;
            if (interfaceC396760FaJ2 != null) {
                context = interfaceC396760FaJ2.getContext();
            } else {
                context = null;
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()) {
                context2 = ActivityStack.getValidTopActivity();
                if (context2 == null) {
                    context2 = C1740710vI2.LIZJ();
                }
            } else {
                InterfaceC396760FaJ interfaceC396760FaJ3 = this.LIZIZ;
                if (interfaceC396760FaJ3 != null) {
                    context2 = interfaceC396760FaJ3.getContext();
                }
            }
            InterfaceC396760FaJ interfaceC396760FaJ4 = this.LIZIZ;
            if (interfaceC396760FaJ4 != null) {
                interfaceC396760FaJ4.LIZJ();
            }
            Intrinsics.checkNotNull(context2);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context2);
            duxAlertDialogBuilder.title(str);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11433b, new ALambdaS584S0200000_8(this, (AddMemberDelegate) list, (List<? extends IMContact>) 20));
            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS584S0200000_8(this, (AddMemberDelegate) list, (List<? extends IMContact>) 21));
            duxAlertDialogBuilder.show();
        }
    }

    @Override // X.InterfaceC396620Fa5
    public final boolean LIZLLL(CheckMsgInfo checkMsgInfo, IMError iMError, List list) {
        if (!this.LIZ.LIZLLL(checkMsgInfo, iMError, list) && checkMsgInfo != null) {
            Integer statusCode = checkMsgInfo.getStatusCode();
            if (statusCode != null && statusCode.intValue() == 7508) {
                LJFF("当前群聊人数过多，为避免打扰，需对方同意后才能进入群聊", checkMsgInfo.getInvalidMembers());
                return true;
            }
            Integer statusCode2 = checkMsgInfo.getStatusCode();
            if (statusCode2 != null && statusCode2.intValue() == 7534) {
                String statusMsg = checkMsgInfo.getStatusMsg();
                if (statusMsg == null) {
                    statusMsg = "本群已设置进群条件，添加好友入群将给对方发送邀请链接";
                }
                LJFF(statusMsg, checkMsgInfo.getInvalidMembers());
                return true;
            }
            Integer statusCode3 = checkMsgInfo.getStatusCode();
            if (statusCode3 != null && statusCode3.intValue() == 7602) {
                String statusMsg2 = checkMsgInfo.getStatusMsg();
                if (statusMsg2 == null) {
                    statusMsg2 = "本群已设置进群审批，添加好友入群将给对方发送邀请链接";
                }
                LJFF(statusMsg2, checkMsgInfo.getInvalidMembers());
                return true;
            }
            Integer statusCode4 = checkMsgInfo.getStatusCode();
            if (statusCode4 != null && statusCode4.intValue() == 7511) {
                return false;
            }
            Integer statusCode5 = checkMsgInfo.getStatusCode();
            if (statusCode5 != null && statusCode5.intValue() == 7504) {
                return false;
            }
        }
        return true;
    }
}
