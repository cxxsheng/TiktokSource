package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import X.AbstractC1359205Dn;
import X.AnimationAnimationListenerC1061200dc3;
import X.C010M;
import X.C0D2H;
import X.C1035450cwW;
import X.C1036270cxq;
import X.C1036380cy1;
import X.C1036960cyx;
import X.C1043940dAD;
import X.C1044620dBJ;
import X.C1045820dDF;
import X.C1048760dHz;
import X.C1050390dKc;
import X.C1052020dNF;
import X.C1054440dR9;
import X.C1055690dTA;
import X.C1055930dTY;
import X.C1056400dUJ;
import X.C1058720dY3;
import X.C1059470dZG;
import X.C1061010dbk;
import X.C1061020dbl;
import X.C1061050dbo;
import X.C1061060dbp;
import X.C1061100dbt;
import X.C1061190dc2;
import X.C1061220dc5;
import X.C1061230dc6;
import X.C1061310dcE;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1074820dy1;
import X.C381700Er7;
import X.C508470Jq6;
import X.C535780Kt3;
import X.C895003Uz;
import X.InterfaceC1035470cwY;
import X.InterfaceC1036390cy2;
import X.InterfaceC1036970cyy;
import X.InterfaceC1049000dIN;
import X.InterfaceC1049390dJ0;
import X.InterfaceC1049520dJD;
import X.InterfaceC1055700dTB;
import X.InterfaceC1058160dX9;
import X.InterfaceC1058260dXJ;
import X.InterfaceC1061150dby;
import X.InterfaceC1061170dc0;
import X.InterfaceC1061180dc1;
import X.InterfaceC1061210dc4;
import X.InterfaceC1074830dy2;
import X.InterfaceC1893780zGv;
import X.RunnableC1061110dbu;
import X.RunnableC1061140dbx;
import X.ViewOnClickListenerC2360921HNf;
import Y.ACListenerS61S0100000_24;
import Y.AConsumerS111S0100000_24;
import Y.AObjectS162S0100000_24;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.widget.WidgetManager;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.abtest.CommentShootPositionEmojiManager;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.experiment.CommentGifSizeFixSetting;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputEmojiSearchFixSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputGifDisableFixSetting;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickGifRecommendInputSearchExperiment;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.InputPanelGroupChatView;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.CameraCommentContentType;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentGroupChatModel;
import com.ss.android.ugc.aweme.comment.model.VideoModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.BgColorParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.experiment.CommentAddGroupOptExp;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.experiment.CommentPreviewEditSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSmallEmojiRecentUseOpt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.social.gif.GifScene;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class EmojiGifModule extends BaseCmtInputModule<C1061060dbp, C1061050dbo> implements InterfaceC1074830dy2, InterfaceC1058160dX9 {
    public static final /* synthetic */ int V = 0;
    public View A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ViewOnClickListenerC2360921HNf E;
    public ValueAnimator F;
    public C1074820dy1 G;
    public LinearLayout H;
    public C1061190dc2 I;

    /* renamed from: J, reason: collision with root package name */
    public IEmojiChoosePanel f8978J;
    public boolean K;
    public List<String> L;
    public ViewGroup M;
    public RecyclerView N;

    /* renamed from: O, reason: collision with root package name */
    public AbstractC1359205Dn<Object> f8979O;
    public QuickGifWidget P;
    public View Q;
    public boolean R;
    public AbstractDialog S;
    public final Lazy T;
    public final RunnableC1061110dbu U;

    /* renamed from: m, reason: collision with root package name */
    public View f8980m;
    public final Lazy n;
    public FadeImageView o;
    public View p;
    public ImageView q;
    public View r;
    public RemoteImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f8981t;
    public View u;
    public InputPanelGroupChatView v;
    public DuxTextView w;
    public DuxTextView x;
    public DuxPopover y;
    public DuxPopover z;

    @Override // X.InterfaceC1058160dX9
    public final IEmojiChoosePanel sm() {
        return this.f8978J;
    }

    @Override // X.InterfaceC1058160dX9
    public final void clearInput() {
        LJJIJIIJI("input_box");
    }

    @Override // X.InterfaceC1058160dX9
    public final void Bv() {
        QuickGifWidget quickGifWidget = this.P;
        if (quickGifWidget != null) {
            QuickGifWidget.LIZLLL(quickGifWidget, false, 3);
        }
    }

    public final CommentMentionEditText LJJIJL() {
        return (CommentMentionEditText) this.n.getValue();
    }

    @Override // X.InterfaceC1058160dX9
    public final void LM0() {
        InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.Md(0, this.L, this.K);
        }
    }

    @Override // X.InterfaceC1058160dX9
    public final boolean dg1() {
        View view = this.r;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1074830dy2
    public final void LJIIIZ() {
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.UZ("send_icon");
        }
    }

    public final void LJJIJLIJ() {
        DuxTextView duxTextView = this.x;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS61S0100000_24(this, 53));
        }
    }

    @Override // X.InterfaceC1058160dX9
    public final boolean MK0() {
        InputFunctionConfig inputFunctionConfig = this.e.A;
        boolean z = false;
        if (inputFunctionConfig != null && inputFunctionConfig.isEmojiDisabled()) {
            z = true;
        }
        return !z;
    }

    public final void LJJIL() {
        final RemoteImageView remoteImageView;
        C1061010dbk c1061010dbk = new C1061010dbk();
        c1061010dbk.LIZ = "comment_preview_feed_guide";
        c1061010dbk.LIZ(1, 1);
        c1061010dbk.LIZJ(2);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (C1061020dbl.LJII("comment_preview_feed_guide") && (remoteImageView = this.s) != null) {
            FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.0cz1
                public CallbackRunnable _d_p;
                public final /* synthetic */ String c = "comment_preview_feed_guide";

                @Override // java.lang.Runnable
                public final void run() {
                    DuxPopover duxPopover = this.a.y;
                    if (duxPopover != null) {
                        duxPopover.show(remoteImageView, 48, false);
                    }
                    C1061020dbl.LIZIZ(this.c);
                }
            }, 300L);
        }
    }

    @Override // X.InterfaceC1058160dX9
    public final void jv() {
        int iIntValue;
        C1061010dbk c1061010dbk = new C1061010dbk();
        c1061010dbk.LIZ = "comment_preview_edit_guide";
        c1061010dbk.LIZ(1, 1);
        Integer numLIZIZ = ((C1036270cxq) CommentPreviewEditSettings.LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 2;
        }
        c1061010dbk.LIZJ(iIntValue);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (C1061020dbl.LJII("comment_preview_edit_guide")) {
            C1061020dbl.LIZIZ("comment_preview_edit_guide");
            ThreadUtils.LIZJ(1000L, this.U);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0dbi] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0dbq] */
    @Override // X.InterfaceC1058160dX9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bj() {
        /*
            r23 = this;
            r11 = r23
            com.ss.android.ugc.aweme.social.gif.QuickGifWidget r0 = r11.P
            java.lang.String r12 = ""
            if (r0 != 0) goto L91
            android.view.View r2 = r11.d
            android.view.View r0 = r11.Q
            r10 = 2131397580(0x7f0a8bcc, float:1.8415933E38)
            if (r0 != 0) goto L19
            if (r2 == 0) goto Lce
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r10)
        L17:
            r11.Q = r0
        L19:
            com.bytedance.widget.WidgetManager$Companion r1 = com.bytedance.widget.WidgetManager.Companion
            X.0dTA r0 = r11.e
            androidx.fragment.app.Fragment r0 = r0.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.widget.WidgetManager r9 = r1.of(r0, r2)
            X.0dbi r15 = new X.0dbi
            r15.<init>()
            com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText r14 = r11.LJJIJL()
            if (r14 == 0) goto Lcc
            X.0dTA r0 = r11.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            if (r0 == 0) goto L43
            java.lang.String r8 = r0.getAid()
            if (r8 != 0) goto L44
        L43:
            r8 = r12
        L44:
            android.view.View r7 = r11.Q
            if (r7 == 0) goto Lcc
            com.ss.android.ugc.aweme.social.gif.QuickGifWidget r13 = new com.ss.android.ugc.aweme.social.gif.QuickGifWidget
            X.0dTA r0 = r11.e
            java.lang.String r16 = r0.LJFF()
            kotlin.jvm.internal.ALambdaS855S0100000_24 r6 = new kotlin.jvm.internal.ALambdaS855S0100000_24
            r0 = 318(0x13e, float:4.46E-43)
            r6.<init>(r11, r0)
            r0 = 182(0xb6, float:2.55E-43)
            kotlin.jvm.internal.AFLambdaS322S0000000_24 r5 = kotlin.jvm.internal.AFLambdaS322S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS322S0000000_24 r5 = (kotlin.jvm.internal.AFLambdaS322S0000000_24) r5
            X.0dbq r4 = new X.0dbq
            r4.<init>()
            X.1DcO r3 = new X.1DcO
            X.0dTA r0 = r11.e
            java.lang.String r2 = r0.q
            if (r2 != 0) goto L6d
            r2 = r12
        L6d:
            java.lang.String r1 = r0.LJ()
            r0 = 14
            r3.<init>(r2, r8, r1, r0)
            X.0dTA r0 = r11.e
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r0.g
            r22 = r0
            r21 = r3
            r20 = r4
            r19 = r7
            r18 = r5
            r17 = r6
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L89:
            r11.P = r13
            if (r13 == 0) goto L91
            r0 = 0
            r9.load(r10, r13, r0)
        L91:
            X.0dTA r0 = r11.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = X.C1052020dNF.LIZIZ(r0)
        L9b:
            X.0dTA r0 = r11.e
            X.0dJD r0 = r0.B
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.comment.model.Comment r2 = r0.getReplyComment()
        La5:
            com.ss.android.ugc.aweme.social.gif.QuickGifWidget r1 = r11.P
            if (r1 == 0) goto Lb4
            if (r3 == 0) goto Lb2
            java.lang.String r0 = r3.getAid()
            if (r0 == 0) goto Lb2
            r12 = r0
        Lb2:
            r1.c = r12
        Lb4:
            com.ss.android.ugc.aweme.social.gif.QuickGifWidget r1 = r11.P
            if (r1 == 0) goto Lc5
            com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText r0 = r11.LJJIJL()
            if (r0 == 0) goto Lc6
            android.text.Editable r0 = r0.getText()
        Lc2:
            r1.LJI(r0, r3, r2)
        Lc5:
            return
        Lc6:
            r0 = 0
            goto Lc2
        Lc8:
            r2 = 0
            goto La5
        Lca:
            r3 = 0
            goto L9b
        Lcc:
            r13 = 0
            goto L89
        Lce:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule.Bj():void");
    }

    public final String LJJIJIL() {
        CommentRoot<?> commentRoot;
        Aweme aweme;
        JSONObject metaJson;
        Integer numValueOf;
        String aid;
        boolean z;
        AwemeStatus status;
        Integer reviewStatus;
        if (!ABManager.getInstance().getBooleanValue(true, "shoot_position_insert_emoji_exp", 31744, false) || (commentRoot = this.e.d) == null || (aweme = C1052020dNF.LIZIZ(commentRoot)) == null || (metaJson = aweme.getMetaJson()) == null || (numValueOf = Integer.valueOf(metaJson.optInt("item_info_video_tag_v2_level_1", -1))) == null || (numValueOf.intValue() != 629 && numValueOf.intValue() != 627)) {
            return null;
        }
        Lazy lazy = CommentShootPositionEmojiManager.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasShow, awemeId: ");
        sb.append(aid);
        sb.append(", hasShow: ");
        Lazy lazy2 = CommentShootPositionEmojiManager.LIZ;
        if (((Keva) lazy2.getValue()).getInt(CommentShootPositionEmojiManager.LIZ(aid), 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Log.i("dqannn", StringBuilderCache.release(sb));
        if ((aid.length() == 0 || ((Keva) lazy2.getValue()).getInt(CommentShootPositionEmojiManager.LIZ(aid), 0) != 1) && aweme != null && (status = aweme.getStatus()) != null && status.getPrivateStatus() == 0) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            AwemeStatus status2 = aweme.getStatus();
            if (status2 == null || (reviewStatus = status2.getReviewStatus()) == null || reviewStatus.intValue() == 0 || (reviewStatus.intValue() != 1 && reviewStatus.intValue() != 2 && reviewStatus.intValue() != 3 && reviewStatus.intValue() != 4 && reviewStatus.intValue() != 5 && reviewStatus.intValue() != 6 && reviewStatus.intValue() != 8)) {
                return C010M.LIZ();
            }
        }
        return null;
    }

    @Override // X.InterfaceC1058160dX9
    public final void Zg1() {
        int height;
        int height2;
        Fragment fragment;
        this.e.n = false;
        ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = this.E;
        if (viewOnClickListenerC2360921HNf != null) {
            Editable text = viewOnClickListenerC2360921HNf.LJI().getText();
            if (text != null) {
                text.clear();
            }
            C0D2H.LIZ(viewOnClickListenerC2360921HNf.LJII());
            viewOnClickListenerC2360921HNf.LJI().clearFocus();
        }
        View view = this.f8980m;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        View view2 = this.p;
        if (view2 != null) {
            height2 = view2.getHeight();
        } else {
            height2 = 0;
        }
        if (!this.e.LJIIIZ()) {
            if (((Boolean) CommentInputEmojiSearchFixSettings.LIZ.getValue()).booleanValue() && height == 0) {
                View view3 = this.f8980m;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            } else {
                View view4 = this.f8980m;
                if (view4 != null) {
                    AnimationAnimationListenerC1061200dc3 animationAnimationListenerC1061200dc3 = new AnimationAnimationListenerC1061200dc3() { // from class: X.0dbv
                        @Override // X.AnimationAnimationListenerC1061200dc3, android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view5 = this.a.f8980m;
                            if (view5 != null) {
                                view5.setVisibility(0);
                            }
                        }
                    };
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, height, 0.0f);
                    translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
                    translateAnimation.setDuration(300L);
                    translateAnimation.setAnimationListener(animationAnimationListenerC1061200dc3);
                    view4.startAnimation(translateAnimation);
                }
            }
        } else {
            C1061230dc6 c1061230dc6 = InterfaceC1061180dc1.n0;
            C1055690dTA c1055690dTA = this.e;
            c1061230dc6.getClass();
            if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
                Intrinsics.checkNotNull(fragment);
                InterfaceC1061180dc1 interfaceC1061180dc1 = (InterfaceC1061180dc1) C1056400dUJ.LIZ(InterfaceC1061180dc1.class, fragment);
                if (interfaceC1061180dc1 != null) {
                    interfaceC1061180dc1.qB(false);
                }
            }
        }
        View view5 = this.p;
        if (view5 != null) {
            AnimationAnimationListenerC1061200dc3 animationAnimationListenerC1061200dc32 = new AnimationAnimationListenerC1061200dc3() { // from class: X.0dbs
                @Override // X.AnimationAnimationListenerC1061200dc3, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view6 = this.a.p;
                    if (view6 != null) {
                        view6.setAlpha(0.0f);
                    }
                    View view7 = this.a.p;
                    if (view7 != null) {
                        view7.setVisibility(8);
                    }
                    CommentMentionEditText commentMentionEditTextLJJIJL = this.a.LJJIJL();
                    if (commentMentionEditTextLJJIJL != null) {
                        commentMentionEditTextLJJIJL.requestFocus();
                    }
                }
            };
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(new TranslateAnimation(0.0f, 0.0f, 0.0f, height2));
            animationSet.addAnimation(new AlphaAnimation(1.0f, 0.0f));
            animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animationSet.setDuration(300L);
            animationSet.setAnimationListener(animationAnimationListenerC1061200dc32);
            view5.startAnimation(animationSet);
        }
        C1063530dfo.LJ(this.e.b, new C1063660dg1("", "jump_other_page"));
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [X.0dbh] */
    @Override // X.InterfaceC1074830dy2
    public final void onEmojiSearchClick() {
        int height;
        int height2;
        Fragment fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        Fragment fragment2;
        if (this.E == null && (view = this.d) != null && (fragment2 = this.e.e) != null) {
            WidgetManager.Companion companion = WidgetManager.Companion;
            Intrinsics.checkNotNull(fragment2);
            WidgetManager widgetManagerOf = companion.of(fragment2, view);
            ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = new ViewOnClickListenerC2360921HNf(new ALambdaS855S0100000_24(this, 315), new InterfaceC1893780zGv() { // from class: X.0dbh
                @Override // X.InterfaceC1893780zGv
                public final void LIZ() {
                }

                @Override // X.InterfaceC1893780zGv
                public final void LIZJ(RemoteImageView view2, Emoji emoji, int i, GifScene scene) {
                    Editable text;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(emoji, "emoji");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    EmojiGifModule emojiGifModule = this.LIZ;
                    InterfaceC1061150dby interfaceC1061150dby = emojiGifModule.e.C;
                    if (interfaceC1061150dby != null) {
                        ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf2 = emojiGifModule.E;
                        if (viewOnClickListenerC2360921HNf2 != null) {
                            text = viewOnClickListenerC2360921HNf2.LJI().getText();
                        } else {
                            text = null;
                        }
                        this.LIZ.getClass();
                        interfaceC1061150dby.LIZJ("search", text, EmojiGifHelper.LIZ(emoji), i, emoji.getLogPb());
                    }
                }

                @Override // X.InterfaceC1893780zGv
                public final void LIZIZ(View view2, Emoji emoji, int i, GifScene scene) {
                    Editable text;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(emoji, "emoji");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    InterfaceC1038780d1t interfaceC1038780d1t = (InterfaceC1038780d1t) this.LIZ.h.getValue();
                    if (interfaceC1038780d1t != null) {
                        interfaceC1038780d1t.jp(false);
                    }
                    InputContent inputContentLJI = this.LIZ.e.LJI();
                    if (inputContentLJI != null) {
                        InputContent.LJI(inputContentLJI, emoji, null, null, null, null, null, 126);
                    }
                    InterfaceC1049000dIN interfaceC1049000dINLJJIIZI = this.LIZ.LJJIIZI();
                    if (interfaceC1049000dINLJJIIZI != null) {
                        interfaceC1049000dINLJJIIZI.Sx0();
                    }
                    EmojiGifModule emojiGifModule = this.LIZ;
                    InterfaceC1061150dby interfaceC1061150dby = emojiGifModule.e.C;
                    if (interfaceC1061150dby != null) {
                        ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf2 = emojiGifModule.E;
                        if (viewOnClickListenerC2360921HNf2 != null) {
                            text = viewOnClickListenerC2360921HNf2.LJI().getText();
                        } else {
                            text = null;
                        }
                        this.LIZ.getClass();
                        interfaceC1061150dby.LIZ("search", text, EmojiGifHelper.LIZ(emoji), i, emoji.getLogPb());
                    }
                    C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
                    C1055690dTA c1055690dTA = this.LIZ.e;
                    c1036380cy1.getClass();
                    InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
                    if (interfaceC1036390cy2LIZ != null) {
                        interfaceC1036390cy2LIZ.Ru0(true);
                    }
                    this.LIZ.LJJIJIIJIL(view2, false);
                    C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
                    C1055690dTA c1055690dTA2 = this.LIZ.e;
                    c1036960cyx.getClass();
                    InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA2);
                    if (interfaceC1036970cyyLIZ != null) {
                        interfaceC1036970cyyLIZ.Fm0();
                    }
                    this.LIZ.Zg1();
                }
            }, AFLambdaS322S0000000_24.get$arr$(181), this.e.LJFF(), this.e.g);
            this.E = viewOnClickListenerC2360921HNf;
            Intrinsics.checkNotNull(viewOnClickListenerC2360921HNf);
            widgetManagerOf.load(R.id.og0, viewOnClickListenerC2360921HNf, false);
        }
        if (this.p == null) {
            View view2 = this.d;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.og0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivity = this.e.b;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
        audioCommentPlayStateModel.LJIIIZ("jump_other_page");
        commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
        this.e.n = true;
        View view3 = this.f8980m;
        if (view3 != null) {
            height = view3.getHeight();
        } else {
            height = 0;
        }
        View view4 = this.p;
        if (view4 != null) {
            height2 = view4.getHeight();
        } else {
            height2 = 0;
        }
        if (!this.e.f) {
            View view5 = this.p;
            if (view5 != null) {
                view5.setPadding(0, 0, 0, KeyboardUtils.getKeyBoardHeightInPx());
            }
            View view6 = this.p;
            if (view6 != null) {
                view6.setBackgroundColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f060004, this.e.g));
            }
        }
        if (!this.e.LJIIIZ()) {
            View view7 = this.f8980m;
            if (view7 != null) {
                AnimationAnimationListenerC1061200dc3 animationAnimationListenerC1061200dc3 = new AnimationAnimationListenerC1061200dc3() { // from class: X.0dbw
                    @Override // X.AnimationAnimationListenerC1061200dc3, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view8 = this.a.f8980m;
                        if (view8 != null) {
                            view8.setVisibility(8);
                        }
                    }
                };
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, height);
                translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
                translateAnimation.setDuration(300L);
                translateAnimation.setAnimationListener(animationAnimationListenerC1061200dc3);
                view7.startAnimation(translateAnimation);
            }
        } else {
            C1061230dc6 c1061230dc6 = InterfaceC1061180dc1.n0;
            C1055690dTA c1055690dTA = this.e;
            c1061230dc6.getClass();
            if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
                Intrinsics.checkNotNull(fragment);
                InterfaceC1061180dc1 interfaceC1061180dc1 = (InterfaceC1061180dc1) C1056400dUJ.LIZ(InterfaceC1061180dc1.class, fragment);
                if (interfaceC1061180dc1 != null) {
                    interfaceC1061180dc1.qB(true);
                }
            }
        }
        if (((Boolean) CommentInputEmojiSearchFixSettings.LIZ.getValue()).booleanValue() && height2 == 0) {
            View view8 = this.p;
            if (view8 != null) {
                view8.setAlpha(1.0f);
            }
            View view9 = this.p;
            if (view9 != null) {
                view9.setVisibility(0);
            }
            ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf2 = this.E;
            if (viewOnClickListenerC2360921HNf2 != null) {
                viewOnClickListenerC2360921HNf2.LJI().requestFocus();
                TimonTransmit.android_view_View_postDelayed(viewOnClickListenerC2360921HNf2.LJI(), new RunnableC1061140dbx(viewOnClickListenerC2360921HNf2), 300L);
                return;
            }
            return;
        }
        View view10 = this.p;
        if (view10 == null) {
            return;
        }
        AnimationAnimationListenerC1061200dc3 animationAnimationListenerC1061200dc32 = new AnimationAnimationListenerC1061200dc3() { // from class: X.0dbm
            @Override // X.AnimationAnimationListenerC1061200dc3, android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view11 = this.a.p;
                if (view11 != null) {
                    view11.setAlpha(1.0f);
                }
                View view12 = this.a.p;
                if (view12 != null) {
                    view12.setVisibility(0);
                }
                ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf3 = this.a.E;
                if (viewOnClickListenerC2360921HNf3 != null) {
                    viewOnClickListenerC2360921HNf3.LJI().requestFocus();
                    TimonTransmit.android_view_View_postDelayed(viewOnClickListenerC2360921HNf3.LJI(), new RunnableC1061140dbx(viewOnClickListenerC2360921HNf3), 300L);
                }
            }
        };
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, height2, 0.0f);
        translateAnimation2.setInterpolator(new AccelerateDecelerateInterpolator());
        translateAnimation2.setDuration(300L);
        translateAnimation2.setAnimationListener(animationAnimationListenerC1061200dc32);
        view10.startAnimation(translateAnimation2);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ() {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule.LJJIJ():void");
    }

    @Override // X.InterfaceC1058160dX9
    public final void VM0(boolean z) {
        int i;
        ViewGroup viewGroup = this.M;
        if (viewGroup != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1035450cwW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIJIIJI(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1045820dDF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.e.LJIIL(true);
    }

    @Override // X.InterfaceC1074830dy2
    public final void onEmojiPanelShow(IEmojiType emojiType) {
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        InterfaceC1061150dby interfaceC1061150dby = this.e.C;
        if (interfaceC1061150dby != null) {
            interfaceC1061150dby.LIZIZ(Long.valueOf(emojiType.getResourceId()), EmojiBusinessMobHelper.LJII(Integer.valueOf(emojiType.LIZIZ()), null));
        }
    }

    @Subscribe
    public final void onEvent(C535780Kt3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i >= 0 && event.LIZJ) {
            IEmojiChoosePanel iEmojiChoosePanel = this.f8978J;
            if (iEmojiChoosePanel != null) {
                iEmojiChoosePanel.LJIIL(i, event.LIZIZ);
            }
            C1055690dTA c1055690dTA = this.e;
            String strValueOf = String.valueOf(event.LIZ);
            c1055690dTA.getClass();
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c1055690dTA.u = strValueOf;
            InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
            if (interfaceC1049520dJD != null) {
                interfaceC1049520dJD.rd();
            }
        }
    }

    public final void LJJIJIIJI(String str) {
        if (this.B) {
            C1055690dTA c1055690dTA = this.e;
            C1054440dR9.LJFF(c1055690dTA.d, UGCMonitor.TYPE_PHOTO, c1055690dTA.q, str);
            this.B = false;
        }
        if (this.C) {
            C1055690dTA c1055690dTA2 = this.e;
            C1054440dR9.LJFF(c1055690dTA2.d, UGCMonitor.TYPE_VIDEO, c1055690dTA2.q, str);
            this.C = false;
        }
        this.D = false;
        View view = this.r;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.u;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        LJJIJLIJ();
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView != null) {
            remoteImageView.setImageBitmap(null);
        }
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            inputContentLJI.LIZ();
        }
        InterfaceC1049000dIN interfaceC1049000dINLJJIIZI = LJJIIZI();
        if (interfaceC1049000dINLJJIIZI != null) {
            interfaceC1049000dINLJJIIZI.Sx0();
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA3 = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA3);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
        C1055690dTA c1055690dTA4 = this.e;
        c1036960cyx.getClass();
        InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA4);
        if (interfaceC1036970cyyLIZ != null) {
            interfaceC1036970cyyLIZ.Fm0();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD comment) {
        IEmojiChoosePanel iEmojiChoosePanel;
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (comment.LIZ == 0 && (iEmojiChoosePanel = this.f8978J) != null) {
            LinearLayout linearLayout = this.H;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, iEmojiChoosePanel.getView());
            }
            IEmojiChoosePanel iEmojiChoosePanel2 = this.f8978J;
            if (iEmojiChoosePanel2 != null) {
                iEmojiChoosePanel2.onDestroy();
            }
            this.f8978J = null;
        }
        if (comment.LIZ == 1 && CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
            C1061100dbt.LIZLLL++;
            C1061100dbt.LJ = C1061100dbt.LIZJ;
        }
    }

    @Override // X.InterfaceC1058160dX9
    public final void aH0(boolean z) {
        EmojiServiceProxy.get().LJIIIIZZ();
        if (z) {
            C1061190dc2 c1061190dc2 = this.I;
            if (c1061190dc2 != null) {
                c1061190dc2.LIZ.setVisibility(0);
                InterfaceC1061210dc4 interfaceC1061210dc4 = c1061190dc2.LIZIZ;
                if (interfaceC1061210dc4 != null) {
                    Intrinsics.checkNotNull(interfaceC1061210dc4);
                    interfaceC1061210dc4.LIZ(0);
                }
            }
            if (!this.e.f) {
                FadeImageView fadeImageView = this.o;
                if (fadeImageView != null) {
                    fadeImageView.setImageResource(R.drawable.__res_0x7f082d59);
                    Context context = fadeImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Drawable drawable = fadeImageView.getDrawable();
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    CommentColorUtil.LIZLLL(context, drawable, R.color.TextPrimary, this.e.g);
                }
            } else {
                FadeImageView fadeImageView2 = this.o;
                if (fadeImageView2 != null) {
                    fadeImageView2.setImageResource(R.drawable.__res_0x7f080843);
                }
            }
            FadeImageView fadeImageView3 = this.o;
            if (fadeImageView3 != null) {
                fadeImageView3.setContentDescription(C1044620dBJ.LJJJJZ(R.string.__res_0x7f11017d));
            }
            IEmojiChoosePanel iEmojiChoosePanel = this.f8978J;
            if (iEmojiChoosePanel != null) {
                iEmojiChoosePanel.LIZJ();
                return;
            }
            return;
        }
        C1061190dc2 c1061190dc22 = this.I;
        if (c1061190dc22 != null) {
            c1061190dc22.LIZ.setVisibility(8);
            InterfaceC1061210dc4 interfaceC1061210dc42 = c1061190dc22.LIZIZ;
            if (interfaceC1061210dc42 != null) {
                Intrinsics.checkNotNull(interfaceC1061210dc42);
                interfaceC1061210dc42.LIZ(8);
            }
        }
        if (!this.e.f) {
            FadeImageView fadeImageView4 = this.o;
            if (fadeImageView4 != null) {
                fadeImageView4.setImageResource(R.drawable.__res_0x7f082c46);
                Context context2 = fadeImageView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawable2 = fadeImageView4.getDrawable();
                Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                CommentColorUtil.LIZLLL(context2, drawable2, R.color.TextPrimary, this.e.g);
            }
        } else {
            FadeImageView fadeImageView5 = this.o;
            if (fadeImageView5 != null) {
                fadeImageView5.setImageResource(R.drawable.__res_0x7f08083f);
            }
        }
        FadeImageView fadeImageView6 = this.o;
        if (fadeImageView6 == null) {
            return;
        }
        fadeImageView6.setContentDescription(C1044620dBJ.LJJJJZ(R.string.__res_0x7f11016d));
    }

    @Override // X.InterfaceC1058160dX9
    public final void iz(CameraCommentInputStruct cameraCommentInputStruct) {
        Uri uriLIZ;
        RemoteImageView remoteImageView;
        GenericDraweeHierarchy hierarchy;
        String strLJJJJZ;
        if (cameraCommentInputStruct != null && (uriLIZ = cameraCommentInputStruct.LIZ()) != null) {
            this.B = false;
            this.C = false;
            this.D = false;
            LJJIJ();
            LJJIJLIJ();
            View view = this.r;
            if (view != null) {
                view.setVisibility(0);
            }
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            RemoteImageView remoteImageView2 = this.s;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
            View view2 = this.u;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            DuxTextView duxTextView = this.w;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            InputPanelGroupChatView inputPanelGroupChatView = this.v;
            if (inputPanelGroupChatView != null) {
                inputPanelGroupChatView.setVisibility(8);
            }
            View view3 = this.r;
            if (view3 != null) {
                C1044620dBJ.LJJJZ(view3, UnitUtils.dp2px(60.0d));
            }
            View view4 = this.r;
            if (view4 != null) {
                C1044620dBJ.LJJJLL(view4, UnitUtils.dp2px(60.0d));
            }
            RemoteImageView remoteImageView3 = this.s;
            if (remoteImageView3 != null) {
                remoteImageView3.setImageURI(uriLIZ);
            }
            RemoteImageView remoteImageView4 = this.s;
            if (remoteImageView4 != null) {
                if (cameraCommentInputStruct.LIZLLL() == CameraCommentContentType.TYPE_SINGLE_VIDEO) {
                    strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109d1);
                } else {
                    strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109c8);
                }
                remoteImageView4.setContentDescription(strLJJJJZ);
            }
            if (CommentGifSizeFixSetting.LIZ() && (remoteImageView = this.s) != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
            C1055690dTA c1055690dTA = this.e;
            c1036960cyx.getClass();
            InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA);
            if (interfaceC1036970cyyLIZ != null) {
                interfaceC1036970cyyLIZ.Fm0();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014e  */
    @Override // X.InterfaceC1058160dX9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A51(com.ss.android.ugc.aweme.comment.model.ImageModel r10) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule.A51(com.ss.android.ugc.aweme.comment.model.ImageModel):void");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FadeImageView fadeImageViewTk;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout;
        FadeImageView fadeImageView;
        InterfaceC1061170dc0 interfaceC1061170dc0;
        Fragment fragment;
        ViewGroup viewGroup;
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1074820dy1 c1074820dy1;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (C1044620dBJ.LJJJJJ(this.e.e)) {
            Fragment fragment2 = this.e.e;
            Intrinsics.checkNotNull(fragment2);
            C1056400dUJ.LIZJ(C1058720dY3.class, fragment2, new AObjectS162S0100000_24(this, 37));
        }
        C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
        C1055690dTA c1055690dTA = this.e;
        c1048760dHz.getClass();
        InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA);
        if (interfaceC1049390dJ0LIZ != null) {
            fadeImageViewTk = interfaceC1049390dJ0LIZ.Tk();
        } else {
            fadeImageViewTk = null;
        }
        this.o = fadeImageViewTk;
        TouchAnimationUtils.LIZIZ(0.5f, fadeImageViewTk);
        FadeImageView fadeImageView2 = this.o;
        if (fadeImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView2, new ACListenerS61S0100000_24(this, 54));
        }
        View view = this.d;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.d;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.oc__res_0x7f0a6045);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.f8980m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.d;
        if (view3 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.o2i);
        } else {
            linearLayout = null;
        }
        this.H = linearLayout;
        if (linearLayout != null) {
            C1061190dc2 c1061190dc2 = new C1061190dc2(linearLayout);
            this.I = c1061190dc2;
            c1061190dc2.LIZIZ = new InterfaceC1061210dc4() { // from class: X.0dgj
                @Override // X.InterfaceC1061210dc4
                public final void LIZ(int i) {
                    Comment replyComment;
                    String cid;
                    IEmojiChoosePanel iEmojiChoosePanel;
                    boolean z;
                    View view4;
                    boolean z2;
                    boolean z3;
                    C1074820dy1 c1074820dy12;
                    boolean z4 = false;
                    if (i == 0) {
                        EmojiGifModule emojiGifModule = this.LIZ;
                        if (emojiGifModule.f8978J == null && emojiGifModule.H != null) {
                            if (emojiGifModule.G == null) {
                                CommentMentionEditText commentMentionEditTextLJJIJL = emojiGifModule.LJJIJL();
                                if (commentMentionEditTextLJJIJL != null) {
                                    c1074820dy12 = new C1074820dy1(commentMentionEditTextLJJIJL, emojiGifModule);
                                } else {
                                    c1074820dy12 = null;
                                }
                                emojiGifModule.G = c1074820dy12;
                            }
                            EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(1);
                            emojiChooseParamsBuild.buildSmallEmojis();
                            C1055690dTA c1055690dTA2 = emojiGifModule.e;
                            emojiChooseParamsBuild.LIZ.enableSmallEmojiSendBtn = !c1055690dTA2.o;
                            InputFunctionConfig inputFunctionConfig = c1055690dTA2.A;
                            if (inputFunctionConfig == null || !inputFunctionConfig.isGifDisabled()) {
                                EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
                                emojiChooseParams.isBuildSelfEmojis = true;
                                emojiChooseParams.isBuildGifEmojis = true;
                            }
                            Lazy lazy = CommentInputGifDisableFixSetting.LIZ;
                            if (((Boolean) lazy.getValue()).booleanValue()) {
                                InputFunctionConfig inputFunctionConfig2 = emojiGifModule.e.A;
                                if (inputFunctionConfig2 != null && inputFunctionConfig2.isGifDisabled()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                emojiChooseParamsBuild.LIZ.isEnableEmojiTabLayout = !z2;
                                InputFunctionConfig inputFunctionConfig3 = emojiGifModule.e.A;
                                if (inputFunctionConfig3 != null && inputFunctionConfig3.isGifDisabled()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                emojiChooseParamsBuild.LIZ.enableShopEmoji = !z3;
                            }
                            emojiChooseParamsBuild.setLandscape(emojiGifModule.e.f);
                            EmojiChooseParams emojiChooseParams2 = emojiChooseParamsBuild.LIZ;
                            emojiChooseParams2.isBuildXEmoji = true;
                            if (C1739540vG9.LIZ && C1739540vG9.LIZIZ) {
                                z = true;
                            } else {
                                z = false;
                            }
                            emojiChooseParams2.isBuildCloneXEmoji = z;
                            if (ABIMSmallEmojiRecentUseOpt.LIZ()) {
                                emojiChooseParamsBuild.LIZ.showLastEmoji = true;
                            } else {
                                emojiChooseParamsBuild.LIZ.showLastEmoji = false;
                            }
                            emojiChooseParamsBuild.LIZ.commentRecEmoji = emojiGifModule.L;
                            if (!((Boolean) lazy.getValue()).booleanValue()) {
                                emojiChooseParamsBuild.LIZ.enableShopEmoji = true;
                            }
                            C1055690dTA c1055690dTA3 = emojiGifModule.e;
                            if (!c1055690dTA3.f) {
                                emojiChooseParamsBuild.setLightDarkMode(C1041280d5v.LIZLLL(c1055690dTA3.g));
                                emojiChooseParamsBuild.LIZ.customBgColor = new BgColorParams(false, true, false, 0, CommentColorUtil.LIZ(UGFileUtilsKt.getContext(), R.color.__res_0x7f060004, emojiGifModule.e.g));
                            }
                            EmojiChooseParams emojiChooseParamsBuild2 = emojiChooseParamsBuild.build();
                            emojiChooseParamsBuild2.enableVipEmojis = true;
                            IEmojiService iEmojiService = EmojiServiceProxy.get();
                            C1074820dy1 c1074820dy13 = emojiGifModule.G;
                            Intrinsics.checkNotNull(c1074820dy13);
                            LinearLayout linearLayout2 = emojiGifModule.H;
                            Intrinsics.checkNotNull(linearLayout2);
                            IEmojiChoosePanel emojiChoosePanel = iEmojiService.getEmojiChoosePanel(2, c1074820dy13, linearLayout2, emojiChooseParamsBuild2);
                            emojiGifModule.f8978J = emojiChoosePanel;
                            LinearLayout linearLayout3 = emojiGifModule.H;
                            if (linearLayout3 != null) {
                                if (emojiChoosePanel != null) {
                                    view4 = emojiChoosePanel.getView();
                                } else {
                                    view4 = null;
                                }
                                linearLayout3.addView(view4);
                            }
                        }
                        IEmojiChoosePanel iEmojiChoosePanel2 = this.LIZ.f8978J;
                        if (iEmojiChoosePanel2 != null) {
                            iEmojiChoosePanel2.LJII();
                        }
                        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
                        C1055690dTA c1055690dTA4 = this.LIZ.e;
                        c1036380cy1.getClass();
                        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA4);
                        if (interfaceC1036390cy2LIZ != null) {
                            interfaceC1036390cy2LIZ.Ru0(true);
                        }
                        EmojiGifModule emojiGifModule2 = this.LIZ;
                        if (emojiGifModule2.e.j && (iEmojiChoosePanel = emojiGifModule2.f8978J) != null) {
                            iEmojiChoosePanel.LJI(25, null, null);
                        }
                    }
                    IEmojiChoosePanel iEmojiChoosePanel3 = this.LIZ.f8978J;
                    if (iEmojiChoosePanel3 != null) {
                        if (i == 0) {
                            z4 = true;
                        }
                        EmojiExtParams emojiExtParams = new EmojiExtParams();
                        EmojiGifModule emojiGifModule3 = this.LIZ;
                        emojiExtParams.setAwemeId(emojiGifModule3.e.LJFF());
                        String str = emojiGifModule3.e.q;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        emojiExtParams.setEnterFrom(str);
                        if (StringUtilsKt.isNonNullOrEmpty(emojiGifModule3.e.u)) {
                            emojiExtParams.setForceLandingTypeKey(emojiGifModule3.e.u);
                            C1055690dTA c1055690dTA5 = emojiGifModule3.e;
                            c1055690dTA5.getClass();
                            c1055690dTA5.u = "";
                        }
                        InterfaceC1049520dJD interfaceC1049520dJD = emojiGifModule3.e.B;
                        if (interfaceC1049520dJD != null && (replyComment = interfaceC1049520dJD.getReplyComment()) != null && (cid = replyComment.getCid()) != null) {
                            str2 = cid;
                        }
                        emojiExtParams.setCommentId(str2);
                        iEmojiChoosePanel3.panelChangeStart(z4, emojiExtParams);
                    }
                }
            };
        }
        if (!this.e.f) {
            View view4 = this.d;
            if (view4 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.q_2_res_0x7f0a72a1);
            } else {
                viewGroup = null;
            }
            this.M = viewGroup;
            if (viewGroup != null) {
                if (this.G == null) {
                    CommentMentionEditText commentMentionEditTextLJJIJL = LJJIJL();
                    if (commentMentionEditTextLJJIJL != null) {
                        c1074820dy1 = new C1074820dy1(commentMentionEditTextLJJIJL, this);
                    } else {
                        c1074820dy1 = null;
                    }
                    this.G = c1074820dy1;
                }
                C1061310dcE c1061310dcELIZ = C1055930dTY.LIZ().LIZ(LJJIJIL());
                this.L = c1061310dcELIZ.LIZ;
                this.K = c1061310dcELIZ.LIZIZ;
                ViewGroup viewGroup2 = this.M;
                if (viewGroup2 != null) {
                    recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hme);
                } else {
                    recyclerView = null;
                }
                this.N = recyclerView;
                ViewGroup viewGroup3 = this.M;
                if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.hl__res_0x7f0a352c)) != null) {
                    C1055690dTA c1055690dTA2 = this.e;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(CommentColorUtil.LIZ(c1055690dTA2.b, R.color.transparent, c1055690dTA2.g));
                }
                this.f8979O = EmojiServiceProxy.get().LJJIJIIJI(2, this.N, this.G, null, -1, false, false);
                RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.05Vd
                    public final int a = (int) UIUtils.dip2Px(16.0f);
                    public final int b = (int) UIUtils.dip2Px(32.0f);

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view5, RecyclerView parent, RecyclerView.State state) {
                        int itemCount;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view5, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view5, parent, state);
                        int childAdapterPosition = parent.getChildAdapterPosition(view5);
                        int screenWidth = ((ScreenUtils.getScreenWidth(parent.getContext()) - (this.a * 2)) - (this.b * 8)) / 7;
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        int i = 0;
                        if (adapter != null) {
                            itemCount = adapter.getItemCount();
                        } else {
                            itemCount = 0;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            screenWidth = this.a;
                        }
                        outRect.right = screenWidth;
                        if (childAdapterPosition == 0) {
                            i = this.a;
                        }
                        outRect.left = i;
                    }
                };
                RecyclerView recyclerView2 = this.N;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(this.f8979O);
                }
                RecyclerView recyclerView3 = this.N;
                if (recyclerView3 != null) {
                    recyclerView3.setLayoutManager(new LinearLayoutManager(this.e.b, 0, false));
                }
                RecyclerView recyclerView4 = this.N;
                if (recyclerView4 != null) {
                    recyclerView4.addItemDecoration(itemDecoration);
                }
                LJJJIL(this.L, false);
            }
        }
        if (this.f == null) {
            C1061220dc5 c1061220dc5 = InterfaceC1061170dc0.b0;
            C1055690dTA c1055690dTA3 = this.e;
            c1061220dc5.getClass();
            if (c1055690dTA3 != null && (fragment = c1055690dTA3.e) != null) {
                Intrinsics.checkNotNull(fragment);
                interfaceC1061170dc0 = (InterfaceC1061170dc0) C1056400dUJ.LIZ(InterfaceC1061170dc0.class, fragment);
            } else {
                interfaceC1061170dc0 = null;
            }
            this.f = interfaceC1061170dc0;
        }
        InterfaceC1061170dc0 interfaceC1061170dc02 = this.f;
        if (interfaceC1061170dc02 != null) {
            interfaceC1061170dc02.ec1();
        }
        if (!this.e.f && (fadeImageView = this.o) != null) {
            C1055690dTA c1055690dTA4 = this.e;
            fadeImageView.setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(c1055690dTA4.b, R.color.TextSecondary, c1055690dTA4.g), PorterDuff.Mode.SRC_IN));
        }
        Fragment fragment3 = this.e.e;
        if (fragment3 != null) {
            C895003Uz.LIZIZ(fragment3, new ALambdaS855S0100000_24(this, 317));
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1061060dbp) obj).LIZ;
            }
        }, new EmojiGifModule$initView$2(this, null));
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$initView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1061060dbp) obj).LIZIZ;
            }
        }, new EmojiGifModule$initView$4(this, null));
    }

    @Override // X.InterfaceC1058160dX9
    public final void Lj1(VideoModel videoModel) {
        List<String> urlList;
        RemoteImageView remoteImageView;
        GenericDraweeHierarchy hierarchy;
        String string;
        String str;
        String str2;
        if (videoModel != null && (urlList = videoModel.getUrlList()) != null && !urlList.isEmpty()) {
            this.B = false;
            this.C = true;
            this.D = false;
            LJJIJ();
            LJJIJLIJ();
            View view = this.r;
            if (view != null) {
                view.setVisibility(0);
            }
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            RemoteImageView remoteImageView2 = this.s;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
            View view2 = this.u;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            InputPanelGroupChatView inputPanelGroupChatView = this.v;
            if (inputPanelGroupChatView != null) {
                inputPanelGroupChatView.setVisibility(8);
            }
            DuxTextView duxTextView = this.w;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(videoModel.getDuration() / 1000.0f);
                int i = iRoundToInt % 60;
                int i2 = iRoundToInt / 60;
                int i3 = i2 / 60;
                int i4 = i2 % 60;
                if (i3 == 0) {
                    str2 = String.format(Locale.CHINA, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else {
                    str2 = String.format(Locale.CHINA, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                }
                duxTextView.setText(str2);
            }
            RemoteImageView remoteImageView3 = this.s;
            if (remoteImageView3 != null) {
                List<String> urlList2 = videoModel.getUrlList();
                if (urlList2 != null) {
                    str = urlList2.get(0);
                } else {
                    str = null;
                }
                remoteImageView3.setImageURI(Uri.parse(str));
            }
            RemoteImageView remoteImageView4 = this.s;
            if (remoteImageView4 != null) {
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(videoModel.getDuration() / 1000.0f);
                int i5 = iRoundToInt2 % 60;
                int i6 = iRoundToInt2 / 60;
                if (i6 == 0) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1109d3, Integer.valueOf(i5));
                    Intrinsics.checkNotNull(string);
                } else {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1109d2, Integer.valueOf(i6), Integer.valueOf(i5));
                    Intrinsics.checkNotNull(string);
                }
                remoteImageView4.setContentDescription(string);
            }
            if (CommentGifSizeFixSetting.LIZ() && (remoteImageView = this.s) != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
            C1055690dTA c1055690dTA = this.e;
            c1036960cyx.getClass();
            InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA);
            if (interfaceC1036970cyyLIZ != null) {
                interfaceC1036970cyyLIZ.Fm0();
            }
        }
    }

    @Override // X.InterfaceC1058160dX9
    public final void TV0(CommentGroupChatModel commentGroupChatModel) {
        String groupName;
        RemoteImageView remoteImageView;
        GenericDraweeHierarchy hierarchy;
        ViewGroup.LayoutParams layoutParams;
        final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 319);
        if (commentGroupChatModel == null) {
            if (this.D) {
                aLambdaS855S0100000_24.invoke();
                return;
            }
            return;
        }
        LJJIJ();
        LJJIJLIJ();
        this.D = true;
        this.B = false;
        this.C = false;
        View view = this.r;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        View view2 = this.r;
        if (view2 != null) {
            C1044620dBJ.LJJJLL(view2, UnitUtils.dp2px(20.0d));
        }
        View view3 = this.r;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        ImageView imageView = this.q;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        RemoteImageView remoteImageView2 = this.s;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        View view4 = this.u;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        InputPanelGroupChatView inputPanelGroupChatView = this.v;
        if (inputPanelGroupChatView != null) {
            inputPanelGroupChatView.setVisibility(0);
        }
        String groupName2 = commentGroupChatModel.getGroupName();
        if (groupName2 != null && groupName2.length() > 20) {
            StringBuilder sb = StringBuilderCache.get();
            String groupName3 = commentGroupChatModel.getGroupName();
            Intrinsics.checkNotNull(groupName3);
            String strSubstring = groupName3.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            groupName = StringBuilderCache.release(sb);
        } else {
            groupName = commentGroupChatModel.getGroupName();
        }
        InterfaceC1035470cwY interfaceC1035470cwY = new InterfaceC1035470cwY() { // from class: X.0cxA
            @Override // X.InterfaceC1035470cwY
            public final void onDelete() {
                aLambdaS855S0100000_24.invoke();
            }
        };
        InputPanelGroupChatView inputPanelGroupChatView2 = this.v;
        if (inputPanelGroupChatView2 != null) {
            String name = String.valueOf(groupName);
            C1055690dTA inputContext = this.e;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(inputContext, "inputContext");
            DuxTextView duxTextView = inputPanelGroupChatView2.b;
            if (name.length() != 0) {
                Lazy lazy = CommentAddGroupOptExp.LIZIZ;
                String strLIZJ = ((C1059470dZG) lazy.getValue()).LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0 && ((C1059470dZG) lazy.getValue()).LIZIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((C1059470dZG) lazy.getValue()).LIZJ());
                    sb2.append(name);
                    name = StringBuilderCache.release(sb2);
                }
            }
            duxTextView.setText(name);
            inputPanelGroupChatView2.d = interfaceC1035470cwY;
            inputPanelGroupChatView2.e = inputContext;
            ImageView imageView2 = inputPanelGroupChatView2.a;
            Context context = inputPanelGroupChatView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView2.setImageDrawable(CommentColorUtil.LIZIZ(context, R.drawable.__res_0x7f08082f, inputContext.g));
            DuxTextView duxTextView2 = inputPanelGroupChatView2.b;
            Context context2 = inputPanelGroupChatView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            duxTextView2.setTextColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f0601f2, inputContext.g));
            ImageView imageView3 = inputPanelGroupChatView2.c;
            Context context3 = inputPanelGroupChatView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            imageView3.setImageDrawable(CommentColorUtil.LIZIZ(context3, R.drawable.__res_0x7f080870, inputContext.g));
        }
        if (CommentGifSizeFixSetting.LIZ() && (remoteImageView = this.s) != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        View view5 = this.r;
        if (view5 != null) {
            view5.requestLayout();
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0190, code lost:
    
        if (r2 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0194, code lost:
    
        if (r2 != null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b4  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C1061000dbj r13) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule.onEvent(X.0dbj):void");
    }

    @Override // X.InterfaceC1074830dy2
    public final void onEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        InterfaceC1055700dTB interfaceC1055700dTB = this.e.E;
        if (interfaceC1055700dTB != null) {
            interfaceC1055700dTB.LJII(i, emojiText);
        }
    }

    public final void LJJIJIIJIL(final View view, final boolean z) {
        ImageView imageView;
        this.B = false;
        this.C = false;
        this.D = false;
        LJJIJ();
        View view2 = this.r;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.p;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.f8980m;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView != null) {
            remoteImageView.setContentDescription(C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109c7));
        }
        final int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        final int[] iArr2 = new int[2];
        if (CommentFeatureSettingsForPreviewEdit.LIZ() && (imageView = this.f8981t) != null) {
            ViewExtensionsKt.makeGone(imageView);
        }
        View view5 = this.A;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view5, iArr2);
        }
        View view6 = this.r;
        if (view6 != null) {
            TimonTransmit.android_view_View_post(view6, new Runnable() { // from class: X.0Wlm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String str;
                    int iIntValue;
                    ViewGroup.LayoutParams layoutParams;
                    ValueAnimator valueAnimator;
                    ValueAnimator valueAnimator2 = this.a.F;
                    int iIntValue2 = 0;
                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.a.F) != null) {
                        valueAnimator.cancel();
                    }
                    Bitmap drawingCache = view.getDrawingCache();
                    if (drawingCache == null) {
                        return;
                    }
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Throwable th = null;
                    if (z) {
                        final EmojiGifModule emojiGifModule = this.a;
                        int[] iArr3 = iArr;
                        int[] iArr4 = iArr2;
                        emojiGifModule.e.LJI();
                        int[] iArr5 = new int[2];
                        View view7 = emojiGifModule.r;
                        if (view7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view7, iArr5);
                        }
                        final int i = iArr3[0] - iArr4[0];
                        final int i2 = iArr3[1] - iArr4[1];
                        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr5, 0);
                        if (orNull != null) {
                            iIntValue = orNull.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        final int i3 = iIntValue - iArr4[0];
                        Integer orNull2 = ArraysKt___ArraysKt.getOrNull(iArr5, 1);
                        if (orNull2 != null) {
                            iIntValue2 = orNull2.intValue();
                        }
                        final int i4 = iIntValue2 - iArr4[1];
                        ImageView imageView2 = emojiGifModule.q;
                        if (imageView2 != null) {
                            layoutParams = imageView2.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.leftMargin = i;
                        marginLayoutParams.topMargin = i2;
                        marginLayoutParams.width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                        marginLayoutParams.height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                        emojiGifModule.F = duration;
                        if (duration != null) {
                            duration.setInterpolator(new AccelerateDecelerateInterpolator());
                        }
                        ValueAnimator valueAnimator3 = emojiGifModule.F;
                        if (valueAnimator3 != null) {
                            valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Wll
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    boolean z2;
                                    int width;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    Object animatedValue = animation.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float fFloatValue = ((Float) animatedValue).floatValue();
                                    int height = 0;
                                    if (fFloatValue == 0.0f) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        ImageView imageView3 = emojiGifModule.q;
                                        if (imageView3 != null) {
                                            imageView3.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        }
                                        ImageView imageView4 = emojiGifModule.q;
                                        if (imageView4 != null) {
                                            imageView4.setVisibility(0);
                                        }
                                        View view8 = emojiGifModule.r;
                                        if (view8 != null) {
                                            view8.setVisibility(0);
                                        }
                                        View view9 = emojiGifModule.u;
                                        if (view9 != null) {
                                            view9.setVisibility(8);
                                        }
                                    } else if (fFloatValue == 1.0f) {
                                        ImageView imageView5 = emojiGifModule.q;
                                        if (imageView5 != null) {
                                            imageView5.setVisibility(8);
                                        }
                                        RemoteImageView remoteImageView2 = emojiGifModule.s;
                                        if (remoteImageView2 != null) {
                                            remoteImageView2.setVisibility(0);
                                        }
                                        View view10 = emojiGifModule.u;
                                        if (view10 != null) {
                                            view10.setVisibility(0);
                                        }
                                        RemoteImageView remoteImageView3 = emojiGifModule.s;
                                        if (remoteImageView3 != null) {
                                            remoteImageView3.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        }
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                                    int i5 = i;
                                    int i6 = i3;
                                    int i7 = i2;
                                    int i8 = i4;
                                    Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    EmojiGifModule emojiGifModule2 = emojiGifModule;
                                    float f = 1 - fFloatValue;
                                    marginLayoutParams2.leftMargin = (int) ((i5 * f) + (i6 * fFloatValue));
                                    marginLayoutParams2.topMargin = (int) ((i7 * f) + (i8 * fFloatValue));
                                    float width2 = bitmap.getWidth() * f;
                                    View view11 = emojiGifModule2.r;
                                    if (view11 != null) {
                                        width = view11.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    marginLayoutParams2.width = (int) (width2 + (width * fFloatValue));
                                    float height2 = f * bitmap.getHeight();
                                    View view12 = emojiGifModule2.r;
                                    if (view12 != null) {
                                        height = view12.getHeight();
                                    }
                                    marginLayoutParams2.height = (int) (height2 + (fFloatValue * height));
                                    ImageView imageView6 = emojiGifModule.q;
                                    if (imageView6 != null) {
                                        imageView6.requestLayout();
                                    }
                                    View view13 = emojiGifModule.r;
                                    if (view13 != null) {
                                        view13.requestLayout();
                                    }
                                }
                            });
                        }
                        ValueAnimator valueAnimator4 = emojiGifModule.F;
                        if (valueAnimator4 != null) {
                            valueAnimator4.start();
                        }
                    } else {
                        ImageView imageView3 = this.a.q;
                        if (imageView3 != null) {
                            imageView3.setVisibility(8);
                        }
                        RemoteImageView remoteImageView2 = this.a.s;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(0);
                        }
                        View view8 = this.a.u;
                        if (view8 != null) {
                            view8.setVisibility(0);
                        }
                        RemoteImageView remoteImageView3 = this.a.s;
                        if (remoteImageView3 != null) {
                            remoteImageView3.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    }
                    CommentRoot<?> commentRoot = this.a.e.d;
                    if (commentRoot != null) {
                        str = commentRoot.LIZIZ;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, "1203")) {
                        C1055690dTA inputContext = this.a.e;
                        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                        try {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                            canvas.drawColor(-1);
                            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(UGFileUtilsKt.getContext()).getPath());
                            sb.append(File.separator);
                            sb.append(System.currentTimeMillis());
                            sb.append("_frame_cover.png");
                            String strRelease = StringBuilderCache.release(sb);
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strRelease));
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                                bufferedOutputStream.flush();
                                CloseableKt.closeFinally(bufferedOutputStream, null);
                                inputContext.x = strRelease;
                            } catch (Throwable th2) {
                                try {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com4.ke.re.em.emo5", "sabit", "java/lang/Throwable", ProfileManager.VERSION);
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = th2;
                                    CloseableKt.closeFinally(bufferedOutputStream, th);
                                    throw th;
                                }
                            }
                        } catch (InvocationTargetException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.em.emo5", "sabit", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            ALog.d("EmojiGifPresenter", e.toString());
                        }
                    }
                }
            });
        }
    }

    public final void LJJJIL(List<String> list, boolean z) {
        String str;
        Lazy lazy = CommentShootPositionEmojiManager.LIZ;
        CommentRoot<?> commentRoot = this.e.d;
        if (commentRoot != null && (str = commentRoot.LIZ) != null && list != null) {
            String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storeShow, awemeId: ");
            sb.append(str);
            sb.append(", emoji: ");
            sb.append(str2);
            Log.i("dqannn", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(str2, C010M.LIZ()) && str.length() > 0) {
                ((Keva) CommentShootPositionEmojiManager.LIZ.getValue()).storeInt(CommentShootPositionEmojiManager.LIZ(str), 1);
            }
        }
        if (z && Intrinsics.areEqual(list, this.L)) {
            return;
        }
        List<BaseEmoji> listLIZIZ = EmojiServiceProxy.get().getSmallService().LIZIZ(null, list, 8);
        AbstractC1359205Dn<Object> abstractC1359205Dn = this.f8979O;
        if (abstractC1359205Dn != null) {
            abstractC1359205Dn.setData(listLIZIZ);
        }
    }

    @Override // X.InterfaceC1074830dy2
    public final boolean interceptEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        if (this.e.f) {
            return false;
        }
        Iterator<T> it = this.L.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i3 = i2 + 1;
            if (TextUtils.equals(emojiText, (String) it.next())) {
                String strSubstring = EmojiServiceImpl.LJJJJI().LJJJIL().inverse().get(emojiText);
                InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
                if (interfaceC1049520dJD != null) {
                    if (strSubstring == null || strSubstring.length() == 0) {
                        strSubstring = emojiText.substring(1, emojiText.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    interfaceC1049520dJD.nd(i2, 0, strSubstring, this.K);
                }
            } else {
                i2 = i3;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0dbu] */
    public EmojiGifModule(C1055690dTA inputContext, C1061050dbo viewModel) {
        Fragment fragment;
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, 316));
        this.L = new ArrayList();
        this.R = true;
        new Object(this) { // from class: X.0dc7
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, 313));
        this.T = lazy;
        if (CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
            C381700Er7.LIZIZ.LJIIZILJ(ApiTable.Friend, PageSessionHandleDelay.DEFAULT).subscribe(new AConsumerS111S0100000_24(AFLambdaS356S0000000_4.get$arr$(206), 11), new AConsumerS111S0100000_24(AFLambdaS356S0000000_4.get$arr$(207), 11));
        }
        Fragment fragment2 = inputContext.e;
        if (fragment2 != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058160dX9.class, this, fragment2);
            C1056400dUJ.LIZLLL(InterfaceC1058260dXJ.class, this, fragment2);
        }
        if (CommentQuickGifRecommendInputSearchExperiment.LIZ() && (fragment = this.e.e) != null) {
            ((C1050390dKc) lazy.getValue()).r.observe(fragment, new C508470Jq6(new ALambdaS908S0100000_24(this, 210)));
        }
        EventBusWrapper.register(this);
        ALog.d("gif_recommend_panel_show", "init emoji gif presenter");
        this.U = new Runnable() { // from class: X.0dbu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EmojiGifModule emojiGifModule = this.a;
                DuxPopover duxPopover = emojiGifModule.z;
                if (duxPopover != null) {
                    duxPopover.show(emojiGifModule.r, 48, false);
                }
            }
        };
    }

    @Override // X.InterfaceC1074830dy2
    public final void onBigEmojiShow(Emoji emoji, int i, int i2) {
        String str;
        Editable text;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        InterfaceC1061150dby interfaceC1061150dby = this.e.C;
        if (interfaceC1061150dby != null) {
            if (emoji.getStickerType() == 11) {
                str = "xmoji";
            } else if (i != 3) {
                str = "recommend";
            } else {
                str = "favorite";
            }
            ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = this.E;
            if (viewOnClickListenerC2360921HNf != null) {
                text = viewOnClickListenerC2360921HNf.LJI().getText();
            } else {
                text = null;
            }
            interfaceC1061150dby.LIZJ(str, text, EmojiGifHelper.LIZ(emoji), i2, emoji.getLogPb());
        }
    }

    @Override // X.InterfaceC1074830dy2
    public final void LIZLLL(final View view, final int i, final int i2, final Emoji emoji) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && inputContentLJI.LIZIZ()) {
            CommentInputManagerExtKt.LJI(this.e, false, false, "click_emoji", null, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$onBigEmojiClick$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    EmojiGifModule emojiGifModule = this.this$0;
                    Emoji emoji2 = emoji;
                    emojiGifModule.LJJIZ(view, i, i2, emoji2);
                    return Unit.INSTANCE;
                }
            });
        } else {
            LJJIZ(view, i, i2, emoji);
        }
    }

    public final void LJJIZ(View view, int i, int i2, Emoji emoji) {
        String str;
        Editable text;
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            InputContent.LJI(inputContentLJI, emoji, null, null, null, null, null, 126);
        }
        InterfaceC1061150dby interfaceC1061150dby = this.e.C;
        if (interfaceC1061150dby != null) {
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            if (emoji.getStickerType() == 11) {
                str = "xmoji";
            } else if (i != 3) {
                str = "recommend";
            } else {
                str = "favorite";
            }
            ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = this.E;
            if (viewOnClickListenerC2360921HNf != null) {
                text = viewOnClickListenerC2360921HNf.LJI().getText();
            } else {
                text = null;
            }
            interfaceC1061150dby.LIZ(str, text, EmojiGifHelper.LIZ(emoji), i2, emoji.getLogPb());
        }
        InterfaceC1049000dIN interfaceC1049000dINLJJIIZI = LJJIIZI();
        if (interfaceC1049000dINLJJIIZI != null) {
            interfaceC1049000dINLJJIIZI.Sx0();
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        LJJIJIIJIL(view, true);
        InputPanelGroupChatView inputPanelGroupChatView = this.v;
        if (inputPanelGroupChatView != null) {
            inputPanelGroupChatView.setVisibility(8);
        }
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        LJJIJLIJ();
        C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
        C1055690dTA c1055690dTA2 = this.e;
        c1036960cyx.getClass();
        InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA2);
        if (interfaceC1036970cyyLIZ != null) {
            interfaceC1036970cyyLIZ.Fm0();
        }
        if (!CommentFeatureSettingsForPreviewEdit.LIZ()) {
            LJJIL();
        }
    }
}
