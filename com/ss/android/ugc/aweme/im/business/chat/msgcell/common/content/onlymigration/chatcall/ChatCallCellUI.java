package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MOB;
import X.C0MYS;
import X.C0MZ8;
import X.C1146530fpg;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C1740710vI2;
import X.C1748140vU1;
import X.InterfaceC1722610uoq;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class ChatCallCellUI extends AbsCellUI<ChatCallState> {
    public static final C0MOB Companion = new Object() { // from class: X.0MOB
    };
    public ImageView chatCallIcon;
    public ImageView chatCallIconNew;
    public ChatCallContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public View newStyleLayout;
    public TextView subtitleView;
    public TextView textView;
    public TextView titleView;
    public final Lazy dynamicDrawable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 334));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final C1722340uoP getDynamicDrawable() {
        return (C1722340uoP) this.dynamicDrawable$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ChatCallCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS971S0100000_34 aLambdaS971S0100000_34 = new ALambdaS971S0100000_34(this, 26);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS971S0100000_34));
    }

    private final void bindChatCallIconNew() {
        int i;
        ImageView imageView = this.chatCallIconNew;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
            imageView = null;
        }
        ChatCallContent chatCallContent = this.content;
        if (chatCallContent != null && chatCallContent.getCameraOff() == 0) {
            if (this.isSelfMessage) {
                i = R.drawable.im_ic_im_chat_call_item_new_stayle;
            } else {
                i = R.drawable.im_ic_im_chat_call_item_dark_new_style;
            }
        } else if (this.isSelfMessage) {
            i = R.drawable.im_ic_im_voice_call_item_new_style;
        } else {
            i = R.drawable.im_ic_im_voice_call_item_dark_new_style;
        }
        imageView.setImageResource(i);
    }

    private final void bindChatCallIconOld() {
        int i;
        ImageView imageView = this.chatCallIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
            imageView = null;
        }
        ChatCallContent chatCallContent = this.content;
        if (chatCallContent != null && chatCallContent.getCameraOff() == 0) {
            if (this.isSelfMessage) {
                i = R.drawable.im_ic_im_chat_call_item_send_ui_opt;
            } else {
                i = R.drawable.im_ic_im_chat_call_item_ui_opt;
            }
        } else if (this.isSelfMessage) {
            i = R.drawable.im_ic_im_voice_call_item_send_ui_opt;
        } else {
            i = R.drawable.im_ic_im_voice_call_item_ui_opt;
        }
        imageView.setImageResource(i);
    }

    public final void resetItemLayoutParams() {
        if (!IMMsgSupportBubbleExp.LIZIZ()) {
            return;
        }
        ImageView imageView = this.chatCallIcon;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
            imageView = null;
        }
        float f = 12;
        IMViewExtKt.LIZLLL(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        TextView textView2 = this.textView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView2 = null;
        }
        float f2 = 10;
        IMViewExtKt.LIZLLL(textView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ImageView imageView2 = this.chatCallIconNew;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
            imageView2 = null;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f3 = 16;
        IMViewExtKt.LIZLLL(imageView2, iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView3 = this.titleView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView3 = null;
        }
        IMViewExtKt.setTopMargin(textView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        IMViewExtKt.LJIIIIZZ(textView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView4 = this.subtitleView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
        } else {
            textView = textView4;
        }
        IMViewExtKt.setBottomMargin(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Drawable background;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        View contentView2 = getMHolderContext().getContentView();
        if (contentView2 != null && (background = contentView2.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
        setOnClickListener();
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final void bindContentColor(Boolean bool) {
        Message msg$im_chatroom_base_release;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        ChatCallState mState = getMState();
        TextView textView = null;
        if (mState != null) {
            msg$im_chatroom_base_release = mState.getMsg$im_chatroom_base_release();
        } else {
            msg$im_chatroom_base_release = null;
        }
        Integer numLJI = ChatBubbleHelper.LJI(msg$im_chatroom_base_release);
        if (numLJI != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            TextView textView2 = this.textView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView2 = null;
            }
            textView2.setTextColor(numLJI.intValue());
            TextView textView3 = this.titleView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView3 = null;
            }
            textView3.setTextColor(numLJI.intValue());
            int iIntValue = (numLJI.intValue() & ViewCompat.MEASURED_SIZE_MASK) | 2130706432;
            TextView textView4 = this.subtitleView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView4 = null;
            }
            textView4.setTextColor(iIntValue);
            TextView textView5 = this.subtitleView;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
            } else {
                textView = textView5;
            }
            textView.setTextColor(numLJI.intValue());
        }
    }

    private final VectorDrawableCompat getChatCallDrawable(boolean z) {
        Message msg$im_chatroom_base_release;
        int i;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        ChatCallState mState = getMState();
        ImageView imageView = null;
        if (mState != null) {
            msg$im_chatroom_base_release = mState.getMsg$im_chatroom_base_release();
        } else {
            msg$im_chatroom_base_release = null;
        }
        Integer numLJI = ChatBubbleHelper.LJI(msg$im_chatroom_base_release);
        if (numLJI == null) {
            return null;
        }
        if (z) {
            ChatCallContent chatCallContent = this.content;
            if (chatCallContent != null && chatCallContent.getCameraOff() == 0) {
                i = R.drawable.im_ic_chat_call_refused_svg;
            } else {
                i = R.drawable.im_ic_chat_voice_call_refused_svg;
            }
        } else {
            ChatCallContent chatCallContent2 = this.content;
            if (chatCallContent2 != null && chatCallContent2.getCameraOff() == 0) {
                i = R.drawable.im_ic_chat_call_accept_svg;
            } else {
                i = R.drawable.im_ic_chat_voice_call_accept_svg;
            }
        }
        ImageView imageView2 = this.chatCallIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
            imageView2 = null;
        }
        Resources resources = imageView2.getContext().getResources();
        ImageView imageView3 = this.chatCallIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
        } else {
            imageView = imageView3;
        }
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(resources, i, imageView.getContext().getTheme());
        if (vectorDrawableCompatCreate != null) {
            vectorDrawableCompatCreate.setTint(numLJI.intValue());
        }
        return vectorDrawableCompatCreate;
    }

    public final void initViewRefs(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.de1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.chatCallIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.de2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.chatCallIconNew = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.newStyleLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.titleView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.subtitleView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    private final void updateContentBg(Message message) {
        View contentView;
        View contentView2;
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        if (c0mysLIZ != null) {
            if (this.isSelfMessage) {
                if (!IMChatThemeEntranceSettings.LIZ() && (contentView2 = getMHolderContext().getContentView()) != null) {
                    contentView2.setBackground(getDynamicDrawable());
                }
            } else if (!IMChatThemeEntranceSettings.LIZ() && (contentView = getMHolderContext().getContentView()) != null) {
                contentView.setBackgroundResource(c0mysLIZ.LIZ);
            }
            TextView textView = this.textView;
            ImageView imageView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView = null;
            }
            TextView textView2 = this.textView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView2 = null;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LIZLLL));
            TextView textView3 = this.titleView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView3 = null;
            }
            TextView textView4 = this.titleView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView4 = null;
            }
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), c0mysLIZ.LIZLLL));
            TextView textView5 = this.subtitleView;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView5 = null;
            }
            TextView textView6 = this.subtitleView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView6 = null;
            }
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView6.getContext(), c0mysLIZ.LJ));
            ImageView imageView2 = this.chatCallIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(c0mysLIZ.LJIJJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1946, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ChatCallState) c05i4, i, (List<? extends Object>) list);
    }

    private final void setContentDescription(boolean z, boolean z2, String str) {
        String strRelease;
        if (z2) {
            if (z) {
                if (this.isSelfMessage) {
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
            } else if (this.isSelfMessage) {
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
        C1435805cv.LIZIZ(getMHolderContext().getContentView(), strRelease);
    }

    public void onBindState(ChatCallState state, int i, List<? extends Object> payloads) {
        boolean z;
        String singleContentText;
        boolean z2;
        String singleChatFromSecUserId;
        String mainTitle;
        String subTitle;
        String subTitle2;
        boolean z3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        ChatCallContent chatCallContent = this.content;
        boolean z4 = true;
        if (chatCallContent != null && chatCallContent.isNewStyle()) {
            z = true;
        } else {
            z = false;
        }
        resetItemLayoutParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/debug, Cell isNewStyle: ");
        sb.append(z);
        sb.append(", position: ");
        sb.append(i);
        sb.append(", state = ");
        sb.append(state.hashCode());
        IMLog.i(StringBuilderCache.release(sb));
        Boolean boolValueOf = null;
        if (z) {
            TextView textView = this.textView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView = null;
            }
            C1707880uR5.LIZLLL(textView);
            View view = this.newStyleLayout;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newStyleLayout");
                view = null;
            }
            C1707880uR5.LJFF(view);
            TextView textView2 = this.titleView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView2 = null;
            }
            ChatCallContent chatCallContent2 = this.content;
            if (chatCallContent2 != null) {
                mainTitle = chatCallContent2.getMainTitle();
            } else {
                mainTitle = null;
            }
            textView2.setText(mainTitle);
            TextView textView3 = this.subtitleView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                textView3 = null;
            }
            ChatCallContent chatCallContent3 = this.content;
            if (chatCallContent3 != null) {
                subTitle = chatCallContent3.getSubTitle();
            } else {
                subTitle = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(subTitle, "点击呼叫", false, 2, null)) {
                subTitle2 = "点击回拨";
            } else {
                ChatCallContent chatCallContent4 = this.content;
                if (chatCallContent4 != null) {
                    subTitle2 = chatCallContent4.getSubTitle();
                } else {
                    subTitle2 = null;
                }
            }
            textView3.setText(subTitle2);
            ImageView imageView = this.chatCallIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                imageView = null;
            }
            C1707880uR5.LIZLLL(imageView);
            ImageView imageView2 = this.chatCallIconNew;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                imageView2 = null;
            }
            C1707880uR5.LJFF(imageView2);
            if (state.getShowMsgBubble()) {
                VectorDrawableCompat chatCallDrawable = getChatCallDrawable(true);
                if (chatCallDrawable != null) {
                    ImageView imageView3 = this.chatCallIconNew;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                        imageView3 = null;
                    }
                    imageView3.setImageDrawable(chatCallDrawable);
                    ImageView imageView4 = this.chatCallIconNew;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                        imageView4 = null;
                    }
                    IMViewExtKt.LIZLLL(imageView4, 0, 0, 0, 0);
                    TextView textView4 = this.subtitleView;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
                        textView4 = null;
                    }
                    IMViewExtKt.setBottomMargin(textView4, 0);
                    TextView textView5 = this.titleView;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleView");
                        textView5 = null;
                    }
                    IMViewExtKt.setTopMargin(textView5, 0);
                    IMViewExtKt.LJIIIIZZ(textView5, 0);
                }
            } else {
                bindChatCallIconNew();
            }
            ChatCallContent chatCallContent5 = this.content;
            if (chatCallContent5 != null && chatCallContent5.getCameraOff() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            setContentDescription(z3, true, "");
        } else {
            View view2 = this.newStyleLayout;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newStyleLayout");
                view2 = null;
            }
            C1707880uR5.LIZLLL(view2);
            TextView textView6 = this.textView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView6 = null;
            }
            C1707880uR5.LJFF(textView6);
            ChatCallContent chatCallContent6 = this.content;
            if (chatCallContent6 != null) {
                singleContentText = chatCallContent6.getSingleContentText();
            } else {
                singleContentText = null;
            }
            TextView textView7 = this.textView;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView7 = null;
            }
            textView7.setText(singleContentText);
            ImageView imageView5 = this.chatCallIconNew;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIconNew");
                imageView5 = null;
            }
            C1707880uR5.LIZLLL(imageView5);
            ImageView imageView6 = this.chatCallIcon;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                imageView6 = null;
            }
            C1707880uR5.LJFF(imageView6);
            if (state.getShowMsgBubble()) {
                VectorDrawableCompat chatCallDrawable2 = getChatCallDrawable(false);
                if (chatCallDrawable2 != null) {
                    ImageView imageView7 = this.chatCallIcon;
                    if (imageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                        imageView7 = null;
                    }
                    imageView7.setImageDrawable(chatCallDrawable2);
                    ImageView imageView8 = this.chatCallIcon;
                    if (imageView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatCallIcon");
                        imageView8 = null;
                    }
                    IMViewExtKt.LIZLLL(imageView8, 0, 0, 0, 0);
                    TextView textView8 = this.textView;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textView");
                        textView8 = null;
                    }
                    IMViewExtKt.LIZLLL(textView8, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 10);
                }
            } else {
                bindChatCallIconOld();
            }
            ChatCallContent chatCallContent7 = this.content;
            if (chatCallContent7 != null && chatCallContent7.getCameraOff() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            setContentDescription(z2, false, singleContentText);
        }
        InterfaceC1722610uoq xrtcAwemeService = PlatformAbility.LIZIZ.getXrtcAwemeService();
        Long lValueOf = Long.valueOf(getCurrentMessage().getConversationShortId());
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            singleChatFromSecUserId = mSessionInfo.getSingleChatFromSecUserId();
        } else {
            singleChatFromSecUserId = null;
        }
        SessionInfo mSessionInfo2 = getMSessionInfo();
        if (mSessionInfo2 == null || !mSessionInfo2.isSingleChat()) {
            z4 = false;
        }
        xrtcAwemeService.LJIILLIIL(singleChatFromSecUserId, lValueOf, z4);
        ChatCallState mState = getMState();
        if (mState != null) {
            boolValueOf = Boolean.valueOf(mState.getShowMsgBubble());
        }
        bindContentColor(boolValueOf);
    }
}
