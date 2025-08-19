package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend;

import X.C05I4;
import X.C0FF8;
import X.C0MFG;
import X.C0MFH;
import X.C0MKW;
import X.C0MXR;
import X.C0MZ8;
import X.C1720800ulv;
import X.C1730050v0q;
import X.C1746200vQt;
import X.C1848800y6N;
import X.C20433714qi;
import X.C579980Mi9;
import X.C580190MiU;
import X.InterfaceC1851510yAk;
import X.InterfaceC581950MlK;
import Y.ACListenerS4S0310000_48;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.CloseFriendApplyExpireTime;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class ApplyCloseFriendCellUI extends AbsCellUI<ApplyCloseFriendState> {
    public DuxTextView applyState;
    public FrameLayout cfCompleteContainer;
    public DuxImageView cfWidgetImageView;
    public ApplyCloseFriendCardContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MKW itemData;
    public RemoteImageView leftAvatarImageView;
    public DuxImageView rightArrow;
    public RemoteImageView rightAvatarImageView;
    public DuxTextView subTitle;
    public DuxTextView title;
    public final Lazy closeFriendHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(227));
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    public final String getToUserId() {
        return getToUserIdIfSingleChat();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final C580190MiU getCloseFriendHelper() {
        return (C580190MiU) this.closeFriendHelper$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final C0MKW getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendData");
        return (C0MKW) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ApplyCloseFriendCellLogic.class);
        }
        return null;
    }

    public final String getReceiverUserId() {
        if (this.isSelfMessage) {
            return getToUserId();
        }
        IMUser mMine = getMMine();
        if (mMine != null) {
            return mMine.getUid();
        }
        return null;
    }

    private final String getToUserIdIfSingleChat() {
        Conversation conversationLJJIJLIJ;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (conversationLJJIJLIJ = cellInteractLIZ.LJJIJLIJ()) != null) {
            long jLJJ = ConversationExtKt.LJJ(conversationLJJIJLIJ);
            if (jLJJ > 0) {
                return String.valueOf(jLJJ);
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ApplyCloseFriendCardContent applyCloseFriendCardContent = this.content;
        if ((applyCloseFriendCardContent instanceof ApplyCloseFriendCardContent) && applyCloseFriendCardContent != null) {
            boolean zIsApplyExpired = isApplyExpired(applyCloseFriendCardContent, getCurrentMessage());
            if (applyCloseFriendCardContent.isApplyComplete()) {
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJJIIZ("complete", this.uid, getReceiverUserId(), zIsApplyExpired);
            } else if (this.isSelfMessage) {
                String str2 = C1848800y6N.LIZ;
                C1848800y6N.LJJIIZ("send", this.uid, getReceiverUserId(), zIsApplyExpired);
            } else {
                String str3 = C1848800y6N.LIZ;
                C1848800y6N.LJJIIZ("receive", this.uid, getReceiverUserId(), zIsApplyExpired);
            }
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void updateContentBg(Message message) {
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
        }
    }

    public final void enterMomentPage(String enterFrom) {
        if (this.isSelfMessage) {
            C580190MiU closeFriendHelper = getCloseFriendHelper();
            String toUserId = getToUserId();
            closeFriendHelper.getClass();
            C580190MiU.LIZ(toUserId, enterFrom);
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJIIJZLJL("complete", "inner_feed", this.uid, getReceiverUserId());
            return;
        }
        getCloseFriendHelper().getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        InterfaceC1851510yAk moment = PlatformAbility.LIZIZ.getMoment();
        Boolean bool = Boolean.FALSE;
        moment.LJJIII(enterFrom, null, null, null, bool, bool);
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJJIIJZLJL("complete", "camera", this.uid, getReceiverUserId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        this.leftAvatarImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.onc);
        this.rightAvatarImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.v_g_res_0x7f0a918d);
        this.cfWidgetImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.ljx);
        this.cfCompleteContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.c_t);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2s);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2r);
        this.rightArrow = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tgh);
        this.applyState = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2q);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d193f, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final boolean isApplyExpired(ApplyCloseFriendCardContent applyCloseFriendCardContent, Message message) {
        long jLongValue;
        if (applyCloseFriendCardContent.isApplyComplete() || C579980Mi9.LIZ(message)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        if (message.getCreatedAt() + ((Number) CloseFriendApplyExpireTime.LIZ.getValue()).longValue() >= jCurrentTimeMillis + jLongValue) {
            return false;
        }
        return true;
    }

    private final void updateApplyStateTextBg(boolean z, DuxTextView duxTextView) {
        GradientDrawable gradientDrawable;
        int i;
        int i2;
        Drawable background = null;
        if (duxTextView != null) {
            background = duxTextView.getBackground();
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            boolean zLIZ = C579980Mi9.LIZ(getCurrentMessage());
            if (z) {
                i = R.color.__res_0x7f060152;
            } else {
                if (!this.isSelfMessage && !zLIZ) {
                    i = R.color.__res_0x7f060156;
                } else {
                    i = R.color.__res_0x7f060f10;
                }
                if (this.isSelfMessage || zLIZ) {
                    i2 = R.color.__res_0x7f060198;
                }
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), i));
                duxTextView.setBackground(gradientDrawable);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), i2));
            }
            i2 = R.color.ConstTextInverse;
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), i));
            duxTextView.setBackground(gradientDrawable);
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), i2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ApplyCloseFriendState) c05i4, i, (List<? extends Object>) list);
    }

    private final void bindAvatar(SimpleDraweeView simpleDraweeView, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ApplyCloseFriendViewHolder-bindAvatar";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS918S0100000_34(simpleDraweeView, 640));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ApplyCloseFriendState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MKW c0mkw;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        Drawable background;
        GradientDrawable gradientDrawable;
        DuxTextView duxTextView;
        C1746200vQt c1746200vQt;
        C1746200vQt c1746200vQt2;
        String uid;
        String secUid;
        String strReplace$default;
        int i2;
        IMUser singleChatFromUser;
        List<C1746200vQt> listLJIIJJI;
        List<C1746200vQt> listLJIIJJI2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MKW) {
            c0mkw = (C0MKW) c0mxr;
        } else {
            c0mkw = null;
        }
        this.itemData = c0mkw;
        Message msg$im_single_impl_release = state.getMsg$im_single_impl_release();
        Intrinsics.checkNotNull(msg$im_single_impl_release);
        setCurrentMessage(msg$im_single_impl_release);
        this.content = state.getContent$im_single_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        ApplyCloseFriendCardContent applyCloseFriendCardContent = (ApplyCloseFriendCardContent) getItem().LIZIZ;
        if (applyCloseFriendCardContent == null) {
            return;
        }
        final boolean zIsApplyComplete = applyCloseFriendCardContent.isApplyComplete();
        Context applicationContext = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
        C1720800ulv.LIZIZ(this.applyState);
        DuxTextView duxTextView2 = this.applyState;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS4S0310000_48(duxTextView2, zIsApplyComplete, this, applicationContext, 0));
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        Function2<View, SessionInfo, Unit> function2 = new Function2<View, SessionInfo, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendCellUI.onBindState.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, SessionInfo sessionInfo) {
                View it = view;
                SessionInfo sessionInfo2 = sessionInfo;
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                if (zIsApplyComplete) {
                    this.enterMomentPage("close_friends_accepttance");
                } else {
                    ApplyCloseFriendCellUI applyCloseFriendCellUI = this;
                    if (applyCloseFriendCellUI.isSelfMessage) {
                        C580190MiU closeFriendHelper = applyCloseFriendCellUI.getCloseFriendHelper();
                        String toUserId = this.getToUserId();
                        closeFriendHelper.getClass();
                        C580190MiU.LIZ(toUserId, "close_friends_invitation");
                        String str = C1848800y6N.LIZ;
                        C1848800y6N.LJJIIJZLJL("send", "inner_feed", this.getUid(), this.getReceiverUserId());
                    } else {
                        C580190MiU closeFriendHelper2 = applyCloseFriendCellUI.getCloseFriendHelper();
                        String toUserId2 = this.getToUserId();
                        closeFriendHelper2.getClass();
                        C580190MiU.LIZ(toUserId2, "close_friends_invitation");
                        String str2 = C1848800y6N.LIZ;
                        C1848800y6N.LJJIIJZLJL("receive", "inner_feed", this.getUid(), this.getReceiverUserId());
                    }
                }
                return Unit.INSTANCE;
            }
        };
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(function2));
        updateApplyStateTextBg(zIsApplyComplete, this.applyState);
        DuxTextView duxTextView3 = this.title;
        if (duxTextView3 != null) {
            layoutParams = duxTextView3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (zIsApplyComplete) {
            if (layoutParams2 != null) {
                layoutParams2.topToBottom = R.id.c_t;
            }
            FrameLayout frameLayout = this.cfCompleteContainer;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            DuxImageView duxImageView = this.cfWidgetImageView;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            DuxImageView duxImageView2 = this.rightArrow;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
            }
            C0MKW c0mkw2 = this.itemData;
            if (c0mkw2 != null && (listLJIIJJI2 = c0mkw2.LJIIJJI()) != null) {
                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI2);
            } else {
                c1746200vQt = null;
            }
            C0MKW c0mkw3 = this.itemData;
            if (c0mkw3 != null && (listLJIIJJI = c0mkw3.LJIIJJI()) != null) {
                c1746200vQt2 = (C1746200vQt) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 1);
            } else {
                c1746200vQt2 = null;
            }
            if (c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.leftAvatarImageView, null, null, null, false);
            } else {
                bindAvatar(this.leftAvatarImageView, getToUserId(), ConversationExtKt.LJIJI(getCurrentMessage().getConversationId()));
            }
            if (c1746200vQt2 != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt2, this.rightAvatarImageView, null, null, null, false);
            } else {
                RemoteImageView remoteImageView = this.rightAvatarImageView;
                IMUser mMine = getMMine();
                if (mMine != null) {
                    uid = mMine.getUid();
                } else {
                    uid = null;
                }
                IMUser mMine2 = getMMine();
                if (mMine2 != null) {
                    secUid = mMine2.getSecUid();
                } else {
                    secUid = null;
                }
                bindAvatar(remoteImageView, uid, secUid);
            }
            if (this.isSelfMessage) {
                DuxTextView duxTextView4 = this.title;
                if (duxTextView4 != null) {
                    duxTextView4.setText(applyCloseFriendCardContent.getSenderTitle());
                }
                DuxTextView duxTextView5 = this.subTitle;
                if (duxTextView5 != null) {
                    String senderSubTitle = applyCloseFriendCardContent.getSenderSubTitle();
                    if (senderSubTitle != null) {
                        SessionInfo mSessionInfo = getMSessionInfo();
                        if (mSessionInfo != null && (singleChatFromUser = mSessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getGender() == 2) {
                            i2 = R.string.__res_0x7f113ff6;
                        } else {
                            i2 = R.string.__res_0x7f113ffa;
                        }
                        String string = applicationContext.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(senderSubTitle, "{1}", string, false, 4, (Object) null);
                    } else {
                        strReplace$default = null;
                    }
                    duxTextView5.setText(strReplace$default);
                }
                DuxTextView duxTextView6 = this.applyState;
                if (duxTextView6 != null) {
                    duxTextView6.setText(applyCloseFriendCardContent.getSenderBtnText());
                }
            } else {
                DuxTextView duxTextView7 = this.title;
                if (duxTextView7 != null) {
                    duxTextView7.setText(applyCloseFriendCardContent.getReceiverTitle());
                }
                DuxTextView duxTextView8 = this.subTitle;
                if (duxTextView8 != null) {
                    duxTextView8.setText(applyCloseFriendCardContent.getReceiverSubTitle());
                }
                DuxTextView duxTextView9 = this.applyState;
                if (duxTextView9 != null) {
                    duxTextView9.setText(applyCloseFriendCardContent.getReceiverBtnText());
                }
            }
        } else {
            if (layoutParams2 != null) {
                layoutParams2.topToBottom = R.id.ljx;
            }
            FrameLayout frameLayout2 = this.cfCompleteContainer;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            DuxImageView duxImageView3 = this.cfWidgetImageView;
            if (duxImageView3 != null) {
                duxImageView3.setVisibility(0);
            }
            DuxImageView duxImageView4 = this.rightArrow;
            if (duxImageView4 != null) {
                duxImageView4.setVisibility(0);
            }
            boolean zLIZ = C579980Mi9.LIZ(getCurrentMessage());
            if (this.isSelfMessage) {
                DuxTextView duxTextView10 = this.title;
                if (duxTextView10 != null) {
                    duxTextView10.setText(applyCloseFriendCardContent.getSenderTitle());
                }
                DuxTextView duxTextView11 = this.subTitle;
                if (duxTextView11 != null) {
                    duxTextView11.setText(applyCloseFriendCardContent.getSenderSubTitle());
                }
                if (zLIZ) {
                    DuxTextView duxTextView12 = this.applyState;
                    if (duxTextView12 != null) {
                        duxTextView12.setText(applyCloseFriendCardContent.getSenderBtnTextAfter());
                    }
                } else {
                    DuxTextView duxTextView13 = this.applyState;
                    if (duxTextView13 != null) {
                        duxTextView13.setText(applyCloseFriendCardContent.getSenderBtnTextBefore());
                    }
                }
            } else {
                DuxTextView duxTextView14 = this.title;
                if (duxTextView14 != null) {
                    duxTextView14.setText(applyCloseFriendCardContent.getReceiverTitle());
                }
                DuxTextView duxTextView15 = this.subTitle;
                if (duxTextView15 != null) {
                    duxTextView15.setText(applyCloseFriendCardContent.getReceiverSubTitle());
                }
                if (zLIZ) {
                    DuxTextView duxTextView16 = this.applyState;
                    if (duxTextView16 != null) {
                        duxTextView16.setText(applyCloseFriendCardContent.getReceiverBtnTextAfter());
                    }
                } else {
                    DuxTextView duxTextView17 = this.applyState;
                    if (duxTextView17 != null) {
                        duxTextView17.setText(applyCloseFriendCardContent.getReceiverBtnTextBefore());
                    }
                }
            }
        }
        if (layoutParams2 != null && (duxTextView = this.title) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
        }
        if (isApplyExpired(applyCloseFriendCardContent, getItem().LIZ)) {
            DuxTextView duxTextView18 = this.subTitle;
            if (duxTextView18 != null) {
                duxTextView18.setEnabled(false);
            }
            DuxTextView duxTextView19 = this.subTitle;
            if (duxTextView19 != null) {
                duxTextView19.setText(R.string.__res_0x7f113d17);
            }
            DuxImageView duxImageView5 = this.rightArrow;
            if (duxImageView5 != null) {
                duxImageView5.setVisibility(8);
            }
            DuxTextView duxTextView20 = this.applyState;
            if (duxTextView20 != null) {
                duxTextView20.setEnabled(false);
            }
            DuxTextView duxTextView21 = this.applyState;
            if (duxTextView21 != null) {
                duxTextView21.setText(R.string.__res_0x7f113d18);
            }
            DuxTextView duxTextView22 = this.applyState;
            if (duxTextView22 != null) {
                duxTextView22.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060198));
            }
            DuxTextView duxTextView23 = this.applyState;
            if (duxTextView23 != null) {
                background = duxTextView23.getBackground();
            } else {
                background = null;
            }
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060f10));
            }
            getMHolderContext().LIZLLL(null);
            return;
        }
        DuxTextView duxTextView24 = this.subTitle;
        if (duxTextView24 != null) {
            duxTextView24.setEnabled(true);
        }
        DuxTextView duxTextView25 = this.applyState;
        if (duxTextView25 == null) {
            return;
        }
        duxTextView25.setEnabled(true);
    }
}
