package com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.viewholder;

import X.AbstractC1081950e9W;
import X.C0MR5;
import X.C0MS0;
import X.C0MYV;
import X.C1033410ctE;
import X.C1081970e9Y;
import X.C1081990e9a;
import X.C1435805cv;
import X.C15NY;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1841960xvL;
import X.C1846190y2A;
import X.C1848800y6N;
import X.C1849310y7C;
import X.C1855070yGU;
import X.C1858640yMF;
import X.C20553215Nv;
import X.C21594819Wl;
import X.InterfaceC1082350eAA;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS315S0100000_24;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.viewholder.SharePanelHeadViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SharePanelHeadViewHolder extends AbstractC1081950e9W {
    public static final /* synthetic */ int r = 0;
    public final DmtTextView d;
    public final AvatarImageView e;
    public final ImageView f;
    public final DmtTextView g;
    public final ImageView h;
    public boolean i;
    public boolean j;
    public Triple<Boolean, String, Boolean> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10866m;
    public SpannableStringBuilder n;
    public InterfaceC1861020yQ5 o;
    public final Function1<? super Integer, Unit> p;
    public final C1081970e9Y q;

    @Override // X.AbstractC1081950e9W
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = true;
        k2();
    }

    public final void l2() {
        String strRelease;
        String displayName = null;
        if (this.i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114930));
            sb.append(',');
            IMContact iMContact = this.b;
            if (iMContact != null) {
                displayName = iMContact.getDisplayName();
            }
            sb.append(displayName);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            IMContact iMContact2 = this.b;
            if (iMContact2 != null) {
                displayName = iMContact2.getDisplayName();
            }
            sb2.append(displayName);
            sb2.append(',');
            sb2.append((Object) this.g.getText());
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateAccessibility ");
        sb3.append(strRelease);
        IMLog.LIZ(StringBuilderCache.release(sb3));
        ViewCompat.setImportantForAccessibility(this.e, 2);
        ViewCompat.setImportantForAccessibility(this.d, 2);
        ViewCompat.setImportantForAccessibility(this.g, 2);
        C1435805cv.LIZJ(this.itemView, strRelease);
    }

    public final void k2() {
        Triple<Boolean, String, Boolean> triple;
        boolean z;
        IMUser iMUser;
        String uid;
        IMConversation iMConversation;
        String conversationId;
        if (this.j && (triple = this.k) != null) {
            if (triple.getThird().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                IMContact iMContact = this.b;
                if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && (conversationId = iMConversation.getConversationId()) != null && !this.c.LIZIZ().contains(conversationId)) {
                    Triple<Boolean, String, Boolean> triple2 = this.k;
                    Intrinsics.checkNotNull(triple2);
                    boolean zBooleanValue = triple2.getFirst().booleanValue();
                    Triple<Boolean, String, Boolean> triple3 = this.k;
                    Intrinsics.checkNotNull(triple3);
                    C1848800y6N.LLFF("share_head_online_status_show", triple3.getSecond(), conversationId, true, zBooleanValue);
                    this.c.LIZIZ().add(conversationId);
                    return;
                }
                return;
            }
            IMContact iMContact2 = this.b;
            if (!(iMContact2 instanceof IMUser) || (iMUser = (IMUser) iMContact2) == null || (uid = iMUser.getUid()) == null || this.c.LIZIZ().contains(uid)) {
                return;
            }
            Triple<Boolean, String, Boolean> triple4 = this.k;
            Intrinsics.checkNotNull(triple4);
            boolean zBooleanValue2 = triple4.getFirst().booleanValue();
            Triple<Boolean, String, Boolean> triple5 = this.k;
            Intrinsics.checkNotNull(triple5);
            C1848800y6N.LLFF("share_head_online_status_show", triple5.getSecond(), uid, false, zBooleanValue2);
            this.c.LIZIZ().add(uid);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    public final void o2() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select: ");
        sb.append(this.i);
        sb.append(", panelSelected: ");
        sb.append(false);
        sb.append(", active: ");
        sb.append(this.f10866m);
        IMLog.LIZIZ("SharePanelHeadViewHolder", StringBuilderCache.release(sb));
        if (this.i) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ImageView imageView = this.h;
                imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.im_ic_selected_red));
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            this.h.setScaleType(ImageView.ScaleType.FIT_XY);
            this.h.setVisibility(0);
            Integer num = this.a.LIZIZ.LIZ.LIZLLL;
            if (num != null) {
                int iIntValue = num.intValue();
                Drawable background = this.h.getBackground();
                Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0MYV.LIZIZ(ImResUtilKt.getColor(context, iIntValue), background);
            }
            m2(false);
            return;
        }
        if (this.f10866m) {
            this.h.setScaleType(ImageView.ScaleType.FIT_XY);
            m2(true);
        } else {
            m2(false);
        }
        this.h.setVisibility(8);
        CallScope callScope2 = new CallScope();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            ImageView imageView2 = this.h;
            imageView2.setImageDrawable(imageView2.getResources().getDrawable(R.drawable.im_ic_selected_red));
            callResult2.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        this.h.requestLayout();
    }

    public final void s2() {
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        boolean z = true;
        String toastContent = null;
        if (c1855070yGU.LIZJ().LJIIL(C1846190y2A.LIZ) && (c1855070yGU.LIZJ().LJII(this.b) || c1855070yGU.LIZJ().LJIIJ(this.b))) {
            this.n = c1855070yGU.ui().LJFF(this.b);
            IMContact iMContact = this.b;
            if (iMContact instanceof IMUser) {
                ((IMUser) iMContact).setIncentiveChat(true);
            } else if (iMContact instanceof IMConversation) {
                ((IMConversation) iMContact).setIncentiveChat(true);
            }
        } else {
            this.n = null;
            IMContact iMContact2 = this.b;
            if (iMContact2 instanceof IMUser) {
                ((IMUser) iMContact2).setIncentiveChat(false);
            } else if (iMContact2 instanceof IMConversation) {
                ((IMConversation) iMContact2).setIncentiveChat(false);
            }
        }
        IMContact iMContact3 = this.b;
        if (iMContact3 instanceof IMUser) {
            SharePanelViewModel sharePanelViewModel = this.c;
            Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            String secUid = iMContact3.getSecUid();
            sharePanelViewModel.getClass();
            Long lLJ = SharePanelViewModel.LJ(secUid);
            if (lLJ != null && lLJ.longValue() > 0) {
                Pair<Boolean, String> pairLJJIFFI = UserActiveStatusManager.LJJIFFI(lLJ.longValue());
                if (pairLJJIFFI.getFirst().booleanValue()) {
                    this.f10866m = true;
                    o2();
                } else {
                    this.f10866m = false;
                    o2();
                }
                String second = pairLJJIFFI.getSecond();
                if (second != null && second.length() != 0) {
                    this.g.setText(pairLJJIFFI.getSecond());
                    this.g.setVisibility(0);
                    InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.o;
                    if (interfaceC1861020yQ5 != null) {
                        interfaceC1861020yQ5.setViewVisibility(0);
                    }
                    this.p.invoke(1);
                } else {
                    this.g.setVisibility(8);
                    InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.o;
                    if (interfaceC1861020yQ52 != null) {
                        interfaceC1861020yQ52.setViewVisibility(8);
                    }
                    this.p.invoke(1);
                }
                p2(this.p, this.f10866m);
                this.k = new Triple<>(pairLJJIFFI.getFirst(), pairLJJIFFI.getSecond(), Boolean.FALSE);
                k2();
                return;
            }
            this.k = null;
            this.f10866m = false;
            o2();
            this.g.setVisibility(8);
            InterfaceC1861020yQ5 interfaceC1861020yQ53 = this.o;
            if (interfaceC1861020yQ53 != null) {
                interfaceC1861020yQ53.setViewVisibility(8);
            }
            this.p.invoke(1);
            p2(this.p, false);
            return;
        }
        if (!(iMContact3 instanceof IMConversation)) {
            return;
        }
        SharePanelViewModel sharePanelViewModel2 = this.c;
        Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
        String conversationId = ((IMConversation) iMContact3).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        sharePanelViewModel2.getClass();
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SHARE_PULL, conversationId);
        if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline()) {
            this.f10866m = true;
            o2();
        } else {
            this.f10866m = false;
            o2();
        }
        if (groupActiveInfoLJIIIZ != null && (toastContent = groupActiveInfoLJIIIZ.getToastContent()) != null && toastContent.length() != 0) {
            this.g.setVisibility(0);
            InterfaceC1861020yQ5 interfaceC1861020yQ54 = this.o;
            if (interfaceC1861020yQ54 != null) {
                interfaceC1861020yQ54.setViewVisibility(0);
            }
            this.g.setText(toastContent);
            this.p.invoke(1);
        } else {
            this.g.setVisibility(8);
            InterfaceC1861020yQ5 interfaceC1861020yQ55 = this.o;
            if (interfaceC1861020yQ55 != null) {
                interfaceC1861020yQ55.setViewVisibility(8);
            }
            this.p.invoke(1);
        }
        p2(this.p, this.f10866m);
        if (groupActiveInfoLJIIIZ == null) {
            return;
        }
        if (this.f.getVisibility() != 0) {
            z = false;
        }
        this.k = new Triple<>(Boolean.valueOf(z), toastContent, Boolean.TRUE);
        k2();
    }

    public final void i2(IMConversation iMConversation) {
        this.d.setVisibility(0);
        IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJJJJZI(iMConversation, this.d, this.a.LIZIZ.LIZ.LIZIZ, Boolean.FALSE);
    }

    public final void q2(boolean z) {
        this.i = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSelected: ");
        sb.append(z);
        IMLog.LIZIZ("SharePanelHeadViewHolder", StringBuilderCache.release(sb));
        o2();
    }

    public final void j2(IMUser iMUser) {
        CharSequence charSequenceLIZIZ;
        this.d.setVisibility(0);
        String strLJIILIIL = C1729700v0H.LJIILIIL(iMUser);
        DmtTextView dmtTextView = this.d;
        if (strLJIILIIL.length() == 0) {
            charSequenceLIZIZ = "";
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C0MS0.LIZIZ(strLJIILIIL));
            TextPaint paint = this.d.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            charSequenceLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder, paint, this.l, this.d.getMaxLines(), 0, 0);
        }
        dmtTextView.setText(charSequenceLIZIZ);
    }

    public final void m2(boolean z) {
        if (z) {
            Integer num = this.a.LIZIZ.LIZ.LIZLLL;
            if (num != null) {
                int iIntValue = num.intValue();
                Drawable background = this.f.getBackground();
                Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0MYV.LIZIZ(ImResUtilKt.getColor(context, iIntValue), background);
            }
            this.f.setVisibility(0);
            return;
        }
        this.f.setVisibility(8);
    }

    public final void p2(Function1<? super Integer, Unit> function1, boolean z) {
        String strLIZIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        IMContact iMContact = this.b;
        if (iMContact != null) {
            strLIZIZ = C1841960xvL.LIZIZ(iMContact);
        } else {
            strLIZIZ = null;
        }
        r2(this.n, 0, z, function1);
        if (strLIZIZ != null) {
            if (this.o == null) {
                this.o = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                StreakUIConfigParams.Companion.getClass();
                C1849310y7C c1849310y7C = new C1849310y7C();
                c1849310y7C.LIZ.setIconWidth(11);
                c1849310y7C.LIZ.setIconHeight(14);
                c1849310y7C.LIZ.setIcon2TextMargin(2);
                c1849310y7C.LIZ.setAdaptLargeFontMode(this.a.LIZIZ.LIZ.LIZIZ);
                c1849310y7C.LIZ.setTextSizeDp(11);
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZIZ, "more_share", false, c1849310y7C.LIZ, (WeakReference<InterfaceC1082350eAA>) new WeakReference(this.q));
                InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.o;
                if (interfaceC1861020yQ5 != null) {
                    interfaceC1861020yQ5.setViewVisibility(0);
                }
                if (platformAbility.getAccount().LJI()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.o;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.LIZ(c15ny);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0e9Y] */
    public SharePanelHeadViewHolder(View itemView, C1033410ctE sharePanelHeadContext) {
        boolean z;
        super(itemView, sharePanelHeadContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sharePanelHeadContext, "sharePanelHeadContext");
        this.l = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706c2);
        this.p = AFLambdaS365S0000000_12.get$arr$(440);
        this.q = new InterfaceC1082350eAA() { // from class: X.0e9Y
            @Override // X.InterfaceC1082350eAA
            public final void LIZ(int i, String str) {
                String strLIZIZ;
                IMContact iMContact = this.LIZ.b;
                if (iMContact != null) {
                    strLIZIZ = C1841960xvL.LIZIZ(iMContact);
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, str)) {
                    SharePanelHeadViewHolder sharePanelHeadViewHolder = this.LIZ;
                    sharePanelHeadViewHolder.r2(sharePanelHeadViewHolder.n, i, sharePanelHeadViewHolder.f10866m, sharePanelHeadViewHolder.p);
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bqe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kia);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.h = imageView2;
        this.p = new AObjectS315S0100000_24(this, 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS61S0100000_24(this, 97));
        SharePanelViewModel sharePanelViewModel = this.c;
        ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(itemView, this, 81);
        sharePanelViewModel.getClass();
        ((Set) sharePanelViewModel.k.getValue()).add(aLambdaS549S0200000_24);
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
        TimonTransmit.android_view_View_post(avatarImageView, new Runnable() { // from class: X.0e9X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.e, rect);
                int i = rect.bottom;
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                rect.bottom = i + ZoomUtils.LJ(context, 34.0d);
                this.a.itemView.setTouchDelegate(new TouchDelegate(rect, this.a.e));
            }
        });
        if (this.a.LIZIZ.LIZ.LIZIZ) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getShare().enableElderMode()) {
                if (dmtTextView != null) {
                    C1081990e9a.LIZ(dmtTextView, Float.valueOf(18.0f));
                }
                if (dmtTextView2 != null) {
                    C1081990e9a.LIZ(dmtTextView2, Float.valueOf(13.0f));
                }
                C1081990e9a.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 13);
                return;
            }
            C0MR5.LIZ(dmtTextView);
            C0MR5.LIZ(dmtTextView2);
            float f = platformAbility.getFont().getFontMode().LIZ;
            if (f == platformAbility.getFont().LIZLLL()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1081990e9a.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 13);
                if (avatarImageView != null) {
                    C1081990e9a.LIZIZ(avatarImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                }
                if (imageView != null) {
                    C1081990e9a.LIZIZ(imageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                }
                if (imageView2 == null) {
                    return;
                }
                C1081990e9a.LIZIZ(imageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                return;
            }
            if (f != platformAbility.getFont().LJ()) {
                return;
            }
            C1081990e9a.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 13);
            if (avatarImageView != null) {
                C1081990e9a.LIZIZ(avatarImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
            }
            if (imageView != null) {
                C1081990e9a.LIZIZ(imageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
            }
            if (imageView2 == null) {
                return;
            }
            C1081990e9a.LIZIZ(imageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(android.text.SpannableStringBuilder r14, int r15, boolean r16, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r17) {
        /*
            r13 = this;
            r6 = r14
            if (r6 != 0) goto L6
            if (r15 != 0) goto L6
            return
        L6:
            r12 = 0
            r2 = 1
            if (r6 == 0) goto L76
            if (r15 == 0) goto L17
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            java.lang.String r0 = " "
            r1.<init>(r0)
            android.text.SpannableStringBuilder r6 = r1.append(r6)
        L17:
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r13.b
            if (r1 == 0) goto L34
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
            java.lang.String r1 = r1.getUid()
        L25:
            if (r1 == 0) goto L34
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r13.c
            kotlin.Lazy r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            r0.remove(r1)
        L34:
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r13.b
            if (r0 == 0) goto L4b
            java.lang.String r1 = r0.getSecUid()
            if (r1 == 0) goto L4b
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r13.c
            kotlin.Lazy r0 = r0.A
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            r0.add(r1)
        L4b:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.g
            r0.setVisibility(r12)
            X.0yQ5 r0 = r13.o
            if (r0 == 0) goto L57
            r0.setViewVisibility(r12)
        L57:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = r17
            r1.invoke(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.g
            r0.setText(r6)
            return
        L66:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.im.service.model.IMConversation r1 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r1
            java.lang.String r1 = r1.getConversationId()
            goto L25
        L71:
            java.lang.String r1 = r1.getSingleId()
            goto L25
        L76:
            if (r16 == 0) goto Lcb
            android.text.SpannableStringBuilder r6 = new android.text.SpannableStringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " · "
            r1.append(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.g
            r7 = 0
            if (r0 == 0) goto La2
            java.lang.CharSequence r0 = r0.getText()
        L8c:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.<init>(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.g
            if (r0 == 0) goto L9e
            android.text.TextPaint r7 = r0.getPaint()
        L9e:
            int r8 = r13.l
            int r8 = r8 - r15
            goto La4
        La2:
            r0 = r7
            goto L8c
        La4:
            android.text.StaticLayout r5 = new android.text.StaticLayout     // Catch: java.lang.Exception -> Lb6
            android.text.Layout$Alignment r9 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.Exception -> Lb6
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> Lb6
            int r0 = r5.getLineCount()     // Catch: java.lang.Exception -> Lb6
            if (r0 != r2) goto Lcb
            goto L17
        Lb6:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.sha.pa.ada.v2.vie.sha171"
            java.lang.String r0 = "gtelin1cou"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.String r1 = "calculateTextWidth error"
            r0 = 14
            X.C559630LqQ.LJFF(r1, r12, r12, r12, r0)
            goto L17
        Lcb:
            java.lang.String r6 = ""
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.viewholder.SharePanelHeadViewHolder.r2(android.text.SpannableStringBuilder, int, boolean, kotlin.jvm.functions.Function1):void");
    }
}
