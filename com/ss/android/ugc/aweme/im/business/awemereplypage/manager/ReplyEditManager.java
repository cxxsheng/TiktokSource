package com.ss.android.ugc.aweme.im.business.awemereplypage.manager;

import X.C0FEA;
import X.C0FF8;
import X.C0FQE;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1708260uRh;
import X.C1708830uSc;
import X.C1723450uqC;
import X.C1731290v2q;
import X.C1732110v4A;
import X.C1732140v4D;
import X.C1732150v4E;
import X.C1732170v4G;
import X.C1732230v4M;
import X.C1733090v5k;
import X.C1748690vUu;
import X.C1749930vWu;
import X.C1754270vdu;
import X.C1847060y3Z;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C20433414qf;
import X.C559640LqR;
import X.InterfaceC1728630uyY;
import X.InterfaceC1732010v40;
import X.InterfaceC1732190v4I;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ABAwemeRecEmojiCheckFilterSetting;
import com.ss.android.ugc.aweme.im.abtest.IMChatAwemeDetailRecEmojiExp;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeFastEmojiDataManager;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReplyEditManager implements InterfaceC1728630uyY {
    public static final Set<Integer> o = SetsKt__SetsJVMKt.setOf(1002);
    public final ReplyInputManager a;
    public final InterfaceC1732190v4I b;
    public final List<RemoteImageView> c;
    public LinearLayout d;
    public SearchableEditText e;
    public View f;
    public ActiveFetchHeartbeatChannel g;
    public boolean h;
    public final Lazy i;
    public final Lazy j;
    public final int k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public DuxImageView f10441m;
    public FrameLayout n;

    public final ShowImCameraAnimHelper LIZLLL() {
        return (ShowImCameraAnimHelper) this.i.getValue();
    }

    @Override // X.InterfaceC1728630uyY
    public final void resetEditText() {
        SearchableEditText searchableEditText = this.e;
        if (searchableEditText != null) {
            searchableEditText.setText("");
        }
    }

    public final String LJ() {
        Message messageLJIIL;
        ReplyInputManager replyInputManager = this.a;
        if (replyInputManager == null || (messageLJIIL = replyInputManager.LJIIL()) == null) {
            return null;
        }
        if (messageLJIIL.getMsgType() != 111 && messageLJIIL.getMsgType() != 116) {
            return null;
        }
        return messageLJIIL.getConversationId();
    }

    public final void LJII() {
        Drawable drawable = null;
        if (this.a.LJIILL()) {
            ReplyInputManager replyInputManager = this.a;
            DuxImageView duxImageView = this.f10441m;
            replyInputManager.getClass();
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(replyInputManager, 2356));
            }
            DuxImageView duxImageView2 = this.f10441m;
            if (duxImageView2 != null) {
                IMExtKt.LJJ(duxImageView2);
            }
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                Context context = frameLayout.getContext();
                if (context != null) {
                    drawable = context.getDrawable(R.drawable.im_bg_aweme_replay_edit_unify);
                }
                frameLayout.setBackground(drawable);
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                IMExtKt.LJI(linearLayout);
            }
            SearchableEditText searchableEditText = this.e;
            if (searchableEditText != null) {
                searchableEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchableEditText.getContext(), R.color.__res_0x7f060096));
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.f10441m;
        if (duxImageView3 != null) {
            IMExtKt.LJI(duxImageView3);
        }
        FrameLayout frameLayout2 = this.n;
        if (frameLayout2 != null) {
            Context context2 = frameLayout2.getContext();
            if (context2 != null) {
                drawable = context2.getDrawable(R.drawable.im_bg_aweme_replay_edit);
            }
            frameLayout2.setBackground(drawable);
        }
        SearchableEditText searchableEditText2 = this.e;
        if (searchableEditText2 == null) {
            return;
        }
        searchableEditText2.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchableEditText2.getContext(), R.color.__res_0x7f060097));
    }

    public final void LIZIZ(C1708830uSc c1708830uSc) {
        String str;
        IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindEmptyEmoji,resp.status=");
        sb.append(c1708830uSc.LIZ);
        sb.append(",logid=");
        C1708260uRh c1708260uRh = c1708830uSc.LIZIZ;
        if (c1708260uRh != null) {
            str = c1708260uRh.LJFF;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            DraweeView draweeView = (DraweeView) it.next();
            draweeView.setImageDrawable(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(draweeView, null);
        }
        this.h = false;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public final void LJI(View view) {
        String conversationId;
        if (view == null) {
            return;
        }
        this.h = true;
        this.l = view;
        ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(this, view, 4);
        Message messageLJIIL = this.a.LJIIL();
        if (messageLJIIL == null) {
            return;
        }
        if (!IMChatAwemeDetailRecEmojiExp.LIZ() && (((Number) ABAwemeRecEmojiCheckFilterSetting.LIZ.getValue()).intValue() & 2) != 2) {
            aLambdaS559S0200000_34.invoke();
            return;
        }
        Lazy lazy = AwemeFastEmojiDataManager.LIZ;
        SessionInfo sessionInfo = this.a.f10442m;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        AwemeFastEmojiDataManager.LIZJ(new C1733090v5k(messageLJIIL, false, "share_detail", conversationId, true, false, 136), new ALambdaS111S0400000_34((Function0) aLambdaS559S0200000_34, (Function0<Unit>) messageLJIIL, (Message) this, (ReplyEditManager) view, (View) 0));
    }

    public final ViewGroup LJFF(View view) {
        ViewStub viewStub;
        String enterFrom;
        String strLIZ;
        String enterFrom2;
        Message messageLJIIL;
        String previousPage = null;
        if (view != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnr);
        } else {
            viewStub = null;
        }
        Intrinsics.checkNotNull(viewStub, "null cannot be cast to non-null type android.view.ViewStub");
        viewStub.setLayoutInflater((LayoutInflater) new C1847060y3Z(0).LIZ(new ALambdaS865S0100000_34(viewStub, 153)));
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1685);
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        SearchableEditText searchableEditText = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.msg_et);
        if (searchableEditText != null) {
            searchableEditText.setMaxLines(1);
            searchableEditText.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            searchableEditText = null;
        }
        this.e = searchableEditText;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c00);
        if (simpleDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS50S0100000_13(this, 104));
            simpleDraweeView.setContentDescription(C0FEA.LIZ(R.string.__res_0x7f114ba1));
            ReplyInputManager replyInputManager = this.a;
            if (replyInputManager != null && (messageLJIIL = replyInputManager.LJIIL()) != null) {
                strLIZ = C1731290v2q.LIZ(simpleDraweeView.getContext(), messageLJIIL, null);
            } else {
                strLIZ = null;
            }
            if (C1748690vUu.LIZ(strLIZ)) {
                C1707880uR5.LIZLLL(simpleDraweeView);
            }
            PlatformAbility.LIZIZ.getDetailFeed().LJIIIZ();
            InterfaceC1732190v4I interfaceC1732190v4I = this.b;
            if (interfaceC1732190v4I != null) {
                enterFrom2 = interfaceC1732190v4I.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            if (Intrinsics.areEqual("unread_video", enterFrom2)) {
                simpleDraweeView.setVisibility(8);
            }
            String strLJ = LJ();
            if (ImStoryChangeForCameraIconExperiment.LIZ(strLJ) && C1748690vUu.LIZ(strLJ) && this.a.LJ()) {
                simpleDraweeView.setImageResource(R.drawable.im_ic_change_picture_detail_bottom);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c04);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.im_ic_change_picture_detail_bottom);
                }
            }
        }
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d_i);
        List<RemoteImageView> list = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ((ArrayList) list).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        List<RemoteImageView> list2 = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ((ArrayList) list2).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        List<RemoteImageView> list3 = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iaf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ((ArrayList) list3).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        this.a.j.add(this);
        ReplyInputManager replyInputManager2 = this.a;
        InterfaceC1732190v4I interfaceC1732190v4I2 = this.b;
        if (interfaceC1732190v4I2 != null) {
            enterFrom = interfaceC1732190v4I2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        InterfaceC1732190v4I interfaceC1732190v4I3 = this.b;
        if (interfaceC1732190v4I3 != null) {
            previousPage = interfaceC1732190v4I3.getPreviousPage();
        }
        int size = ((ArrayList) this.c).size();
        replyInputManager2.g = enterFrom;
        replyInputManager2.h = previousPage;
        replyInputManager2.i = size;
        this.f = viewGroup;
        this.f10441m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hma);
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lwu);
        return viewGroup;
    }

    public ReplyEditManager(ReplyInputManager replyInputManager, C1732230v4M c1732230v4M) {
        Intrinsics.checkNotNullParameter(replyInputManager, "replyInputManager");
        this.a = replyInputManager;
        this.b = c1732230v4M;
        this.c = new ArrayList();
        this.h = true;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 152));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 151));
        this.k = 3;
    }

    public final void LIZ(ReplyInputManager replInputManager, SearchableEditText searchableEditText, String str) {
        String conversationId;
        IMUser iMUserLJJIFFI;
        String conversationId2;
        InterfaceC1732010v40 interfaceC1732010v40;
        Aweme awemeLJ;
        View view;
        IMUser iMUserLJIILJJIL;
        ThreadSessionInfo threadSessionInfo;
        String authorUid;
        String secAuthorUid;
        Intrinsics.checkNotNullParameter(replInputManager, "replInputManager");
        ReplyInputManager replyInputManager = this.a;
        replyInputManager.g = str;
        replyInputManager.b = searchableEditText;
        UrlModel avatarThumb = null;
        attachedConversationId = null;
        String attachedConversationId = null;
        replyInputManager.c = null;
        replyInputManager.d = null;
        C559640LqR.LIZIZ(replyInputManager.LJIIIIZZ());
        replyInputManager.LIZ(replyInputManager.b);
        String str2 = "";
        if (replyInputManager.b != null) {
            FragmentActivity fragmentActivityLIZ = C1732170v4G.LIZ();
            if (fragmentActivityLIZ != null) {
                replyInputManager.o = C1732150v4E.LIZ(fragmentActivityLIZ);
            }
            Message messageLJIIL = replyInputManager.LJIIL();
            if (messageLJIIL == null) {
                C0FF8 c0ff8 = new C0FF8();
                Aweme awemeLJIIIIZZ = replyInputManager.LJIIIIZZ();
                if (awemeLJIIIIZZ != null) {
                    authorUid = awemeLJIIIIZZ.getAuthorUid();
                } else {
                    authorUid = null;
                }
                c0ff8.LIZ.LIZ = authorUid;
                Aweme awemeLJIIIIZZ2 = replyInputManager.LJIIIIZZ();
                if (awemeLJIIIIZZ2 != null) {
                    secAuthorUid = awemeLJIIIIZZ2.getSecAuthorUid();
                } else {
                    secAuthorUid = null;
                }
                c0ff8.LIZ.LIZIZ = secAuthorUid;
                c0ff8.LIZ.LJ = "ReplyInputManager1";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            } else {
                C0FF8 c0ff82 = new C0FF8();
                c0ff82.LIZ.LIZ = String.valueOf(messageLJIIL.getSender());
                c0ff82.LIZ.LIZIZ = messageLJIIL.getSecSender();
                c0ff82.LIZ.LJ = "ReplyInputManager2";
                c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff82.LIZ);
            }
            replyInputManager.f = iMUserLJJIFFI;
            if (replyInputManager.LJIILIIL().LIZIZ()) {
                replyInputManager.f10442m = replyInputManager.LJIILIIL().LIZ();
            } else {
                C1732140v4D c1732140v4D = replyInputManager.o;
                if (c1732140v4D != null) {
                    SessionInfo sessionInfoLIZJ = c1732140v4D.a;
                    if (sessionInfoLIZJ == null) {
                        sessionInfoLIZJ = replyInputManager.LIZJ();
                    }
                    replyInputManager.f10442m = sessionInfoLIZJ;
                    replyInputManager.n = c1732140v4D.d;
                } else {
                    IMLog.i("ReplyInputManager", "mReplyMessageModel is null");
                }
            }
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo = replyInputManager.f10442m;
            if (sessionInfo != null) {
                conversationId2 = sessionInfo.getConversationId();
            } else {
                conversationId2 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
            replyInputManager.p = conversationLJII;
            if (conversationLJII == null) {
                IMLog.i("ReplyInputManager", "mConversation is null");
            }
            SessionInfo sessionInfo2 = replyInputManager.f10442m;
            if (sessionInfo2 != null) {
                if (sessionInfo2.isGroupChat()) {
                    String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(replyInputManager.p);
                    AvatarImageView avatarImageView = replyInputManager.c;
                    if (avatarImageView != null) {
                        C1749930vWu.LIZ(avatarImageView, true);
                        ImFrescoHelper.LIZIZ(avatarImageView, strLJJIIJ, "ReplyInputManager");
                    }
                    replyInputManager.LJJIFFI();
                } else if (sessionInfo2.isThreadChat()) {
                    C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
                    if ((sessionInfo2 instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo2) != null) {
                        attachedConversationId = threadSessionInfo.getAttachedConversationId();
                    }
                    String strLJJIIJ2 = C1754270vdu.LIZLLL().LJJIIJ(c20433414qfLIZ2.LJII(attachedConversationId));
                    AvatarImageView avatarImageView2 = replyInputManager.c;
                    if (avatarImageView2 != null) {
                        C1749930vWu.LIZ(avatarImageView2, true);
                        ImFrescoHelper.LIZIZ(avatarImageView2, strLJJIIJ2, "ReplyInputManager");
                    }
                    replyInputManager.LJJIFFI();
                } else {
                    SessionInfo sessionInfo3 = replyInputManager.f10442m;
                    if (sessionInfo3 == null || (iMUserLJIILJJIL = sessionInfo3.getSingleChatFromUser()) == null) {
                        C0FF8 c0ff83 = new C0FF8();
                        c0ff83.LIZ.LIZ = C0FQE.LIZ();
                        c0ff83.LIZ.LIZIZ = C0FQE.LIZIZ().getSecUid();
                        UserRequestParam userRequestParam = c0ff83.LIZ;
                        userRequestParam.LJ = "ReplyInputManager";
                        iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    }
                    replyInputManager.r = iMUserLJIILJJIL;
                    AvatarImageView avatarImageView3 = replyInputManager.c;
                    if (iMUserLJIILJJIL != null) {
                        avatarThumb = iMUserLJIILJJIL.getAvatarThumb();
                    }
                    ImFrescoHelper.LIZ(avatarImageView3, avatarThumb, "ReplyInputManager");
                    replyInputManager.LJJII();
                }
            } else {
                IMLog.i("ReplyInputManager", "mSessionInfo is null!");
            }
            ACListenerS71S0100000_34 aCListenerS71S0100000_34 = new ACListenerS71S0100000_34(replyInputManager, 10);
            replyInputManager.getClass();
            DmtEditText dmtEditText = replyInputManager.b;
            if (dmtEditText != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtEditText, aCListenerS71S0100000_34);
            }
            DmtEditText dmtEditText2 = replyInputManager.b;
            if (dmtEditText2 != null) {
                dmtEditText2.setFocusable(false);
            }
            DmtEditText dmtEditText3 = replyInputManager.b;
            if (dmtEditText3 != null) {
                dmtEditText3.setFocusableInTouchMode(false);
            }
            DmtEditText dmtEditText4 = replyInputManager.b;
            if (dmtEditText4 != null) {
                dmtEditText4.setInputType(0);
            }
            if (replyInputManager.d != null) {
                if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() && (view = replyInputManager.d) != null) {
                    view.setVisibility(8);
                }
                View view2 = replyInputManager.d;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(replyInputManager, 2357));
                }
            }
            String str3 = replyInputManager.g;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getDetailFeed().LJIIIZ();
            if (Intrinsics.areEqual(str3, "unread_video") && (interfaceC1732010v40 = replyInputManager.e) != null && (awemeLJ = interfaceC1732010v40.LJ()) != null) {
                HashMap map = new HashMap();
                String str4 = replyInputManager.g;
                if (str4 == null) {
                    str4 = "";
                }
                map.put("enter_from", str4);
                String str5 = replyInputManager.h;
                if (str5 == null) {
                    str5 = "";
                }
                map.put("previous_page", str5);
                String authorUid2 = awemeLJ.getAuthorUid();
                if (authorUid2 == null) {
                    authorUid2 = "";
                }
                map.put("author_id", authorUid2);
                String aid = awemeLJ.getAid();
                if (aid == null) {
                    aid = "";
                }
                map.put("group_id", aid);
                map.put("emoji_cnt", String.valueOf(replyInputManager.i));
                map.put("section_type", "message");
                platformAbility.getFamiliar().LJIILIIL();
                C1866710yZG.LJFF("friend_interaction_section_show", map);
            }
        }
        SessionInfo sessionInfo4 = this.a.f10442m;
        if (sessionInfo4 != null && (conversationId = sessionInfo4.getConversationId()) != null) {
            str2 = conversationId;
        }
        C1732110v4A.LIZJ(str2);
        LJII();
        ShowImCameraAnimHelper showImCameraAnimHelperLIZLLL = LIZLLL();
        if (showImCameraAnimHelperLIZLLL != null) {
            showImCameraAnimHelperLIZLLL.LJIIJ(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(View view, final List<? extends BaseEmoji> list, int i, final String str) {
        Boolean bool;
        boolean z;
        boolean z2;
        Message messageLJIIL;
        final Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Map map = null;
        if (LIZLLL() != null) {
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        int i2 = 1;
        if (this.a.LJIILL() && (this.a.LJIILL() || ((messageLJIIL = this.a.LJIIL()) != null && messageLJIIL.isSelf()))) {
            z = false;
        } else {
            z = true;
        }
        int i3 = this.k;
        int i4 = 0;
        while (i4 < i3) {
            View view2 = (View) ((ArrayList) this.c).get(i4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(list.get(i4).getText());
            sb.append(',');
            sb.append(context.getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(view2, StringBuilderCache.release(sb));
            EmojiServiceProxy.get().getSmartAdapter().bindBaseEmoji((RemoteImageView) ((ArrayList) this.c).get(i4), list.get(i4));
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindFastEmoji index:");
            sb2.append(i4);
            sb2.append(" visibility:");
            sb2.append(((View) ((ArrayList) this.c).get(i4)).getVisibility());
            sb2.append(",canComment=");
            sb2.append(map);
            sb2.append(",checkShouldAvoidSharePlay()=");
            sb2.append(bool);
            sb2.append(",showControlView=");
            sb2.append(z);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), map);
            if (z && (Intrinsics.areEqual(bool, Boolean.TRUE) || i4 != this.k - i2)) {
                String str2 = C1848800y6N.LIZ;
                String text = list.get(i4).getText();
                if (i4 < i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                InterfaceC1732190v4I interfaceC1732190v4I = this.b;
                String aid = map;
                if (interfaceC1732190v4I != null) {
                    Aweme aweme = interfaceC1732190v4I.getAweme();
                    aid = map;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                }
                C1848800y6N.LJIIJJI(i4, "share_detail", text, str, aid, z2);
            }
            final int i5 = i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((ArrayList) this.c).get(i4), new View.OnClickListener() { // from class: X.0v47
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1732080v47.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1732080v47 viewOnClickListenerC1732080v47, View view3) {
                    Aweme awemeLJIIIIZZ;
                    Context context2;
                    String aid2;
                    String conversationId;
                    String conversationId2;
                    long jLongValue;
                    String conversationId3;
                    Aweme aweme2;
                    String aid3;
                    String enterFrom;
                    Aweme aweme3;
                    Aweme forwardItem;
                    String simpleName;
                    Context context3;
                    Aweme awemeLJIIIIZZ2 = viewOnClickListenerC1732080v47.a.a.LJIIIIZZ();
                    int i6 = 0;
                    if ((awemeLJIIIIZZ2 != null && !awemeLJIIIIZZ2.isCanPlay()) || ((awemeLJIIIIZZ = viewOnClickListenerC1732080v47.a.a.LJIIIIZZ()) != null && (forwardItem = awemeLJIIIIZZ.getForwardItem()) != null && !forwardItem.isCanPlay())) {
                        SearchableEditText searchableEditText = viewOnClickListenerC1732080v47.a.e;
                        if (searchableEditText != null) {
                            context3 = searchableEditText.getContext();
                        } else {
                            context3 = null;
                        }
                        UIUtils.displayToast(context3, R.string.__res_0x7f11b77c);
                    } else {
                        View view4 = viewOnClickListenerC1732080v47.a.l;
                        if (view4 != null) {
                            context2 = view4.getContext();
                        } else {
                            context2 = null;
                        }
                        C1837460xo5.LIZ(context2);
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        String str3 = "";
                        if (!platformAbility.getAccount().isLogin()) {
                            InterfaceC1732190v4I interfaceC1732190v4I2 = viewOnClickListenerC1732080v47.a.b;
                            if (interfaceC1732190v4I2 != null && (aweme3 = interfaceC1732190v4I2.getAweme()) != null) {
                                aid3 = aweme3.getAid();
                            } else {
                                aid3 = null;
                            }
                            String string = context.getString(R.string.__res_0x7f111618);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            InterfaceC1745400vPb account = platformAbility.getAccount();
                            Context context4 = context;
                            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
                            InterfaceC1732190v4I interfaceC1732190v4I3 = viewOnClickListenerC1732080v47.a.b;
                            if (interfaceC1732190v4I3 != null && (enterFrom = interfaceC1732190v4I3.getEnterFrom()) != null) {
                                str3 = enterFrom;
                            }
                            C0VSS c0vss = new C0VSS();
                            c0vss.LIZ.putString("login_title", string);
                            c0vss.LIZ.putString("group_id", aid3);
                            c0vss.LIZ.putString("log_pb", platformAbility.getLegacy().LJIIZILJ(aid3));
                            account.LJIIIIZZ(context4, str3, "click_type_comment", c0vss.LIZ, null, null);
                        } else {
                            ReplyEditManager replyEditManager = viewOnClickListenerC1732080v47.a;
                            ReplyInputManager replyInputManager = replyEditManager.a;
                            InterfaceC1732190v4I interfaceC1732190v4I4 = replyEditManager.b;
                            if (interfaceC1732190v4I4 != null && (aweme2 = interfaceC1732190v4I4.getAweme()) != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            replyInputManager.getClass();
                            if (!TextUtils.isEmpty(aid2) && ((HashSet) replyInputManager.l).contains(aid2)) {
                                UIUtils.displayToast(context, R.string.__res_0x7f114891);
                            } else {
                                InterfaceC1732190v4I interfaceC1732190v4I5 = viewOnClickListenerC1732080v47.a.b;
                                if (interfaceC1732190v4I5 != null) {
                                    interfaceC1732190v4I5.getAweme();
                                    interfaceC1732190v4I5.LIZ();
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                SessionInfo sessionInfo = viewOnClickListenerC1732080v47.a.a.f10442m;
                                if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                                    conversationId = "";
                                }
                                int iLIZIZ = C1732110v4A.LIZIZ(conversationId);
                                SessionInfo sessionInfo2 = viewOnClickListenerC1732080v47.a.a.f10442m;
                                if (sessionInfo2 == null || (conversationId2 = sessionInfo2.getConversationId()) == null) {
                                    conversationId2 = "";
                                }
                                SparseArray sparseArrayLIZ = C1732110v4A.LIZ(conversationId2);
                                int i7 = iLIZIZ - 5;
                                Long l = (Long) sparseArrayLIZ.get(i7);
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (sparseArrayLIZ.size() != 5 || jCurrentTimeMillis - jLongValue >= 60000) {
                                    String strRelease = "";
                                    do {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strRelease);
                                        sb3.append(list.get(i5).getText());
                                        strRelease = StringBuilderCache.release(sb3);
                                        i6++;
                                    } while (i6 < 3);
                                    ReplyInputManager replyInputManager2 = viewOnClickListenerC1732080v47.a.a;
                                    C1728650uya c1728650uya = new C1728650uya();
                                    String str4 = str;
                                    int i8 = i5;
                                    c1728650uya.LIZ = str4;
                                    c1728650uya.LIZIZ = i8;
                                    replyInputManager2.LJIJJLI(strRelease, true, true, false, c1728650uya);
                                    viewOnClickListenerC1732080v47.a.a.LJIILLIIL();
                                    if (viewOnClickListenerC1732080v47.a.a.LJFF()) {
                                        viewOnClickListenerC1732080v47.a.a.LJIIZILJ("click", "quick_emoji");
                                    }
                                    sparseArrayLIZ.remove(i7);
                                    sparseArrayLIZ.put(iLIZIZ, Long.valueOf(jCurrentTimeMillis));
                                    SessionInfo sessionInfo3 = viewOnClickListenerC1732080v47.a.a.f10442m;
                                    if (sessionInfo3 != null && (conversationId3 = sessionInfo3.getConversationId()) != null) {
                                        str3 = conversationId3;
                                    }
                                    C1732110v4A.LIZIZ.put(str3, Integer.valueOf(iLIZIZ + 1));
                                } else {
                                    UIUtils.displayToast(context, R.string.__res_0x7f114892);
                                }
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(System.currentTimeMillis());
                            sb4.append(",2,");
                            sb4.append(viewOnClickListenerC1732080v47.toString());
                            sb4.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb4.append(simpleName);
                            sb4.append(',');
                            sb4.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb4.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.man.ReplyEditManager$bindFastEmoji$1", "com_ss_android_ugc_aweme_im_business_awemereplypage_manager_ReplyEditManager$bindFastEmoji$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            i4++;
            map = null;
            i2 = 1;
        }
    }
}
