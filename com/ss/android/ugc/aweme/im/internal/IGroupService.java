package com.ss.android.ugc.aweme.im.internal;

import X.C1836160xlz;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bd.im.model.share.MobParams;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.group.ImShareGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes29.dex */
public interface IGroupService {
    void LJI(String str, String str2);

    int LJII(Set<IMContact> set);

    void LJIIIZ(CreateGroupParams createGroupParams);

    void LJIIJ(Context context, String str, String str2, int i, String str3);

    boolean LJIIJJI();

    GroupInviteAiPanelDialog LJIIL(FragmentActivity fragmentActivity, String str, String str2, String str3);

    PublicGroupPageDataSource LJIILIIL();

    void LJIILJJIL(SystemContent systemContent, String str);

    void LJIILL(String str, boolean z, String str2, String str3, String str4, String str5, Map map);

    SelfFansGroupResponse LJIILLIIL(Long l, Integer num);

    void LJIIZILJ(Conversation conversation);

    Conversation LJIJ(String str);

    void LJIJI(Conversation conversation);

    void LJIJJ(Context context, String str);

    void LJIJJLI(Conversation conversation);

    int LJIL();

    ImShareGroupDialog LJJ(FragmentActivity fragmentActivity, String str, MobParams mobParams);

    void LJJI(Activity activity, String str, String str2, boolean z, int i, StartIMSingleCallParams.ApplyEffectParams applyEffectParams, XrMobParams xrMobParams);

    void LJJIFFI(Conversation conversation);

    UrlModel LJJII(Conversation conversation);

    void LJJIII(RecyclerView.ViewHolder viewHolder);

    String LJJIIJ(Conversation conversation);

    List<C1836160xlz> LJJIIJZLJL();

    List LJJIIZ(String str, List list);

    void LJJIIZI(CheckMsgInfo checkMsgInfo, FragmentActivity fragmentActivity, String str);

    void LJJIJ(Conversation conversation);

    void LJJIJIIJI(Conversation conversation);

    boolean LJJIJIIJIL(IMContact iMContact);

    void LJJIJIL(Activity activity, String str, String str2);
}
