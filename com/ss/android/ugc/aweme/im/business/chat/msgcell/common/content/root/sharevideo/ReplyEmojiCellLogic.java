package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1705520uNH;
import X.C1708260uRh;
import X.C1708710uSQ;
import X.C1708790uSY;
import X.C1712620uYj;
import X.C1717130ug0;
import X.C1717520ugd;
import X.C1732790v5G;
import X.C1740710vI2;
import X.C576740Mcv;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.im.abtest.ABIMFixLazyViewModuleFixSettings;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class ReplyEmojiCellLogic extends AbsCellLogic<ReplyEmojiState, ReplyEmojiCellUI> implements Observer<C1708260uRh> {
    public final int emojiCount;
    public final Lazy emojiListViewModel$delegate;
    public final boolean enableChangeText;
    public final Lazy enableFeedCardEmojiAll$delegate;
    public final Function1<Integer, Unit> handleClick;
    public final boolean hasText;
    public List<? extends BaseEmoji> mEmojiList;
    public String mEmojiLogId;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final List<String> sendEmoji;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final boolean getEnableFeedCardEmojiAll() {
        return ((Boolean) this.enableFeedCardEmojiAll$delegate.getValue()).booleanValue();
    }

    public final AwemeReplyEmojiListViewModel getEmojiListViewModel() {
        return (AwemeReplyEmojiListViewModel) this.emojiListViewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        if (getEnableFeedCardEmojiAll()) {
            EventBusWrapper.unregister(this);
            return;
        }
        AwemeReplyEmojiListViewModel emojiListViewModel = getEmojiListViewModel();
        emojiListViewModel.getClass();
        emojiListViewModel.bl1().removeObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        if (getEnableFeedCardEmojiAll()) {
            EventBusWrapper.register(this);
        } else {
            AwemeReplyEmojiListViewModel emojiListViewModel = getEmojiListViewModel();
            LifecycleOwner lifecycleOwner = getLifecycleOwner();
            emojiListViewModel.getClass();
            if (lifecycleOwner != null) {
                emojiListViewModel.bl1().observe(lifecycleOwner, this, true);
            }
        }
        if (((Boolean) ABIMFixLazyViewModuleFixSettings.LIZ.getValue()).booleanValue()) {
            getEmojiListViewModel();
        }
    }

    private final int getEmojiPanelHeight() {
        float fDip2Px;
        int iLJ = ABImAwemeReplyEmojiExp.LIZ().LJ();
        if (iLJ != 0) {
            if (iLJ != 1) {
                if (iLJ != 2) {
                    Context context = getContext();
                    if (context == null) {
                        context = C1740710vI2.LIZJ();
                    }
                    fDip2Px = UIUtils.dip2Px(context, 54.0f);
                } else {
                    Context context2 = getContext();
                    if (context2 == null) {
                        context2 = C1740710vI2.LIZJ();
                    }
                    fDip2Px = UIUtils.dip2Px(context2, 32.0f);
                }
            } else {
                Context context3 = getContext();
                if (context3 == null) {
                    context3 = C1740710vI2.LIZJ();
                }
                fDip2Px = UIUtils.dip2Px(context3, 54.0f);
            }
        } else {
            Context context4 = getContext();
            if (context4 == null) {
                context4 = C1740710vI2.LIZJ();
            }
            fDip2Px = UIUtils.dip2Px(context4, 54.0f);
        }
        return (int) fDip2Px;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        Long lValueOf;
        Lazy<Integer> lazy = AwemeReplyEmojiListViewModel.k;
        if (!C1705520uNH.LIZIZ(getSessionInfo())) {
            setState(AFLambdaS392S0000000_34.get$arr$(175));
            return;
        }
        if (C1712620uYj.LIZ(getCurrentMessage())) {
            if (getEnableFeedCardEmojiAll()) {
                ((Set) getEmojiListViewModel().f.getValue()).add(Long.valueOf(getCurrentMessage().getMsgId()));
            } else {
                C1708260uRh value = getEmojiListViewModel().bl1().getValue();
                if (value != null && value.LIZ == getCurrentMessage().getMsgId()) {
                    getMainHandler().post(new Runnable() { // from class: X.0uSU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getEmojiListViewModel().el1();
                        }
                    });
                }
            }
            setState(AFLambdaS392S0000000_34.get$arr$(176));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplyEmojiCell, buildState hide1 ");
            sb.append(this);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (getEnableFeedCardEmojiAll()) {
            if (((Set) getEmojiListViewModel().f.getValue()).contains(Long.valueOf(getCurrentMessage().getMsgId()))) {
                setState(AFLambdaS392S0000000_34.get$arr$(177));
                return;
            }
            if (getCurrentMessage().getOrderIndex() > getEmojiListViewModel().h) {
                Message currentMessage = getCurrentMessage();
                Intrinsics.checkNotNullParameter(currentMessage, "<this>");
                if (!Intrinsics.areEqual(currentMessage.getLocalExt().get("has_emoji_reply"), ProfileManager.VERSION) && !getCurrentMessage().isSelf() && C1732790v5G.LJIIIIZZ(getCurrentMessage())) {
                    AwemeReplyEmojiListViewModel emojiListViewModel = getEmojiListViewModel();
                    Message currentMessage2 = getCurrentMessage();
                    emojiListViewModel.getClass();
                    AwemeReplyEmojiListViewModel.Yk1(currentMessage2, this);
                    return;
                }
                return;
            }
            return;
        }
        C1708260uRh value2 = getEmojiListViewModel().bl1().getValue();
        if (value2 != null && value2.LIZ == getCurrentMessage().getMsgId() && C1732790v5G.LJIIIIZZ(getCurrentMessage())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ReplyEmojiCell, buildState show ");
            sb2.append(this);
            IMLog.LIZ(StringBuilderCache.release(sb2));
            setState(new ALambdaS507S0200000_34(this, value2, 74));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ReplyEmojiCell, buildState hide2 ");
        sb3.append(this);
        sb3.append(", emojiConfig?.msgId = ");
        if (value2 != null) {
            lValueOf = Long.valueOf(value2.LIZ);
        } else {
            lValueOf = null;
        }
        sb3.append(lValueOf);
        sb3.append(", normal = ");
        sb3.append(C1732790v5G.LJIIIIZZ(getCurrentMessage()));
        IMLog.LIZ(StringBuilderCache.release(sb3));
    }

    private final ReferenceInfo getRefMsgInfoBySetting(Message message) {
        return C576740Mcv.LIZ(message, getSessionInfo().isGroupChat());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 20));
    }

    private final boolean isSendSuccess(Message message) {
        if (message != null) {
            if (message.getMsgStatus() == 2 || message.getMsgStatus() == 5) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDetailEmojiReplyEvent(C1708790uSY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Long l = event.LIZ;
        long msgId = getCurrentMessage().getMsgId();
        if (l != null && l.longValue() == msgId) {
            setState(AFLambdaS392S0000000_34.get$arr$(179));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReplyEmojiCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        boolean z;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.emojiCount = ABImAwemeReplyEmojiExp.LIZ().LJ() != 2 ? 3 : 2;
        if (ABImAwemeReplyEmojiExp.LIZ().LJ() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasText = z;
        this.enableChangeText = ABImAwemeReplyEmojiExp.LIZ().LIZIZ();
        this.sendEmoji = new ArrayList();
        this.emojiListViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 495));
        this.enableFeedCardEmojiAll$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(376));
        this.handleClick = new ALambdaS918S0100000_34(this, 607);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(C1708260uRh c1708260uRh) {
        if (c1708260uRh != null && getCurrentMessage().getMsgId() == c1708260uRh.LIZ && !C1712620uYj.LIZ(getCurrentMessage()) && C1732790v5G.LJIIIIZZ(getCurrentMessage())) {
            setState(new ALambdaS507S0200000_34(this, c1708260uRh, 75));
            final int emojiPanelHeight = getEmojiPanelHeight();
            EventBusWrapper.post(new C1708710uSQ(true));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ReplyEmojiCellLogic_onChanged");
            transmitHandler.postDelayed(new Runnable(emojiPanelHeight) { // from class: X.0uSV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new C1708710uSQ(false));
                }
            }, 200L);
        } else if (((ReplyEmojiState) getStateReference().LIZ).getShow()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplyEmojiCell, onChange hide ");
            sb.append(this);
            IMLog.LIZ(StringBuilderCache.release(sb));
            setState(AFLambdaS392S0000000_34.get$arr$(178));
        }
        Task.call(new ACallableS127S0200000_34(c1708260uRh, this, 20), ThreadPoolHelper.getIOExecutor());
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendSmallEmoji(java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic.sendSmallEmoji(java.lang.String, java.lang.String):void");
    }

    private final BaseContent generateSendContent(String str, String str2, SpannableStringBuilder spannableStringBuilder) {
        boolean z;
        String string;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Message currentMessage = getCurrentMessage();
            String conversationId = null;
            if (currentMessage != null) {
                string = Long.valueOf(currentMessage.getSender()).toString();
            } else {
                string = null;
            }
            C1717130ug0 c1717130ug0 = new C1717130ug0(str2, string, 0);
            spannableStringBuilder.setSpan(c1717130ug0, 0, str2.length(), 33);
            c1717130ug0.LJII(new Range(spannableStringBuilder.getSpanStart(c1717130ug0), spannableStringBuilder.getSpanEnd(c1717130ug0)));
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1717130ug0);
            SessionInfo sessionInfo = getSessionInfo();
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            }
            TextContent textContentObtain = TextContent.obtain(str, 700, C1717520ugd.LIZ(conversationId, listListOf));
            Intrinsics.checkNotNull(textContentObtain);
            return textContentObtain;
        }
        TextContent textContentObtain2 = TextContent.obtain(str, 700);
        Intrinsics.checkNotNull(textContentObtain2);
        return textContentObtain2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        String strReplace;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        if (this.mEmojiList != null && getEmojiListViewModel().Zk1(getCurrentMessage().getMsgId())) {
            List<? extends BaseEmoji> list = this.mEmojiList;
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String text = ((BaseEmoji) it.next()).getText();
                if (text != null && (strReplace = new Regex("[\\[\\]]").replace(text, "")) != null) {
                    arrayList.add(strReplace);
                }
            }
            logEvent("chat_video_quick_emoji_show", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList), this.mEmojiLogId, null);
        }
        InvalidCoverCellLogic invalidCoverCellLogic = (InvalidCoverCellLogic) getCellInteract().LJIJI(InvalidCoverCellLogic.class);
        if (invalidCoverCellLogic != null && !invalidCoverCellLogic.isCardValid()) {
            setState(AFLambdaS392S0000000_34.get$arr$(181));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c8 A[PHI: r1
      0x00c8: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v6 java.lang.String) binds: [B:28:0x00dd, B:20:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState showEmojiList(java.util.List<java.lang.String> r14, java.util.Map<java.lang.String, java.lang.String> r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic.showEmojiList(java.util.List, java.util.Map, java.lang.String):com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logEvent(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Integer r9) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic.logEvent(java.lang.String, java.lang.String, java.lang.String, java.lang.Integer):void");
    }
}
