package com.ss.android.ugc.aweme.im.sdk.single;

import X.C0FF8;
import X.C0FXC;
import X.C1711450uWq;
import X.C1726200uud;
import X.C1748700vUv;
import X.C1854550yFe;
import X.C562980Lvp;
import X.InterfaceC1710110uUg;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleDoubleAIDetailDialog extends BaseBottomShareDialog implements InterfaceC1710110uUg {
    public static final C1726200uud Companion = new Object() { // from class: X.0uud
    };
    public AvatarImageView aiAvatar;
    public DuxTextView aiDes;
    public DuxTextView aiFunc;
    public DuxTextView aiGoProfile;
    public View aiGroupSettingLayout;
    public RemoteImageView aiIcon;
    public DuxTextView aiName;
    public IMUser creatorUser;
    public final C1711450uWq params;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1678;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onUpdateConversation(Conversation conversation, int i) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final C1711450uWq getParams() {
        return this.params;
    }

    private final void initListener() {
        DuxTextView duxTextView = this.aiGoProfile;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2920));
        }
    }

    public final void gotoPersonDetail() {
        String uid;
        String secUid;
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        IMUser iMUser = this.creatorUser;
        String uid2 = null;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        IMUser iMUser2 = this.creatorUser;
        if (iMUser2 != null) {
            secUid = iMUser2.getSecUid();
        } else {
            secUid = null;
        }
        String str = this.params.LIZIZ;
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "enter_method", "click_private_chat_ai_information");
        C1748700vUv.LJI(c1748700vUv, uid, null, secUid, false, null, str, null, bundle, null, 344);
        C1854550yFe c1854550yFe = new C1854550yFe();
        IMUser iMUser3 = this.creatorUser;
        if (iMUser3 != null) {
            uid2 = iMUser3.getUid();
        }
        c1854550yFe.LJIILIIL(uid2, this.params.LIZIZ, "click_private_chat_ai_information");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.aiAvatar = (AvatarImageView) findViewById(R.id.iv_avatar);
        this.aiIcon = (RemoteImageView) findViewById(R.id.m6d);
        this.aiName = (DuxTextView) findViewById(R.id.tv_name);
        this.aiDes = (DuxTextView) findViewById(R.id._13__res_0x7f0ab684);
        this.aiFunc = (DuxTextView) findViewById(R.id._2a6_res_0x7f0ab837);
        this.aiGoProfile = (DuxTextView) findViewById(R.id._2cn_res_0x7f0ab874);
        this.aiGroupSettingLayout = findViewById(R.id.j_q_res_0x7f0a45e3);
        DuxTextView duxTextView = this.aiGoProfile;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        View view = this.aiGroupSettingLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.aiGoProfile;
        if (duxTextView2 != null) {
            duxTextView2.setText(getContext().getString(R.string.__res_0x7f114ae7));
        }
        initListener();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = this.params.LIZ;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "SingleAIDetailDialog-getUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 862));
        C0FF8 c0ff82 = new C0FF8();
        c0ff82.LIZ.LIZ = this.params.LIZ;
        c0ff82.LIZIZ(UserRequestParam.Scene.NET);
        UserRequestParam userRequestParam2 = c0ff82.LIZ;
        userRequestParam2.LJ = "SingleAIDetailDialog-getUser";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS918S0100000_34(this, 863));
    }

    public final void updateAIInfo() {
        String string;
        String nickname;
        String nickname2;
        ImFrescoHelper.LIZ(this.aiAvatar, C0FXC.LIZIZ(this.creatorUser), "ImFrescoHelper.bindAvatar1");
        C562980Lvp.LIZ(getContext(), this.aiIcon);
        DuxTextView duxTextView = this.aiName;
        String str = "";
        if (duxTextView != null) {
            IMUser iMUser = this.creatorUser;
            if (iMUser == null || (nickname2 = iMUser.getNickname()) == null) {
                nickname2 = "";
            }
            duxTextView.setText(nickname2);
        }
        IMUser iMUser2 = this.creatorUser;
        if (iMUser2 != null && (nickname = iMUser2.getNickname()) != null) {
            str = nickname;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AI分身由 @");
        sb.append(str);
        sb.append(" 创建");
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.052x
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.a.gotoPersonDetail();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }
        }, 6, str.length() + 6 + 1, 33);
        DuxTextView duxTextView2 = this.aiDes;
        if (duxTextView2 != null) {
            duxTextView2.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
        DuxTextView duxTextView3 = this.aiDes;
        if (duxTextView3 != null) {
            duxTextView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        DuxTextView duxTextView4 = this.aiFunc;
        if (duxTextView4 != null) {
            IMUser iMUser3 = this.creatorUser;
            if (iMUser3 == null || (string = iMUser3.getAiSignature()) == null) {
                string = getContext().getString(R.string.__res_0x7f113b19);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            duxTextView4.setText(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDoubleAIDetailDialog(Context context, C1711450uWq params) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }
}
