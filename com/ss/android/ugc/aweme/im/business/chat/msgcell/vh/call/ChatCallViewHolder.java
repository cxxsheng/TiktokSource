package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.call;

import X.C0MO8;
import X.C0MYS;
import X.C1146530fpg;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C1740710vI2;
import X.C1748140vU1;
import X.C1748160vU3;
import X.C571770MNw;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1722610uoq;
import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleSlardarChatCallCrashFix;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleMobTrack;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class ChatCallViewHolder extends BasicViewHolder<C0MO8> {
    public TextView M4;
    public ImageView N4;
    public ImageView O4;
    public TextView P4;
    public TextView Q4;
    public View R4;
    public final Lazy S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        if (IMMsgBubbleMobTrack.LIZ()) {
            return true;
        }
        return this instanceof GroupSplitBillViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.pfu, Z2().isSelf(), false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View view;
        Drawable background;
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.M4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.de1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.N4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.de2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.O4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.R4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.P4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.Q4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null && (view = contentViewContainer.LIZ) != null && (background = view.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZLLL(new ACListenerS71S0100000_34(this, 24));
        }
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCallViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.S4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(itemView, this, 23));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void k4(int i) {
        ChatCallContent chatCallContent;
        super.k4(i);
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof ChatCallContent) && (chatCallContent = (ChatCallContent) baseContent) != null && chatCallContent.isNewStyle()) {
            p4(Integer.valueOf(i));
        } else {
            r4(i);
        }
    }

    public final void p4(Integer num) {
        if (num == null) {
            return;
        }
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        VectorDrawableCompat vectorDrawableCompatO4 = o4(num.intValue(), true);
        if (vectorDrawableCompatO4 != null) {
            ImageView imageView = this.O4;
            TextView textView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                imageView = null;
            }
            imageView.setImageDrawable(vectorDrawableCompatO4);
            ImageView imageView2 = this.O4;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                imageView2 = null;
            }
            ViewExtensionFunctionsKt.setMargin(imageView2, 0, 0, 0, 0);
            TextView textView2 = this.Q4;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView2 = null;
            }
            IMViewExtKt.setBottomMargin(textView2, 0);
            TextView textView3 = this.P4;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
            } else {
                textView = textView3;
            }
            IMViewExtKt.setTopMargin(textView, 0);
            IMViewExtKt.LJIIIIZZ(textView, 0);
        }
    }

    public final void r4(int i) {
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        VectorDrawableCompat vectorDrawableCompatO4 = o4(i, false);
        if (vectorDrawableCompatO4 != null) {
            ImageView imageView = this.N4;
            TextView textView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                imageView = null;
            }
            imageView.setImageDrawable(vectorDrawableCompatO4);
            ImageView imageView2 = this.N4;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                imageView2 = null;
            }
            ViewExtensionFunctionsKt.setMargin(imageView2, 0, 0, 0, 0);
            TextView textView2 = this.M4;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
            } else {
                textView = textView2;
            }
            ViewExtensionFunctionsKt.setMargin(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        ContentViewContainer contentViewContainer;
        ContentViewContainer contentViewContainer2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        TextView textView = null;
        if (c0mysLIZ != null) {
            if (this.u2) {
                if (!IMChatThemeEntranceSettings.LIZ() && (contentViewContainer2 = this.x) != null) {
                    contentViewContainer2.LIZ((C1722340uoP) this.S4.getValue());
                }
            } else if (!IMChatThemeEntranceSettings.LIZ() && (contentViewContainer = this.x) != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LIZ);
            }
            TextView textView2 = this.M4;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView2 = null;
            }
            TextView textView3 = this.M4;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView3 = null;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView3.getContext(), c0mysLIZ.LIZLLL));
            TextView textView4 = this.P4;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView4 = null;
            }
            TextView textView5 = this.P4;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView5 = null;
            }
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView5.getContext(), c0mysLIZ.LIZLLL));
            TextView textView6 = this.Q4;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView6 = null;
            }
            TextView textView7 = this.Q4;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView7 = null;
            }
            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView7.getContext(), c0mysLIZ.LJ));
            ImageView imageView = this.N4;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                imageView = null;
            }
            imageView.setImageResource(c0mysLIZ.LJIJJ);
        }
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Integer numLJI = ChatBubbleHelper.LJI(Z2());
        if (numLJI != null) {
            TextView textView8 = this.M4;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView8 = null;
            }
            textView8.setTextColor(numLJI.intValue());
            TextView textView9 = this.P4;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView9 = null;
            }
            textView9.setTextColor(numLJI.intValue());
            int iIntValue = (numLJI.intValue() & ViewCompat.MEASURED_SIZE_MASK) | 2130706432;
            TextView textView10 = this.Q4;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
            } else {
                textView = textView10;
            }
            textView.setTextColor(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPadding(0, 0, 0, 0);
        ImageView imageView = this.N4;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
            imageView = null;
        }
        float f = 12;
        ViewExtensionFunctionsKt.setMargin(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        TextView textView2 = this.M4;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView2 = null;
        }
        float f2 = 10;
        ViewExtensionFunctionsKt.setMargin(textView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ImageView imageView2 = this.O4;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
            imageView2 = null;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f3 = 16;
        ViewExtensionFunctionsKt.setMargin(imageView2, iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView3 = this.P4;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView3 = null;
        }
        IMViewExtKt.setTopMargin(textView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        IMViewExtKt.LJIIIIZZ(textView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView4 = this.Q4;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
        } else {
            textView = textView4;
        }
        IMViewExtKt.setBottomMargin(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MOA
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final VectorDrawableCompat o4(int i, boolean z) {
        boolean z2;
        ChatCallContent chatCallContent;
        int i2;
        Lazy lazy = IMBubbleSlardarChatCallCrashFix.LIZ;
        if (((Boolean) IMBubbleSlardarChatCallCrashFix.LIZ.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ImageView imageView = null;
        if (z2) {
            T t2 = this.v2;
            if (t2 != 0) {
                chatCallContent = (ChatCallContent) t2.LIZIZ;
            } else {
                chatCallContent = null;
            }
            if (!(chatCallContent instanceof ChatCallContent)) {
                chatCallContent = null;
            }
        } else {
            BaseContent baseContent = this.C1;
            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
            chatCallContent = (ChatCallContent) baseContent;
        }
        if (z) {
            if (chatCallContent != null && chatCallContent.getCameraOff() == 0) {
                i2 = R.drawable.im_ic_chat_call_refused_svg;
            } else {
                i2 = R.drawable.im_ic_chat_voice_call_refused_svg;
            }
        } else if (chatCallContent != null && chatCallContent.getCameraOff() == 0) {
            i2 = R.drawable.im_ic_chat_call_accept_svg;
        } else {
            i2 = R.drawable.im_ic_chat_voice_call_accept_svg;
        }
        ImageView imageView2 = this.N4;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
            imageView2 = null;
        }
        Resources resources = imageView2.getContext().getResources();
        ImageView imageView3 = this.N4;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
        } else {
            imageView = imageView3;
        }
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(resources, i2, imageView.getContext().getTheme());
        if (vectorDrawableCompatCreate != null) {
            vectorDrawableCompatCreate.setTint(i);
        }
        return vectorDrawableCompatCreate;
    }

    public final void q4(boolean z, boolean z2, String str) {
        String strRelease;
        View view;
        if (z2) {
            if (z) {
                if (this.g2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ab0));
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba3));
                    sb.append(',');
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a93));
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba3));
                    sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aaa));
                    sb2.append(',');
                    sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a93));
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else if (this.g2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ab0));
                sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a8e));
                sb3.append(',');
                sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a93));
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a8e));
                sb4.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aaa));
                sb4.append(',');
                sb4.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a93));
                strRelease = StringBuilderCache.release(sb4);
            }
        } else if (z) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba3));
            sb5.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a96));
            sb5.append(',');
            sb5.append(C1146530fpg.LIZJ(str));
            strRelease = StringBuilderCache.release(sb5);
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a8e));
            sb6.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a96));
            sb6.append(',');
            sb6.append(C1146530fpg.LIZJ(str));
            strRelease = StringBuilderCache.release(sb6);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            view = contentViewContainer.LIZ;
        } else {
            view = null;
        }
        C1435805cv.LIZIZ(view, strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        boolean z;
        NinePatchDrawable ninePatchDrawableLIZJ;
        int i2;
        boolean z2;
        String subTitle;
        NinePatchDrawable ninePatchDrawableLIZJ2;
        int i3;
        boolean z3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        ChatCallContent chatCallContent = (ChatCallContent) item.LIZIZ;
        boolean z4 = true;
        if (chatCallContent != null && chatCallContent.isNewStyle()) {
            z = true;
        } else {
            z = false;
        }
        if (item.LIZIZ != 0) {
            String singleChatFromSecUserId = null;
            if (z) {
                TextView textView = this.M4;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textView");
                    textView = null;
                }
                C1707880uR5.LIZLLL(textView);
                View view = this.R4;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("newStyleLayout");
                    view = null;
                }
                C1707880uR5.LJFF(view);
                TextView textView2 = this.P4;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    textView2 = null;
                }
                T t2 = item.LIZIZ;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                textView2.setText(((ChatCallContent) t2).getMainTitle());
                TextView textView3 = this.Q4;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                    textView3 = null;
                }
                T t3 = item.LIZIZ;
                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                if (StringsKt__StringsJVMKt.equals$default(((ChatCallContent) t3).getSubTitle(), "点击呼叫", false, 2, null)) {
                    subTitle = "点击回拨";
                } else {
                    T t4 = item.LIZIZ;
                    Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                    subTitle = ((ChatCallContent) t4).getSubTitle();
                }
                textView3.setText(subTitle);
                ImageView imageView = this.N4;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                    imageView = null;
                }
                C1707880uR5.LIZLLL(imageView);
                ImageView imageView2 = this.O4;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                    imageView2 = null;
                }
                C1707880uR5.LJFF(imageView2);
                LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                Integer numLJI = ChatBubbleHelper.LJI(item.LIZ);
                String strLJII = ChatBubbleHelper.LJII(Z2());
                if (strLJII != null) {
                    LruCache<String, NinePatchDrawable> lruCache2 = C1748160vU3.LIZ;
                    ninePatchDrawableLIZJ2 = C1748160vU3.LIZJ(strLJII, Z2().isSelf());
                } else {
                    ninePatchDrawableLIZJ2 = null;
                }
                if (numLJI != null && ninePatchDrawableLIZJ2 != null) {
                    p4(numLJI);
                } else {
                    ImageView imageView3 = this.O4;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                        imageView3 = null;
                    }
                    T t5 = item.LIZIZ;
                    Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                    if (((ChatCallContent) t5).getCameraOff() == 0) {
                        if (this.g2) {
                            i3 = R.drawable.im_ic_im_chat_call_item_new_stayle;
                        } else {
                            i3 = R.drawable.im_ic_im_chat_call_item_dark_new_style;
                        }
                    } else if (this.g2) {
                        i3 = R.drawable.im_ic_im_voice_call_item_new_style;
                    } else {
                        i3 = R.drawable.im_ic_im_voice_call_item_dark_new_style;
                    }
                    imageView3.setImageResource(i3);
                }
                T t6 = item.LIZIZ;
                Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                if (((ChatCallContent) t6).getCameraOff() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                q4(z3, true, "");
            } else {
                View view2 = this.R4;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("newStyleLayout");
                    view2 = null;
                }
                C1707880uR5.LIZLLL(view2);
                TextView textView4 = this.M4;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textView");
                    textView4 = null;
                }
                C1707880uR5.LJFF(textView4);
                T t7 = item.LIZIZ;
                Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                String singleContentText = ((ChatCallContent) t7).getSingleContentText();
                TextView textView5 = this.M4;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textView");
                    textView5 = null;
                }
                textView5.setText(singleContentText);
                ImageView imageView4 = this.O4;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                    imageView4 = null;
                }
                C1707880uR5.LIZLLL(imageView4);
                ImageView imageView5 = this.N4;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                    imageView5 = null;
                }
                C1707880uR5.LJFF(imageView5);
                LruCache<Long, C1748140vU1> lruCache3 = ChatBubbleHelper.LIZ;
                Integer numLJI2 = ChatBubbleHelper.LJI(item.LIZ);
                String strLJII2 = ChatBubbleHelper.LJII(Z2());
                if (strLJII2 != null) {
                    LruCache<String, NinePatchDrawable> lruCache4 = C1748160vU3.LIZ;
                    ninePatchDrawableLIZJ = C1748160vU3.LIZJ(strLJII2, Z2().isSelf());
                } else {
                    ninePatchDrawableLIZJ = null;
                }
                if (numLJI2 != null && ninePatchDrawableLIZJ != null) {
                    r4(numLJI2.intValue());
                } else {
                    ImageView imageView6 = this.N4;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                        imageView6 = null;
                    }
                    T t8 = item.LIZIZ;
                    Intrinsics.checkNotNull(t8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                    if (((ChatCallContent) t8).getCameraOff() == 0) {
                        if (this.g2) {
                            i2 = R.drawable.im_ic_im_chat_call_item_send_ui_opt;
                        } else {
                            i2 = R.drawable.im_ic_im_chat_call_item_ui_opt;
                        }
                    } else if (this.g2) {
                        i2 = R.drawable.im_ic_im_voice_call_item_send_ui_opt;
                    } else {
                        i2 = R.drawable.im_ic_im_voice_call_item_ui_opt;
                    }
                    imageView6.setImageResource(i2);
                }
                T t9 = item.LIZIZ;
                Intrinsics.checkNotNull(t9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent");
                if (((ChatCallContent) t9).getCameraOff() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q4(z2, false, singleContentText);
            }
            InterfaceC1722610uoq xrtcAwemeService = PlatformAbility.LIZIZ.getXrtcAwemeService();
            Long lValueOf = Long.valueOf(item.LIZ.getConversationShortId());
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                singleChatFromSecUserId = sessionInfo.getSingleChatFromSecUserId();
            }
            SessionInfo sessionInfo2 = this.n4;
            if (sessionInfo2 == null || !sessionInfo2.isSingleChat()) {
                z4 = false;
            }
            xrtcAwemeService.LJIILLIIL(singleChatFromSecUserId, lValueOf, z4);
        }
    }
}
