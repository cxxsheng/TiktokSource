package com.ss.android.ugc.gamora.editor.redpacket;

import X.C1385480m35;
import X.C1385500m37;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C693740R2z;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditRedPacketViewModel extends JediViewModel<EditRedPacketState> implements EditRedPacketApi {
    public String a;
    public String b;
    public String c;
    public RedPacketInfo d;
    public final MutableLiveData<String> e;
    public final C1385500m37 f;
    public final MutableLiveData g;

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void Rp() {
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final boolean pi() {
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final MutableLiveData M8() {
        return this.g;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditRedPacketState(null, new C693740R2z());
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void ua() {
        setStateImmediate(AFLambdaS387S0000000_29.get$arr$(427));
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void ze() {
        setStateImmediate(AFLambdaS387S0000000_29.get$arr$(426));
    }

    public EditRedPacketViewModel() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        this.f = new C1385500m37();
        this.g = mutableLiveData;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void Rg() {
        C1385500m37 c1385500m37 = this.f;
        String uid = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        c1385500m37.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        c1385500m37.LIZ.storeString("lottie_shown_uid", uid);
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final Map<String, String> Pg() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.a;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationId");
            str = null;
        }
        linkedHashMap.put("creation_id", str);
        linkedHashMap.put("enter_from", "video_edit_page");
        String str3 = this.b;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shootWay");
            str3 = null;
        }
        linkedHashMap.put("shoot_way", str3);
        String str4 = this.c;
        if (str4 != null) {
            str2 = str4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("shootEnterFrom");
        }
        linkedHashMap.put("shoot_enter_from", str2);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final boolean ba() {
        C1385500m37 c1385500m37 = this.f;
        String uid = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        c1385500m37.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        return !Intrinsics.areEqual(uid, c1385500m37.LIZ.getString("lottie_shown_uid", ""));
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void Xz(EditRedPacketViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void P81(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.e.setValue(text);
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void h8(C1385480m35 bean) {
        boolean showRedPacketComponentSwitch;
        String businessType;
        String str;
        Intrinsics.checkNotNullParameter(bean, "bean");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveRedPacketBean ");
        sb.append(bean);
        C1G59.LJIILJJIL(c1776250wDM, "redpacket", StringBuilderCache.release(sb));
        String mgAppId = null;
        RedPacketInfo redPacketInfo = new RedPacketInfo(false, null, null, null, null, null, null, null, null, false, null, false, null);
        RedPacketInfo redPacketInfo2 = this.d;
        boolean z = false;
        if (redPacketInfo2 != null) {
            showRedPacketComponentSwitch = redPacketInfo2.getShowRedPacketComponentSwitch();
        } else {
            showRedPacketComponentSwitch = false;
        }
        redPacketInfo.setShowRedPacketComponentSwitch(showRedPacketComponentSwitch);
        RedPacketInfo redPacketInfo3 = this.d;
        String str2 = null;
        if (redPacketInfo3 != null) {
            businessType = redPacketInfo3.getBusinessType();
        } else {
            businessType = null;
        }
        redPacketInfo.setBusinessType(businessType);
        RedPacketInfo redPacketInfo4 = this.d;
        if (redPacketInfo4 != null) {
            mgAppId = redPacketInfo4.getMgAppId();
        }
        redPacketInfo.setMgAppId(mgAppId);
        redPacketInfo.setRpType(2);
        redPacketInfo.setRedPacketId(bean.LIZIZ);
        String str3 = bean.LIZJ;
        if (str3 != null && str3.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            String str4 = this.a;
            if (str4 != null) {
                str2 = str4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("creationId");
            }
            sb2.append(str2);
            sb2.append('_');
            sb2.append(System.currentTimeMillis());
            redPacketInfo.setRedPacketOrderId(StringBuilderCache.release(sb2));
        } else {
            redPacketInfo.setRedPacketOrderId(bean.LIZ);
        }
        redPacketInfo.setRedPacketNum(bean.LIZLLL);
        redPacketInfo.setCouponId(bean.LIZJ);
        redPacketInfo.setBizExtra(bean.LJ);
        String str5 = bean.LIZJ;
        if ((str5 == null || str5.length() == 0) && (str = bean.LIZIZ) != null && str.length() != 0) {
            z = true;
        }
        redPacketInfo.setRedPacketHasPaid(z);
        setStateImmediate(new ALambdaS913S0100000_29(redPacketInfo, 1159));
    }
}
