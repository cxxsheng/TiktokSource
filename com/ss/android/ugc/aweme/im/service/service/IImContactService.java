package com.ss.android.ugc.aweme.im.service.service;

import X.C0FPL;
import X.C0MOW;
import X.C1065050diG;
import X.C1082710eAk;
import X.C1820390xMY;
import X.C1836540xmb;
import X.C1837650xoO;
import X.C1847860y4r;
import X.C20610515e8;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.relations.core.CommonListUserChatViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.invite.multiselect.MultiSelectPanelModel$searchCallback$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IImContactService {

    /* loaded from: classes54.dex */
    public interface ILoadCallback {
        void onLoadError(Throwable th);

        void onLoadSuccess(List<IMContact> list);
    }

    List<Long> LIZ();

    List LIZIZ(String str, List list, boolean z);

    boolean LIZJ();

    void LIZLLL(boolean z);

    IMContactAdaptDataLayer LJ();

    void LJFF(int i, IMContact iMContact, Aweme aweme, boolean z, String str, String str2, String str3);

    boolean LJI();

    void LJII(IMUser iMUser);

    CommonListUserChatViewModel LJIIIIZZ(DialogFragment dialogFragment);

    void LJIIIZ(String str, AvatarImageView avatarImageView);

    boolean LJIIJ(char c);

    @Deprecated(message = "这个接口已经不会调用")
    void LJIIJJI(C1065050diG c1065050diG);

    List LJIIL(String str, List list);

    List<IMUser> LJIILIIL(String str);

    int LJIILJJIL(String str);

    void LJIILL(SharePackage sharePackage, Set<IMContact> set);

    void LJIILLIIL(IMUser iMUser);

    void LJIIZILJ(String str, String str2, String str3, boolean z, String str4, Context context, C1820390xMY c1820390xMY);

    boolean LJIJ();

    List LJIJI(List list);

    Set<String> LJIJJ();

    void LJIJJLI(int i, IMContact iMContact, Aweme aweme, boolean z, String str, String str2, HashMap<String, String> map);

    boolean LJIL();

    boolean LJJ();

    void LJJI(DmtTextView dmtTextView, IMContact iMContact, String str);

    List<IMUser> LJJIFFI(List<? extends IMUser> list, String str);

    void LJJII(FragmentManager fragmentManager, String str, Function1<? super Boolean, Unit> function1);

    int LJJIII(String str);

    List<IMUser> LJJIIJZLJL(String str);

    void LJJIIZ(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4, Context context, C0MOW c0mow);

    void LJJIIZI(FragmentManager fragmentManager, String str, Function1<? super Boolean, Unit> function1);

    @Deprecated(message = "禁止新增调用，更新IMUser需要指定更新的字段", replaceWith = @ReplaceWith(expression = "updateIMUserFollowStatus,updateIMUserRemarkName,updateIMUserBlock", imports = {}))
    void LJJIJ(IMUser iMUser);

    String LJJIJIIJI(IMContact iMContact);

    String LJJIJIIJIL(String str);

    List LJJIJIL();

    void LJJIJL(int i, ILoadCallback iLoadCallback);

    void LJJIJLIJ(C1082710eAk c1082710eAk, C1836540xmb c1836540xmb);

    String LJJIL(IMContact iMContact);

    String LJJJ();

    void LJJJI(String str, String str2, C1837650xoO c1837650xoO);

    void LJJJIL(User user);

    boolean LJJJJ(char c);

    void LJJJJI(C0FPL c0fpl);

    boolean LJJJJJ(IMContact iMContact);

    boolean LJJJJJL(String str, String str2);

    List<IMUser> LJJJJL(String str);

    boolean LJJJJLI();

    String LJJJJLL(IMContact iMContact);

    void LJJJJZ();

    void LJJJJZI(String str, String str2, String str3, boolean z, Function1<? super IMUser, Unit> function1);

    String LJJJLIIL(String str, String str2, boolean z);

    void LJJJLL(IMUser iMUser);

    void LJJJZ(C1082710eAk c1082710eAk, ILoadCallback iLoadCallback);

    void LJJL(User user);

    void LJJLI(boolean z);

    C1847860y4r LJJLIIIIJ(MultiSelectPanelModel$searchCallback$1 multiSelectPanelModel$searchCallback$1);

    void LJJLIIIJ(boolean z);

    void LJJLIIIJILLIZJL(String str);

    String LJJLIIIJJI(String str);

    boolean LJJLIIIJJIZ(String str, String str2, String str3, String str4);

    boolean LJJLIIIJL();

    void LJJLIIIJLJLI(C20610515e8 c20610515e8);

    List<IMUser> LJJLIIJ(String str);

    IMUser convert(User user);

    String convertChineseToPinyin(String str);

    String convertChineseToPinyinInitial(String str);

    String convertPinyinToChinese(String str, String str2, String str3, String str4);

    IMUser getUser(String str, String str2, String str3, boolean z);

    boolean isDialogCoverInF2fPage(Fragment fragment);

    void loadRecentContact(ILoadCallback iLoadCallback);

    void onBlockUserSuccessEvent();

    List<IMUser> searchFollowIMUser(List<? extends IMUser> list, String str, boolean z);
}
