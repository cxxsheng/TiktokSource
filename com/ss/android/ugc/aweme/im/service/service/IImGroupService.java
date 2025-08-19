package com.ss.android.ugc.aweme.im.service.service;

import X.AbstractC1859050yMu;
import X.C1750440vXj;
import X.C18BA;
import X.C18BB;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.MobParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment;
import com.ss.android.ugc.aweme.im.service.CreateGroupPanelParams;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IImGroupService {
    void LIZ(C1750440vXj c1750440vXj);

    String LIZJ(String str);

    void LIZLLL(long j, String str, Function1 function1);

    void LJ(Context context, String str, Function1<? super Boolean, Unit> function1);

    void LJI(String str, String str2);

    int LJII(Set<IMContact> set);

    void LJIIIIZZ(AddGroupMemberParams addGroupMemberParams);

    void LJIIIZ(CreateGroupParams createGroupParams);

    void LJIIJJI(Bundle bundle, String str);

    Pair<Long, String> LJIIL(SessionInteract sessionInteract);

    void LJIILJJIL();

    boolean LJIILL(String str);

    void LJIILLIIL(Function1 function1);

    void LJIIZILJ(String str, String str2, String str3);

    String LJIJJ(String str);

    IMMember LJJ(long j, String str);

    void LJJIII();

    int LJJIIZ(String str);

    void LJJIIZI(String str);

    void LJJIJIIJIL(Context context, String str, int i, Map<String, String> map, Map<String, String> map2, String str2, String str3, Function1<? super Boolean, Unit> function1);

    GroupManagerContainerFragment LJJIJIL(String str, String str2, C18BA c18ba, C18BB c18bb);

    Pair<Long, String> LJJIJLIJ(AbstractC1859050yMu abstractC1859050yMu);

    void LJJJIL(Context context, String str, boolean z, float f, boolean z2);

    void LJJJJIZL(SimpleDraweeView simpleDraweeView, IMContact iMContact);

    void LJJJJJ(int i, Context context, MobParams mobParams, String str);

    void LJJJJJL(int i, String str, List list, boolean z);

    void LJJJJL(Context context, int i, String str, Map<String, String> map, Bundle bundle, Consumer<Boolean> consumer);

    boolean LJJJJLI(String str);

    void openCreateGroupPanel(CreateGroupPanelParams createGroupPanelParams);
}
