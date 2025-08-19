package com.ss.android.ugc.aweme.im.internal;

import X.AbstractC1714740uc9;
import X.C0MYS;
import X.C1711820uXR;
import X.C1711890uXY;
import X.C1712080uXr;
import X.C1724620us5;
import X.C1728300uy1;
import X.C1730100v0v;
import X.C1731270v2o;
import X.C1732450v4i;
import X.C1733220v5x;
import X.C1736860vBp;
import X.C1744020vNN;
import X.C1835810xlQ;
import X.C1848030y58;
import X.C1860760yPf;
import X.C503370Jhs;
import X.C575270MaY;
import X.C579450MhI;
import X.InterfaceC1722550uok;
import X.InterfaceC1736890vBs;
import X.InterfaceC1736910vBu;
import X.InterfaceC1754870ves;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.bd.im.model.IIMContact;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.chat.EnterChatAction;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishModel;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public interface IChatRoomService {
    void LIZ(IMContact iMContact, String str, Aweme aweme, IImShareCallback iImShareCallback, Map<String, String> map, boolean z, int i, int i2, Bundle bundle, ITipParams iTipParams, List<String> list);

    C1731270v2o LIZIZ(String str, String str2);

    void LIZLLL(Context context, Function1<? super Boolean, Unit> function1);

    BehaviorSubject LJ(String str);

    C1711890uXY LJFF(String str);

    Observable<String> LJI(String str);

    C1711820uXR LJII(String str);

    boolean LJIIIIZZ(Activity activity);

    void LJIIIZ(ImEditOutData imEditOutData);

    boolean LJIIJ(Message message);

    String LJIIJJI(Message message);

    int LJIIL();

    boolean LJIILIIL();

    InterfaceC1722550uok LJIILJJIL(Context context);

    int LJIILL(C1733220v5x c1733220v5x);

    String LJIILLIIL(int i, BaseContent baseContent, Map<String, String> map);

    void LJIIZILJ(int i, List<String> list);

    BaseContent LJIJ(Message message);

    <T extends ViewModel> T LJIJI(FragmentActivity fragmentActivity, Class<T> cls);

    void LJIJJ();

    void LJIJJLI(OPERATION_TYPE operation_type, Message message, String str, String str2, Map map);

    void LJIL(Context context, String str, HashMap<String, String> map);

    String LJJ();

    void LJJI(Context context, String str, String str2, Integer num, FragmentManager fragmentManager);

    void LJJIFFI(FragmentActivity fragmentActivity, IIMContact iIMContact, C1848030y58 c1848030y58, IImShareCallback iImShareCallback);

    void LJJII(ResourceConfig resourceConfig);

    void LJJIII(String str);

    void LJJIIJ(String str);

    void LJJIIJZLJL(Context context);

    AudioContent LJJIIZ(Message message);

    void LJJIIZI(String str, UpdateConversationInfo updateConversationInfo, long j);

    C1736860vBp LJJIJ();

    File LJJIJIIJI();

    void LJJIJIIJIL(String str, StoryVideoContent storyVideoContent, C1724620us5 c1724620us5, Map<String, String> map);

    void LJJIJIL();

    void LJJIJL(Context context, String str, HashMap<String, String> map);

    void LJJIJLIJ(String str, FileContent fileContent, C1724620us5 c1724620us5);

    void LJJIL();

    SessionInfo LJJIZ(Activity activity, boolean z, boolean z2);

    int LJJJ();

    boolean LJJJI();

    Fragment LJJJIL(Activity activity, boolean z, boolean z2);

    void LJJJJ(FragmentActivity fragmentActivity);

    boolean LJJJJI(Message message);

    View LJJJJIZL(int i, Context context);

    Fragment LJJJJJ(Activity activity);

    void LJJJJJL(View view, Message message, String str, boolean z, AbstractC1714740uc9 abstractC1714740uc9, SessionInfo sessionInfo, List list, Bundle bundle, boolean z2, C1732450v4i c1732450v4i);

    void LJJJJL(int i, List<String> list, List<String> list2);

    Map<String, String> LJJJJLI();

    IBusinessData LJJJJLL(String str, C1730100v0v c1730100v0v);

    void LJJJJZ();

    void LJJJJZI(AutoEmojiIntervene autoEmojiIntervene, AutoEmojiIntervene autoEmojiIntervene2);

    ExchangeMediaContent LJJJLIIL(Intent intent);

    boolean LJJJLL();

    <T extends ViewModel> T LJJJLZIJ(FragmentActivity fragmentActivity, Class<T> cls);

    int LJJJZ(Object obj);

    void LJJL(String str, VideoParam videoParam, StoryVideoContent storyVideoContent, long j, ImageUploadLogParams imageUploadLogParams);

    void LJJLI(Context context, SessionInfo sessionInfo);

    C1712080uXr LJJLIIIIJ(Message message);

    void LJJLIIIJ(String str, String str2, HashMap<String, String> map);

    SharePackage LJJLIIIJILLIZJL(Intent intent);

    void LJJLIIIJJI(Context context, EnterChatParamsV2 enterChatParamsV2, Function1<? super C1835810xlQ, Unit> function1);

    C575270MaY LJJLIIIJJIZ(Context context, Message message, BaseContent baseContent);

    int LJJLIIIJL();

    void LJJLIIIJLJLI(TextView textView, String str, List<? extends SystemContent.Key> list, Function1<? super SystemContent.Key, Unit> function1);

    void LJJLIIIJLLLLLLLZ();

    void LJJLIIJ(String str, StoryPictureContent storyPictureContent, C1724620us5 c1724620us5, HashMap<String, String> map, SharePackage sharePackage, InterfaceC1736910vBu interfaceC1736910vBu);

    void LJJLIL(String str, List list, boolean z, long j, MsgRefInfoWrapper msgRefInfoWrapper, Map map);

    void LJJLJ(String str, C579450MhI c579450MhI);

    void LJJLJLI(Context context, boolean z);

    boolean LJJLL(Fragment fragment);

    JSONObject LJJZ();

    void LJJZZI();

    boolean LJJZZIII(Context context);

    InterfaceC1754870ves LJL(Context context);

    EnterChatAction LJLI(Context context, ActionChain actionChain, ChatEnterParams chatEnterParams, Long l);

    boolean LJLIIIL(Message message);

    IBusinessData LJLIIL(IMUser iMUser, String str);

    BaseContent LJLIL(Message message, boolean z);

    void LJLILLLLZI(String str);

    boolean LJLJI(Fragment fragment);

    JSONObject LJLJJI();

    boolean LJLJJL(Activity activity, boolean z, boolean z2);

    void LJLJJLL(C1860760yPf c1860760yPf);

    void LJLJL();

    void LJLJLJ(int i, String str);

    void LJLJLLL(String str, ShareLocationContent shareLocationContent, String str2);

    boolean LJLL(Message message);

    void LJLLI(Context context, IMUser iMUser, String str);

    void LJLLILLLL(String str, Intent intent, String str2, String str3, MsgRefInfoWrapper msgRefInfoWrapper, Map<String, String> map, Map<String, String> map2);

    boolean LJLLJ();

    void LJLLL();

    void LJLLLL();

    String LJLLLLLL(BaseContent baseContent);

    AbstractC1714740uc9 LJLZ(int i, String str);

    String LJZ(String str);

    Fragment LJZI(FragmentManager fragmentManager);

    boolean LJZL(Activity activity);

    void LL(Activity activity);

    C503370Jhs LLD();

    String LLF(String str);

    String LLFF(Conversation conversation);

    void LLFFF(Context context, Message message, String str, SingleSessionInfo singleSessionInfo, List list, C1732450v4i c1732450v4i);

    Class<?> LLFII();

    boolean LLFZ(Context context);

    void LLI(DuxTextView duxTextView, String str, List list);

    boolean LLIFFJFJJ(Fragment fragment);

    void LLII(String str, StoryVideoContent storyVideoContent, long j, MsgRefInfoWrapper msgRefInfoWrapper, ImageUploadLogParams imageUploadLogParams, VideoParam videoParam, Map map);

    void LLIIII(String str, List list, long j, C1728300uy1 c1728300uy1);

    void LLIIIILZ(String str, VideoParam videoParam, ImageUploadLogParams imageUploadLogParams, C1728300uy1 c1728300uy1);

    AIPublishModel LLIIIJ(String str);

    void LLIIIL(BaseContent baseContent, C1744020vNN c1744020vNN);

    SystemContent LLIIIZ(Message message, boolean z);

    void LLIIJI();

    void LLIIJLIL(FragmentManager fragmentManager, String str, Function1<? super Boolean, Unit> function1);

    AwemePreloadHandler LLIIL();

    void LLIILII(Message message, ExchangeAnswerContent exchangeAnswerContent);

    boolean LLIILZL(Activity activity, boolean z);

    C0MYS LLIIZ(boolean z);

    boolean LLIL(UpdateConversationInfo updateConversationInfo, String str);

    void LLILII(Context context, String str);

    void LLILIL();

    void LLILL(Context context, IMUser iMUser);

    boolean LLILLIZIL(Integer num);

    void LLILLJJLI(String str, List list, long j);

    void LLILLL(ChatEarlyPreloadParam chatEarlyPreloadParam);

    InterfaceC1754870ves LLILZ(FragmentManager fragmentManager);

    void LLILZIL();

    void LLILZLL();

    void LLIZ(Context context);

    void LLIZLLLIL();

    void LLJ(Context context, String str, String str2);

    UrlModel LLJI(UrlModel urlModel, Message message);

    void LLJIJIL(Context context);

    void LLJILJIL(List<? extends Conversation> list);

    boolean LLJILJILJ(Fragment fragment);

    boolean enableTop(Message message);

    void fetchConfig();

    void isContentClassMatch(Message message, Object obj);

    void requestImageAiText(String str, InterfaceC1736890vBs interfaceC1736890vBs);
}
