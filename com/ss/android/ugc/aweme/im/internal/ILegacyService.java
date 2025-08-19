package com.ss.android.ugc.aweme.im.internal;

import X.C0FPO;
import X.C1082790eAs;
import X.C559780Lqf;
import X.InterfaceC1844140xyr;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.action.ShareChainAction;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.PickerTitleTagRender;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.MangoTopEntrance;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public interface ILegacyService {
    boolean LIZ();

    ActiveStatusViewHolderHolder LIZIZ(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Fragment fragment);

    boolean LIZJ();

    boolean LJ();

    void LJI(String str);

    boolean LJII(SharePackage sharePackage, IMContact iMContact);

    Observable LJIIIIZZ(List list, List list2);

    void LJIIIZ(int i, FragmentActivity fragmentActivity, Intent intent);

    void LJIIJ(SessionInfo sessionInfo, InterfaceC1844140xyr interfaceC1844140xyr);

    void LJIIJJI(String str);

    PickerTitleTagRender LJIIL(String str, boolean z);

    void LJIILIIL(FragmentActivity fragmentActivity, Message message);

    void LJIILJJIL(FragmentActivity fragmentActivity, Object obj);

    void LJIILL(Context context, SharePackage sharePackage, Map<String, String> map, ShowType showType, boolean z, Function1<? super Boolean, Unit> function1);

    void LJIILLIIL(FragmentActivity fragmentActivity, Conversation conversation, int i, int i2, Intent intent);

    void LJIIZILJ(String str, RelationFilterParams relationFilterParams, C0FPO c0fpo, int i);

    void LJIJ(FragmentActivity fragmentActivity, Conversation conversation, String str);

    String LJIJI(Context context, IMContact iMContact, String str, String str2);

    List<C1082790eAs> LJIJJ();

    boolean LJIJJLI(IMUser iMUser);

    C559780Lqf LJIL();

    void LJJ(Context context, String str, Map<String, String> map);

    void LJJI(FragmentManager fragmentManager, Conversation conversation, boolean z, String str);

    void LJJIFFI(String str);

    void LJJII(SharePackage sharePackage, String str, List list);

    void LJJIII(FragmentActivity fragmentActivity, String str);

    void LJJIIJ();

    void LJJIIJZLJL(SharePackage sharePackage, IMContact iMContact, boolean z, boolean z2, String str, String str2);

    void LJJIIZ(Context context, String str);

    void LJJIIZI(Activity activity, IMUser iMUser, boolean z, boolean z2, boolean z3, boolean z4);

    void LJJIJ(String str);

    void LJJIJIIJI(Context context, long j, SharePackage sharePackage, ShowType showType, boolean z, boolean z2, EnterRelationParams.GroupTypeFilter groupTypeFilter, String str, String str2);

    void LJJIJIIJIL();

    MangoTopEntrance LJJIJIL(String str, String str2, String str3);

    void LJJIJL(Activity activity, String str, String str2, long j, String str3, SkyEyeContentConfig skyEyeContentConfig, String str4);

    void LJJIJLIJ(Context context);

    void LJJIL(Context context, String str, String str2, boolean z);

    void LJJIZ(Dialog dialog, int i, SharePackage sharePackage);

    void LJJJ();

    long LJJJI(Conversation conversation);

    void LJJJIL(Activity activity);

    void LJJJJ(Conversation conversation);

    void LJJJJI(List<? extends IMContact> list);

    void LJJJJIZL(Activity activity, String str, String str2, ImSecurityInterventionConfig imSecurityInterventionConfig, ImSecuritySkyEyeConversationSettingsConfig imSecuritySkyEyeConversationSettingsConfig, String str3, long j, boolean z, String str4, String str5);

    void LJJJJJ();

    boolean LJJJJJL(List list, String str, SharePackage sharePackage, RefContent refContent, String str2, IImShareCallback iImShareCallback, ITipParams iTipParams);

    boolean LJJJJL(Message message);

    void LJJJJLI(Activity activity, String str);

    String LJJJJLL(Conversation conversation);

    ShareChainAction LJJJJZ(ActionChain actionChain, Context context, ShareParams shareParams, Long l);

    void LJJJJZI(Context context, String str, String str2);

    IUserActiveViewModel getUserViewModel(Fragment fragment, UserActiveFetchScene userActiveFetchScene);

    void startRelationSelectActivity(Context context, EnterRelationParams enterRelationParams);
}
