package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0FF8;
import X.C0G0H;
import X.C0MFG;
import X.C0MFH;
import X.C0MGX;
import X.C0MHB;
import X.C0MHN;
import X.C0MK6;
import X.C0MLN;
import X.C0MXR;
import X.C0MZ8;
import X.C10838045p;
import X.C1723450uqC;
import X.C1731240v2l;
import X.C1732430v4g;
import X.C1754270vdu;
import X.C1853250yDY;
import X.C20433414qf;
import X.C20456814uR;
import X.C319320CWx;
import X.C559020LpR;
import X.C569700MFx;
import X.InterfaceC581950MlK;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherStatusEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.abtest.NewShootSendUpdateEventSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.widget.AvatarCollectionLayout;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS231S1100000_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class NewShootTogetherCellUI extends AbsCellUI<NewShootTogetherState> {
    public static final int COVER_HEIGHT;
    public static final int COVER_WIDTH;
    public static final C569700MFx Companion = new Object() { // from class: X.0MFx
    };
    public NewShootTogetherContent content;
    public Message currentMessage;
    public View duoshanTagView;
    public boolean isBottomTvShown;
    public boolean isSelfMessage;
    public C0MK6 itemData;
    public View mainContentView;
    public FrameLayout maskingLayer;
    public ImageView maskingLayerIcon;
    public DuxTextView participantContentView;
    public AvatarCollectionLayout participantsAvatarQueue;
    public SmartImageView pictureIv;
    public DuxTextView shootTogetherBtn;
    public DuxTextView titleTv;
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 542));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 541));
    public HashSet<String> needUpdateAvatarUidSet = new HashSet<>();
    public final Lazy provider$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 546));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    private final C0MLN getProvider() {
        return (C0MLN) this.provider$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(NewShootTogetherCellLogic.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        ShootTogetherContent shootTogetherContent;
        StyleInfo styleInfo;
        super.onAttachedToWindow();
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 != null && (shootTogetherContent = (ShootTogetherContent) c0mk6.LIZIZ) != null && (styleInfo = shootTogetherContent.getStyleInfo()) != null && styleInfo.showDuoShan()) {
            C559020LpR.LJI("new_year_group_ai_photo_maya_message_card");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0MFx] */
    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        COVER_WIDTH = eCDensityUtil.getDp(168);
        COVER_HEIGHT = eCDensityUtil.getDp(139);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void jumpToDuosan() {
        ShootTogetherContent shootTogetherContent;
        StyleInfo styleInfo;
        String jumpSchema;
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 != null && this.mainContentView != null && (shootTogetherContent = (ShootTogetherContent) c0mk6.LIZIZ) != null && (styleInfo = shootTogetherContent.getStyleInfo()) != null && (jumpSchema = styleInfo.getJumpSchema()) != null) {
            InterfaceC581950MlK mHolderContext = getMHolderContext();
            C0MFG c0mfg = C0MFH.m1;
            ALambdaS231S1100000_13 aLambdaS231S1100000_13 = new ALambdaS231S1100000_13(this, jumpSchema, 1);
            c0mfg.getClass();
            mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS231S1100000_13));
        }
    }

    public final void remindFriendToParticipate() {
        String conversationId;
        boolean zIsGroupChat;
        C0MLN provider;
        Message message;
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 == null) {
            return;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0MK6 c0mk62 = this.itemData;
        if (c0mk62 != null && (message = c0mk62.LIZ) != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null) {
            zIsGroupChat = conversationLJII.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        C0MLN provider2 = getProvider();
        if (provider2 != null) {
            provider2.LIZJ(c0mk6.LIZ, true);
        }
        if (zIsGroupChat && (provider = getProvider()) != null) {
            provider.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void shareShootCardToFriend() {
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 == null) {
            return;
        }
        Context context = getItemView().getContext();
        if (context instanceof FragmentActivity) {
            C1754270vdu.LJFF().LJJJIL((Activity) context);
            ImTask.callInBackground("NewShootTogetherViewHolder_shareShootCardToFriend", new Callable() { // from class: X.0MFu
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1754270vdu.LJFF().LJJJ();
                    return Unit.INSTANCE;
                }
            });
            C1731240v2l.LJFF(context, (BaseContent) c0mk6.LIZIZ, c0mk6.LIZ, "click_group_photo_detail", null, 16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendShootUpdateEventToSireCell() {
        NewShootTogetherContent newShootTogetherContent;
        long msgId;
        Message message;
        Message message2;
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 != null && c0mk6.LIZIZ != 0) {
            boolean zIsSelf = false;
            if (((Number) NewShootSendUpdateEventSettings.LIZ.getValue()).intValue() == 1) {
                C0MK6 c0mk62 = this.itemData;
                if (c0mk62 != null) {
                    newShootTogetherContent = (NewShootTogetherContent) c0mk62.LIZIZ;
                } else {
                    newShootTogetherContent = null;
                }
                Intrinsics.checkNotNull(newShootTogetherContent);
                C0MK6 c0mk63 = this.itemData;
                if (c0mk63 != null && (message2 = c0mk63.LIZ) != null) {
                    msgId = message2.getMsgId();
                } else {
                    msgId = 0;
                }
                C0MK6 c0mk64 = this.itemData;
                if (c0mk64 != null && (message = c0mk64.LIZ) != null) {
                    zIsSelf = message.isSelf();
                }
                EventBusWrapper.post(new NewShootTogetherStatusEvent(newShootTogetherContent, msgId, zIsSelf));
            }
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final UrlModel createUrlModel(EncryptUrlModel encryptUrlModel) {
        if (encryptUrlModel == null) {
            return null;
        }
        return C0MGX.LJ(EncryptUrlModel.convert(encryptUrlModel, "medium"), "");
    }

    private final void updateTitle(Integer num) {
        DuxTextView duxTextView;
        boolean zIsSelf;
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 != null && c0mk6.LIZIZ != 0 && (duxTextView = this.titleTv) != null) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            Message message = c0mk6.LIZ;
            if (message != null) {
                zIsSelf = message.isSelf();
            } else {
                zIsSelf = false;
            }
            duxTextView.setText(ShootTogetherHelper.LJII(num, zIsSelf));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            initViewRefs(contentView);
        } else {
            initViewRefs(getItemView());
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI$bindParticipantsAvatarQueue$1", f = "NewShootTogetherCellLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI$bindParticipantsAvatarQueue$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<String> $uidList;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NewShootTogetherCellUI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, NewShootTogetherCellUI newShootTogetherCellUI, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uidList = list;
            this.this$0 = newShootTogetherCellUI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$uidList, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZJ = this.$uidList;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "NewShootTogetherViewHolder-onUserUpdate";
                MapModeKtxKt.runOnUiThread(obj2, 0L, new ALambdaS538S0200000_13((List) IMUserRepository.LJIJ(userRequestParam), (List<? extends IMUser>) this.this$0, (NewShootTogetherCellUI) 36));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        NewShootTogetherContent newShootTogetherContent;
        Intrinsics.checkNotNullParameter(event, "event");
        AvatarCollectionLayout avatarCollectionLayout = this.participantsAvatarQueue;
        if (avatarCollectionLayout != null && avatarCollectionLayout.getVisibility() == 0 && this.needUpdateAvatarUidSet.contains(event.LIZ)) {
            this.needUpdateAvatarUidSet.remove(event.LIZ);
            C0MK6 c0mk6 = this.itemData;
            if (c0mk6 != null) {
                newShootTogetherContent = (NewShootTogetherContent) c0mk6.LIZIZ;
            } else {
                newShootTogetherContent = null;
            }
            bindParticipantsAvatarQueue(newShootTogetherContent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateParticipantContent(Integer num) {
        DuxTextView duxTextView;
        int iIntValue;
        C0MK6 c0mk6 = this.itemData;
        if (c0mk6 != null && c0mk6.LIZIZ != 0 && (duxTextView = this.participantContentView) != null) {
            String strRelease = "已参与合照";
            if (num != null && num.intValue() == 0) {
                C0MK6 c0mk62 = this.itemData;
                Intrinsics.checkNotNull(c0mk62);
                T t2 = c0mk62.LIZIZ;
                Intrinsics.checkNotNull(t2);
                Integer playProgressDenominator = ((ShootTogetherContent) t2).getPlayProgressDenominator();
                int iIntValue2 = 0;
                if (playProgressDenominator != null) {
                    iIntValue = playProgressDenominator.intValue();
                } else {
                    iIntValue = 0;
                }
                C0MK6 c0mk63 = this.itemData;
                Intrinsics.checkNotNull(c0mk63);
                T t3 = c0mk63.LIZIZ;
                Intrinsics.checkNotNull(t3);
                Integer playProgressNumerator = ((ShootTogetherContent) t3).getPlayProgressNumerator();
                if (playProgressNumerator != null) {
                    iIntValue2 = playProgressNumerator.intValue();
                }
                int i = iIntValue - iIntValue2;
                if (i > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("已参与，还差 ");
                    sb.append(i);
                    sb.append(" 人");
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            duxTextView.setText(strRelease);
        }
    }

    public final void goToDetail(C0MK6 c0mk6) {
        C0MK6 c0mk62;
        List<Message> listEmptyList;
        if (this.mainContentView != null && !CommonExtKt.LJJJLL(getCurrentMessage()) && (c0mk62 = this.itemData) != null && c0mk62.LIZIZ != 0) {
            View view = this.mainContentView;
            Message currentMessage = getCurrentMessage();
            String strValueOf = String.valueOf(getCurrentMessage().getMsgId());
            AbstractC1714740uc9 messageModel = getMessageModel();
            SessionInfo mSessionInfo = getMSessionInfo();
            AdapterController<Message> adapterController = getAdapterController();
            if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1732430v4g.LJ(view, currentMessage, strValueOf, true, messageModel, mSessionInfo, listEmptyList, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindParticipantsAvatarQueue(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r12) {
        /*
            r11 = this;
            r7 = 0
            if (r12 == 0) goto Lb9
            boolean r0 = r12.isLoraTemplate()
            java.lang.String r6 = ""
            r5 = 10
            if (r0 == 0) goto L60
            java.util.List r0 = r12.getLoraUserInfo()
            if (r0 == 0) goto Lb9
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct r0 = (com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct) r0
            java.lang.String r0 = r0.getUserId()
            boolean r0 = r4.add(r0)
            if (r0 == 0) goto L21
            r3.add(r1)
            goto L21
        L3c:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r5)
            r2.<init>(r0)
            java.util.Iterator r1 = r3.iterator()
        L49:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct r0 = (com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct) r0
            java.lang.String r0 = r0.getUserId()
            if (r0 != 0) goto L5c
            r0 = r6
        L5c:
            r2.add(r0)
            goto L49
        L60:
            java.util.List r0 = r12.getUserInfo()
            if (r0 == 0) goto Lb9
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L74:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo) r0
            java.lang.Long r0 = r0.getUid()
            boolean r0 = r4.add(r0)
            if (r0 == 0) goto L74
            r3.add(r1)
            goto L74
        L8f:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r5)
            r2.<init>(r0)
            java.util.Iterator r1 = r3.iterator()
        L9c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo) r0
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto Lb5
        Lb4:
            r0 = r6
        Lb5:
            r2.add(r0)
            goto L9c
        Lb9:
            r2 = r7
        Lba:
            android.view.View r0 = r11.getItemView()
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            androidx.lifecycle.LifecycleOwner r0 = com.bytedance.dux.tools.ContextExtKt.getLifecycleOwner(r1)
            if (r0 == 0) goto Le1
            androidx.lifecycle.LifecycleCoroutineScope r5 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            if (r5 == 0) goto Le1
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI$bindParticipantsAvatarQueue$1 r8 = new com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI$bindParticipantsAvatarQueue$1
            r8.<init>(r2, r11, r7)
            r9 = 2
            r10 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI.bindParticipantsAvatarQueue(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent):void");
    }

    private final void initViewRefs(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.pictureIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_5_res_0x7f0a5331);
        this.participantsAvatarQueue = (AvatarCollectionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mah);
        this.shootTogetherBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mag);
        this.mainContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_7_res_0x7f0a5333);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_8_res_0x7f0a5334);
        this.participantContentView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.maj);
        this.duoshanTagView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_6_res_0x7f0a5332);
        this.maskingLayer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcm);
        this.maskingLayerIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcn);
        if (ABIMExperienceOptPart1.LJFF() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_7_res_0x7f0a5333)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_bg_shoot_together_new);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) ABIMExperienceOptPart1.LJIIL()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateShootTogetherBtnStatus(java.lang.Integer r8) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI.updateShootTogetherBtnStatus(java.lang.Integer):void");
    }

    private final void bindCoverComponentWhenExpire(NewShootTogetherContent newShootTogetherContent, boolean z) {
        bindCoverComponent(newShootTogetherContent, 4, z);
    }

    private final boolean checkIfExpire(Message message, NewShootTogetherContent newShootTogetherContent) {
        if (message != null && newShootTogetherContent != null) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            if (!ShootTogetherHelper.LJIILJJIL(message)) {
                Integer mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus();
                if (mixPhotosStatus != null && mixPhotosStatus.intValue() == 4) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1bb5, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int bindBottomTips(NewShootTogetherContent newShootTogetherContent, C0MK6 c0mk6) {
        String mixPhotoWaitGenerateText;
        String string;
        Long uid;
        int i = 0;
        this.isBottomTvShown = false;
        Integer mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus();
        if (mixPhotosStatus != null && mixPhotosStatus.intValue() == 3 && !CommonExtKt.LJJJLL(c0mk6.LIZ)) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            boolean zLIZIZ = C20456814uR.LIZIZ(c0mk6.LIZ);
            ShootTogetherContent shootTogetherContent = (ShootTogetherContent) c0mk6.LIZIZ;
            if (shootTogetherContent != null) {
                mixPhotoWaitGenerateText = shootTogetherContent.getMixPhotoWaitGenerateText();
            } else {
                mixPhotoWaitGenerateText = null;
            }
            ShootTogetherHelper.LJ(3, mixPhotoWaitGenerateText, zLIZIZ);
            List<CollaboratePhotosUserInfo> userInfo = newShootTogetherContent.getUserInfo();
            if (userInfo != null) {
                for (CollaboratePhotosUserInfo collaboratePhotosUserInfo : userInfo) {
                    if (collaboratePhotosUserInfo != null && (uid = collaboratePhotosUserInfo.getUid()) != null) {
                        string = uid.toString();
                    } else {
                        string = null;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        i++;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NewShootTogetherViewHolder, collaborateCount=");
            sb.append(i);
            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
            if (i > 0) {
                this.isBottomTvShown = true;
            }
        }
        return i;
    }

    private final void bindCover(NewShootTogetherContent newShootTogetherContent, C0MK6 c0mk6) {
        int iIntValue;
        int iIntValue2;
        String str;
        int iIntValue3 = 0;
        if (CommonExtKt.LJJJLL(c0mk6.LIZ)) {
            Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
            ShootTogetherHelper.LJIILLIIL("NewShootTogetherViewHolder, cracking img");
            SmartImageView smartImageView = this.pictureIv;
            if (smartImageView != null) {
                GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
                    hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(resources.getDimension(R.dimen.__res_0x7f070641)));
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER;
                frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                frescoLoadParams.LJI = eCDensityUtil.getDp(72);
                frescoLoadParams.LJFF = eCDensityUtil.getDp(72);
                if (this.isSelfMessage) {
                    str = "IMShootTogetherSend";
                } else {
                    str = "IMShootTogetherRecv";
                }
                frescoLoadParams.setCallerId(str);
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
            FrameLayout frameLayout = this.maskingLayer;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            ImageView imageView = this.maskingLayerIcon;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_ic_ai_group_photo_failed);
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null) {
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(ECDensityUtil.INSTANCE.getDp(10));
            GenericDraweeHierarchy hierarchy2 = smartImageView2.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setRoundingParams(roundingParamsFromCornersRadius);
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewShootTogetherViewHolder, mixPhotosStatus=");
        sb.append(newShootTogetherContent.getMixPhotosStatus());
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        Integer mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus();
        if (mixPhotosStatus == null) {
            return;
        }
        if (mixPhotosStatus.intValue() == 3) {
            Rect rect = new Rect();
            SmartImageView smartImageView3 = this.pictureIv;
            if (smartImageView3 != null && smartImageView3.getGlobalVisibleRect(rect)) {
                String conversationId = c0mk6.LIZ.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                ShootTogetherHelper.LJIJ(Long.valueOf(c0mk6.LIZ.getMsgId()), conversationId);
            }
            Integer mixPhotosStatus2 = newShootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus2 != null) {
                iIntValue3 = mixPhotosStatus2.intValue();
            }
            bindCoverComponent(newShootTogetherContent, iIntValue3, C20456814uR.LIZIZ(c0mk6.LIZ));
            FrameLayout frameLayout2 = this.maskingLayer;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(8);
            return;
        }
        if (mixPhotosStatus.intValue() == 0) {
            if (checkIfExpire(c0mk6.LIZ, newShootTogetherContent)) {
                bindCoverComponentWhenExpire(newShootTogetherContent, C20456814uR.LIZIZ(c0mk6.LIZ));
                FrameLayout frameLayout3 = this.maskingLayer;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                ImageView imageView2 = this.maskingLayerIcon;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setImageResource(R.drawable.im_ic_ai_group_photo_failed);
                return;
            }
            Integer mixPhotosStatus3 = newShootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus3 != null) {
                iIntValue3 = mixPhotosStatus3.intValue();
            }
            bindCoverComponent(newShootTogetherContent, iIntValue3, C20456814uR.LIZIZ(c0mk6.LIZ));
            FrameLayout frameLayout4 = this.maskingLayer;
            if (frameLayout4 == null) {
                return;
            }
            frameLayout4.setVisibility(8);
            return;
        }
        if (mixPhotosStatus.intValue() == 2) {
            Integer mixPhotosStatus4 = newShootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus4 != null) {
                iIntValue2 = mixPhotosStatus4.intValue();
            } else {
                iIntValue2 = 0;
            }
            bindCoverComponent(newShootTogetherContent, iIntValue2, C20456814uR.LIZIZ(c0mk6.LIZ));
            FrameLayout frameLayout5 = this.maskingLayer;
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(0);
            }
            ImageView imageView3 = this.maskingLayerIcon;
            if (imageView3 == null) {
                return;
            }
            imageView3.setImageResource(R.drawable.im_ic_ai_group_photo_failed);
            return;
        }
        if (mixPhotosStatus.intValue() == 1) {
            Integer mixPhotosStatus5 = newShootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus5 != null) {
                iIntValue = mixPhotosStatus5.intValue();
            } else {
                iIntValue = 0;
            }
            bindCoverComponent(newShootTogetherContent, iIntValue, C20456814uR.LIZIZ(c0mk6.LIZ));
            FrameLayout frameLayout6 = this.maskingLayer;
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(0);
            }
            ImageView imageView4 = this.maskingLayerIcon;
            if (imageView4 == null) {
                return;
            }
            imageView4.setImageResource(R.drawable.im_ic_ai_group_photo_processing);
            return;
        }
        if (mixPhotosStatus.intValue() != 4) {
            return;
        }
        bindCoverComponentWhenExpire(newShootTogetherContent, C20456814uR.LIZIZ(c0mk6.LIZ));
        FrameLayout frameLayout7 = this.maskingLayer;
        if (frameLayout7 != null) {
            frameLayout7.setVisibility(0);
        }
        ImageView imageView5 = this.maskingLayerIcon;
        if (imageView5 == null) {
            return;
        }
        imageView5.setImageResource(R.drawable.im_ic_ai_group_photo_failed);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((NewShootTogetherState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (r9 != null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindCoverComponent(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r9, int r10, boolean r11) {
        /*
            r8 = this;
            com.bytedance.lighten.loader.SmartImageView r2 = r8.pictureIv
            if (r2 == 0) goto L8b
            com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LIZ
            X.0MFz r4 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LIZJ(r10)
            r6 = 0
            if (r9 == 0) goto L95
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r9.getResultCoverUrl()
            if (r0 == 0) goto L90
            java.lang.String r0 = r0.getSkey()
            if (r0 == 0) goto L8e
            int r0 = r0.length()
            if (r0 == 0) goto L8e
            if (r9 == 0) goto L8c
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r9.getResultCoverUrl()
        L25:
            com.ss.android.ugc.aweme.base.model.UrlModel r7 = r8.createUrlModel(r0)
        L29:
            if (r7 != 0) goto L45
            if (r9 == 0) goto L95
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r9.getStyleInfo()
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r7 = r0.getCoverImagePreviewUrl()
            if (r7 != 0) goto L45
            if (r9 == 0) goto L95
        L3b:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r9.getStyleInfo()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r7 = r0.getCoverImageUrlNew()
        L45:
            java.lang.String r1 = "cause_NewShootTogetherViewHolder"
            r5 = 72
            if (r7 == 0) goto L97
            X.0Ljf r3 = new X.0Ljf
            r3.<init>(r2)
            r3.LIZ(r1)
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r2 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            int r1 = r2.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LJI = r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            int r1 = r2.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LJFF = r1
            r0.setUrlModel(r7)
            int r1 = r4.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LJ = r1
            android.view.View r0 = r8.getItemView()
            android.content.Context r1 = r0.getContext()
            int r0 = r4.LIZIZ
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LJJIIZ = r1
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
        L8b:
            return
        L8c:
            r0 = r6
            goto L25
        L8e:
            if (r9 == 0) goto L95
        L90:
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r7 = r9.getResultCoverUrl()
            goto L29
        L95:
            r7 = r6
            goto L45
        L97:
            if (r9 == 0) goto La3
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r9.getStyleInfo()
            if (r0 == 0) goto La3
            java.lang.String r6 = r0.getCoverImageUrl()
        La3:
            X.0Ljf r3 = new X.0Ljf
            r3.<init>(r2)
            r3.LIZ(r1)
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r2 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            int r1 = r2.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LJI = r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            int r0 = r2.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r1 = r3.LIZ
            r1.LJFF = r0
            r1.LIZLLL = r6
            int r0 = r4.LIZIZ
            r1.LJ = r0
            android.view.View r0 = r8.getItemView()
            android.content.Context r1 = r0.getContext()
            int r0 = r4.LIZIZ
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LJJIIZ = r1
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI.bindCoverComponent(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent, int, boolean):void");
    }

    public void onBindState(NewShootTogetherState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MK6 c0mk6;
        Long lValueOf;
        Integer mixPhotosStatus;
        C0MXR<?> c0mxr2;
        StyleInfo styleInfo;
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MXR<?> c0mxr3 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MK6) {
            c0mk6 = (C0MK6) c0mxr;
        } else {
            c0mk6 = null;
        }
        this.itemData = c0mk6;
        Message msg$im_douyin_only_impl_release = state.getMsg$im_douyin_only_impl_release();
        Intrinsics.checkNotNull(msg$im_douyin_only_impl_release);
        setCurrentMessage(msg$im_douyin_only_impl_release);
        this.content = state.getContent$im_douyin_only_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewShootTogetherViewHolder, msgId=");
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            lValueOf = Long.valueOf(currentMessage.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        this.needUpdateAvatarUidSet.clear();
        NewShootTogetherContent newShootTogetherContent = this.content;
        if (newShootTogetherContent != null) {
            Integer mixPhotosStatus2 = newShootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus2 != null && mixPhotosStatus2.intValue() == 0 && checkIfExpire(getCurrentMessage(), newShootTogetherContent)) {
                mixPhotosStatus = 4;
            } else {
                mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus();
            }
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null) {
                c0mxr2 = cellInteractLIZ2.b;
            } else {
                c0mxr2 = null;
            }
            Intrinsics.checkNotNull(c0mxr2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherData");
            bindCover(newShootTogetherContent, (C0MK6) c0mxr2);
            CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
            if (cellInteractLIZ3 != null) {
                c0mxr3 = cellInteractLIZ3.b;
            }
            Intrinsics.checkNotNull(c0mxr3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherData");
            bindBottomTips(newShootTogetherContent, (C0MK6) c0mxr3);
            updateTitle(mixPhotosStatus);
            bindParticipantsAvatarQueue(newShootTogetherContent);
            updateParticipantContent(mixPhotosStatus);
            updateShootTogetherBtnStatus(mixPhotosStatus);
            sendShootUpdateEventToSireCell();
            View view = this.duoshanTagView;
            boolean z = false;
            if (view != null) {
                StyleInfo styleInfo2 = newShootTogetherContent.getStyleInfo();
                if (styleInfo2 != null && styleInfo2.showDuoShan()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view.setVisibility(i2);
            }
            getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
            View view2 = this.mainContentView;
            if (view2 != null) {
                StyleInfo styleInfo3 = newShootTogetherContent.getStyleInfo();
                if (styleInfo3 != null && styleInfo3.showDuoShan()) {
                    z = true;
                }
                if (z && (styleInfo = newShootTogetherContent.getStyleInfo()) != null && styleInfo.getJumpSchema() != null && ((mixPhotosStatus == null || mixPhotosStatus.intValue() != 3) && PlatformAbility.LIZIZ.getApplication().getAppId() != 1349)) {
                    jumpToDuosan();
                    return;
                }
                Integer mixPhotosStatus3 = newShootTogetherContent.getMixPhotosStatus();
                if (mixPhotosStatus3 != null) {
                    if (mixPhotosStatus3.intValue() == 3) {
                        InterfaceC581950MlK mHolderContext = getMHolderContext();
                        C0MFG c0mfg = C0MFH.m1;
                        ALambdaS589S0200000_13 aLambdaS589S0200000_13 = new ALambdaS589S0200000_13(this, view2, 8);
                        c0mfg.getClass();
                        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS589S0200000_13));
                        return;
                    }
                    if (mixPhotosStatus3.intValue() == 0 || mixPhotosStatus3.intValue() == 1 || mixPhotosStatus3.intValue() == 4 || mixPhotosStatus3.intValue() == 2) {
                        InterfaceC581950MlK mHolderContext2 = getMHolderContext();
                        C0MFG c0mfg2 = C0MFH.m1;
                        ALambdaS589S0200000_13 aLambdaS589S0200000_132 = new ALambdaS589S0200000_13(this, view2, 9);
                        c0mfg2.getClass();
                        mHolderContext2.LIZLLL(C0MFG.LIZ(aLambdaS589S0200000_132));
                        return;
                    }
                }
                InterfaceC581950MlK mHolderContext3 = getMHolderContext();
                C0MFG c0mfg3 = C0MFH.m1;
                ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 63);
                c0mfg3.getClass();
                mHolderContext3.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
            }
        }
    }

    public final void invokeClickListener(Message message, NewShootTogetherContent newShootTogetherContent, View view, Function0<Unit> function0) {
        Integer mixPhotosStatus;
        String conversationId;
        String conversationId2;
        Long lValueOf;
        String conversationId3;
        Long lValueOf2;
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (newShootTogetherContent != null) {
            mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus();
        } else {
            mixPhotosStatus = null;
        }
        if (shootTogetherHelper.LIZIZ(message, mixPhotosStatus)) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII != null) {
                boolean zIsGroupChat = conversationLJII.isGroupChat();
                String conversationId4 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId4, "getConversationId(...)");
                shootTogetherHelper.getClass();
                if (ShootTogetherHelper.LJIIJ(conversationId4, zIsGroupChat, true, true)) {
                    SessionInfo mSessionInfo = getMSessionInfo();
                    if (mSessionInfo != null && mSessionInfo.isThreadRoot()) {
                        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NewShootTogetherViewHolder, isThreadRoot, cid = ");
                        if (message != null) {
                            conversationId3 = message.getConversationId();
                        } else {
                            conversationId3 = null;
                        }
                        sb.append(conversationId3);
                        sb.append(", msgID = ");
                        if (message != null) {
                            lValueOf2 = Long.valueOf(message.getMsgId());
                        } else {
                            lValueOf2 = null;
                        }
                        sb.append(lValueOf2);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NewShootTogetherViewHolder, isChatAvailable = false, cid = ");
            if (message != null) {
                conversationId2 = message.getConversationId();
            } else {
                conversationId2 = null;
            }
            sb2.append(conversationId2);
            sb2.append(", msgID = ");
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void joinShoot(boolean z, Function0<Unit> function0, String str, Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse> triple) {
        FragmentActivity fragmentActivity;
        Long lValueOf;
        NewShootTogetherContent newShootTogetherContent;
        Integer mixPhotosStatus;
        String mixStyle;
        String loraTaskId;
        String styleType;
        Long playID;
        Context context = getItemView().getContext();
        Integer playProgressDenominator = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C0MK6 c0mk6 = this.itemData;
            if (c0mk6 == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, "当前合照不可继续参与", null, null, 0, false, null, false, 252, null);
                return;
            }
            ShootTogetherContent shootTogetherContent = (ShootTogetherContent) c0mk6.LIZIZ;
            if (shootTogetherContent == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, "当前合照不可继续参与", null, null, 0, false, null, false, 252, null);
                return;
            }
            if (shootTogetherContent.getPlayID() != null && ((playID = shootTogetherContent.getPlayID()) == null || playID.longValue() != 0)) {
                lValueOf = shootTogetherContent.getPlayID();
            } else {
                lValueOf = Long.valueOf(c0mk6.LIZ.getMsgId());
            }
            Object contentObj = c0mk6.LIZ.getContentObj();
            if (contentObj instanceof NewShootTogetherContent) {
                newShootTogetherContent = (NewShootTogetherContent) contentObj;
            } else {
                newShootTogetherContent = null;
            }
            int iLIZ = 1;
            boolean zIsSupportMultiLoraPortraitManager = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isSupportMultiLoraPortraitManager();
            if (z && !zIsSupportMultiLoraPortraitManager) {
                IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rejoin failed, supportMultiLora = ");
                sb.append(zIsSupportMultiLoraPortraitManager);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            if (newShootTogetherContent != null && (mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus()) != null && mixPhotosStatus.intValue() == 0) {
                C0MHB c0mhb = new C0MHB(fragmentActivity);
                c0mhb.LIZIZ = "chat";
                c0mhb.LIZJ = "click_group_photo_card";
                c0mhb.LJ = c0mk6.LIZ.getConversationId();
                AIGroupItem aIGroupItem = new AIGroupItem();
                aIGroupItem.setStyleId(String.valueOf(shootTogetherContent.getMixStyle()));
                Integer playProgressDenominator2 = shootTogetherContent.getPlayProgressDenominator();
                if (playProgressDenominator2 != null) {
                    aIGroupItem.setMemberCount(playProgressDenominator2.intValue());
                }
                StyleInfo styleInfo = shootTogetherContent.getStyleInfo();
                if (styleInfo != null && (styleType = styleInfo.getStyleType()) != null) {
                    iLIZ = C0G0H.LIZ(styleType);
                }
                aIGroupItem.setType(iLIZ);
                c0mhb.LJFF = aIGroupItem;
                if (triple != null) {
                    AiPortraitModelListResponse third = triple.getThird();
                    if (third != null) {
                        c0mhb.LJIILLIIL.put("lora_model_list_info", third);
                    }
                    AiPortraitModelStruct first = triple.getFirst();
                    if (first != null) {
                        c0mhb.LJIILLIIL.put("lora_default_model_info", first);
                    }
                }
                if (str != null) {
                    c0mhb.LIZLLL = str;
                }
                c0mhb.LJIIJJI = lValueOf;
                if (newShootTogetherContent != null) {
                    mixStyle = newShootTogetherContent.getMixStyle();
                } else {
                    mixStyle = null;
                }
                c0mhb.LJIILIIL = mixStyle;
                if (newShootTogetherContent != null) {
                    loraTaskId = newShootTogetherContent.getLoraTaskId();
                } else {
                    loraTaskId = null;
                }
                c0mhb.LJIIIIZZ = loraTaskId;
                if (newShootTogetherContent != null) {
                    playProgressDenominator = newShootTogetherContent.getPlayProgressDenominator();
                }
                c0mhb.LJIIL = playProgressDenominator;
                new C0MHN(c0mhb, new C319320CWx(z, function0)).LIZLLL();
                return;
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, "当前合照不可继续参与", null, null, 0, false, null, false, 252, null);
        }
    }
}
