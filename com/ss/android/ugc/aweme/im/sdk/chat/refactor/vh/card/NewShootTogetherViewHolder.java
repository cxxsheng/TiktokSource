package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card;

import X.AbstractC1714740uc9;
import X.C0MK6;
import X.C0MLN;
import X.C10838045p;
import X.C1723450uqC;
import X.C1853250yDY;
import X.C20433414qf;
import X.C559020LpR;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.AvatarCollectionLayout;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewShootTogetherViewHolder extends BasicViewHolder<C0MK6> {
    public final AbstractC1714740uc9 M4;
    public final AdapterController<Message> N4;
    public SmartImageView O4;
    public DuxTextView P4;
    public AvatarCollectionLayout Q4;
    public DuxTextView R4;
    public DuxTextView S4;
    public View T4;
    public View U4;
    public final HashSet<String> V4;
    public FrameLayout W4;
    public ImageView X4;
    public final C0MLN Y4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        eCDensityUtil.getDp(168);
        eCDensityUtil.getDp(139);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        ShootTogetherContent shootTogetherContent;
        StyleInfo styleInfo;
        super.onAttachedToWindow();
        T t2 = this.v2;
        if (t2 != 0 && (shootTogetherContent = (ShootTogetherContent) t2.LIZIZ) != null && (styleInfo = shootTogetherContent.getStyleInfo()) != null && styleInfo.showDuoShan()) {
            C559020LpR.LJI("new_year_group_ai_photo_maya_message_card");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            r4(view);
            return;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        r4(itemView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewShootTogetherViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.V4 = new HashSet<>();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.Y4 = (C0MLN) InjectionViewModelKt.LIZIZ(context, "long_click_data_provider");
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.N4 = (AdapterController) InjectionViewModelKt.LIZIZ(context2, "DelegateAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void onUserUpdate(C1853250yDY event) {
        NewShootTogetherContent newShootTogetherContent;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onUserUpdate(event);
        AvatarCollectionLayout avatarCollectionLayout = this.Q4;
        if (avatarCollectionLayout != null && avatarCollectionLayout.getVisibility() == 0 && this.V4.contains(event.LIZ)) {
            this.V4.remove(event.LIZ);
            T t2 = this.v2;
            if (t2 != 0) {
                newShootTogetherContent = (NewShootTogetherContent) t2.LIZIZ;
            } else {
                newShootTogetherContent = null;
            }
            p4(newShootTogetherContent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p4(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r12) {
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
            android.view.View r0 = r11.itemView
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            androidx.lifecycle.LifecycleOwner r0 = com.bytedance.dux.tools.ContextExtKt.getLifecycleOwner(r1)
            if (r0 == 0) goto Ldf
            androidx.lifecycle.LifecycleCoroutineScope r5 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            if (r5 == 0) goto Ldf
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1 r8 = new com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1
            r8.<init>(r2, r11, r7)
            r9 = 2
            r10 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder.p4(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent):void");
    }

    public final void r4(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.O4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_5_res_0x7f0a5331);
        this.Q4 = (AvatarCollectionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mah);
        this.S4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mag);
        this.T4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_7_res_0x7f0a5333);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_8_res_0x7f0a5334);
        this.R4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.maj);
        this.U4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_6_res_0x7f0a5332);
        this.W4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcm);
        this.X4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcn);
        if (ABIMExperienceOptPart1.LJFF() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_7_res_0x7f0a5333)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_bg_shoot_together_new);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) ABIMExperienceOptPart1.LJIIL()));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFr
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                NewShootTogetherContent newShootTogetherContent;
                boolean z2;
                Object contentObj = this.LJIIIZ.getContentObj();
                if (contentObj instanceof NewShootTogetherContent) {
                    newShootTogetherContent = (NewShootTogetherContent) contentObj;
                } else {
                    newShootTogetherContent = null;
                }
                if (newShootTogetherContent == null) {
                    return false;
                }
                String conversationId = this.LJIIIZ.getConversationId();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                if (!newShootTogetherContent.isLoraTemplate() || !newShootTogetherContent.isCurrentUserSponsor()) {
                    return false;
                }
                ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
                if (!ShootTogetherHelper.LJIJJ()) {
                    return false;
                }
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Intrinsics.checkNotNull(conversationId);
                if (!ShootTogetherHelper.LJIIJ(conversationId, z2, false, true)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final boolean q4(Message message, NewShootTogetherContent newShootTogetherContent) {
        if (message != null) {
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r9, int r10) {
        /*
            r8 = this;
            com.bytedance.lighten.loader.SmartImageView r3 = r8.O4
            if (r3 == 0) goto L81
            com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LIZ
            X.0MFz r2 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LIZJ(r10)
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r9.getResultCoverUrl()
            r5 = 0
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getSkey()
            if (r0 == 0) goto L8f
            int r0 = r0.length()
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r1 = r9.getResultCoverUrl()
            if (r1 == 0) goto L31
            java.lang.String r0 = "medium"
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel.convert(r1, r0)
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.base.model.UrlModel r7 = X.C0MGX.LJ(r1, r0)
        L2f:
            if (r7 != 0) goto L3d
        L31:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r9.getStyleInfo()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r7 = r0.getCoverImagePreviewUrl()
            if (r7 == 0) goto L82
        L3d:
            java.lang.String r1 = "cause_NewShootTogetherViewHolder"
            r6 = 72
            if (r7 == 0) goto L94
            X.0Ljf r4 = new X.0Ljf
            r4.<init>(r3)
            r4.LIZ(r1)
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r3 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            int r1 = r3.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r4.LIZ
            r0.LJI = r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            int r1 = r3.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r4.LIZ
            r0.LJFF = r1
            r0.setUrlModel(r7)
            int r1 = r2.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r4.LIZ
            r0.LJ = r1
            android.view.View r0 = r8.itemView
            android.content.Context r1 = r0.getContext()
            int r0 = r2.LIZIZ
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r4.LIZ
            r0.LJJIIZ = r1
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
        L81:
            return
        L82:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r9.getStyleInfo()
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r7 = r0.getCoverImageUrlNew()
            goto L3d
        L8d:
            r7 = r5
            goto L3d
        L8f:
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r7 = r9.getResultCoverUrl()
            goto L2f
        L94:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r9.getStyleInfo()
            if (r0 == 0) goto L9e
            java.lang.String r5 = r0.getCoverImageUrl()
        L9e:
            X.0Ljf r4 = new X.0Ljf
            r4.<init>(r3)
            r4.LIZ(r1)
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r3 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            int r1 = r3.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r4.LIZ
            r0.LJI = r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            int r0 = r3.getDp(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r1 = r4.LIZ
            r1.LJFF = r0
            r1.LIZLLL = r5
            int r0 = r2.LIZIZ
            r1.LJ = r0
            android.view.View r0 = r8.itemView
            android.content.Context r1 = r0.getContext()
            int r0 = r2.LIZIZ
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r4.LIZ
            r0.LJJIIZ = r1
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder.o4(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x057f  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r15, int r16, java.util.List r17) {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    public final void s4(Message message, NewShootTogetherContent newShootTogetherContent, View view, Function0<Unit> function0) {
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
                    SessionInfo sessionInfo = this.n4;
                    if (sessionInfo != null && sessionInfo.isThreadRoot()) {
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
}
