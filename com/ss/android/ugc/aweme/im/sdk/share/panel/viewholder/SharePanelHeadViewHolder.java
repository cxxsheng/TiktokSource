package com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder;

import X.AbstractC1081900e9R;
import X.C0MS0;
import X.C1081980e9Z;
import X.C1081990e9a;
import X.C1435805cv;
import X.C15NY;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1832570xgC;
import X.C1841960xvL;
import X.C1846190y2A;
import X.C1848800y6N;
import X.C1849310y7C;
import X.C1855070yGU;
import X.C1858640yMF;
import X.C20553215Nv;
import X.C21594819Wl;
import X.C775720UOh;
import X.InterfaceC1082000e9b;
import X.InterfaceC1082350eAA;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS315S0100000_24;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareRemoveAnimatorSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SharePanelHeadViewHolder extends AbstractC1081900e9R {
    public static final /* synthetic */ int z = 0;
    public final DmtTextView d;
    public final AvatarImageView e;
    public final ConstraintLayout f;
    public final ImageView g;
    public final DmtTextView h;
    public final ImageView i;
    public final FrameLayout j;
    public final ImageView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10867m;
    public boolean n;
    public Triple<Boolean, String, Boolean> o;
    public final int p;
    public final int q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public SpannableStringBuilder f10868t;
    public final ShareStatus u;
    public InterfaceC1861020yQ5 v;
    public final Function1<? super Integer, Unit> w;
    public final C1081980e9Z x;
    public volatile boolean y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ShareStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareStatus[] $VALUES;
        public static final ShareStatus SEND_STATE;

        public static EnumEntries<ShareStatus> getEntries() {
            return $ENTRIES;
        }

        public static ShareStatus[] values() {
            return (ShareStatus[]) $VALUES.clone();
        }

        static {
            ShareStatus shareStatus = new ShareStatus();
            SEND_STATE = shareStatus;
            ShareStatus[] shareStatusArr = {shareStatus};
            $VALUES = shareStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareStatusArr);
        }

        public static ShareStatus valueOf(String str) {
            return (ShareStatus) Enum.valueOf(ShareStatus.class, str);
        }
    }

    @Override // X.AbstractC1081900e9R
    public final Pair<View, List<View>> i2() {
        AvatarImageView avatarImageView = this.e;
        return new Pair<>(avatarImageView, CollectionsKt__CollectionsJVMKt.listOf(avatarImageView));
    }

    @Override // X.AbstractC1081900e9R
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        l2();
        if (PlatformAbility.LIZIZ.getCoin().LIZ()) {
            EventBusWrapper.register(this);
        }
    }

    public final void p2() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i = this.p;
            marginLayoutParams.width = i;
            marginLayoutParams.height = i;
            marginLayoutParams.setMarginEnd(this.q);
            int i2 = this.q;
            marginLayoutParams.rightMargin = i2;
            marginLayoutParams.bottomMargin = i2;
        }
        this.g.requestLayout();
    }

    public final void m2() {
        String strRelease;
        String displayName = null;
        if (this.f10867m) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114930));
            sb.append(',');
            IMContact iMContact = this.c;
            if (iMContact != null) {
                displayName = iMContact.getDisplayName();
            }
            sb.append(displayName);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            IMContact iMContact2 = this.c;
            if (iMContact2 != null) {
                displayName = iMContact2.getDisplayName();
            }
            sb2.append(displayName);
            sb2.append(',');
            sb2.append((Object) this.h.getText());
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateAccessibility ");
        sb3.append(strRelease);
        IMLog.LIZ(StringBuilderCache.release(sb3));
        ViewCompat.setImportantForAccessibility(this.e, 2);
        ViewCompat.setImportantForAccessibility(this.d, 2);
        ViewCompat.setImportantForAccessibility(this.h, 2);
        C1435805cv.LIZJ(this.itemView, strRelease);
    }

    public final void s2() {
        IMContact iMContact = this.c;
        if (iMContact == null) {
            return;
        }
        SharePanelViewModel sharePanelViewModel = this.a;
        if (sharePanelViewModel.w == SharePanelViewModel.ClickAction.SEND) {
            Intrinsics.checkNotNull(iMContact);
            if (((List) sharePanelViewModel.x.getValue()).contains(iMContact)) {
                this.l.setVisibility(0);
                this.d.setVisibility(8);
                this.h.setVisibility(8);
                this.k.setVisibility(8);
                this.j.setVisibility(8);
            } else {
                this.l.setVisibility(8);
                Drawable drawableTintDrawable = DrawableDslKt.tintDrawable(-1, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f082aac));
                ImageView imageView = this.k;
                if (imageView != null) {
                    imageView.setImageDrawable(drawableTintDrawable);
                }
                this.k.setVisibility(0);
                this.j.setVisibility(0);
            }
            o2(false);
            return;
        }
        this.l.setVisibility(8);
        this.k.setVisibility(8);
        this.j.setVisibility(8);
    }

    public final void l2() {
        Triple<Boolean, String, Boolean> triple;
        boolean z2;
        IMUser iMUser;
        String uid;
        IMConversation iMConversation;
        String conversationId;
        if (this.n && (triple = this.o) != null) {
            if (triple.getThird().booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                IMContact iMContact = this.c;
                if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && (conversationId = iMConversation.getConversationId()) != null && !this.a.LIZIZ().contains(conversationId)) {
                    Triple<Boolean, String, Boolean> triple2 = this.o;
                    Intrinsics.checkNotNull(triple2);
                    boolean zBooleanValue = triple2.getFirst().booleanValue();
                    Triple<Boolean, String, Boolean> triple3 = this.o;
                    Intrinsics.checkNotNull(triple3);
                    C1848800y6N.LLFF("share_head_online_status_show", triple3.getSecond(), conversationId, true, zBooleanValue);
                    this.a.LIZIZ().add(conversationId);
                    return;
                }
                return;
            }
            IMContact iMContact2 = this.c;
            if (!(iMContact2 instanceof IMUser) || (iMUser = (IMUser) iMContact2) == null || (uid = iMUser.getUid()) == null || this.a.LIZIZ().contains(uid)) {
                return;
            }
            Triple<Boolean, String, Boolean> triple4 = this.o;
            Intrinsics.checkNotNull(triple4);
            boolean zBooleanValue2 = triple4.getFirst().booleanValue();
            Triple<Boolean, String, Boolean> triple5 = this.o;
            Intrinsics.checkNotNull(triple5);
            C1848800y6N.LLFF("share_head_online_status_show", triple5.getSecond(), uid, false, zBooleanValue2);
            this.a.LIZIZ().add(uid);
        }
    }

    public final void q2() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select: ");
        sb.append(this.f10867m);
        sb.append(", panelSelected: ");
        sb.append(this.y);
        sb.append(", active: ");
        sb.append(this.s);
        IMLog.LIZIZ("SharePanelHeadViewHolder", StringBuilderCache.release(sb));
        if (this.f10867m) {
            this.i.setPadding(2, 2, 2, 2);
            ImageView imageView = this.i;
            imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.im_ic_check_new));
            this.i.setScaleType(ImageView.ScaleType.FIT_XY);
            this.i.setVisibility(0);
            o2(false);
            return;
        }
        if (!this.y && this.u == ShareStatus.SEND_STATE) {
            InterfaceC1082000e9b coin = PlatformAbility.LIZIZ.getCoin();
            if (coin.LIZ()) {
                Drawable drawableLIZIZ = coin.LIZIZ();
                if (drawableLIZIZ != null) {
                    this.i.setPadding(1, 1, 1, 1);
                    this.i.setImageDrawable(drawableLIZIZ);
                    this.i.setScaleType(ImageView.ScaleType.FIT_XY);
                    this.i.setVisibility(0);
                    o2(false);
                    this.i.requestLayout();
                    coin.LIZJ(true);
                    return;
                }
            } else {
                coin.LIZJ(false);
            }
        }
        if (this.s) {
            this.i.setScaleType(ImageView.ScaleType.FIT_XY);
            o2(true);
            p2();
        } else {
            o2(false);
            p2();
        }
        this.i.setVisibility(8);
        this.i.setPadding(2, 2, 2, 2);
        ImageView imageView2 = this.i;
        imageView2.setImageDrawable(imageView2.getResources().getDrawable(R.drawable.im_ic_check_new));
        this.i.requestLayout();
    }

    public final void v2() {
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        boolean z2 = true;
        String toastContent = null;
        if (c1855070yGU.LIZJ().LJIIL(C1846190y2A.LIZ) && (c1855070yGU.LIZJ().LJII(this.c) || c1855070yGU.LIZJ().LJIIJ(this.c))) {
            this.f10868t = c1855070yGU.ui().LJFF(this.c);
            IMContact iMContact = this.c;
            if (iMContact instanceof IMUser) {
                ((IMUser) iMContact).setIncentiveChat(true);
            } else if (iMContact instanceof IMConversation) {
                ((IMConversation) iMContact).setIncentiveChat(true);
            }
        } else {
            this.f10868t = null;
            IMContact iMContact2 = this.c;
            if (iMContact2 instanceof IMUser) {
                ((IMUser) iMContact2).setIncentiveChat(false);
            } else if (iMContact2 instanceof IMConversation) {
                ((IMConversation) iMContact2).setIncentiveChat(false);
            }
        }
        IMContact iMContact3 = this.c;
        if (iMContact3 instanceof IMUser) {
            SharePanelViewModel sharePanelViewModel = this.a;
            Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            String secUid = iMContact3.getSecUid();
            sharePanelViewModel.getClass();
            Long lLJ = SharePanelViewModel.LJ(secUid);
            if (lLJ != null && lLJ.longValue() > 0) {
                Pair<Boolean, String> pairLJJIFFI = UserActiveStatusManager.LJJIFFI(lLJ.longValue());
                if (pairLJJIFFI.getFirst().booleanValue()) {
                    this.s = true;
                    q2();
                } else {
                    this.s = false;
                    q2();
                }
                String second = pairLJJIFFI.getSecond();
                if (second != null && second.length() != 0) {
                    this.h.setText(pairLJJIFFI.getSecond());
                    this.h.setVisibility(0);
                    this.w.invoke(1);
                } else {
                    this.h.setVisibility(8);
                    this.w.invoke(2);
                }
                r2(this.w, this.s);
                this.o = new Triple<>(pairLJJIFFI.getFirst(), pairLJJIFFI.getSecond(), Boolean.FALSE);
                l2();
                return;
            }
            this.o = null;
            this.s = false;
            q2();
            this.h.setVisibility(8);
            this.w.invoke(2);
            r2(this.w, false);
            return;
        }
        if (!(iMContact3 instanceof IMConversation)) {
            return;
        }
        SharePanelViewModel sharePanelViewModel2 = this.a;
        Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
        String conversationId = ((IMConversation) iMContact3).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        sharePanelViewModel2.getClass();
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SHARE_PULL, conversationId);
        if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline()) {
            this.s = true;
            q2();
        } else {
            this.s = false;
            q2();
        }
        if (groupActiveInfoLJIIIZ != null && (toastContent = groupActiveInfoLJIIIZ.getToastContent()) != null && toastContent.length() != 0) {
            this.h.setVisibility(0);
            this.h.setText(toastContent);
            this.w.invoke(1);
        } else {
            this.h.setVisibility(8);
            this.w.invoke(2);
        }
        r2(this.w, this.s);
        if (groupActiveInfoLJIIIZ == null) {
            return;
        }
        if (this.g.getVisibility() != 0) {
            z2 = false;
        }
        this.o = new Triple<>(Boolean.valueOf(z2), toastContent, Boolean.TRUE);
        l2();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onKProActivityResponseEvent(C775720UOh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.y = event.LIZ;
        q2();
    }

    public final void o2(boolean z2) {
        if (z2 && this.a.w != SharePanelViewModel.ClickAction.SEND) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
    }

    public final void k2(IMUser iMUser) {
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
            charSequenceLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder, paint, this.r, this.d.getMaxLines(), 0, 0);
        }
        dmtTextView.setText(charSequenceLIZIZ);
    }

    public final void t2(boolean z2) {
        this.f10867m = z2;
        if (z2) {
            this.e.setAlpha(0.5f);
        } else {
            this.e.setAlpha(1.0f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSelected: ");
        sb.append(z2);
        IMLog.LIZIZ("SharePanelHeadViewHolder", StringBuilderCache.release(sb));
        q2();
    }

    public final void j2(IMConversation iMConversation) {
        int conversationMemberCount;
        this.d.setVisibility(0);
        String displayName = iMConversation.getDisplayName();
        if (displayName != null && displayName.length() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
            if (conversationLJII != null) {
                conversationMemberCount = conversationLJII.getMemberCount();
            } else {
                conversationMemberCount = iMConversation.getConversationMemberCount();
            }
            String string = this.d.getContext().getString(R.string.__res_0x7f11414d, Integer.valueOf(conversationMemberCount));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(displayName);
            sb.append(string);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0e9g
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                }
            }, displayName.length(), spannableStringBuilder.length(), 34);
            int iMeasureText = (int) (this.d.getPaint().measureText(string) + 0.5f);
            int i = this.r;
            if (this.d.getMaxLines() == 1) {
                i = this.r - 3;
            }
            TextPaint paint = this.d.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            SpannableStringBuilder spannableStringBuilderLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder, paint, i, this.d.getMaxLines(), string.length(), iMeasureText);
            this.d.setBreakStrategy(0);
            this.d.setText(spannableStringBuilderLIZIZ.toString());
            return;
        }
        this.d.setText("");
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x024b A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:37:0x00ff, B:39:0x0105, B:41:0x010b, B:43:0x0111, B:45:0x011b, B:49:0x0123, B:50:0x0136, B:52:0x013c, B:54:0x0142, B:55:0x0148, B:57:0x014e, B:59:0x0154, B:60:0x015a, B:62:0x0160, B:64:0x0166, B:65:0x016c, B:67:0x0172, B:69:0x0178, B:75:0x0188, B:77:0x018d, B:79:0x0195, B:82:0x01a4, B:84:0x01aa, B:88:0x01b3, B:90:0x01b7, B:93:0x01c6, B:95:0x01cc, B:113:0x020d, B:103:0x01dc, B:105:0x01e4, B:109:0x01ed, B:111:0x01f3, B:112:0x0200, B:115:0x0216, B:117:0x021c, B:119:0x0220, B:121:0x022b, B:122:0x022e, B:124:0x0232, B:125:0x0235, B:127:0x023b, B:129:0x023f, B:131:0x024b, B:133:0x024f, B:130:0x0245), top: B:138:0x00ff }] */
    @Override // X.AbstractC1081900e9R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.im.service.model.IMContact r18) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder.h2(com.ss.android.ugc.aweme.im.service.model.IMContact):void");
    }

    public final void r2(Function1<? super Integer, Unit> function1, boolean z2) {
        String strLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        IMContact iMContact = this.c;
        if (iMContact != null) {
            strLIZIZ = C1841960xvL.LIZIZ(iMContact);
        } else {
            strLIZIZ = null;
        }
        u2(this.f10868t, 0, z2, function1);
        if (strLIZIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m)) != null) {
            if (this.v == null) {
                this.v = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            StreakUIConfigParams.Companion.getClass();
            C1849310y7C c1849310y7C = new C1849310y7C();
            c1849310y7C.LIZ.setIconWidth(11);
            c1849310y7C.LIZ.setIconHeight(14);
            c1849310y7C.LIZ.setIcon2TextMargin(2);
            c1849310y7C.LIZ.setTextSizeDp(10);
            if (this.a.l) {
                c1849310y7C.LIZ.setRecoverTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060097));
                c1849310y7C.LIZ.setGrayTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060097));
            }
            C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZIZ, "more_share", false, c1849310y7C.LIZ, (WeakReference<InterfaceC1082350eAA>) new WeakReference(this.x));
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.v;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(0);
            }
            if (platformAbility.getAccount().LJI()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.v;
            if (interfaceC1861020yQ52 != null) {
                interfaceC1861020yQ52.LIZ(c15ny);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u2(android.text.SpannableStringBuilder r14, int r15, boolean r16, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r17) {
        /*
            r13 = this;
            r6 = r14
            if (r6 != 0) goto L6
            if (r15 != 0) goto L6
            return
        L6:
            r12 = 0
            r2 = 1
            if (r6 == 0) goto L6f
            if (r15 == 0) goto L17
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            java.lang.String r0 = " "
            r1.<init>(r0)
            android.text.SpannableStringBuilder r6 = r1.append(r6)
        L17:
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r13.c
            if (r1 == 0) goto L34
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
            java.lang.String r1 = r1.getUid()
        L25:
            if (r1 == 0) goto L34
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r13.a
            kotlin.Lazy r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            r0.remove(r1)
        L34:
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r13.c
            if (r0 == 0) goto L4b
            java.lang.String r1 = r0.getSecUid()
            if (r1 == 0) goto L4b
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r13.a
            kotlin.Lazy r0 = r0.A
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            r0.add(r1)
        L4b:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.h
            r0.setVisibility(r12)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = r17
            r1.invoke(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.h
            r0.setText(r6)
            return
        L5f:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.im.service.model.IMConversation r1 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r1
            java.lang.String r1 = r1.getConversationId()
            goto L25
        L6a:
            java.lang.String r1 = r1.getSingleId()
            goto L25
        L6f:
            if (r16 == 0) goto Lbc
            android.text.SpannableStringBuilder r6 = new android.text.SpannableStringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " · "
            r1.append(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.h
            java.lang.CharSequence r0 = r0.getText()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.<init>(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r13.h
            android.text.TextPaint r7 = r0.getPaint()
            int r8 = r13.r
            int r8 = r8 - r15
            android.text.StaticLayout r5 = new android.text.StaticLayout     // Catch: java.lang.Exception -> La7
            android.text.Layout$Alignment r9 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.Exception -> La7
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> La7
            int r0 = r5.getLineCount()     // Catch: java.lang.Exception -> La7
            if (r0 != r2) goto Lbc
            goto L17
        La7:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.sha.pa.vie.sha171"
            java.lang.String r0 = "gtelin1cou"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.String r1 = "calculateTextWidth error"
            r0 = 14
            X.C559630LqQ.LJFF(r1, r12, r12, r12, r0)
            goto L17
        Lbc:
            java.lang.String r6 = ""
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder.u2(android.text.SpannableStringBuilder, int, boolean, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0e9Z] */
    public SharePanelHeadViewHolder(View itemView, SharePanelViewModel viewModel, boolean z2, boolean z3) {
        double d;
        float f;
        DisplayMetrics displayMetrics;
        super(itemView, viewModel, z3);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.p = ZoomUtils.LJ(context, 18.0d);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (viewModel.q) {
            d = 1.5d;
        } else {
            d = 5.0d;
        }
        this.q = ZoomUtils.LJ(context2, d);
        if (viewModel.q) {
            f = 3;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 7;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        this.r = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706c2);
        this.u = ShareStatus.SEND_STATE;
        this.w = AFLambdaS365S0000000_12.get$arr$(441);
        this.x = new InterfaceC1082350eAA() { // from class: X.0e9Z
            @Override // X.InterfaceC1082350eAA
            public final void LIZ(int i, String str) {
                String strLIZIZ;
                IMContact iMContact = this.LIZ.c;
                if (iMContact != null) {
                    strLIZIZ = C1841960xvL.LIZIZ(iMContact);
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, str)) {
                    SharePanelHeadViewHolder sharePanelHeadViewHolder = this.LIZ;
                    sharePanelHeadViewHolder.u2(sharePanelHeadViewHolder.f10868t, i, sharePanelHeadViewHolder.s, sharePanelHeadViewHolder.w);
                }
            }
        };
        if (!ImShareRemoveAnimatorSetting.LIZ()) {
            setIsRecyclable(false);
        }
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
        this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bvw);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = dmtTextView2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dhv), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kia);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.i = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.l = linearLayout;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xtb), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xta), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lb3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        if (viewModel.f10870t) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0610dc));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0610bd));
        }
        this.w = new AObjectS315S0100000_24(this, 3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS37S0200000_24(this, viewModel, 48));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS37S0200000_24(this, viewModel, 49));
        ((Set) viewModel.k.getValue()).add(new ALambdaS549S0200000_24(itemView, this, 83));
        Context context3 = this.itemView.getContext();
        context3 = context3 == null ? C1740710vI2.LIZJ() : context3;
        if (this.a.q) {
            imageView.setBackground(C1832570xgC.LIZJ(context3, R.drawable.im_bg_share_head_user_icon_active_padding_exp));
            imageView2.setBackground(C1832570xgC.LIZJ(context3, R.drawable.im_bg_share_head_user_icon_selected_padding_exp));
            avatarImageView.getHierarchy().setPlaceholderImage(C1832570xgC.LIZJ(context3, R.drawable.__res_0x7f080a52), ScalingUtils.ScaleType.CENTER_CROP);
        } else {
            imageView2.setBackground(ContextCompat.getDrawable(context3, R.drawable.im_bg_share_head_user_icon_selected_padding_exp));
            imageView.setBackground(ContextCompat.getDrawable(context3, R.drawable.im_bg_share_head_user_icon_active_padding_exp));
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
        TimonTransmit.android_view_View_post(avatarImageView, new Runnable() { // from class: X.0LyG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.e, rect);
                int i = rect.bottom;
                Context context4 = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                rect.bottom = i + ZoomUtils.LJ(context4, 34.0d);
                this.a.itemView.setTouchDelegate(new TouchDelegate(rect, this.a.e));
            }
        });
        if (this.a.q) {
            Context context4 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            int iLJI = ZoomUtils.LJI(context4, 4);
            avatarImageView.setPadding(iLJI, iLJI, iLJI, iLJI);
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            Context context5 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            int iLJI2 = ZoomUtils.LJI(context5, 2);
            marginLayoutParams.bottomMargin = iLJI2;
            marginLayoutParams.rightMargin = iLJI2;
            marginLayoutParams.setMarginEnd(iLJI2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
        }
        if (z2 && PlatformAbility.LIZIZ.getShare().enableElderMode()) {
            if (dmtTextView != null) {
                C1081990e9a.LIZ(dmtTextView, Float.valueOf(18.0f));
            }
            C1081990e9a.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 134, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
        }
    }
}
