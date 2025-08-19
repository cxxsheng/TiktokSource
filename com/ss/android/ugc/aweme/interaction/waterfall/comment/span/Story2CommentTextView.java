package com.ss.android.ugc.aweme.interaction.waterfall.comment.span;

import X.C0XNL;
import X.C1044620dBJ;
import X.C1060060daD;
import X.C1071060drx;
import X.C1071070dry;
import X.InterfaceC1059790dZm;
import X.InterfaceC1060080daF;
import X.InterfaceC1060090daG;
import X.InterfaceC1060100daH;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.IDetailTailService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2CommentTextView;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2CommentTextView extends Story2ClickSpanTextView {
    public Comment j;
    public InterfaceC1059790dZm k;
    public final SpannableStringBuilder l;

    /* renamed from: m, reason: collision with root package name */
    public SpannableString f10956m;
    public boolean n;
    public boolean o;
    public TransmitHandler p;
    public InterfaceC1060100daH q;
    public InterfaceC1060090daG r;
    public final List<Integer> s;

    private final InterfaceC1060080daF getCustomSpanBuilder() {
        return new InterfaceC1060080daF() { // from class: X.0daC
            @Override // X.InterfaceC1060080daF
            public final int LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0daD] */
            @Override // X.InterfaceC1060080daF
            public final C1060060daD LIZ(TextPaint paint, InterfaceC1060100daH interfaceC1060100daH, TextExtraStruct textExtraStruct, int i) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return new AbstractC1069170dou(paint, interfaceC1060100daH, textExtraStruct, i) { // from class: X.0daD
                    public final InterfaceC1060100daH e;
                    public final TextExtraStruct f;
                    public final int g;

                    @Override // X.AbstractC1069170dou, android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        InterfaceC1060100daH interfaceC1060100daH2 = this.e;
                        if (interfaceC1060100daH2 != null) {
                            interfaceC1060100daH2.LIZ(this.f);
                        }
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        int i2 = this.g;
                        if (i2 == 0) {
                            i2 = ds.linkColor;
                        }
                        ds.setColor(i2);
                        ds.setUnderlineText(false);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, null);
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        this.e = interfaceC1060100daH;
                        this.f = textExtraStruct;
                        this.g = i;
                        paint.setColor(i == 0 ? paint.linkColor : i);
                    }
                };
            }
        };
    }

    public final void setCommentItemListener(InterfaceC1060090daG l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.r = l;
    }

    public final void setCommentSpanListener(InterfaceC1060100daH l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.q = l;
    }

    public final void LJJ(boolean z) {
        if (this.r == null) {
            return;
        }
        if (z) {
            if (this.p == null) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "Story2CommentTextView_handleLongClick_handler");
                this.p = transmitHandler;
            }
            TransmitHandler transmitHandler2 = this.p;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(new Runnable() { // from class: X.0daE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1060090daG interfaceC1060090daG;
                        Story2CommentTextView story2CommentTextView = this.a;
                        story2CommentTextView.o = true;
                        Comment comment = story2CommentTextView.j;
                        if (comment != null && (interfaceC1060090daG = story2CommentTextView.r) != null) {
                            interfaceC1060090daG.LIZIZ(comment);
                        }
                    }
                }, ViewConfiguration.getLongPressTimeout());
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.p;
        if (transmitHandler3 == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(transmitHandler3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitle(com.ss.android.ugc.aweme.comment.model.Comment r13) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.profile.model.User r4 = r13.getUser()
            if (r4 != 0) goto L7
            return
        L7:
            com.ss.android.ugc.aweme.profile.model.User r3 = r13.getReplyUser()
            r1 = 0
            if (r3 != 0) goto L62
            java.lang.String r0 = r13.getReplyToReplyId()
            java.lang.String r2 = "0"
            if (r0 == 0) goto Lce
            java.lang.String r0 = r13.getReplyToReplyId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lce
            java.lang.String r5 = r13.getReplyToReplyId()
        L24:
            if (r5 == 0) goto Lcc
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 != 0) goto Lcc
            X.0dZm r0 = r12.k
            if (r0 == 0) goto Lc9
            java.util.List r0 = r0.LLJJIII()
            if (r0 == 0) goto Lc9
            java.util.Iterator r3 = r0.iterator()
        L3a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.comment.model.Comment r0 = (com.ss.android.ugc.aweme.comment.model.Comment) r0
            java.lang.String r0 = r0.getCid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L3a
        L51:
            com.ss.android.ugc.aweme.comment.model.Comment r2 = (com.ss.android.ugc.aweme.comment.model.Comment) r2
            if (r2 == 0) goto Lca
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
        L59:
            r13.setReplyUser(r0)
            if (r2 == 0) goto Lcc
            com.ss.android.ugc.aweme.profile.model.User r3 = r2.getUser()
        L62:
            android.text.SpannableStringBuilder r2 = r12.l
            X.0daI r6 = new X.0daI
            java.lang.String r7 = r4.getUid()
            java.lang.String r8 = r4.getSecUid()
            java.lang.String r5 = ""
            java.lang.String r9 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r4, r5)
            r10 = 0
            com.ss.android.ugc.aweme.interaction.api.bean.Story2SpanInteractionType r4 = com.ss.android.ugc.aweme.interaction.api.bean.Story2SpanInteractionType.TYPE_COMMENT
            int r11 = r4.getValue()
            r6.<init>(r7, r8, r9, r10, r11)
            X.0dZm r0 = r12.k
            if (r0 == 0) goto Lc5
            X.0e3u r0 = r0.LJJJJLL()
        L86:
            android.text.SpannableString r0 = com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2SpanUtils.LIZ(r12, r6, r0)
            r2.append(r0)
            if (r3 == 0) goto Lbd
            android.text.SpannableStringBuilder r2 = r12.l
            java.lang.String r0 = " 回复 "
            r2.append(r0)
            android.text.SpannableStringBuilder r2 = r12.l
            X.0daI r6 = new X.0daI
            java.lang.String r7 = r3.getUid()
            java.lang.String r8 = r3.getSecUid()
            java.lang.String r9 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r3, r5)
            r10 = 0
            int r11 = r4.getValue()
            r6.<init>(r7, r8, r9, r10, r11)
            X.0dZm r0 = r12.k
            if (r0 == 0) goto Lb6
            X.0e3u r1 = r0.LJJJJLL()
        Lb6:
            android.text.SpannableString r0 = com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2SpanUtils.LIZ(r12, r6, r1)
            r2.append(r0)
        Lbd:
            android.text.SpannableStringBuilder r1 = r12.l
            java.lang.String r0 = ": "
            r1.append(r0)
            return
        Lc5:
            r0 = r1
            goto L86
        Lc7:
            r2 = r1
            goto L51
        Lc9:
            r2 = r1
        Lca:
            r0 = r1
            goto L59
        Lcc:
            r3 = r1
            goto L62
        Lce:
            java.lang.String r5 = r13.getReplyId()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2CommentTextView.setTitle(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    @Override // com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2ClickSpanTextView, com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Comment comment;
        InterfaceC1060090daG interfaceC1060090daG;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = true;
        if (LJIJJLI(event, ClickableSpan.class) != null && super.onTouchEvent(event)) {
            LJJ(false);
        } else {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                        setBackgroundColor(0);
                        invalidate();
                        LJJ(false);
                    }
                } else {
                    setBackgroundColor(0);
                    invalidate();
                    LJJ(false);
                    if (!NoDoubleClickUtils.isDoubleClick(this) && !this.o && (comment = this.j) != null && (interfaceC1060090daG = this.r) != null) {
                        interfaceC1060090daG.LIZ(comment);
                    }
                }
                z = false;
            } else {
                if (TiktokSkinHelper.isNightMode()) {
                    setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
                } else {
                    setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF3F3F4"));
                }
                invalidate();
                this.o = false;
                LJJ(true);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.wat6.com4.spa.Story2CommentTextView", "com_ss_android_ugc_aweme_interaction_waterfall_comment_span_Story2CommentTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setComment(Comment comment) {
        int length;
        String strLJJJJZ;
        int size;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        String text = comment.getText();
        String str = "";
        if (text == null) {
            text = "";
        }
        String strLLJILJILJ = commentServiceLLLL.LLJILJILJ(comment, text);
        String text2 = comment.getText();
        boolean z = false;
        if ((text2 != null && text2.length() != 0) || !C1044620dBJ.LJJI(comment)) {
            str = strLLJILJILJ;
        }
        if (!TextUtils.isEmpty(str)) {
            String strLJJ = CommentServiceImpl.LLLL().LJJ(comment, 10, this, str, UIUtils.getScreenWidth(getContext()) - UnitUtils.dp2px(170.0d), Layout.getDesiredWidth("...", getPaint()), 15.0f);
            if (strLJJ != null) {
                str = strLJJ;
            }
            this.f10956m = new SpannableString(str);
            setVisibility(0);
        } else {
            setVisibility(8);
        }
        List<TextExtraStruct> listLJJIL = CommentServiceImpl.LLLL().LJJIL(comment);
        SpannableString spannableString = this.f10956m;
        if (spannableString != null && (length = spannableString.length()) > 0) {
            if (C1044620dBJ.LJIJJLI(comment) && !C1044620dBJ.LJJI(comment)) {
                IDetailTailService iDetailTailServiceLIZJ = DetailTailServiceImpl.LIZJ();
                Context context = getContext();
                Emoji emoji = comment.getEmoji();
                List<CommentImageStruct> imageList = comment.getImageList();
                boolean zLJJJJIZL = C1044620dBJ.LJJJJIZL(comment);
                CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT_OR_DARK;
                C1071070dry c1071070dry = new C1071070dry();
                c1071070dry.LIZ = R.color.__res_0x7f0601f2;
                c1071070dry.LIZJ = R.drawable.__res_0x7f081df2;
                listLJJIL.addAll(iDetailTailServiceLIZJ.LIZ(new C1071060drx(context, emoji, imageList, zLJJJJIZL, z, length - 1, length, "story_friend", commentColorMode, c1071070dry, z, (Function0) null, 7168)));
            }
            setTextExtraList(listLJJIL);
            setMovementMethod(LinkMovementMethod.getInstance());
            if (comment.getEmoji() != null) {
                strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f112ad3);
            } else if (C1044620dBJ.LJJJJ(comment)) {
                if (C1044620dBJ.LJJIZ(comment)) {
                    List<CommentImageStruct> imageList2 = comment.getImageList();
                    if (imageList2 != null) {
                        size = imageList2.size();
                    } else {
                        size = 0;
                    }
                    strLJJJJZ = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f114dda, Integer.valueOf(size));
                } else {
                    strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f114dab);
                }
            } else if (C1044620dBJ.LJJJJIZL(comment)) {
                strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f11b6e5);
            } else if (C1044620dBJ.LJJI(comment)) {
                strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109ca);
            } else {
                strLJJJJZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) getText());
            sb.append(strLJJJJZ);
            setContentDescription(StringBuilderCache.release(sb));
        }
    }

    private final void setTextExtraList(List<? extends TextExtraStruct> list) {
        SpannableString spannableString;
        int length;
        int start;
        int end;
        SpannableString spannableString2;
        InterfaceC1060080daF customSpanBuilder = getCustomSpanBuilder();
        Intrinsics.checkNotNullParameter(customSpanBuilder, "customSpanBuilder");
        this.n = false;
        if (this.f10956m != null && list != null && !list.isEmpty() && !TextUtils.isEmpty(String.valueOf(this.f10956m))) {
            SpannableString spannableString3 = this.f10956m;
            if (spannableString3 != null) {
                length = spannableString3.length();
            } else {
                length = 0;
            }
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                int i3 = -1;
                for (TextExtraStruct textExtraStruct : CollectionsKt___CollectionsKt.reversed(list)) {
                    if (textExtraStruct.isClickable()) {
                        this.n = true;
                    }
                    i3++;
                    if (textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() >= 0) {
                        if (textExtraStruct.getStart() < 0) {
                            start = 0;
                        } else {
                            start = textExtraStruct.getStart();
                        }
                        if (textExtraStruct.getEnd() > length) {
                            end = length;
                        } else {
                            end = textExtraStruct.getEnd();
                        }
                        if (end <= start) {
                            continue;
                        } else if (textExtraStruct.getType() != 65281) {
                            if (i3 != 0) {
                                if (start < i || end > i2) {
                                    if (start < i || end < i2 || start >= i2) {
                                        if (start > i || end > i2 || end <= i) {
                                            if (start > i || end < i2) {
                                            }
                                        }
                                    }
                                }
                            }
                            if (this.s.contains(Integer.valueOf(textExtraStruct.getType()))) {
                                Context context = getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                int iLIZIZ = customSpanBuilder.LIZIZ(context);
                                TextPaint paint = getPaint();
                                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                                C1060060daD c1060060daDLIZ = customSpanBuilder.LIZ(paint, this.q, textExtraStruct, iLIZIZ);
                                if (c1060060daDLIZ != null && (spannableString2 = this.f10956m) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, c1060060daDLIZ, start, end, 33);
                                }
                            }
                            i = start;
                            i2 = end;
                        } else {
                            SpannableString spannableString4 = this.f10956m;
                            if (spannableString4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString4, textExtraStruct.getCustomSpan(), start, end, 33);
                            }
                        }
                    }
                }
                break loop0;
            }
            if (this.q != null) {
                Iterator<? extends TextExtraStruct> it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                    InterfaceC1060100daH interfaceC1060100daH = this.q;
                    if (interfaceC1060100daH != null) {
                        interfaceC1060100daH.onShow();
                    }
                }
            }
            spannableString = this.f10956m;
        } else {
            spannableString = this.f10956m;
        }
        this.l.append((CharSequence) spannableString);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Story2CommentTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIL(Comment comment, InterfaceC1059790dZm adapter) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.j = comment;
        this.k = adapter;
        this.l.clear();
        setTitle(comment);
        setComment(comment);
        setText(this.l);
        EmojiViewHelper.checkEmoji(this);
        setImportantForAccessibility(2);
        if (this.n) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2CommentTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new SpannableStringBuilder();
        setHighlightColor(0);
        this.s = CollectionsKt__CollectionsKt.mutableListOf(0);
    }
}
