package com.ss.android.ugc.aweme.comment.services;

import X.AbstractC1054030dQU;
import X.AbstractC1055390dSg;
import X.C0VXN;
import X.C1039520d35;
import X.C1039570d3A;
import X.C1041250d5s;
import X.C1041850d6q;
import X.C1042350d7e;
import X.C1048080dGt;
import X.C1049210dIi;
import X.C1049360dIx;
import X.C1050350dKY;
import X.C1050970dLY;
import X.C1051840dMx;
import X.C1051940dN7;
import X.C1052420dNt;
import X.C1052450dNw;
import X.C1052850dOa;
import X.C1053260dPF;
import X.C1054130dQe;
import X.C1054690dRY;
import X.C1054700dRZ;
import X.C1055180dSL;
import X.C1055880dTT;
import X.C1059430dZC;
import X.C19448710wE;
import X.C1973907hW;
import X.C644350P9a;
import X.C846530X2q;
import X.InterfaceC1049870dJm;
import X.InterfaceC1050410dKe;
import X.InterfaceC1050680dL5;
import X.InterfaceC1050870dLO;
import X.InterfaceC1051350dMA;
import X.InterfaceC1052380dNp;
import X.InterfaceC1052390dNq;
import X.InterfaceC1052400dNr;
import X.InterfaceC1052670dOI;
import X.InterfaceC1053030dOs;
import X.InterfaceC1054920dRv;
import X.InterfaceC1056080dTn;
import X.InterfaceC1059050dYa;
import X.InterfaceC829830WaA;
import X.ViewOnClickListenerC1042180d7N;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentPreloadInstanceTask;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotComponent;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.ContentModelTAG;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.CustomCameraView;
import com.ss.android.ugc.aweme.comment.launcher.WatermarkPreloadRequest;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionPanelParam;
import com.ss.android.ugc.aweme.comment.model.CommentRequstModel;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentVerifyResponse;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.model.ReportCommentParam;
import com.ss.android.ugc.aweme.comment.model.ScreenShootCommentMobParam;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.FriendRoomCommentMobParams;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedManager;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.header.CommentDefaultHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemPresenter;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkSwitchComponent;
import com.ss.android.ugc.aweme.comment.util.CommentHighlightTool;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.ugc.aweme.CommonAnchorStruct;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* loaded from: classes18.dex */
public interface CommentService {
    public static final C1973907hW LIZ = C1973907hW.LIZ;

    public static final class DefaultImpls {
    }

    C846530X2q LIZ();

    List<Behavior> LIZIZ();

    void LIZJ(Observer<C0VXN> observer);

    int LIZLLL(boolean z);

    boolean LJ(Aweme aweme);

    void LJFF(String str);

    int LJI(FragmentActivity fragmentActivity, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    void LJII(FragmentActivity fragmentActivity, Comment comment, Aweme aweme, String str);

    CommentInputFragment LJIIIIZZ(View view, FragmentManager fragmentManager, String str, String str2, InterfaceC1054920dRv interfaceC1054920dRv, InterfaceC1052670dOI interfaceC1052670dOI);

    CommentStruct LJIIIZ(Aweme aweme, String str);

    void LJIIJ(C1041850d6q c1041850d6q, InterfaceC1051350dMA interfaceC1051350dMA);

    void LJIIJJI(Context context);

    void LJIIL(FragmentActivity fragmentActivity, Comment comment, InterfaceC1052380dNp interfaceC1052380dNp, C1050970dLY c1050970dLY);

    int LJIILIIL(FragmentActivity fragmentActivity, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    @Deprecated(message = "请使用[BravoComment.createCommentController().showCommentPanel]拉起评论面板")
    InterfaceC1056080dTn LJIILJJIL(Activity activity, VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot);

    void LJIILL(MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, CommentColorMode commentColorMode, int i);

    int LJIILLIIL(Context context);

    boolean LJIIZILJ(Context context, Exception exc, int i, boolean z);

    boolean LJIJ(CommonAnchorStruct commonAnchorStruct);

    void LJIJI(FragmentActivity fragmentActivity, Exception exc, boolean z);

    CommentListFragment LJIJJ(VideoCommentPageParam videoCommentPageParam, Aweme aweme, boolean z);

    boolean LJIJJLI(Context context);

    CommentDefaultHeaderViewDependency LJIL(Activity activity, Comment comment, CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam);

    String LJJ(Comment comment, int i, TextView textView, String str, int i2, float f, float f2);

    void LJJI(EventMapBuilder eventMapBuilder, InterfaceC1051350dMA interfaceC1051350dMA, SupportedCmtTrackChainEvents supportedCmtTrackChainEvents);

    C19448710wE LJJIFFI(User user, View view, Context context, String str, String str2, boolean z, Function1 function1);

    boolean LJJII(FragmentActivity fragmentActivity);

    AbstractC1054030dQU LJJIII(FragmentActivity fragmentActivity);

    CommentEmbedManager LJJIIJ(C1051840dMx c1051840dMx);

    void LJJIIJZLJL(Fragment fragment, String str, String str2, FriendRoomCommentMobParams friendRoomCommentMobParams, C1054130dQe c1054130dQe);

    void LJJIIZ(Context context, CommentResponse commentResponse);

    void LJJIIZI(String str);

    boolean LJJIJ(User user);

    void LJJIJIIJI(Activity activity, C1048080dGt c1048080dGt);

    void LJJIJIIJIL(FragmentActivity fragmentActivity, CommentPublishParameters commentPublishParameters, boolean z, InterfaceC1050410dKe interfaceC1050410dKe);

    boolean LJJIJIL(FragmentActivity fragmentActivity);

    List<String> LJJIJL();

    void LJJIJLIJ(Activity activity, String str);

    List<TextExtraStruct> LJJIL(Comment comment);

    void LJJIZ(int i, String str, String str2, String str3, String str4);

    boolean LJJJ(Context context);

    boolean LJJJI(Activity activity, Aweme aweme, String str);

    void LJJJIL(Aweme aweme);

    @Deprecated(message = "请使用[BravoComment.createCommentController().showCommentPanel]拉起评论面板")
    InterfaceC1056080dTn LJJJJ(Activity activity, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    CommentHighlightTool LJJJJI(Context context);

    void LJJJJIZL(LifecycleOwner lifecycleOwner, Observer<CommentListState> observer);

    boolean LJJJJJ(Context context, String str);

    boolean LJJJJJL(Context context);

    CharSequence LJJJJL(Context context, CharSequence charSequence, int i);

    String LJJJJLI(CommentStruct commentStruct, boolean z);

    void LJJJJLL(FragmentActivity fragmentActivity, Fragment fragment, Comment comment, Aweme aweme, String str, int i);

    @Deprecated(message = "请使用mobCancelDigg(params: CancelDiggMobParams)")
    void LJJJJZ(String str, CommentRoot<?> commentRoot, Comment comment, HashMap<String, Object> map);

    void LJJJJZI(Observer<CommentListState> observer);

    void LJJJLIIL(String str, String str2, String str3, String str4);

    void LJJJLL(FragmentActivity fragmentActivity, boolean z, C1050350dKY c1050350dKY, InterfaceC1052390dNq interfaceC1052390dNq);

    Task<CommentItemList> LJJJLZIJ(C1049360dIx c1049360dIx, InterfaceC1049870dJm interfaceC1049870dJm);

    void LJJJZ(CommentStruct commentStruct, String str, String str2);

    List<TextExtraStruct> LJJL(Comment comment);

    void LJJLI(Context context, CommentProtectionPanelParam commentProtectionPanelParam, InterfaceC1052400dNr interfaceC1052400dNr);

    boolean LJJLIIIIJ(Context context);

    void LJJLIIIJ(FragmentActivity fragmentActivity);

    void LJJLIIIJILLIZJL();

    boolean LJJLIIIJJI(boolean z);

    void LJJLIIIJJIZ(Activity activity, Aweme aweme);

    void LJJLIIIJL(CommentRequstModel commentRequstModel, Function4<? super Boolean, ? super List<? extends Comment>, ? super Boolean, ? super Long, Unit> function4);

    C1042350d7e LJJLIIIJLJLI(ViewGroup viewGroup, C644350P9a c644350P9a);

    void LJJLIIIJLLLLLLLZ();

    C1039520d35 LJJLIIJ(ViewGroup viewGroup, C1039570d3A c1039570d3A, C644350P9a c644350P9a);

    int LJJLIL(Context context);

    boolean LJJLJ(Context context);

    void LJJLJLI(PublishMobParam publishMobParam);

    void LJJLL(Context context);

    boolean LJJZ(FragmentActivity fragmentActivity);

    Collection<Integer> LJJZZI();

    void LJJZZIII(String str, Aweme aweme, String str2, String str3, CommentMobParameters commentMobParameters);

    Pair<Integer, Integer> LJL();

    boolean LJLI(Aweme aweme, User user);

    void LJLIIIL(VideoCommentPageParam videoCommentPageParam, Aweme aweme);

    boolean LJLIIL(Activity activity, String str);

    void LJLIL(Context context, CommentVideoModel commentVideoModel, String str, Aweme aweme, int i, Comment comment);

    void LJLILLLLZI(Comment comment, String str);

    void LJLJI(FragmentActivity fragmentActivity, Comment comment);

    MentionHintHelper LJLJJI(DmtEditText dmtEditText);

    CommentWatermarkSwitchComponent LJLJJL();

    Observable<CommentVerifyResponse> LJLJJLL(String str);

    void LJLJL(C1053260dPF c1053260dPF, Function2<? super String, ? super CommentPublishParameters, Unit> function2);

    QUIModule LJLJLJ();

    Task<CommentItemList> LJLJLLL(C1049360dIx c1049360dIx);

    C1055180dSL LJLL(FragmentActivity fragmentActivity, ContentModelTAG contentModelTAG);

    CommentInputFragment LJLLI(View view, FragmentManager fragmentManager, String str, String str2, InterfaceC1054920dRv interfaceC1054920dRv, InterfaceC1052670dOI interfaceC1052670dOI, boolean z, String str3);

    boolean LJLLILLLL(Context context, String str, String str2);

    void LJLLJ();

    CommentListPageFragment LJLLL(FragmentActivity fragmentActivity);

    void LJLLLL(C0VXN c0vxn);

    boolean LJLLLLLL(Integer num);

    ArrayList LJLZ(Comment comment);

    void LJZ(Comment comment, Aweme aweme, String str, String str2);

    boolean LJZI(Context context);

    void LJZL(FragmentActivity fragmentActivity, Comment comment, boolean z);

    C1052450dNw LL();

    void LLD(String str, Map map);

    void LLF(CommentPermissionParam commentPermissionParam);

    CommentLongPressItemPresenter LLFF();

    void LLFFF(FragmentActivity fragmentActivity, Fragment fragment, Comment comment, CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, int i);

    void LLFII(TextView textView, CommentColorMode commentColorMode);

    void LLFZ(C1054700dRZ c1054700dRZ);

    void LLI(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, Observer<Integer> observer);

    void LLIFFJFJJ(Fragment fragment, Aweme aweme, FeedPlayerContext feedPlayerContext);

    boolean LLII(Aweme aweme);

    boolean LLIIII(FragmentActivity fragmentActivity);

    C1049210dIi LLIIIILZ(Function2 function2);

    boolean LLIIIJ(FragmentActivity fragmentActivity);

    InterfaceC1056080dTn LLIIIL(Activity activity, Comment comment, CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam);

    boolean LLIIIZ(Context context);

    CommentScreenshotComponent LLIIJI();

    CustomCameraView LLIIJLIL(Activity activity, String str, String str2, Boolean bool, boolean z);

    List<TextExtraStruct> LLIIL(CommentStruct commentStruct);

    void LLIILII();

    @Deprecated(message = "请使用earlyRequest(activity: Activity?, param: EarlyRequestParam)")
    void LLIILZL(Activity activity, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    BravoInputConfig LLIIZ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    CommentColorMode LLIL(FragmentActivity fragmentActivity);

    boolean LLILII();

    void LLILIL(C1054690dRY c1054690dRY);

    boolean LLILL(Aweme aweme);

    void LLILLIZIL(FragmentActivity fragmentActivity);

    void LLILLJJLI(VideoCommentPageParam videoCommentPageParam, Aweme aweme);

    ViewOnClickListenerC1042180d7N LLILLL(ViewGroup viewGroup, String str, C644350P9a c644350P9a);

    @Deprecated(message = "请使用mobCancelDigg(params: CancelDiggMobParams)")
    void LLILZ(String str, Aweme aweme, Comment comment, String str2, HashMap<String, Object> map);

    CommentPreloadInstanceTask LLILZIL();

    void LLILZLL();

    void LLIZ(FragmentActivity fragmentActivity, boolean z, C1050350dKY c1050350dKY, InterfaceC1050870dLO interfaceC1050870dLO);

    void LLIZLLLIL(Activity activity, ReportCommentParam reportCommentParam);

    void LLJ();

    void LLJI(String str, Aweme aweme, VideoCommentPageParam videoCommentPageParam, InterfaceC1059050dYa interfaceC1059050dYa);

    String LLJIJIL(Aweme aweme);

    ViewGroup LLJILJIL(Fragment fragment);

    String LLJILJILJ(Comment comment, String str);

    boolean LLJILLL(FragmentActivity fragmentActivity);

    List<TextExtraStruct> LLJJ(CommentStruct commentStruct, Function0<Unit> function0);

    void LLJJI(FragmentActivity fragmentActivity);

    C1059430dZC LLJJIII(Activity activity, Aweme aweme, String str, CommentListScene commentListScene);

    void LLJJIJI(String str);

    CommentListPageFragment LLJJIJIIJIL(Activity activity, Aweme aweme, String str);

    void LLJJIJIL(FragmentActivity fragmentActivity, AudioCommentPlayStateModel audioCommentPlayStateModel);

    String LLJJJ(CommentStruct commentStruct);

    C1051940dN7 LLJJJIL();

    boolean LLJJJJ();

    void LLJJJJJIL(FragmentActivity fragmentActivity);

    void LLJJJJLIIL(FragmentActivity fragmentActivity);

    void LLJJL();

    void LLJJLIIIJLLLLLLLZ(Map<String, String> map);

    C1041250d5s LLJL();

    C1052850dOa LLJLIL();

    List<String> LLJLILLLLZIIL();

    int LLJLL();

    CommentInputManager LLJLLIL(Fragment fragment, AbstractC1055390dSg abstractC1055390dSg, CommentPublishScene commentPublishScene, FragmentActivity fragmentActivity);

    void LLJLLL();

    boolean LLJZ(Context context);

    void LLJZIJLIL(CommentActionParams commentActionParams, InterfaceC1050680dL5 interfaceC1050680dL5);

    Pair<Integer, Integer> LLL(FragmentActivity fragmentActivity, String str, String str2);

    String LLLF(Comment comment, Paint paint, int i);

    void LLLFF(FragmentActivity fragmentActivity, Observer observer);

    void LLLFFI();

    void LLLFZ(Function1 function1, String str, Integer num);

    ViewGroup LLLI(FragmentActivity fragmentActivity);

    void LLLII(Comment comment);

    void LLLIIII(Context context, ScreenShootCommentMobParam screenShootCommentMobParam);

    C1055880dTT LLLIIIIL(Context context);

    List LLLIIIL(Context context, MentionTextView mentionTextView, CommentStruct commentStruct, Aweme aweme);

    void LLLIIL();

    InterfaceC1053030dOs LLLIILIL();

    void LLLIL(Comment comment, Aweme aweme, String str, String str2);

    UrlModel LLLILZ(UrlModel urlModel, Aweme aweme);

    <T extends InterfaceC829830WaA> T LLLILZJ(Class<T> cls, LifecycleOwner lifecycleOwner);

    CommentDiggPresenter LLLILZLLLI();

    void LLLIZZ(FragmentActivity fragmentActivity, CommentColorMode commentColorMode);

    WatermarkPreloadRequest LLLJ();

    QUIModule LLLJIL();

    NotLoginParam LLLJL(Aweme aweme);

    C1052420dNt getExperimentService();

    String getFontScale();

    void onLive520RoomDetach();
}
