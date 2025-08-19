package com.ss.android.ugc.aweme.emoji.similaremoji;

import X.C1844710xzm;
import X.C1849320y7D;
import X.C2190708bO;
import X.InterfaceC1866720yZH;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiSimilarHeadVh extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int k = 0;
    public final Function1<Boolean, Unit> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public EmojiDetailParams j;

    public final TextView i2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final RemoteImageView j2() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    public final void k2() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i2().setVisibility(8);
        this.a.invoke(Boolean.FALSE);
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewGroup.LayoutParams layoutParams = ((View) value).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 30.0f);
        }
    }

    public static boolean h2(EmojiDetailParams emojiDetailParams) {
        if (emojiDetailParams.LIZJ == 13 && emojiDetailParams.LJ > 0) {
            return true;
        }
        return false;
    }

    public final void o2(CharSequence charSequence) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i2().setVisibility(0);
        i2().setText(charSequence);
        this.a.invoke(Boolean.TRUE);
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewGroup.LayoutParams layoutParams = ((View) value).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 20.0f);
        }
    }

    public final void l2(EmojiDetailParams emojiDetailParams) {
        boolean z;
        String str;
        String str2;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        String strLJJIII = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emojiDetailParams.LIZJ));
        if (emojiDetailParams.LIZLLL == 0) {
            z = true;
            str = "chat";
        } else {
            z = false;
            str = UGCMonitor.EVENT_COMMENT;
        }
        Bundle bundle = new Bundle();
        if (z) {
            str2 = "message";
        } else {
            str2 = emojiDetailParams.LJIILIIL;
        }
        bundle.putString("enter_from", str2);
        bundle.putString("enter_method", "click_share_button");
        bundle.putString("emoji_type", strLJJIII);
        bundle.putString("emoji_id", String.valueOf(emojiDetailParams.LJFF));
        bundle.putString("emoji_set_id", String.valueOf(emojiDetailParams.LJ));
        bundle.putString("emoji_author_id", String.valueOf(emojiDetailParams.LJIIIIZZ));
        bundle.putString(Scene.SCENE_SERVICE, str);
        bundle.putBoolean("show_toast", true);
        IImShareCallback iImShareCallback = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh$openSharePanel$mShareCallBack$1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onContactSelect(IMContact iMContact) {
                IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareResult(boolean z2) {
                IImShareCallback.DefaultImpls.onShareResult(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public boolean onPreShare(SharePackage sharePackage) {
                return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareCancel(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onChannelShare(String str3, SharePackage sharePackage) {
                IImShareCallback.DefaultImpls.onChannelShare(this, str3, sharePackage);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001e A[PHI: r5
              0x001e: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:13:0x001c, B:11:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onShareSuccess(com.ss.android.ugc.aweme.sharer.ui.SharePackage r9, boolean r10) {
                /*
                    r8 = this;
                    java.lang.String r0 = "sharePackage"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh r0 = r8.this$0
                    com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams r2 = r0.j
                    if (r2 == 0) goto L5b
                    com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams$Scene r1 = r2.LJJIFFI
                Ld:
                    com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams$Scene r0 = com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams.Scene.IM
                    if (r1 != r0) goto L58
                    java.lang.String r7 = "chat"
                L13:
                    java.lang.String r6 = ""
                    if (r2 == 0) goto L1b
                    java.lang.String r5 = r2.LJIIIIZZ
                    if (r5 != 0) goto L1e
                L1b:
                    r5 = r6
                    if (r2 == 0) goto L23
                L1e:
                    java.lang.String r0 = r2.LJIIJ
                    if (r0 == 0) goto L23
                    r6 = r0
                L23:
                    java.lang.String r4 = "emoji_detail"
                    java.lang.String r1 = "scene"
                    com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
                    X.0yZH r0 = r2.getMobEvent()
                    X.0y7D r3 = r0.LJI()
                    java.lang.String r0 = "emoji_author_id"
                    r3.LJJIFFI(r0, r5)
                    java.lang.String r0 = "chat_type"
                    r3.LJJIFFI(r0, r6)
                    java.lang.String r0 = "enter_from"
                    r3.LJJIFFI(r0, r4)
                    r3.LJJIFFI(r1, r7)
                    java.lang.String r1 = "enter_method"
                    java.lang.String r0 = "click_share_button"
                    r3.LJJIFFI(r1, r0)
                    X.0yZH r2 = r2.getMobEvent()
                    java.lang.String r1 = "share_emoji_success"
                    java.util.Map r0 = r3.builder()
                    r2.onEventV3(r1, r0)
                    return
                L58:
                    java.lang.String r7 = "comment"
                    goto L13
                L5b:
                    r1 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh$openSharePanel$mShareCallBack$1.onShareSuccess(com.ss.android.ugc.aweme.sharer.ui.SharePackage, boolean):void");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onPanelHeadClick(boolean z2, IMContact iMContact, String str3) {
                IImShareCallback.DefaultImpls.onPanelHeadClick(this, z2, iMContact, str3);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onChannelShare(String str3, boolean z2, SharePackage sharePackage, Context context) {
                IImShareCallback.DefaultImpls.onChannelShare(this, str3, z2, sharePackage, context);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle2) {
                IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle2);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
            }
        };
        IIMInternalService.Companion.getClass();
        SharePackage sharePackageLJIJJ = C1844710xzm.LIZ().getEmojiService().LJIJJ(emojiDetailParams.LIZIZ, strLJJIII, emojiDetailParams.LIZJ, bundle);
        IIMContactSelectPanelService contactSelectPanelService = C1844710xzm.LIZ().getContactSelectPanelService();
        Context context = emojiDetailParams.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        contactSelectPanelService.enterChooseContactForNormalShare(context, sharePackageLJIJJ, iImShareCallback, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", "enterMethod")), null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "emoji_detail");
        c1849320y7DLJI.LJIJJLI(emojiDetailParams.LJFF, "emoji_id");
        c1849320y7DLJI.LJJIFFI("emoji_type", strLJJIII);
        c1849320y7DLJI.LJIJJLI(emojiDetailParams.LJ, "emoji_set_id");
        c1849320y7DLJI.LJJIFFI("emoji_author_id", emojiDetailParams.LJIIIIZZ);
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str);
        c1849320y7DLJI.LJJIFFI("enter_method", "click_share_button");
        mobEvent.onEventV3("share_single_emoji", c1849320y7DLJI.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EmojiSimilarHeadVh(View itemView, Function1<? super Boolean, Unit> descVisibleListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(descVisibleListener, "descVisibleListener");
        this.a = descVisibleListener;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 257));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 418));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 258));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 419));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 420));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 421));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 259));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 422));
    }

    public static Drawable p2(int i, int i2, Context context) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        if (TiktokSkinHelper.isNightMode()) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            return drawableMutate;
        }
        return drawable;
    }

    public static SpannableString m2(CharSequence charSequence, int i, int i2, Drawable drawable) {
        SpannableString spannableString = new SpannableString(charSequence);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            C2190708bO c2190708bO = new C2190708bO(drawable);
            if (i > -1 && i <= i2 && i2 <= ((String) charSequence).length()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2190708bO, i, i2, 17);
            }
        }
        return spannableString;
    }
}
