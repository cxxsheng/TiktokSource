package com.ss.android.ugc.aweme.comment;

import X.C1071060drx;
import X.C1071070dry;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentMergeNegativeImageSpanSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DetailTailServiceImpl implements IDetailTailService {
    public static DetailTailServiceImpl LIZLLL() {
        return new DetailTailServiceImpl();
    }

    public static IDetailTailService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailTailService.class, false);
        if (serviceFromMap != null) {
            return (IDetailTailService) serviceFromMap;
        }
        return new DetailTailServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.comment.IDetailTailService
    public final List<TextExtraStruct> LIZ(C1071060drx params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return LJ(params);
    }

    @Override // com.ss.android.ugc.aweme.comment.IDetailTailService
    public final List<TextExtraStruct> LIZIZ(C1071060drx params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1071070dry c1071070dry = new C1071070dry();
        c1071070dry.LIZLLL = Boolean.valueOf(params.LJ);
        Context context = params.LIZ;
        Emoji emoji = params.LIZIZ;
        List<CommentImageStruct> list = params.LIZJ;
        boolean z = params.LIZLLL;
        boolean z2 = params.LJ;
        int i = params.LJFF;
        int i2 = params.LJI;
        String str = params.LJII;
        CommentColorMode colorMode = params.LJIIIIZZ;
        boolean z3 = params.LJIIJ;
        Function0<Unit> function0 = params.LJIIJJI;
        Function0<Boolean> onInterceptDetailSpanClick = params.LJIIL;
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Intrinsics.checkNotNullParameter(onInterceptDetailSpanClick, "onInterceptDetailSpanClick");
        return LJ(new C1071060drx(context, emoji, list, z, z2, i, i2, str, colorMode, c1071070dry, z3, function0, onInterceptDetailSpanClick));
    }

    public static List LJ(C1071060drx c1071060drx) {
        boolean z;
        boolean z2;
        final Context applicationContext = c1071060drx.LIZ;
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (c1071060drx.LJ) {
            z = true;
        } else {
            z = false;
        }
        List<CommentImageStruct> list = c1071060drx.LIZJ;
        if (list != null && list.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!c1071060drx.LIZLLL && !z && !z2) {
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            textExtraStruct.setType(65281);
            textExtraStruct.setStart(c1071060drx.LJFF);
            textExtraStruct.setEnd(c1071060drx.LJI);
            final Emoji emoji = c1071060drx.LIZIZ;
            final List<CommentImageStruct> list2 = c1071060drx.LIZJ;
            final boolean z3 = c1071060drx.LIZLLL;
            final boolean z4 = c1071060drx.LJIIJ;
            final CommentColorMode commentColorMode = c1071060drx.LJIIIIZZ;
            final C1071070dry c1071070dry = c1071060drx.LJIIIZ;
            final Context context = applicationContext;
            textExtraStruct.setCustomSpan(new ReplacementSpan(context, emoji, list2, z3, z4, commentColorMode, c1071070dry) { // from class: X.0ds0
                public final List<CommentImageStruct> a;
                public final Drawable b;
                public String c;
                public final int d;
                public final float e;
                public final float f;

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    int intrinsicWidth;
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Drawable drawable = this.b;
                    if (drawable != null) {
                        intrinsicWidth = drawable.getIntrinsicWidth();
                    } else {
                        intrinsicWidth = 0;
                    }
                    return intrinsicWidth + ((int) paint.measureText(this.c)) + ((int) (2 * this.e));
                }

                {
                    boolean zAreEqual;
                    int i;
                    int i2;
                    Drawable drawableMutate;
                    String str;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(commentColorMode, "colorMode");
                    this.a = list2;
                    this.c = "";
                    this.e = UIUtils.dip2Px(context, 2.0f);
                    if (c1071070dry != null) {
                        zAreEqual = Intrinsics.areEqual(c1071070dry.LIZLLL, Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (emoji != null) {
                        String string = context.getString(R.string.__res_0x7f112ad3);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        this.c = string;
                    } else if (list2 != null && !list2.isEmpty()) {
                        int size = list2.size();
                        if (((Boolean) CommentMergeNegativeImageSpanSettings.LIZ.getValue()).booleanValue() && size > 1 && z4) {
                            String string2 = context.getString(R.string.__res_0x7f114dda, Integer.valueOf(size));
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            this.c = string2;
                        } else {
                            String string3 = context.getString(R.string.__res_0x7f114dab);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            this.c = string3;
                        }
                    } else if (z3) {
                        String string4 = context.getString(R.string.__res_0x7f11b6e5);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        this.c = string4;
                    } else if (c1071070dry != null && Intrinsics.areEqual(c1071070dry.LIZLLL, Boolean.TRUE)) {
                        String string5 = context.getString(R.string.__res_0x7f1109ca);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        this.c = string5;
                    }
                    Drawable drawable = null;
                    if (c1071070dry != null && (str = c1071070dry.LIZIZ) != null && str.length() != 0) {
                        this.c = str;
                    }
                    if (z3) {
                        Drawable drawableLIZIZ = CommentColorUtil.LIZIZ(context, R.drawable.__res_0x7f0808c4, commentColorMode);
                        if (drawableLIZIZ != null) {
                            drawableLIZIZ.setBounds(new Rect(0, 0, drawableLIZIZ.getIntrinsicWidth(), drawableLIZIZ.getIntrinsicHeight()));
                            drawable = drawableLIZIZ;
                        }
                        this.b = drawable;
                        this.d = CommentColorUtil.LIZ(context, R.color.TextSecondary, commentColorMode);
                    } else if (zAreEqual) {
                        Drawable drawableLIZIZ2 = CommentColorUtil.LIZIZ(context, R.drawable.__res_0x7f082da6, commentColorMode);
                        if (drawableLIZIZ2 != null && (drawableMutate = drawableLIZIZ2.mutate()) != null) {
                            drawableMutate.setBounds(new Rect(0, 0, drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight()));
                            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
                            drawable = drawableMutate;
                        }
                        this.b = drawable;
                        this.d = CommentColorUtil.LIZ(context, R.color.TextSecondary, commentColorMode);
                    } else if (commentColorMode == CommentColorMode.MODE_LIGHT_OR_DARK) {
                        Drawable drawable2 = ContextCompat.getDrawable(context, (c1071070dry == null || (i2 = c1071070dry.LIZJ) <= 0) ? R.drawable.__res_0x7f080857 : i2);
                        if (drawable2 != null) {
                            drawable2.setBounds(new Rect(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight()));
                            drawable = drawable2;
                        }
                        this.b = drawable;
                        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, (c1071070dry == null || (i = c1071070dry.LIZ) <= 0) ? R.color.__res_0x7f0600fd : i);
                    } else if (commentColorMode == CommentColorMode.MODE_LIGHT) {
                        Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f080859);
                        if (drawable3 != null) {
                            drawable3.setBounds(new Rect(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight()));
                            drawable = drawable3;
                        }
                        this.b = drawable;
                        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06001c);
                    }
                    this.f = UIUtils.sp2px(context, 13.0f);
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    float textSize = i4 - ((paint.getTextSize() - this.f) / 2.0f);
                    Drawable drawable = this.b;
                    if (drawable != null) {
                        canvas.save();
                        canvas.translate(this.e + f, i3 + (((i5 - i3) - drawable.getIntrinsicHeight()) / 2.0f));
                        drawable.draw(canvas);
                        f += drawable.getIntrinsicWidth() + (2 * this.e);
                        canvas.restore();
                    }
                    paint.setColor(this.d);
                    paint.setTextSize(this.f);
                    canvas.drawText(this.c, f, textSize, paint);
                }
            });
            TextExtraStruct textExtraStruct2 = new TextExtraStruct();
            textExtraStruct2.setType(65281);
            textExtraStruct2.setStart(c1071060drx.LJFF);
            textExtraStruct2.setEnd(c1071060drx.LJI);
            final Emoji emoji2 = c1071060drx.LIZIZ;
            final List<CommentImageStruct> list3 = c1071060drx.LIZJ;
            final String str = c1071060drx.LJII;
            final Context context2 = c1071060drx.LIZ;
            final Function0<Unit> function0 = c1071060drx.LJIIJJI;
            final Function0<Boolean> function02 = c1071060drx.LJIIL;
            textExtraStruct2.setCustomSpan(new ClickableSpan(emoji2, list3, str, context2, function0, function02) { // from class: X.0dPJ
                public final Emoji a;
                public final List<CommentImageStruct> b;
                public final String c;
                public final Context d;
                public final Function0<Unit> e;
                public final Function0<Boolean> f;

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    FragmentActivity fragmentActivityLIZJ;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (NoDoubleClickUtils.isDoubleClick(widget) || this.f.invoke().booleanValue()) {
                        return;
                    }
                    Function0<Unit> function03 = this.e;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    if (this.a != null) {
                        AppContextManager.INSTANCE.getApplicationContext();
                        EmojiDetailParams.Builder builder = new EmojiDetailParams.Builder();
                        Context context3 = widget.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        builder.context(context3);
                        builder.emoji(this.a);
                        builder.callerType(1);
                        String str2 = this.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        builder.commentEnterFrom(str2);
                        builder.enterMethod("single_click");
                        EmojiServiceProxy.get().showEmojiDetailDialog(builder.build());
                        return;
                    }
                    List<CommentImageStruct> list4 = this.b;
                    if (list4 == null || list4.isEmpty()) {
                        return;
                    }
                    CommentImageStruct commentImageStruct = this.b.get(0);
                    Context context4 = this.d;
                    if (context4 == null || (fragmentActivityLIZJ = IMExtensionsKt.LIZJ(context4)) == null) {
                        return;
                    }
                    Comment comment = new Comment();
                    comment.setImageList(CollectionsKt__CollectionsJVMKt.listOf(commentImageStruct));
                    C1051940dN7 c1051940dN7 = new C1051940dN7();
                    c1051940dN7.LIZLLL(new C1051980dNB(this.c, CollectionsKt__CollectionsJVMKt.listOf(comment), null, null, 12), new C1051960dN9("IMAGE", true, 0, 0, false, false, null, null, null, false, null, 8184));
                    c1051940dN7.LIZJ(new C1051970dNA(fragmentActivityLIZJ, null, null, null, null, null, false, 254));
                }

                {
                    Intrinsics.checkNotNullParameter(function02, "onInterceptDetailTailSpanClick");
                    this.a = emoji2;
                    this.b = list3;
                    this.c = str;
                    this.d = context2;
                    this.e = function0;
                    this.f = function02;
                }
            });
            return CollectionsKt__CollectionsKt.listOf((Object[]) new TextExtraStruct[]{textExtraStruct, textExtraStruct2});
        }
        TextExtraStruct textExtraStruct3 = new TextExtraStruct();
        textExtraStruct3.setType(65281);
        textExtraStruct3.setStart(c1071060drx.LJFF);
        textExtraStruct3.setEnd(c1071060drx.LJI);
        final Emoji emoji3 = c1071060drx.LIZIZ;
        final List<CommentImageStruct> list4 = c1071060drx.LIZJ;
        final boolean z5 = c1071060drx.LIZLLL;
        final boolean z6 = c1071060drx.LJIIJ;
        final CommentColorMode commentColorMode2 = c1071060drx.LJIIIIZZ;
        final C1071070dry c1071070dry2 = c1071060drx.LJIIIZ;
        textExtraStruct3.setCustomSpan(new ReplacementSpan(applicationContext, emoji3, list4, z5, z6, commentColorMode2, c1071070dry2) { // from class: X.0ds0
            public final List<CommentImageStruct> a;
            public final Drawable b;
            public String c;
            public final int d;
            public final float e;
            public final float f;

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                int intrinsicWidth;
                Intrinsics.checkNotNullParameter(paint, "paint");
                Drawable drawable = this.b;
                if (drawable != null) {
                    intrinsicWidth = drawable.getIntrinsicWidth();
                } else {
                    intrinsicWidth = 0;
                }
                return intrinsicWidth + ((int) paint.measureText(this.c)) + ((int) (2 * this.e));
            }

            {
                boolean zAreEqual;
                int i;
                int i2;
                Drawable drawableMutate;
                String str2;
                Intrinsics.checkNotNullParameter(applicationContext, "context");
                Intrinsics.checkNotNullParameter(commentColorMode2, "colorMode");
                this.a = list4;
                this.c = "";
                this.e = UIUtils.dip2Px(applicationContext, 2.0f);
                if (c1071070dry2 != null) {
                    zAreEqual = Intrinsics.areEqual(c1071070dry2.LIZLLL, Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (emoji3 != null) {
                    String string = applicationContext.getString(R.string.__res_0x7f112ad3);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    this.c = string;
                } else if (list4 != null && !list4.isEmpty()) {
                    int size = list4.size();
                    if (((Boolean) CommentMergeNegativeImageSpanSettings.LIZ.getValue()).booleanValue() && size > 1 && z6) {
                        String string2 = applicationContext.getString(R.string.__res_0x7f114dda, Integer.valueOf(size));
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        this.c = string2;
                    } else {
                        String string3 = applicationContext.getString(R.string.__res_0x7f114dab);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        this.c = string3;
                    }
                } else if (z5) {
                    String string4 = applicationContext.getString(R.string.__res_0x7f11b6e5);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    this.c = string4;
                } else if (c1071070dry2 != null && Intrinsics.areEqual(c1071070dry2.LIZLLL, Boolean.TRUE)) {
                    String string5 = applicationContext.getString(R.string.__res_0x7f1109ca);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    this.c = string5;
                }
                Drawable drawable = null;
                if (c1071070dry2 != null && (str2 = c1071070dry2.LIZIZ) != null && str2.length() != 0) {
                    this.c = str2;
                }
                if (z5) {
                    Drawable drawableLIZIZ = CommentColorUtil.LIZIZ(applicationContext, R.drawable.__res_0x7f0808c4, commentColorMode2);
                    if (drawableLIZIZ != null) {
                        drawableLIZIZ.setBounds(new Rect(0, 0, drawableLIZIZ.getIntrinsicWidth(), drawableLIZIZ.getIntrinsicHeight()));
                        drawable = drawableLIZIZ;
                    }
                    this.b = drawable;
                    this.d = CommentColorUtil.LIZ(applicationContext, R.color.TextSecondary, commentColorMode2);
                } else if (zAreEqual) {
                    Drawable drawableLIZIZ2 = CommentColorUtil.LIZIZ(applicationContext, R.drawable.__res_0x7f082da6, commentColorMode2);
                    if (drawableLIZIZ2 != null && (drawableMutate = drawableLIZIZ2.mutate()) != null) {
                        drawableMutate.setBounds(new Rect(0, 0, drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight()));
                        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.TextSecondary));
                        drawable = drawableMutate;
                    }
                    this.b = drawable;
                    this.d = CommentColorUtil.LIZ(applicationContext, R.color.TextSecondary, commentColorMode2);
                } else if (commentColorMode2 == CommentColorMode.MODE_LIGHT_OR_DARK) {
                    Drawable drawable2 = ContextCompat.getDrawable(applicationContext, (c1071070dry2 == null || (i2 = c1071070dry2.LIZJ) <= 0) ? R.drawable.__res_0x7f080857 : i2);
                    if (drawable2 != null) {
                        drawable2.setBounds(new Rect(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight()));
                        drawable = drawable2;
                    }
                    this.b = drawable;
                    this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, (c1071070dry2 == null || (i = c1071070dry2.LIZ) <= 0) ? R.color.__res_0x7f0600fd : i);
                } else if (commentColorMode2 == CommentColorMode.MODE_LIGHT) {
                    Drawable drawable3 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080859);
                    if (drawable3 != null) {
                        drawable3.setBounds(new Rect(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight()));
                        drawable = drawable3;
                    }
                    this.b = drawable;
                    this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.__res_0x7f06001c);
                }
                this.f = UIUtils.sp2px(applicationContext, 13.0f);
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                float textSize = i4 - ((paint.getTextSize() - this.f) / 2.0f);
                Drawable drawable = this.b;
                if (drawable != null) {
                    canvas.save();
                    canvas.translate(this.e + f, i3 + (((i5 - i3) - drawable.getIntrinsicHeight()) / 2.0f));
                    drawable.draw(canvas);
                    f += drawable.getIntrinsicWidth() + (2 * this.e);
                    canvas.restore();
                }
                paint.setColor(this.d);
                paint.setTextSize(this.f);
                canvas.drawText(this.c, f, textSize, paint);
            }
        });
        return CollectionsKt__CollectionsJVMKt.listOf(textExtraStruct3);
    }
}
