package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd;

import X.C0MT7;
import X.C1435805cv;
import X.C1715920ue3;
import X.C1731200v2h;
import X.C1736770vBg;
import X.C1900090zR6;
import X.C194978119x;
import X.C555440Ljf;
import X.C575070MaE;
import X.C962190b2M;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextBigEmojiAnimationViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TextBigEmojiAnimationViewHolder extends BasicViewHolder<C0MT7> {
    public TextContent M4;
    public List<C1731200v2h> N4;
    public ConstraintLayout O4;
    public int P4;
    public IMMsgTextView Q4;
    public final Lazy R4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        List<C1731200v2h> list = this.N4;
        if (list != null) {
            int i = 0;
            for (C1731200v2h c1731200v2h : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1731200v2h c1731200v2h2 = c1731200v2h;
                if (i < this.P4) {
                    RemoteImageView remoteImageView = c1731200v2h2.LIZ;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                } else {
                    RemoteImageView remoteImageView2 = c1731200v2h2.LIZ;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                }
                RemoteImageView remoteImageView3 = c1731200v2h2.LIZIZ;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(8);
                }
                RemoteImageView remoteImageView4 = c1731200v2h2.LIZIZ;
                if (remoteImageView4 != null) {
                    remoteImageView4.setController(null);
                }
                RemoteImageView remoteImageView5 = c1731200v2h2.LIZIZ;
                if (remoteImageView5 != null) {
                    remoteImageView5.setTag(null);
                }
                i = i2;
            }
        }
    }

    public final void p4() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        List<C1731200v2h> list = this.N4;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1731200v2h c1731200v2h = (C1731200v2h) it.next();
                RemoteImageView remoteImageView = c1731200v2h.LIZIZ;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
                RemoteImageView remoteImageView2 = c1731200v2h.LIZ;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(8);
                }
            }
        }
        IMMsgTextView iMMsgTextView = this.Q4;
        if (iMMsgTextView != null) {
            iMMsgTextView.setVisibility(0);
        }
        TextContent textContent = this.M4;
        if (textContent != null) {
            ConstraintLayout constraintLayout = this.O4;
            if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
                layoutParams.width = -2;
                ConstraintLayout constraintLayout2 = this.O4;
                if (constraintLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
                }
            }
            IMMsgTextView iMMsgTextView2 = this.Q4;
            if (iMMsgTextView2 != null) {
                IMMsgTextViewKt.LJII(iMMsgTextView2, Z2(), textContent, this.p2, false, this.u2, null, null, 104);
            }
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                view = contentViewContainer.LIZ;
            } else {
                view = null;
            }
            C1435805cv.LIZIZ(view, textContent.getText());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        ViewGroup viewGroup;
        super.s3();
        ArrayList arrayList = new ArrayList();
        this.N4 = arrayList;
        arrayList.add(new C1731200v2h((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yz4), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ylq)));
        List<C1731200v2h> list = this.N4;
        if (list != null) {
            list.add(new C1731200v2h((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yz5), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ylr)));
        }
        List<C1731200v2h> list2 = this.N4;
        if (list2 != null) {
            list2.add(new C1731200v2h((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yz6), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yls)));
        }
        this.O4 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ylt);
        this.Q4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        View view = this.itemView;
        ViewParent parent = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
            viewGroup.setClipChildren(false);
        }
        ConstraintLayout constraintLayout = this.O4;
        if (constraintLayout != null) {
            parent = constraintLayout.getParent();
        }
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) parent;
            while (viewGroup2 != null && !Intrinsics.areEqual(viewGroup2, this.itemView)) {
                viewGroup2.setClipToPadding(false);
                viewGroup2.setClipChildren(false);
                ViewParent parent2 = viewGroup2.getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent2;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextBigEmojiAnimationViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.R4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 544));
    }

    public static boolean o4(String str, boolean z) {
        if (str == null) {
            return false;
        }
        if (z) {
            if (str.length() <= 0 || !new File(str).exists()) {
                return false;
            }
        } else if (str.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MM1
            public final boolean LJIIIZ;
            public final /* synthetic */ Message LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return C1710350uV4.LIZLLL(this.LJIIJ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextContent textContent;
                super(context, message, baseContent, z);
                this.LJIIJ = message;
                Intrinsics.checkNotNull(context);
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z2 = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z2 = false;
                }
                this.LJIIIZ = z2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(baseContent, this, context) { // from class: X.0MLR
            public final /* synthetic */ TextBigEmojiAnimationViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJJI(View v) {
                String text;
                C0MLN c0mln;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent = this.LJIIJ.M4;
                if (textContent != null) {
                    text = textContent.getText();
                } else {
                    text = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text) && (c0mln = this.LJ) != null) {
                    c0mln.LIZIZ(this.LJIIIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent = this.LJIIJ.M4;
                if (textContent != null && (text = textContent.getText()) != null && IMExtensionsKt.isNonNullOrEmpty(text)) {
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context2 = this.LJIIJ.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                TextContent textContent = this.LJIIJ.M4;
                if (textContent != null) {
                    text = textContent.getText();
                } else {
                    text = null;
                }
                IMMsgTextViewKt.LIZ(context2, text, "bpea-im_text_message_long_click_copy");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String text;
        boolean z;
        String strLIZ;
        Object tag;
        String strRelease;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C1715920ue3 c1715920ue3;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.M4 = (TextContent) item.LIZIZ;
        Context context = this.itemView.getContext();
        TextContent textContent = this.M4;
        if (textContent != null) {
            text = textContent.getText();
        } else {
            text = null;
        }
        C962190b2M c962190b2MLIZ = C194978119x.LIZ(3, context, text);
        if (c962190b2MLIZ != null) {
            int i2 = c962190b2MLIZ.LIZ;
            String str = c962190b2MLIZ.LIZIZ;
            Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(this.itemView.getContext(), str);
            if (i2 > 0 && realDrawable != null) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iLIZJ = DuxUnitExtensionKt.LIZJ(context2, 49);
                if ((realDrawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) realDrawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                    Intrinsics.checkNotNullExpressionValue(this.itemView.getContext(), "getContext(...)");
                    iLIZJ = (int) (DuxUnitExtensionKt.LIZJ(r0, 49) * (bitmap.getWidth() / bitmap.getHeight()));
                }
                if ((!Intrinsics.areEqual(item.LIZ.getLocalExt().get("is_animate_done"), ProfileManager.VERSION)) && (c1715920ue3 = (C1715920ue3) this.R4.getValue()) != null && c1715920ue3.Yk1(item.LIZ)) {
                    z = true;
                } else {
                    z = false;
                }
                ConstraintLayout constraintLayout = this.O4;
                if (constraintLayout != null && (layoutParams2 = constraintLayout.getLayoutParams()) != null) {
                    layoutParams2.width = i2 * iLIZJ;
                    ConstraintLayout constraintLayout2 = this.O4;
                    if (constraintLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
                    }
                }
                this.P4 = i2;
                boolean zLIZ = true ^ ImAnimateEmojiDiskOpt.LIZ();
                if (zLIZ) {
                    strLIZ = EmojiServiceProxy.get().getSmartAdapter().LJFF(str);
                } else {
                    strLIZ = EmojiServiceProxy.get().getSmartAdapter().LIZ(str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msgId=");
                sb.append(item.LIZ.getMsgId());
                sb.append(", index=");
                sb.append(item.LIZ.getIndex());
                sb.append(", needAnimate=");
                sb.append(z);
                sb.append(", path=");
                sb.append(strLIZ);
                sb.append(", isExists=");
                sb.append(C1900090zR6.LIZ(strLIZ));
                IMLog.LIZ(StringBuilderCache.release(sb));
                List<C1731200v2h> list = this.N4;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1731200v2h c1731200v2h = (C1731200v2h) next;
                        RemoteImageView remoteImageView = c1731200v2h.LIZ;
                        if (remoteImageView != null && (layoutParams = remoteImageView.getLayoutParams()) != null) {
                            layoutParams.width = iLIZJ;
                            RemoteImageView remoteImageView2 = c1731200v2h.LIZ;
                            if (remoteImageView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams);
                            }
                        }
                        if (i3 < i2) {
                            RemoteImageView remoteImageView3 = c1731200v2h.LIZ;
                            if (remoteImageView3 != null) {
                                remoteImageView3.setVisibility(4);
                            }
                            RemoteImageView remoteImageView4 = c1731200v2h.LIZ;
                            if (remoteImageView4 != null && (hierarchy2 = remoteImageView4.getHierarchy()) != null) {
                                hierarchy2.setPlaceholderImage(realDrawable);
                            }
                            RemoteImageView remoteImageView5 = c1731200v2h.LIZIZ;
                            if (remoteImageView5 != null) {
                                remoteImageView5.setVisibility(0);
                            }
                            RemoteImageView remoteImageView6 = c1731200v2h.LIZIZ;
                            if (remoteImageView6 != null && (hierarchy = remoteImageView6.getHierarchy()) != null) {
                                hierarchy.setFadeDuration(0);
                            }
                            RemoteImageView remoteImageView7 = c1731200v2h.LIZIZ;
                            Message message = item.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strLIZ);
                            sb2.append('_');
                            sb2.append(message.getUuid());
                            String strRelease2 = StringBuilderCache.release(sb2);
                            if (remoteImageView7 != null) {
                                tag = remoteImageView7.getTag();
                            } else {
                                tag = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(strRelease2, tag);
                            if ((z || zAreEqual) && o4(strLIZ, zLIZ)) {
                                if (z) {
                                    final Message message2 = item.LIZ;
                                    final RemoteImageView remoteImageView8 = c1731200v2h.LIZIZ;
                                    if (remoteImageView8 != null) {
                                        final RemoteImageView remoteImageView9 = c1731200v2h.LIZ;
                                        if (strLIZ != null && o4(strLIZ, zLIZ)) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(strLIZ);
                                            sb3.append('_');
                                            sb3.append(message2.getUuid());
                                            String strRelease3 = StringBuilderCache.release(sb3);
                                            if (!Intrinsics.areEqual(strRelease3, remoteImageView8.getTag())) {
                                                if (zLIZ) {
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("file://");
                                                    sb4.append(strLIZ);
                                                    strRelease = StringBuilderCache.release(sb4);
                                                } else {
                                                    strRelease = strLIZ;
                                                }
                                                remoteImageView8.setTag(strRelease3);
                                                BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0v2d
                                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                    public final void onFailure(String str2, Throwable th) {
                                                        super.onFailure(str2, th);
                                                        remoteImageView8.setController(null);
                                                        remoteImageView8.setTag(null);
                                                        remoteImageView8.setVisibility(8);
                                                        RemoteImageView remoteImageView10 = remoteImageView9;
                                                        if (remoteImageView10 != null) {
                                                            remoteImageView10.setVisibility(0);
                                                        }
                                                    }

                                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                                                        AnimatedDrawable2 animatedDrawable2;
                                                        int iZk1;
                                                        super.onFinalImageSet(str2, obj, animatable);
                                                        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                                            TextBigEmojiAnimationViewHolder textBigEmojiAnimationViewHolder = this.LIZ;
                                                            Message message3 = message2;
                                                            RemoteImageView remoteImageView10 = remoteImageView8;
                                                            RemoteImageView remoteImageView11 = remoteImageView9;
                                                            C1715920ue3 c1715920ue32 = (C1715920ue3) textBigEmojiAnimationViewHolder.R4.getValue();
                                                            if (c1715920ue32 != null) {
                                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                                if (jCurrentTimeMillis - c1715920ue32.d <= 5000 && c1715920ue32.e == 0) {
                                                                    c1715920ue32.e = jCurrentTimeMillis;
                                                                }
                                                            }
                                                            C1715920ue3 c1715920ue33 = (C1715920ue3) textBigEmojiAnimationViewHolder.R4.getValue();
                                                            if (c1715920ue33 != null && (iZk1 = c1715920ue33.Zk1(animatedDrawable2, message3)) >= 0) {
                                                                if (iZk1 == 0) {
                                                                    C1737950vDa.LJIILIIL++;
                                                                    animatedDrawable2.start();
                                                                    if (remoteImageView11 != null) {
                                                                        remoteImageView11.setVisibility(4);
                                                                    }
                                                                } else {
                                                                    C1737950vDa.LJIILIIL++;
                                                                    animatedDrawable2.start();
                                                                    animatedDrawable2.jumpToFrame(iZk1);
                                                                    if (remoteImageView11 != null) {
                                                                        remoteImageView11.setVisibility(4);
                                                                    }
                                                                }
                                                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0v2f
                                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                                                        C1737950vDa.LJIILIIL--;
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            remoteImageView10.setController(null);
                                                            remoteImageView10.setTag(null);
                                                            remoteImageView10.setVisibility(8);
                                                            if (remoteImageView11 == null) {
                                                                return;
                                                            }
                                                            remoteImageView11.setVisibility(0);
                                                        }
                                                    }
                                                };
                                                C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView8);
                                                c555440Ljf.LIZ.LIZLLL = strRelease;
                                                c555440Ljf.LIZ("small_animate_emoji");
                                                c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                                                c555440Ljf.LIZ.setFrescoDisplayListener(baseControllerListener);
                                                c555440Ljf.LIZ.setAutoPlayAnimations(false);
                                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("加载动画: ");
                                                sb5.append(message2.getMsgId());
                                                sb5.append(", url: ");
                                                sb5.append(strRelease);
                                                IMLog.i(StringBuilderCache.release(sb5));
                                                ImFrescoHelper.loadFresco(frescoLoadParams);
                                                if (message2.getLocalExt().get("is_animate_done") == null) {
                                                    message2.addLocalExt("is_animate_done", ProfileManager.VERSION);
                                                    C1736770vBg.LJJII(message2);
                                                }
                                            }
                                        } else {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("isLocalFile: ");
                                            sb6.append(zLIZ);
                                            sb6.append(", 资源无效");
                                            IMLog.i(StringBuilderCache.release(sb6));
                                            remoteImageView8.setVisibility(8);
                                            if (remoteImageView9 != null) {
                                                remoteImageView9.setVisibility(0);
                                            }
                                        }
                                    }
                                }
                            } else {
                                RemoteImageView remoteImageView10 = c1731200v2h.LIZ;
                                if (remoteImageView10 != null) {
                                    remoteImageView10.setVisibility(0);
                                }
                                RemoteImageView remoteImageView11 = c1731200v2h.LIZIZ;
                                if (remoteImageView11 != null) {
                                    remoteImageView11.setVisibility(8);
                                }
                                RemoteImageView remoteImageView12 = c1731200v2h.LIZIZ;
                                if (remoteImageView12 != null) {
                                    remoteImageView12.setController(null);
                                }
                                RemoteImageView remoteImageView13 = c1731200v2h.LIZIZ;
                                if (remoteImageView13 != null) {
                                    remoteImageView13.setTag(null);
                                }
                            }
                        } else {
                            RemoteImageView remoteImageView14 = c1731200v2h.LIZIZ;
                            if (remoteImageView14 != null) {
                                remoteImageView14.setTag(null);
                            }
                            RemoteImageView remoteImageView15 = c1731200v2h.LIZIZ;
                            if (remoteImageView15 != null) {
                                remoteImageView15.setVisibility(8);
                            }
                            RemoteImageView remoteImageView16 = c1731200v2h.LIZ;
                            if (remoteImageView16 != null) {
                                remoteImageView16.setVisibility(8);
                            }
                        }
                        i3 = i4;
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            } else {
                this.P4 = 0;
                p4();
                return;
            }
        }
        p4();
    }
}
