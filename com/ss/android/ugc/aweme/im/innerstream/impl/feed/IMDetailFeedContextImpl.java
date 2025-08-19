package com.ss.android.ugc.aweme.im.innerstream.impl.feed;

import X.C0FF8;
import X.C0FQE;
import X.C0M32;
import X.C1056660dUj;
import X.C1717130ug0;
import X.C1723450uqC;
import X.C1728590uyU;
import X.C1728650uya;
import X.C1732100v49;
import X.C1732120v4B;
import X.C1732130v4C;
import X.C1733490v6O;
import X.C1737140vCH;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1745320vPT;
import X.C1754270vdu;
import X.C175600f9;
import X.C1854550yFe;
import X.C193700i4;
import X.C559290Lps;
import X.C559640LqR;
import X.C575280MaZ;
import X.C892203Tx;
import X.CallableC1710540uVN;
import X.InterfaceC1056670dUk;
import X.InterfaceC1659530tB6;
import X.InterfaceC1732160v4F;
import X.InterfaceC1732180v4H;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMDetailFeedContextImpl extends DetailFeedContext implements InterfaceC1732160v4F, InterfaceC1056670dUk {
    public final IDetailFeedContext<ImDetailFeedParam> j;
    public IMUser k;
    public InterfaceC1732180v4H l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10639m;
    public final Lazy n;

    public final Context LJIIIZ() {
        return this.j.getActivity();
    }

    public final int LJIIIIZZ() {
        return ((ImDetailFeedParam) this.j.LJJIL()).getChatType();
    }

    public final String LJIIJ() {
        String imConversationId = this.j.LJJIL().getImConversationId();
        Intrinsics.checkNotNullExpressionValue(imConversationId, "getImConversationId(...)");
        return imConversationId;
    }

    public final String LJIILJJIL() {
        String enterFrom = this.j.LJJIL().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        return enterFrom;
    }

    public final String LJIILL() {
        String from = this.j.LJJIL().getFrom();
        if (from == null) {
            return "";
        }
        return from;
    }

    public final Aweme LJIIJJI() {
        IFeedDataContext iFeedDataContextFeedDataContext;
        InterfaceC1659530tB6 feedContextNullable = this.j.getFeedContextNullable();
        if (feedContextNullable != null && (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) != null) {
            return iFeedDataContextFeedDataContext.getCurrentItem();
        }
        return null;
    }

    public final boolean LJIJ() {
        if (LJIIIIZZ() != 3 && LJIIIIZZ() != 10) {
            return false;
        }
        return true;
    }

    public final boolean LJIJI() {
        Message messageLJIIL = LJIIL();
        LJIIJJI();
        return C559290Lps.LIZIZ((FragmentActivity) LJIIIZ(), messageLJIIL);
    }

    public final boolean LJII() {
        long msgId;
        DiggObserver diggObserver = (DiggObserver) this.n.getValue();
        Message messageLJIIL = LJIIL();
        if (messageLJIIL != null) {
            msgId = messageLJIIL.getMsgId();
        } else {
            msgId = 0;
        }
        return ((Set) diggObserver.b.getValue()).contains(Long.valueOf(msgId));
    }

    public final Message LJIIL() {
        int currentPosition;
        Aweme awemeLJIIJJI;
        IFeedDataContext iFeedDataContextFeedDataContext;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        boolean z = C193700i4.LIZ;
        if (C193700i4.LIZ) {
            InterfaceC1659530tB6 feedContextNullable = this.j.getFeedContextNullable();
            if (feedContextNullable != null && (iFeedDataContextFeedDataContext2 = feedContextNullable.feedDataContext()) != null) {
                currentPosition = iFeedDataContextFeedDataContext2.getCurrentPosition();
            } else {
                currentPosition = -1;
            }
            InterfaceC1659530tB6 feedContextNullable2 = this.j.getFeedContextNullable();
            if (feedContextNullable2 == null || (iFeedDataContextFeedDataContext = feedContextNullable2.feedDataContext()) == null || (awemeLJIIJJI = iFeedDataContextFeedDataContext.LIZIZ(currentPosition)) == null) {
                awemeLJIIJJI = LJIIJJI();
            }
            return LJIILLIIL(awemeLJIIJJI);
        }
        return LJIILLIIL(LJIIJJI());
    }

    public final IMUser LJIILIIL() {
        Message messageLJIIL = LJIIL();
        if (messageLJIIL == null) {
            return null;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(messageLJIIL.getSender());
        c0ff8.LIZ.LIZIZ = messageLJIIL.getSecSender();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "IMDetailFeedContextImpl-getCurrentMsgSenderUser";
        return IMUserRepository.LJIILJJIL(userRequestParam, null);
    }

    @Override // X.InterfaceC1732160v4F
    public final Map<String, String> LIZJ() {
        String str;
        String uid;
        String aid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", "im_feed_bottom_reply_bar");
        linkedHashMap.put("enter_from", "message");
        Aweme awemeLJIIJJI = LJIIJJI();
        boolean z = false;
        if (awemeLJIIJJI != null && awemeLJIIJJI.getAwemeType() == 6000) {
            z = true;
        }
        String str2 = "";
        if (!z) {
            if (awemeLJIIJJI == null || (aid = awemeLJIIJJI.getAid()) == null) {
                aid = "";
            }
            linkedHashMap.put("group_id", aid);
        }
        linkedHashMap.put("conversation_id", LJIIJ());
        if (LJIIIIZZ() == 0) {
            IMUser iMUserLJIIZILJ = LJIIZILJ();
            if (iMUserLJIIZILJ != null && (uid = iMUserLJIIZILJ.getUid()) != null) {
                str2 = uid;
            }
            linkedHashMap.put("to_user_id", str2);
        } else {
            linkedHashMap.put("to_user_id", "");
        }
        if (LJIIIIZZ() == 3) {
            str = "group";
        } else if (LJIIIIZZ() == 10) {
            str = "thread";
        } else {
            str = "private";
        }
        linkedHashMap.put("chat_type", str);
        return linkedHashMap;
    }

    public final boolean LJI() {
        AwemeStatus status;
        User author;
        AwemeControl awemeControl;
        Aweme forwardItem;
        Aweme awemeLJIIJJI = LJIIJJI();
        if (awemeLJIIJJI != null && (forwardItem = awemeLJIIJJI.getForwardItem()) != null) {
            awemeLJIIJJI = forwardItem;
        }
        if (awemeLJIIJJI != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAccount().isLogin() && (status = awemeLJIIJJI.getStatus()) != null && status.isAllowShare() && !platformAbility.getCommonFeed().LJIILL(awemeLJIIJJI) && !C1737140vCH.LIZIZ(awemeLJIIJJI) && (((author = awemeLJIIJJI.getAuthor()) == null || !author.isSecret()) && (awemeControl = awemeLJIIJJI.getAwemeControl()) != null && awemeControl.canShare() && platformAbility.getPrivacy().LJFF(awemeLJIIJJI))) {
                return true;
            }
        }
        return false;
    }

    public final IMUser LJIIZILJ() {
        boolean z;
        if (((ImDetailFeedParam) this.j.LJJIL()).getChatType() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        IMUser iMUser = this.k;
        if (iMUser != null) {
            return iMUser;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((ImDetailFeedParam) this.j.LJJIL()).getSingleChatUid();
        c0ff8.LIZ.LJ = "IMDetailFeedContextImpl-getSingleChatFromUser";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
        this.k = iMUserLJIILJJIL;
        if (iMUserLJIILJJIL == null) {
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZ = C0FQE.LIZ();
            c0ff82.LIZ.LIZIZ = C0FQE.LIZIZ().getSecUid();
            UserRequestParam userRequestParam = c0ff82.LIZ;
            userRequestParam.LJ = "IMDetailFeedContextImpl-default-user";
            this.k = IMUserRepository.LJIILJJIL(userRequestParam, null);
        }
        return this.k;
    }

    @Override // X.InterfaceC1732160v4F
    public final Pair<String, String> getMentionInfo() {
        String uid;
        Message messageLJIIL = LJIIL();
        if (messageLJIIL == null) {
            return null;
        }
        if (!LJIJ()) {
            if (LJIIIIZZ() != 0 || !PetAIMsgAtUtil.LJI(messageLJIIL, false)) {
                return null;
            }
            ImTask.callInBackground("mobAtPetAIAsync", new CallableC1710540uVN(messageLJIIL.getConversationId()));
            return new Pair<>(C559290Lps.LIZ(messageLJIIL), String.valueOf(messageLJIIL.getSender()));
        }
        IMUser iMUserLJIILIIL = LJIILIIL();
        if (iMUserLJIILIIL != null) {
            uid = iMUserLJIILIIL.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, C0FQE.LIZ())) {
            return null;
        }
        return new Pair<>(C559290Lps.LIZ(messageLJIIL), String.valueOf(messageLJIIL.getSender()));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[PHI: r0
      0x004b: PHI (r0v38 java.lang.String) = (r0v37 java.lang.String), (r0v39 java.lang.String) binds: [B:15:0x0049, B:13:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0151 A[PHI: r4
      0x0151: PHI (r4v2 com.ss.android.ugc.aweme.im.service.model.IMUser) = (r4v0 com.ss.android.ugc.aweme.im.service.model.IMUser), (r4v3 com.ss.android.ugc.aweme.im.service.model.IMUser) binds: [B:34:0x0125, B:38:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f8 A[PHI: r0 r1 r3
      0x01f8: PHI (r0v7 java.lang.String) = (r0v5 java.lang.String), (r0v33 java.lang.String), (r0v38 java.lang.String) binds: [B:63:0x01f4, B:57:0x01d1, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x01f8: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v21 java.lang.String), (r1v22 java.lang.String) binds: [B:63:0x01f4, B:57:0x01d1, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x01f8: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String), (r3v7 java.lang.String) binds: [B:63:0x01f4, B:57:0x01d1, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo LJFF() {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl.LJFF():com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo");
    }

    @Override // X.InterfaceC1732160v4F
    public final void LIZ(Editable editable) {
        InterfaceC1732180v4H interfaceC1732180v4H = this.l;
        if (interfaceC1732180v4H != null) {
            interfaceC1732180v4H.LIZ(editable);
        }
    }

    public final Message LJIILLIIL(Aweme aweme) {
        if (C193700i4.LIZ) {
            IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
            if (iIMAwemeIdProvider == null) {
                return null;
            }
            return iIMAwemeIdProvider.LJIIL(aweme);
        }
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, false);
        if (messageLIZJ == null) {
            IIMAwemeIdProvider iIMAwemeIdProvider2 = C0M32.LIZ;
            if (iIMAwemeIdProvider2 == null) {
                return null;
            }
            return iIMAwemeIdProvider2.LJIIL(aweme);
        }
        return messageLIZJ;
    }

    public IMDetailFeedContextImpl(IDetailFeedContext<ImDetailFeedParam> mFeedContext) {
        Intrinsics.checkNotNullParameter(mFeedContext, "mFeedContext");
        this.j = mFeedContext;
        this.f10639m = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(261));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(221));
        this.n = lazy;
        C1056660dUj.LIZIZ(BusinessType.FEED_VIDEO, this);
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        DiggObserver observer = (DiggObserver) lazy.getValue();
        messageOperatorImplLIZ.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        GlobalMsgObserver.a.addObserver(observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.text.SpannableStringBuilder] */
    public final void LJIJJLI(boolean z) {
        String aid;
        UrlModel avatarThumb;
        String hint;
        String str;
        int from;
        int to;
        Aweme forwardItem;
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showKeyboard showEmojiPanel ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        Editable editText = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        if (!NoDoubleClickUtils.isDoubleClick(null)) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getSecurityCompliance().isTeenModeON()) {
                Aweme awemeLJIIJJI = LJIIJJI();
                if (awemeLJIIJJI != null) {
                    aid = awemeLJIIJJI.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.isEmpty(aid) && ((Set) this.f10639m.getValue()).contains(aid)) {
                    UIUtils.displayToast(LJIIIZ(), R.string.__res_0x7f1122d3);
                    return;
                }
                if (platformAbility.getTeen().isChildrenMode()) {
                    C1745020vOz.LJII(LJIIIZ(), R.string.__res_0x7f111364, 0, 12);
                    return;
                }
                if (C559640LqR.LIZIZ(LJIIJJI()) && !LJI()) {
                    UIUtils.displayToast(LJIIIZ(), R.string.__res_0x7f114ccb);
                    return;
                }
                if (platformAbility.getPrivacy().LIZ(LJIIJJI())) {
                    UIUtils.displayToast(LJIIIZ(), R.string.__res_0x7f1145a3);
                    return;
                }
                Aweme awemeLJIIJJI2 = LJIIJJI();
                if (awemeLJIIJJI2 != null && (!awemeLJIIJJI2.isCanPlay() || ((forwardItem = awemeLJIIJJI2.getForwardItem()) != null && !forwardItem.isCanPlay()))) {
                    UIUtils.displayToast(LJIIIZ(), R.string.__res_0x7f11b77c);
                    return;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJIIJ());
                if (LJIJ()) {
                    avatarThumb = C1754270vdu.LIZLLL().LJJII(conversationLJII);
                } else {
                    IMUser iMUserLJIIZILJ = LJIIZILJ();
                    if (iMUserLJIIZILJ != null) {
                        avatarThumb = iMUserLJIIZILJ.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                }
                InterfaceC1732180v4H interfaceC1732180v4H = this.l;
                CharSequence spannableStringBuilder = "";
                if (interfaceC1732180v4H == null || (hint = interfaceC1732180v4H.getHint()) == null) {
                    hint = "";
                }
                InterfaceC1732180v4H interfaceC1732180v4H2 = this.l;
                if (interfaceC1732180v4H2 != null) {
                    editText = interfaceC1732180v4H2.getEditText();
                }
                if (LJIJI()) {
                    str = "im_item_play_page";
                } else {
                    str = "chat_video_detail";
                }
                boolean z2 = C175600f9.LIZ;
                C1733490v6O c1733490v6O = ReplyKeyboardDialogFragment.Companion;
                boolean zLJIJ = LJIJ();
                if (editText != null) {
                    spannableStringBuilder = new SpannableStringBuilder(editText);
                    C1717130ug0[] c1717130ug0Arr = (C1717130ug0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1717130ug0.class);
                    if (c1717130ug0Arr != null) {
                        for (C1717130ug0 c1717130ug0 : c1717130ug0Arr) {
                            Context contextLJIIIZ = LJIIIZ();
                            c1717130ug0.getClass();
                            Object objLJFF = C1717130ug0.LJFF(contextLJIIIZ);
                            Range rangeLIZJ = c1717130ug0.LIZJ();
                            if (rangeLIZJ != null) {
                                from = rangeLIZJ.getFrom();
                            } else {
                                from = 0;
                            }
                            Range rangeLIZJ2 = c1717130ug0.LIZJ();
                            if (rangeLIZJ2 != null) {
                                to = rangeLIZJ2.getTo();
                            } else {
                                to = 0;
                            }
                            spannableStringBuilder.setSpan(objLJFF, from, to, 33);
                        }
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                c1733490v6O.getClass();
                ReplyKeyboardDialogFragment replyKeyboardDialogFragmentLIZ = C1733490v6O.LIZ(hint, 100, true, z, avatarThumb, zLJIJ, spannableStringBuilder, str, boolValueOf);
                Context contextLJIIIZ2 = LJIIIZ();
                replyKeyboardDialogFragmentLIZ.setReplyInject(this);
                try {
                    IMLog2.LJIIJ(IMModuleTag.FEED, "commonShowKeyboard ", null);
                    Intrinsics.checkNotNull(contextLJIIIZ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    replyKeyboardDialogFragmentLIZ.show(((FragmentActivity) contextLJIIIZ2).getSupportFragmentManager(), "reply");
                    IMLog.i("ReplyInputManager", "show keyboardFragment");
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.f.IMDetailFeedContextImpl", "comskey", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJIJJ(C1732130v4C params) {
        Fragment fragmentP;
        String uid;
        final Conversation conversationLJII;
        List mutableList;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme awemeLJIIJJI = LJIIJJI();
        Message messageLJIIL = LJIIL();
        if (awemeLJIIJJI == null || messageLJIIL == null) {
            return;
        }
        String uid2 = null;
        IMLog2.LJIIJ(IMModuleTag.FEED, "dp reply", null);
        C1732100v49 c1732100v49 = new C1732100v49();
        c1732100v49.LIZLLL = awemeLJIIJJI;
        c1732100v49.LJ = messageLJIIL;
        Intrinsics.checkNotNullParameter(LJIILL(), "value");
        String value = LJIILJJIL();
        Intrinsics.checkNotNullParameter(value, "value");
        c1732100v49.LJFF = value;
        String imPreviousPage = ((ImDetailFeedParam) this.j.LJJIL()).getImPreviousPage();
        if (imPreviousPage == null) {
            imPreviousPage = "";
        }
        c1732100v49.LJII = imPreviousPage;
        String cid = LJIIJ();
        Intrinsics.checkNotNullParameter(cid, "cid");
        c1732100v49.LIZJ = cid;
        c1732100v49.LIZ = LJIILIIL();
        c1732100v49.LIZIZ = LJIIZILJ();
        c1732100v49.LJI = ((ImDetailFeedParam) this.j.LJJIL()).getChatType();
        c1732100v49.LJIIIIZZ = LJIJI();
        c1732100v49.LJIIIZ = LJI();
        c1732100v49.LJIIJJI = params.LJI;
        c1732100v49.LJIIJ = new ALambdaS559S0200000_34(params, this, 71);
        Context contextLJIIIZ = LJIIIZ();
        InterfaceC1659530tB6 feedContextNullable = this.j.getFeedContextNullable();
        if (feedContextNullable != null) {
            fragmentP = feedContextNullable.getFragmentP();
        } else {
            fragmentP = null;
        }
        final C1728590uyU c1728590uyULIZ = c1732100v49.LIZ((FragmentActivity) contextLJIIIZ, fragmentP);
        if (params.LIZIZ != null && (!r0.isEmpty())) {
            c1728590uyULIZ.LIZLLL(params.LIZ, params.LIZJ, params.LIZLLL, params.LJ, params.LIZIZ);
            return;
        }
        String emojiText = params.LIZ;
        boolean z = params.LIZJ;
        boolean z2 = params.LIZLLL;
        boolean z3 = params.LJ;
        C1728650uya c1728650uya = params.LJFF;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        if (C559640LqR.LIZIZ(c1728590uyULIZ.LJFF)) {
            if (!c1728590uyULIZ.LJIILJJIL) {
                UIUtils.displayToast(c1728590uyULIZ.LIZ, R.string.__res_0x7f114ccb);
                return;
            }
            Aweme forwardItem = c1728590uyULIZ.LJFF;
            if (forwardItem.isForwardAweme()) {
                forwardItem = forwardItem.getForwardItem();
            }
            if (forwardItem == null || (conversationLJII = C1723450uqC.LIZ().LJII(c1728590uyULIZ.LJ)) == null) {
                return;
            }
            SharePackage aweme = PlatformAbility.LIZIZ.getShare().parseAweme(C1740710vI2.LIZJ(), forwardItem, 0, "chat", "im_feed_bottom_share_bar");
            IMUser iMUser = c1728590uyULIZ.LIZLLL;
            if (conversationLJII.isSingleChat() && iMUser != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(iMUser));
            } else {
                IMConversation iMConversation = new IMConversation();
                iMConversation.setConversationId(c1728590uyULIZ.LJ);
                iMConversation.setConversationType(conversationLJII.getConversationType());
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(iMConversation));
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1754270vdu.LJFF().LJJII(aweme, string, mutableList);
            aweme.getExtras().putBoolean("hideBottomTips", true);
            new C1854550yFe();
            C1854550yFe.LLILZ(aweme, (IMContact) mutableList.get(0), false, false, "");
            c1728590uyULIZ.LIZIZ(z, emojiText, c1728650uya, null);
            C1754270vdu.LJFF().LJJJJJL(mutableList, emojiText, aweme, null, string, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.innerstream.impl.feed.reply.ReplyModel$shareToCurrentSession$1$1
                /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onShareComplete(com.ss.android.ugc.aweme.sharer.ui.SharePackage r6, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r7) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "contractList"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        X.0uyU r2 = r1
                        boolean r0 = r2.LJIIIZ
                        if (r0 == 0) goto L3d
                        com.bytedance.im.core.model.Conversation r0 = r2
                        com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
                        if (r0 == 0) goto L19
                        java.lang.String r4 = r0.getName()
                        if (r4 != 0) goto L1b
                    L19:
                        java.lang.String r4 = ""
                    L1b:
                        X.0uyU r0 = r1
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.LJIILLIIL
                        if (r0 == 0) goto L24
                        r0.invoke()
                    L24:
                        X.0uyU r0 = r1
                        android.content.Context r3 = r0.LIZ
                        android.content.Context r2 = X.C1740710vI2.LIZJ()
                        r0 = 1
                        java.lang.Object[] r1 = new java.lang.Object[r0]
                        r0 = 0
                        r1[r0] = r4
                        r0 = 2131839627(0x7f114a8b, float:1.931251E38)
                        java.lang.String r0 = r2.getString(r0, r1)
                        com.bytedance.common.utility.UIUtils.displayToast(r3, r0)
                        return
                    L3d:
                        boolean r0 = r2.LJIIL
                        if (r0 == 0) goto L62
                        X.14qf r2 = X.C1723450uqC.LIZ()
                        com.bytedance.im.core.model.Conversation r0 = r2
                        long r0 = r0.getRootConversationShortId()
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        com.bytedance.im.core.model.Conversation r0 = r2.LJI(r0)
                        if (r0 == 0) goto L19
                        com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
                        if (r0 == 0) goto L19
                        java.lang.String r4 = r0.getName()
                        if (r4 != 0) goto L1b
                        goto L19
                    L62:
                        com.ss.android.ugc.aweme.im.service.model.IMUser r1 = r2.LIZLLL
                        java.lang.String r0 = r2.LJ
                        java.lang.String r4 = X.C1729700v0H.LJFF(r1, r0)
                        goto L1b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.innerstream.impl.feed.reply.ReplyModel$shareToCurrentSession$1$1.onShareComplete(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.util.List):void");
                }
            }, null);
            return;
        }
        Message message = c1728590uyULIZ.LJI;
        if (message == null) {
            c1728590uyULIZ.LIZJ(emojiText);
            return;
        }
        String strLIZ = C559290Lps.LIZ(message);
        IMUser iMUser2 = c1728590uyULIZ.LIZJ;
        if (iMUser2 != null) {
            uid = iMUser2.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(uid, C0FQE.LIZ()) && (c1728590uyULIZ.LJIIIZ || c1728590uyULIZ.LJIIL || PetAIMsgAtUtil.LJI(message, z2))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@");
            sb.append(strLIZ);
            sb.append(' ');
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("@");
            sb2.append(strLIZ);
            sb2.append(' ');
            IMLog.i("ReplyInputManager", StringBuilderCache.release(sb2));
            String string2 = spannableString.toString();
            IMUser iMUser3 = c1728590uyULIZ.LIZJ;
            if (iMUser3 != null) {
                uid2 = iMUser3.getUid();
            }
            C1717130ug0 c1717130ug0 = new C1717130ug0(string2, uid2, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717130ug0, 0, spannableString.length(), 33);
            c1717130ug0.LJII(new Range(spannableString.getSpanStart(c1717130ug0), spannableString.getSpanEnd(c1717130ug0)));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((Object) spannableString);
            sb3.append(emojiText);
            c1728590uyULIZ.LJ(StringBuilderCache.release(sb3), CollectionsKt__CollectionsJVMKt.listOf(c1717130ug0), message, z, z2, z3, emojiText, c1728650uya);
            return;
        }
        String string3 = new SpannableString("").toString();
        IMUser iMUser4 = c1728590uyULIZ.LIZJ;
        if (iMUser4 != null) {
            uid2 = iMUser4.getUid();
        }
        c1728590uyULIZ.LJ(emojiText, CollectionsKt__CollectionsJVMKt.listOf(new C1717130ug0(string3, uid2, 0)), message, z, z2, z3, emojiText, c1728650uya);
    }

    @Override // X.InterfaceC1732160v4F
    public final void LJ(String emojiText, boolean z) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        IMLog2.LJIIJ(IMModuleTag.FEED, "replyFromKeyBoardFragment ", null);
        C1732120v4B c1732120v4B = new C1732120v4B();
        c1732120v4B.LIZ = emojiText;
        c1732120v4B.LIZJ = false;
        c1732120v4B.LIZLLL = false;
        c1732120v4B.LJ = z;
        c1732120v4B.LJFF = new ALambdaS918S0100000_34(this, 763);
        c1732120v4B.LJI = null;
        LJIJJ(c1732120v4B.LIZ());
    }

    @Override // X.InterfaceC1056670dUk
    public final void LLJJJJJIL(BusinessType businessType, String s) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(s, "s");
        Aweme awemeLJIIJJI = LJIIJJI();
        List<C892203Tx> list = null;
        if (awemeLJIIJJI != null && awemeLJIIJJI.getAid() != null && !TextUtils.isEmpty(s)) {
            try {
                list = (List) new Gson().fromJson(s, new TypeToken<List<? extends C892203Tx>>() { // from class: X.0v45
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.f.IMDetailFeedContextImpl", "ocal1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!CollectionUtils.isEmpty(list)) {
                Intrinsics.checkNotNull(list);
                for (C892203Tx c892203Tx : list) {
                    if (c892203Tx != null && !TextUtils.isEmpty(c892203Tx.LIZ())) {
                        ((Set) this.f10639m.getValue()).add(c892203Tx.LIZ());
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1732160v4F
    public final void LIZLLL(String emojiText, List list) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replyFromKeyBoardFragment mentionSpans size ");
        Fragment fragmentP = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1732120v4B c1732120v4B = new C1732120v4B();
        c1732120v4B.LIZ = emojiText;
        c1732120v4B.LIZIZ = list;
        c1732120v4B.LIZJ = false;
        c1732120v4B.LIZLLL = false;
        c1732120v4B.LJ = false;
        c1732120v4B.LJFF = new ALambdaS918S0100000_34(this, 764);
        C1732130v4C c1732130v4CLIZ = c1732120v4B.LIZ();
        Aweme awemeLJIIJJI = LJIIJJI();
        Message messageLJIIL = LJIIL();
        if (awemeLJIIJJI == null || messageLJIIL == null) {
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "dp reply", null);
        C1732100v49 c1732100v49 = new C1732100v49();
        c1732100v49.LIZLLL = awemeLJIIJJI;
        c1732100v49.LJ = messageLJIIL;
        Intrinsics.checkNotNullParameter(LJIILL(), "value");
        String value = LJIILJJIL();
        Intrinsics.checkNotNullParameter(value, "value");
        c1732100v49.LJFF = value;
        String imPreviousPage = ((ImDetailFeedParam) this.j.LJJIL()).getImPreviousPage();
        if (imPreviousPage == null) {
            imPreviousPage = "";
        }
        c1732100v49.LJII = imPreviousPage;
        String cid = LJIIJ();
        Intrinsics.checkNotNullParameter(cid, "cid");
        c1732100v49.LIZJ = cid;
        c1732100v49.LIZ = LJIILIIL();
        c1732100v49.LIZIZ = LJIIZILJ();
        c1732100v49.LJI = ((ImDetailFeedParam) this.j.LJJIL()).getChatType();
        c1732100v49.LJIIIIZZ = LJIJI();
        c1732100v49.LJIIIZ = LJI();
        c1732100v49.LJIIJJI = c1732130v4CLIZ.LJI;
        c1732100v49.LJIIJ = new ALambdaS559S0200000_34(c1732130v4CLIZ, this, 72);
        Context contextLJIIIZ = LJIIIZ();
        InterfaceC1659530tB6 feedContextNullable = this.j.getFeedContextNullable();
        if (feedContextNullable != null) {
            fragmentP = feedContextNullable.getFragmentP();
        }
        c1732100v49.LIZ((FragmentActivity) contextLJIIIZ, fragmentP).LIZLLL(c1732130v4CLIZ.LIZ, c1732130v4CLIZ.LIZJ, c1732130v4CLIZ.LIZLLL, c1732130v4CLIZ.LJ, c1732130v4CLIZ.LIZIZ);
    }
}
